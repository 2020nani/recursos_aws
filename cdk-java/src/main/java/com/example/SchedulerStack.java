package com.example;

import software.amazon.awscdk.Stack;
import software.amazon.awscdk.StackProps;
import software.constructs.Construct;
import software.amazon.awscdk.services.sqs.Queue;
import software.amazon.awscdk.services.lambda.Function;
import software.amazon.awscdk.services.lambda.Runtime;
import software.amazon.awscdk.services.lambda.Code;
import software.amazon.awscdk.Duration;
import software.amazon.awscdk.services.iam.Role;
import software.amazon.awscdk.services.iam.ServicePrincipal;
import software.amazon.awscdk.services.scheduler.CfnSchedule;
import software.amazon.awscdk.services.lambda.EventSourceMappingOptions;

public class SchedulerStack extends Stack {
    public SchedulerStack(final Construct scope, final String id) {
        this(scope, id, null);
    }

    public SchedulerStack(final Construct scope, final String id, final StackProps props) {
        super(scope, id, props);

        Queue queue = Queue.Builder.create(this, "MyQueue")
            .queueName("scheduler-target-queue")
            .build();

        Role schedulerRole = Role.Builder.create(this, "SchedulerRole")
            .assumedBy(new ServicePrincipal("scheduler.amazonaws.com"))
            .build();

        queue.grantSendMessages(schedulerRole);

        Function lambdaFn = Function.Builder.create(this, "QuarkusLambda")
            .runtime(Runtime.JAVA_11)
            .handler("io.quarkus.amazon.lambda.runtime.QuarkusStreamHandler::handleRequest")
            .code(Code.fromAsset("../lambda/target/quarkus-lambda.jar"))
            .memorySize(1024)
            .timeout(Duration.seconds(30))
            .build();

        queue.grantConsumeMessages(lambdaFn);

        CfnSchedule.Builder.create(this, "Every30Days")
            .name("every-30-days-schedule")
            .scheduleExpression("rate(30 days)")
            .flexibleTimeWindow(CfnSchedule.FlexibleTimeWindowProperty.builder().mode("OFF").build())
            .target(CfnSchedule.TargetProperty.builder()
                .arn(queue.getQueueArn())
                .roleArn(schedulerRole.getRoleArn())
                .input("{\\"type\\":\\"SCHEDULE_TRIGGER\\"}")
                .build())
            .build();
    }
}

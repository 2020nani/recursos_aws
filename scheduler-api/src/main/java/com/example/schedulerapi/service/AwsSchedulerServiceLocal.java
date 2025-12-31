package com.example.schedulerapi.service;

import com.example.schedulerapi.CreateScheduleDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.services.eventbridge.EventBridgeClient;
import software.amazon.awssdk.services.eventbridge.model.RuleState;
import software.amazon.awssdk.services.eventbridge.model.Target;

@Service
@Profile("local")
public class AwsSchedulerServiceLocal implements  ScheduleService {

    private final EventBridgeClient client;

    private final ObjectMapper objectMapper;

    public AwsSchedulerServiceLocal(EventBridgeClient client, ObjectMapper objectMapper) {
        this.client = client;
        this.objectMapper = objectMapper;
    }

    @Override
    public String createSchedule(CreateScheduleDto dto) {
        System.out.println("chamou local");
        String inputString;
        try {
            inputString = objectMapper.writeValueAsString(dto.getInputJson());
        } catch (Exception e) {
            throw new RuntimeException("Erro convertendo input", e);
        }

        client.putRule(r -> r
                .name(dto.getName())
                .scheduleExpression("rate(1 minute)")
                .state(RuleState.ENABLED)
        );

        client.putTargets(t -> t.rule(dto.getName()).targets(Target.builder()
                .id("1")
                .arn(dto.getQueueArn())
                .input(inputString)
                .build()
        ));

        return dto.getName();
    }

    @Override
    public String deleteSchedule(String name) {
        client.removeTargets(r -> r.rule(name).ids("1"));
        client.deleteRule(r -> r.name(name));
        return "ok";
    }
}

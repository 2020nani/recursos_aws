package com.example;

import software.amazon.awscdk.App;
import software.amazon.awscdk.Environment;
import software.amazon.awscdk.StackProps;

public final class CdkApp {
    public static void main(final String[] args) {
        App app = new App();
        new SchedulerStack(app, "SchedulerStack", StackProps.builder()
                .env(Environment.builder().build())
                .build());
        app.synth();
    }
}

package com.example.schedulerapi.service;

import com.example.schedulerapi.CreateScheduleDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;
import software.amazon.awssdk.services.scheduler.SchedulerClient;
import software.amazon.awssdk.services.scheduler.model.*;

@Service
@Profile("prod")
public class AwsSchedulerService implements  ScheduleService {

    private final SchedulerClient schedulerClient;
    private final ObjectMapper objectMapper;

    public AwsSchedulerService(SchedulerClient schedulerClient, ObjectMapper objectMapper) {
        this.schedulerClient = schedulerClient;
        this.objectMapper = objectMapper;
    }

    @Override
    public String createSchedule(CreateScheduleDto dto) throws JsonProcessingException {
        try {
            String inputString = objectMapper.writeValueAsString(dto.getInputJson());

            software.amazon.awssdk.services.scheduler.model.Target target = Target.builder()
                    .arn(dto.getQueueArn())
                    .roleArn(dto.getRoleArn())
                    .input(inputString)
                    .build();

            CreateScheduleRequest req = CreateScheduleRequest.builder()
                    .name(dto.getName())
                    .scheduleExpression(dto.getScheduleExpression())
                    .flexibleTimeWindow(fw -> fw.mode(FlexibleTimeWindowMode.OFF))
                    .target(target)
                    .build();

            CreateScheduleResponse resp = schedulerClient.createSchedule(req);
            return resp.scheduleArn();

        } catch (SchedulerException e) {
            System.out.println(e.getMessage());
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Schedule já existe");
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Erro criando schedule", e);
        }
    }

    @Override
    public String deleteSchedule(String name) {
        schedulerClient.deleteSchedule(DeleteScheduleRequest.builder()
                .name(name)
                .groupName("default")
                .build());
        return "Deletado com sucesso";
    }
}

package com.example.schedulerapi.service;

import com.example.schedulerapi.CreateScheduleDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import software.amazon.awssdk.services.scheduler.model.CreateScheduleRequest;

public interface ScheduleService {
    String createSchedule(CreateScheduleDto dto) throws JsonProcessingException;
    String deleteSchedule(String name);
}


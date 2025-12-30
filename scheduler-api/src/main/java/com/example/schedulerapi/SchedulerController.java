package com.example.schedulerapi;

import com.example.schedulerapi.service.ScheduleService;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/schedules")
public class SchedulerController {

    private final ScheduleService scheduleService;

    public SchedulerController(ScheduleService scheduleService) {
        this.scheduleService = scheduleService;
    }

    @PostMapping
    public String create(@RequestBody CreateScheduleDto dto) throws JsonProcessingException {
        return scheduleService.createSchedule(dto);
    }

    @DeleteMapping("/{name}")
    public String delete(@PathVariable String name) {
        return scheduleService.deleteSchedule(name);
    }
}

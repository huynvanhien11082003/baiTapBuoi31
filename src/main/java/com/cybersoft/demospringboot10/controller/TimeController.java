package com.cybersoft.demospringboot10.controller;

import com.cybersoft.demospringboot10.entity.TimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
// Bài 2
@RestController
@RequestMapping("/time")
public class TimeController {

    private TimeService timeService;
    @Autowired
    public TimeController(TimeService timeService) {
        this.timeService = timeService;
    }
    @GetMapping
    public String getTime()
    {
        return timeService.getTime();
    }
}

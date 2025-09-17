package com.cybersoft.demospringboot10.entity;

import java.time.LocalDateTime;
// Bài 2
public class TimeService {
    public String getTime() {
        return LocalDateTime.now().toString();
    }
}

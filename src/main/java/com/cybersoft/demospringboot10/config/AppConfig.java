package com.cybersoft.demospringboot10.config;

import com.cybersoft.demospringboot10.entity.CalculatorService;
import com.cybersoft.demospringboot10.entity.TimeService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//Bài 2
@Configuration
public class AppConfig {
    @Bean
    public TimeService timeService() {
        return new TimeService();
    }
    @Bean
    public CalculatorService calculatorService() {
        return new CalculatorService();
    }
}

package com.cybersoft.demospringboot10.controller;

import com.cybersoft.demospringboot10.entity.C;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class GreetingController {

    private C ClassC;
    @Autowired
    public  GreetingController(C ClassC){
        this.ClassC=ClassC;
    }
    @RequestMapping(value = "/greet", method = RequestMethod.GET)
    public String sayHello(@RequestParam String name)
    {
        return ClassC.sayHello(name);
    }
}

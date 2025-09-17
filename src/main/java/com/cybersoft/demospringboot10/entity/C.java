package com.cybersoft.demospringboot10.entity;

import org.springframework.stereotype.Service;

@Service
public class C {
    public String sayHello(String name) {
        return "Hello " + name;
    }
}

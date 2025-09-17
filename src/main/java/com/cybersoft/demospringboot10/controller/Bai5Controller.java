package com.cybersoft.demospringboot10.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/welcome")
public class Bai5Controller {
    @GetMapping("/{name}")
    public ResponseEntity<String> getWelcomeParam(@PathVariable String name, @RequestParam String lang){
        if("vn".equals(lang)){
            return ResponseEntity.ok("Xin chào, "+name);
        }
        return ResponseEntity.ok("Welcome, "+name);
    }
}

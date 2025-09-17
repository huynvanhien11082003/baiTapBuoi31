package com.cybersoft.demospringboot10.controller;

import com.cybersoft.demospringboot10.entity.SoNguyen;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sum")
public class Bai3Controller {
    @GetMapping
    public ResponseEntity<String> tongSoNguyen(@RequestParam int soA, @RequestParam int soB){
        int ketQua = soA + soB;
        return  ResponseEntity.ok("Tổng 2 số : " + ketQua);
    }
}

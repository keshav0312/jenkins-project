package com.example.calculator.controller;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class CalculatorController {


    @GetMapping("/add")
    public int add(
            @RequestParam int a,
            @RequestParam int b) {

        return a + b;
    }
}
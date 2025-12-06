package com.ds.calc.controller;

import com.ds.calc.service.CalculatorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/calc")
@RequiredArgsConstructor
public class CalculatorController {

    private final CalculatorService calculatorService;

    @GetMapping("/sum")
    public ResponseEntity<Double> sum(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(calculatorService.sum(a, b));
    }

    @GetMapping("/min")
    public ResponseEntity<Double> min(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(calculatorService.min(a, b));
    }

    @GetMapping("/divide")
    public ResponseEntity<Double> divide(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(calculatorService.divide(a, b));
    }

    @GetMapping("/times")
    public ResponseEntity<Double> times(@RequestParam double a, @RequestParam double b) {
        return ResponseEntity.ok(calculatorService.times(a, b));
    }
}
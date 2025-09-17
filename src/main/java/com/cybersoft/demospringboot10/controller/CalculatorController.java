    package com.cybersoft.demospringboot10.controller;

    import com.cybersoft.demospringboot10.entity.CalculatorService;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/calc")
    public class CalculatorController {
        private final CalculatorService calcService;
        public CalculatorController(CalculatorService calcService) {
            this.calcService = calcService;
        }

        @GetMapping("/add")
        public ResponseEntity<String> add(@RequestParam int a, @RequestParam int b) {
            return ResponseEntity.ok("Tổng hai số: " + calcService.add(a,b));
        }
        @GetMapping("/subtract")
        public ResponseEntity<String> sub(@RequestParam int a, @RequestParam int b) {
            return ResponseEntity.ok("Hiệu hai số: " + calcService.subtract(a,b));
        }
        @GetMapping("/multiply")
        public ResponseEntity<String> mul(@RequestParam int a, @RequestParam int b) {
            return ResponseEntity.ok("Nhân hai số: " + calcService.multiply(a,b));
        }
        @GetMapping("/divide")
        public ResponseEntity<String> divide(@RequestParam int a, @RequestParam int b) {
            return ResponseEntity.ok("Chia hai số: " + calcService.divide(a,b)  );
        }


    }

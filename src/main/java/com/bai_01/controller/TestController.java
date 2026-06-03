    package com.bai_01.controller;

    import org.springframework.web.bind.annotation.*;

    @RestController
    @RequestMapping("/api/test")
    public class TestController {

        @GetMapping
        public String hello() {
            return "Protected API";
        }
    }
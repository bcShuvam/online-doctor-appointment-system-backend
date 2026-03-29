package com.bic.collaborative.development.online_doctor_appointment_system_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class HelloController {
    @GetMapping
    public String hello() {
        return "<h1>Hello World</h1>";
    }
}

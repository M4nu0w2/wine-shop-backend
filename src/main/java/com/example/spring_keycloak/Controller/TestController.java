package com.example.spring_keycloak.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/public/hello")
    public String publicHello() {
        return "Ciao a tutti!";
    }

    @GetMapping("/api/user/hello")
    public String userHello() {
        return "Ciao USER!";
    }

    @GetMapping("/api/admin/hello")
    public String adminHello() {
        return "Ciao ADMIN!";
    }
}

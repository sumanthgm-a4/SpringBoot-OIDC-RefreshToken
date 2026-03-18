package com.sum.oidc_jwt_refreshtoken.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Hello from home()";
    }

    @GetMapping("/secured")
    public String secured() {
        return "Hello from secured()";
    }

}

package com.example.demoonee.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controllerist {

    @GetMapping
    public String getdata() {
        return "hello from intellij";
    }

    @GetMapping("/git-test")
public String gitTest() {
    return "New method added by teammate!";
}
}


package com.restroone.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController  // ye class requests ka jawab degi.
public class HelloController {

    @GetMapping("/api/hello")
    public String hello() {
        return "RestroOne backend chal raha hai!";
    }
}
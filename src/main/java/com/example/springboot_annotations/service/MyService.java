package com.example.springboot_annotations.service;

import org.springframework.stereotype.Service;

@Service
public class MyService {
    public String hello() {
        return "Hello service";
    }
}

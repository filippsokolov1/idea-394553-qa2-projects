package com.example.qa.c04_service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class AttributeService {

    private final Map<String, Object> values = new HashMap<>();

    // Target B
    @Value("#{systemProperties['user.home']}")
    private String home;

    public void fill() {
        // Target A
        values.put("serviceKey", 42);
    }
}

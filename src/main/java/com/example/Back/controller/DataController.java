package com.example.demo.controller;

import com.example.demo.dto.DateRangeDto;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api")
public class DataController {

    @PutMapping("/data")
    public Map<String, Integer> handleDateRange(@RequestBody DateRangeDto dateRange) {
        System.out.println("StartDate: " + dateRange.getStartDate());
        System.out.println("EndDate: " + dateRange.getEndDate());

        // Mock processing logic
        int completed = (int) (Math.random() * 100);
        int remaining = 100 - completed;

        Map<String, Integer> response = new HashMap<>();
        response.put("completed", completed);
        response.put("remaining", remaining);

        return response;
    }
}

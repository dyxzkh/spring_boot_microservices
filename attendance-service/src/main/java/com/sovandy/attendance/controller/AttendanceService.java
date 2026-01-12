package com.sovandy.attendance.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;

@RestController
@RequestMapping("/attendance")
public class AttendanceService {

    @GetMapping("/index")
    public HashMap<String, Object> Index(){
        HashMap<String, Object> response = new HashMap<>();
        response.put("status", "success");
        return response;
    }
}

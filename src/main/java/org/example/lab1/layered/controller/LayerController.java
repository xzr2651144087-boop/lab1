package org.example.lab1.layered.controller;

import org.example.lab1.layered.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class LayerController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/layer/compare")
    public Map<String, String> compare(String id1, String id2) {
        Map<String, String> result = new HashMap<>();
        result.put("message", studentService.compareAge(id1, id2));
        return result;
    }
}

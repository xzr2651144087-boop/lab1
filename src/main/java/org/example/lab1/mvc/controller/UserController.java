package org.example.lab1.mvc.controller;

import org.example.lab1.mvc.entity.User;
import org.example.lab1.mvc.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/user/showUser")
    public Map<String, Object> showUser(String id) {
        Map<String, Object> map = new HashMap<>();
        User user = userService.findById(id);
        map.put("found", user != null);
        map.put("user", user);
        return map;
    }
}

package org.example.lab1.mvc.service;

import org.example.lab1.mvc.entity.User;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserService {
    private static final Map<String, User> userMap = new HashMap<>();

    static {
        userMap.put("2016001", new User("2016001", "\u5f20\u4e09", 22));
        userMap.put("2016002", new User("2016002", "\u674e\u56db", 23));
        userMap.put("2016003", new User("2016003", "\u738b\u4e94", 21));
    }

    public User findById(String id) {
        return userMap.get(id);
    }
}

package org.example.lab1.layered.dao;

import org.example.lab1.layered.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class StudentDao {
    private static final Map<String, Student> studentMap = new HashMap<>();

    static {
        studentMap.put("2016001", new Student("2016001", "\u5f20\u4e09", 22));
        studentMap.put("2016002", new Student("2016002", "\u674e\u56db", 23));
        studentMap.put("2016003", new Student("2016003", "\u738b\u4e94", 21));
    }

    public Student findById(String id) {
        return studentMap.get(id);
    }
}

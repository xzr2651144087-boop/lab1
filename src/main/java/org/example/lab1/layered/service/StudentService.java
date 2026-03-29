package org.example.lab1.layered.service;

import org.example.lab1.layered.dao.StudentDao;
import org.example.lab1.layered.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    @Autowired
    private StudentDao studentDao;

    public String compareAge(String id1, String id2) {
        Student s1 = studentDao.findById(id1);
        Student s2 = studentDao.findById(id2);

        if (s1 == null || s2 == null) {
            return "\u672a\u627e\u5230\u5bf9\u5e94\u5b66\u53f7\u7684\u5b66\u751f\u4fe1\u606f\uff0c\u8bf7\u68c0\u67e5\u540e\u91cd\u8bd5\u3002";
        }

        if (s1.getAge() > s2.getAge()) {
            return String.format("%s(%s)\u5e74\u9f84\u4e3a%d\uff0c%s(%s)\u5e74\u9f84\u4e3a%d\uff0c%s\u7684\u5e74\u9f84\u66f4\u5927\u3002",
                    s1.getName(), s1.getId(), s1.getAge(),
                    s2.getName(), s2.getId(), s2.getAge(),
                    s1.getName());
        }

        if (s1.getAge() < s2.getAge()) {
            return String.format("%s(%s)\u5e74\u9f84\u4e3a%d\uff0c%s(%s)\u5e74\u9f84\u4e3a%d\uff0c%s\u7684\u5e74\u9f84\u66f4\u5927\u3002",
                    s1.getName(), s1.getId(), s1.getAge(),
                    s2.getName(), s2.getId(), s2.getAge(),
                    s2.getName());
        }

        return String.format("%s(%s)\u5e74\u9f84\u4e3a%d\uff0c%s(%s)\u5e74\u9f84\u4e3a%d\uff0c\u4e24\u4eba\u7684\u5e74\u9f84\u4e00\u6837\u5927\u3002",
                s1.getName(), s1.getId(), s1.getAge(),
                s2.getName(), s2.getId(), s2.getAge());
    }
}

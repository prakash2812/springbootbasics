package com.example.repository;

import com.example.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;

@Repository
public class StudentRepository {
    private Map<Long, Student> studentMap;

    public StudentRepository() {
        this.studentMap = new HashMap<>();
    }

    public Student save(Student student) {
        studentMap.put(student.getId(), student);
        return student;
    }

    public Student findById(Long id) {
        return studentMap.get(id);
    }

    public Map<Long, Student> findAll() {
        return studentMap;
    }

    public boolean deleteById(Long id) {
        return studentMap.remove(id) != null;
    }
}

package com.jieyan.service;

import com.jieyan.pojo.PageResult;
import com.jieyan.pojo.Student;
import com.jieyan.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    void deleteByIds(List<Integer> ids);

    void save(Student student);

    Student getInfo(Integer id);

    void update(Student student);

    void updateViolation(Integer id, Short score);
}

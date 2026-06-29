package com.jieyan.controller;

import com.jieyan.anno.Log;
import com.jieyan.pojo.PageResult;
import com.jieyan.pojo.Result;
import com.jieyan.pojo.Student;
import com.jieyan.pojo.StudentQueryParam;
import com.jieyan.service.StudentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
@Slf4j
public class StudentController {

    @Autowired
    private StudentService studentService;

    /**
     * 分页查询
     */
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam) {
        log.info("查询全部学生数据: {}", studentQueryParam);
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 删除学员
     */
    @Log
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids) {
        log.info("删除学员: {}", ids);
        studentService.deleteByIds(ids);
        return Result.success();
    }

    /**
     * 新增学员
     */
    @Log
    @PostMapping
    public Result add(@RequestBody Student student) {
        log.info("新增学员: {}", student);
        studentService.save(student);
        return Result.success();
    }

    /**
     * 根据id查询学员
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("查询学员: {}", id);
        Student student = studentService.getInfo(id);
        return Result.success(student);
    }

    /**
     * 修改学员信息
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Student student) {
        log.info("修改学员数据:{}", student);
        studentService.update(student);
        return Result.success();
    }

    @Log
    @PutMapping("/violation/{id}/{score}")
    public Result updateViolation(@PathVariable Integer id, @PathVariable Short score) {
        log.info("修改学员违纪信息:{}", id);
        studentService.updateViolation(id, score);
        return Result.success();
    }
}

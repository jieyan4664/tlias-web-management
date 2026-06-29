package com.jieyan.controller;


import com.jieyan.anno.Log;
import com.jieyan.pojo.Emp;
import com.jieyan.pojo.EmpQueryParam;
import com.jieyan.pojo.PageResult;
import com.jieyan.pojo.Result;
import com.jieyan.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * 员工管理
 */
@Slf4j
@RestController
@RequestMapping("/emps")
public class EmpController {

    @Autowired
    private EmpService empService;


    /**
     * 分页查询
     */
    @GetMapping
    public Result page(EmpQueryParam empQueryParam) {
        log.info("分页请求参数:{}", empQueryParam);
        PageResult<Emp> pageResult = empService.page(empQueryParam);
        return Result.success(pageResult);
    }

    /**
     * 新增员工
     */
    @Log
    @PostMapping
    public Result Save(@RequestBody Emp emp) throws Exception {
        log.info("保存员工数据:{}", emp);
        empService.save(emp);
        return Result.success();
    }

    /**
     * 删除员工
     */
    @Log
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("删除员工数据:{}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /**
     * 根据id查询员工
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("根据id查询员工:{}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    /**
     * 根据id修改员工信息
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("修改员工数据:{}", emp);
        empService.update(emp);
        return Result.success();
    }

    /**
     * 查询员工列表
     */
    @GetMapping("/list")
    public Result list() {
        log.info("查询员工列表");
        List<Emp> list = empService.list();
        return Result.success(list);
    }
}

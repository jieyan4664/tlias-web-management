package com.jieyan.controller;

import com.jieyan.anno.Log;
import com.jieyan.pojo.Dept;
import com.jieyan.pojo.Result;
import com.jieyan.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/depts")
public class DeptController {

    @Autowired
    private DeptService deptService;

    @GetMapping
    public Result list() {
        //System.out.println("查询全部部门数据: ");
        log.info("查询全部部门数据: ");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    @Log
    @DeleteMapping
    public Result delete( Integer id) {
//        System.out.println("删除部门数据: " + id);
        log.info("删除部门数据: {}", id );
        deptService.deleteById(id);
        return Result.success();
    }

    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept) {
//        System.out.println("新增部门: " + dept);
        log.info("新增部门: {}", dept);
        deptService.add(dept);
        return Result.success();
    }

    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
//        System.out.println("根据id查询部门: " + id);
        log.info("根据id查询部门: {}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept) {
//        System.out.println("修改部门: " + dept);
        log.info("修改部门: {}", dept);
        deptService.update(dept);
        return Result.success();
    }
}

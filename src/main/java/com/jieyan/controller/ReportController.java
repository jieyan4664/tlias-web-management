package com.jieyan.controller;

import com.jieyan.pojo.ClazzOption;
import com.jieyan.pojo.JobOption;
import com.jieyan.pojo.Result;
import com.jieyan.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/report")
@Slf4j
public class ReportController {

    @Autowired
    private ReportService reportService;

    @GetMapping("/empJobData")
    public Result getEmpJobData() {
        log.info("生成员工职位统计数据");
        JobOption jobOption = reportService.getEmpJobData();
        return Result.success(jobOption);
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData() {
        log.info("生成员工性别统计数据");
        List<Map> genderList =  reportService.getEmpGenderData();
        return Result.success(genderList);
    }

    @GetMapping("/studentDegreeData")
    public Result getStudentDegreeData() {
        log.info("生成学员学历统计数据");
        List<Map> degreeList =  reportService.getStudentDegreeData();
        return Result.success(degreeList);
    }

    @GetMapping("/studentCountData")
    public Result getStudentCountData() {
        log.info("生成学员统计数据");
        ClazzOption clazzOption =  reportService.getStudentCountData();
        return Result.success(clazzOption);
    }


}

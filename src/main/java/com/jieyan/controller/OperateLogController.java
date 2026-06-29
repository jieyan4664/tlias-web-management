package com.jieyan.controller;

import com.jieyan.pojo.*;
import com.jieyan.service.OperateLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/log")
@Slf4j
public class OperateLogController {

    @Autowired
    private OperateLogService operateLogService;
    @RequestMapping("/page")
    public Result page(OperateLogQueryParam operateLogQueryParam) {
        log.info("查询操作日志列表");
        PageResult<OperateLog> pageResult = operateLogService.page(operateLogQueryParam);
        return Result.success(pageResult);
    }
}

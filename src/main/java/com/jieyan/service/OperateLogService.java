package com.jieyan.service;


import com.jieyan.pojo.OperateLog;
import com.jieyan.pojo.OperateLogQueryParam;
import com.jieyan.pojo.PageResult;

public interface OperateLogService {

    PageResult<OperateLog> page(OperateLogQueryParam operateLogQueryParam);
}

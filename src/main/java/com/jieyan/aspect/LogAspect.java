package com.jieyan.aspect;

import com.alibaba.fastjson2.JSON;
import com.jieyan.anno.Log;
import com.jieyan.context.UserContext;
import com.jieyan.mapper.OperateLogMapper;
import com.jieyan.pojo.OperateLog;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class LogAspect {

    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.jieyan.anno.Log)")
    public Object recordLog(ProceedingJoinPoint joinPoint) throws Throwable {
        // 记录开始时间
        long beginTime = System.currentTimeMillis();

        // 执行目标方法
        Object result = joinPoint.proceed();

        // 记录结束时间
        long endTime = System.currentTimeMillis();

        // 记录方法执行耗时
        Long costTime = endTime - beginTime;

        // 异步记录操作日志
        try {
            saveLogAsync(joinPoint, result, costTime);
        } catch (Exception e) {
            log.error("记录操作日志失败", e);
        }

        return result;
    }

    /**
     * 异步保存操作日志
     */
    @Async
    public void saveLogAsync(ProceedingJoinPoint joinPoint, Object result, Long costTime) {
        saveLog(joinPoint, result, costTime);
    }

    /**
     * 保存操作日志
     */
    private void saveLog(ProceedingJoinPoint joinPoint, Object result, Long costTime) {
        // 从ThreadLocal中获取当前用户ID
        Integer operateEmpId = UserContext.getCurrentUserId();

        // 构建操作日志对象
        OperateLog operateLog = new OperateLog();
        operateLog.setOperateEmpId(operateEmpId);
        operateLog.setOperateTime(LocalDateTime.now());
        operateLog.setClassName(joinPoint.getTarget().getClass().getName());
        operateLog.setMethodName(joinPoint.getSignature().getName());
        operateLog.setMethodParams(Arrays.toString(joinPoint.getArgs()));
        operateLog.setReturnValue(JSON.toJSONString(result));
        operateLog.setCostTime(costTime);

        // 插入数据库
        operateLogMapper.insert(operateLog);

        log.debug("操作日志记录成功: {}", operateLog);
    }
}

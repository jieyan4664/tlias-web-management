package com.jieyan.exception;

import com.jieyan.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;

@Slf4j
@RestControllerAdvice
public class GlobalExceptonHandler {
    @ExceptionHandler(Exception.class)
    public Result error(Exception e) {
        log.error("异常信息:{}", e.getMessage());
        return Result.error("操作失败");
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public Result error(DuplicateKeyException e) {
        log.error("唯一约束冲突:{}", e.getMessage());
        String message = e.getMessage();
        int i = message.lastIndexOf("Duplicate entry");
        String msg = message.substring(i);
        String[] arr = msg.split(" ");
        return Result.error("操作失败, " + arr[2] + "已存在");
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public Result error(DataIntegrityViolationException e) {
        log.error("数据完整性 violation:{}", e.getMessage());
        if (e.getMessage() != null && e.getMessage().contains("doesn't have a default value")) {
            return Result.error("操作失败，班级不能为空");
        }
        return Result.error("数据完整性校验失败");
    }
}

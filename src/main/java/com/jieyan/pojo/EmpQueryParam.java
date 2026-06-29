package com.jieyan.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * 员工查询参数封装类
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpQueryParam {
    /**
     * 当前页码
     */
    private Integer page = 1;
    
    /**
     * 每页记录数
     */
    private Integer pageSize = 10;
    
    /**
     * 姓名
     */
    private String name;
    
    /**
     * 性别
     */
    private Integer gender;
    
    /**
     * 入职开始日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;
    
    /**
     * 入职结束日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;
}

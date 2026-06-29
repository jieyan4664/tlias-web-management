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
public class ClazzQueryParam {
    /**
     * 当前页码
     */
    private Integer page = 1;

    /**
     * 每页记录数
     */
    private Integer pageSize = 10;

    /**
     * 班级名称
     */
    private String name;

    /**
     * 开课日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate begin;

    /**
     * 结课日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate end;

}

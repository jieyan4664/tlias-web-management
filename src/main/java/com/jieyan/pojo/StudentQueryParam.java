package com.jieyan.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentQueryParam {
    private String name;

    private Integer clazzId;

    private Integer degree;

    private Integer page;

    private Integer pageSize;
}

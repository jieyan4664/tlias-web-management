package com.jieyan.service;

import com.jieyan.pojo.Emp;
import com.jieyan.pojo.EmpQueryParam;
import com.jieyan.pojo.LoginInfo;
import com.jieyan.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService {

    public PageResult<Emp> page(EmpQueryParam empQueryParam);

    void save(Emp emp) throws Exception;

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    List<Emp> list();

    LoginInfo login(Emp emp);
}

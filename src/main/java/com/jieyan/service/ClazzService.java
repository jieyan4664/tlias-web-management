package com.jieyan.service;


import com.jieyan.pojo.*;

import java.util.List;

public interface ClazzService {

    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam);

    void deleteById(Integer id);

    void insert(Clazz clazz);

    Clazz getInfo(Integer id);

    void update(Clazz clazz);

    List<Clazz> list();
}

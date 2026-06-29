package com.jieyan.mapper;

import com.jieyan.pojo.Clazz;
import com.jieyan.pojo.ClazzQueryParam;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ClazzMapper {
    public List<Clazz> page(ClazzQueryParam clazzQueryParam);

    @Delete("delete from clazz where id=#{id}")
    void deleteById(Integer id);

    void insert(Clazz clazz);

    @Select("select * from clazz where id=#{id}")
    Clazz getInfo(Integer id);

    void update(Clazz clazz);

    @Select("select * from clazz")
    List<Clazz> list();
}

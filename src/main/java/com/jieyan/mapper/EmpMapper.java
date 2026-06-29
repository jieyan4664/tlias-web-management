package com.jieyan.mapper;

import com.jieyan.pojo.Emp;
import com.jieyan.pojo.EmpQueryParam;
import com.jieyan.pojo.LoginInfo;
import org.apache.ibatis.annotations.*;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

/**
 * 员工管理
 */
@Mapper
public interface EmpMapper {
    void deleteByIds(List<Integer> ids) ;
    /**
     * 原始方法
     */
//    @Select("select count(*) from emp e left join dept d on e.id = d.id")
//    public Long count();
//
//    @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time" +
//            " limit #{start}, #{pageSize}")
//    public List<Emp> list(@Param("start") Integer start, @Param("pageSize") Integer pageSize);

    /**
     * 使用PageHelper插件进行分页
     */
//    @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time")
    public List<Emp> list(EmpQueryParam empQueryParam);

    @Select("select name, id  from emp")
    public List<Emp> masterList();

    /**
     * 新增员工
     */
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time)" +
            " values(#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void insert(Emp emp);

    /**
     * 获取员工信息
     */
    Emp getInfo(Integer id);

    /**
     * 修改员工信息
     */
    void updateById(Emp emp);

    /**
     * 统计员工职位人数
     */
     List<Map<String, Object>> countEmpJobData();

     /**
      * 统计员工性别人数
      */
      List<Map> countEmpGenderData();

      /**
      * 登录
      */
      @Select("select id, username, name from emp where username = #{username} and password = #{password}")
      Emp selectByUserNameAndPassword(Emp emp);
}

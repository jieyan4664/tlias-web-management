package com.jieyan.mapper;

import com.jieyan.pojo.JobOption;
import com.jieyan.pojo.Student;
import com.jieyan.pojo.StudentQueryParam;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;


import java.util.List;
import java.util.Map;

@Mapper
public interface StudentMapper {

    @Select("select * from student where id = #{id}")
    Student getInfo(Integer id);

    List<Student> page(StudentQueryParam studentQueryParam);

    void deleteByIds(List<Integer> ids);

    void save(Student student);

    void update(Student student);

    @Update("update student set violation_count = violation_count + 1, violation_score = violation_score + #{score} where id = #{id}")
    void updateViolation(Integer id, Short score);

    List<Map> countStudentDegreeData();

    List<Map<String, Object>> countStudentData();
}

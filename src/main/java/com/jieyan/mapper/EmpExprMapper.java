package com.jieyan.mapper;

import com.jieyan.pojo.EmpExpr;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 员工工作经历
 */
@Mapper
public interface EmpExprMapper {

    void deleteByEmpIds(List<Integer> empIds);

    void insertBatch(List<EmpExpr> exprList);
}

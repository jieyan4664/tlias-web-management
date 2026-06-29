package com.jieyan.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.jieyan.mapper.EmpExprMapper;
import com.jieyan.mapper.EmpMapper;
import com.jieyan.pojo.*;
import com.jieyan.service.EmpLogService;
import com.jieyan.service.EmpService;
import com.jieyan.utlis.JwtUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
public class EmpServiceImpl implements EmpService {
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;

    /**
     * 原始方法
     */
//    @Override
//    public PageResult<Emp> page(Integer page, Integer pageSize) {
//        Long total = empMapper.count();
//        Integer start = (page - 1) * pageSize;
//        List<Emp> rows = empMapper.list(start, pageSize);
//        return new PageResult<Emp>(total, rows);
//    }

    /**
     * 使用 PageHelper 插件
     * 除了分页，多了几个查询条件
     */
    @Override
    public PageResult<Emp> page(EmpQueryParam empQueryParam) {
        PageHelper.startPage(empQueryParam.getPage(), empQueryParam.getPageSize());
        List<Emp> empList = empMapper.list(empQueryParam);
        Page<Emp> p = (Page<Emp>) empList;
        return new PageResult<Emp>(p.getTotal(), p.getResult());
    }

    /**
     * 新增员工
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void save(Emp emp) throws Exception{
        try {
            //补全基本信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.insert(emp);

            //保存员工工作经历
            List<EmpExpr> exprList = emp.getExprList();
            if(!CollectionUtils.isEmpty(exprList)) {
                exprList.forEach(empExpr -> {
                    empExpr.setEmpId(emp.getId());
                });
                empExprMapper.insertBatch(exprList);
                }
        } finally {
            //记录操作日志
            EmpLog empLog = new EmpLog(null, LocalDateTime.now(), "新增员工");
            empLogService.insertLog(empLog);
        }
    }

    /**
     * 删除员工
     */
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void delete(List<Integer> ids) {
        empMapper.deleteByIds(ids);
        empExprMapper.deleteByEmpIds(ids);
    }

    /**
     * 根据获取员工信息（点击编辑回显数据）
     */
    @Override
    public Emp getInfo(Integer id) {
        return empMapper.getInfo(id);
    }

    /**
     * 修改员工信息
     */
    @Override
    public void update(Emp emp) {
//        1. 根据id修改员工基本信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);

//        2. 根据id删除员工工作经历
        empExprMapper.deleteByEmpIds(Collections.singletonList(emp.getId()));
//        3. 添加新的员工工作经历
        List<EmpExpr> exprList = emp.getExprList();
        if(!CollectionUtils.isEmpty(exprList)) {
            exprList.forEach(empExpr -> {
                empExpr.setEmpId(emp.getId());
            });
            empExprMapper.insertBatch(exprList);
        }
    }

    /**
     * 获取所有员工信息（展开班主任列表）
     */
    @Override
    public List<Emp> list() {
        return empMapper.masterList();
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp e = empMapper.selectByUserNameAndPassword(emp);
        if (e != null) {
            // 生成JWT令牌
            Map<String, Object> claims = new HashMap<>();
            claims.put("id", e.getId());
            claims.put("username", e.getUsername());
            String token = JwtUtils.generateJwt(claims);
            
            log.info("员工登录成功: {}", e.getUsername());
            return new LoginInfo(e.getId(), e.getUsername(), e.getName(), token);
        }
        return null;
    }
}

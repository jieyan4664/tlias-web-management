package com.jieyan.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.jieyan.mapper.ClazzMapper;
import com.jieyan.pojo.*;
import com.jieyan.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;

    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        List<Clazz> clazzList = clazzMapper.page(clazzQueryParam);
        LocalDateTime now = LocalDateTime.now();
        for (Clazz clazz : clazzList) {
            clazz.setStatus(calculateStatus(clazz.getBeginDate(), clazz.getEndDate(), now));
        }
        Page<Clazz> p = (Page<Clazz>) clazzList;
        return new PageResult<Clazz>(p.getTotal(), p.getResult());
    }


    /**
     * 根据开课时间、结课时间和当前时间计算课程状态
     * @param beginDate 开课时间
     * @param endDate 结课时间
     * @param now 当前时间
     * @return 状态：0-未开始，1-进行中，2-已结束
     */
    private String calculateStatus(LocalDate beginDate, LocalDate endDate, LocalDateTime now) {
        if (now.toLocalDate().isBefore(beginDate)) {
            return "未开班"; // 未开始
        } else if (now.toLocalDate().isAfter(endDate)) {
            return "已结课"; // 已结束
        } else {
            return "在读"; // 进行中
        }
    }

    /**
     * 删除班级
     */
    @Override
    public void deleteById(Integer id) {
        clazzMapper.deleteById(id);
    }

    /**
     * 新增班级
     */
    @Override
    public void insert(Clazz clazz) {
        clazz.setCreateTime(LocalDateTime.now());
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }

    /**
     * 根据id查询班级（用于修改时回显数据）
     */
    @Override
    public Clazz getInfo(Integer id) {
        return clazzMapper.getInfo(id);
    }

    /**
     * 修改班级信息
     */
    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.update(clazz);
    }

    /**
     * 查询班级列表
     */
    @Override
    public List<Clazz> list() {
        return clazzMapper.list();
    }
}

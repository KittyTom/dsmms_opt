package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.DiseaseCourseMapper;
import com.org.dsmms.busi.settl.domain.DiseaseCourse;
import com.org.dsmms.busi.settl.service.IDiseaseCourseService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病程记录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class DiseaseCourseServiceImpl implements IDiseaseCourseService {
    @Autowired
    private DiseaseCourseMapper diseaseCourseMapper;

    /**
     * 查询病程记录信息
     *
     * @param diseaseCourseId 病程记录信息主键
     * @return 病程记录信息
     */
    @Override
    public DiseaseCourse selectDiseaseCourseByDiseaseCourseId(Long diseaseCourseId) {
        return diseaseCourseMapper.selectDiseaseCourseByDiseaseCourseId(diseaseCourseId);
    }

    /**
     * 查询病程记录信息列表
     *
     * @param diseaseCourse 病程记录信息
     * @return 病程记录信息
     */
    @Override
    public List<DiseaseCourse> selectDiseaseCourseList(DiseaseCourse diseaseCourse) {
        return diseaseCourseMapper.selectDiseaseCourseList(diseaseCourse);
    }

    /**
     * 新增病程记录信息
     *
     * @param diseaseCourse 病程记录信息
     * @return 结果
     */
    @Override
    public int insertDiseaseCourse(DiseaseCourse diseaseCourse) {
        diseaseCourse.setCreateTime(DateUtils.getNowDate());
        return diseaseCourseMapper.insertDiseaseCourse(diseaseCourse);
    }

    /**
     * 修改病程记录信息
     *
     * @param diseaseCourse 病程记录信息
     * @return 结果
     */
    @Override
    public int updateDiseaseCourse(DiseaseCourse diseaseCourse) {
        diseaseCourse.setUpdateTime(DateUtils.getNowDate());
        return diseaseCourseMapper.updateDiseaseCourse(diseaseCourse);
    }

    /**
     * 批量删除病程记录信息
     *
     * @param diseaseCourseIds 需要删除的病程记录信息主键
     * @return 结果
     */
    @Override
    public int deleteDiseaseCourseByDiseaseCourseIds(String diseaseCourseIds) {
        return diseaseCourseMapper.deleteDiseaseCourseByDiseaseCourseIds(Convert.toStrArray(diseaseCourseIds));
    }

    /**
     * 删除病程记录信息信息
     *
     * @param diseaseCourseId 病程记录信息主键
     * @return 结果
     */
    @Override
    public int deleteDiseaseCourseByDiseaseCourseId(Long diseaseCourseId) {
        return diseaseCourseMapper.deleteDiseaseCourseByDiseaseCourseId(diseaseCourseId);
    }
}

package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.DiseaseCourse;

/**
 * 病程记录信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IDiseaseCourseService {
    /**
     * 查询病程记录信息
     *
     * @param diseaseCourseId 病程记录信息主键
     * @return 病程记录信息
     */
    public DiseaseCourse selectDiseaseCourseByDiseaseCourseId(Long diseaseCourseId);

    /**
     * 查询病程记录信息列表
     *
     * @param diseaseCourse 病程记录信息
     * @return 病程记录信息集合
     */
    public List<DiseaseCourse> selectDiseaseCourseList(DiseaseCourse diseaseCourse);

    /**
     * 新增病程记录信息
     *
     * @param diseaseCourse 病程记录信息
     * @return 结果
     */
    public int insertDiseaseCourse(DiseaseCourse diseaseCourse);

    /**
     * 修改病程记录信息
     *
     * @param diseaseCourse 病程记录信息
     * @return 结果
     */
    public int updateDiseaseCourse(DiseaseCourse diseaseCourse);

    /**
     * 批量删除病程记录信息
     *
     * @param diseaseCourseIds 需要删除的病程记录信息主键集合
     * @return 结果
     */
    public int deleteDiseaseCourseByDiseaseCourseIds(String diseaseCourseIds);

    /**
     * 删除病程记录信息信息
     *
     * @param diseaseCourseId 病程记录信息主键
     * @return 结果
     */
    public int deleteDiseaseCourseByDiseaseCourseId(Long diseaseCourseId);
}

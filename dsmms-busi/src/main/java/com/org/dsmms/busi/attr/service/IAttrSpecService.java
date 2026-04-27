package com.org.dsmms.busi.attr.service;

import com.org.dsmms.busi.attr.domain.AttrSpec;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;

import java.util.List;

/**
 * 属性配置信息Service接口
 *
 * @author Captain
 * @date 2022-11-07
 */
public interface IAttrSpecService {
    /**
     * 查询属性配置信息
     *
     * @param attrId 属性配置信息主键
     * @return 属性配置信息
     */
    public AttrSpec selectAttrSpecByAttrId(Long attrId);

    /**
     * 查询属性配置信息列表
     *
     * @param attrSpec 属性配置信息
     * @return 属性配置信息集合
     */
    public List<AttrSpec> selectAttrSpecList(AttrSpec attrSpec);

    /**
     * 新增属性配置信息
     *
     * @param attrSpec 属性配置信息
     * @return 结果
     */
    public int insertAttrSpec(AttrSpec attrSpec);

    /**
     * 修改属性配置信息
     *
     * @param attrSpec 属性配置信息
     * @return 结果
     */
    public int updateAttrSpec(AttrSpec attrSpec);

    /**
     * 批量删除属性配置信息
     *
     * @param attrIds 需要删除的属性配置信息主键集合
     * @return 结果
     */
    public int deleteAttrSpecByAttrIds(String attrIds);

    /**
     * 删除属性配置信息信息
     *
     * @param attrId 属性配置信息主键
     * @return 结果
     */
    public int deleteAttrSpecByAttrId(Long attrId);

    public String qualityControl(MedicalHomePageVo medicalHomePageVo);
}

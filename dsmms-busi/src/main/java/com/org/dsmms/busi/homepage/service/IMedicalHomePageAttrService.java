package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedicalHomePageAttr;

import java.util.List;

/**
 * 病案首页加结算主单信息属性Service接口
 *
 * @author Captain
 * @date 2023-06-18
 */
public interface IMedicalHomePageAttrService {
    /**
     * 查询病案首页加结算主单信息属性
     *
     * @param medicalHomePageAttrId 病案首页加结算主单信息属性主键
     * @return 病案首页加结算主单信息属性
     */
    public MedicalHomePageAttr selectMedicalHomePageAttrByMedicalHomePageAttrId(Long medicalHomePageAttrId);

    /**
     * 查询病案首页加结算主单信息属性列表
     *
     * @param medicalHomePageAttr 病案首页加结算主单信息属性
     * @return 病案首页加结算主单信息属性集合
     */
    public List<MedicalHomePageAttr> selectMedicalHomePageAttrList(MedicalHomePageAttr medicalHomePageAttr);

    /**
     * 新增病案首页加结算主单信息属性
     *
     * @param medicalHomePageAttr 病案首页加结算主单信息属性
     * @return 结果
     */
    public int insertMedicalHomePageAttr(MedicalHomePageAttr medicalHomePageAttr);

    /**
     * 修改病案首页加结算主单信息属性
     *
     * @param medicalHomePageAttr 病案首页加结算主单信息属性
     * @return 结果
     */
    public int updateMedicalHomePageAttr(MedicalHomePageAttr medicalHomePageAttr);

    /**
     * 批量删除病案首页加结算主单信息属性
     *
     * @param medicalHomePageAttrIds 需要删除的病案首页加结算主单信息属性主键集合
     * @return 结果
     */
    public int deleteMedicalHomePageAttrByMedicalHomePageAttrIds(String medicalHomePageAttrIds);

    /**
     * 删除病案首页加结算主单信息属性信息
     *
     * @param medicalHomePageAttrId 病案首页加结算主单信息属性主键
     * @return 结果
     */
    public int deleteMedicalHomePageAttrByMedicalHomePageAttrId(Long medicalHomePageAttrId);
}

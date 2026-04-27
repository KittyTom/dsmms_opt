package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedicalHomePageAttrHis;

import java.util.List;

/**
 * 病案首页加结算主单信息属性历史Service接口
 *
 * @author Captain
 * @date 2023-06-18
 */
public interface IMedicalHomePageAttrHisService {
    /**
     * 查询病案首页加结算主单信息属性历史
     *
     * @param medicalHomePageAttrHisId 病案首页加结算主单信息属性历史主键
     * @return 病案首页加结算主单信息属性历史
     */
    public MedicalHomePageAttrHis selectMedicalHomePageAttrHisByMedicalHomePageAttrHisId(Long medicalHomePageAttrHisId);

    /**
     * 查询病案首页加结算主单信息属性历史列表
     *
     * @param medicalHomePageAttrHis 病案首页加结算主单信息属性历史
     * @return 病案首页加结算主单信息属性历史集合
     */
    public List<MedicalHomePageAttrHis> selectMedicalHomePageAttrHisList(MedicalHomePageAttrHis medicalHomePageAttrHis);

    /**
     * 新增病案首页加结算主单信息属性历史
     *
     * @param medicalHomePageAttrHis 病案首页加结算主单信息属性历史
     * @return 结果
     */
    public int insertMedicalHomePageAttrHis(MedicalHomePageAttrHis medicalHomePageAttrHis);

    /**
     * 修改病案首页加结算主单信息属性历史
     *
     * @param medicalHomePageAttrHis 病案首页加结算主单信息属性历史
     * @return 结果
     */
    public int updateMedicalHomePageAttrHis(MedicalHomePageAttrHis medicalHomePageAttrHis);

    /**
     * 批量删除病案首页加结算主单信息属性历史
     *
     * @param medicalHomePageAttrHisIds 需要删除的病案首页加结算主单信息属性历史主键集合
     * @return 结果
     */
    public int deleteMedicalHomePageAttrHisByMedicalHomePageAttrHisIds(String medicalHomePageAttrHisIds);

    /**
     * 删除病案首页加结算主单信息属性历史信息
     *
     * @param medicalHomePageAttrHisId 病案首页加结算主单信息属性历史主键
     * @return 结果
     */
    public int deleteMedicalHomePageAttrHisByMedicalHomePageAttrHisId(Long medicalHomePageAttrHisId);
}

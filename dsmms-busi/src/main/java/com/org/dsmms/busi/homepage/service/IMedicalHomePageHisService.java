package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedicalHomePageHis;

import java.util.List;

/**
 * 病案首页加结算主单历史信息Service接口
 *
 * @author Captain
 * @date 2022-12-23
 */
public interface IMedicalHomePageHisService {
    /**
     * 查询病案首页加结算主单历史信息
     *
     * @param medicalHomePageHisId 病案首页加结算主单历史信息主键
     * @return 病案首页加结算主单历史信息
     */
    public MedicalHomePageHis selectMedicalHomePageHisByMedicalHomePageHisId(Long medicalHomePageHisId);

    /**
     * 查询病案首页加结算主单历史信息列表
     *
     * @param medicalHomePageHis 病案首页加结算主单历史信息
     * @return 病案首页加结算主单历史信息集合
     */
    public List<MedicalHomePageHis> selectMedicalHomePageHisList(MedicalHomePageHis medicalHomePageHis);

    /**
     * 新增病案首页加结算主单历史信息
     *
     * @param medicalHomePageHis 病案首页加结算主单历史信息
     * @return 结果
     */
    public int insertMedicalHomePageHis(MedicalHomePageHis medicalHomePageHis);

    /**
     * 修改病案首页加结算主单历史信息
     *
     * @param medicalHomePageHis 病案首页加结算主单历史信息
     * @return 结果
     */
    public int updateMedicalHomePageHis(MedicalHomePageHis medicalHomePageHis);

    /**
     * 批量删除病案首页加结算主单历史信息
     *
     * @param medicalHomePageHisIds 需要删除的病案首页加结算主单历史信息主键集合
     * @return 结果
     */
    public int deleteMedicalHomePageHisByMedicalHomePageHisIds(String medicalHomePageHisIds);

    /**
     * 删除病案首页加结算主单历史信息信息
     *
     * @param medicalHomePageHisId 病案首页加结算主单历史信息主键
     * @return 结果
     */
    public int deleteMedicalHomePageHisByMedicalHomePageHisId(Long medicalHomePageHisId);
}

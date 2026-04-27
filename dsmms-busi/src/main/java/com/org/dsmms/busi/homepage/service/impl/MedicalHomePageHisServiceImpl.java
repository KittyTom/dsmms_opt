package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedicalHomePageHis;
import com.org.dsmms.busi.homepage.mapper.MedicalHomePageHisMapper;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页加结算主单历史信息Service业务层处理
 *
 * @author Captain
 * @date 2022-12-23
 */
@Service
public class MedicalHomePageHisServiceImpl implements IMedicalHomePageHisService {
    @Autowired
    private MedicalHomePageHisMapper medicalHomePageHisMapper;

    /**
     * 查询病案首页加结算主单历史信息
     *
     * @param medicalHomePageHisId 病案首页加结算主单历史信息主键
     * @return 病案首页加结算主单历史信息
     */
    @Override
    public MedicalHomePageHis selectMedicalHomePageHisByMedicalHomePageHisId(Long medicalHomePageHisId) {
        return medicalHomePageHisMapper.selectMedicalHomePageHisByMedicalHomePageHisId(medicalHomePageHisId);
    }

    /**
     * 查询病案首页加结算主单历史信息列表
     *
     * @param medicalHomePageHis 病案首页加结算主单历史信息
     * @return 病案首页加结算主单历史信息
     */
    @Override
    public List<MedicalHomePageHis> selectMedicalHomePageHisList(MedicalHomePageHis medicalHomePageHis) {
        return medicalHomePageHisMapper.selectMedicalHomePageHisList(medicalHomePageHis);
    }

    /**
     * 新增病案首页加结算主单历史信息
     *
     * @param medicalHomePageHis 病案首页加结算主单历史信息
     * @return 结果
     */
    @Override
    public int insertMedicalHomePageHis(MedicalHomePageHis medicalHomePageHis) {
        return medicalHomePageHisMapper.insertMedicalHomePageHis(medicalHomePageHis);
    }

    /**
     * 修改病案首页加结算主单历史信息
     *
     * @param medicalHomePageHis 病案首页加结算主单历史信息
     * @return 结果
     */
    @Override
    public int updateMedicalHomePageHis(MedicalHomePageHis medicalHomePageHis) {
        return medicalHomePageHisMapper.updateMedicalHomePageHis(medicalHomePageHis);
    }

    /**
     * 批量删除病案首页加结算主单历史信息
     *
     * @param medicalHomePageHisIds 需要删除的病案首页加结算主单历史信息主键
     * @return 结果
     */
    @Override
    public int deleteMedicalHomePageHisByMedicalHomePageHisIds(String medicalHomePageHisIds) {
        return medicalHomePageHisMapper.deleteMedicalHomePageHisByMedicalHomePageHisIds(Convert.toStrArray(medicalHomePageHisIds));
    }

    /**
     * 删除病案首页加结算主单历史信息信息
     *
     * @param medicalHomePageHisId 病案首页加结算主单历史信息主键
     * @return 结果
     */
    @Override
    public int deleteMedicalHomePageHisByMedicalHomePageHisId(Long medicalHomePageHisId) {
        return medicalHomePageHisMapper.deleteMedicalHomePageHisByMedicalHomePageHisId(medicalHomePageHisId);
    }
}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedicalHomePageAttrHis;
import com.org.dsmms.busi.homepage.mapper.MedicalHomePageAttrHisMapper;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageAttrHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页加结算主单信息属性历史Service业务层处理
 *
 * @author Captain
 * @date 2023-06-18
 */
@Service
public class MedicalHomePageAttrHisServiceImpl implements IMedicalHomePageAttrHisService {
    @Autowired
    private MedicalHomePageAttrHisMapper medicalHomePageAttrHisMapper;

    /**
     * 查询病案首页加结算主单信息属性历史
     *
     * @param medicalHomePageAttrHisId 病案首页加结算主单信息属性历史主键
     * @return 病案首页加结算主单信息属性历史
     */
    @Override
    public MedicalHomePageAttrHis selectMedicalHomePageAttrHisByMedicalHomePageAttrHisId(Long medicalHomePageAttrHisId) {
        return medicalHomePageAttrHisMapper.selectMedicalHomePageAttrHisByMedicalHomePageAttrHisId(medicalHomePageAttrHisId);
    }

    /**
     * 查询病案首页加结算主单信息属性历史列表
     *
     * @param medicalHomePageAttrHis 病案首页加结算主单信息属性历史
     * @return 病案首页加结算主单信息属性历史
     */
    @Override
    public List<MedicalHomePageAttrHis> selectMedicalHomePageAttrHisList(MedicalHomePageAttrHis medicalHomePageAttrHis) {
        return medicalHomePageAttrHisMapper.selectMedicalHomePageAttrHisList(medicalHomePageAttrHis);
    }

    /**
     * 新增病案首页加结算主单信息属性历史
     *
     * @param medicalHomePageAttrHis 病案首页加结算主单信息属性历史
     * @return 结果
     */
    @Override
    public int insertMedicalHomePageAttrHis(MedicalHomePageAttrHis medicalHomePageAttrHis) {
        return medicalHomePageAttrHisMapper.insertMedicalHomePageAttrHis(medicalHomePageAttrHis);
    }

    /**
     * 修改病案首页加结算主单信息属性历史
     *
     * @param medicalHomePageAttrHis 病案首页加结算主单信息属性历史
     * @return 结果
     */
    @Override
    public int updateMedicalHomePageAttrHis(MedicalHomePageAttrHis medicalHomePageAttrHis) {
        return medicalHomePageAttrHisMapper.updateMedicalHomePageAttrHis(medicalHomePageAttrHis);
    }

    /**
     * 批量删除病案首页加结算主单信息属性历史
     *
     * @param medicalHomePageAttrHisIds 需要删除的病案首页加结算主单信息属性历史主键
     * @return 结果
     */
    @Override
    public int deleteMedicalHomePageAttrHisByMedicalHomePageAttrHisIds(String medicalHomePageAttrHisIds) {
        return medicalHomePageAttrHisMapper.deleteMedicalHomePageAttrHisByMedicalHomePageAttrHisIds(Convert.toStrArray(medicalHomePageAttrHisIds));
    }

    /**
     * 删除病案首页加结算主单信息属性历史信息
     *
     * @param medicalHomePageAttrHisId 病案首页加结算主单信息属性历史主键
     * @return 结果
     */
    @Override
    public int deleteMedicalHomePageAttrHisByMedicalHomePageAttrHisId(Long medicalHomePageAttrHisId) {
        return medicalHomePageAttrHisMapper.deleteMedicalHomePageAttrHisByMedicalHomePageAttrHisId(medicalHomePageAttrHisId);
    }
}

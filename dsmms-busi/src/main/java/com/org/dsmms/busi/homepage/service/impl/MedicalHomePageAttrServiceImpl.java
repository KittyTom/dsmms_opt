package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedicalHomePageAttr;
import com.org.dsmms.busi.homepage.mapper.MedicalHomePageAttrMapper;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageAttrService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页加结算主单信息属性Service业务层处理
 *
 * @author Captain
 * @date 2023-06-18
 */
@Service
public class MedicalHomePageAttrServiceImpl implements IMedicalHomePageAttrService {
    @Autowired
    private MedicalHomePageAttrMapper medicalHomePageAttrMapper;

    /**
     * 查询病案首页加结算主单信息属性
     *
     * @param medicalHomePageAttrId 病案首页加结算主单信息属性主键
     * @return 病案首页加结算主单信息属性
     */
    @Override
    public MedicalHomePageAttr selectMedicalHomePageAttrByMedicalHomePageAttrId(Long medicalHomePageAttrId) {
        return medicalHomePageAttrMapper.selectMedicalHomePageAttrByMedicalHomePageAttrId(medicalHomePageAttrId);
    }

    /**
     * 查询病案首页加结算主单信息属性列表
     *
     * @param medicalHomePageAttr 病案首页加结算主单信息属性
     * @return 病案首页加结算主单信息属性
     */
    @Override
    public List<MedicalHomePageAttr> selectMedicalHomePageAttrList(MedicalHomePageAttr medicalHomePageAttr) {
        return medicalHomePageAttrMapper.selectMedicalHomePageAttrList(medicalHomePageAttr);
    }

    /**
     * 新增病案首页加结算主单信息属性
     *
     * @param medicalHomePageAttr 病案首页加结算主单信息属性
     * @return 结果
     */
    @Override
    public int insertMedicalHomePageAttr(MedicalHomePageAttr medicalHomePageAttr) {
        return medicalHomePageAttrMapper.insertMedicalHomePageAttr(medicalHomePageAttr);
    }

    /**
     * 修改病案首页加结算主单信息属性
     *
     * @param medicalHomePageAttr 病案首页加结算主单信息属性
     * @return 结果
     */
    @Override
    public int updateMedicalHomePageAttr(MedicalHomePageAttr medicalHomePageAttr) {
        return medicalHomePageAttrMapper.updateMedicalHomePageAttr(medicalHomePageAttr);
    }

    /**
     * 批量删除病案首页加结算主单信息属性
     *
     * @param medicalHomePageAttrIds 需要删除的病案首页加结算主单信息属性主键
     * @return 结果
     */
    @Override
    public int deleteMedicalHomePageAttrByMedicalHomePageAttrIds(String medicalHomePageAttrIds) {
        return medicalHomePageAttrMapper.deleteMedicalHomePageAttrByMedicalHomePageAttrIds(Convert.toStrArray(medicalHomePageAttrIds));
    }

    /**
     * 删除病案首页加结算主单信息属性信息
     *
     * @param medicalHomePageAttrId 病案首页加结算主单信息属性主键
     * @return 结果
     */
    @Override
    public int deleteMedicalHomePageAttrByMedicalHomePageAttrId(Long medicalHomePageAttrId) {
        return medicalHomePageAttrMapper.deleteMedicalHomePageAttrByMedicalHomePageAttrId(medicalHomePageAttrId);
    }
}

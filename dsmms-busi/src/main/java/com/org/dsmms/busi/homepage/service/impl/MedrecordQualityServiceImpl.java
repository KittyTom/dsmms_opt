package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedrecordQuality;
import com.org.dsmms.busi.homepage.mapper.MedrecordQualityMapper;
import com.org.dsmms.busi.homepage.service.IMedrecordQualityService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页质控信息Service业务层处理
 *
 * @author Captain
 * @date 2023-03-22
 */
@Service
public class MedrecordQualityServiceImpl implements IMedrecordQualityService {
    @Autowired
    private MedrecordQualityMapper medrecordQualityMapper;

    /**
     * 查询病案首页质控信息
     *
     * @param medrecordQualityId 病案首页质控信息主键
     * @return 病案首页质控信息
     */
    @Override
    public MedrecordQuality selectMedrecordQualityByMedrecordQualityId(Long medrecordQualityId) {
        return medrecordQualityMapper.selectMedrecordQualityByMedrecordQualityId(medrecordQualityId);
    }

    /**
     * 查询病案首页质控信息列表
     *
     * @param medrecordQuality 病案首页质控信息
     * @return 病案首页质控信息
     */
    @Override
    public List<MedrecordQuality> selectMedrecordQualityList(MedrecordQuality medrecordQuality) {
        return medrecordQualityMapper.selectMedrecordQualityList(medrecordQuality);
    }

    /**
     * 新增病案首页质控信息
     *
     * @param medrecordQuality 病案首页质控信息
     * @return 结果
     */
    @Override
    public int insertMedrecordQuality(MedrecordQuality medrecordQuality) {
        return medrecordQualityMapper.insertMedrecordQuality(medrecordQuality);
    }

    /**
     * 修改病案首页质控信息
     *
     * @param medrecordQuality 病案首页质控信息
     * @return 结果
     */
    @Override
    public int updateMedrecordQuality(MedrecordQuality medrecordQuality) {
        return medrecordQualityMapper.updateMedrecordQuality(medrecordQuality);
    }

    /**
     * 批量删除病案首页质控信息
     *
     * @param medrecordQualityIds 需要删除的病案首页质控信息主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordQualityByMedrecordQualityIds(String medrecordQualityIds) {
        return medrecordQualityMapper.deleteMedrecordQualityByMedrecordQualityIds(Convert.toStrArray(medrecordQualityIds));
    }

    /**
     * 删除病案首页质控信息信息
     *
     * @param medrecordQualityId 病案首页质控信息主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordQualityByMedrecordQualityId(Long medrecordQualityId) {
        return medrecordQualityMapper.deleteMedrecordQualityByMedrecordQualityId(medrecordQualityId);
    }

    @Override
    public void updatemedrecordQualityByHomepageId(MedrecordQuality medrecordQuality) {
        medrecordQualityMapper.updatemedrecordQualityByHomepageId(medrecordQuality);
    }

    @Override
    public void deleteMedrecordQualityByAdmissionNo(String admissionNo) {
        medrecordQualityMapper.deleteMedrecordQualityByAdmissionNo(admissionNo);
    }
}

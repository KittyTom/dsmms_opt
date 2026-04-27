package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedrecordDoctorInfo;
import com.org.dsmms.busi.homepage.mapper.MedrecordDoctorInfoMapper;
import com.org.dsmms.busi.homepage.service.IMedrecordDoctorInfoService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页医生信息Service业务层处理
 *
 * @author Captain
 * @date 2023-03-22
 */
@Service
public class MedrecordDoctorInfoServiceImpl implements IMedrecordDoctorInfoService {
    @Autowired
    private MedrecordDoctorInfoMapper medrecordDoctorInfoMapper;

    /**
     * 查询病案首页医生信息
     *
     * @param medrecordDoctorInfoId 病案首页医生信息主键
     * @return 病案首页医生信息
     */
    @Override
    public MedrecordDoctorInfo selectMedrecordDoctorInfoByMedrecordDoctorInfoId(Long medrecordDoctorInfoId) {
        return medrecordDoctorInfoMapper.selectMedrecordDoctorInfoByMedrecordDoctorInfoId(medrecordDoctorInfoId);
    }

    /**
     * 查询病案首页医生信息列表
     *
     * @param medrecordDoctorInfo 病案首页医生信息
     * @return 病案首页医生信息
     */
    @Override
    public List<MedrecordDoctorInfo> selectMedrecordDoctorInfoList(MedrecordDoctorInfo medrecordDoctorInfo) {
        return medrecordDoctorInfoMapper.selectMedrecordDoctorInfoList(medrecordDoctorInfo);
    }

    /**
     * 新增病案首页医生信息
     *
     * @param medrecordDoctorInfo 病案首页医生信息
     * @return 结果
     */
    @Override
    public int insertMedrecordDoctorInfo(MedrecordDoctorInfo medrecordDoctorInfo) {
        return medrecordDoctorInfoMapper.insertMedrecordDoctorInfo(medrecordDoctorInfo);
    }

    /**
     * 修改病案首页医生信息
     *
     * @param medrecordDoctorInfo 病案首页医生信息
     * @return 结果
     */
    @Override
    public int updateMedrecordDoctorInfo(MedrecordDoctorInfo medrecordDoctorInfo) {
        return medrecordDoctorInfoMapper.updateMedrecordDoctorInfo(medrecordDoctorInfo);
    }

    /**
     * 批量删除病案首页医生信息
     *
     * @param medrecordDoctorInfoIds 需要删除的病案首页医生信息主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordDoctorInfoByMedrecordDoctorInfoIds(String medrecordDoctorInfoIds) {
        return medrecordDoctorInfoMapper.deleteMedrecordDoctorInfoByMedrecordDoctorInfoIds(Convert.toStrArray(medrecordDoctorInfoIds));
    }

    /**
     * 删除病案首页医生信息信息
     *
     * @param medrecordDoctorInfoId 病案首页医生信息主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordDoctorInfoByMedrecordDoctorInfoId(Long medrecordDoctorInfoId) {
        return medrecordDoctorInfoMapper.deleteMedrecordDoctorInfoByMedrecordDoctorInfoId(medrecordDoctorInfoId);
    }

    @Override
    public void updateMedrecordDoctorInfoByHomepageId(MedrecordDoctorInfo medrecordDoctorInfo) {
        medrecordDoctorInfoMapper.updateMedrecordDoctorInfoByHomepageId(medrecordDoctorInfo);
    }

    @Override
    public void deleteMedrecordDoctorInfoByAdmissionNo(String admissionNo) {
        medrecordDoctorInfoMapper.deleteMedrecordDoctorInfoByAdmissionNo(admissionNo);
    }
}

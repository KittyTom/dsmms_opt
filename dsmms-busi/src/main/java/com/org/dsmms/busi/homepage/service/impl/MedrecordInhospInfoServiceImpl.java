package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedrecordInhospInfo;
import com.org.dsmms.busi.homepage.mapper.MedrecordInhospInfoMapper;
import com.org.dsmms.busi.homepage.service.IMedrecordInhospInfoService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页住院相关信息Service业务层处理
 *
 * @author Captain
 * @date 2023-05-05
 */
@Service
public class MedrecordInhospInfoServiceImpl implements IMedrecordInhospInfoService {
    @Autowired
    private MedrecordInhospInfoMapper medrecordInhospInfoMapper;

    /**
     * 查询病案首页住院相关信息
     *
     * @param medrecordInhospInfoId 病案首页住院相关信息主键
     * @return 病案首页住院相关信息
     */
    @Override
    public MedrecordInhospInfo selectMedrecordInhospInfoByMedrecordInhospInfoId(Long medrecordInhospInfoId) {
        return medrecordInhospInfoMapper.selectMedrecordInhospInfoByMedrecordInhospInfoId(medrecordInhospInfoId);
    }

    /**
     * 查询病案首页住院相关信息列表
     *
     * @param medrecordInhospInfo 病案首页住院相关信息
     * @return 病案首页住院相关信息
     */
    @Override
    public List<MedrecordInhospInfo> selectMedrecordInhospInfoList(MedrecordInhospInfo medrecordInhospInfo) {
        return medrecordInhospInfoMapper.selectMedrecordInhospInfoList(medrecordInhospInfo);
    }

    /**
     * 新增病案首页住院相关信息
     *
     * @param medrecordInhospInfo 病案首页住院相关信息
     * @return 结果
     */
    @Override
    public int insertMedrecordInhospInfo(MedrecordInhospInfo medrecordInhospInfo) {
        return medrecordInhospInfoMapper.insertMedrecordInhospInfo(medrecordInhospInfo);
    }

    /**
     * 修改病案首页住院相关信息
     *
     * @param medrecordInhospInfo 病案首页住院相关信息
     * @return 结果
     */
    @Override
    public int updateMedrecordInhospInfo(MedrecordInhospInfo medrecordInhospInfo) {
        return medrecordInhospInfoMapper.updateMedrecordInhospInfo(medrecordInhospInfo);
    }

    /**
     * 批量删除病案首页住院相关信息
     *
     * @param medrecordInhospInfoIds 需要删除的病案首页住院相关信息主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordInhospInfoByMedrecordInhospInfoIds(String medrecordInhospInfoIds) {
        return medrecordInhospInfoMapper.deleteMedrecordInhospInfoByMedrecordInhospInfoIds(Convert.toStrArray(medrecordInhospInfoIds));
    }

    /**
     * 删除病案首页住院相关信息信息
     *
     * @param medrecordInhospInfoId 病案首页住院相关信息主键
     * @return 结果
     */
    @Override
    public int deleteMedrecordInhospInfoByMedrecordInhospInfoId(Long medrecordInhospInfoId) {
        return medrecordInhospInfoMapper.deleteMedrecordInhospInfoByMedrecordInhospInfoId(medrecordInhospInfoId);
    }

    @Override
    public void deleteMedrecordInhospInfoByAdmissionNo(String admissionNo) {
        medrecordInhospInfoMapper.deleteMedrecordInhospInfoByAdmissionNo(admissionNo);
    }
}

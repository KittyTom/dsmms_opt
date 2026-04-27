package com.org.dsmms.busi.settl.service.impl;

import com.org.dsmms.busi.settl.domain.PatientInfoHis;
import com.org.dsmms.busi.settl.mapper.PatientInfoHisMapper;
import com.org.dsmms.busi.settl.service.IPatientInfoHisService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 患者基本信息历史Service业务层处理
 *
 * @author Captain
 * @date 2023-01-05
 */
@Service
public class PatientInfoHisServiceImpl implements IPatientInfoHisService {
    @Autowired
    private PatientInfoHisMapper patientInfoHisMapper;

    /**
     * 查询患者基本信息历史
     *
     * @param patientInfoHisId 患者基本信息历史主键
     * @return 患者基本信息历史
     */
    @Override
    public PatientInfoHis selectPatientInfoHisByPatientInfoHisId(Long patientInfoHisId) {
        return patientInfoHisMapper.selectPatientInfoHisByPatientInfoHisId(patientInfoHisId);
    }

    /**
     * 查询患者基本信息历史列表
     *
     * @param patientInfoHis 患者基本信息历史
     * @return 患者基本信息历史
     */
    @Override
    public List<PatientInfoHis> selectPatientInfoHisList(PatientInfoHis patientInfoHis) {
        return patientInfoHisMapper.selectPatientInfoHisList(patientInfoHis);
    }

    /**
     * 新增患者基本信息历史
     *
     * @param patientInfoHis 患者基本信息历史
     * @return 结果
     */
    @Override
    public int insertPatientInfoHis(PatientInfoHis patientInfoHis) {
        patientInfoHis.setCreateTime(DateUtils.getNowDate());
        return patientInfoHisMapper.insertPatientInfoHis(patientInfoHis);
    }

    /**
     * 修改患者基本信息历史
     *
     * @param patientInfoHis 患者基本信息历史
     * @return 结果
     */
    @Override
    public int updatePatientInfoHis(PatientInfoHis patientInfoHis) {
        patientInfoHis.setUpdateTime(DateUtils.getNowDate());
        return patientInfoHisMapper.updatePatientInfoHis(patientInfoHis);
    }

    /**
     * 批量删除患者基本信息历史
     *
     * @param patientInfoHisIds 需要删除的患者基本信息历史主键
     * @return 结果
     */
    @Override
    public int deletePatientInfoHisByPatientInfoHisIds(String patientInfoHisIds) {
        return patientInfoHisMapper.deletePatientInfoHisByPatientInfoHisIds(Convert.toStrArray(patientInfoHisIds));
    }

    /**
     * 删除患者基本信息历史信息
     *
     * @param patientInfoHisId 患者基本信息历史主键
     * @return 结果
     */
    @Override
    public int deletePatientInfoHisByPatientInfoHisId(Long patientInfoHisId) {
        return patientInfoHisMapper.deletePatientInfoHisByPatientInfoHisId(patientInfoHisId);
    }
}

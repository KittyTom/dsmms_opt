package com.org.dsmms.busi.settl.service;

import com.org.dsmms.busi.settl.domain.PatientInfoHis;

import java.util.List;

/**
 * 患者基本信息历史Service接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface IPatientInfoHisService {
    /**
     * 查询患者基本信息历史
     *
     * @param patientInfoHisId 患者基本信息历史主键
     * @return 患者基本信息历史
     */
    public PatientInfoHis selectPatientInfoHisByPatientInfoHisId(Long patientInfoHisId);

    /**
     * 查询患者基本信息历史列表
     *
     * @param patientInfoHis 患者基本信息历史
     * @return 患者基本信息历史集合
     */
    public List<PatientInfoHis> selectPatientInfoHisList(PatientInfoHis patientInfoHis);

    /**
     * 新增患者基本信息历史
     *
     * @param patientInfoHis 患者基本信息历史
     * @return 结果
     */
    public int insertPatientInfoHis(PatientInfoHis patientInfoHis);

    /**
     * 修改患者基本信息历史
     *
     * @param patientInfoHis 患者基本信息历史
     * @return 结果
     */
    public int updatePatientInfoHis(PatientInfoHis patientInfoHis);

    /**
     * 批量删除患者基本信息历史
     *
     * @param patientInfoHisIds 需要删除的患者基本信息历史主键集合
     * @return 结果
     */
    public int deletePatientInfoHisByPatientInfoHisIds(String patientInfoHisIds);

    /**
     * 删除患者基本信息历史信息
     *
     * @param patientInfoHisId 患者基本信息历史主键
     * @return 结果
     */
    public int deletePatientInfoHisByPatientInfoHisId(Long patientInfoHisId);
}

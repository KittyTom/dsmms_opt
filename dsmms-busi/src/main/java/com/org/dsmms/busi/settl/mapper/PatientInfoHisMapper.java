package com.org.dsmms.busi.settl.mapper;


import com.org.dsmms.busi.settl.domain.PatientInfoHis;

import java.util.List;

/**
 * 患者基本信息历史Mapper接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface PatientInfoHisMapper {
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
     * 删除患者基本信息历史
     *
     * @param patientInfoHisId 患者基本信息历史主键
     * @return 结果
     */
    public int deletePatientInfoHisByPatientInfoHisId(Long patientInfoHisId);

    /**
     * 批量删除患者基本信息历史
     *
     * @param patientInfoHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePatientInfoHisByPatientInfoHisIds(String[] patientInfoHisIds);
}

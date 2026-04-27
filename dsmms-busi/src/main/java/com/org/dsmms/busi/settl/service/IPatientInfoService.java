package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.PatientInfo;

/**
 * 患者基本信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IPatientInfoService {
    /**
     * 查询患者基本信息
     *
     * @param patientInfoId 患者基本信息主键
     * @return 患者基本信息
     */
    public PatientInfo selectPatientInfoByPatientInfoId(Long patientInfoId);

    /**
     * 查询患者基本信息列表
     *
     * @param patientInfo 患者基本信息
     * @return 患者基本信息集合
     */
    public List<PatientInfo> selectPatientInfoList(PatientInfo patientInfo);

    /**
     * 新增患者基本信息
     *
     * @param patientInfo 患者基本信息
     * @return 结果
     */
    public int insertPatientInfo(PatientInfo patientInfo);

    /**
     * 修改患者基本信息
     *
     * @param patientInfo 患者基本信息
     * @return 结果
     */
    public int updatePatientInfo(PatientInfo patientInfo);

    /**
     * 批量删除患者基本信息
     *
     * @param patientInfoIds 需要删除的患者基本信息主键集合
     * @return 结果
     */
    public int deletePatientInfoByPatientInfoIds(String patientInfoIds);

    /**
     * 删除患者基本信息信息
     *
     * @param patientInfoId 患者基本信息主键
     * @return 结果
     */
    public int deletePatientInfoByPatientInfoId(Long patientInfoId);

    /**
     * @description: 校验传递过来的对象数据
     * @Param : patientInfo
     * @Date: 2023/4/18 12:20
     * @Return: void
     */
    void checkPathentInfo(PatientInfo patientInfo);

    /**
     * @description: 通过patientId修改patientInfo对象
     * @Param : patientInfo
     * @Date: 2023/4/18 12:28
     * @Return: void
     */
    void updatePatientInfoByPatientId(PatientInfo patientInfo);

    /**
     * @description:记录数据状态
     * @Param : null
     * @Date: 2023/9/25 16:23
     * @Return: null
     */
    void updatePatientInfoStatus(Long patientInfoId, int statusCd);

    /**
     * @description:删除基础信息通过patientId
     * @Param : patientId
     * @Date: 2023/10/14 23:31
     * @Return: void
     */
    void deletePatientInfoByPatientId(String patientId);
}

package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.PatientInfo;
import org.apache.ibatis.annotations.Param;

/**
 * 患者基本信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface PatientInfoMapper {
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
     * 删除患者基本信息
     *
     * @param patientInfoId 患者基本信息主键
     * @return 结果
     */
    public int deletePatientInfoByPatientInfoId(Long patientInfoId);

    /**
     * 批量删除患者基本信息
     *
     * @param patientInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deletePatientInfoByPatientInfoIds(String[] patientInfoIds);

    void updatePatientInfoByPatientId(PatientInfo patientInfo);

    /**
     * @description:记录报文数量
     * @Param : patientInfoId
     * @Param : statusCd
     * @Date: 2023/9/25 16:24
     * @Return: void
     */
    void updatePatientInfoStatus(@Param("patientInfoId") Long patientInfoId, @Param("statusCd") int statusCd);

    /**
     * @description: 删除patientInfo通过patientId
     * @Param : patientId
     * @Date: 2023/10/14 23:31
     * @Return: void
     */
    void deletePatientInfoByPatientId(String patientId);
}

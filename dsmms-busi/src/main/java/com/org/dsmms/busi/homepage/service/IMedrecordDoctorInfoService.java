package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedrecordDoctorInfo;

import java.util.List;

/**
 * 病案首页医生信息Service接口
 *
 * @author Captain
 * @date 2023-03-22
 */
public interface IMedrecordDoctorInfoService {
    /**
     * 查询病案首页医生信息
     *
     * @param medrecordDoctorInfoId 病案首页医生信息主键
     * @return 病案首页医生信息
     */
    public MedrecordDoctorInfo selectMedrecordDoctorInfoByMedrecordDoctorInfoId(Long medrecordDoctorInfoId);

    /**
     * 查询病案首页医生信息列表
     *
     * @param medrecordDoctorInfo 病案首页医生信息
     * @return 病案首页医生信息集合
     */
    public List<MedrecordDoctorInfo> selectMedrecordDoctorInfoList(MedrecordDoctorInfo medrecordDoctorInfo);

    /**
     * 新增病案首页医生信息
     *
     * @param medrecordDoctorInfo 病案首页医生信息
     * @return 结果
     */
    public int insertMedrecordDoctorInfo(MedrecordDoctorInfo medrecordDoctorInfo);

    /**
     * 修改病案首页医生信息
     *
     * @param medrecordDoctorInfo 病案首页医生信息
     * @return 结果
     */
    public int updateMedrecordDoctorInfo(MedrecordDoctorInfo medrecordDoctorInfo);

    /**
     * 批量删除病案首页医生信息
     *
     * @param medrecordDoctorInfoIds 需要删除的病案首页医生信息主键集合
     * @return 结果
     */
    public int deleteMedrecordDoctorInfoByMedrecordDoctorInfoIds(String medrecordDoctorInfoIds);

    /**
     * 删除病案首页医生信息信息
     *
     * @param medrecordDoctorInfoId 病案首页医生信息主键
     * @return 结果
     */
    public int deleteMedrecordDoctorInfoByMedrecordDoctorInfoId(Long medrecordDoctorInfoId);

    /**
     * @description: 修改病案首页医生对象通过MedicalHomePageId
     * @Param : medrecordDoctorInfo
     * @Date: 2023/4/18 12:05
     * @Return: void
     */
    void updateMedrecordDoctorInfoByHomepageId(MedrecordDoctorInfo medrecordDoctorInfo);

    /**
     * @description:删除医生信息通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:54
     * @Return: void
     */
    void deleteMedrecordDoctorInfoByAdmissionNo(String admissionNo);
}

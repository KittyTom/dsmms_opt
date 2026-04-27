package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MedrecordDoctorInfo;

import java.util.List;

/**
 * 病案首页医生信息Mapper接口
 *
 * @author Captain
 * @date 2023-03-22
 */
public interface MedrecordDoctorInfoMapper {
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
     * 删除病案首页医生信息
     *
     * @param medrecordDoctorInfoId 病案首页医生信息主键
     * @return 结果
     */
    public int deleteMedrecordDoctorInfoByMedrecordDoctorInfoId(Long medrecordDoctorInfoId);

    /**
     * 批量删除病案首页医生信息
     *
     * @param medrecordDoctorInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMedrecordDoctorInfoByMedrecordDoctorInfoIds(String[] medrecordDoctorInfoIds);

    void updateMedrecordDoctorInfoByHomepageId(MedrecordDoctorInfo medrecordDoctorInfo);
/**
* @description:删除医生信息通过清单流水号
* @Param : admissionNo
* @Date: 2023/10/14 23:55
* @Return: void
*/
    void deleteMedrecordDoctorInfoByAdmissionNo(String admissionNo);
}

package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MedrecordQuality;

import java.util.List;

/**
 * 病案首页质控信息Mapper接口
 *
 * @author Captain
 * @date 2023-03-22
 */
public interface MedrecordQualityMapper {
    /**
     * 查询病案首页质控信息
     *
     * @param medrecordQualityId 病案首页质控信息主键
     * @return 病案首页质控信息
     */
    public MedrecordQuality selectMedrecordQualityByMedrecordQualityId(Long medrecordQualityId);

    /**
     * 查询病案首页质控信息列表
     *
     * @param medrecordQuality 病案首页质控信息
     * @return 病案首页质控信息集合
     */
    public List<MedrecordQuality> selectMedrecordQualityList(MedrecordQuality medrecordQuality);

    /**
     * 新增病案首页质控信息
     *
     * @param medrecordQuality 病案首页质控信息
     * @return 结果
     */
    public int insertMedrecordQuality(MedrecordQuality medrecordQuality);

    /**
     * 修改病案首页质控信息
     *
     * @param medrecordQuality 病案首页质控信息
     * @return 结果
     */
    public int updateMedrecordQuality(MedrecordQuality medrecordQuality);

    /**
     * 删除病案首页质控信息
     *
     * @param medrecordQualityId 病案首页质控信息主键
     * @return 结果
     */
    public int deleteMedrecordQualityByMedrecordQualityId(Long medrecordQualityId);

    /**
     * 批量删除病案首页质控信息
     *
     * @param medrecordQualityIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMedrecordQualityByMedrecordQualityIds(String[] medrecordQualityIds);

    /**
     * @param medrecordQuality
     * @description: 通过medicalHomepageId修改
     * @Param : homepageDiagnosis
     * @Date: 2023/6/14 22:30
     * @Return: void
     */
    void updatemedrecordQualityByHomepageId(MedrecordQuality medrecordQuality);

    /**
     * @description:deleteMedrecordQualityByAdmissionNo
     * @Param : admissionNo
     * @Date: 2023/10/14 23:57
     * @Return: void
     */
    void deleteMedrecordQualityByAdmissionNo(String admissionNo);
}

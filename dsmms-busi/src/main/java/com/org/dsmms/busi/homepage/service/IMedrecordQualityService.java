package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedrecordQuality;

import java.util.List;

/**
 * 病案首页质控信息Service接口
 *
 * @author Captain
 * @date 2023-03-22
 */
public interface IMedrecordQualityService {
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
     * 批量删除病案首页质控信息
     *
     * @param medrecordQualityIds 需要删除的病案首页质控信息主键集合
     * @return 结果
     */
    public int deleteMedrecordQualityByMedrecordQualityIds(String medrecordQualityIds);

    /**
     * 删除病案首页质控信息信息
     *
     * @param medrecordQualityId 病案首页质控信息主键
     * @return 结果
     */
    public int deleteMedrecordQualityByMedrecordQualityId(Long medrecordQualityId);

    /**
     * @description: 修改病案首页质控信息通过medicalHomepageId
     * @Param : homepageDiagnosis
     * @Date: 2023/4/18 12:14
     * @Return: void
     * @param medrecordQuality
     */
    void updatemedrecordQualityByHomepageId(MedrecordQuality medrecordQuality);
/**
* @description:删除病案首页质控信息对象通过清单流水号
* @Param : admissionNo
* @Date: 2023/10/14 23:56
* @Return: void
*/
    void deleteMedrecordQualityByAdmissionNo(String admissionNo);
}

package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosis;

import java.util.List;

/**
 * 病案首页诊断信息Service接口
 *
 * @author Captain
 * @date 2023-03-27
 */
public interface IHomepageDiagnosisService {
    /**
     * 查询病案首页诊断信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 病案首页诊断信息
     */
    public HomepageDiagnosis selectHomepageDiagnosisByHomepageDiagnosisId(Long homepageDiagnosisId);

    /**
     * 查询病案首页诊断信息列表
     *
     * @param homepageDiagnosis 病案首页诊断信息
     * @return 病案首页诊断信息集合
     */
    public List<HomepageDiagnosis> selectHomepageDiagnosisList(HomepageDiagnosis homepageDiagnosis);

    /**
     * 新增病案首页诊断信息
     *
     * @param homepageDiagnosis 病案首页诊断信息
     * @return 结果
     */
    public int insertHomepageDiagnosis(HomepageDiagnosis homepageDiagnosis);

    /**
     * 修改病案首页诊断信息
     *
     * @param homepageDiagnosis 病案首页诊断信息
     * @return 结果
     */
    public int updateHomepageDiagnosis(HomepageDiagnosis homepageDiagnosis);

    /**
     * 批量删除病案首页诊断信息
     *
     * @param homepageDiagnosisIds 需要删除的病案首页诊断信息主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisByHomepageDiagnosisIds(String homepageDiagnosisIds);

    /**
     * 删除病案首页诊断信息信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisByHomepageDiagnosisId(Long homepageDiagnosisId);

    /**
     * @description: 通过admission修改 homepageDiagNosis
     * @Param : homepageDiagnosis
     * @Date: 2023/4/18 11:51
     * @Return: void
     */
    void updateHomepageDiagnosisByAdmission(HomepageDiagnosis homepageDiagnosis);


}

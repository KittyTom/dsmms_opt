package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosis;

import java.util.List;

/**
 * 病案首页诊断信息Mapper接口
 *
 * @author Captain
 * @date 2023-03-27
 */
public interface HomepageDiagnosisMapper {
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
     * 删除病案首页诊断信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisByHomepageDiagnosisId(Long homepageDiagnosisId);

    /**
     * 批量删除病案首页诊断信息
     *
     * @param homepageDiagnosisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisByHomepageDiagnosisIds(String[] homepageDiagnosisIds);

    void updateHomepageDiagnosisByAdmission(HomepageDiagnosis homepageDiagnosis);
}

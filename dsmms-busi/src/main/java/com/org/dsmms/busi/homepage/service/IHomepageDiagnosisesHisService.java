package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisesHis;

import java.util.List;

/**
 * 病案首页诊断信息历史Service接口
 *
 * @author Captain
 * @date 2023-09-06
 */
public interface IHomepageDiagnosisesHisService {
    /**
     * 查询病案首页诊断信息历史
     *
     * @param homepageDiagnosisHisId 病案首页诊断信息历史主键
     * @return 病案首页诊断信息历史
     */
    public HomepageDiagnosisesHis selectHomepageDiagnosisesHisByHomepageDiagnosisHisId(Long homepageDiagnosisHisId);

    /**
     * 查询病案首页诊断信息历史列表
     *
     * @param homepageDiagnosisesHis 病案首页诊断信息历史
     * @return 病案首页诊断信息历史集合
     */
    public List<HomepageDiagnosisesHis> selectHomepageDiagnosisesHisList(HomepageDiagnosisesHis homepageDiagnosisesHis);

    /**
     * 新增病案首页诊断信息历史
     *
     * @param homepageDiagnosisesHis 病案首页诊断信息历史
     * @return 结果
     */
    public int insertHomepageDiagnosisesHis(HomepageDiagnosisesHis homepageDiagnosisesHis);

    /**
     * 修改病案首页诊断信息历史
     *
     * @param homepageDiagnosisesHis 病案首页诊断信息历史
     * @return 结果
     */
    public int updateHomepageDiagnosisesHis(HomepageDiagnosisesHis homepageDiagnosisesHis);

    /**
     * 批量删除病案首页诊断信息历史
     *
     * @param homepageDiagnosisHisIds 需要删除的病案首页诊断信息历史主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisesHisByHomepageDiagnosisHisIds(String homepageDiagnosisHisIds);

    /**
     * 删除病案首页诊断信息历史信息
     *
     * @param homepageDiagnosisHisId 病案首页诊断信息历史主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisesHisByHomepageDiagnosisHisId(Long homepageDiagnosisHisId);
}

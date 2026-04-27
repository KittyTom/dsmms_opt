package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisHis;

import java.util.List;

/**
 * 病案首页诊断信息历史Service接口
 *
 * @author Captain
 * @date 2023-03-27
 */
public interface IHomepageDiagnosisHisService {
    /**
     * 查询病案首页诊断信息历史
     *
     * @param homepageDiagnosisHisId 病案首页诊断信息历史主键
     * @return 病案首页诊断信息历史
     */
    public HomepageDiagnosisHis selectHomepageDiagnosisHisByHomepageDiagnosisHisId(Long homepageDiagnosisHisId);

    /**
     * 查询病案首页诊断信息历史列表
     *
     * @param homepageDiagnosisHis 病案首页诊断信息历史
     * @return 病案首页诊断信息历史集合
     */
    public List<HomepageDiagnosisHis> selectHomepageDiagnosisHisList(HomepageDiagnosisHis homepageDiagnosisHis);

    /**
     * 新增病案首页诊断信息历史
     *
     * @param homepageDiagnosisHis 病案首页诊断信息历史
     * @return 结果
     */
    public int insertHomepageDiagnosisHis(HomepageDiagnosisHis homepageDiagnosisHis);

    /**
     * 修改病案首页诊断信息历史
     *
     * @param homepageDiagnosisHis 病案首页诊断信息历史
     * @return 结果
     */
    public int updateHomepageDiagnosisHis(HomepageDiagnosisHis homepageDiagnosisHis);

    /**
     * 批量删除病案首页诊断信息历史
     *
     * @param homepageDiagnosisHisIds 需要删除的病案首页诊断信息历史主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisHisByHomepageDiagnosisHisIds(String homepageDiagnosisHisIds);

    /**
     * 删除病案首页诊断信息历史信息
     *
     * @param homepageDiagnosisHisId 病案首页诊断信息历史主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisHisByHomepageDiagnosisHisId(Long homepageDiagnosisHisId);
}

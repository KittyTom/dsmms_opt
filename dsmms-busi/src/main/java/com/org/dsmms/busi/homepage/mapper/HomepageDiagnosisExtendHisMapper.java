package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtendHis;

import java.util.List;

/**
 * 病案首页诊断信息扩展历史Mapper接口
 *
 * @author Captain
 * @date 2022-12-23
 */
public interface HomepageDiagnosisExtendHisMapper {
    /**
     * 查询病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHisId 病案首页诊断信息扩展历史主键
     * @return 病案首页诊断信息扩展历史
     */
    public HomepageDiagnosisExtendHis selectHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisId(Long homepageDiagnosisExtendHisId);

    /**
     * 查询病案首页诊断信息扩展历史列表
     *
     * @param homepageDiagnosisExtendHis 病案首页诊断信息扩展历史
     * @return 病案首页诊断信息扩展历史集合
     */
    public List<HomepageDiagnosisExtendHis> selectHomepageDiagnosisExtendHisList(HomepageDiagnosisExtendHis homepageDiagnosisExtendHis);

    /**
     * 新增病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHis 病案首页诊断信息扩展历史
     * @return 结果
     */
    public int insertHomepageDiagnosisExtendHis(HomepageDiagnosisExtendHis homepageDiagnosisExtendHis);

    /**
     * 修改病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHis 病案首页诊断信息扩展历史
     * @return 结果
     */
    public int updateHomepageDiagnosisExtendHis(HomepageDiagnosisExtendHis homepageDiagnosisExtendHis);

    /**
     * 删除病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHisId 病案首页诊断信息扩展历史主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisId(Long homepageDiagnosisExtendHisId);

    /**
     * 批量删除病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisIds(String[] homepageDiagnosisExtendHisIds);
}

package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.VisitInfo;

/**
 * 就诊基本信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IVisitInfoService {
    /**
     * 查询就诊基本信息
     *
     * @param visitInfoId 就诊基本信息主键
     * @return 就诊基本信息
     */
    public VisitInfo selectVisitInfoByVisitInfoId(Long visitInfoId);

    /**
     * 查询就诊基本信息列表
     *
     * @param visitInfo 就诊基本信息
     * @return 就诊基本信息集合
     */
    public List<VisitInfo> selectVisitInfoList(VisitInfo visitInfo);

    /**
     * 新增就诊基本信息
     *
     * @param visitInfo 就诊基本信息
     * @return 结果
     */
    public int insertVisitInfo(VisitInfo visitInfo);

    /**
     * 修改就诊基本信息
     *
     * @param visitInfo 就诊基本信息
     * @return 结果
     */
    public int updateVisitInfo(VisitInfo visitInfo);

    /**
     * 批量删除就诊基本信息
     *
     * @param visitInfoIds 需要删除的就诊基本信息主键集合
     * @return 结果
     */
    public int deleteVisitInfoByVisitInfoIds(String visitInfoIds);

    /**
     * 删除就诊基本信息信息
     *
     * @param visitInfoId 就诊基本信息主键
     * @return 结果
     */
    public int deleteVisitInfoByVisitInfoId(Long visitInfoId);
}

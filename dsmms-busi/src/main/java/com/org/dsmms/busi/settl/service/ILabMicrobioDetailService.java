package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.LabMicrobioDetail;

/**
 * 微生物检验记录明细Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ILabMicrobioDetailService {
    /**
     * 查询微生物检验记录明细
     *
     * @param labMicrobioDetailId 微生物检验记录明细主键
     * @return 微生物检验记录明细
     */
    public LabMicrobioDetail selectLabMicrobioDetailByLabMicrobioDetailId(Long labMicrobioDetailId);

    /**
     * 查询微生物检验记录明细列表
     *
     * @param labMicrobioDetail 微生物检验记录明细
     * @return 微生物检验记录明细集合
     */
    public List<LabMicrobioDetail> selectLabMicrobioDetailList(LabMicrobioDetail labMicrobioDetail);

    /**
     * 新增微生物检验记录明细
     *
     * @param labMicrobioDetail 微生物检验记录明细
     * @return 结果
     */
    public int insertLabMicrobioDetail(LabMicrobioDetail labMicrobioDetail);

    /**
     * 修改微生物检验记录明细
     *
     * @param labMicrobioDetail 微生物检验记录明细
     * @return 结果
     */
    public int updateLabMicrobioDetail(LabMicrobioDetail labMicrobioDetail);

    /**
     * 批量删除微生物检验记录明细
     *
     * @param labMicrobioDetailIds 需要删除的微生物检验记录明细主键集合
     * @return 结果
     */
    public int deleteLabMicrobioDetailByLabMicrobioDetailIds(String labMicrobioDetailIds);

    /**
     * 删除微生物检验记录明细信息
     *
     * @param labMicrobioDetailId 微生物检验记录明细主键
     * @return 结果
     */
    public int deleteLabMicrobioDetailByLabMicrobioDetailId(Long labMicrobioDetailId);
}

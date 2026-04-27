package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifAuditDetailExtHis;

import java.util.List;

/**
 * 审核规则名称补充明细历史Service接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface IVerifAuditDetailExtHisService {
    /**
     * 查询审核规则名称补充明细历史
     *
     * @param verifAuditDetailExtHisId 审核规则名称补充明细历史主键
     * @return 审核规则名称补充明细历史
     */
    public VerifAuditDetailExtHis selectVerifAuditDetailExtHisByVerifAuditDetailExtHisId(Long verifAuditDetailExtHisId);

    /**
     * 查询审核规则名称补充明细历史列表
     *
     * @param verifAuditDetailExtHis 审核规则名称补充明细历史
     * @return 审核规则名称补充明细历史集合
     */
    public List<VerifAuditDetailExtHis> selectVerifAuditDetailExtHisList(VerifAuditDetailExtHis verifAuditDetailExtHis);

    /**
     * 新增审核规则名称补充明细历史
     *
     * @param verifAuditDetailExtHis 审核规则名称补充明细历史
     * @return 结果
     */
    public int insertVerifAuditDetailExtHis(VerifAuditDetailExtHis verifAuditDetailExtHis);

    /**
     * 修改审核规则名称补充明细历史
     *
     * @param verifAuditDetailExtHis 审核规则名称补充明细历史
     * @return 结果
     */
    public int updateVerifAuditDetailExtHis(VerifAuditDetailExtHis verifAuditDetailExtHis);

    /**
     * 批量删除审核规则名称补充明细历史
     *
     * @param verifAuditDetailExtHisIds 需要删除的审核规则名称补充明细历史主键集合
     * @return 结果
     */
    public int deleteVerifAuditDetailExtHisByVerifAuditDetailExtHisIds(String verifAuditDetailExtHisIds);

    /**
     * 删除审核规则名称补充明细历史信息
     *
     * @param verifAuditDetailExtHisId 审核规则名称补充明细历史主键
     * @return 结果
     */
    public int deleteVerifAuditDetailExtHisByVerifAuditDetailExtHisId(Long verifAuditDetailExtHisId);
}

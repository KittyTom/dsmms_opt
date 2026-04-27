package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatchHis;

import java.util.List;

/**
 * 数据编码校验结果历史Service接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface IVerifAuditBatchHisService {
    /**
     * 查询数据编码校验结果历史
     *
     * @param verifAuditBatchHisId 数据编码校验结果历史主键
     * @return 数据编码校验结果历史
     */
    public VerifAuditBatchHis selectVerifAuditBatchHisByVerifAuditBatchHisId(Long verifAuditBatchHisId);

    /**
     * 查询数据编码校验结果历史列表
     *
     * @param verifAuditBatchHis 数据编码校验结果历史
     * @return 数据编码校验结果历史集合
     */
    public List<VerifAuditBatchHis> selectVerifAuditBatchHisList(VerifAuditBatchHis verifAuditBatchHis);

    /**
     * 新增数据编码校验结果历史
     *
     * @param verifAuditBatchHis 数据编码校验结果历史
     * @return 结果
     */
    public int insertVerifAuditBatchHis(VerifAuditBatchHis verifAuditBatchHis);

    /**
     * 修改数据编码校验结果历史
     *
     * @param verifAuditBatchHis 数据编码校验结果历史
     * @return 结果
     */
    public int updateVerifAuditBatchHis(VerifAuditBatchHis verifAuditBatchHis);

    /**
     * 批量删除数据编码校验结果历史
     *
     * @param verifAuditBatchHisIds 需要删除的数据编码校验结果历史主键集合
     * @return 结果
     */
    public int deleteVerifAuditBatchHisByVerifAuditBatchHisIds(String verifAuditBatchHisIds);

    /**
     * 删除数据编码校验结果历史信息
     *
     * @param verifAuditBatchHisId 数据编码校验结果历史主键
     * @return 结果
     */
    public int deleteVerifAuditBatchHisByVerifAuditBatchHisId(Long verifAuditBatchHisId);
}

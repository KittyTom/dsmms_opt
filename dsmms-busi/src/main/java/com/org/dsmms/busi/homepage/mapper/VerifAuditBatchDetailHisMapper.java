package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatchDetailHis;

import java.util.List;

/**
 * 数据编码校验结果明细历史Mapper接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface VerifAuditBatchDetailHisMapper {
    /**
     * 查询数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHisId 数据编码校验结果明细历史主键
     * @return 数据编码校验结果明细历史
     */
    public VerifAuditBatchDetailHis selectVerifAuditBatchDetailHisByVerifAuditBatchDetailHisId(Long verifAuditBatchDetailHisId);

    /**
     * 查询数据编码校验结果明细历史列表
     *
     * @param verifAuditBatchDetailHis 数据编码校验结果明细历史
     * @return 数据编码校验结果明细历史集合
     */
    public List<VerifAuditBatchDetailHis> selectVerifAuditBatchDetailHisList(VerifAuditBatchDetailHis verifAuditBatchDetailHis);

    /**
     * 新增数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHis 数据编码校验结果明细历史
     * @return 结果
     */
    public int insertVerifAuditBatchDetailHis(VerifAuditBatchDetailHis verifAuditBatchDetailHis);

    /**
     * 修改数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHis 数据编码校验结果明细历史
     * @return 结果
     */
    public int updateVerifAuditBatchDetailHis(VerifAuditBatchDetailHis verifAuditBatchDetailHis);

    /**
     * 删除数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHisId 数据编码校验结果明细历史主键
     * @return 结果
     */
    public int deleteVerifAuditBatchDetailHisByVerifAuditBatchDetailHisId(Long verifAuditBatchDetailHisId);

    /**
     * 批量删除数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifAuditBatchDetailHisByVerifAuditBatchDetailHisIds(String[] verifAuditBatchDetailHisIds);
}

package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatchDetail;

import java.util.List;

/**
 * 数据编码校验结果明细Mapper接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface VerifAuditBatchDetailMapper {
    /**
     * 查询数据编码校验结果明细
     *
     * @param verifAuditBatchDetailId 数据编码校验结果明细主键
     * @return 数据编码校验结果明细
     */
    public VerifAuditBatchDetail selectVerifAuditBatchDetailByVerifAuditBatchDetailId(Long verifAuditBatchDetailId);

    /**
     * 查询数据编码校验结果明细列表
     *
     * @param verifAuditBatchDetail 数据编码校验结果明细
     * @return 数据编码校验结果明细集合
     */
    public List<VerifAuditBatchDetail> selectVerifAuditBatchDetailList(VerifAuditBatchDetail verifAuditBatchDetail);

    /**
     * 新增数据编码校验结果明细
     *
     * @param verifAuditBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    public int insertVerifAuditBatchDetail(VerifAuditBatchDetail verifAuditBatchDetail);

    /**
     * 修改数据编码校验结果明细
     *
     * @param verifAuditBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    public int updateVerifAuditBatchDetail(VerifAuditBatchDetail verifAuditBatchDetail);

    /**
     * 删除数据编码校验结果明细
     *
     * @param verifAuditBatchDetailId 数据编码校验结果明细主键
     * @return 结果
     */
    public int deleteVerifAuditBatchDetailByVerifAuditBatchDetailId(Long verifAuditBatchDetailId);

    /**
     * 批量删除数据编码校验结果明细
     *
     * @param verifAuditBatchDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifAuditBatchDetailByVerifAuditBatchDetailIds(String[] verifAuditBatchDetailIds);
}

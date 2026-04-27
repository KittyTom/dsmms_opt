package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatch;

import java.util.List;

/**
 * 数据编码校验结果Service接口
 *
 * @author Captain
 * @date 2023-04-10
 */
public interface IVerifCodeBatchService {
    /**
     * 查询数据编码校验结果
     *
     * @param verifCodeBatchId 数据编码校验结果主键
     * @return 数据编码校验结果
     */
    public VerifCodeBatch selectVerifCodeBatchByVerifCodeBatchId(Long verifCodeBatchId);

    /**
     * 查询数据编码校验结果列表
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 数据编码校验结果集合
     */
    public List<VerifCodeBatch> selectVerifCodeBatchList(VerifCodeBatch verifCodeBatch);

    /**
     * 新增数据编码校验结果
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 结果
     */
    public int insertVerifCodeBatch(VerifCodeBatch verifCodeBatch);

    /**
     * 修改数据编码校验结果
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 结果
     */
    public int updateVerifCodeBatch(VerifCodeBatch verifCodeBatch);

    /**
     * 批量删除数据编码校验结果
     *
     * @param verifCodeBatchIds 需要删除的数据编码校验结果主键集合
     * @return 结果
     */
    public int deleteVerifCodeBatchByVerifCodeBatchIds(String verifCodeBatchIds);

    /**
     * 删除数据编码校验结果信息
     *
     * @param verifCodeBatchId 数据编码校验结果主键
     * @return 结果
     */
    public int deleteVerifCodeBatchByVerifCodeBatchId(Long verifCodeBatchId);
}

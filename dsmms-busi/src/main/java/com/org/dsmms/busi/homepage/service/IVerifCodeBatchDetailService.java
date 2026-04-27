package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatchDetail;

import java.util.List;

/**
 * 数据编码校验结果明细Service接口
 *
 * @author Captain
 * @date 2023-04-10
 */
public interface IVerifCodeBatchDetailService {
    /**
     * 查询数据编码校验结果明细
     *
     * @param verifCodeBatchDetailId 数据编码校验结果明细主键
     * @return 数据编码校验结果明细
     */
    public VerifCodeBatchDetail selectVerifCodeBatchDetailByVerifCodeBatchDetailId(Long verifCodeBatchDetailId);

    /**
     * 查询数据编码校验结果明细列表
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 数据编码校验结果明细集合
     */
    public List<VerifCodeBatchDetail> selectVerifCodeBatchDetailList(VerifCodeBatchDetail verifCodeBatchDetail);

    /**
     * 新增数据编码校验结果明细
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    public int insertVerifCodeBatchDetail(VerifCodeBatchDetail verifCodeBatchDetail);

    /**
     * 修改数据编码校验结果明细
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    public int updateVerifCodeBatchDetail(VerifCodeBatchDetail verifCodeBatchDetail);

    /**
     * 批量删除数据编码校验结果明细
     *
     * @param verifCodeBatchDetailIds 需要删除的数据编码校验结果明细主键集合
     * @return 结果
     */
    public int deleteVerifCodeBatchDetailByVerifCodeBatchDetailIds(String verifCodeBatchDetailIds);

    /**
     * 删除数据编码校验结果明细信息
     *
     * @param verifCodeBatchDetailId 数据编码校验结果明细主键
     * @return 结果
     */
    public int deleteVerifCodeBatchDetailByVerifCodeBatchDetailId(Long verifCodeBatchDetailId);
}

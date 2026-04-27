package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatchDetailHis;

import java.util.List;

/**
 * 数据编码校验结果明细历史Service接口
 *
 * @author Captain
 * @date 2023-04-10
 */
public interface IVerifCodeBatchDetailHisService {
    /**
     * 查询数据编码校验结果明细历史
     *
     * @param verifCodeBatchDetailHisId 数据编码校验结果明细历史主键
     * @return 数据编码校验结果明细历史
     */
    public VerifCodeBatchDetailHis selectVerifCodeBatchDetailHisByVerifCodeBatchDetailHisId(Long verifCodeBatchDetailHisId);

    /**
     * 查询数据编码校验结果明细历史列表
     *
     * @param verifCodeBatchDetailHis 数据编码校验结果明细历史
     * @return 数据编码校验结果明细历史集合
     */
    public List<VerifCodeBatchDetailHis> selectVerifCodeBatchDetailHisList(VerifCodeBatchDetailHis verifCodeBatchDetailHis);

    /**
     * 新增数据编码校验结果明细历史
     *
     * @param verifCodeBatchDetailHis 数据编码校验结果明细历史
     * @return 结果
     */
    public int insertVerifCodeBatchDetailHis(VerifCodeBatchDetailHis verifCodeBatchDetailHis);

    /**
     * 修改数据编码校验结果明细历史
     *
     * @param verifCodeBatchDetailHis 数据编码校验结果明细历史
     * @return 结果
     */
    public int updateVerifCodeBatchDetailHis(VerifCodeBatchDetailHis verifCodeBatchDetailHis);

    /**
     * 批量删除数据编码校验结果明细历史
     *
     * @param verifCodeBatchDetailHisIds 需要删除的数据编码校验结果明细历史主键集合
     * @return 结果
     */
    public int deleteVerifCodeBatchDetailHisByVerifCodeBatchDetailHisIds(String verifCodeBatchDetailHisIds);

    /**
     * 删除数据编码校验结果明细历史信息
     *
     * @param verifCodeBatchDetailHisId 数据编码校验结果明细历史主键
     * @return 结果
     */
    public int deleteVerifCodeBatchDetailHisByVerifCodeBatchDetailHisId(Long verifCodeBatchDetailHisId);
}

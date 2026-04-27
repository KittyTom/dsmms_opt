package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatchHis;

import java.util.List;

/**
 * 数据编码校验结果历史Mapper接口
 *
 * @author Captain
 * @date 2023-04-10
 */
public interface VerifCodeBatchHisMapper {
    /**
     * 查询数据编码校验结果历史
     *
     * @param verifCodeBatchHisId 数据编码校验结果历史主键
     * @return 数据编码校验结果历史
     */
    public VerifCodeBatchHis selectVerifCodeBatchHisByVerifCodeBatchHisId(Long verifCodeBatchHisId);

    /**
     * 查询数据编码校验结果历史列表
     *
     * @param verifCodeBatchHis 数据编码校验结果历史
     * @return 数据编码校验结果历史集合
     */
    public List<VerifCodeBatchHis> selectVerifCodeBatchHisList(VerifCodeBatchHis verifCodeBatchHis);

    /**
     * 新增数据编码校验结果历史
     *
     * @param verifCodeBatchHis 数据编码校验结果历史
     * @return 结果
     */
    public int insertVerifCodeBatchHis(VerifCodeBatchHis verifCodeBatchHis);

    /**
     * 修改数据编码校验结果历史
     *
     * @param verifCodeBatchHis 数据编码校验结果历史
     * @return 结果
     */
    public int updateVerifCodeBatchHis(VerifCodeBatchHis verifCodeBatchHis);

    /**
     * 删除数据编码校验结果历史
     *
     * @param verifCodeBatchHisId 数据编码校验结果历史主键
     * @return 结果
     */
    public int deleteVerifCodeBatchHisByVerifCodeBatchHisId(Long verifCodeBatchHisId);

    /**
     * 批量删除数据编码校验结果历史
     *
     * @param verifCodeBatchHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifCodeBatchHisByVerifCodeBatchHisIds(String[] verifCodeBatchHisIds);
}

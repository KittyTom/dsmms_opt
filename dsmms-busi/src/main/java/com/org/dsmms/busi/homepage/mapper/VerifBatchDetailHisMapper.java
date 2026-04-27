package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifBatchDetailHis;

import java.util.List;

/**
 * 数据校验规则明细信息历史Mapper接口
 *
 * @author Captain
 * @date 2023-03-04
 */
public interface VerifBatchDetailHisMapper {
    /**
     * 查询数据校验规则明细信息历史
     *
     * @param verifBatchDetailHisId 数据校验规则明细信息历史主键
     * @return 数据校验规则明细信息历史
     */
    public VerifBatchDetailHis selectVerifBatchDetailHisByVerifBatchDetailHisId(Long verifBatchDetailHisId);

    /**
     * 查询数据校验规则明细信息历史列表
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 数据校验规则明细信息历史集合
     */
    public List<VerifBatchDetailHis> selectVerifBatchDetailHisList(VerifBatchDetailHis verifBatchDetailHis);

    /**
     * 新增数据校验规则明细信息历史
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 结果
     */
    public int insertVerifBatchDetailHis(VerifBatchDetailHis verifBatchDetailHis);

    /**
     * 修改数据校验规则明细信息历史
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 结果
     */
    public int updateVerifBatchDetailHis(VerifBatchDetailHis verifBatchDetailHis);

    /**
     * 删除数据校验规则明细信息历史
     *
     * @param verifBatchDetailHisId 数据校验规则明细信息历史主键
     * @return 结果
     */
    public int deleteVerifBatchDetailHisByVerifBatchDetailHisId(Long verifBatchDetailHisId);

    /**
     * 批量删除数据校验规则明细信息历史
     *
     * @param verifBatchDetailHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifBatchDetailHisByVerifBatchDetailHisIds(String[] verifBatchDetailHisIds);
}

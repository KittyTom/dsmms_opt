package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListOperationDetailHis;

import java.util.List;

/**
 * 手术明细历史Service接口
 *
 * @author Captain
 * @date 2022-12-23
 */
public interface IListOperationDetailHisService {
    /**
     * 查询手术明细历史
     *
     * @param listOperationDetailHisId 手术明细历史主键
     * @return 手术明细历史
     */
    public ListOperationDetailHis selectListOperationDetailHisByListOperationDetailHisId(Long listOperationDetailHisId);

    /**
     * 查询手术明细历史列表
     *
     * @param listOperationDetailHis 手术明细历史
     * @return 手术明细历史集合
     */
    public List<ListOperationDetailHis> selectListOperationDetailHisList(ListOperationDetailHis listOperationDetailHis);

    /**
     * 新增手术明细历史
     *
     * @param listOperationDetailHis 手术明细历史
     * @return 结果
     */
    public int insertListOperationDetailHis(ListOperationDetailHis listOperationDetailHis);

    /**
     * 修改手术明细历史
     *
     * @param listOperationDetailHis 手术明细历史
     * @return 结果
     */
    public int updateListOperationDetailHis(ListOperationDetailHis listOperationDetailHis);

    /**
     * 批量删除手术明细历史
     *
     * @param listOperationDetailHisIds 需要删除的手术明细历史主键集合
     * @return 结果
     */
    public int deleteListOperationDetailHisByListOperationDetailHisIds(String listOperationDetailHisIds);

    /**
     * 删除手术明细历史信息
     *
     * @param listOperationDetailHisId 手术明细历史主键
     * @return 结果
     */
    public int deleteListOperationDetailHisByListOperationDetailHisId(Long listOperationDetailHisId);
}

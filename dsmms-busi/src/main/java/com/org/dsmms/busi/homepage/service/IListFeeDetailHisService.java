package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeeDetailHis;

import java.util.List;

/**
 * 费用明细详细历史Service接口
 *
 * @author Captain
 * @date 2023-09-21
 */
public interface IListFeeDetailHisService {
    /**
     * 查询费用明细详细历史
     *
     * @param listFeeDetailHisId 费用明细详细历史主键
     * @return 费用明细详细历史
     */
    public ListFeeDetailHis selectListFeeDetailHisByListFeeDetailHisId(Long listFeeDetailHisId);

    /**
     * 查询费用明细详细历史列表
     *
     * @param listFeeDetailHis 费用明细详细历史
     * @return 费用明细详细历史集合
     */
    public List<ListFeeDetailHis> selectListFeeDetailHisList(ListFeeDetailHis listFeeDetailHis);

    /**
     * 新增费用明细详细历史
     *
     * @param listFeeDetailHis 费用明细详细历史
     * @return 结果
     */
    public int insertListFeeDetailHis(ListFeeDetailHis listFeeDetailHis);

    /**
     * 修改费用明细详细历史
     *
     * @param listFeeDetailHis 费用明细详细历史
     * @return 结果
     */
    public int updateListFeeDetailHis(ListFeeDetailHis listFeeDetailHis);

    /**
     * 批量删除费用明细详细历史
     *
     * @param listFeeDetailHisIds 需要删除的费用明细详细历史主键集合
     * @return 结果
     */
    public int deleteListFeeDetailHisByListFeeDetailHisIds(String listFeeDetailHisIds);

    /**
     * 删除费用明细详细历史信息
     *
     * @param listFeeDetailHisId 费用明细详细历史主键
     * @return 结果
     */
    public int deleteListFeeDetailHisByListFeeDetailHisId(Long listFeeDetailHisId);
}

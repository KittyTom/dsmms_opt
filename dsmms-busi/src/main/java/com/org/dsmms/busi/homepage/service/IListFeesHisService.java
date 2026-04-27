package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeesHis;

import java.util.List;

/**
 * 费用明细历史Service接口
 *
 * @author Captain
 * @date 2023-09-06
 */
public interface IListFeesHisService {
    /**
     * 查询费用明细历史
     *
     * @param listFeeHisId 费用明细历史主键
     * @return 费用明细历史
     */
    public ListFeesHis selectListFeesHisByListFeeHisId(Long listFeeHisId);

    /**
     * 查询费用明细历史列表
     *
     * @param listFeesHis 费用明细历史
     * @return 费用明细历史集合
     */
    public List<ListFeesHis> selectListFeesHisList(ListFeesHis listFeesHis);

    /**
     * 新增费用明细历史
     *
     * @param listFeesHis 费用明细历史
     * @return 结果
     */
    public int insertListFeesHis(ListFeesHis listFeesHis);

    /**
     * 修改费用明细历史
     *
     * @param listFeesHis 费用明细历史
     * @return 结果
     */
    public int updateListFeesHis(ListFeesHis listFeesHis);

    /**
     * 批量删除费用明细历史
     *
     * @param listFeeHisIds 需要删除的费用明细历史主键集合
     * @return 结果
     */
    public int deleteListFeesHisByListFeeHisIds(String listFeeHisIds);

    /**
     * 删除费用明细历史信息
     *
     * @param listFeeHisId 费用明细历史主键
     * @return 结果
     */
    public int deleteListFeesHisByListFeeHisId(Long listFeeHisId);
}

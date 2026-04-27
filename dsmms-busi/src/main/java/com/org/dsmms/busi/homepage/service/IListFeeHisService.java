package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeeHis;

import java.util.List;

/**
 * 收费明细历史Service接口
 *
 * @author Captain
 * @date 2022-12-23
 */
public interface IListFeeHisService {
    /**
     * 查询收费明细历史
     *
     * @param listFeeHisId 收费明细历史主键
     * @return 收费明细历史
     */
    public ListFeeHis selectListFeeHisByListFeeHisId(Long listFeeHisId);

    /**
     * 查询收费明细历史列表
     *
     * @param listFeeHis 收费明细历史
     * @return 收费明细历史集合
     */
    public List<ListFeeHis> selectListFeeHisList(ListFeeHis listFeeHis);

    /**
     * 新增收费明细历史
     *
     * @param listFeeHis 收费明细历史
     * @return 结果
     */
    public int insertListFeeHis(ListFeeHis listFeeHis);

    /**
     * 修改收费明细历史
     *
     * @param listFeeHis 收费明细历史
     * @return 结果
     */
    public int updateListFeeHis(ListFeeHis listFeeHis);

    /**
     * 批量删除收费明细历史
     *
     * @param listFeeHisIds 需要删除的收费明细历史主键集合
     * @return 结果
     */
    public int deleteListFeeHisByListFeeHisIds(String listFeeHisIds);

    /**
     * 删除收费明细历史信息
     *
     * @param listFeeHisId 收费明细历史主键
     * @return 结果
     */
    public int deleteListFeeHisByListFeeHisId(Long listFeeHisId);
}

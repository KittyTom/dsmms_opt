package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeeAttrHis;

import java.util.List;

/**
 * 收费明细属性历史Service接口
 *
 * @author Captain
 * @date 2023-06-18
 */
public interface IListFeeAttrHisService {
    /**
     * 查询收费明细属性历史
     *
     * @param listFeeAttrHisId 收费明细属性历史主键
     * @return 收费明细属性历史
     */
    public ListFeeAttrHis selectListFeeAttrHisByListFeeAttrHisId(Long listFeeAttrHisId);

    /**
     * 查询收费明细属性历史列表
     *
     * @param listFeeAttrHis 收费明细属性历史
     * @return 收费明细属性历史集合
     */
    public List<ListFeeAttrHis> selectListFeeAttrHisList(ListFeeAttrHis listFeeAttrHis);

    /**
     * 新增收费明细属性历史
     *
     * @param listFeeAttrHis 收费明细属性历史
     * @return 结果
     */
    public int insertListFeeAttrHis(ListFeeAttrHis listFeeAttrHis);

    /**
     * 修改收费明细属性历史
     *
     * @param listFeeAttrHis 收费明细属性历史
     * @return 结果
     */
    public int updateListFeeAttrHis(ListFeeAttrHis listFeeAttrHis);

    /**
     * 批量删除收费明细属性历史
     *
     * @param listFeeAttrHisIds 需要删除的收费明细属性历史主键集合
     * @return 结果
     */
    public int deleteListFeeAttrHisByListFeeAttrHisIds(String listFeeAttrHisIds);

    /**
     * 删除收费明细属性历史信息
     *
     * @param listFeeAttrHisId 收费明细属性历史主键
     * @return 结果
     */
    public int deleteListFeeAttrHisByListFeeAttrHisId(Long listFeeAttrHisId);
}

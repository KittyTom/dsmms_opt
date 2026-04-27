package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeeExtHis;

import java.util.List;

/**
 * 收费明细扩展历史Service接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface IListFeeExtHisService {
    /**
     * 查询收费明细扩展历史
     *
     * @param listFeeExtHisId 收费明细扩展历史主键
     * @return 收费明细扩展历史
     */
    public ListFeeExtHis selectListFeeExtHisByListFeeExtHisId(Long listFeeExtHisId);

    /**
     * 查询收费明细扩展历史列表
     *
     * @param listFeeExtHis 收费明细扩展历史
     * @return 收费明细扩展历史集合
     */
    public List<ListFeeExtHis> selectListFeeExtHisList(ListFeeExtHis listFeeExtHis);

    /**
     * 新增收费明细扩展历史
     *
     * @param listFeeExtHis 收费明细扩展历史
     * @return 结果
     */
    public int insertListFeeExtHis(ListFeeExtHis listFeeExtHis);

    /**
     * 修改收费明细扩展历史
     *
     * @param listFeeExtHis 收费明细扩展历史
     * @return 结果
     */
    public int updateListFeeExtHis(ListFeeExtHis listFeeExtHis);

    /**
     * 批量删除收费明细扩展历史
     *
     * @param listFeeExtHisIds 需要删除的收费明细扩展历史主键集合
     * @return 结果
     */
    public int deleteListFeeExtHisByListFeeExtHisIds(String listFeeExtHisIds);

    /**
     * 删除收费明细扩展历史信息
     *
     * @param listFeeExtHisId 收费明细扩展历史主键
     * @return 结果
     */
    public int deleteListFeeExtHisByListFeeExtHisId(Long listFeeExtHisId);
}

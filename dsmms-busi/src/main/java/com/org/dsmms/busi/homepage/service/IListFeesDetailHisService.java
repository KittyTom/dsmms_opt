package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeesDetailHis;

import java.util.List;

/**
 * 费用明细信息记录历史Service接口
 *
 * @author Captain
 * @date 2023-12-26
 */
public interface IListFeesDetailHisService {
    /**
     * 查询费用明细信息记录历史
     *
     * @param listFeesDetailHisId 费用明细信息记录历史主键
     * @return 费用明细信息记录历史
     */
    public ListFeesDetailHis selectListFeesDetailHisByListFeesDetailHisId(Long listFeesDetailHisId);

    /**
     * 查询费用明细信息记录历史列表
     *
     * @param listFeesDetailHis 费用明细信息记录历史
     * @return 费用明细信息记录历史集合
     */
    public List<ListFeesDetailHis> selectListFeesDetailHisList(ListFeesDetailHis listFeesDetailHis);

    /**
     * 新增费用明细信息记录历史
     *
     * @param listFeesDetailHis 费用明细信息记录历史
     * @return 结果
     */
    public int insertListFeesDetailHis(ListFeesDetailHis listFeesDetailHis);

    /**
     * 修改费用明细信息记录历史
     *
     * @param listFeesDetailHis 费用明细信息记录历史
     * @return 结果
     */
    public int updateListFeesDetailHis(ListFeesDetailHis listFeesDetailHis);

    /**
     * 批量删除费用明细信息记录历史
     *
     * @param listFeesDetailHisIds 需要删除的费用明细信息记录历史主键集合
     * @return 结果
     */
    public int deleteListFeesDetailHisByListFeesDetailHisIds(String listFeesDetailHisIds);

    /**
     * 删除费用明细信息记录历史信息
     *
     * @param listFeesDetailHisId 费用明细信息记录历史主键
     * @return 结果
     */
    public int deleteListFeesDetailHisByListFeesDetailHisId(Long listFeesDetailHisId);
}

package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeesDetail;

import java.util.List;

/**
 * 费用明细信息记录Service接口
 *
 * @author Captain
 * @date 2023-12-26
 */
public interface IListFeesDetailService {
    /**
     * 查询费用明细信息记录
     *
     * @param listFeesDetailId 费用明细信息记录主键
     * @return 费用明细信息记录
     */
    public ListFeesDetail selectListFeesDetailByListFeesDetailId(Long listFeesDetailId);

    /**
     * 查询费用明细信息记录列表
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 费用明细信息记录集合
     */
    public List<ListFeesDetail> selectListFeesDetailList(ListFeesDetail listFeesDetail);

    /**
     * 新增费用明细信息记录
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 结果
     */
    public int insertListFeesDetail(ListFeesDetail listFeesDetail);

    /**
     * 修改费用明细信息记录
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 结果
     */
    public int updateListFeesDetail(ListFeesDetail listFeesDetail);

    /**
     * 批量删除费用明细信息记录
     *
     * @param listFeesDetailIds 需要删除的费用明细信息记录主键集合
     * @return 结果
     */
    public int deleteListFeesDetailByListFeesDetailIds(String listFeesDetailIds);

    /**
     * 删除费用明细信息记录信息
     *
     * @param listFeesDetailId 费用明细信息记录主键
     * @return 结果
     */
    public int deleteListFeesDetailByListFeesDetailId(Long listFeesDetailId);
}

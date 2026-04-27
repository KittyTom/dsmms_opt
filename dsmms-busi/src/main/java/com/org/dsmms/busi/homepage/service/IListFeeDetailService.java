package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeeDetail;

import java.util.List;

/**
 * 费用明细详细Service接口
 *
 * @author Captain
 * @date 2023-09-21
 */
public interface IListFeeDetailService {
    /**
     * 查询费用明细详细
     *
     * @param listFeeDetailId 费用明细详细主键
     * @return 费用明细详细
     */
    public ListFeeDetail selectListFeeDetailByListFeeDetailId(Long listFeeDetailId);

    /**
     * 查询费用明细详细列表
     *
     * @param listFeeDetail 费用明细详细
     * @return 费用明细详细集合
     */
    public List<ListFeeDetail> selectListFeeDetailList(ListFeeDetail listFeeDetail);

    /**
     * 新增费用明细详细
     *
     * @param listFeeDetail 费用明细详细
     * @return 结果
     */
    public int insertListFeeDetail(ListFeeDetail listFeeDetail);

    /**
     * 修改费用明细详细
     *
     * @param listFeeDetail 费用明细详细
     * @return 结果
     */
    public int updateListFeeDetail(ListFeeDetail listFeeDetail);

    /**
     * 批量删除费用明细详细
     *
     * @param listFeeDetailIds 需要删除的费用明细详细主键集合
     * @return 结果
     */
    public int deleteListFeeDetailByListFeeDetailIds(String listFeeDetailIds);

    /**
     * 删除费用明细详细信息
     *
     * @param listFeeDetailId 费用明细详细主键
     * @return 结果
     */
    public int deleteListFeeDetailByListFeeDetailId(Long listFeeDetailId);
}

package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BillFeeDetail;

/**
 * 费用结算明细Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IBillFeeDetailService {
    /**
     * 查询费用结算明细
     *
     * @param billFeeDetailId 费用结算明细主键
     * @return 费用结算明细
     */
    public BillFeeDetail selectBillFeeDetailByBillFeeDetailId(Long billFeeDetailId);

    /**
     * 查询费用结算明细列表
     *
     * @param billFeeDetail 费用结算明细
     * @return 费用结算明细集合
     */
    public List<BillFeeDetail> selectBillFeeDetailList(BillFeeDetail billFeeDetail);

    /**
     * 新增费用结算明细
     *
     * @param billFeeDetail 费用结算明细
     * @return 结果
     */
    public int insertBillFeeDetail(BillFeeDetail billFeeDetail);

    /**
     * 修改费用结算明细
     *
     * @param billFeeDetail 费用结算明细
     * @return 结果
     */
    public int updateBillFeeDetail(BillFeeDetail billFeeDetail);

    /**
     * 批量删除费用结算明细
     *
     * @param billFeeDetailIds 需要删除的费用结算明细主键集合
     * @return 结果
     */
    public int deleteBillFeeDetailByBillFeeDetailIds(String billFeeDetailIds);

    /**
     * 删除费用结算明细信息
     *
     * @param billFeeDetailId 费用结算明细主键
     * @return 结果
     */
    public int deleteBillFeeDetailByBillFeeDetailId(Long billFeeDetailId);
}

package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BillFeeDetailMapper;
import com.org.dsmms.busi.settl.domain.BillFeeDetail;
import com.org.dsmms.busi.settl.service.IBillFeeDetailService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 费用结算明细Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BillFeeDetailServiceImpl implements IBillFeeDetailService {
    @Autowired
    private BillFeeDetailMapper billFeeDetailMapper;

    /**
     * 查询费用结算明细
     *
     * @param billFeeDetailId 费用结算明细主键
     * @return 费用结算明细
     */
    @Override
    public BillFeeDetail selectBillFeeDetailByBillFeeDetailId(Long billFeeDetailId) {
        return billFeeDetailMapper.selectBillFeeDetailByBillFeeDetailId(billFeeDetailId);
    }

    /**
     * 查询费用结算明细列表
     *
     * @param billFeeDetail 费用结算明细
     * @return 费用结算明细
     */
    @Override
    public List<BillFeeDetail> selectBillFeeDetailList(BillFeeDetail billFeeDetail) {
        return billFeeDetailMapper.selectBillFeeDetailList(billFeeDetail);
    }

    /**
     * 新增费用结算明细
     *
     * @param billFeeDetail 费用结算明细
     * @return 结果
     */
    @Override
    public int insertBillFeeDetail(BillFeeDetail billFeeDetail) {
        billFeeDetail.setCreateTime(DateUtils.getNowDate());
        return billFeeDetailMapper.insertBillFeeDetail(billFeeDetail);
    }

    /**
     * 修改费用结算明细
     *
     * @param billFeeDetail 费用结算明细
     * @return 结果
     */
    @Override
    public int updateBillFeeDetail(BillFeeDetail billFeeDetail) {
        billFeeDetail.setUpdateTime(DateUtils.getNowDate());
        return billFeeDetailMapper.updateBillFeeDetail(billFeeDetail);
    }

    /**
     * 批量删除费用结算明细
     *
     * @param billFeeDetailIds 需要删除的费用结算明细主键
     * @return 结果
     */
    @Override
    public int deleteBillFeeDetailByBillFeeDetailIds(String billFeeDetailIds) {
        return billFeeDetailMapper.deleteBillFeeDetailByBillFeeDetailIds(Convert.toStrArray(billFeeDetailIds));
    }

    /**
     * 删除费用结算明细信息
     *
     * @param billFeeDetailId 费用结算明细主键
     * @return 结果
     */
    @Override
    public int deleteBillFeeDetailByBillFeeDetailId(Long billFeeDetailId) {
        return billFeeDetailMapper.deleteBillFeeDetailByBillFeeDetailId(billFeeDetailId);
    }
}

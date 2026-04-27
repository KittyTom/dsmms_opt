package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.BehospOrderMapper;
import com.org.dsmms.busi.settl.domain.BehospOrder;
import com.org.dsmms.busi.settl.service.IBehospOrderService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 住院医嘱记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class BehospOrderServiceImpl implements IBehospOrderService {
    @Autowired
    private BehospOrderMapper behospOrderMapper;

    /**
     * 查询住院医嘱记录
     *
     * @param behospOrderId 住院医嘱记录主键
     * @return 住院医嘱记录
     */
    @Override
    public BehospOrder selectBehospOrderByBehospOrderId(Long behospOrderId) {
        return behospOrderMapper.selectBehospOrderByBehospOrderId(behospOrderId);
    }

    /**
     * 查询住院医嘱记录列表
     *
     * @param behospOrder 住院医嘱记录
     * @return 住院医嘱记录
     */
    @Override
    public List<BehospOrder> selectBehospOrderList(BehospOrder behospOrder) {
        return behospOrderMapper.selectBehospOrderList(behospOrder);
    }

    /**
     * 新增住院医嘱记录
     *
     * @param behospOrder 住院医嘱记录
     * @return 结果
     */
    @Override
    public int insertBehospOrder(BehospOrder behospOrder) {
        behospOrder.setCreateTime(DateUtils.getNowDate());
        return behospOrderMapper.insertBehospOrder(behospOrder);
    }

    /**
     * 修改住院医嘱记录
     *
     * @param behospOrder 住院医嘱记录
     * @return 结果
     */
    @Override
    public int updateBehospOrder(BehospOrder behospOrder) {
        behospOrder.setUpdateTime(DateUtils.getNowDate());
        return behospOrderMapper.updateBehospOrder(behospOrder);
    }

    /**
     * 批量删除住院医嘱记录
     *
     * @param behospOrderIds 需要删除的住院医嘱记录主键
     * @return 结果
     */
    @Override
    public int deleteBehospOrderByBehospOrderIds(String behospOrderIds) {
        return behospOrderMapper.deleteBehospOrderByBehospOrderIds(Convert.toStrArray(behospOrderIds));
    }

    /**
     * 删除住院医嘱记录信息
     *
     * @param behospOrderId 住院医嘱记录主键
     * @return 结果
     */
    @Override
    public int deleteBehospOrderByBehospOrderId(Long behospOrderId) {
        return behospOrderMapper.deleteBehospOrderByBehospOrderId(behospOrderId);
    }
}

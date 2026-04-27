package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.ClOrderMapper;
import com.org.dsmms.busi.settl.domain.ClOrder;
import com.org.dsmms.busi.settl.service.IClOrderService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 门诊医嘱处方记录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ClOrderServiceImpl implements IClOrderService {
    @Autowired
    private ClOrderMapper clOrderMapper;

    /**
     * 查询门诊医嘱处方记录信息
     *
     * @param clOrderId 门诊医嘱处方记录信息主键
     * @return 门诊医嘱处方记录信息
     */
    @Override
    public ClOrder selectClOrderByClOrderId(Long clOrderId) {
        return clOrderMapper.selectClOrderByClOrderId(clOrderId);
    }

    /**
     * 查询门诊医嘱处方记录信息列表
     *
     * @param clOrder 门诊医嘱处方记录信息
     * @return 门诊医嘱处方记录信息
     */
    @Override
    public List<ClOrder> selectClOrderList(ClOrder clOrder) {
        return clOrderMapper.selectClOrderList(clOrder);
    }

    /**
     * 新增门诊医嘱处方记录信息
     *
     * @param clOrder 门诊医嘱处方记录信息
     * @return 结果
     */
    @Override
    public int insertClOrder(ClOrder clOrder) {
        clOrder.setCreateTime(DateUtils.getNowDate());
        return clOrderMapper.insertClOrder(clOrder);
    }

    /**
     * 修改门诊医嘱处方记录信息
     *
     * @param clOrder 门诊医嘱处方记录信息
     * @return 结果
     */
    @Override
    public int updateClOrder(ClOrder clOrder) {
        clOrder.setUpdateTime(DateUtils.getNowDate());
        return clOrderMapper.updateClOrder(clOrder);
    }

    /**
     * 批量删除门诊医嘱处方记录信息
     *
     * @param clOrderIds 需要删除的门诊医嘱处方记录信息主键
     * @return 结果
     */
    @Override
    public int deleteClOrderByClOrderIds(String clOrderIds) {
        return clOrderMapper.deleteClOrderByClOrderIds(Convert.toStrArray(clOrderIds));
    }

    /**
     * 删除门诊医嘱处方记录信息信息
     *
     * @param clOrderId 门诊医嘱处方记录信息主键
     * @return 结果
     */
    @Override
    public int deleteClOrderByClOrderId(Long clOrderId) {
        return clOrderMapper.deleteClOrderByClOrderId(clOrderId);
    }
}

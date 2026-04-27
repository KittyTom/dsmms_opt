package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospOrder;

/**
 * 住院医嘱记录Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface BehospOrderMapper {
    /**
     * 查询住院医嘱记录
     *
     * @param behospOrderId 住院医嘱记录主键
     * @return 住院医嘱记录
     */
    public BehospOrder selectBehospOrderByBehospOrderId(Long behospOrderId);

    /**
     * 查询住院医嘱记录列表
     *
     * @param behospOrder 住院医嘱记录
     * @return 住院医嘱记录集合
     */
    public List<BehospOrder> selectBehospOrderList(BehospOrder behospOrder);

    /**
     * 新增住院医嘱记录
     *
     * @param behospOrder 住院医嘱记录
     * @return 结果
     */
    public int insertBehospOrder(BehospOrder behospOrder);

    /**
     * 修改住院医嘱记录
     *
     * @param behospOrder 住院医嘱记录
     * @return 结果
     */
    public int updateBehospOrder(BehospOrder behospOrder);

    /**
     * 删除住院医嘱记录
     *
     * @param behospOrderId 住院医嘱记录主键
     * @return 结果
     */
    public int deleteBehospOrderByBehospOrderId(Long behospOrderId);

    /**
     * 批量删除住院医嘱记录
     *
     * @param behospOrderIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBehospOrderByBehospOrderIds(String[] behospOrderIds);
}

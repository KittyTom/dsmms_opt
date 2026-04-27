package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.ClOrder;

/**
 * 门诊医嘱处方记录信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ClOrderMapper {
    /**
     * 查询门诊医嘱处方记录信息
     *
     * @param clOrderId 门诊医嘱处方记录信息主键
     * @return 门诊医嘱处方记录信息
     */
    public ClOrder selectClOrderByClOrderId(Long clOrderId);

    /**
     * 查询门诊医嘱处方记录信息列表
     *
     * @param clOrder 门诊医嘱处方记录信息
     * @return 门诊医嘱处方记录信息集合
     */
    public List<ClOrder> selectClOrderList(ClOrder clOrder);

    /**
     * 新增门诊医嘱处方记录信息
     *
     * @param clOrder 门诊医嘱处方记录信息
     * @return 结果
     */
    public int insertClOrder(ClOrder clOrder);

    /**
     * 修改门诊医嘱处方记录信息
     *
     * @param clOrder 门诊医嘱处方记录信息
     * @return 结果
     */
    public int updateClOrder(ClOrder clOrder);

    /**
     * 删除门诊医嘱处方记录信息
     *
     * @param clOrderId 门诊医嘱处方记录信息主键
     * @return 结果
     */
    public int deleteClOrderByClOrderId(Long clOrderId);

    /**
     * 批量删除门诊医嘱处方记录信息
     *
     * @param clOrderIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteClOrderByClOrderIds(String[] clOrderIds);
}

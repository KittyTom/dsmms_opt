package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospSurgery;

/**
 * 住院手术记录信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IBehospSurgeryService {
    /**
     * 查询住院手术记录信息
     *
     * @param behospSurgeryId 住院手术记录信息主键
     * @return 住院手术记录信息
     */
    public BehospSurgery selectBehospSurgeryByBehospSurgeryId(Long behospSurgeryId);

    /**
     * 查询住院手术记录信息列表
     *
     * @param behospSurgery 住院手术记录信息
     * @return 住院手术记录信息集合
     */
    public List<BehospSurgery> selectBehospSurgeryList(BehospSurgery behospSurgery);

    /**
     * 新增住院手术记录信息
     *
     * @param behospSurgery 住院手术记录信息
     * @return 结果
     */
    public int insertBehospSurgery(BehospSurgery behospSurgery);

    /**
     * 修改住院手术记录信息
     *
     * @param behospSurgery 住院手术记录信息
     * @return 结果
     */
    public int updateBehospSurgery(BehospSurgery behospSurgery);

    /**
     * 批量删除住院手术记录信息
     *
     * @param behospSurgeryIds 需要删除的住院手术记录信息主键集合
     * @return 结果
     */
    public int deleteBehospSurgeryByBehospSurgeryIds(String behospSurgeryIds);

    /**
     * 删除住院手术记录信息信息
     *
     * @param behospSurgeryId 住院手术记录信息主键
     * @return 结果
     */
    public int deleteBehospSurgeryByBehospSurgeryId(Long behospSurgeryId);
}

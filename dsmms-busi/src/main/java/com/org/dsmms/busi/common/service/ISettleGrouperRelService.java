package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.SettleGrouperRel;

import java.util.List;

/**
 * 结算方式分组器关系Service接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface ISettleGrouperRelService {
    /**
     * 查询结算方式分组器关系
     *
     * @param settleGrouperRelId 结算方式分组器关系主键
     * @return 结算方式分组器关系
     */
    public SettleGrouperRel selectSettleGrouperRelBySettleGrouperRelId(Long settleGrouperRelId);

    /**
     * 查询结算方式分组器关系列表
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结算方式分组器关系集合
     */
    public List<SettleGrouperRel> selectSettleGrouperRelList(SettleGrouperRel settleGrouperRel);

    /**
     * 新增结算方式分组器关系
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结果
     */
    public int insertSettleGrouperRel(SettleGrouperRel settleGrouperRel);

    /**
     * 修改结算方式分组器关系
     *
     * @param settleGrouperRel 结算方式分组器关系
     * @return 结果
     */
    public int updateSettleGrouperRel(SettleGrouperRel settleGrouperRel);

    /**
     * 批量删除结算方式分组器关系
     *
     * @param settleGrouperRelIds 需要删除的结算方式分组器关系主键集合
     * @return 结果
     */
    public int deleteSettleGrouperRelBySettleGrouperRelIds(String settleGrouperRelIds);

    /**
     * 删除结算方式分组器关系信息
     *
     * @param settleGrouperRelId 结算方式分组器关系主键
     * @return 结果
     */
    public int deleteSettleGrouperRelBySettleGrouperRelId(Long settleGrouperRelId);


    void deleteSettleGrouperRelByGroupeId(Long groupDictId);
}

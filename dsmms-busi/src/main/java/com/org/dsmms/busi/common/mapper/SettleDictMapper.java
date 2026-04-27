package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.SettleDict;

import java.util.List;

/**
 * 结算方式Mapper接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface SettleDictMapper {
    /**
     * 查询结算方式
     *
     * @param settleDictId 结算方式主键
     * @return 结算方式
     */
    public SettleDict selectSettleDictBySettleDictId(Long settleDictId);

    /**
     * 查询结算方式列表
     *
     * @param settleDict 结算方式
     * @return 结算方式集合
     */
    public List<SettleDict> selectSettleDictList(SettleDict settleDict);

    /**
     * 新增结算方式
     *
     * @param settleDict 结算方式
     * @return 结果
     */
    public int insertSettleDict(SettleDict settleDict);

    /**
     * 修改结算方式
     *
     * @param settleDict 结算方式
     * @return 结果
     */
    public int updateSettleDict(SettleDict settleDict);

    /**
     * 删除结算方式
     *
     * @param settleDictId 结算方式主键
     * @return 结果
     */
    public int deleteSettleDictBySettleDictId(Long settleDictId);

    /**
     * 批量删除结算方式
     *
     * @param settleDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSettleDictBySettleDictIds(String[] settleDictIds);

    void updateSettleDictStatus(SettleDict settleDict);
}

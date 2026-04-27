package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.SettleRatioDict;

import java.util.List;

/**
 * 结算点值费率Mapper接口
 *
 * @author Captain
 * @date 2022-11-26
 */
public interface SettleRatioDictMapper {
    /**
     * 查询结算点值费率
     *
     * @param settleRatioDictId 结算点值费率主键
     * @return 结算点值费率
     */
    public SettleRatioDict selectSettleRatioDictBySettleRatioDictId(Long settleRatioDictId);

    /**
     * 查询结算点值费率列表
     *
     * @param settleRatioDict 结算点值费率
     * @return 结算点值费率集合
     */
    public List<SettleRatioDict> selectSettleRatioDictList(SettleRatioDict settleRatioDict);

    /**
     * 新增结算点值费率
     *
     * @param settleRatioDict 结算点值费率
     * @return 结果
     */
    public int insertSettleRatioDict(SettleRatioDict settleRatioDict);

    /**
     * 修改结算点值费率
     *
     * @param settleRatioDict 结算点值费率
     * @return 结果
     */
    public int updateSettleRatioDict(SettleRatioDict settleRatioDict);

    /**
     * 删除结算点值费率
     *
     * @param settleRatioDictId 结算点值费率主键
     * @return 结果
     */
    public int deleteSettleRatioDictBySettleRatioDictId(Long settleRatioDictId);

    /**
     * 批量删除结算点值费率
     *
     * @param settleRatioDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSettleRatioDictBySettleRatioDictIds(String[] settleRatioDictIds);

    int insertSettleRatioDicts(List<SettleRatioDict> settleRatioDicts);

    List<String> selectAllYear();

    void deleteSettleRatioBySameFundAndSettle(SettleRatioDict settleRatioDict1);
}

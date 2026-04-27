package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.vo.exc.SettleDictExc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * 结算方式Service接口
 *
 * @author Captain
 * @date 2022-11-20
 */
public interface ISettleDictService {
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
     * 批量删除结算方式
     *
     * @param settleDictIds 需要删除的结算方式主键集合
     * @return 结果
     */
    public int deleteSettleDictBySettleDictIds(String settleDictIds);

    /**
     * 删除结算方式信息
     *
     * @param settleDictId 结算方式主键
     * @return 结果
     */
    public int deleteSettleDictBySettleDictId(Long settleDictId);

    int updateSettleStatus(Long settleDictId, Integer settleStatus);

    /**
     * 根据RW结算公式 获取 结算分值
     *
     * @param param
     * @return
     */
    public BigDecimal getSettleScore(Map<String, String> param);

    /**
     * 根据RW结算公式 获取 结算分值 ，入参中所有关于数值的部分是 BigDecimal
     *
     * @param param
     * @return
     */
    public BigDecimal getSettleScoreForDecimal(Map<String, Object> param);

    /**
     * 根据结算费用公式获取结算费用
     *
     * @param param
     * @return
     */
    public BigDecimal getSettleFee(Map<String, String> param);

    /**
     * 根据结算费用公式获取结算费用，入参中所有关于数值的部分是 BigDecimal
     *
     * @param param
     * @return
     */
    public BigDecimal getSettleFeeForDecimal(Map<String, Object> param);

    List<SettleDictExc> expectRemark(List<SettleDict> settleDicts);

    SettleDict isExist(List<SettleDict> allSettleDicts, String settleCode);

    /**
     * 校验公式是否合法
     *
     * @param formula     公式
     * @param formulaType 公式类型 rw 是结算分值公式， st是结算费用公式
     * @param settleCode  结算方式
     * @param settleType  分组类型
     * @return
     */
    public Map<String, String> validFormula(String formula, String formulaType, String settleCode, String settleType);

    /**
     * @description:获取结算方式
     * @Param : settCode
     * @Param : diagType
     * @Date: 2023/9/13 10:36
     * @Return: SettleDict
     */
    SettleDict selectSettleDictBySettleCodeAndSettleType(String settCode, String diagType);
}

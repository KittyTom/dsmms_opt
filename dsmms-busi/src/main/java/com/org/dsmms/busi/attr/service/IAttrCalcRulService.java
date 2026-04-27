package com.org.dsmms.busi.attr.service;

import com.org.dsmms.busi.attr.domain.AttrCalcRul;

import java.util.List;

/**
 * 属性计算规则Service接口
 *
 * @author Captain
 * @date 2022-11-07
 */
public interface IAttrCalcRulService {
    /**
     * 查询属性计算规则
     *
     * @param attrCalcRulId 属性计算规则主键
     * @return 属性计算规则
     */
    public AttrCalcRul selectAttrCalcRulByAttrCalcRulId(Long attrCalcRulId);

    /**
     * 查询属性计算规则列表
     *
     * @param attrCalcRul 属性计算规则
     * @return 属性计算规则集合
     */
    public List<AttrCalcRul> selectAttrCalcRulList(AttrCalcRul attrCalcRul);

    /**
     * 新增属性计算规则
     *
     * @param attrCalcRul 属性计算规则
     * @return 结果
     */
    public int insertAttrCalcRul(AttrCalcRul attrCalcRul);

    /**
     * 修改属性计算规则
     *
     * @param attrCalcRul 属性计算规则
     * @return 结果
     */
    public int updateAttrCalcRul(AttrCalcRul attrCalcRul);

    /**
     * 批量删除属性计算规则
     *
     * @param attrCalcRulIds 需要删除的属性计算规则主键集合
     * @return 结果
     */
    public int deleteAttrCalcRulByAttrCalcRulIds(String attrCalcRulIds);

    /**
     * 删除属性计算规则信息
     *
     * @param attrCalcRulId 属性计算规则主键
     * @return 结果
     */
    public int deleteAttrCalcRulByAttrCalcRulId(Long attrCalcRulId);
}

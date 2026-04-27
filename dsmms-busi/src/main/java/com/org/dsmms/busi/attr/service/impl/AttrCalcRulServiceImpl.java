package com.org.dsmms.busi.attr.service.impl;

import com.org.dsmms.busi.attr.domain.AttrCalcRul;
import com.org.dsmms.busi.attr.mapper.AttrCalcRulMapper;
import com.org.dsmms.busi.attr.service.IAttrCalcRulService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 属性计算规则Service业务层处理
 *
 * @author Captain
 * @date 2022-11-07
 */
@Service
public class AttrCalcRulServiceImpl implements IAttrCalcRulService {
    @Autowired
    private AttrCalcRulMapper attrCalcRulMapper;

    /**
     * 查询属性计算规则
     *
     * @param attrCalcRulId 属性计算规则主键
     * @return 属性计算规则
     */
    @Override
    public AttrCalcRul selectAttrCalcRulByAttrCalcRulId(Long attrCalcRulId) {
        return attrCalcRulMapper.selectAttrCalcRulByAttrCalcRulId(attrCalcRulId);
    }

    /**
     * 查询属性计算规则列表
     *
     * @param attrCalcRul 属性计算规则
     * @return 属性计算规则
     */
    @Override
    public List<AttrCalcRul> selectAttrCalcRulList(AttrCalcRul attrCalcRul) {
        return attrCalcRulMapper.selectAttrCalcRulList(attrCalcRul);
    }

    /**
     * 新增属性计算规则
     *
     * @param attrCalcRul 属性计算规则
     * @return 结果
     */
    @Override
    public int insertAttrCalcRul(AttrCalcRul attrCalcRul) {
        return attrCalcRulMapper.insertAttrCalcRul(attrCalcRul);
    }

    /**
     * 修改属性计算规则
     *
     * @param attrCalcRul 属性计算规则
     * @return 结果
     */
    @Override
    public int updateAttrCalcRul(AttrCalcRul attrCalcRul) {
        return attrCalcRulMapper.updateAttrCalcRul(attrCalcRul);
    }

    /**
     * 批量删除属性计算规则
     *
     * @param attrCalcRulIds 需要删除的属性计算规则主键
     * @return 结果
     */
    @Override
    public int deleteAttrCalcRulByAttrCalcRulIds(String attrCalcRulIds) {
        return attrCalcRulMapper.deleteAttrCalcRulByAttrCalcRulIds(Convert.toStrArray(attrCalcRulIds));
    }

    /**
     * 删除属性计算规则信息
     *
     * @param attrCalcRulId 属性计算规则主键
     * @return 结果
     */
    @Override
    public int deleteAttrCalcRulByAttrCalcRulId(Long attrCalcRulId) {
        return attrCalcRulMapper.deleteAttrCalcRulByAttrCalcRulId(attrCalcRulId);
    }
}

package com.org.dsmms.busi.attr.service.impl;

import com.org.dsmms.busi.attr.domain.AttrValueRel;
import com.org.dsmms.busi.attr.mapper.AttrValueRelMapper;
import com.org.dsmms.busi.attr.service.IAttrValueRelService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 属性值关联关系Service业务层处理
 *
 * @author Captain
 * @date 2022-11-07
 */
@Service
public class AttrValueRelServiceImpl implements IAttrValueRelService {
    @Autowired
    private AttrValueRelMapper attrValueRelMapper;

    /**
     * 查询属性值关联关系
     *
     * @param attrValueRelId 属性值关联关系主键
     * @return 属性值关联关系
     */
    @Override
    public AttrValueRel selectAttrValueRelByAttrValueRelId(Long attrValueRelId) {
        return attrValueRelMapper.selectAttrValueRelByAttrValueRelId(attrValueRelId);
    }

    /**
     * 查询属性值关联关系列表
     *
     * @param attrValueRel 属性值关联关系
     * @return 属性值关联关系
     */
    @Override
    public List<AttrValueRel> selectAttrValueRelList(AttrValueRel attrValueRel) {
        return attrValueRelMapper.selectAttrValueRelList(attrValueRel);
    }

    /**
     * 新增属性值关联关系
     *
     * @param attrValueRel 属性值关联关系
     * @return 结果
     */
    @Override
    public int insertAttrValueRel(AttrValueRel attrValueRel) {
        return attrValueRelMapper.insertAttrValueRel(attrValueRel);
    }

    /**
     * 修改属性值关联关系
     *
     * @param attrValueRel 属性值关联关系
     * @return 结果
     */
    @Override
    public int updateAttrValueRel(AttrValueRel attrValueRel) {
        return attrValueRelMapper.updateAttrValueRel(attrValueRel);
    }

    /**
     * 批量删除属性值关联关系
     *
     * @param attrValueRelIds 需要删除的属性值关联关系主键
     * @return 结果
     */
    @Override
    public int deleteAttrValueRelByAttrValueRelIds(String attrValueRelIds) {
        return attrValueRelMapper.deleteAttrValueRelByAttrValueRelIds(Convert.toStrArray(attrValueRelIds));
    }

    /**
     * 删除属性值关联关系信息
     *
     * @param attrValueRelId 属性值关联关系主键
     * @return 结果
     */
    @Override
    public int deleteAttrValueRelByAttrValueRelId(Long attrValueRelId) {
        return attrValueRelMapper.deleteAttrValueRelByAttrValueRelId(attrValueRelId);
    }
}

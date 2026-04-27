package com.org.dsmms.busi.attr.service;

import com.org.dsmms.busi.attr.domain.AttrValueRel;

import java.util.List;

/**
 * 属性值关联关系Service接口
 *
 * @author Captain
 * @date 2022-11-07
 */
public interface IAttrValueRelService {
    /**
     * 查询属性值关联关系
     *
     * @param attrValueRelId 属性值关联关系主键
     * @return 属性值关联关系
     */
    public AttrValueRel selectAttrValueRelByAttrValueRelId(Long attrValueRelId);

    /**
     * 查询属性值关联关系列表
     *
     * @param attrValueRel 属性值关联关系
     * @return 属性值关联关系集合
     */
    public List<AttrValueRel> selectAttrValueRelList(AttrValueRel attrValueRel);

    /**
     * 新增属性值关联关系
     *
     * @param attrValueRel 属性值关联关系
     * @return 结果
     */
    public int insertAttrValueRel(AttrValueRel attrValueRel);

    /**
     * 修改属性值关联关系
     *
     * @param attrValueRel 属性值关联关系
     * @return 结果
     */
    public int updateAttrValueRel(AttrValueRel attrValueRel);

    /**
     * 批量删除属性值关联关系
     *
     * @param attrValueRelIds 需要删除的属性值关联关系主键集合
     * @return 结果
     */
    public int deleteAttrValueRelByAttrValueRelIds(String attrValueRelIds);

    /**
     * 删除属性值关联关系信息
     *
     * @param attrValueRelId 属性值关联关系主键
     * @return 结果
     */
    public int deleteAttrValueRelByAttrValueRelId(Long attrValueRelId);
}

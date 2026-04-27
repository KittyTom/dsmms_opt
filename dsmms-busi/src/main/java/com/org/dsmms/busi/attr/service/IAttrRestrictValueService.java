package com.org.dsmms.busi.attr.service;

import com.org.dsmms.busi.attr.domain.AttrRestrictValue;

import java.util.List;

/**
 * 描述一个属性的属性值的范围Service接口
 *
 * @author Captain
 * @date 2022-11-07
 */
public interface IAttrRestrictValueService {
    /**
     * 查询描述一个属性的属性值的范围
     *
     * @param restrictValueId 描述一个属性的属性值的范围主键
     * @return 描述一个属性的属性值的范围
     */
    public AttrRestrictValue selectAttrRestrictValueByRestrictValueId(Long restrictValueId);

    /**
     * 查询描述一个属性的属性值的范围列表
     *
     * @param attrRestrictValue 描述一个属性的属性值的范围
     * @return 描述一个属性的属性值的范围集合
     */
    public List<AttrRestrictValue> selectAttrRestrictValueList(AttrRestrictValue attrRestrictValue);

    /**
     * 新增描述一个属性的属性值的范围
     *
     * @param attrRestrictValue 描述一个属性的属性值的范围
     * @return 结果
     */
    public int insertAttrRestrictValue(AttrRestrictValue attrRestrictValue);

    /**
     * 修改描述一个属性的属性值的范围
     *
     * @param attrRestrictValue 描述一个属性的属性值的范围
     * @return 结果
     */
    public int updateAttrRestrictValue(AttrRestrictValue attrRestrictValue);

    /**
     * 批量删除描述一个属性的属性值的范围
     *
     * @param restrictValueIds 需要删除的描述一个属性的属性值的范围主键集合
     * @return 结果
     */
    public int deleteAttrRestrictValueByRestrictValueIds(String restrictValueIds);

    /**
     * 删除描述一个属性的属性值的范围信息
     *
     * @param restrictValueId 描述一个属性的属性值的范围主键
     * @return 结果
     */
    public int deleteAttrRestrictValueByRestrictValueId(Long restrictValueId);
}

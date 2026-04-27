package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListOperationAttr;

import java.util.List;

/**
 * 手术列属性Service接口
 *
 * @author Captain
 * @date 2023-06-18
 */
public interface IListOperationAttrService {
    /**
     * 查询手术列属性
     *
     * @param listOperationAttrId 手术列属性主键
     * @return 手术列属性
     */
    public ListOperationAttr selectListOperationAttrByListOperationAttrId(Long listOperationAttrId);

    /**
     * 查询手术列属性列表
     *
     * @param listOperationAttr 手术列属性
     * @return 手术列属性集合
     */
    public List<ListOperationAttr> selectListOperationAttrList(ListOperationAttr listOperationAttr);

    /**
     * 新增手术列属性
     *
     * @param listOperationAttr 手术列属性
     * @return 结果
     */
    public int insertListOperationAttr(ListOperationAttr listOperationAttr);

    /**
     * 修改手术列属性
     *
     * @param listOperationAttr 手术列属性
     * @return 结果
     */
    public int updateListOperationAttr(ListOperationAttr listOperationAttr);

    /**
     * 批量删除手术列属性
     *
     * @param listOperationAttrIds 需要删除的手术列属性主键集合
     * @return 结果
     */
    public int deleteListOperationAttrByListOperationAttrIds(String listOperationAttrIds);

    /**
     * 删除手术列属性信息
     *
     * @param listOperationAttrId 手术列属性主键
     * @return 结果
     */
    public int deleteListOperationAttrByListOperationAttrId(Long listOperationAttrId);
}

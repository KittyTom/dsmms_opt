package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.ListOperationAttrHis;

import java.util.List;

/**
 * 手术列属性历史Mapper接口
 *
 * @author Captain
 * @date 2023-06-18
 */
public interface ListOperationAttrHisMapper {
    /**
     * 查询手术列属性历史
     *
     * @param listOperationAttrHisId 手术列属性历史主键
     * @return 手术列属性历史
     */
    public ListOperationAttrHis selectListOperationAttrHisByListOperationAttrHisId(Long listOperationAttrHisId);

    /**
     * 查询手术列属性历史列表
     *
     * @param listOperationAttrHis 手术列属性历史
     * @return 手术列属性历史集合
     */
    public List<ListOperationAttrHis> selectListOperationAttrHisList(ListOperationAttrHis listOperationAttrHis);

    /**
     * 新增手术列属性历史
     *
     * @param listOperationAttrHis 手术列属性历史
     * @return 结果
     */
    public int insertListOperationAttrHis(ListOperationAttrHis listOperationAttrHis);

    /**
     * 修改手术列属性历史
     *
     * @param listOperationAttrHis 手术列属性历史
     * @return 结果
     */
    public int updateListOperationAttrHis(ListOperationAttrHis listOperationAttrHis);

    /**
     * 删除手术列属性历史
     *
     * @param listOperationAttrHisId 手术列属性历史主键
     * @return 结果
     */
    public int deleteListOperationAttrHisByListOperationAttrHisId(Long listOperationAttrHisId);

    /**
     * 批量删除手术列属性历史
     *
     * @param listOperationAttrHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteListOperationAttrHisByListOperationAttrHisIds(String[] listOperationAttrHisIds);
}

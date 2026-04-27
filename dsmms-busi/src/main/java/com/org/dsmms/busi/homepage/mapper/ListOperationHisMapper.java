package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.ListOperationHis;

import java.util.List;

/**
 * 手术列历史Mapper接口
 *
 * @author Captain
 * @date 2022-12-23
 */
public interface ListOperationHisMapper {
    /**
     * 查询手术列历史
     *
     * @param listOperationHisId 手术列历史主键
     * @return 手术列历史
     */
    public ListOperationHis selectListOperationHisByListOperationHisId(Long listOperationHisId);

    /**
     * 查询手术列历史列表
     *
     * @param listOperationHis 手术列历史
     * @return 手术列历史集合
     */
    public List<ListOperationHis> selectListOperationHisList(ListOperationHis listOperationHis);

    /**
     * 新增手术列历史
     *
     * @param listOperationHis 手术列历史
     * @return 结果
     */
    public int insertListOperationHis(ListOperationHis listOperationHis);

    /**
     * 修改手术列历史
     *
     * @param listOperationHis 手术列历史
     * @return 结果
     */
    public int updateListOperationHis(ListOperationHis listOperationHis);

    /**
     * 删除手术列历史
     *
     * @param listOperationHisId 手术列历史主键
     * @return 结果
     */
    public int deleteListOperationHisByListOperationHisId(Long listOperationHisId);

    /**
     * 批量删除手术列历史
     *
     * @param listOperationHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteListOperationHisByListOperationHisIds(String[] listOperationHisIds);
}

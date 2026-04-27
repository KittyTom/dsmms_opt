package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListOperationAttrHis;
import com.org.dsmms.busi.homepage.mapper.ListOperationAttrHisMapper;
import com.org.dsmms.busi.homepage.service.IListOperationAttrHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 手术列属性历史Service业务层处理
 *
 * @author Captain
 * @date 2023-06-18
 */
@Service
public class ListOperationAttrHisServiceImpl implements IListOperationAttrHisService {
    @Autowired
    private ListOperationAttrHisMapper listOperationAttrHisMapper;

    /**
     * 查询手术列属性历史
     *
     * @param listOperationAttrHisId 手术列属性历史主键
     * @return 手术列属性历史
     */
    @Override
    public ListOperationAttrHis selectListOperationAttrHisByListOperationAttrHisId(Long listOperationAttrHisId) {
        return listOperationAttrHisMapper.selectListOperationAttrHisByListOperationAttrHisId(listOperationAttrHisId);
    }

    /**
     * 查询手术列属性历史列表
     *
     * @param listOperationAttrHis 手术列属性历史
     * @return 手术列属性历史
     */
    @Override
    public List<ListOperationAttrHis> selectListOperationAttrHisList(ListOperationAttrHis listOperationAttrHis) {
        return listOperationAttrHisMapper.selectListOperationAttrHisList(listOperationAttrHis);
    }

    /**
     * 新增手术列属性历史
     *
     * @param listOperationAttrHis 手术列属性历史
     * @return 结果
     */
    @Override
    public int insertListOperationAttrHis(ListOperationAttrHis listOperationAttrHis) {
        return listOperationAttrHisMapper.insertListOperationAttrHis(listOperationAttrHis);
    }

    /**
     * 修改手术列属性历史
     *
     * @param listOperationAttrHis 手术列属性历史
     * @return 结果
     */
    @Override
    public int updateListOperationAttrHis(ListOperationAttrHis listOperationAttrHis) {
        return listOperationAttrHisMapper.updateListOperationAttrHis(listOperationAttrHis);
    }

    /**
     * 批量删除手术列属性历史
     *
     * @param listOperationAttrHisIds 需要删除的手术列属性历史主键
     * @return 结果
     */
    @Override
    public int deleteListOperationAttrHisByListOperationAttrHisIds(String listOperationAttrHisIds) {
        return listOperationAttrHisMapper.deleteListOperationAttrHisByListOperationAttrHisIds(Convert.toStrArray(listOperationAttrHisIds));
    }

    /**
     * 删除手术列属性历史信息
     *
     * @param listOperationAttrHisId 手术列属性历史主键
     * @return 结果
     */
    @Override
    public int deleteListOperationAttrHisByListOperationAttrHisId(Long listOperationAttrHisId) {
        return listOperationAttrHisMapper.deleteListOperationAttrHisByListOperationAttrHisId(listOperationAttrHisId);
    }
}

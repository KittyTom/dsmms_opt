package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListOperationHis;
import com.org.dsmms.busi.homepage.mapper.ListOperationHisMapper;
import com.org.dsmms.busi.homepage.service.IListOperationHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 手术列历史Service业务层处理
 *
 * @author Captain
 * @date 2022-12-23
 */
@Service
public class ListOperationHisServiceImpl implements IListOperationHisService {
    @Autowired
    private ListOperationHisMapper listOperationHisMapper;

    /**
     * 查询手术列历史
     *
     * @param listOperationHisId 手术列历史主键
     * @return 手术列历史
     */
    @Override
    public ListOperationHis selectListOperationHisByListOperationHisId(Long listOperationHisId) {
        return listOperationHisMapper.selectListOperationHisByListOperationHisId(listOperationHisId);
    }

    /**
     * 查询手术列历史列表
     *
     * @param listOperationHis 手术列历史
     * @return 手术列历史
     */
    @Override
    public List<ListOperationHis> selectListOperationHisList(ListOperationHis listOperationHis) {
        return listOperationHisMapper.selectListOperationHisList(listOperationHis);
    }

    /**
     * 新增手术列历史
     *
     * @param listOperationHis 手术列历史
     * @return 结果
     */
    @Override
    public int insertListOperationHis(ListOperationHis listOperationHis) {
        return listOperationHisMapper.insertListOperationHis(listOperationHis);
    }

    /**
     * 修改手术列历史
     *
     * @param listOperationHis 手术列历史
     * @return 结果
     */
    @Override
    public int updateListOperationHis(ListOperationHis listOperationHis) {
        return listOperationHisMapper.updateListOperationHis(listOperationHis);
    }

    /**
     * 批量删除手术列历史
     *
     * @param listOperationHisIds 需要删除的手术列历史主键
     * @return 结果
     */
    @Override
    public int deleteListOperationHisByListOperationHisIds(String listOperationHisIds) {
        return listOperationHisMapper.deleteListOperationHisByListOperationHisIds(Convert.toStrArray(listOperationHisIds));
    }

    /**
     * 删除手术列历史信息
     *
     * @param listOperationHisId 手术列历史主键
     * @return 结果
     */
    @Override
    public int deleteListOperationHisByListOperationHisId(Long listOperationHisId) {
        return listOperationHisMapper.deleteListOperationHisByListOperationHisId(listOperationHisId);
    }
}

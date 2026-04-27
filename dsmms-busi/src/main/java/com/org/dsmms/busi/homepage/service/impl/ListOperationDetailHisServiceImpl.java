package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListOperationDetailHis;
import com.org.dsmms.busi.homepage.mapper.ListOperationDetailHisMapper;
import com.org.dsmms.busi.homepage.service.IListOperationDetailHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 手术明细历史Service业务层处理
 *
 * @author Captain
 * @date 2022-12-23
 */
@Service
public class ListOperationDetailHisServiceImpl implements IListOperationDetailHisService {
    @Autowired
    private ListOperationDetailHisMapper listOperationDetailHisMapper;

    /**
     * 查询手术明细历史
     *
     * @param listOperationDetailHisId 手术明细历史主键
     * @return 手术明细历史
     */
    @Override
    public ListOperationDetailHis selectListOperationDetailHisByListOperationDetailHisId(Long listOperationDetailHisId) {
        return listOperationDetailHisMapper.selectListOperationDetailHisByListOperationDetailHisId(listOperationDetailHisId);
    }

    /**
     * 查询手术明细历史列表
     *
     * @param listOperationDetailHis 手术明细历史
     * @return 手术明细历史
     */
    @Override
    public List<ListOperationDetailHis> selectListOperationDetailHisList(ListOperationDetailHis listOperationDetailHis) {
        return listOperationDetailHisMapper.selectListOperationDetailHisList(listOperationDetailHis);
    }

    /**
     * 新增手术明细历史
     *
     * @param listOperationDetailHis 手术明细历史
     * @return 结果
     */
    @Override
    public int insertListOperationDetailHis(ListOperationDetailHis listOperationDetailHis) {
        return listOperationDetailHisMapper.insertListOperationDetailHis(listOperationDetailHis);
    }

    /**
     * 修改手术明细历史
     *
     * @param listOperationDetailHis 手术明细历史
     * @return 结果
     */
    @Override
    public int updateListOperationDetailHis(ListOperationDetailHis listOperationDetailHis) {
        return listOperationDetailHisMapper.updateListOperationDetailHis(listOperationDetailHis);
    }

    /**
     * 批量删除手术明细历史
     *
     * @param listOperationDetailHisIds 需要删除的手术明细历史主键
     * @return 结果
     */
    @Override
    public int deleteListOperationDetailHisByListOperationDetailHisIds(String listOperationDetailHisIds) {
        return listOperationDetailHisMapper.deleteListOperationDetailHisByListOperationDetailHisIds(Convert.toStrArray(listOperationDetailHisIds));
    }

    /**
     * 删除手术明细历史信息
     *
     * @param listOperationDetailHisId 手术明细历史主键
     * @return 结果
     */
    @Override
    public int deleteListOperationDetailHisByListOperationDetailHisId(Long listOperationDetailHisId) {
        return listOperationDetailHisMapper.deleteListOperationDetailHisByListOperationDetailHisId(listOperationDetailHisId);
    }
}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeesHis;
import com.org.dsmms.busi.homepage.mapper.ListFeesHisMapper;
import com.org.dsmms.busi.homepage.service.IListFeesHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 费用明细历史Service业务层处理
 *
 * @author Captain
 * @date 2023-09-06
 */
@Service
public class ListFeesHisServiceImpl implements IListFeesHisService {
    @Autowired
    private ListFeesHisMapper listFeesHisMapper;

    /**
     * 查询费用明细历史
     *
     * @param listFeeHisId 费用明细历史主键
     * @return 费用明细历史
     */
    @Override
    public ListFeesHis selectListFeesHisByListFeeHisId(Long listFeeHisId) {
        return listFeesHisMapper.selectListFeesHisByListFeeHisId(listFeeHisId);
    }

    /**
     * 查询费用明细历史列表
     *
     * @param listFeesHis 费用明细历史
     * @return 费用明细历史
     */
    @Override
    public List<ListFeesHis> selectListFeesHisList(ListFeesHis listFeesHis) {
        return listFeesHisMapper.selectListFeesHisList(listFeesHis);
    }

    /**
     * 新增费用明细历史
     *
     * @param listFeesHis 费用明细历史
     * @return 结果
     */
    @Override
    public int insertListFeesHis(ListFeesHis listFeesHis) {
        return listFeesHisMapper.insertListFeesHis(listFeesHis);
    }

    /**
     * 修改费用明细历史
     *
     * @param listFeesHis 费用明细历史
     * @return 结果
     */
    @Override
    public int updateListFeesHis(ListFeesHis listFeesHis) {
        return listFeesHisMapper.updateListFeesHis(listFeesHis);
    }

    /**
     * 批量删除费用明细历史
     *
     * @param listFeeHisIds 需要删除的费用明细历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeesHisByListFeeHisIds(String listFeeHisIds) {
        return listFeesHisMapper.deleteListFeesHisByListFeeHisIds(Convert.toStrArray(listFeeHisIds));
    }

    /**
     * 删除费用明细历史信息
     *
     * @param listFeeHisId 费用明细历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeesHisByListFeeHisId(Long listFeeHisId) {
        return listFeesHisMapper.deleteListFeesHisByListFeeHisId(listFeeHisId);
    }
}

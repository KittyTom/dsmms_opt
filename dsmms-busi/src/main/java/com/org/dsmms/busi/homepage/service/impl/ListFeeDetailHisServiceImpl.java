package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeeDetailHis;
import com.org.dsmms.busi.homepage.mapper.ListFeeDetailHisMapper;
import com.org.dsmms.busi.homepage.service.IListFeeDetailHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 费用明细详细历史Service业务层处理
 *
 * @author Captain
 * @date 2023-09-21
 */
@Service
public class ListFeeDetailHisServiceImpl implements IListFeeDetailHisService {
    @Autowired
    private ListFeeDetailHisMapper listFeeDetailHisMapper;

    /**
     * 查询费用明细详细历史
     *
     * @param listFeeDetailHisId 费用明细详细历史主键
     * @return 费用明细详细历史
     */
    @Override
    public ListFeeDetailHis selectListFeeDetailHisByListFeeDetailHisId(Long listFeeDetailHisId) {
        return listFeeDetailHisMapper.selectListFeeDetailHisByListFeeDetailHisId(listFeeDetailHisId);
    }

    /**
     * 查询费用明细详细历史列表
     *
     * @param listFeeDetailHis 费用明细详细历史
     * @return 费用明细详细历史
     */
    @Override
    public List<ListFeeDetailHis> selectListFeeDetailHisList(ListFeeDetailHis listFeeDetailHis) {
        return listFeeDetailHisMapper.selectListFeeDetailHisList(listFeeDetailHis);
    }

    /**
     * 新增费用明细详细历史
     *
     * @param listFeeDetailHis 费用明细详细历史
     * @return 结果
     */
    @Override
    public int insertListFeeDetailHis(ListFeeDetailHis listFeeDetailHis) {
        return listFeeDetailHisMapper.insertListFeeDetailHis(listFeeDetailHis);
    }

    /**
     * 修改费用明细详细历史
     *
     * @param listFeeDetailHis 费用明细详细历史
     * @return 结果
     */
    @Override
    public int updateListFeeDetailHis(ListFeeDetailHis listFeeDetailHis) {
        return listFeeDetailHisMapper.updateListFeeDetailHis(listFeeDetailHis);
    }

    /**
     * 批量删除费用明细详细历史
     *
     * @param listFeeDetailHisIds 需要删除的费用明细详细历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeeDetailHisByListFeeDetailHisIds(String listFeeDetailHisIds) {
        return listFeeDetailHisMapper.deleteListFeeDetailHisByListFeeDetailHisIds(Convert.toStrArray(listFeeDetailHisIds));
    }

    /**
     * 删除费用明细详细历史信息
     *
     * @param listFeeDetailHisId 费用明细详细历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeeDetailHisByListFeeDetailHisId(Long listFeeDetailHisId) {
        return listFeeDetailHisMapper.deleteListFeeDetailHisByListFeeDetailHisId(listFeeDetailHisId);
    }
}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeesDetailHis;
import com.org.dsmms.busi.homepage.mapper.ListFeesDetailHisMapper;
import com.org.dsmms.busi.homepage.service.IListFeesDetailHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 费用明细信息记录历史Service业务层处理
 *
 * @author Captain
 * @date 2023-12-26
 */
@Service
public class ListFeesDetailHisServiceImpl implements IListFeesDetailHisService {
    @Autowired
    private ListFeesDetailHisMapper listFeesDetailHisMapper;

    /**
     * 查询费用明细信息记录历史
     *
     * @param listFeesDetailHisId 费用明细信息记录历史主键
     * @return 费用明细信息记录历史
     */
    @Override
    public ListFeesDetailHis selectListFeesDetailHisByListFeesDetailHisId(Long listFeesDetailHisId) {
        return listFeesDetailHisMapper.selectListFeesDetailHisByListFeesDetailHisId(listFeesDetailHisId);
    }

    /**
     * 查询费用明细信息记录历史列表
     *
     * @param listFeesDetailHis 费用明细信息记录历史
     * @return 费用明细信息记录历史
     */
    @Override
    public List<ListFeesDetailHis> selectListFeesDetailHisList(ListFeesDetailHis listFeesDetailHis) {
        return listFeesDetailHisMapper.selectListFeesDetailHisList(listFeesDetailHis);
    }

    /**
     * 新增费用明细信息记录历史
     *
     * @param listFeesDetailHis 费用明细信息记录历史
     * @return 结果
     */
    @Override
    public int insertListFeesDetailHis(ListFeesDetailHis listFeesDetailHis) {
        return listFeesDetailHisMapper.insertListFeesDetailHis(listFeesDetailHis);
    }

    /**
     * 修改费用明细信息记录历史
     *
     * @param listFeesDetailHis 费用明细信息记录历史
     * @return 结果
     */
    @Override
    public int updateListFeesDetailHis(ListFeesDetailHis listFeesDetailHis) {
        return listFeesDetailHisMapper.updateListFeesDetailHis(listFeesDetailHis);
    }

    /**
     * 批量删除费用明细信息记录历史
     *
     * @param listFeesDetailHisIds 需要删除的费用明细信息记录历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeesDetailHisByListFeesDetailHisIds(String listFeesDetailHisIds) {
        return listFeesDetailHisMapper.deleteListFeesDetailHisByListFeesDetailHisIds(Convert.toStrArray(listFeesDetailHisIds));
    }

    /**
     * 删除费用明细信息记录历史信息
     *
     * @param listFeesDetailHisId 费用明细信息记录历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeesDetailHisByListFeesDetailHisId(Long listFeesDetailHisId) {
        return listFeesDetailHisMapper.deleteListFeesDetailHisByListFeesDetailHisId(listFeesDetailHisId);
    }
}

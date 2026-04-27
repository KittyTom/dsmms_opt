package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeeHis;
import com.org.dsmms.busi.homepage.mapper.ListFeeHisMapper;
import com.org.dsmms.busi.homepage.service.IListFeeHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收费明细历史Service业务层处理
 *
 * @author Captain
 * @date 2022-12-23
 */
@Service
public class ListFeeHisServiceImpl implements IListFeeHisService {
    @Autowired
    private ListFeeHisMapper listFeeHisMapper;

    /**
     * 查询收费明细历史
     *
     * @param listFeeHisId 收费明细历史主键
     * @return 收费明细历史
     */
    @Override
    public ListFeeHis selectListFeeHisByListFeeHisId(Long listFeeHisId) {
        return listFeeHisMapper.selectListFeeHisByListFeeHisId(listFeeHisId);
    }

    /**
     * 查询收费明细历史列表
     *
     * @param listFeeHis 收费明细历史
     * @return 收费明细历史
     */
    @Override
    public List<ListFeeHis> selectListFeeHisList(ListFeeHis listFeeHis) {
        return listFeeHisMapper.selectListFeeHisList(listFeeHis);
    }

    /**
     * 新增收费明细历史
     *
     * @param listFeeHis 收费明细历史
     * @return 结果
     */
    @Override
    public int insertListFeeHis(ListFeeHis listFeeHis) {
        return listFeeHisMapper.insertListFeeHis(listFeeHis);
    }

    /**
     * 修改收费明细历史
     *
     * @param listFeeHis 收费明细历史
     * @return 结果
     */
    @Override
    public int updateListFeeHis(ListFeeHis listFeeHis) {
        return listFeeHisMapper.updateListFeeHis(listFeeHis);
    }

    /**
     * 批量删除收费明细历史
     *
     * @param listFeeHisIds 需要删除的收费明细历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeeHisByListFeeHisIds(String listFeeHisIds) {
        return listFeeHisMapper.deleteListFeeHisByListFeeHisIds(Convert.toStrArray(listFeeHisIds));
    }

    /**
     * 删除收费明细历史信息
     *
     * @param listFeeHisId 收费明细历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeeHisByListFeeHisId(Long listFeeHisId) {
        return listFeeHisMapper.deleteListFeeHisByListFeeHisId(listFeeHisId);
    }
}

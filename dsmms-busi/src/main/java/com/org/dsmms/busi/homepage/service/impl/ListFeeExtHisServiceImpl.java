package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeeExtHis;
import com.org.dsmms.busi.homepage.mapper.ListFeeExtHisMapper;
import com.org.dsmms.busi.homepage.service.IListFeeExtHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收费明细扩展历史Service业务层处理
 *
 * @author Captain
 * @date 2023-01-05
 */
@Service
public class ListFeeExtHisServiceImpl implements IListFeeExtHisService {
    @Autowired
    private ListFeeExtHisMapper listFeeExtHisMapper;

    /**
     * 查询收费明细扩展历史
     *
     * @param listFeeExtHisId 收费明细扩展历史主键
     * @return 收费明细扩展历史
     */
    @Override
    public ListFeeExtHis selectListFeeExtHisByListFeeExtHisId(Long listFeeExtHisId) {
        return listFeeExtHisMapper.selectListFeeExtHisByListFeeExtHisId(listFeeExtHisId);
    }

    /**
     * 查询收费明细扩展历史列表
     *
     * @param listFeeExtHis 收费明细扩展历史
     * @return 收费明细扩展历史
     */
    @Override
    public List<ListFeeExtHis> selectListFeeExtHisList(ListFeeExtHis listFeeExtHis) {
        return listFeeExtHisMapper.selectListFeeExtHisList(listFeeExtHis);
    }

    /**
     * 新增收费明细扩展历史
     *
     * @param listFeeExtHis 收费明细扩展历史
     * @return 结果
     */
    @Override
    public int insertListFeeExtHis(ListFeeExtHis listFeeExtHis) {
        return listFeeExtHisMapper.insertListFeeExtHis(listFeeExtHis);
    }

    /**
     * 修改收费明细扩展历史
     *
     * @param listFeeExtHis 收费明细扩展历史
     * @return 结果
     */
    @Override
    public int updateListFeeExtHis(ListFeeExtHis listFeeExtHis) {
        return listFeeExtHisMapper.updateListFeeExtHis(listFeeExtHis);
    }

    /**
     * 批量删除收费明细扩展历史
     *
     * @param listFeeExtHisIds 需要删除的收费明细扩展历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeeExtHisByListFeeExtHisIds(String listFeeExtHisIds) {
        return listFeeExtHisMapper.deleteListFeeExtHisByListFeeExtHisIds(Convert.toStrArray(listFeeExtHisIds));
    }

    /**
     * 删除收费明细扩展历史信息
     *
     * @param listFeeExtHisId 收费明细扩展历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeeExtHisByListFeeExtHisId(Long listFeeExtHisId) {
        return listFeeExtHisMapper.deleteListFeeExtHisByListFeeExtHisId(listFeeExtHisId);
    }
}

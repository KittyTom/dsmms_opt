package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeeAttrHis;
import com.org.dsmms.busi.homepage.mapper.ListFeeAttrHisMapper;
import com.org.dsmms.busi.homepage.service.IListFeeAttrHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收费明细属性历史Service业务层处理
 *
 * @author Captain
 * @date 2023-06-18
 */
@Service
public class ListFeeAttrHisServiceImpl implements IListFeeAttrHisService {
    @Autowired
    private ListFeeAttrHisMapper listFeeAttrHisMapper;

    /**
     * 查询收费明细属性历史
     *
     * @param listFeeAttrHisId 收费明细属性历史主键
     * @return 收费明细属性历史
     */
    @Override
    public ListFeeAttrHis selectListFeeAttrHisByListFeeAttrHisId(Long listFeeAttrHisId) {
        return listFeeAttrHisMapper.selectListFeeAttrHisByListFeeAttrHisId(listFeeAttrHisId);
    }

    /**
     * 查询收费明细属性历史列表
     *
     * @param listFeeAttrHis 收费明细属性历史
     * @return 收费明细属性历史
     */
    @Override
    public List<ListFeeAttrHis> selectListFeeAttrHisList(ListFeeAttrHis listFeeAttrHis) {
        return listFeeAttrHisMapper.selectListFeeAttrHisList(listFeeAttrHis);
    }

    /**
     * 新增收费明细属性历史
     *
     * @param listFeeAttrHis 收费明细属性历史
     * @return 结果
     */
    @Override
    public int insertListFeeAttrHis(ListFeeAttrHis listFeeAttrHis) {
        return listFeeAttrHisMapper.insertListFeeAttrHis(listFeeAttrHis);
    }

    /**
     * 修改收费明细属性历史
     *
     * @param listFeeAttrHis 收费明细属性历史
     * @return 结果
     */
    @Override
    public int updateListFeeAttrHis(ListFeeAttrHis listFeeAttrHis) {
        return listFeeAttrHisMapper.updateListFeeAttrHis(listFeeAttrHis);
    }

    /**
     * 批量删除收费明细属性历史
     *
     * @param listFeeAttrHisIds 需要删除的收费明细属性历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeeAttrHisByListFeeAttrHisIds(String listFeeAttrHisIds) {
        return listFeeAttrHisMapper.deleteListFeeAttrHisByListFeeAttrHisIds(Convert.toStrArray(listFeeAttrHisIds));
    }

    /**
     * 删除收费明细属性历史信息
     *
     * @param listFeeAttrHisId 收费明细属性历史主键
     * @return 结果
     */
    @Override
    public int deleteListFeeAttrHisByListFeeAttrHisId(Long listFeeAttrHisId) {
        return listFeeAttrHisMapper.deleteListFeeAttrHisByListFeeAttrHisId(listFeeAttrHisId);
    }
}

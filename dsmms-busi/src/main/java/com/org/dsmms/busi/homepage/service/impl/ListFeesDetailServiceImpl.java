package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeesDetail;
import com.org.dsmms.busi.homepage.mapper.ListFeesDetailMapper;
import com.org.dsmms.busi.homepage.service.IListFeesDetailService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 费用明细信息记录Service业务层处理
 *
 * @author Captain
 * @date 2023-12-26
 */
@Service
public class ListFeesDetailServiceImpl implements IListFeesDetailService {
    @Autowired
    private ListFeesDetailMapper listFeesDetailMapper;

    /**
     * 查询费用明细信息记录
     *
     * @param listFeesDetailId 费用明细信息记录主键
     * @return 费用明细信息记录
     */
    @Override
    public ListFeesDetail selectListFeesDetailByListFeesDetailId(Long listFeesDetailId) {
        return listFeesDetailMapper.selectListFeesDetailByListFeesDetailId(listFeesDetailId);
    }

    /**
     * 查询费用明细信息记录列表
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 费用明细信息记录
     */
    @Override
    public List<ListFeesDetail> selectListFeesDetailList(ListFeesDetail listFeesDetail) {
        return listFeesDetailMapper.selectListFeesDetailList(listFeesDetail);
    }

    /**
     * 新增费用明细信息记录
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 结果
     */
    @Override
    public int insertListFeesDetail(ListFeesDetail listFeesDetail) {
        return listFeesDetailMapper.insertListFeesDetail(listFeesDetail);
    }

    /**
     * 修改费用明细信息记录
     *
     * @param listFeesDetail 费用明细信息记录
     * @return 结果
     */
    @Override
    public int updateListFeesDetail(ListFeesDetail listFeesDetail) {
        return listFeesDetailMapper.updateListFeesDetail(listFeesDetail);
    }

    /**
     * 批量删除费用明细信息记录
     *
     * @param listFeesDetailIds 需要删除的费用明细信息记录主键
     * @return 结果
     */
    @Override
    public int deleteListFeesDetailByListFeesDetailIds(String listFeesDetailIds) {
        return listFeesDetailMapper.deleteListFeesDetailByListFeesDetailIds(Convert.toStrArray(listFeesDetailIds));
    }

    /**
     * 删除费用明细信息记录信息
     *
     * @param listFeesDetailId 费用明细信息记录主键
     * @return 结果
     */
    @Override
    public int deleteListFeesDetailByListFeesDetailId(Long listFeesDetailId) {
        return listFeesDetailMapper.deleteListFeesDetailByListFeesDetailId(listFeesDetailId);
    }
}

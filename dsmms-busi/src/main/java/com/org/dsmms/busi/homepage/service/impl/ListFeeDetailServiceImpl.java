package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeeDetail;
import com.org.dsmms.busi.homepage.mapper.ListFeeDetailMapper;
import com.org.dsmms.busi.homepage.service.IListFeeDetailService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 费用明细详细Service业务层处理
 *
 * @author Captain
 * @date 2023-09-21
 */
@Service
public class ListFeeDetailServiceImpl implements IListFeeDetailService {
    @Autowired
    private ListFeeDetailMapper listFeeDetailMapper;

    /**
     * 查询费用明细详细
     *
     * @param listFeeDetailId 费用明细详细主键
     * @return 费用明细详细
     */
    @Override
    public ListFeeDetail selectListFeeDetailByListFeeDetailId(Long listFeeDetailId) {
        return listFeeDetailMapper.selectListFeeDetailByListFeeDetailId(listFeeDetailId);
    }

    /**
     * 查询费用明细详细列表
     *
     * @param listFeeDetail 费用明细详细
     * @return 费用明细详细
     */
    @Override
    public List<ListFeeDetail> selectListFeeDetailList(ListFeeDetail listFeeDetail) {
        return listFeeDetailMapper.selectListFeeDetailList(listFeeDetail);
    }

    /**
     * 新增费用明细详细
     *
     * @param listFeeDetail 费用明细详细
     * @return 结果
     */
    @Override
    public int insertListFeeDetail(ListFeeDetail listFeeDetail) {
        return listFeeDetailMapper.insertListFeeDetail(listFeeDetail);
    }

    /**
     * 修改费用明细详细
     *
     * @param listFeeDetail 费用明细详细
     * @return 结果
     */
    @Override
    public int updateListFeeDetail(ListFeeDetail listFeeDetail) {
        return listFeeDetailMapper.updateListFeeDetail(listFeeDetail);
    }

    /**
     * 批量删除费用明细详细
     *
     * @param listFeeDetailIds 需要删除的费用明细详细主键
     * @return 结果
     */
    @Override
    public int deleteListFeeDetailByListFeeDetailIds(String listFeeDetailIds) {
        return listFeeDetailMapper.deleteListFeeDetailByListFeeDetailIds(Convert.toStrArray(listFeeDetailIds));
    }

    /**
     * 删除费用明细详细信息
     *
     * @param listFeeDetailId 费用明细详细主键
     * @return 结果
     */
    @Override
    public int deleteListFeeDetailByListFeeDetailId(Long listFeeDetailId) {
        return listFeeDetailMapper.deleteListFeeDetailByListFeeDetailId(listFeeDetailId);
    }
}

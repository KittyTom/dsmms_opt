package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListFeeAttr;
import com.org.dsmms.busi.homepage.mapper.ListFeeAttrMapper;
import com.org.dsmms.busi.homepage.service.IListFeeAttrService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 收费明细属性Service业务层处理
 *
 * @author Captain
 * @date 2023-06-18
 */
@Service
public class ListFeeAttrServiceImpl implements IListFeeAttrService {
    @Autowired
    private ListFeeAttrMapper listFeeAttrMapper;

    /**
     * 查询收费明细属性
     *
     * @param listFeeAttrId 收费明细属性主键
     * @return 收费明细属性
     */
    @Override
    public ListFeeAttr selectListFeeAttrByListFeeAttrId(Long listFeeAttrId) {
        return listFeeAttrMapper.selectListFeeAttrByListFeeAttrId(listFeeAttrId);
    }

    /**
     * 查询收费明细属性列表
     *
     * @param listFeeAttr 收费明细属性
     * @return 收费明细属性
     */
    @Override
    public List<ListFeeAttr> selectListFeeAttrList(ListFeeAttr listFeeAttr) {
        return listFeeAttrMapper.selectListFeeAttrList(listFeeAttr);
    }

    /**
     * 新增收费明细属性
     *
     * @param listFeeAttr 收费明细属性
     * @return 结果
     */
    @Override
    public int insertListFeeAttr(ListFeeAttr listFeeAttr) {
        return listFeeAttrMapper.insertListFeeAttr(listFeeAttr);
    }

    /**
     * 修改收费明细属性
     *
     * @param listFeeAttr 收费明细属性
     * @return 结果
     */
    @Override
    public int updateListFeeAttr(ListFeeAttr listFeeAttr) {
        return listFeeAttrMapper.updateListFeeAttr(listFeeAttr);
    }

    /**
     * 批量删除收费明细属性
     *
     * @param listFeeAttrIds 需要删除的收费明细属性主键
     * @return 结果
     */
    @Override
    public int deleteListFeeAttrByListFeeAttrIds(String listFeeAttrIds) {
        return listFeeAttrMapper.deleteListFeeAttrByListFeeAttrIds(Convert.toStrArray(listFeeAttrIds));
    }

    /**
     * 删除收费明细属性信息
     *
     * @param listFeeAttrId 收费明细属性主键
     * @return 结果
     */
    @Override
    public int deleteListFeeAttrByListFeeAttrId(Long listFeeAttrId) {
        return listFeeAttrMapper.deleteListFeeAttrByListFeeAttrId(listFeeAttrId);
    }
}

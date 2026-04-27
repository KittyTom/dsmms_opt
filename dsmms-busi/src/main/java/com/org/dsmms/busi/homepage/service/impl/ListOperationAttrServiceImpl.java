package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.ListOperationAttr;
import com.org.dsmms.busi.homepage.mapper.ListOperationAttrMapper;
import com.org.dsmms.busi.homepage.service.IListOperationAttrService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 手术列属性Service业务层处理
 *
 * @author Captain
 * @date 2023-06-18
 */
@Service
public class ListOperationAttrServiceImpl implements IListOperationAttrService {
    @Autowired
    private ListOperationAttrMapper listOperationAttrMapper;

    /**
     * 查询手术列属性
     *
     * @param listOperationAttrId 手术列属性主键
     * @return 手术列属性
     */
    @Override
    public ListOperationAttr selectListOperationAttrByListOperationAttrId(Long listOperationAttrId) {
        return listOperationAttrMapper.selectListOperationAttrByListOperationAttrId(listOperationAttrId);
    }

    /**
     * 查询手术列属性列表
     *
     * @param listOperationAttr 手术列属性
     * @return 手术列属性
     */
    @Override
    public List<ListOperationAttr> selectListOperationAttrList(ListOperationAttr listOperationAttr) {
        return listOperationAttrMapper.selectListOperationAttrList(listOperationAttr);
    }

    /**
     * 新增手术列属性
     *
     * @param listOperationAttr 手术列属性
     * @return 结果
     */
    @Override
    public int insertListOperationAttr(ListOperationAttr listOperationAttr) {
        return listOperationAttrMapper.insertListOperationAttr(listOperationAttr);
    }

    /**
     * 修改手术列属性
     *
     * @param listOperationAttr 手术列属性
     * @return 结果
     */
    @Override
    public int updateListOperationAttr(ListOperationAttr listOperationAttr) {
        return listOperationAttrMapper.updateListOperationAttr(listOperationAttr);
    }

    /**
     * 批量删除手术列属性
     *
     * @param listOperationAttrIds 需要删除的手术列属性主键
     * @return 结果
     */
    @Override
    public int deleteListOperationAttrByListOperationAttrIds(String listOperationAttrIds) {
        return listOperationAttrMapper.deleteListOperationAttrByListOperationAttrIds(Convert.toStrArray(listOperationAttrIds));
    }

    /**
     * 删除手术列属性信息
     *
     * @param listOperationAttrId 手术列属性主键
     * @return 结果
     */
    @Override
    public int deleteListOperationAttrByListOperationAttrId(Long listOperationAttrId) {
        return listOperationAttrMapper.deleteListOperationAttrByListOperationAttrId(listOperationAttrId);
    }
}

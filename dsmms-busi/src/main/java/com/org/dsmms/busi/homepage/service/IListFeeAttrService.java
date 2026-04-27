package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.ListFeeAttr;

import java.util.List;

/**
 * 收费明细属性Service接口
 *
 * @author Captain
 * @date 2023-06-18
 */
public interface IListFeeAttrService {
    /**
     * 查询收费明细属性
     *
     * @param listFeeAttrId 收费明细属性主键
     * @return 收费明细属性
     */
    public ListFeeAttr selectListFeeAttrByListFeeAttrId(Long listFeeAttrId);

    /**
     * 查询收费明细属性列表
     *
     * @param listFeeAttr 收费明细属性
     * @return 收费明细属性集合
     */
    public List<ListFeeAttr> selectListFeeAttrList(ListFeeAttr listFeeAttr);

    /**
     * 新增收费明细属性
     *
     * @param listFeeAttr 收费明细属性
     * @return 结果
     */
    public int insertListFeeAttr(ListFeeAttr listFeeAttr);

    /**
     * 修改收费明细属性
     *
     * @param listFeeAttr 收费明细属性
     * @return 结果
     */
    public int updateListFeeAttr(ListFeeAttr listFeeAttr);

    /**
     * 批量删除收费明细属性
     *
     * @param listFeeAttrIds 需要删除的收费明细属性主键集合
     * @return 结果
     */
    public int deleteListFeeAttrByListFeeAttrIds(String listFeeAttrIds);

    /**
     * 删除收费明细属性信息
     *
     * @param listFeeAttrId 收费明细属性主键
     * @return 结果
     */
    public int deleteListFeeAttrByListFeeAttrId(Long listFeeAttrId);
}

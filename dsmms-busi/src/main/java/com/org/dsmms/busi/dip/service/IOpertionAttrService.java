package com.org.dsmms.busi.dip.service;

import java.util.List;

import com.org.dsmms.busi.dip.domain.OpertionAttr;

/**
 * DIP操作属性Service接口
 *
 * @author Captain
 * @date 2022-11-11
 */
public interface IOpertionAttrService {
    /**
     * 查询DIP操作属性
     *
     * @param opertionAttrId DIP操作属性主键
     * @return DIP操作属性
     */
    public OpertionAttr selectOpertionAttrByOpertionAttrId(Long opertionAttrId);

    /**
     * 查询DIP操作属性列表
     *
     * @param opertionAttr DIP操作属性
     * @return DIP操作属性集合
     */
    public List<OpertionAttr> selectOpertionAttrList(OpertionAttr opertionAttr);

    /**
     * 新增DIP操作属性
     *
     * @param opertionAttr DIP操作属性
     * @return 结果
     */
    public int insertOpertionAttr(OpertionAttr opertionAttr);

    /**
     * 修改DIP操作属性
     *
     * @param opertionAttr DIP操作属性
     * @return 结果
     */
    public int updateOpertionAttr(OpertionAttr opertionAttr);

    /**
     * 批量删除DIP操作属性
     *
     * @param opertionAttrIds 需要删除的DIP操作属性主键集合
     * @return 结果
     */
    public int deleteOpertionAttrByOpertionAttrIds(String opertionAttrIds);

    /**
     * 删除DIP操作属性信息
     *
     * @param opertionAttrId DIP操作属性主键
     * @return 结果
     */
    public int deleteOpertionAttrByOpertionAttrId(Long opertionAttrId);

    public OpertionAttr selectByOperCode(String operCode);
}

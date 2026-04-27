package com.org.dsmms.busi.dip.mapper;

import java.util.List;

import com.org.dsmms.busi.dip.domain.OpertionAttr;
import org.apache.ibatis.annotations.Param;

/**
 * DIP操作属性Mapper接口
 *
 * @author Captain
 * @date 2022-11-11
 */
public interface OpertionAttrMapper {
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
     * 删除DIP操作属性
     *
     * @param opertionAttrId DIP操作属性主键
     * @return 结果
     */
    public int deleteOpertionAttrByOpertionAttrId(Long opertionAttrId);

    /**
     * 批量删除DIP操作属性
     *
     * @param opertionAttrIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteOpertionAttrByOpertionAttrIds(String[] opertionAttrIds);

    OpertionAttr selectByOperCode(@Param("operCode") String operCode);
}

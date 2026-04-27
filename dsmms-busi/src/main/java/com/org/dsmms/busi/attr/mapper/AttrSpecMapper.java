package com.org.dsmms.busi.attr.mapper;

import com.org.dsmms.busi.attr.domain.AttrSpec;

import java.util.List;

/**
 * 属性配置信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-07
 */
public interface AttrSpecMapper {
    /**
     * 查询属性配置信息
     *
     * @param attrId 属性配置信息主键
     * @return 属性配置信息
     */
    public AttrSpec selectAttrSpecByAttrId(Long attrId);

    /**
     * 查询属性配置信息列表
     *
     * @param attrSpec 属性配置信息
     * @return 属性配置信息集合
     */
    public List<AttrSpec> selectAttrSpecList(AttrSpec attrSpec);

    /**
     * 新增属性配置信息
     *
     * @param attrSpec 属性配置信息
     * @return 结果
     */
    public int insertAttrSpec(AttrSpec attrSpec);

    /**
     * 修改属性配置信息
     *
     * @param attrSpec 属性配置信息
     * @return 结果
     */
    public int updateAttrSpec(AttrSpec attrSpec);

    /**
     * 删除属性配置信息
     *
     * @param attrId 属性配置信息主键
     * @return 结果
     */
    public int deleteAttrSpecByAttrId(Long attrId);

    /**
     * 批量删除属性配置信息
     *
     * @param attrIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttrSpecByAttrIds(String[] attrIds);
}

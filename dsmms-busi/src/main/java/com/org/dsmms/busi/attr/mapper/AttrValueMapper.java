package com.org.dsmms.busi.attr.mapper;

import com.org.dsmms.busi.attr.domain.AttrValue;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 属性取值范围Mapper接口
 *
 * @author Captain
 * @date 2022-11-07
 */
public interface AttrValueMapper {
    /**
     * 查询属性取值范围
     *
     * @param attrValueId 属性取值范围主键
     * @return 属性取值范围
     */
    public AttrValue selectAttrValueByAttrValueId(Long attrValueId);

    /**
     * 查询属性取值范围列表
     *
     * @param attrValue 属性取值范围
     * @return 属性取值范围集合
     */
    public List<AttrValue> selectAttrValueList(AttrValue attrValue);

    /**
     * 新增属性取值范围
     *
     * @param attrValue 属性取值范围
     * @return 结果
     */
    public int insertAttrValue(AttrValue attrValue);

    /**
     * 修改属性取值范围
     *
     * @param attrValue 属性取值范围
     * @return 结果
     */
    public int updateAttrValue(AttrValue attrValue);

    /**
     * 删除属性取值范围
     *
     * @param attrValueId 属性取值范围主键
     * @return 结果
     */
    public int deleteAttrValueByAttrValueId(Long attrValueId);

    /**
     * 批量删除属性取值范围
     *
     * @param attrValueIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttrValueByAttrValueIds(String[] attrValueIds);

    List<AttrValue> selectAttrValueByAttrId(@Param("attrId") Long attrId);

    List<AttrValue> selectBykeshi();

    /**
     * @description:
     * @Param : insuredCountyName
     * @Date: 2023/9/23 19:32
     * @Return: String
     */
    String selectInsurAndOprCode(@Param("name") String name);
}

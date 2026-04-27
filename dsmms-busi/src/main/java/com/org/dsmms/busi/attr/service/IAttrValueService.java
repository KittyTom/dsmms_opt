package com.org.dsmms.busi.attr.service;

import com.org.dsmms.busi.attr.domain.AttrValue;
import org.w3c.dom.Attr;

import java.util.List;

/**
 * 属性取值范围Service接口
 *
 * @author Captain
 * @date 2022-11-07
 */
public interface IAttrValueService {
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
     * 批量删除属性取值范围
     *
     * @param attrValueIds 需要删除的属性取值范围主键集合
     * @return 结果
     */
    public int deleteAttrValueByAttrValueIds(String attrValueIds);

    /**
     * 删除属性取值范围信息
     *
     * @param attrValueId 属性取值范围主键
     * @return 结果
     */
    public int deleteAttrValueByAttrValueId(Long attrValueId);

    public List<AttrValue> selectByAttrId(Long attrId);

    public List<AttrValue> selectBykeshi();

    /**
     * 查询属性取值范围列表
     *
     * @param attrId 属性ID
     * @return 属性取值范围集合
     */
    public List<AttrValue> selectAttrValuesByAttrId(Long attrId);

    /**
     * @description: 通过编码查询对应名称
     * @Param : attrValues 编码集合
     * @Param : hiSetlLv  具体编码
     * @Date: 2023/5/5 15:39
     * @Return: String
     */
    String findAttrValueName(List<AttrValue> attrValues, String hiSetlLv);

    String findAttrValue(List<AttrValue> leaveHospitalType, String valueName);

    /**
     * @description:查询病人参保地和医院统筹区的编码
     * @Param : null
     * @Date: 2023/9/23 19:32
     * @Return: null
     */
    String selectInsurAndOprCode(String name);
}

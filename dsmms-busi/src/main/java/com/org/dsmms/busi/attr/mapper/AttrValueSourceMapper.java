package com.org.dsmms.busi.attr.mapper;

import com.org.dsmms.busi.attr.domain.AttrValueSource;

import java.util.List;

/**
 * 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值Mapper接口
 *
 * @author Captain
 * @date 2022-11-07
 */
public interface AttrValueSourceMapper {
    /**
     * 查询用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSourceId 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值主键
     * @return 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     */
    public AttrValueSource selectAttrValueSourceByAttrValueSourceId(Long attrValueSourceId);

    /**
     * 查询用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值列表
     *
     * @param attrValueSource 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     * @return 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值集合
     */
    public List<AttrValueSource> selectAttrValueSourceList(AttrValueSource attrValueSource);

    /**
     * 新增用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSource 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     * @return 结果
     */
    public int insertAttrValueSource(AttrValueSource attrValueSource);

    /**
     * 修改用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSource 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     * @return 结果
     */
    public int updateAttrValueSource(AttrValueSource attrValueSource);

    /**
     * 删除用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSourceId 用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值主键
     * @return 结果
     */
    public int deleteAttrValueSourceByAttrValueSourceId(Long attrValueSourceId);

    /**
     * 批量删除用于配置属性值取值方式，可能是输入之后对值进行校验；弹窗之后调用接口查询再选择；点击按钮获取值
     *
     * @param attrValueSourceIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteAttrValueSourceByAttrValueSourceIds(String[] attrValueSourceIds);
}

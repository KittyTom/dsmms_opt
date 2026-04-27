package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.GrouperCalcRels;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 分组类型计算配置扩展属性Mapper接口
 *
 * @author Captain
 * @date 2023-02-10
 */
public interface GrouperCalcRelsMapper {
    /**
     * 查询分组类型计算配置扩展属性
     *
     * @param grouperCalcRelsId 分组类型计算配置扩展属性主键
     * @return 分组类型计算配置扩展属性
     */
    public GrouperCalcRels selectGrouperCalcRelsByGrouperCalcRelsId(Long grouperCalcRelsId);

    /**
     * 查询分组类型计算配置扩展属性列表
     *
     * @param grouperCalcRels 分组类型计算配置扩展属性
     * @return 分组类型计算配置扩展属性集合
     */
    public List<GrouperCalcRels> selectGrouperCalcRelsList(GrouperCalcRels grouperCalcRels);

    /**
     * 新增分组类型计算配置扩展属性
     *
     * @param grouperCalcRels 分组类型计算配置扩展属性
     * @return 结果
     */
    public int insertGrouperCalcRels(GrouperCalcRels grouperCalcRels);

    /**
     * 修改分组类型计算配置扩展属性
     *
     * @param grouperCalcRels 分组类型计算配置扩展属性
     * @return 结果
     */
    public int updateGrouperCalcRels(GrouperCalcRels grouperCalcRels);

    /**
     * 删除分组类型计算配置扩展属性
     *
     * @param grouperCalcRelsId 分组类型计算配置扩展属性主键
     * @return 结果
     */
    public int deleteGrouperCalcRelsByGrouperCalcRelsId(Long grouperCalcRelsId);

    /**
     * 批量删除分组类型计算配置扩展属性
     *
     * @param grouperCalcRelsIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGrouperCalcRelsByGrouperCalcRelsIds(String[] grouperCalcRelsIds);

    void deleteGrouperCalcRelsByGrouperCalInfoId(@Param("grouperCalcInfoId") Long grouperCalcInfoId);
}

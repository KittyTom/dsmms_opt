package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.GrouperCalcInfo;
import com.org.dsmms.busi.common.domain.GrouperCalcRels;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 分组类型计算配置扩展属性Service接口
 *
 * @author Captain
 * @date 2023-02-10
 */
public interface IGrouperCalcRelsService {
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
     * 批量删除分组类型计算配置扩展属性
     *
     * @param grouperCalcRelsIds 需要删除的分组类型计算配置扩展属性主键集合
     * @return 结果
     */
    public int deleteGrouperCalcRelsByGrouperCalcRelsIds(String grouperCalcRelsIds);

    /**
     * 删除分组类型计算配置扩展属性信息
     *
     * @param grouperCalcRelsId 分组类型计算配置扩展属性主键
     * @return 结果
     */
    public int deleteGrouperCalcRelsByGrouperCalcRelsId(Long grouperCalcRelsId);

    void deleteGrouperCalcRelsByGrouperCalInfoId(Long grouperCalcInfoId);

    /**
     * @description:校验传递的分组类型数据
     * @Param : grouperCalcInfos
     * @Param : settleCode
     * @Date: 2023/8/22 16:16
     * @Return: void
     */
    void checkGrouperCalcInfo(List<GrouperCalcInfo> grouperCalcInfos, String settleCode);
}

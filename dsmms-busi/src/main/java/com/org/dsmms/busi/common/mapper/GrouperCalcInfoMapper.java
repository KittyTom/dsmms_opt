package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.GrouperCalcInfo;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 分组类型计算配置Mapper接口
 *
 * @author Captain
 * @date 2022-11-23
 */
public interface GrouperCalcInfoMapper {
    /**
     * 查询分组类型计算配置
     *
     * @param grouperCalcInfoId 分组类型计算配置主键
     * @return 分组类型计算配置
     */
    public GrouperCalcInfo selectGrouperCalcInfoByGrouperCalcInfoId(Long grouperCalcInfoId);

    /**
     * 查询分组类型计算配置列表
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 分组类型计算配置集合
     */
    public List<GrouperCalcInfo> selectGrouperCalcInfoList(GrouperCalcInfo grouperCalcInfo);

    /**
     * 新增分组类型计算配置
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 结果
     */
    public int insertGrouperCalcInfo(GrouperCalcInfo grouperCalcInfo);

    /**
     * 修改分组类型计算配置
     *
     * @param grouperCalcInfo 分组类型计算配置
     * @return 结果
     */
    public int updateGrouperCalcInfo(GrouperCalcInfo grouperCalcInfo);

    /**
     * 删除分组类型计算配置
     *
     * @param grouperCalcInfoId 分组类型计算配置主键
     * @return 结果
     */
    public int deleteGrouperCalcInfoByGrouperCalcInfoId(Long grouperCalcInfoId);

    /**
     * 批量删除分组类型计算配置
     *
     * @param grouperCalcInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGrouperCalcInfoByGrouperCalcInfoIds(String[] grouperCalcInfoIds);

    List<GrouperCalcInfo> selectGrouperCalcInfoByGrouperDictId(@Param("grouperDictId") Long grouperDictId);

    List<GrouperCalcInfo> selectGroupBySettleCode(@Param("settleCode") String settleCode);

    void deleteGrouperCalcInfoByGrouperIds(List<Long> grouperDictIds);
}

package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.GroupActualDisease;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 根据实际项目支付数据配置Mapper接口
 *
 * @author Captain
 * @date 2023-08-23
 */
public interface GroupActualDiseaseMapper {
    /**
     * 查询根据实际项目支付数据配置
     *
     * @param groupActualDiseaseId 根据实际项目支付数据配置主键
     * @return 根据实际项目支付数据配置
     */
    public GroupActualDisease selectGroupActualDiseaseByGroupActualDiseaseId(Long groupActualDiseaseId);

    /**
     * 查询根据实际项目支付数据配置列表
     *
     * @param groupActualDisease 根据实际项目支付数据配置
     * @return 根据实际项目支付数据配置集合
     */
    public List<GroupActualDisease> selectGroupActualDiseaseList(GroupActualDisease groupActualDisease);

    /**
     * 新增根据实际项目支付数据配置
     *
     * @param groupActualDisease 根据实际项目支付数据配置
     * @return 结果
     */
    public int insertGroupActualDisease(GroupActualDisease groupActualDisease);

    /**
     * 修改根据实际项目支付数据配置
     *
     * @param groupActualDisease 根据实际项目支付数据配置
     * @return 结果
     */
    public int updateGroupActualDisease(GroupActualDisease groupActualDisease);

    /**
     * 删除根据实际项目支付数据配置
     *
     * @param groupActualDiseaseId 根据实际项目支付数据配置主键
     * @return 结果
     */
    public int deleteGroupActualDiseaseByGroupActualDiseaseId(Long groupActualDiseaseId);

    /**
     * 批量删除根据实际项目支付数据配置
     *
     * @param groupActualDiseaseIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteGroupActualDiseaseByGroupActualDiseaseIds(String[] groupActualDiseaseIds);

    /**
     * @description:通过结算方式删除据实支付病种
     * @Param : settleCode
     * @Date: 2023/8/28 14:45
     * @Return: void
     */
    void deleteGroupActualDiseaseBySettleCode(@Param("settleCode") String settleCode);
}

package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.common.domain.GroupActualDisease;
import com.org.dsmms.busi.common.mapper.GroupActualDiseaseMapper;
import com.org.dsmms.busi.common.service.IGroupActualDiseaseService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 根据实际项目支付数据配置Service业务层处理
 *
 * @author Captain
 * @date 2023-08-23
 */
@Service
public class GroupActualDiseaseServiceImpl implements IGroupActualDiseaseService {
    @Autowired
    private GroupActualDiseaseMapper groupActualDiseaseMapper;

    /**
     * 查询根据实际项目支付数据配置
     *
     * @param groupActualDiseaseId 根据实际项目支付数据配置主键
     * @return 根据实际项目支付数据配置
     */
    @Override
    public GroupActualDisease selectGroupActualDiseaseByGroupActualDiseaseId(Long groupActualDiseaseId) {
        return groupActualDiseaseMapper.selectGroupActualDiseaseByGroupActualDiseaseId(groupActualDiseaseId);
    }

    /**
     * 查询根据实际项目支付数据配置列表
     *
     * @param groupActualDisease 根据实际项目支付数据配置
     * @return 根据实际项目支付数据配置
     */
    @Override
    public List<GroupActualDisease> selectGroupActualDiseaseList(GroupActualDisease groupActualDisease) {
        return groupActualDiseaseMapper.selectGroupActualDiseaseList(groupActualDisease);
    }

    /**
     * 新增根据实际项目支付数据配置
     *
     * @param groupActualDisease 根据实际项目支付数据配置
     * @return 结果
     */
    @Override
    public int insertGroupActualDisease(GroupActualDisease groupActualDisease) {
        return groupActualDiseaseMapper.insertGroupActualDisease(groupActualDisease);
    }

    /**
     * 修改根据实际项目支付数据配置
     *
     * @param groupActualDisease 根据实际项目支付数据配置
     * @return 结果
     */
    @Override
    public int updateGroupActualDisease(GroupActualDisease groupActualDisease) {
        return groupActualDiseaseMapper.updateGroupActualDisease(groupActualDisease);
    }

    /**
     * 批量删除根据实际项目支付数据配置
     *
     * @param groupActualDiseaseIds 需要删除的根据实际项目支付数据配置主键
     * @return 结果
     */
    @Override
    public int deleteGroupActualDiseaseByGroupActualDiseaseIds(String groupActualDiseaseIds) {
        return groupActualDiseaseMapper.deleteGroupActualDiseaseByGroupActualDiseaseIds(Convert.toStrArray(groupActualDiseaseIds));
    }

    /**
     * 删除根据实际项目支付数据配置信息
     *
     * @param groupActualDiseaseId 根据实际项目支付数据配置主键
     * @return 结果
     */
    @Override
    public int deleteGroupActualDiseaseByGroupActualDiseaseId(Long groupActualDiseaseId) {
        return groupActualDiseaseMapper.deleteGroupActualDiseaseByGroupActualDiseaseId(groupActualDiseaseId);
    }

    @Override
    public void deleteGroupActualDiseaseBySettleCode(String settleCode) {
        groupActualDiseaseMapper.deleteGroupActualDiseaseBySettleCode(settleCode);
    }
}

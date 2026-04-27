package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.FollowupInfoMapper;
import com.org.dsmms.busi.settl.domain.FollowupInfo;
import com.org.dsmms.busi.settl.service.IFollowupInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 随访记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class FollowupInfoServiceImpl implements IFollowupInfoService {
    @Autowired
    private FollowupInfoMapper followupInfoMapper;

    /**
     * 查询随访记录
     *
     * @param followupInfoId 随访记录主键
     * @return 随访记录
     */
    @Override
    public FollowupInfo selectFollowupInfoByFollowupInfoId(Long followupInfoId) {
        return followupInfoMapper.selectFollowupInfoByFollowupInfoId(followupInfoId);
    }

    /**
     * 查询随访记录列表
     *
     * @param followupInfo 随访记录
     * @return 随访记录
     */
    @Override
    public List<FollowupInfo> selectFollowupInfoList(FollowupInfo followupInfo) {
        return followupInfoMapper.selectFollowupInfoList(followupInfo);
    }

    /**
     * 新增随访记录
     *
     * @param followupInfo 随访记录
     * @return 结果
     */
    @Override
    public int insertFollowupInfo(FollowupInfo followupInfo) {
        followupInfo.setCreateTime(DateUtils.getNowDate());
        return followupInfoMapper.insertFollowupInfo(followupInfo);
    }

    /**
     * 修改随访记录
     *
     * @param followupInfo 随访记录
     * @return 结果
     */
    @Override
    public int updateFollowupInfo(FollowupInfo followupInfo) {
        followupInfo.setUpdateTime(DateUtils.getNowDate());
        return followupInfoMapper.updateFollowupInfo(followupInfo);
    }

    /**
     * 批量删除随访记录
     *
     * @param followupInfoIds 需要删除的随访记录主键
     * @return 结果
     */
    @Override
    public int deleteFollowupInfoByFollowupInfoIds(String followupInfoIds) {
        return followupInfoMapper.deleteFollowupInfoByFollowupInfoIds(Convert.toStrArray(followupInfoIds));
    }

    /**
     * 删除随访记录信息
     *
     * @param followupInfoId 随访记录主键
     * @return 结果
     */
    @Override
    public int deleteFollowupInfoByFollowupInfoId(Long followupInfoId) {
        return followupInfoMapper.deleteFollowupInfoByFollowupInfoId(followupInfoId);
    }
}

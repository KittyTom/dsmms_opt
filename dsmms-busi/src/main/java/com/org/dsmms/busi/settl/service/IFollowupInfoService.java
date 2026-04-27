package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.FollowupInfo;

/**
 * 随访记录Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IFollowupInfoService {
    /**
     * 查询随访记录
     *
     * @param followupInfoId 随访记录主键
     * @return 随访记录
     */
    public FollowupInfo selectFollowupInfoByFollowupInfoId(Long followupInfoId);

    /**
     * 查询随访记录列表
     *
     * @param followupInfo 随访记录
     * @return 随访记录集合
     */
    public List<FollowupInfo> selectFollowupInfoList(FollowupInfo followupInfo);

    /**
     * 新增随访记录
     *
     * @param followupInfo 随访记录
     * @return 结果
     */
    public int insertFollowupInfo(FollowupInfo followupInfo);

    /**
     * 修改随访记录
     *
     * @param followupInfo 随访记录
     * @return 结果
     */
    public int updateFollowupInfo(FollowupInfo followupInfo);

    /**
     * 批量删除随访记录
     *
     * @param followupInfoIds 需要删除的随访记录主键集合
     * @return 结果
     */
    public int deleteFollowupInfoByFollowupInfoIds(String followupInfoIds);

    /**
     * 删除随访记录信息
     *
     * @param followupInfoId 随访记录主键
     * @return 结果
     */
    public int deleteFollowupInfoByFollowupInfoId(Long followupInfoId);
}

package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.FollowupInfo;

/**
 * 随访记录Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface FollowupInfoMapper {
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
     * 删除随访记录
     *
     * @param followupInfoId 随访记录主键
     * @return 结果
     */
    public int deleteFollowupInfoByFollowupInfoId(Long followupInfoId);

    /**
     * 批量删除随访记录
     *
     * @param followupInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteFollowupInfoByFollowupInfoIds(String[] followupInfoIds);
}

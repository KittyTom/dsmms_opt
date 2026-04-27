package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospInfo;

/**
 * 住院患者信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IBehospInfoService {
    /**
     * 查询住院患者信息
     *
     * @param behospInfoId 住院患者信息主键
     * @return 住院患者信息
     */
    public BehospInfo selectBehospInfoByBehospInfoId(Long behospInfoId);

    /**
     * 查询住院患者信息列表
     *
     * @param behospInfo 住院患者信息
     * @return 住院患者信息集合
     */
    public List<BehospInfo> selectBehospInfoList(BehospInfo behospInfo);

    /**
     * 新增住院患者信息
     *
     * @param behospInfo 住院患者信息
     * @return 结果
     */
    public int insertBehospInfo(BehospInfo behospInfo);

    /**
     * 修改住院患者信息
     *
     * @param behospInfo 住院患者信息
     * @return 结果
     */
    public int updateBehospInfo(BehospInfo behospInfo);

    /**
     * 批量删除住院患者信息
     *
     * @param behospInfoIds 需要删除的住院患者信息主键集合
     * @return 结果
     */
    public int deleteBehospInfoByBehospInfoIds(String behospInfoIds);

    /**
     * 删除住院患者信息信息
     *
     * @param behospInfoId 住院患者信息主键
     * @return 结果
     */
    public int deleteBehospInfoByBehospInfoId(Long behospInfoId);
}

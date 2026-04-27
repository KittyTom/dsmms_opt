package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.ClinicRtInfo;

/**
 * 临床放疗记录Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IClinicRtInfoService {
    /**
     * 查询临床放疗记录
     *
     * @param clinicRtInfoId 临床放疗记录主键
     * @return 临床放疗记录
     */
    public ClinicRtInfo selectClinicRtInfoByClinicRtInfoId(Long clinicRtInfoId);

    /**
     * 查询临床放疗记录列表
     *
     * @param clinicRtInfo 临床放疗记录
     * @return 临床放疗记录集合
     */
    public List<ClinicRtInfo> selectClinicRtInfoList(ClinicRtInfo clinicRtInfo);

    /**
     * 新增临床放疗记录
     *
     * @param clinicRtInfo 临床放疗记录
     * @return 结果
     */
    public int insertClinicRtInfo(ClinicRtInfo clinicRtInfo);

    /**
     * 修改临床放疗记录
     *
     * @param clinicRtInfo 临床放疗记录
     * @return 结果
     */
    public int updateClinicRtInfo(ClinicRtInfo clinicRtInfo);

    /**
     * 批量删除临床放疗记录
     *
     * @param clinicRtInfoIds 需要删除的临床放疗记录主键集合
     * @return 结果
     */
    public int deleteClinicRtInfoByClinicRtInfoIds(String clinicRtInfoIds);

    /**
     * 删除临床放疗记录信息
     *
     * @param clinicRtInfoId 临床放疗记录主键
     * @return 结果
     */
    public int deleteClinicRtInfoByClinicRtInfoId(Long clinicRtInfoId);
}

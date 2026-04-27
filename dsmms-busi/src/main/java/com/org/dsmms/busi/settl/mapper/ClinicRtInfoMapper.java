package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.ClinicRtInfo;

/**
 * 临床放疗记录Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ClinicRtInfoMapper {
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
     * 删除临床放疗记录
     *
     * @param clinicRtInfoId 临床放疗记录主键
     * @return 结果
     */
    public int deleteClinicRtInfoByClinicRtInfoId(Long clinicRtInfoId);

    /**
     * 批量删除临床放疗记录
     *
     * @param clinicRtInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteClinicRtInfoByClinicRtInfoIds(String[] clinicRtInfoIds);
}

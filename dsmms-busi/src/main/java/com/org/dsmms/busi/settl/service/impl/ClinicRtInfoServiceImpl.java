package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.ClinicRtInfoMapper;
import com.org.dsmms.busi.settl.domain.ClinicRtInfo;
import com.org.dsmms.busi.settl.service.IClinicRtInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 临床放疗记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ClinicRtInfoServiceImpl implements IClinicRtInfoService {
    @Autowired
    private ClinicRtInfoMapper clinicRtInfoMapper;

    /**
     * 查询临床放疗记录
     *
     * @param clinicRtInfoId 临床放疗记录主键
     * @return 临床放疗记录
     */
    @Override
    public ClinicRtInfo selectClinicRtInfoByClinicRtInfoId(Long clinicRtInfoId) {
        return clinicRtInfoMapper.selectClinicRtInfoByClinicRtInfoId(clinicRtInfoId);
    }

    /**
     * 查询临床放疗记录列表
     *
     * @param clinicRtInfo 临床放疗记录
     * @return 临床放疗记录
     */
    @Override
    public List<ClinicRtInfo> selectClinicRtInfoList(ClinicRtInfo clinicRtInfo) {
        return clinicRtInfoMapper.selectClinicRtInfoList(clinicRtInfo);
    }

    /**
     * 新增临床放疗记录
     *
     * @param clinicRtInfo 临床放疗记录
     * @return 结果
     */
    @Override
    public int insertClinicRtInfo(ClinicRtInfo clinicRtInfo) {
        clinicRtInfo.setCreateTime(DateUtils.getNowDate());
        return clinicRtInfoMapper.insertClinicRtInfo(clinicRtInfo);
    }

    /**
     * 修改临床放疗记录
     *
     * @param clinicRtInfo 临床放疗记录
     * @return 结果
     */
    @Override
    public int updateClinicRtInfo(ClinicRtInfo clinicRtInfo) {
        clinicRtInfo.setUpdateTime(DateUtils.getNowDate());
        return clinicRtInfoMapper.updateClinicRtInfo(clinicRtInfo);
    }

    /**
     * 批量删除临床放疗记录
     *
     * @param clinicRtInfoIds 需要删除的临床放疗记录主键
     * @return 结果
     */
    @Override
    public int deleteClinicRtInfoByClinicRtInfoIds(String clinicRtInfoIds) {
        return clinicRtInfoMapper.deleteClinicRtInfoByClinicRtInfoIds(Convert.toStrArray(clinicRtInfoIds));
    }

    /**
     * 删除临床放疗记录信息
     *
     * @param clinicRtInfoId 临床放疗记录主键
     * @return 结果
     */
    @Override
    public int deleteClinicRtInfoByClinicRtInfoId(Long clinicRtInfoId) {
        return clinicRtInfoMapper.deleteClinicRtInfoByClinicRtInfoId(clinicRtInfoId);
    }
}

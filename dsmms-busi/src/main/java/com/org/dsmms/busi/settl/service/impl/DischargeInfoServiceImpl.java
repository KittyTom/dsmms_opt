package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.DischargeInfoMapper;
import com.org.dsmms.busi.settl.domain.DischargeInfo;
import com.org.dsmms.busi.settl.service.IDischargeInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 出院记录信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class DischargeInfoServiceImpl implements IDischargeInfoService {
    @Autowired
    private DischargeInfoMapper dischargeInfoMapper;

    /**
     * 查询出院记录信息
     *
     * @param dischargeInfoId 出院记录信息主键
     * @return 出院记录信息
     */
    @Override
    public DischargeInfo selectDischargeInfoByDischargeInfoId(Long dischargeInfoId) {
        return dischargeInfoMapper.selectDischargeInfoByDischargeInfoId(dischargeInfoId);
    }

    /**
     * 查询出院记录信息列表
     *
     * @param dischargeInfo 出院记录信息
     * @return 出院记录信息
     */
    @Override
    public List<DischargeInfo> selectDischargeInfoList(DischargeInfo dischargeInfo) {
        return dischargeInfoMapper.selectDischargeInfoList(dischargeInfo);
    }

    /**
     * 新增出院记录信息
     *
     * @param dischargeInfo 出院记录信息
     * @return 结果
     */
    @Override
    public int insertDischargeInfo(DischargeInfo dischargeInfo) {
        dischargeInfo.setCreateTime(DateUtils.getNowDate());
        return dischargeInfoMapper.insertDischargeInfo(dischargeInfo);
    }

    /**
     * 修改出院记录信息
     *
     * @param dischargeInfo 出院记录信息
     * @return 结果
     */
    @Override
    public int updateDischargeInfo(DischargeInfo dischargeInfo) {
        dischargeInfo.setUpdateTime(DateUtils.getNowDate());
        return dischargeInfoMapper.updateDischargeInfo(dischargeInfo);
    }

    /**
     * 批量删除出院记录信息
     *
     * @param dischargeInfoIds 需要删除的出院记录信息主键
     * @return 结果
     */
    @Override
    public int deleteDischargeInfoByDischargeInfoIds(String dischargeInfoIds) {
        return dischargeInfoMapper.deleteDischargeInfoByDischargeInfoIds(Convert.toStrArray(dischargeInfoIds));
    }

    /**
     * 删除出院记录信息信息
     *
     * @param dischargeInfoId 出院记录信息主键
     * @return 结果
     */
    @Override
    public int deleteDischargeInfoByDischargeInfoId(Long dischargeInfoId) {
        return dischargeInfoMapper.deleteDischargeInfoByDischargeInfoId(dischargeInfoId);
    }
}

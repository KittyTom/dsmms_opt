package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.DischargeDiagInfoMapper;
import com.org.dsmms.busi.settl.domain.DischargeDiagInfo;
import com.org.dsmms.busi.settl.service.IDischargeDiagInfoService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 出院记录诊断Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class DischargeDiagInfoServiceImpl implements IDischargeDiagInfoService {
    @Autowired
    private DischargeDiagInfoMapper dischargeDiagInfoMapper;

    /**
     * 查询出院记录诊断
     *
     * @param dischargeDiagInfoId 出院记录诊断主键
     * @return 出院记录诊断
     */
    @Override
    public DischargeDiagInfo selectDischargeDiagInfoByDischargeDiagInfoId(Long dischargeDiagInfoId) {
        return dischargeDiagInfoMapper.selectDischargeDiagInfoByDischargeDiagInfoId(dischargeDiagInfoId);
    }

    /**
     * 查询出院记录诊断列表
     *
     * @param dischargeDiagInfo 出院记录诊断
     * @return 出院记录诊断
     */
    @Override
    public List<DischargeDiagInfo> selectDischargeDiagInfoList(DischargeDiagInfo dischargeDiagInfo) {
        return dischargeDiagInfoMapper.selectDischargeDiagInfoList(dischargeDiagInfo);
    }

    /**
     * 新增出院记录诊断
     *
     * @param dischargeDiagInfo 出院记录诊断
     * @return 结果
     */
    @Override
    public int insertDischargeDiagInfo(DischargeDiagInfo dischargeDiagInfo) {
        dischargeDiagInfo.setCreateTime(DateUtils.getNowDate());
        return dischargeDiagInfoMapper.insertDischargeDiagInfo(dischargeDiagInfo);
    }

    /**
     * 修改出院记录诊断
     *
     * @param dischargeDiagInfo 出院记录诊断
     * @return 结果
     */
    @Override
    public int updateDischargeDiagInfo(DischargeDiagInfo dischargeDiagInfo) {
        dischargeDiagInfo.setUpdateTime(DateUtils.getNowDate());
        return dischargeDiagInfoMapper.updateDischargeDiagInfo(dischargeDiagInfo);
    }

    /**
     * 批量删除出院记录诊断
     *
     * @param dischargeDiagInfoIds 需要删除的出院记录诊断主键
     * @return 结果
     */
    @Override
    public int deleteDischargeDiagInfoByDischargeDiagInfoIds(String dischargeDiagInfoIds) {
        return dischargeDiagInfoMapper.deleteDischargeDiagInfoByDischargeDiagInfoIds(Convert.toStrArray(dischargeDiagInfoIds));
    }

    /**
     * 删除出院记录诊断信息
     *
     * @param dischargeDiagInfoId 出院记录诊断主键
     * @return 结果
     */
    @Override
    public int deleteDischargeDiagInfoByDischargeDiagInfoId(Long dischargeDiagInfoId) {
        return dischargeDiagInfoMapper.deleteDischargeDiagInfoByDischargeDiagInfoId(dischargeDiagInfoId);
    }
}

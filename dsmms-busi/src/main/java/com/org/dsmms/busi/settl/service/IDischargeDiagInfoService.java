package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.DischargeDiagInfo;

/**
 * 出院记录诊断Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IDischargeDiagInfoService {
    /**
     * 查询出院记录诊断
     *
     * @param dischargeDiagInfoId 出院记录诊断主键
     * @return 出院记录诊断
     */
    public DischargeDiagInfo selectDischargeDiagInfoByDischargeDiagInfoId(Long dischargeDiagInfoId);

    /**
     * 查询出院记录诊断列表
     *
     * @param dischargeDiagInfo 出院记录诊断
     * @return 出院记录诊断集合
     */
    public List<DischargeDiagInfo> selectDischargeDiagInfoList(DischargeDiagInfo dischargeDiagInfo);

    /**
     * 新增出院记录诊断
     *
     * @param dischargeDiagInfo 出院记录诊断
     * @return 结果
     */
    public int insertDischargeDiagInfo(DischargeDiagInfo dischargeDiagInfo);

    /**
     * 修改出院记录诊断
     *
     * @param dischargeDiagInfo 出院记录诊断
     * @return 结果
     */
    public int updateDischargeDiagInfo(DischargeDiagInfo dischargeDiagInfo);

    /**
     * 批量删除出院记录诊断
     *
     * @param dischargeDiagInfoIds 需要删除的出院记录诊断主键集合
     * @return 结果
     */
    public int deleteDischargeDiagInfoByDischargeDiagInfoIds(String dischargeDiagInfoIds);

    /**
     * 删除出院记录诊断信息
     *
     * @param dischargeDiagInfoId 出院记录诊断主键
     * @return 结果
     */
    public int deleteDischargeDiagInfoByDischargeDiagInfoId(Long dischargeDiagInfoId);
}

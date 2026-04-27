package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospSurgeryDiag;

/**
 * 住院手术记录诊断信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IBehospSurgeryDiagService {
    /**
     * 查询住院手术记录诊断信息
     *
     * @param behospSurgeryDiagId 住院手术记录诊断信息主键
     * @return 住院手术记录诊断信息
     */
    public BehospSurgeryDiag selectBehospSurgeryDiagByBehospSurgeryDiagId(Long behospSurgeryDiagId);

    /**
     * 查询住院手术记录诊断信息列表
     *
     * @param behospSurgeryDiag 住院手术记录诊断信息
     * @return 住院手术记录诊断信息集合
     */
    public List<BehospSurgeryDiag> selectBehospSurgeryDiagList(BehospSurgeryDiag behospSurgeryDiag);

    /**
     * 新增住院手术记录诊断信息
     *
     * @param behospSurgeryDiag 住院手术记录诊断信息
     * @return 结果
     */
    public int insertBehospSurgeryDiag(BehospSurgeryDiag behospSurgeryDiag);

    /**
     * 修改住院手术记录诊断信息
     *
     * @param behospSurgeryDiag 住院手术记录诊断信息
     * @return 结果
     */
    public int updateBehospSurgeryDiag(BehospSurgeryDiag behospSurgeryDiag);

    /**
     * 批量删除住院手术记录诊断信息
     *
     * @param behospSurgeryDiagIds 需要删除的住院手术记录诊断信息主键集合
     * @return 结果
     */
    public int deleteBehospSurgeryDiagByBehospSurgeryDiagIds(String behospSurgeryDiagIds);

    /**
     * 删除住院手术记录诊断信息信息
     *
     * @param behospSurgeryDiagId 住院手术记录诊断信息主键
     * @return 结果
     */
    public int deleteBehospSurgeryDiagByBehospSurgeryDiagId(Long behospSurgeryDiagId);
}

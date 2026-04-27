package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.DischargeInfo;

/**
 * 出院记录信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IDischargeInfoService {
    /**
     * 查询出院记录信息
     *
     * @param dischargeInfoId 出院记录信息主键
     * @return 出院记录信息
     */
    public DischargeInfo selectDischargeInfoByDischargeInfoId(Long dischargeInfoId);

    /**
     * 查询出院记录信息列表
     *
     * @param dischargeInfo 出院记录信息
     * @return 出院记录信息集合
     */
    public List<DischargeInfo> selectDischargeInfoList(DischargeInfo dischargeInfo);

    /**
     * 新增出院记录信息
     *
     * @param dischargeInfo 出院记录信息
     * @return 结果
     */
    public int insertDischargeInfo(DischargeInfo dischargeInfo);

    /**
     * 修改出院记录信息
     *
     * @param dischargeInfo 出院记录信息
     * @return 结果
     */
    public int updateDischargeInfo(DischargeInfo dischargeInfo);

    /**
     * 批量删除出院记录信息
     *
     * @param dischargeInfoIds 需要删除的出院记录信息主键集合
     * @return 结果
     */
    public int deleteDischargeInfoByDischargeInfoIds(String dischargeInfoIds);

    /**
     * 删除出院记录信息信息
     *
     * @param dischargeInfoId 出院记录信息主键
     * @return 结果
     */
    public int deleteDischargeInfoByDischargeInfoId(Long dischargeInfoId);
}

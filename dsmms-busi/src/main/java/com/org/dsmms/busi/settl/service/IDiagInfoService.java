package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.DiagInfo;

/**
 * 诊断记录信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IDiagInfoService {
    /**
     * 查询诊断记录信息
     *
     * @param diagInfoId 诊断记录信息主键
     * @return 诊断记录信息
     */
    public DiagInfo selectDiagInfoByDiagInfoId(Long diagInfoId);

    /**
     * 查询诊断记录信息列表
     *
     * @param diagInfo 诊断记录信息
     * @return 诊断记录信息集合
     */
    public List<DiagInfo> selectDiagInfoList(DiagInfo diagInfo);

    /**
     * 新增诊断记录信息
     *
     * @param diagInfo 诊断记录信息
     * @return 结果
     */
    public int insertDiagInfo(DiagInfo diagInfo);

    /**
     * 修改诊断记录信息
     *
     * @param diagInfo 诊断记录信息
     * @return 结果
     */
    public int updateDiagInfo(DiagInfo diagInfo);

    /**
     * 批量删除诊断记录信息
     *
     * @param diagInfoIds 需要删除的诊断记录信息主键集合
     * @return 结果
     */
    public int deleteDiagInfoByDiagInfoIds(String diagInfoIds);

    /**
     * 删除诊断记录信息信息
     *
     * @param diagInfoId 诊断记录信息主键
     * @return 结果
     */
    public int deleteDiagInfoByDiagInfoId(Long diagInfoId);
}

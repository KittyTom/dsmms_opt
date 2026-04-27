package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedicalRecordsDiag;

/**
 * info-病案首页Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedicalRecordsDiagService {
    /**
     * 查询info-病案首页
     *
     * @param mdedicalRecordsDiagId info-病案首页主键
     * @return info-病案首页
     */
    public MdedicalRecordsDiag selectMdedicalRecordsDiagByMdedicalRecordsDiagId(Long mdedicalRecordsDiagId);

    /**
     * 查询info-病案首页列表
     *
     * @param mdedicalRecordsDiag info-病案首页
     * @return info-病案首页集合
     */
    public List<MdedicalRecordsDiag> selectMdedicalRecordsDiagList(MdedicalRecordsDiag mdedicalRecordsDiag);

    /**
     * 新增info-病案首页
     *
     * @param mdedicalRecordsDiag info-病案首页
     * @return 结果
     */
    public int insertMdedicalRecordsDiag(MdedicalRecordsDiag mdedicalRecordsDiag);

    /**
     * 修改info-病案首页
     *
     * @param mdedicalRecordsDiag info-病案首页
     * @return 结果
     */
    public int updateMdedicalRecordsDiag(MdedicalRecordsDiag mdedicalRecordsDiag);

    /**
     * 批量删除info-病案首页
     *
     * @param mdedicalRecordsDiagIds 需要删除的info-病案首页主键集合
     * @return 结果
     */
    public int deleteMdedicalRecordsDiagByMdedicalRecordsDiagIds(String mdedicalRecordsDiagIds);

    /**
     * 删除info-病案首页信息
     *
     * @param mdedicalRecordsDiagId info-病案首页主键
     * @return 结果
     */
    public int deleteMdedicalRecordsDiagByMdedicalRecordsDiagId(Long mdedicalRecordsDiagId);
}

package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedicalRecordsDiag;

/**
 * info-病案首页Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface MdedicalRecordsDiagMapper {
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
     * 删除info-病案首页
     *
     * @param mdedicalRecordsDiagId info-病案首页主键
     * @return 结果
     */
    public int deleteMdedicalRecordsDiagByMdedicalRecordsDiagId(Long mdedicalRecordsDiagId);

    /**
     * 批量删除info-病案首页
     *
     * @param mdedicalRecordsDiagIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedicalRecordsDiagByMdedicalRecordsDiagIds(String[] mdedicalRecordsDiagIds);
}

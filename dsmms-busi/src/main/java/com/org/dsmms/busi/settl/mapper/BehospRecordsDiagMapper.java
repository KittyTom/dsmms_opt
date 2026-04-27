package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.BehospRecordsDiag;

/**
 * 入院记录诊断Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface BehospRecordsDiagMapper {
    /**
     * 查询入院记录诊断
     *
     * @param behospRecordsDiagId 入院记录诊断主键
     * @return 入院记录诊断
     */
    public BehospRecordsDiag selectBehospRecordsDiagByBehospRecordsDiagId(Long behospRecordsDiagId);

    /**
     * 查询入院记录诊断列表
     *
     * @param behospRecordsDiag 入院记录诊断
     * @return 入院记录诊断集合
     */
    public List<BehospRecordsDiag> selectBehospRecordsDiagList(BehospRecordsDiag behospRecordsDiag);

    /**
     * 新增入院记录诊断
     *
     * @param behospRecordsDiag 入院记录诊断
     * @return 结果
     */
    public int insertBehospRecordsDiag(BehospRecordsDiag behospRecordsDiag);

    /**
     * 修改入院记录诊断
     *
     * @param behospRecordsDiag 入院记录诊断
     * @return 结果
     */
    public int updateBehospRecordsDiag(BehospRecordsDiag behospRecordsDiag);

    /**
     * 删除入院记录诊断
     *
     * @param behospRecordsDiagId 入院记录诊断主键
     * @return 结果
     */
    public int deleteBehospRecordsDiagByBehospRecordsDiagId(Long behospRecordsDiagId);

    /**
     * 批量删除入院记录诊断
     *
     * @param behospRecordsDiagIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBehospRecordsDiagByBehospRecordsDiagIds(String[] behospRecordsDiagIds);
}

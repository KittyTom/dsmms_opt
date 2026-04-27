package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.ClMdedrecordsDiag;

/**
 * 门诊病历记录诊断Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ClMdedrecordsDiagMapper {
    /**
     * 查询门诊病历记录诊断
     *
     * @param clMdedrecordsDiagId 门诊病历记录诊断主键
     * @return 门诊病历记录诊断
     */
    public ClMdedrecordsDiag selectClMdedrecordsDiagByClMdedrecordsDiagId(Long clMdedrecordsDiagId);

    /**
     * 查询门诊病历记录诊断列表
     *
     * @param clMdedrecordsDiag 门诊病历记录诊断
     * @return 门诊病历记录诊断集合
     */
    public List<ClMdedrecordsDiag> selectClMdedrecordsDiagList(ClMdedrecordsDiag clMdedrecordsDiag);

    /**
     * 新增门诊病历记录诊断
     *
     * @param clMdedrecordsDiag 门诊病历记录诊断
     * @return 结果
     */
    public int insertClMdedrecordsDiag(ClMdedrecordsDiag clMdedrecordsDiag);

    /**
     * 修改门诊病历记录诊断
     *
     * @param clMdedrecordsDiag 门诊病历记录诊断
     * @return 结果
     */
    public int updateClMdedrecordsDiag(ClMdedrecordsDiag clMdedrecordsDiag);

    /**
     * 删除门诊病历记录诊断
     *
     * @param clMdedrecordsDiagId 门诊病历记录诊断主键
     * @return 结果
     */
    public int deleteClMdedrecordsDiagByClMdedrecordsDiagId(Long clMdedrecordsDiagId);

    /**
     * 批量删除门诊病历记录诊断
     *
     * @param clMdedrecordsDiagIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteClMdedrecordsDiagByClMdedrecordsDiagIds(String[] clMdedrecordsDiagIds);
}

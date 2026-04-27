package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.ClMdedrecords;

/**
 * 门诊病历记录Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IClMdedrecordsService {
    /**
     * 查询门诊病历记录
     *
     * @param clMdedrecordsId 门诊病历记录主键
     * @return 门诊病历记录
     */
    public ClMdedrecords selectClMdedrecordsByClMdedrecordsId(Long clMdedrecordsId);

    /**
     * 查询门诊病历记录列表
     *
     * @param clMdedrecords 门诊病历记录
     * @return 门诊病历记录集合
     */
    public List<ClMdedrecords> selectClMdedrecordsList(ClMdedrecords clMdedrecords);

    /**
     * 新增门诊病历记录
     *
     * @param clMdedrecords 门诊病历记录
     * @return 结果
     */
    public int insertClMdedrecords(ClMdedrecords clMdedrecords);

    /**
     * 修改门诊病历记录
     *
     * @param clMdedrecords 门诊病历记录
     * @return 结果
     */
    public int updateClMdedrecords(ClMdedrecords clMdedrecords);

    /**
     * 批量删除门诊病历记录
     *
     * @param clMdedrecordsIds 需要删除的门诊病历记录主键集合
     * @return 结果
     */
    public int deleteClMdedrecordsByClMdedrecordsIds(String clMdedrecordsIds);

    /**
     * 删除门诊病历记录信息
     *
     * @param clMdedrecordsId 门诊病历记录主键
     * @return 结果
     */
    public int deleteClMdedrecordsByClMdedrecordsId(Long clMdedrecordsId);
}

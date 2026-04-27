package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MedIaaaOperDict;

import java.util.List;

/**
 * 医保手术编码Service接口
 *
 * @author Captain
 * @date 2022-12-06
 */
public interface IMedIaaaOperDictService {
    /**
     * 查询医保手术编码
     *
     * @param medIaaaOperDictId 医保手术编码主键
     * @return 医保手术编码
     */
    public MedIaaaOperDict selectMedIaaaOperDictByMedIaaaOperDictId(Long medIaaaOperDictId);

    /**
     * 查询医保手术编码列表
     *
     * @param medIaaaOperDict 医保手术编码
     * @return 医保手术编码集合
     */
    public List<MedIaaaOperDict> selectMedIaaaOperDictList(MedIaaaOperDict medIaaaOperDict);

    /**
     * 新增医保手术编码
     *
     * @param medIaaaOperDict 医保手术编码
     * @return 结果
     */
    public int insertMedIaaaOperDict(MedIaaaOperDict medIaaaOperDict);

    /**
     * 修改医保手术编码
     *
     * @param medIaaaOperDict 医保手术编码
     * @return 结果
     */
    public int updateMedIaaaOperDict(MedIaaaOperDict medIaaaOperDict);

    /**
     * 批量删除医保手术编码
     *
     * @param medIaaaOperDictIds 需要删除的医保手术编码主键集合
     * @return 结果
     */
    public int deleteMedIaaaOperDictByMedIaaaOperDictIds(String medIaaaOperDictIds);

    /**
     * 删除医保手术编码信息
     *
     * @param medIaaaOperDictId 医保手术编码主键
     * @return 结果
     */
    public int deleteMedIaaaOperDictByMedIaaaOperDictId(Long medIaaaOperDictId);
}

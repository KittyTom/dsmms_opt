package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MedIaaaDxDict;

import java.util.List;
import java.util.Map;

/**
 * 医保疾病诊断编码Mapper接口
 *
 * @author Captain
 * @date 2022-12-06
 */
public interface MedIaaaDxDictMapper {
    /**
     * 查询医保疾病诊断编码
     *
     * @param medIaaaDxDictId 医保疾病诊断编码主键
     * @return 医保疾病诊断编码
     */
    public MedIaaaDxDict selectMedIaaaDxDictByMedIaaaDxDictId(Long medIaaaDxDictId);

    /**
     * 查询医保疾病诊断编码列表
     *
     * @param medIaaaDxDict 医保疾病诊断编码
     * @return 医保疾病诊断编码集合
     */
    public List<MedIaaaDxDict> selectMedIaaaDxDictList(MedIaaaDxDict medIaaaDxDict);

    /**
     * 新增医保疾病诊断编码
     *
     * @param medIaaaDxDict 医保疾病诊断编码
     * @return 结果
     */
    public int insertMedIaaaDxDict(MedIaaaDxDict medIaaaDxDict);

    /**
     * 修改医保疾病诊断编码
     *
     * @param medIaaaDxDict 医保疾病诊断编码
     * @return 结果
     */
    public int updateMedIaaaDxDict(MedIaaaDxDict medIaaaDxDict);

    /**
     * 删除医保疾病诊断编码
     *
     * @param medIaaaDxDictId 医保疾病诊断编码主键
     * @return 结果
     */
    public int deleteMedIaaaDxDictByMedIaaaDxDictId(Long medIaaaDxDictId);

    /**
     * 批量删除医保疾病诊断编码
     *
     * @param medIaaaDxDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMedIaaaDxDictByMedIaaaDxDictIds(String[] medIaaaDxDictIds);

    /**
     * 查询医保疾病诊断编码列表-入参是map类型
     * @param param
     * @return
     */
    public List<MedIaaaDxDict> selectMedIaaaDxDictListByMap(Map<String,Object> param);
}

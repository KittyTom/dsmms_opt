package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedIaaaDxDict;
import com.org.dsmms.busi.homepage.mapper.MedIaaaDxDictMapper;
import com.org.dsmms.busi.homepage.service.IMedIaaaDxDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 医保疾病诊断编码Service业务层处理
 *
 * @author Captain
 * @date 2022-12-06
 */
@Service
public class MedIaaaDxDictServiceImpl implements IMedIaaaDxDictService {
    @Autowired
    private MedIaaaDxDictMapper medIaaaDxDictMapper;

    /**
     * 查询医保疾病诊断编码
     *
     * @param medIaaaDxDictId 医保疾病诊断编码主键
     * @return 医保疾病诊断编码
     */
    @Override
    public MedIaaaDxDict selectMedIaaaDxDictByMedIaaaDxDictId(Long medIaaaDxDictId) {
        return medIaaaDxDictMapper.selectMedIaaaDxDictByMedIaaaDxDictId(medIaaaDxDictId);
    }

    /**
     * 查询医保疾病诊断编码列表
     *
     * @param medIaaaDxDict 医保疾病诊断编码
     * @return 医保疾病诊断编码
     */
    @Override
    public List<MedIaaaDxDict> selectMedIaaaDxDictList(MedIaaaDxDict medIaaaDxDict) {
        return medIaaaDxDictMapper.selectMedIaaaDxDictList(medIaaaDxDict);
    }

    /**
     * 新增医保疾病诊断编码
     *
     * @param medIaaaDxDict 医保疾病诊断编码
     * @return 结果
     */
    @Override
    public int insertMedIaaaDxDict(MedIaaaDxDict medIaaaDxDict) {
        return medIaaaDxDictMapper.insertMedIaaaDxDict(medIaaaDxDict);
    }

    /**
     * 修改医保疾病诊断编码
     *
     * @param medIaaaDxDict 医保疾病诊断编码
     * @return 结果
     */
    @Override
    public int updateMedIaaaDxDict(MedIaaaDxDict medIaaaDxDict) {
        return medIaaaDxDictMapper.updateMedIaaaDxDict(medIaaaDxDict);
    }

    /**
     * 批量删除医保疾病诊断编码
     *
     * @param medIaaaDxDictIds 需要删除的医保疾病诊断编码主键
     * @return 结果
     */
    @Override
    public int deleteMedIaaaDxDictByMedIaaaDxDictIds(String medIaaaDxDictIds) {
        return medIaaaDxDictMapper.deleteMedIaaaDxDictByMedIaaaDxDictIds(Convert.toStrArray(medIaaaDxDictIds));
    }

    /**
     * 删除医保疾病诊断编码信息
     *
     * @param medIaaaDxDictId 医保疾病诊断编码主键
     * @return 结果
     */
    @Override
    public int deleteMedIaaaDxDictByMedIaaaDxDictId(Long medIaaaDxDictId) {
        return medIaaaDxDictMapper.deleteMedIaaaDxDictByMedIaaaDxDictId(medIaaaDxDictId);
    }
}

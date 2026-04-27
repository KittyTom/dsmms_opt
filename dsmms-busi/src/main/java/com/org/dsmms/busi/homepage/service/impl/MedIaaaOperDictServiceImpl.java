package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.MedIaaaOperDict;
import com.org.dsmms.busi.homepage.mapper.MedIaaaOperDictMapper;
import com.org.dsmms.busi.homepage.service.IMedIaaaOperDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 医保手术编码Service业务层处理
 *
 * @author Captain
 * @date 2022-12-06
 */
@Service
public class MedIaaaOperDictServiceImpl implements IMedIaaaOperDictService {
    @Autowired
    private MedIaaaOperDictMapper medIaaaOperDictMapper;

    /**
     * 查询医保手术编码
     *
     * @param medIaaaOperDictId 医保手术编码主键
     * @return 医保手术编码
     */
    @Override
    public MedIaaaOperDict selectMedIaaaOperDictByMedIaaaOperDictId(Long medIaaaOperDictId) {
        return medIaaaOperDictMapper.selectMedIaaaOperDictByMedIaaaOperDictId(medIaaaOperDictId);
    }

    /**
     * 查询医保手术编码列表
     *
     * @param medIaaaOperDict 医保手术编码
     * @return 医保手术编码
     */
    @Override
    public List<MedIaaaOperDict> selectMedIaaaOperDictList(MedIaaaOperDict medIaaaOperDict) {
        return medIaaaOperDictMapper.selectMedIaaaOperDictList(medIaaaOperDict);
    }

    /**
     * 新增医保手术编码
     *
     * @param medIaaaOperDict 医保手术编码
     * @return 结果
     */
    @Override
    public int insertMedIaaaOperDict(MedIaaaOperDict medIaaaOperDict) {
        return medIaaaOperDictMapper.insertMedIaaaOperDict(medIaaaOperDict);
    }

    /**
     * 修改医保手术编码
     *
     * @param medIaaaOperDict 医保手术编码
     * @return 结果
     */
    @Override
    public int updateMedIaaaOperDict(MedIaaaOperDict medIaaaOperDict) {
        return medIaaaOperDictMapper.updateMedIaaaOperDict(medIaaaOperDict);
    }

    /**
     * 批量删除医保手术编码
     *
     * @param medIaaaOperDictIds 需要删除的医保手术编码主键
     * @return 结果
     */
    @Override
    public int deleteMedIaaaOperDictByMedIaaaOperDictIds(String medIaaaOperDictIds) {
        return medIaaaOperDictMapper.deleteMedIaaaOperDictByMedIaaaOperDictIds(Convert.toStrArray(medIaaaOperDictIds));
    }

    /**
     * 删除医保手术编码信息
     *
     * @param medIaaaOperDictId 医保手术编码主键
     * @return 结果
     */
    @Override
    public int deleteMedIaaaOperDictByMedIaaaOperDictId(Long medIaaaOperDictId) {
        return medIaaaOperDictMapper.deleteMedIaaaOperDictByMedIaaaOperDictId(medIaaaOperDictId);
    }
}

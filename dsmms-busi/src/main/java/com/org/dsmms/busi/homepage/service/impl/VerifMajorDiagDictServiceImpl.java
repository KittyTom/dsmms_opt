package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifMajorDiagDict;
import com.org.dsmms.busi.homepage.mapper.VerifMajorDiagDictMapper;
import com.org.dsmms.busi.homepage.service.IVerifMajorDiagDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 质控主诊断字典Service业务层处理
 *
 * @author Captain
 * @date 2022-11-24
 */
@Service
public class VerifMajorDiagDictServiceImpl implements IVerifMajorDiagDictService {
    @Autowired
    private VerifMajorDiagDictMapper verifMajorDiagDictMapper;

    /**
     * 查询质控主诊断字典
     *
     * @param verifMajorDiagDictId 质控主诊断字典主键
     * @return 质控主诊断字典
     */
    @Override
    public VerifMajorDiagDict selectVerifMajorDiagDictByVerifMajorDiagDictId(Long verifMajorDiagDictId) {
        return verifMajorDiagDictMapper.selectVerifMajorDiagDictByVerifMajorDiagDictId(verifMajorDiagDictId);
    }

    /**
     * 查询质控主诊断字典列表
     *
     * @param verifMajorDiagDict 质控主诊断字典
     * @return 质控主诊断字典
     */
    @Override
    public List<VerifMajorDiagDict> selectVerifMajorDiagDictList(VerifMajorDiagDict verifMajorDiagDict) {
        return verifMajorDiagDictMapper.selectVerifMajorDiagDictList(verifMajorDiagDict);
    }

    /**
     * 新增质控主诊断字典
     *
     * @param verifMajorDiagDict 质控主诊断字典
     * @return 结果
     */
    @Override
    public int insertVerifMajorDiagDict(VerifMajorDiagDict verifMajorDiagDict) {
        return verifMajorDiagDictMapper.insertVerifMajorDiagDict(verifMajorDiagDict);
    }

    /**
     * 修改质控主诊断字典
     *
     * @param verifMajorDiagDict 质控主诊断字典
     * @return 结果
     */
    @Override
    public int updateVerifMajorDiagDict(VerifMajorDiagDict verifMajorDiagDict) {
        return verifMajorDiagDictMapper.updateVerifMajorDiagDict(verifMajorDiagDict);
    }

    /**
     * 批量删除质控主诊断字典
     *
     * @param verifMajorDiagDictIds 需要删除的质控主诊断字典主键
     * @return 结果
     */
    @Override
    public int deleteVerifMajorDiagDictByVerifMajorDiagDictIds(String verifMajorDiagDictIds) {
        return verifMajorDiagDictMapper.deleteVerifMajorDiagDictByVerifMajorDiagDictIds(Convert.toStrArray(verifMajorDiagDictIds));
    }

    /**
     * 删除质控主诊断字典信息
     *
     * @param verifMajorDiagDictId 质控主诊断字典主键
     * @return 结果
     */
    @Override
    public int deleteVerifMajorDiagDictByVerifMajorDiagDictId(Long verifMajorDiagDictId) {
        return verifMajorDiagDictMapper.deleteVerifMajorDiagDictByVerifMajorDiagDictId(verifMajorDiagDictId);
    }

    /**
     * 获取配置数据 VerifMajorDiagDict 支持缓存
     *
     * @param qryVerifMajor
     * @return
     */
    @Override
    @Cacheable(cacheNames = "AllVerifMajorDiagDict", key = "#qryVerifMajor.statusCd +'|'+#qryVerifMajor.dataVersion")
    public List<VerifMajorDiagDict> getAllVerifMajorDiagDictFromCache(VerifMajorDiagDict qryVerifMajor) {
        return verifMajorDiagDictMapper.selectVerifMajorDiagDictList(qryVerifMajor);
    }
}

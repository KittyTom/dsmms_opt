package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifBornDiagDict;
import com.org.dsmms.busi.homepage.mapper.VerifBornDiagDictMapper;
import com.org.dsmms.busi.homepage.service.IVerifBornDiagDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 质控新生儿诊断字典Service业务层处理
 *
 * @author Captain
 * @date 2022-11-24
 */
@Service
public class VerifBornDiagDictServiceImpl implements IVerifBornDiagDictService {
    @Autowired
    private VerifBornDiagDictMapper verifBornDiagDictMapper;

    /**
     * 查询质控新生儿诊断字典
     *
     * @param verifBornDiagDictId 质控新生儿诊断字典主键
     * @return 质控新生儿诊断字典
     */
    @Override
    public VerifBornDiagDict selectVerifBornDiagDictByVerifBornDiagDictId(Long verifBornDiagDictId) {
        return verifBornDiagDictMapper.selectVerifBornDiagDictByVerifBornDiagDictId(verifBornDiagDictId);
    }

    /**
     * 查询质控新生儿诊断字典列表
     *
     * @param verifBornDiagDict 质控新生儿诊断字典
     * @return 质控新生儿诊断字典
     */
    @Override
    public List<VerifBornDiagDict> selectVerifBornDiagDictList(VerifBornDiagDict verifBornDiagDict) {
        return verifBornDiagDictMapper.selectVerifBornDiagDictList(verifBornDiagDict);
    }

    /**
     * 新增质控新生儿诊断字典
     *
     * @param verifBornDiagDict 质控新生儿诊断字典
     * @return 结果
     */
    @Override
    public int insertVerifBornDiagDict(VerifBornDiagDict verifBornDiagDict) {
        return verifBornDiagDictMapper.insertVerifBornDiagDict(verifBornDiagDict);
    }

    /**
     * 修改质控新生儿诊断字典
     *
     * @param verifBornDiagDict 质控新生儿诊断字典
     * @return 结果
     */
    @Override
    public int updateVerifBornDiagDict(VerifBornDiagDict verifBornDiagDict) {
        return verifBornDiagDictMapper.updateVerifBornDiagDict(verifBornDiagDict);
    }

    /**
     * 批量删除质控新生儿诊断字典
     *
     * @param verifBornDiagDictIds 需要删除的质控新生儿诊断字典主键
     * @return 结果
     */
    @Override
    public int deleteVerifBornDiagDictByVerifBornDiagDictIds(String verifBornDiagDictIds) {
        return verifBornDiagDictMapper.deleteVerifBornDiagDictByVerifBornDiagDictIds(Convert.toStrArray(verifBornDiagDictIds));
    }

    /**
     * 删除质控新生儿诊断字典信息
     *
     * @param verifBornDiagDictId 质控新生儿诊断字典主键
     * @return 结果
     */
    @Override
    public int deleteVerifBornDiagDictByVerifBornDiagDictId(Long verifBornDiagDictId) {
        return verifBornDiagDictMapper.deleteVerifBornDiagDictByVerifBornDiagDictId(verifBornDiagDictId);
    }
}

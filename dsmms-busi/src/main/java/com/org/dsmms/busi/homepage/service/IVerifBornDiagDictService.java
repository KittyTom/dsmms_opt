package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifBornDiagDict;

import java.util.List;

/**
 * 质控新生儿诊断字典Service接口
 *
 * @author Captain
 * @date 2022-11-24
 */
public interface IVerifBornDiagDictService {
    /**
     * 查询质控新生儿诊断字典
     *
     * @param verifBornDiagDictId 质控新生儿诊断字典主键
     * @return 质控新生儿诊断字典
     */
    public VerifBornDiagDict selectVerifBornDiagDictByVerifBornDiagDictId(Long verifBornDiagDictId);

    /**
     * 查询质控新生儿诊断字典列表
     *
     * @param verifBornDiagDict 质控新生儿诊断字典
     * @return 质控新生儿诊断字典集合
     */
    public List<VerifBornDiagDict> selectVerifBornDiagDictList(VerifBornDiagDict verifBornDiagDict);

    /**
     * 新增质控新生儿诊断字典
     *
     * @param verifBornDiagDict 质控新生儿诊断字典
     * @return 结果
     */
    public int insertVerifBornDiagDict(VerifBornDiagDict verifBornDiagDict);

    /**
     * 修改质控新生儿诊断字典
     *
     * @param verifBornDiagDict 质控新生儿诊断字典
     * @return 结果
     */
    public int updateVerifBornDiagDict(VerifBornDiagDict verifBornDiagDict);

    /**
     * 批量删除质控新生儿诊断字典
     *
     * @param verifBornDiagDictIds 需要删除的质控新生儿诊断字典主键集合
     * @return 结果
     */
    public int deleteVerifBornDiagDictByVerifBornDiagDictIds(String verifBornDiagDictIds);

    /**
     * 删除质控新生儿诊断字典信息
     *
     * @param verifBornDiagDictId 质控新生儿诊断字典主键
     * @return 结果
     */
    public int deleteVerifBornDiagDictByVerifBornDiagDictId(Long verifBornDiagDictId);
}

package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifMajorDiagDict;

import java.util.List;

/**
 * 质控主诊断字典Service接口
 *
 * @author Captain
 * @date 2022-11-24
 */
public interface IVerifMajorDiagDictService {
    /**
     * 查询质控主诊断字典
     *
     * @param verifMajorDiagDictId 质控主诊断字典主键
     * @return 质控主诊断字典
     */
    public VerifMajorDiagDict selectVerifMajorDiagDictByVerifMajorDiagDictId(Long verifMajorDiagDictId);

    /**
     * 查询质控主诊断字典列表
     *
     * @param verifMajorDiagDict 质控主诊断字典
     * @return 质控主诊断字典集合
     */
    public List<VerifMajorDiagDict> selectVerifMajorDiagDictList(VerifMajorDiagDict verifMajorDiagDict);

    /**
     * 新增质控主诊断字典
     *
     * @param verifMajorDiagDict 质控主诊断字典
     * @return 结果
     */
    public int insertVerifMajorDiagDict(VerifMajorDiagDict verifMajorDiagDict);

    /**
     * 修改质控主诊断字典
     *
     * @param verifMajorDiagDict 质控主诊断字典
     * @return 结果
     */
    public int updateVerifMajorDiagDict(VerifMajorDiagDict verifMajorDiagDict);

    /**
     * 批量删除质控主诊断字典
     *
     * @param verifMajorDiagDictIds 需要删除的质控主诊断字典主键集合
     * @return 结果
     */
    public int deleteVerifMajorDiagDictByVerifMajorDiagDictIds(String verifMajorDiagDictIds);

    /**
     * 删除质控主诊断字典信息
     *
     * @param verifMajorDiagDictId 质控主诊断字典主键
     * @return 结果
     */
    public int deleteVerifMajorDiagDictByVerifMajorDiagDictId(Long verifMajorDiagDictId);

    /**
     * 获取配置数据 VerifMajorDiagDict 支持缓存
     *
     * @param qryVerifMajor
     * @return
     */
    public List<VerifMajorDiagDict> getAllVerifMajorDiagDictFromCache(VerifMajorDiagDict qryVerifMajor);
}

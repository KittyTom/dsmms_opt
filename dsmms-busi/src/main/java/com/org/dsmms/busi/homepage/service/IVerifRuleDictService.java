package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifRuleDict;

import java.util.List;

/**
 * 数据校验规则信息Service接口
 *
 * @author Captain
 * @date 2022-11-17
 */
public interface IVerifRuleDictService {
    /**
     * 查询数据校验规则信息
     *
     * @param verifRuleDictId 数据校验规则信息主键
     * @return 数据校验规则信息
     */
    public VerifRuleDict selectVerifRuleDictByVerifRuleDictId(Long verifRuleDictId);

    /**
     * 查询数据校验规则信息列表
     *
     * @param verifRuleDict 数据校验规则信息
     * @return 数据校验规则信息集合
     */
    public List<VerifRuleDict> selectVerifRuleDictList(VerifRuleDict verifRuleDict);

    /**
     * 新增数据校验规则信息
     *
     * @param verifRuleDict 数据校验规则信息
     * @return 结果
     */
    public int insertVerifRuleDict(VerifRuleDict verifRuleDict);

    /**
     * 修改数据校验规则信息
     *
     * @param verifRuleDict 数据校验规则信息
     * @return 结果
     */
    public int updateVerifRuleDict(VerifRuleDict verifRuleDict);

    /**
     * 批量删除数据校验规则信息
     *
     * @param verifRuleDictIds 需要删除的数据校验规则信息主键集合
     * @return 结果
     */
    public int deleteVerifRuleDictByVerifRuleDictIds(String verifRuleDictIds);

    /**
     * 删除数据校验规则信息信息
     *
     * @param verifRuleDictId 数据校验规则信息主键
     * @return 结果
     */
    public int deleteVerifRuleDictByVerifRuleDictId(Long verifRuleDictId);

    /**
     * 获取配置数据 VerifRuleDict，支持缓
     * @param veriDict
     * @return
     */
    public List<VerifRuleDict> getVerifRuleDictFromCache(VerifRuleDict veriDict);
}

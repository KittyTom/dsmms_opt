package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifCodeRuleDict;

import java.util.List;

/**
 * 数据编码校验规则信息Mapper接口
 *
 * @author Captain
 * @date 2023-04-10
 */
public interface VerifCodeRuleDictMapper {
    /**
     * 查询数据编码校验规则信息
     *
     * @param verifCodeRuleDictId 数据编码校验规则信息主键
     * @return 数据编码校验规则信息
     */
    public VerifCodeRuleDict selectVerifCodeRuleDictByVerifCodeRuleDictId(Long verifCodeRuleDictId);

    /**
     * 查询数据编码校验规则信息列表
     *
     * @param verifCodeRuleDict 数据编码校验规则信息
     * @return 数据编码校验规则信息集合
     */
    public List<VerifCodeRuleDict> selectVerifCodeRuleDictList(VerifCodeRuleDict verifCodeRuleDict);

    /**
     * 新增数据编码校验规则信息
     *
     * @param verifCodeRuleDict 数据编码校验规则信息
     * @return 结果
     */
    public int insertVerifCodeRuleDict(VerifCodeRuleDict verifCodeRuleDict);

    /**
     * 修改数据编码校验规则信息
     *
     * @param verifCodeRuleDict 数据编码校验规则信息
     * @return 结果
     */
    public int updateVerifCodeRuleDict(VerifCodeRuleDict verifCodeRuleDict);

    /**
     * 删除数据编码校验规则信息
     *
     * @param verifCodeRuleDictId 数据编码校验规则信息主键
     * @return 结果
     */
    public int deleteVerifCodeRuleDictByVerifCodeRuleDictId(Long verifCodeRuleDictId);

    /**
     * 批量删除数据编码校验规则信息
     *
     * @param verifCodeRuleDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifCodeRuleDictByVerifCodeRuleDictIds(String[] verifCodeRuleDictIds);
}

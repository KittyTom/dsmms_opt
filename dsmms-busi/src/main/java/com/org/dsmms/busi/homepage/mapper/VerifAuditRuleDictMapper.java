package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifAuditRuleDict;

import java.util.List;

/**
 * 审核用数据校验规则信息Mapper接口
 *
 * @author Captain
 * @date 2023-06-10
 */
public interface VerifAuditRuleDictMapper {
    /**
     * 查询审核用数据校验规则信息
     *
     * @param verifAuditRuleDictId 审核用数据校验规则信息主键
     * @return 审核用数据校验规则信息
     */
    public VerifAuditRuleDict selectVerifAuditRuleDictByVerifAuditRuleDictId(Long verifAuditRuleDictId);

    /**
     * 查询审核用数据校验规则信息列表
     *
     * @param verifAuditRuleDict 审核用数据校验规则信息
     * @return 审核用数据校验规则信息集合
     */
    public List<VerifAuditRuleDict> selectVerifAuditRuleDictList(VerifAuditRuleDict verifAuditRuleDict);

    /**
     * 新增审核用数据校验规则信息
     *
     * @param verifAuditRuleDict 审核用数据校验规则信息
     * @return 结果
     */
    public int insertVerifAuditRuleDict(VerifAuditRuleDict verifAuditRuleDict);

    /**
     * 修改审核用数据校验规则信息
     *
     * @param verifAuditRuleDict 审核用数据校验规则信息
     * @return 结果
     */
    public int updateVerifAuditRuleDict(VerifAuditRuleDict verifAuditRuleDict);

    /**
     * 删除审核用数据校验规则信息
     *
     * @param verifAuditRuleDictId 审核用数据校验规则信息主键
     * @return 结果
     */
    public int deleteVerifAuditRuleDictByVerifAuditRuleDictId(Long verifAuditRuleDictId);

    /**
     * 批量删除审核用数据校验规则信息
     *
     * @param verifAuditRuleDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifAuditRuleDictByVerifAuditRuleDictIds(String[] verifAuditRuleDictIds);
}

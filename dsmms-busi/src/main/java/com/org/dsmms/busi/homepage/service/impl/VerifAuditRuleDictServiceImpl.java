package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditRuleDict;
import com.org.dsmms.busi.homepage.mapper.VerifAuditRuleDictMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditRuleDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审核用数据校验规则信息Service业务层处理
 *
 * @author Captain
 * @date 2023-06-10
 */
@Service
public class VerifAuditRuleDictServiceImpl implements IVerifAuditRuleDictService {
    @Autowired
    private VerifAuditRuleDictMapper verifAuditRuleDictMapper;

    /**
     * 查询审核用数据校验规则信息
     *
     * @param verifAuditRuleDictId 审核用数据校验规则信息主键
     * @return 审核用数据校验规则信息
     */
    @Override
    public VerifAuditRuleDict selectVerifAuditRuleDictByVerifAuditRuleDictId(Long verifAuditRuleDictId) {
        return verifAuditRuleDictMapper.selectVerifAuditRuleDictByVerifAuditRuleDictId(verifAuditRuleDictId);
    }

    /**
     * 查询审核用数据校验规则信息列表
     *
     * @param verifAuditRuleDict 审核用数据校验规则信息
     * @return 审核用数据校验规则信息
     */
    @Override
    public List<VerifAuditRuleDict> selectVerifAuditRuleDictList(VerifAuditRuleDict verifAuditRuleDict) {
        return verifAuditRuleDictMapper.selectVerifAuditRuleDictList(verifAuditRuleDict);
    }

    /**
     * 新增审核用数据校验规则信息
     *
     * @param verifAuditRuleDict 审核用数据校验规则信息
     * @return 结果
     */
    @Override
    public int insertVerifAuditRuleDict(VerifAuditRuleDict verifAuditRuleDict) {
        return verifAuditRuleDictMapper.insertVerifAuditRuleDict(verifAuditRuleDict);
    }

    /**
     * 修改审核用数据校验规则信息
     *
     * @param verifAuditRuleDict 审核用数据校验规则信息
     * @return 结果
     */
    @Override
    public int updateVerifAuditRuleDict(VerifAuditRuleDict verifAuditRuleDict) {
        return verifAuditRuleDictMapper.updateVerifAuditRuleDict(verifAuditRuleDict);
    }

    /**
     * 批量删除审核用数据校验规则信息
     *
     * @param verifAuditRuleDictIds 需要删除的审核用数据校验规则信息主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditRuleDictByVerifAuditRuleDictIds(String verifAuditRuleDictIds) {
        return verifAuditRuleDictMapper.deleteVerifAuditRuleDictByVerifAuditRuleDictIds(Convert.toStrArray(verifAuditRuleDictIds));
    }

    /**
     * 删除审核用数据校验规则信息信息
     *
     * @param verifAuditRuleDictId 审核用数据校验规则信息主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditRuleDictByVerifAuditRuleDictId(Long verifAuditRuleDictId) {
        return verifAuditRuleDictMapper.deleteVerifAuditRuleDictByVerifAuditRuleDictId(verifAuditRuleDictId);
    }
}

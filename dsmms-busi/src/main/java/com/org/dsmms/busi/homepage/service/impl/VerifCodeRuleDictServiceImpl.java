package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.VerifCodeRuleDict;
import com.org.dsmms.busi.homepage.mapper.VerifCodeRuleDictMapper;
import com.org.dsmms.busi.homepage.service.IVerifCodeRuleDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据编码校验规则信息Service业务层处理
 *
 * @author Captain
 * @date 2023-04-10
 */
@Service
public class VerifCodeRuleDictServiceImpl implements IVerifCodeRuleDictService {
    @Autowired
    private VerifCodeRuleDictMapper verifCodeRuleDictMapper;

    /**
     * 查询数据编码校验规则信息
     *
     * @param verifCodeRuleDictId 数据编码校验规则信息主键
     * @return 数据编码校验规则信息
     */
    @Override
    public VerifCodeRuleDict selectVerifCodeRuleDictByVerifCodeRuleDictId(Long verifCodeRuleDictId) {
        return verifCodeRuleDictMapper.selectVerifCodeRuleDictByVerifCodeRuleDictId(verifCodeRuleDictId);
    }

    /**
     * 查询数据编码校验规则信息列表
     *
     * @param verifCodeRuleDict 数据编码校验规则信息
     * @return 数据编码校验规则信息
     */
    @Override
    public List<VerifCodeRuleDict> selectVerifCodeRuleDictList(VerifCodeRuleDict verifCodeRuleDict) {
        return verifCodeRuleDictMapper.selectVerifCodeRuleDictList(verifCodeRuleDict);
    }

    /**
     * 新增数据编码校验规则信息
     *
     * @param verifCodeRuleDict 数据编码校验规则信息
     * @return 结果
     */
    @Override
    public int insertVerifCodeRuleDict(VerifCodeRuleDict verifCodeRuleDict) {
        return verifCodeRuleDictMapper.insertVerifCodeRuleDict(verifCodeRuleDict);
    }

    /**
     * 修改数据编码校验规则信息
     *
     * @param verifCodeRuleDict 数据编码校验规则信息
     * @return 结果
     */
    @Override
    public int updateVerifCodeRuleDict(VerifCodeRuleDict verifCodeRuleDict) {
        return verifCodeRuleDictMapper.updateVerifCodeRuleDict(verifCodeRuleDict);
    }

    /**
     * 批量删除数据编码校验规则信息
     *
     * @param verifCodeRuleDictIds 需要删除的数据编码校验规则信息主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeRuleDictByVerifCodeRuleDictIds(String verifCodeRuleDictIds) {
        return verifCodeRuleDictMapper.deleteVerifCodeRuleDictByVerifCodeRuleDictIds(Convert.toStrArray(verifCodeRuleDictIds));
    }

    /**
     * 删除数据编码校验规则信息信息
     *
     * @param verifCodeRuleDictId 数据编码校验规则信息主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeRuleDictByVerifCodeRuleDictId(Long verifCodeRuleDictId) {
        return verifCodeRuleDictMapper.deleteVerifCodeRuleDictByVerifCodeRuleDictId(verifCodeRuleDictId);
    }

    /**
     * 获取配置数据 VerifCodeRuleDict 支持缓存
     * @param verifCodeRuleDict
     * @return
     */
    @Override
    @Cacheable(cacheNames = "AllVerifCodeRuleDict", key = "#verifCodeRuleDict.statusCd")
    public List<VerifCodeRuleDict> getAllVerifCodeRuleDictFromCache(VerifCodeRuleDict verifCodeRuleDict) {
        VerifCodeRuleDict qryVerifDict = new VerifCodeRuleDict();
        qryVerifDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<VerifCodeRuleDict> verifCodeRuleDicts = verifCodeRuleDictMapper.selectVerifCodeRuleDictList(qryVerifDict);
        return verifCodeRuleDicts;
    }
}

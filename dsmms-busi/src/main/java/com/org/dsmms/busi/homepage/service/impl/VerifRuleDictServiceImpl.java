package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.VerifRuleDict;
import com.org.dsmms.busi.homepage.mapper.VerifRuleDictMapper;
import com.org.dsmms.busi.homepage.service.IVerifRuleDictService;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据校验规则信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-17
 */
@Service
public class VerifRuleDictServiceImpl implements IVerifRuleDictService {
    @Autowired
    private VerifRuleDictMapper verifRuleDictMapper;

    /**
     * 查询数据校验规则信息
     *
     * @param verifRuleDictId 数据校验规则信息主键
     * @return 数据校验规则信息
     */
    @Override
    public VerifRuleDict selectVerifRuleDictByVerifRuleDictId(Long verifRuleDictId) {
        return verifRuleDictMapper.selectVerifRuleDictByVerifRuleDictId(verifRuleDictId);
    }

    /**
     * 查询数据校验规则信息列表
     *
     * @param verifRuleDict 数据校验规则信息
     * @return 数据校验规则信息
     */
    @Override
    public List<VerifRuleDict> selectVerifRuleDictList(VerifRuleDict verifRuleDict) {
        return verifRuleDictMapper.selectVerifRuleDictList(verifRuleDict);
    }

    /**
     * 新增数据校验规则信息
     *
     * @param verifRuleDict 数据校验规则信息
     * @return 结果
     */
    @Override
    public int insertVerifRuleDict(VerifRuleDict verifRuleDict) {
        return verifRuleDictMapper.insertVerifRuleDict(verifRuleDict);
    }

    /**
     * 修改数据校验规则信息
     *
     * @param verifRuleDict 数据校验规则信息
     * @return 结果
     */
    @Override
    public int updateVerifRuleDict(VerifRuleDict verifRuleDict) {
        return verifRuleDictMapper.updateVerifRuleDict(verifRuleDict);
    }

    /**
     * 批量删除数据校验规则信息
     *
     * @param verifRuleDictIds 需要删除的数据校验规则信息主键
     * @return 结果
     */
    @Override
    public int deleteVerifRuleDictByVerifRuleDictIds(String verifRuleDictIds) {
        return verifRuleDictMapper.deleteVerifRuleDictByVerifRuleDictIds(Convert.toStrArray(verifRuleDictIds));
    }

    /**
     * 删除数据校验规则信息信息
     *
     * @param verifRuleDictId 数据校验规则信息主键
     * @return 结果
     */
    @Override
    public int deleteVerifRuleDictByVerifRuleDictId(Long verifRuleDictId) {
        return verifRuleDictMapper.deleteVerifRuleDictByVerifRuleDictId(verifRuleDictId);
    }

    /**
     * 获取配置数据 VerifRuleDict，支持缓存
     * @param veriDict
     * @return
     */
    @Override
    @Cacheable(cacheNames = "VerifRuleDict", key = "#veriDict.applyMethod +'|'+#veriDict.ruleDictNbr")
    public List<VerifRuleDict> getVerifRuleDictFromCache(VerifRuleDict veriDict) {
        String applyMethod = veriDict.getApplyMethod();
        VerifRuleDict qryVeri = new VerifRuleDict();
        qryVeri.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        qryVeri.setApplyMethod(applyMethod);
        String ruleDictNbr = veriDict.getRuleDictNbr();
        if (StringUtils.isNotEmpty(ruleDictNbr)) {
            qryVeri.setRuleDictNbr(ruleDictNbr);
        }
        List<VerifRuleDict> veriDicts = verifRuleDictMapper.selectVerifRuleDictList(qryVeri);
        return veriDicts;
    }
}

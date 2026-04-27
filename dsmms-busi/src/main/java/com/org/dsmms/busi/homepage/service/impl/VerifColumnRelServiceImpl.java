package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.VerifColumnRel;
import com.org.dsmms.busi.homepage.domain.VerifRuleDict;
import com.org.dsmms.busi.homepage.mapper.VerifColumnRelMapper;
import com.org.dsmms.busi.homepage.service.IVerifColumnRelService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据校验项目关联关系Service业务层处理
 *
 * @author Captain
 * @date 2022-11-23
 */
@Service
public class VerifColumnRelServiceImpl implements IVerifColumnRelService {
    @Autowired
    private VerifColumnRelMapper verifColumnRelMapper;

    /**
     * 查询数据校验项目关联关系
     *
     * @param verifColumnRelId 数据校验项目关联关系主键
     * @return 数据校验项目关联关系
     */
    @Override
    public VerifColumnRel selectVerifColumnRelByVerifColumnRelId(Long verifColumnRelId) {
        return verifColumnRelMapper.selectVerifColumnRelByVerifColumnRelId(verifColumnRelId);
    }

    /**
     * 查询数据校验项目关联关系列表
     *
     * @param verifColumnRel 数据校验项目关联关系
     * @return 数据校验项目关联关系
     */
    @Override
    public List<VerifColumnRel> selectVerifColumnRelList(VerifColumnRel verifColumnRel) {
        return verifColumnRelMapper.selectVerifColumnRelList(verifColumnRel);
    }

    /**
     * 新增数据校验项目关联关系
     *
     * @param verifColumnRel 数据校验项目关联关系
     * @return 结果
     */
    @Override
    public int insertVerifColumnRel(VerifColumnRel verifColumnRel) {
        return verifColumnRelMapper.insertVerifColumnRel(verifColumnRel);
    }

    /**
     * 修改数据校验项目关联关系
     *
     * @param verifColumnRel 数据校验项目关联关系
     * @return 结果
     */
    @Override
    public int updateVerifColumnRel(VerifColumnRel verifColumnRel) {
        return verifColumnRelMapper.updateVerifColumnRel(verifColumnRel);
    }

    /**
     * 批量删除数据校验项目关联关系
     *
     * @param verifColumnRelIds 需要删除的数据校验项目关联关系主键
     * @return 结果
     */
    @Override
    public int deleteVerifColumnRelByVerifColumnRelIds(String verifColumnRelIds) {
        return verifColumnRelMapper.deleteVerifColumnRelByVerifColumnRelIds(Convert.toStrArray(verifColumnRelIds));
    }

    /**
     * 删除数据校验项目关联关系信息
     *
     * @param verifColumnRelId 数据校验项目关联关系主键
     * @return 结果
     */
    @Override
    public int deleteVerifColumnRelByVerifColumnRelId(Long verifColumnRelId) {
        return verifColumnRelMapper.deleteVerifColumnRelByVerifColumnRelId(verifColumnRelId);
    }

    /**
     * 获取配置数据 VerifColumnRel 支持缓存
     *
     * @param veriDict
     * @return
     */
    @Override
    @Cacheable(cacheNames = "VerifColumnRel", key = "#veriDict.verifRuleDictId +'|'+#veriDict.ruleDictNbr")
    public List<VerifColumnRel> getVerifColumnRelFromCache(VerifRuleDict veriDict) {
        VerifColumnRel qryVeriColRel = new VerifColumnRel();
        qryVeriColRel.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        qryVeriColRel.setVerifRuleDictId(veriDict.getVerifRuleDictId());
        qryVeriColRel.setRuleDictNbr(veriDict.getRuleDictNbr());
        qryVeriColRel.setVerifColumnName(veriDict.getEnColumnName());
        List<VerifColumnRel> verifColumnRels = verifColumnRelMapper.selectVerifColumnRelList(qryVeriColRel);
        return verifColumnRels;
    }
}

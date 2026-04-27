package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.PreconditionColumnRel;
import com.org.dsmms.busi.homepage.domain.VerifRuleDict;
import com.org.dsmms.busi.homepage.mapper.PreconditionColumnRelMapper;
import com.org.dsmms.busi.homepage.service.IPreconditionColumnRelService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据校验项目前置条件关联关系Service业务层处理
 *
 * @author Captain
 * @date 2022-11-23
 */
@Service
public class PreconditionColumnRelServiceImpl implements IPreconditionColumnRelService {
    @Autowired
    private PreconditionColumnRelMapper preconditionColumnRelMapper;

    /**
     * 查询数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRelId 数据校验项目前置条件关联关系主键
     * @return 数据校验项目前置条件关联关系
     */
    @Override
    public PreconditionColumnRel selectPreconditionColumnRelByPreconditionColumnRelId(Long preconditionColumnRelId) {
        return preconditionColumnRelMapper.selectPreconditionColumnRelByPreconditionColumnRelId(preconditionColumnRelId);
    }

    /**
     * 查询数据校验项目前置条件关联关系列表
     *
     * @param preconditionColumnRel 数据校验项目前置条件关联关系
     * @return 数据校验项目前置条件关联关系
     */
    @Override
    public List<PreconditionColumnRel> selectPreconditionColumnRelList(PreconditionColumnRel preconditionColumnRel) {
        return preconditionColumnRelMapper.selectPreconditionColumnRelList(preconditionColumnRel);
    }

    /**
     * 新增数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRel 数据校验项目前置条件关联关系
     * @return 结果
     */
    @Override
    public int insertPreconditionColumnRel(PreconditionColumnRel preconditionColumnRel) {
        return preconditionColumnRelMapper.insertPreconditionColumnRel(preconditionColumnRel);
    }

    /**
     * 修改数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRel 数据校验项目前置条件关联关系
     * @return 结果
     */
    @Override
    public int updatePreconditionColumnRel(PreconditionColumnRel preconditionColumnRel) {
        return preconditionColumnRelMapper.updatePreconditionColumnRel(preconditionColumnRel);
    }

    /**
     * 批量删除数据校验项目前置条件关联关系
     *
     * @param preconditionColumnRelIds 需要删除的数据校验项目前置条件关联关系主键
     * @return 结果
     */
    @Override
    public int deletePreconditionColumnRelByPreconditionColumnRelIds(String preconditionColumnRelIds) {
        return preconditionColumnRelMapper.deletePreconditionColumnRelByPreconditionColumnRelIds(Convert.toStrArray(preconditionColumnRelIds));
    }

    /**
     * 删除数据校验项目前置条件关联关系信息
     *
     * @param preconditionColumnRelId 数据校验项目前置条件关联关系主键
     * @return 结果
     */
    @Override
    public int deletePreconditionColumnRelByPreconditionColumnRelId(Long preconditionColumnRelId) {
        return preconditionColumnRelMapper.deletePreconditionColumnRelByPreconditionColumnRelId(preconditionColumnRelId);
    }

    /**
     * 获取配置数据 PreconditionColumnRel 支持缓存
     *
     * @param veriDict
     * @return
     */
    @Override
    @Cacheable(cacheNames = "PreconditionColumnRel", key = "#veriDict.verifRuleDictId +'|'+#veriDict.ruleDictNbr")
    public List<PreconditionColumnRel> getPreconditionColumnRelFromCache(VerifRuleDict veriDict) {
        PreconditionColumnRel qryPreColuRel = new PreconditionColumnRel();
        qryPreColuRel.setVerifRuleDictId(veriDict.getVerifRuleDictId());
        qryPreColuRel.setRuleDictNbr(veriDict.getRuleDictNbr());
        qryPreColuRel.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<PreconditionColumnRel> preColuRels = preconditionColumnRelMapper.selectPreconditionColumnRelList(qryPreColuRel);
        return preColuRels;
    }
}

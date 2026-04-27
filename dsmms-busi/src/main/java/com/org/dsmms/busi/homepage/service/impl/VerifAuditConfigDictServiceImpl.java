package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditConfigDict;
import com.org.dsmms.busi.homepage.mapper.VerifAuditConfigDictMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditConfigDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 质控校验基础数据配置Service业务层处理
 *
 * @author Captain
 * @date 2023-06-08
 */
@Service
public class VerifAuditConfigDictServiceImpl implements IVerifAuditConfigDictService {
    @Autowired
    private VerifAuditConfigDictMapper verifAuditConfigDictMapper;

    /**
     * 查询质控校验基础数据配置
     *
     * @param verifAuditConfigDictId 质控校验基础数据配置主键
     * @return 质控校验基础数据配置
     */
    @Override
    public VerifAuditConfigDict selectVerifAuditConfigDictByVerifAuditConfigDictId(Long verifAuditConfigDictId) {
        return verifAuditConfigDictMapper.selectVerifAuditConfigDictByVerifAuditConfigDictId(verifAuditConfigDictId);
    }

    /**
     * 查询质控校验基础数据配置列表
     *
     * @param verifAuditConfigDict 质控校验基础数据配置
     * @return 质控校验基础数据配置
     */
    @Override
    public List<VerifAuditConfigDict> selectVerifAuditConfigDictList(VerifAuditConfigDict verifAuditConfigDict) {
        return verifAuditConfigDictMapper.selectVerifAuditConfigDictList(verifAuditConfigDict);
    }

    /**
     * 新增质控校验基础数据配置
     *
     * @param verifAuditConfigDict 质控校验基础数据配置
     * @return 结果
     */
    @Override
    public int insertVerifAuditConfigDict(VerifAuditConfigDict verifAuditConfigDict) {
        return verifAuditConfigDictMapper.insertVerifAuditConfigDict(verifAuditConfigDict);
    }

    /**
     * 修改质控校验基础数据配置
     *
     * @param verifAuditConfigDict 质控校验基础数据配置
     * @return 结果
     */
    @Override
    public int updateVerifAuditConfigDict(VerifAuditConfigDict verifAuditConfigDict) {
        return verifAuditConfigDictMapper.updateVerifAuditConfigDict(verifAuditConfigDict);
    }

    /**
     * 批量删除质控校验基础数据配置
     *
     * @param verifAuditConfigDictIds 需要删除的质控校验基础数据配置主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditConfigDictByVerifAuditConfigDictIds(String verifAuditConfigDictIds) {
        return verifAuditConfigDictMapper.deleteVerifAuditConfigDictByVerifAuditConfigDictIds(Convert.toStrArray(verifAuditConfigDictIds));
    }

    /**
     * 删除质控校验基础数据配置信息
     *
     * @param verifAuditConfigDictId 质控校验基础数据配置主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditConfigDictByVerifAuditConfigDictId(Long verifAuditConfigDictId) {
        return verifAuditConfigDictMapper.deleteVerifAuditConfigDictByVerifAuditConfigDictId(verifAuditConfigDictId);
    }

    @Override
    public List<VerifAuditConfigDict> selectVerifAuditConfigDictListByRangeCodes(List<String> rangeCodes) {
        return verifAuditConfigDictMapper.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
    }
}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditDetailExt;
import com.org.dsmms.busi.homepage.mapper.VerifAuditDetailExtMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditDetailExtService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审核规则名称补充明细Service业务层处理
 *
 * @author Captain
 * @date 2023-06-08
 */
@Service
public class VerifAuditDetailExtServiceImpl implements IVerifAuditDetailExtService {
    @Autowired
    private VerifAuditDetailExtMapper verifAuditDetailExtMapper;

    /**
     * 查询审核规则名称补充明细
     *
     * @param verifAuditDetailExtId 审核规则名称补充明细主键
     * @return 审核规则名称补充明细
     */
    @Override
    public VerifAuditDetailExt selectVerifAuditDetailExtByVerifAuditDetailExtId(Long verifAuditDetailExtId) {
        return verifAuditDetailExtMapper.selectVerifAuditDetailExtByVerifAuditDetailExtId(verifAuditDetailExtId);
    }

    /**
     * 查询审核规则名称补充明细列表
     *
     * @param verifAuditDetailExt 审核规则名称补充明细
     * @return 审核规则名称补充明细
     */
    @Override
    public List<VerifAuditDetailExt> selectVerifAuditDetailExtList(VerifAuditDetailExt verifAuditDetailExt) {
        return verifAuditDetailExtMapper.selectVerifAuditDetailExtList(verifAuditDetailExt);
    }

    /**
     * 新增审核规则名称补充明细
     *
     * @param verifAuditDetailExt 审核规则名称补充明细
     * @return 结果
     */
    @Override
    public int insertVerifAuditDetailExt(VerifAuditDetailExt verifAuditDetailExt) {
        return verifAuditDetailExtMapper.insertVerifAuditDetailExt(verifAuditDetailExt);
    }

    /**
     * 修改审核规则名称补充明细
     *
     * @param verifAuditDetailExt 审核规则名称补充明细
     * @return 结果
     */
    @Override
    public int updateVerifAuditDetailExt(VerifAuditDetailExt verifAuditDetailExt) {
        return verifAuditDetailExtMapper.updateVerifAuditDetailExt(verifAuditDetailExt);
    }

    /**
     * 批量删除审核规则名称补充明细
     *
     * @param verifAuditDetailExtIds 需要删除的审核规则名称补充明细主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditDetailExtByVerifAuditDetailExtIds(String verifAuditDetailExtIds) {
        return verifAuditDetailExtMapper.deleteVerifAuditDetailExtByVerifAuditDetailExtIds(Convert.toStrArray(verifAuditDetailExtIds));
    }

    /**
     * 删除审核规则名称补充明细信息
     *
     * @param verifAuditDetailExtId 审核规则名称补充明细主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditDetailExtByVerifAuditDetailExtId(Long verifAuditDetailExtId) {
        return verifAuditDetailExtMapper.deleteVerifAuditDetailExtByVerifAuditDetailExtId(verifAuditDetailExtId);
    }
}

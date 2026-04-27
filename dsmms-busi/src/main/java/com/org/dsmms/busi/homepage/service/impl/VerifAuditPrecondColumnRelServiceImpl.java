package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditPrecondColumnRel;
import com.org.dsmms.busi.homepage.mapper.VerifAuditPrecondColumnRelMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditPrecondColumnRelService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审核用数据校验项目前置条件关联关系Service业务层处理
 *
 * @author Captain
 * @date 2023-06-10
 */
@Service
public class VerifAuditPrecondColumnRelServiceImpl implements IVerifAuditPrecondColumnRelService {
    @Autowired
    private VerifAuditPrecondColumnRelMapper verifAuditPrecondColumnRelMapper;

    /**
     * 查询审核用数据校验项目前置条件关联关系
     *
     * @param verifAuditPrecondColumnRelId 审核用数据校验项目前置条件关联关系主键
     * @return 审核用数据校验项目前置条件关联关系
     */
    @Override
    public VerifAuditPrecondColumnRel selectVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelId(Long verifAuditPrecondColumnRelId) {
        return verifAuditPrecondColumnRelMapper.selectVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelId(verifAuditPrecondColumnRelId);
    }

    /**
     * 查询审核用数据校验项目前置条件关联关系列表
     *
     * @param verifAuditPrecondColumnRel 审核用数据校验项目前置条件关联关系
     * @return 审核用数据校验项目前置条件关联关系
     */
    @Override
    public List<VerifAuditPrecondColumnRel> selectVerifAuditPrecondColumnRelList(VerifAuditPrecondColumnRel verifAuditPrecondColumnRel) {
        return verifAuditPrecondColumnRelMapper.selectVerifAuditPrecondColumnRelList(verifAuditPrecondColumnRel);
    }

    /**
     * 新增审核用数据校验项目前置条件关联关系
     *
     * @param verifAuditPrecondColumnRel 审核用数据校验项目前置条件关联关系
     * @return 结果
     */
    @Override
    public int insertVerifAuditPrecondColumnRel(VerifAuditPrecondColumnRel verifAuditPrecondColumnRel) {
        return verifAuditPrecondColumnRelMapper.insertVerifAuditPrecondColumnRel(verifAuditPrecondColumnRel);
    }

    /**
     * 修改审核用数据校验项目前置条件关联关系
     *
     * @param verifAuditPrecondColumnRel 审核用数据校验项目前置条件关联关系
     * @return 结果
     */
    @Override
    public int updateVerifAuditPrecondColumnRel(VerifAuditPrecondColumnRel verifAuditPrecondColumnRel) {
        return verifAuditPrecondColumnRelMapper.updateVerifAuditPrecondColumnRel(verifAuditPrecondColumnRel);
    }

    /**
     * 批量删除审核用数据校验项目前置条件关联关系
     *
     * @param verifAuditPrecondColumnRelIds 需要删除的审核用数据校验项目前置条件关联关系主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelIds(String verifAuditPrecondColumnRelIds) {
        return verifAuditPrecondColumnRelMapper.deleteVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelIds(Convert.toStrArray(verifAuditPrecondColumnRelIds));
    }

    /**
     * 删除审核用数据校验项目前置条件关联关系信息
     *
     * @param verifAuditPrecondColumnRelId 审核用数据校验项目前置条件关联关系主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelId(Long verifAuditPrecondColumnRelId) {
        return verifAuditPrecondColumnRelMapper.deleteVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelId(verifAuditPrecondColumnRelId);
    }
}

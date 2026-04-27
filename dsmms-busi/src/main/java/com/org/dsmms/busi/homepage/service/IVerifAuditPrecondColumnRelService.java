package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifAuditPrecondColumnRel;

import java.util.List;

/**
 * 审核用数据校验项目前置条件关联关系Service接口
 *
 * @author Captain
 * @date 2023-06-10
 */
public interface IVerifAuditPrecondColumnRelService {
    /**
     * 查询审核用数据校验项目前置条件关联关系
     *
     * @param verifAuditPrecondColumnRelId 审核用数据校验项目前置条件关联关系主键
     * @return 审核用数据校验项目前置条件关联关系
     */
    public VerifAuditPrecondColumnRel selectVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelId(Long verifAuditPrecondColumnRelId);

    /**
     * 查询审核用数据校验项目前置条件关联关系列表
     *
     * @param verifAuditPrecondColumnRel 审核用数据校验项目前置条件关联关系
     * @return 审核用数据校验项目前置条件关联关系集合
     */
    public List<VerifAuditPrecondColumnRel> selectVerifAuditPrecondColumnRelList(VerifAuditPrecondColumnRel verifAuditPrecondColumnRel);

    /**
     * 新增审核用数据校验项目前置条件关联关系
     *
     * @param verifAuditPrecondColumnRel 审核用数据校验项目前置条件关联关系
     * @return 结果
     */
    public int insertVerifAuditPrecondColumnRel(VerifAuditPrecondColumnRel verifAuditPrecondColumnRel);

    /**
     * 修改审核用数据校验项目前置条件关联关系
     *
     * @param verifAuditPrecondColumnRel 审核用数据校验项目前置条件关联关系
     * @return 结果
     */
    public int updateVerifAuditPrecondColumnRel(VerifAuditPrecondColumnRel verifAuditPrecondColumnRel);

    /**
     * 批量删除审核用数据校验项目前置条件关联关系
     *
     * @param verifAuditPrecondColumnRelIds 需要删除的审核用数据校验项目前置条件关联关系主键集合
     * @return 结果
     */
    public int deleteVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelIds(String verifAuditPrecondColumnRelIds);

    /**
     * 删除审核用数据校验项目前置条件关联关系信息
     *
     * @param verifAuditPrecondColumnRelId 审核用数据校验项目前置条件关联关系主键
     * @return 结果
     */
    public int deleteVerifAuditPrecondColumnRelByVerifAuditPrecondColumnRelId(Long verifAuditPrecondColumnRelId);
}

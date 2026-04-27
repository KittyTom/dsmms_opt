package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifAuditColumnRel;

import java.util.List;

/**
 * 审核用数据校验项目关联关系Service接口
 *
 * @author Captain
 * @date 2023-06-10
 */
public interface IVerifAuditColumnRelService {
    /**
     * 查询审核用数据校验项目关联关系
     *
     * @param verifAuditColumnRelId 审核用数据校验项目关联关系主键
     * @return 审核用数据校验项目关联关系
     */
    public VerifAuditColumnRel selectVerifAuditColumnRelByVerifAuditColumnRelId(Long verifAuditColumnRelId);

    /**
     * 查询审核用数据校验项目关联关系列表
     *
     * @param verifAuditColumnRel 审核用数据校验项目关联关系
     * @return 审核用数据校验项目关联关系集合
     */
    public List<VerifAuditColumnRel> selectVerifAuditColumnRelList(VerifAuditColumnRel verifAuditColumnRel);

    /**
     * 新增审核用数据校验项目关联关系
     *
     * @param verifAuditColumnRel 审核用数据校验项目关联关系
     * @return 结果
     */
    public int insertVerifAuditColumnRel(VerifAuditColumnRel verifAuditColumnRel);

    /**
     * 修改审核用数据校验项目关联关系
     *
     * @param verifAuditColumnRel 审核用数据校验项目关联关系
     * @return 结果
     */
    public int updateVerifAuditColumnRel(VerifAuditColumnRel verifAuditColumnRel);

    /**
     * 批量删除审核用数据校验项目关联关系
     *
     * @param verifAuditColumnRelIds 需要删除的审核用数据校验项目关联关系主键集合
     * @return 结果
     */
    public int deleteVerifAuditColumnRelByVerifAuditColumnRelIds(String verifAuditColumnRelIds);

    /**
     * 删除审核用数据校验项目关联关系信息
     *
     * @param verifAuditColumnRelId 审核用数据校验项目关联关系主键
     * @return 结果
     */
    public int deleteVerifAuditColumnRelByVerifAuditColumnRelId(Long verifAuditColumnRelId);
}

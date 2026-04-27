package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifAuditDetailExt;

import java.util.List;

/**
 * 审核规则名称补充明细Mapper接口
 *
 * @author Captain
 * @date 2023-06-08
 */
public interface VerifAuditDetailExtMapper {
    /**
     * 查询审核规则名称补充明细
     *
     * @param verifAuditDetailExtId 审核规则名称补充明细主键
     * @return 审核规则名称补充明细
     */
    public VerifAuditDetailExt selectVerifAuditDetailExtByVerifAuditDetailExtId(Long verifAuditDetailExtId);

    /**
     * 查询审核规则名称补充明细列表
     *
     * @param verifAuditDetailExt 审核规则名称补充明细
     * @return 审核规则名称补充明细集合
     */
    public List<VerifAuditDetailExt> selectVerifAuditDetailExtList(VerifAuditDetailExt verifAuditDetailExt);

    /**
     * 新增审核规则名称补充明细
     *
     * @param verifAuditDetailExt 审核规则名称补充明细
     * @return 结果
     */
    public int insertVerifAuditDetailExt(VerifAuditDetailExt verifAuditDetailExt);

    /**
     * 修改审核规则名称补充明细
     *
     * @param verifAuditDetailExt 审核规则名称补充明细
     * @return 结果
     */
    public int updateVerifAuditDetailExt(VerifAuditDetailExt verifAuditDetailExt);

    /**
     * 删除审核规则名称补充明细
     *
     * @param verifAuditDetailExtId 审核规则名称补充明细主键
     * @return 结果
     */
    public int deleteVerifAuditDetailExtByVerifAuditDetailExtId(Long verifAuditDetailExtId);

    /**
     * 批量删除审核规则名称补充明细
     *
     * @param verifAuditDetailExtIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifAuditDetailExtByVerifAuditDetailExtIds(String[] verifAuditDetailExtIds);
}

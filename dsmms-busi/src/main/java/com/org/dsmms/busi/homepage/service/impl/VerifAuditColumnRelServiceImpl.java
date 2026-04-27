package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditColumnRel;
import com.org.dsmms.busi.homepage.mapper.VerifAuditColumnRelMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditColumnRelService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审核用数据校验项目关联关系Service业务层处理
 *
 * @author Captain
 * @date 2023-06-10
 */
@Service
public class VerifAuditColumnRelServiceImpl implements IVerifAuditColumnRelService {
    @Autowired
    private VerifAuditColumnRelMapper verifAuditColumnRelMapper;

    /**
     * 查询审核用数据校验项目关联关系
     *
     * @param verifAuditColumnRelId 审核用数据校验项目关联关系主键
     * @return 审核用数据校验项目关联关系
     */
    @Override
    public VerifAuditColumnRel selectVerifAuditColumnRelByVerifAuditColumnRelId(Long verifAuditColumnRelId) {
        return verifAuditColumnRelMapper.selectVerifAuditColumnRelByVerifAuditColumnRelId(verifAuditColumnRelId);
    }

    /**
     * 查询审核用数据校验项目关联关系列表
     *
     * @param verifAuditColumnRel 审核用数据校验项目关联关系
     * @return 审核用数据校验项目关联关系
     */
    @Override
    public List<VerifAuditColumnRel> selectVerifAuditColumnRelList(VerifAuditColumnRel verifAuditColumnRel) {
        return verifAuditColumnRelMapper.selectVerifAuditColumnRelList(verifAuditColumnRel);
    }

    /**
     * 新增审核用数据校验项目关联关系
     *
     * @param verifAuditColumnRel 审核用数据校验项目关联关系
     * @return 结果
     */
    @Override
    public int insertVerifAuditColumnRel(VerifAuditColumnRel verifAuditColumnRel) {
        return verifAuditColumnRelMapper.insertVerifAuditColumnRel(verifAuditColumnRel);
    }

    /**
     * 修改审核用数据校验项目关联关系
     *
     * @param verifAuditColumnRel 审核用数据校验项目关联关系
     * @return 结果
     */
    @Override
    public int updateVerifAuditColumnRel(VerifAuditColumnRel verifAuditColumnRel) {
        return verifAuditColumnRelMapper.updateVerifAuditColumnRel(verifAuditColumnRel);
    }

    /**
     * 批量删除审核用数据校验项目关联关系
     *
     * @param verifAuditColumnRelIds 需要删除的审核用数据校验项目关联关系主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditColumnRelByVerifAuditColumnRelIds(String verifAuditColumnRelIds) {
        return verifAuditColumnRelMapper.deleteVerifAuditColumnRelByVerifAuditColumnRelIds(Convert.toStrArray(verifAuditColumnRelIds));
    }

    /**
     * 删除审核用数据校验项目关联关系信息
     *
     * @param verifAuditColumnRelId 审核用数据校验项目关联关系主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditColumnRelByVerifAuditColumnRelId(Long verifAuditColumnRelId) {
        return verifAuditColumnRelMapper.deleteVerifAuditColumnRelByVerifAuditColumnRelId(verifAuditColumnRelId);
    }
}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditDetailExtHis;
import com.org.dsmms.busi.homepage.mapper.VerifAuditDetailExtHisMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditDetailExtHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审核规则名称补充明细历史Service业务层处理
 *
 * @author Captain
 * @date 2023-06-08
 */
@Service
public class VerifAuditDetailExtHisServiceImpl implements IVerifAuditDetailExtHisService {
    @Autowired
    private VerifAuditDetailExtHisMapper verifAuditDetailExtHisMapper;

    /**
     * 查询审核规则名称补充明细历史
     *
     * @param verifAuditDetailExtHisId 审核规则名称补充明细历史主键
     * @return 审核规则名称补充明细历史
     */
    @Override
    public VerifAuditDetailExtHis selectVerifAuditDetailExtHisByVerifAuditDetailExtHisId(Long verifAuditDetailExtHisId) {
        return verifAuditDetailExtHisMapper.selectVerifAuditDetailExtHisByVerifAuditDetailExtHisId(verifAuditDetailExtHisId);
    }

    /**
     * 查询审核规则名称补充明细历史列表
     *
     * @param verifAuditDetailExtHis 审核规则名称补充明细历史
     * @return 审核规则名称补充明细历史
     */
    @Override
    public List<VerifAuditDetailExtHis> selectVerifAuditDetailExtHisList(VerifAuditDetailExtHis verifAuditDetailExtHis) {
        return verifAuditDetailExtHisMapper.selectVerifAuditDetailExtHisList(verifAuditDetailExtHis);
    }

    /**
     * 新增审核规则名称补充明细历史
     *
     * @param verifAuditDetailExtHis 审核规则名称补充明细历史
     * @return 结果
     */
    @Override
    public int insertVerifAuditDetailExtHis(VerifAuditDetailExtHis verifAuditDetailExtHis) {
        return verifAuditDetailExtHisMapper.insertVerifAuditDetailExtHis(verifAuditDetailExtHis);
    }

    /**
     * 修改审核规则名称补充明细历史
     *
     * @param verifAuditDetailExtHis 审核规则名称补充明细历史
     * @return 结果
     */
    @Override
    public int updateVerifAuditDetailExtHis(VerifAuditDetailExtHis verifAuditDetailExtHis) {
        return verifAuditDetailExtHisMapper.updateVerifAuditDetailExtHis(verifAuditDetailExtHis);
    }

    /**
     * 批量删除审核规则名称补充明细历史
     *
     * @param verifAuditDetailExtHisIds 需要删除的审核规则名称补充明细历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditDetailExtHisByVerifAuditDetailExtHisIds(String verifAuditDetailExtHisIds) {
        return verifAuditDetailExtHisMapper.deleteVerifAuditDetailExtHisByVerifAuditDetailExtHisIds(Convert.toStrArray(verifAuditDetailExtHisIds));
    }

    /**
     * 删除审核规则名称补充明细历史信息
     *
     * @param verifAuditDetailExtHisId 审核规则名称补充明细历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditDetailExtHisByVerifAuditDetailExtHisId(Long verifAuditDetailExtHisId) {
        return verifAuditDetailExtHisMapper.deleteVerifAuditDetailExtHisByVerifAuditDetailExtHisId(verifAuditDetailExtHisId);
    }
}

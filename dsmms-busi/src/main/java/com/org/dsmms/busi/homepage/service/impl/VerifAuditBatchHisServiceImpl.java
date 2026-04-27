package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatchHis;
import com.org.dsmms.busi.homepage.mapper.VerifAuditBatchHisMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditBatchHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据编码校验结果历史Service业务层处理
 *
 * @author Captain
 * @date 2023-06-08
 */
@Service
public class VerifAuditBatchHisServiceImpl implements IVerifAuditBatchHisService {
    @Autowired
    private VerifAuditBatchHisMapper verifAuditBatchHisMapper;

    /**
     * 查询数据编码校验结果历史
     *
     * @param verifAuditBatchHisId 数据编码校验结果历史主键
     * @return 数据编码校验结果历史
     */
    @Override
    public VerifAuditBatchHis selectVerifAuditBatchHisByVerifAuditBatchHisId(Long verifAuditBatchHisId) {
        return verifAuditBatchHisMapper.selectVerifAuditBatchHisByVerifAuditBatchHisId(verifAuditBatchHisId);
    }

    /**
     * 查询数据编码校验结果历史列表
     *
     * @param verifAuditBatchHis 数据编码校验结果历史
     * @return 数据编码校验结果历史
     */
    @Override
    public List<VerifAuditBatchHis> selectVerifAuditBatchHisList(VerifAuditBatchHis verifAuditBatchHis) {
        return verifAuditBatchHisMapper.selectVerifAuditBatchHisList(verifAuditBatchHis);
    }

    /**
     * 新增数据编码校验结果历史
     *
     * @param verifAuditBatchHis 数据编码校验结果历史
     * @return 结果
     */
    @Override
    public int insertVerifAuditBatchHis(VerifAuditBatchHis verifAuditBatchHis) {
        return verifAuditBatchHisMapper.insertVerifAuditBatchHis(verifAuditBatchHis);
    }

    /**
     * 修改数据编码校验结果历史
     *
     * @param verifAuditBatchHis 数据编码校验结果历史
     * @return 结果
     */
    @Override
    public int updateVerifAuditBatchHis(VerifAuditBatchHis verifAuditBatchHis) {
        return verifAuditBatchHisMapper.updateVerifAuditBatchHis(verifAuditBatchHis);
    }

    /**
     * 批量删除数据编码校验结果历史
     *
     * @param verifAuditBatchHisIds 需要删除的数据编码校验结果历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditBatchHisByVerifAuditBatchHisIds(String verifAuditBatchHisIds) {
        return verifAuditBatchHisMapper.deleteVerifAuditBatchHisByVerifAuditBatchHisIds(Convert.toStrArray(verifAuditBatchHisIds));
    }

    /**
     * 删除数据编码校验结果历史信息
     *
     * @param verifAuditBatchHisId 数据编码校验结果历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditBatchHisByVerifAuditBatchHisId(Long verifAuditBatchHisId) {
        return verifAuditBatchHisMapper.deleteVerifAuditBatchHisByVerifAuditBatchHisId(verifAuditBatchHisId);
    }
}

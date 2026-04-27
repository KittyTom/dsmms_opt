package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatchDetailHis;
import com.org.dsmms.busi.homepage.mapper.VerifAuditBatchDetailHisMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditBatchDetailHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据编码校验结果明细历史Service业务层处理
 *
 * @author Captain
 * @date 2023-06-08
 */
@Service
public class VerifAuditBatchDetailHisServiceImpl implements IVerifAuditBatchDetailHisService {
    @Autowired
    private VerifAuditBatchDetailHisMapper verifAuditBatchDetailHisMapper;

    /**
     * 查询数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHisId 数据编码校验结果明细历史主键
     * @return 数据编码校验结果明细历史
     */
    @Override
    public VerifAuditBatchDetailHis selectVerifAuditBatchDetailHisByVerifAuditBatchDetailHisId(Long verifAuditBatchDetailHisId) {
        return verifAuditBatchDetailHisMapper.selectVerifAuditBatchDetailHisByVerifAuditBatchDetailHisId(verifAuditBatchDetailHisId);
    }

    /**
     * 查询数据编码校验结果明细历史列表
     *
     * @param verifAuditBatchDetailHis 数据编码校验结果明细历史
     * @return 数据编码校验结果明细历史
     */
    @Override
    public List<VerifAuditBatchDetailHis> selectVerifAuditBatchDetailHisList(VerifAuditBatchDetailHis verifAuditBatchDetailHis) {
        return verifAuditBatchDetailHisMapper.selectVerifAuditBatchDetailHisList(verifAuditBatchDetailHis);
    }

    /**
     * 新增数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHis 数据编码校验结果明细历史
     * @return 结果
     */
    @Override
    public int insertVerifAuditBatchDetailHis(VerifAuditBatchDetailHis verifAuditBatchDetailHis) {
        return verifAuditBatchDetailHisMapper.insertVerifAuditBatchDetailHis(verifAuditBatchDetailHis);
    }

    /**
     * 修改数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHis 数据编码校验结果明细历史
     * @return 结果
     */
    @Override
    public int updateVerifAuditBatchDetailHis(VerifAuditBatchDetailHis verifAuditBatchDetailHis) {
        return verifAuditBatchDetailHisMapper.updateVerifAuditBatchDetailHis(verifAuditBatchDetailHis);
    }

    /**
     * 批量删除数据编码校验结果明细历史
     *
     * @param verifAuditBatchDetailHisIds 需要删除的数据编码校验结果明细历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditBatchDetailHisByVerifAuditBatchDetailHisIds(String verifAuditBatchDetailHisIds) {
        return verifAuditBatchDetailHisMapper.deleteVerifAuditBatchDetailHisByVerifAuditBatchDetailHisIds(Convert.toStrArray(verifAuditBatchDetailHisIds));
    }

    /**
     * 删除数据编码校验结果明细历史信息
     *
     * @param verifAuditBatchDetailHisId 数据编码校验结果明细历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditBatchDetailHisByVerifAuditBatchDetailHisId(Long verifAuditBatchDetailHisId) {
        return verifAuditBatchDetailHisMapper.deleteVerifAuditBatchDetailHisByVerifAuditBatchDetailHisId(verifAuditBatchDetailHisId);
    }
}

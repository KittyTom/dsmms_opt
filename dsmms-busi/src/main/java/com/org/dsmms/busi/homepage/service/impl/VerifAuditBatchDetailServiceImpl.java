package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatchDetail;
import com.org.dsmms.busi.homepage.mapper.VerifAuditBatchDetailMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditBatchDetailService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据编码校验结果明细Service业务层处理
 *
 * @author Captain
 * @date 2023-06-08
 */
@Service
public class VerifAuditBatchDetailServiceImpl implements IVerifAuditBatchDetailService {
    @Autowired
    private VerifAuditBatchDetailMapper verifAuditBatchDetailMapper;

    /**
     * 查询数据编码校验结果明细
     *
     * @param verifAuditBatchDetailId 数据编码校验结果明细主键
     * @return 数据编码校验结果明细
     */
    @Override
    public VerifAuditBatchDetail selectVerifAuditBatchDetailByVerifAuditBatchDetailId(Long verifAuditBatchDetailId) {
        return verifAuditBatchDetailMapper.selectVerifAuditBatchDetailByVerifAuditBatchDetailId(verifAuditBatchDetailId);
    }

    /**
     * 查询数据编码校验结果明细列表
     *
     * @param verifAuditBatchDetail 数据编码校验结果明细
     * @return 数据编码校验结果明细
     */
    @Override
    public List<VerifAuditBatchDetail> selectVerifAuditBatchDetailList(VerifAuditBatchDetail verifAuditBatchDetail) {
        return verifAuditBatchDetailMapper.selectVerifAuditBatchDetailList(verifAuditBatchDetail);
    }

    /**
     * 新增数据编码校验结果明细
     *
     * @param verifAuditBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    @Override
    public int insertVerifAuditBatchDetail(VerifAuditBatchDetail verifAuditBatchDetail) {
        return verifAuditBatchDetailMapper.insertVerifAuditBatchDetail(verifAuditBatchDetail);
    }

    /**
     * 修改数据编码校验结果明细
     *
     * @param verifAuditBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    @Override
    public int updateVerifAuditBatchDetail(VerifAuditBatchDetail verifAuditBatchDetail) {
        return verifAuditBatchDetailMapper.updateVerifAuditBatchDetail(verifAuditBatchDetail);
    }

    /**
     * 批量删除数据编码校验结果明细
     *
     * @param verifAuditBatchDetailIds 需要删除的数据编码校验结果明细主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditBatchDetailByVerifAuditBatchDetailIds(String verifAuditBatchDetailIds) {
        return verifAuditBatchDetailMapper.deleteVerifAuditBatchDetailByVerifAuditBatchDetailIds(Convert.toStrArray(verifAuditBatchDetailIds));
    }

    /**
     * 删除数据编码校验结果明细信息
     *
     * @param verifAuditBatchDetailId 数据编码校验结果明细主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditBatchDetailByVerifAuditBatchDetailId(Long verifAuditBatchDetailId) {
        return verifAuditBatchDetailMapper.deleteVerifAuditBatchDetailByVerifAuditBatchDetailId(verifAuditBatchDetailId);
    }
}

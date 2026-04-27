package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatch;
import com.org.dsmms.busi.homepage.mapper.VerifCodeBatchMapper;
import com.org.dsmms.busi.homepage.service.IVerifCodeBatchService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据编码校验结果Service业务层处理
 *
 * @author Captain
 * @date 2023-04-10
 */
@Service
public class VerifCodeBatchServiceImpl implements IVerifCodeBatchService {
    @Autowired
    private VerifCodeBatchMapper verifCodeBatchMapper;

    /**
     * 查询数据编码校验结果
     *
     * @param verifCodeBatchId 数据编码校验结果主键
     * @return 数据编码校验结果
     */
    @Override
    public VerifCodeBatch selectVerifCodeBatchByVerifCodeBatchId(Long verifCodeBatchId) {
        return verifCodeBatchMapper.selectVerifCodeBatchByVerifCodeBatchId(verifCodeBatchId);
    }

    /**
     * 查询数据编码校验结果列表
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 数据编码校验结果
     */
    @Override
    public List<VerifCodeBatch> selectVerifCodeBatchList(VerifCodeBatch verifCodeBatch) {
        return verifCodeBatchMapper.selectVerifCodeBatchList(verifCodeBatch);
    }

    /**
     * 新增数据编码校验结果
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 结果
     */
    @Override
    public int insertVerifCodeBatch(VerifCodeBatch verifCodeBatch) {
        return verifCodeBatchMapper.insertVerifCodeBatch(verifCodeBatch);
    }

    /**
     * 修改数据编码校验结果
     *
     * @param verifCodeBatch 数据编码校验结果
     * @return 结果
     */
    @Override
    public int updateVerifCodeBatch(VerifCodeBatch verifCodeBatch) {
        return verifCodeBatchMapper.updateVerifCodeBatch(verifCodeBatch);
    }

    /**
     * 批量删除数据编码校验结果
     *
     * @param verifCodeBatchIds 需要删除的数据编码校验结果主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeBatchByVerifCodeBatchIds(String verifCodeBatchIds) {
        return verifCodeBatchMapper.deleteVerifCodeBatchByVerifCodeBatchIds(Convert.toStrArray(verifCodeBatchIds));
    }

    /**
     * 删除数据编码校验结果信息
     *
     * @param verifCodeBatchId 数据编码校验结果主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeBatchByVerifCodeBatchId(Long verifCodeBatchId) {
        return verifCodeBatchMapper.deleteVerifCodeBatchByVerifCodeBatchId(verifCodeBatchId);
    }
}

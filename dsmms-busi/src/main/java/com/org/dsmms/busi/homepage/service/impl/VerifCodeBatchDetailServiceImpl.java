package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatchDetail;
import com.org.dsmms.busi.homepage.mapper.VerifCodeBatchDetailMapper;
import com.org.dsmms.busi.homepage.service.IVerifCodeBatchDetailService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据编码校验结果明细Service业务层处理
 *
 * @author Captain
 * @date 2023-04-10
 */
@Service
public class VerifCodeBatchDetailServiceImpl implements IVerifCodeBatchDetailService {
    @Autowired
    private VerifCodeBatchDetailMapper verifCodeBatchDetailMapper;

    /**
     * 查询数据编码校验结果明细
     *
     * @param verifCodeBatchDetailId 数据编码校验结果明细主键
     * @return 数据编码校验结果明细
     */
    @Override
    public VerifCodeBatchDetail selectVerifCodeBatchDetailByVerifCodeBatchDetailId(Long verifCodeBatchDetailId) {
        return verifCodeBatchDetailMapper.selectVerifCodeBatchDetailByVerifCodeBatchDetailId(verifCodeBatchDetailId);
    }

    /**
     * 查询数据编码校验结果明细列表
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 数据编码校验结果明细
     */
    @Override
    public List<VerifCodeBatchDetail> selectVerifCodeBatchDetailList(VerifCodeBatchDetail verifCodeBatchDetail) {
        return verifCodeBatchDetailMapper.selectVerifCodeBatchDetailList(verifCodeBatchDetail);
    }

    /**
     * 新增数据编码校验结果明细
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    @Override
    public int insertVerifCodeBatchDetail(VerifCodeBatchDetail verifCodeBatchDetail) {
        return verifCodeBatchDetailMapper.insertVerifCodeBatchDetail(verifCodeBatchDetail);
    }

    /**
     * 修改数据编码校验结果明细
     *
     * @param verifCodeBatchDetail 数据编码校验结果明细
     * @return 结果
     */
    @Override
    public int updateVerifCodeBatchDetail(VerifCodeBatchDetail verifCodeBatchDetail) {
        return verifCodeBatchDetailMapper.updateVerifCodeBatchDetail(verifCodeBatchDetail);
    }

    /**
     * 批量删除数据编码校验结果明细
     *
     * @param verifCodeBatchDetailIds 需要删除的数据编码校验结果明细主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeBatchDetailByVerifCodeBatchDetailIds(String verifCodeBatchDetailIds) {
        return verifCodeBatchDetailMapper.deleteVerifCodeBatchDetailByVerifCodeBatchDetailIds(Convert.toStrArray(verifCodeBatchDetailIds));
    }

    /**
     * 删除数据编码校验结果明细信息
     *
     * @param verifCodeBatchDetailId 数据编码校验结果明细主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeBatchDetailByVerifCodeBatchDetailId(Long verifCodeBatchDetailId) {
        return verifCodeBatchDetailMapper.deleteVerifCodeBatchDetailByVerifCodeBatchDetailId(verifCodeBatchDetailId);
    }
}

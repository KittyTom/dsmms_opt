package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatchDetailHis;
import com.org.dsmms.busi.homepage.mapper.VerifCodeBatchDetailHisMapper;
import com.org.dsmms.busi.homepage.service.IVerifCodeBatchDetailHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据编码校验结果明细历史Service业务层处理
 *
 * @author Captain
 * @date 2023-04-10
 */
@Service
public class VerifCodeBatchDetailHisServiceImpl implements IVerifCodeBatchDetailHisService {
    @Autowired
    private VerifCodeBatchDetailHisMapper verifCodeBatchDetailHisMapper;

    /**
     * 查询数据编码校验结果明细历史
     *
     * @param verifCodeBatchDetailHisId 数据编码校验结果明细历史主键
     * @return 数据编码校验结果明细历史
     */
    @Override
    public VerifCodeBatchDetailHis selectVerifCodeBatchDetailHisByVerifCodeBatchDetailHisId(Long verifCodeBatchDetailHisId) {
        return verifCodeBatchDetailHisMapper.selectVerifCodeBatchDetailHisByVerifCodeBatchDetailHisId(verifCodeBatchDetailHisId);
    }

    /**
     * 查询数据编码校验结果明细历史列表
     *
     * @param verifCodeBatchDetailHis 数据编码校验结果明细历史
     * @return 数据编码校验结果明细历史
     */
    @Override
    public List<VerifCodeBatchDetailHis> selectVerifCodeBatchDetailHisList(VerifCodeBatchDetailHis verifCodeBatchDetailHis) {
        return verifCodeBatchDetailHisMapper.selectVerifCodeBatchDetailHisList(verifCodeBatchDetailHis);
    }

    /**
     * 新增数据编码校验结果明细历史
     *
     * @param verifCodeBatchDetailHis 数据编码校验结果明细历史
     * @return 结果
     */
    @Override
    public int insertVerifCodeBatchDetailHis(VerifCodeBatchDetailHis verifCodeBatchDetailHis) {
        return verifCodeBatchDetailHisMapper.insertVerifCodeBatchDetailHis(verifCodeBatchDetailHis);
    }

    /**
     * 修改数据编码校验结果明细历史
     *
     * @param verifCodeBatchDetailHis 数据编码校验结果明细历史
     * @return 结果
     */
    @Override
    public int updateVerifCodeBatchDetailHis(VerifCodeBatchDetailHis verifCodeBatchDetailHis) {
        return verifCodeBatchDetailHisMapper.updateVerifCodeBatchDetailHis(verifCodeBatchDetailHis);
    }

    /**
     * 批量删除数据编码校验结果明细历史
     *
     * @param verifCodeBatchDetailHisIds 需要删除的数据编码校验结果明细历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeBatchDetailHisByVerifCodeBatchDetailHisIds(String verifCodeBatchDetailHisIds) {
        return verifCodeBatchDetailHisMapper.deleteVerifCodeBatchDetailHisByVerifCodeBatchDetailHisIds(Convert.toStrArray(verifCodeBatchDetailHisIds));
    }

    /**
     * 删除数据编码校验结果明细历史信息
     *
     * @param verifCodeBatchDetailHisId 数据编码校验结果明细历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeBatchDetailHisByVerifCodeBatchDetailHisId(Long verifCodeBatchDetailHisId) {
        return verifCodeBatchDetailHisMapper.deleteVerifCodeBatchDetailHisByVerifCodeBatchDetailHisId(verifCodeBatchDetailHisId);
    }
}

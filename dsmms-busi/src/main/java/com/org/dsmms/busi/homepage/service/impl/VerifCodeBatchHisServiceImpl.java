package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifCodeBatchHis;
import com.org.dsmms.busi.homepage.mapper.VerifCodeBatchHisMapper;
import com.org.dsmms.busi.homepage.service.IVerifCodeBatchHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 数据编码校验结果历史Service业务层处理
 *
 * @author Captain
 * @date 2023-04-10
 */
@Service
public class VerifCodeBatchHisServiceImpl implements IVerifCodeBatchHisService {
    @Autowired
    private VerifCodeBatchHisMapper verifCodeBatchHisMapper;

    /**
     * 查询数据编码校验结果历史
     *
     * @param verifCodeBatchHisId 数据编码校验结果历史主键
     * @return 数据编码校验结果历史
     */
    @Override
    public VerifCodeBatchHis selectVerifCodeBatchHisByVerifCodeBatchHisId(Long verifCodeBatchHisId) {
        return verifCodeBatchHisMapper.selectVerifCodeBatchHisByVerifCodeBatchHisId(verifCodeBatchHisId);
    }

    /**
     * 查询数据编码校验结果历史列表
     *
     * @param verifCodeBatchHis 数据编码校验结果历史
     * @return 数据编码校验结果历史
     */
    @Override
    public List<VerifCodeBatchHis> selectVerifCodeBatchHisList(VerifCodeBatchHis verifCodeBatchHis) {
        return verifCodeBatchHisMapper.selectVerifCodeBatchHisList(verifCodeBatchHis);
    }

    /**
     * 新增数据编码校验结果历史
     *
     * @param verifCodeBatchHis 数据编码校验结果历史
     * @return 结果
     */
    @Override
    public int insertVerifCodeBatchHis(VerifCodeBatchHis verifCodeBatchHis) {
        return verifCodeBatchHisMapper.insertVerifCodeBatchHis(verifCodeBatchHis);
    }

    /**
     * 修改数据编码校验结果历史
     *
     * @param verifCodeBatchHis 数据编码校验结果历史
     * @return 结果
     */
    @Override
    public int updateVerifCodeBatchHis(VerifCodeBatchHis verifCodeBatchHis) {
        return verifCodeBatchHisMapper.updateVerifCodeBatchHis(verifCodeBatchHis);
    }

    /**
     * 批量删除数据编码校验结果历史
     *
     * @param verifCodeBatchHisIds 需要删除的数据编码校验结果历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeBatchHisByVerifCodeBatchHisIds(String verifCodeBatchHisIds) {
        return verifCodeBatchHisMapper.deleteVerifCodeBatchHisByVerifCodeBatchHisIds(Convert.toStrArray(verifCodeBatchHisIds));
    }

    /**
     * 删除数据编码校验结果历史信息
     *
     * @param verifCodeBatchHisId 数据编码校验结果历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifCodeBatchHisByVerifCodeBatchHisId(Long verifCodeBatchHisId) {
        return verifCodeBatchHisMapper.deleteVerifCodeBatchHisByVerifCodeBatchHisId(verifCodeBatchHisId);
    }
}

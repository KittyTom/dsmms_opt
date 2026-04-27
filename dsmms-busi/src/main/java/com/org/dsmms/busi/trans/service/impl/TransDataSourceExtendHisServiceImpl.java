package com.org.dsmms.busi.trans.service.impl;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtendHis;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendHisMapper;
import com.org.dsmms.busi.trans.service.ITransDataSourceExtendHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 导入数据预处理扩展历史Service业务层处理
 *
 * @author Captain
 * @date 2023-01-01
 */
@Service
public class TransDataSourceExtendHisServiceImpl implements ITransDataSourceExtendHisService {
    @Autowired
    private TransDataSourceExtendHisMapper transDataSourceExtendHisMapper;

    /**
     * 查询导入数据预处理扩展历史
     *
     * @param transDataSourceExtendHisId 导入数据预处理扩展历史主键
     * @return 导入数据预处理扩展历史
     */
    @Override
    public TransDataSourceExtendHis selectTransDataSourceExtendHisByTransDataSourceExtendHisId(Long transDataSourceExtendHisId) {
        return transDataSourceExtendHisMapper.selectTransDataSourceExtendHisByTransDataSourceExtendHisId(transDataSourceExtendHisId);
    }

    /**
     * 查询导入数据预处理扩展历史列表
     *
     * @param transDataSourceExtendHis 导入数据预处理扩展历史
     * @return 导入数据预处理扩展历史
     */
    @Override
    public List<TransDataSourceExtendHis> selectTransDataSourceExtendHisList(TransDataSourceExtendHis transDataSourceExtendHis) {
        return transDataSourceExtendHisMapper.selectTransDataSourceExtendHisList(transDataSourceExtendHis);
    }

    /**
     * 新增导入数据预处理扩展历史
     *
     * @param transDataSourceExtendHis 导入数据预处理扩展历史
     * @return 结果
     */
    @Override
    public int insertTransDataSourceExtendHis(TransDataSourceExtendHis transDataSourceExtendHis) {
        return transDataSourceExtendHisMapper.insertTransDataSourceExtendHis(transDataSourceExtendHis);
    }

    /**
     * 修改导入数据预处理扩展历史
     *
     * @param transDataSourceExtendHis 导入数据预处理扩展历史
     * @return 结果
     */
    @Override
    public int updateTransDataSourceExtendHis(TransDataSourceExtendHis transDataSourceExtendHis) {
        return transDataSourceExtendHisMapper.updateTransDataSourceExtendHis(transDataSourceExtendHis);
    }

    /**
     * 批量删除导入数据预处理扩展历史
     *
     * @param transDataSourceExtendHisIds 需要删除的导入数据预处理扩展历史主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendHisByTransDataSourceExtendHisIds(String transDataSourceExtendHisIds) {
        return transDataSourceExtendHisMapper.deleteTransDataSourceExtendHisByTransDataSourceExtendHisIds(Convert.toStrArray(transDataSourceExtendHisIds));
    }

    /**
     * 删除导入数据预处理扩展历史信息
     *
     * @param transDataSourceExtendHisId 导入数据预处理扩展历史主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendHisByTransDataSourceExtendHisId(Long transDataSourceExtendHisId) {
        return transDataSourceExtendHisMapper.deleteTransDataSourceExtendHisByTransDataSourceExtendHisId(transDataSourceExtendHisId);
    }
}

package com.org.dsmms.busi.trans.service.impl;

import com.org.dsmms.busi.trans.domain.TransDataSourceHis;
import com.org.dsmms.busi.trans.mapper.TransDataSourceHisMapper;
import com.org.dsmms.busi.trans.service.ITransDataSourceHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 导入数据预处理主历史Service业务层处理
 *
 * @author Captain
 * @date 2023-01-01
 */
@Service
public class TransDataSourceHisServiceImpl implements ITransDataSourceHisService {
    @Autowired
    private TransDataSourceHisMapper transDataSourceHisMapper;

    /**
     * 查询导入数据预处理主历史
     *
     * @param transDataSourceHisId 导入数据预处理主历史主键
     * @return 导入数据预处理主历史
     */
    @Override
    public TransDataSourceHis selectTransDataSourceHisByTransDataSourceHisId(Long transDataSourceHisId) {
        return transDataSourceHisMapper.selectTransDataSourceHisByTransDataSourceHisId(transDataSourceHisId);
    }

    /**
     * 查询导入数据预处理主历史列表
     *
     * @param transDataSourceHis 导入数据预处理主历史
     * @return 导入数据预处理主历史
     */
    @Override
    public List<TransDataSourceHis> selectTransDataSourceHisList(TransDataSourceHis transDataSourceHis) {
        return transDataSourceHisMapper.selectTransDataSourceHisList(transDataSourceHis);
    }

    /**
     * 新增导入数据预处理主历史
     *
     * @param transDataSourceHis 导入数据预处理主历史
     * @return 结果
     */
    @Override
    public int insertTransDataSourceHis(TransDataSourceHis transDataSourceHis) {
        return transDataSourceHisMapper.insertTransDataSourceHis(transDataSourceHis);
    }

    /**
     * 修改导入数据预处理主历史
     *
     * @param transDataSourceHis 导入数据预处理主历史
     * @return 结果
     */
    @Override
    public int updateTransDataSourceHis(TransDataSourceHis transDataSourceHis) {
        return transDataSourceHisMapper.updateTransDataSourceHis(transDataSourceHis);
    }

    /**
     * 批量删除导入数据预处理主历史
     *
     * @param transDataSourceHisIds 需要删除的导入数据预处理主历史主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceHisByTransDataSourceHisIds(String transDataSourceHisIds) {
        return transDataSourceHisMapper.deleteTransDataSourceHisByTransDataSourceHisIds(Convert.toStrArray(transDataSourceHisIds));
    }

    /**
     * 删除导入数据预处理主历史信息
     *
     * @param transDataSourceHisId 导入数据预处理主历史主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceHisByTransDataSourceHisId(Long transDataSourceHisId) {
        return transDataSourceHisMapper.deleteTransDataSourceHisByTransDataSourceHisId(transDataSourceHisId);
    }
}

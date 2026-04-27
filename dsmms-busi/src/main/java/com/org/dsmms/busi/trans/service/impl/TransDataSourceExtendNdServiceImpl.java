package com.org.dsmms.busi.trans.service.impl;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtendNd;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendNdMapper;
import com.org.dsmms.busi.trans.service.ITransDataSourceExtendNdService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 导入数据预处理扩展2Service业务层处理
 *
 * @author Captain
 * @date 2023-01-01
 */
@Service
public class TransDataSourceExtendNdServiceImpl implements ITransDataSourceExtendNdService {
    @Autowired
    private TransDataSourceExtendNdMapper transDataSourceExtendNdMapper;

    /**
     * 查询导入数据预处理扩展2
     *
     * @param transDataSourceExtendNdId 导入数据预处理扩展2主键
     * @return 导入数据预处理扩展2
     */
    @Override
    public TransDataSourceExtendNd selectTransDataSourceExtendNdByTransDataSourceExtendNdId(Long transDataSourceExtendNdId) {
        return transDataSourceExtendNdMapper.selectTransDataSourceExtendNdByTransDataSourceExtendNdId(transDataSourceExtendNdId);
    }

    /**
     * 查询导入数据预处理扩展2列表
     *
     * @param transDataSourceExtendNd 导入数据预处理扩展2
     * @return 导入数据预处理扩展2
     */
    @Override
    public List<TransDataSourceExtendNd> selectTransDataSourceExtendNdList(TransDataSourceExtendNd transDataSourceExtendNd) {
        return transDataSourceExtendNdMapper.selectTransDataSourceExtendNdList(transDataSourceExtendNd);
    }

    /**
     * 新增导入数据预处理扩展2
     *
     * @param transDataSourceExtendNd 导入数据预处理扩展2
     * @return 结果
     */
    @Override
    public int insertTransDataSourceExtendNd(TransDataSourceExtendNd transDataSourceExtendNd) {
        return transDataSourceExtendNdMapper.insertTransDataSourceExtendNd(transDataSourceExtendNd);
    }

    /**
     * 修改导入数据预处理扩展2
     *
     * @param transDataSourceExtendNd 导入数据预处理扩展2
     * @return 结果
     */
    @Override
    public int updateTransDataSourceExtendNd(TransDataSourceExtendNd transDataSourceExtendNd) {
        return transDataSourceExtendNdMapper.updateTransDataSourceExtendNd(transDataSourceExtendNd);
    }

    /**
     * 批量删除导入数据预处理扩展2
     *
     * @param transDataSourceExtendNdIds 需要删除的导入数据预处理扩展2主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendNdByTransDataSourceExtendNdIds(String transDataSourceExtendNdIds) {
        return transDataSourceExtendNdMapper.deleteTransDataSourceExtendNdByTransDataSourceExtendNdIds(Convert.toStrArray(transDataSourceExtendNdIds));
    }

    /**
     * 删除导入数据预处理扩展2信息
     *
     * @param transDataSourceExtendNdId 导入数据预处理扩展2主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendNdByTransDataSourceExtendNdId(Long transDataSourceExtendNdId) {
        return transDataSourceExtendNdMapper.deleteTransDataSourceExtendNdByTransDataSourceExtendNdId(transDataSourceExtendNdId);
    }
}

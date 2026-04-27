package com.org.dsmms.busi.trans.service.impl;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtendRd;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendRdMapper;
import com.org.dsmms.busi.trans.service.ITransDataSourceExtendRdService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 导入数据预处理扩展3Service业务层处理
 *
 * @author Captain
 * @date 2023-01-01
 */
@Service
public class TransDataSourceExtendRdServiceImpl implements ITransDataSourceExtendRdService {
    @Autowired
    private TransDataSourceExtendRdMapper transDataSourceExtendRdMapper;

    /**
     * 查询导入数据预处理扩展3
     *
     * @param transDataSourceExtendRdId 导入数据预处理扩展3主键
     * @return 导入数据预处理扩展3
     */
    @Override
    public TransDataSourceExtendRd selectTransDataSourceExtendRdByTransDataSourceExtendRdId(Long transDataSourceExtendRdId) {
        return transDataSourceExtendRdMapper.selectTransDataSourceExtendRdByTransDataSourceExtendRdId(transDataSourceExtendRdId);
    }

    /**
     * 查询导入数据预处理扩展3列表
     *
     * @param transDataSourceExtendRd 导入数据预处理扩展3
     * @return 导入数据预处理扩展3
     */
    @Override
    public List<TransDataSourceExtendRd> selectTransDataSourceExtendRdList(TransDataSourceExtendRd transDataSourceExtendRd) {
        return transDataSourceExtendRdMapper.selectTransDataSourceExtendRdList(transDataSourceExtendRd);
    }

    /**
     * 新增导入数据预处理扩展3
     *
     * @param transDataSourceExtendRd 导入数据预处理扩展3
     * @return 结果
     */
    @Override
    public int insertTransDataSourceExtendRd(TransDataSourceExtendRd transDataSourceExtendRd) {
        return transDataSourceExtendRdMapper.insertTransDataSourceExtendRd(transDataSourceExtendRd);
    }

    /**
     * 修改导入数据预处理扩展3
     *
     * @param transDataSourceExtendRd 导入数据预处理扩展3
     * @return 结果
     */
    @Override
    public int updateTransDataSourceExtendRd(TransDataSourceExtendRd transDataSourceExtendRd) {
        return transDataSourceExtendRdMapper.updateTransDataSourceExtendRd(transDataSourceExtendRd);
    }

    /**
     * 批量删除导入数据预处理扩展3
     *
     * @param transDataSourceExtendRdIds 需要删除的导入数据预处理扩展3主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendRdByTransDataSourceExtendRdIds(String transDataSourceExtendRdIds) {
        return transDataSourceExtendRdMapper.deleteTransDataSourceExtendRdByTransDataSourceExtendRdIds(Convert.toStrArray(transDataSourceExtendRdIds));
    }

    /**
     * 删除导入数据预处理扩展3信息
     *
     * @param transDataSourceExtendRdId 导入数据预处理扩展3主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendRdByTransDataSourceExtendRdId(Long transDataSourceExtendRdId) {
        return transDataSourceExtendRdMapper.deleteTransDataSourceExtendRdByTransDataSourceExtendRdId(transDataSourceExtendRdId);
    }
}

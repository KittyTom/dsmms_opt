package com.org.dsmms.busi.trans.service.impl;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtend;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendMapper;
import com.org.dsmms.busi.trans.service.ITransDataSourceExtendService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 导入数据预处理扩展0Service业务层处理
 *
 * @author Captain
 * @date 2023-01-01
 */
@Service
public class TransDataSourceExtendServiceImpl implements ITransDataSourceExtendService {
    @Autowired
    private TransDataSourceExtendMapper transDataSourceExtendMapper;

    /**
     * 查询导入数据预处理扩展0
     *
     * @param transDataSourceExtendId 导入数据预处理扩展0主键
     * @return 导入数据预处理扩展0
     */
    @Override
    public TransDataSourceExtend selectTransDataSourceExtendByTransDataSourceExtendId(Long transDataSourceExtendId) {
        return transDataSourceExtendMapper.selectTransDataSourceExtendByTransDataSourceExtendId(transDataSourceExtendId);
    }

    /**
     * 查询导入数据预处理扩展0列表
     *
     * @param transDataSourceExtend 导入数据预处理扩展0
     * @return 导入数据预处理扩展0
     */
    @Override
    public List<TransDataSourceExtend> selectTransDataSourceExtendList(TransDataSourceExtend transDataSourceExtend) {
        return transDataSourceExtendMapper.selectTransDataSourceExtendList(transDataSourceExtend);
    }

    /**
     * 新增导入数据预处理扩展0
     *
     * @param transDataSourceExtend 导入数据预处理扩展0
     * @return 结果
     */
    @Override
    public int insertTransDataSourceExtend(TransDataSourceExtend transDataSourceExtend) {
        return transDataSourceExtendMapper.insertTransDataSourceExtend(transDataSourceExtend);
    }

    /**
     * 修改导入数据预处理扩展0
     *
     * @param transDataSourceExtend 导入数据预处理扩展0
     * @return 结果
     */
    @Override
    public int updateTransDataSourceExtend(TransDataSourceExtend transDataSourceExtend) {
        return transDataSourceExtendMapper.updateTransDataSourceExtend(transDataSourceExtend);
    }

    /**
     * 批量删除导入数据预处理扩展0
     *
     * @param transDataSourceExtendIds 需要删除的导入数据预处理扩展0主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendByTransDataSourceExtendIds(String transDataSourceExtendIds) {
        return transDataSourceExtendMapper.deleteTransDataSourceExtendByTransDataSourceExtendIds(Convert.toStrArray(transDataSourceExtendIds));
    }

    /**
     * 删除导入数据预处理扩展0信息
     *
     * @param transDataSourceExtendId 导入数据预处理扩展0主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendByTransDataSourceExtendId(Long transDataSourceExtendId) {
        return transDataSourceExtendMapper.deleteTransDataSourceExtendByTransDataSourceExtendId(transDataSourceExtendId);
    }
}

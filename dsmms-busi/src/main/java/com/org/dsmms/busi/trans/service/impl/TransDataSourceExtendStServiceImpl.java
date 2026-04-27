package com.org.dsmms.busi.trans.service.impl;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtendSt;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendStMapper;
import com.org.dsmms.busi.trans.service.ITransDataSourceExtendStService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 导入数据预处理扩展1Service业务层处理
 *
 * @author Captain
 * @date 2023-01-01
 */
@Service
public class TransDataSourceExtendStServiceImpl implements ITransDataSourceExtendStService {
    @Autowired
    private TransDataSourceExtendStMapper transDataSourceExtendStMapper;

    /**
     * 查询导入数据预处理扩展1
     *
     * @param transDataSourceExtendStId 导入数据预处理扩展1主键
     * @return 导入数据预处理扩展1
     */
    @Override
    public TransDataSourceExtendSt selectTransDataSourceExtendStByTransDataSourceExtendStId(Long transDataSourceExtendStId) {
        return transDataSourceExtendStMapper.selectTransDataSourceExtendStByTransDataSourceExtendStId(transDataSourceExtendStId);
    }

    /**
     * 查询导入数据预处理扩展1列表
     *
     * @param transDataSourceExtendSt 导入数据预处理扩展1
     * @return 导入数据预处理扩展1
     */
    @Override
    public List<TransDataSourceExtendSt> selectTransDataSourceExtendStList(TransDataSourceExtendSt transDataSourceExtendSt) {
        return transDataSourceExtendStMapper.selectTransDataSourceExtendStList(transDataSourceExtendSt);
    }

    /**
     * 新增导入数据预处理扩展1
     *
     * @param transDataSourceExtendSt 导入数据预处理扩展1
     * @return 结果
     */
    @Override
    public int insertTransDataSourceExtendSt(TransDataSourceExtendSt transDataSourceExtendSt) {
        return transDataSourceExtendStMapper.insertTransDataSourceExtendSt(transDataSourceExtendSt);
    }

    /**
     * 修改导入数据预处理扩展1
     *
     * @param transDataSourceExtendSt 导入数据预处理扩展1
     * @return 结果
     */
    @Override
    public int updateTransDataSourceExtendSt(TransDataSourceExtendSt transDataSourceExtendSt) {
        return transDataSourceExtendStMapper.updateTransDataSourceExtendSt(transDataSourceExtendSt);
    }

    /**
     * 批量删除导入数据预处理扩展1
     *
     * @param transDataSourceExtendStIds 需要删除的导入数据预处理扩展1主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendStByTransDataSourceExtendStIds(String transDataSourceExtendStIds) {
        return transDataSourceExtendStMapper.deleteTransDataSourceExtendStByTransDataSourceExtendStIds(Convert.toStrArray(transDataSourceExtendStIds));
    }

    /**
     * 删除导入数据预处理扩展1信息
     *
     * @param transDataSourceExtendStId 导入数据预处理扩展1主键
     * @return 结果
     */
    @Override
    public int deleteTransDataSourceExtendStByTransDataSourceExtendStId(Long transDataSourceExtendStId) {
        return transDataSourceExtendStMapper.deleteTransDataSourceExtendStByTransDataSourceExtendStId(transDataSourceExtendStId);
    }
}

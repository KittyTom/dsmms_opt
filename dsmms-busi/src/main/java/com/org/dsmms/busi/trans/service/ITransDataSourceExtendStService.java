package com.org.dsmms.busi.trans.service;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtendSt;

import java.util.List;

/**
 * 导入数据预处理扩展1Service接口
 *
 * @author Captain
 * @date 2023-01-01
 */
public interface ITransDataSourceExtendStService {
    /**
     * 查询导入数据预处理扩展1
     *
     * @param transDataSourceExtendStId 导入数据预处理扩展1主键
     * @return 导入数据预处理扩展1
     */
    public TransDataSourceExtendSt selectTransDataSourceExtendStByTransDataSourceExtendStId(Long transDataSourceExtendStId);

    /**
     * 查询导入数据预处理扩展1列表
     *
     * @param transDataSourceExtendSt 导入数据预处理扩展1
     * @return 导入数据预处理扩展1集合
     */
    public List<TransDataSourceExtendSt> selectTransDataSourceExtendStList(TransDataSourceExtendSt transDataSourceExtendSt);

    /**
     * 新增导入数据预处理扩展1
     *
     * @param transDataSourceExtendSt 导入数据预处理扩展1
     * @return 结果
     */
    public int insertTransDataSourceExtendSt(TransDataSourceExtendSt transDataSourceExtendSt);

    /**
     * 修改导入数据预处理扩展1
     *
     * @param transDataSourceExtendSt 导入数据预处理扩展1
     * @return 结果
     */
    public int updateTransDataSourceExtendSt(TransDataSourceExtendSt transDataSourceExtendSt);

    /**
     * 批量删除导入数据预处理扩展1
     *
     * @param transDataSourceExtendStIds 需要删除的导入数据预处理扩展1主键集合
     * @return 结果
     */
    public int deleteTransDataSourceExtendStByTransDataSourceExtendStIds(String transDataSourceExtendStIds);

    /**
     * 删除导入数据预处理扩展1信息
     *
     * @param transDataSourceExtendStId 导入数据预处理扩展1主键
     * @return 结果
     */
    public int deleteTransDataSourceExtendStByTransDataSourceExtendStId(Long transDataSourceExtendStId);
}

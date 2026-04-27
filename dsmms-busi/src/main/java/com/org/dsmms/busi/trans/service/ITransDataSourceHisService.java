package com.org.dsmms.busi.trans.service;

import com.org.dsmms.busi.trans.domain.TransDataSourceHis;

import java.util.List;

/**
 * 导入数据预处理主历史Service接口
 *
 * @author Captain
 * @date 2023-01-01
 */
public interface ITransDataSourceHisService {
    /**
     * 查询导入数据预处理主历史
     *
     * @param transDataSourceHisId 导入数据预处理主历史主键
     * @return 导入数据预处理主历史
     */
    public TransDataSourceHis selectTransDataSourceHisByTransDataSourceHisId(Long transDataSourceHisId);

    /**
     * 查询导入数据预处理主历史列表
     *
     * @param transDataSourceHis 导入数据预处理主历史
     * @return 导入数据预处理主历史集合
     */
    public List<TransDataSourceHis> selectTransDataSourceHisList(TransDataSourceHis transDataSourceHis);

    /**
     * 新增导入数据预处理主历史
     *
     * @param transDataSourceHis 导入数据预处理主历史
     * @return 结果
     */
    public int insertTransDataSourceHis(TransDataSourceHis transDataSourceHis);

    /**
     * 修改导入数据预处理主历史
     *
     * @param transDataSourceHis 导入数据预处理主历史
     * @return 结果
     */
    public int updateTransDataSourceHis(TransDataSourceHis transDataSourceHis);

    /**
     * 批量删除导入数据预处理主历史
     *
     * @param transDataSourceHisIds 需要删除的导入数据预处理主历史主键集合
     * @return 结果
     */
    public int deleteTransDataSourceHisByTransDataSourceHisIds(String transDataSourceHisIds);

    /**
     * 删除导入数据预处理主历史信息
     *
     * @param transDataSourceHisId 导入数据预处理主历史主键
     * @return 结果
     */
    public int deleteTransDataSourceHisByTransDataSourceHisId(Long transDataSourceHisId);
}

package com.org.dsmms.busi.trans.service;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtendHis;

import java.util.List;

/**
 * 导入数据预处理扩展历史Service接口
 *
 * @author Captain
 * @date 2023-01-01
 */
public interface ITransDataSourceExtendHisService {
    /**
     * 查询导入数据预处理扩展历史
     *
     * @param transDataSourceExtendHisId 导入数据预处理扩展历史主键
     * @return 导入数据预处理扩展历史
     */
    public TransDataSourceExtendHis selectTransDataSourceExtendHisByTransDataSourceExtendHisId(Long transDataSourceExtendHisId);

    /**
     * 查询导入数据预处理扩展历史列表
     *
     * @param transDataSourceExtendHis 导入数据预处理扩展历史
     * @return 导入数据预处理扩展历史集合
     */
    public List<TransDataSourceExtendHis> selectTransDataSourceExtendHisList(TransDataSourceExtendHis transDataSourceExtendHis);

    /**
     * 新增导入数据预处理扩展历史
     *
     * @param transDataSourceExtendHis 导入数据预处理扩展历史
     * @return 结果
     */
    public int insertTransDataSourceExtendHis(TransDataSourceExtendHis transDataSourceExtendHis);

    /**
     * 修改导入数据预处理扩展历史
     *
     * @param transDataSourceExtendHis 导入数据预处理扩展历史
     * @return 结果
     */
    public int updateTransDataSourceExtendHis(TransDataSourceExtendHis transDataSourceExtendHis);

    /**
     * 批量删除导入数据预处理扩展历史
     *
     * @param transDataSourceExtendHisIds 需要删除的导入数据预处理扩展历史主键集合
     * @return 结果
     */
    public int deleteTransDataSourceExtendHisByTransDataSourceExtendHisIds(String transDataSourceExtendHisIds);

    /**
     * 删除导入数据预处理扩展历史信息
     *
     * @param transDataSourceExtendHisId 导入数据预处理扩展历史主键
     * @return 结果
     */
    public int deleteTransDataSourceExtendHisByTransDataSourceExtendHisId(Long transDataSourceExtendHisId);
}

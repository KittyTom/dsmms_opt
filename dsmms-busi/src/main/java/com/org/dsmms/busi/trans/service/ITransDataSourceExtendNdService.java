package com.org.dsmms.busi.trans.service;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtendNd;

import java.util.List;

/**
 * 导入数据预处理扩展2Service接口
 *
 * @author Captain
 * @date 2023-01-01
 */
public interface ITransDataSourceExtendNdService {
    /**
     * 查询导入数据预处理扩展2
     *
     * @param transDataSourceExtendNdId 导入数据预处理扩展2主键
     * @return 导入数据预处理扩展2
     */
    public TransDataSourceExtendNd selectTransDataSourceExtendNdByTransDataSourceExtendNdId(Long transDataSourceExtendNdId);

    /**
     * 查询导入数据预处理扩展2列表
     *
     * @param transDataSourceExtendNd 导入数据预处理扩展2
     * @return 导入数据预处理扩展2集合
     */
    public List<TransDataSourceExtendNd> selectTransDataSourceExtendNdList(TransDataSourceExtendNd transDataSourceExtendNd);

    /**
     * 新增导入数据预处理扩展2
     *
     * @param transDataSourceExtendNd 导入数据预处理扩展2
     * @return 结果
     */
    public int insertTransDataSourceExtendNd(TransDataSourceExtendNd transDataSourceExtendNd);

    /**
     * 修改导入数据预处理扩展2
     *
     * @param transDataSourceExtendNd 导入数据预处理扩展2
     * @return 结果
     */
    public int updateTransDataSourceExtendNd(TransDataSourceExtendNd transDataSourceExtendNd);

    /**
     * 批量删除导入数据预处理扩展2
     *
     * @param transDataSourceExtendNdIds 需要删除的导入数据预处理扩展2主键集合
     * @return 结果
     */
    public int deleteTransDataSourceExtendNdByTransDataSourceExtendNdIds(String transDataSourceExtendNdIds);

    /**
     * 删除导入数据预处理扩展2信息
     *
     * @param transDataSourceExtendNdId 导入数据预处理扩展2主键
     * @return 结果
     */
    public int deleteTransDataSourceExtendNdByTransDataSourceExtendNdId(Long transDataSourceExtendNdId);
}

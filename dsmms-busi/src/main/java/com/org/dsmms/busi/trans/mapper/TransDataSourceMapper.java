package com.org.dsmms.busi.trans.mapper;

import com.org.dsmms.busi.trans.domain.TransDataSource;

import java.util.List;

/**
 * 导入数据预处理主Mapper接口
 *
 * @author Captain
 * @date 2023-01-01
 */
public interface TransDataSourceMapper {
    /**
     * 查询导入数据预处理主
     *
     * @param transDataSourceId 导入数据预处理主主键
     * @return 导入数据预处理主
     */
    public TransDataSource selectTransDataSourceByTransDataSourceId(Long transDataSourceId);

    /**
     * 查询导入数据预处理主列表
     *
     * @param transDataSource 导入数据预处理主
     * @return 导入数据预处理主集合
     */
    public List<TransDataSource> selectTransDataSourceList(TransDataSource transDataSource);

    /**
     * 新增导入数据预处理主
     *
     * @param transDataSource 导入数据预处理主
     * @return 结果
     */
    public int insertTransDataSource(TransDataSource transDataSource);

    /**
     * 修改导入数据预处理主
     *
     * @param transDataSource 导入数据预处理主
     * @return 结果
     */
    public int updateTransDataSource(TransDataSource transDataSource);

    /**
     * 删除导入数据预处理主
     *
     * @param transDataSourceId 导入数据预处理主主键
     * @return 结果
     */
    public int deleteTransDataSourceByTransDataSourceId(Long transDataSourceId);

    /**
     * 批量删除导入数据预处理主
     *
     * @param transDataSourceIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteTransDataSourceByTransDataSourceIds(String[] transDataSourceIds);

    /**
     * 获取导入数据的序列号
     *
     * @return
     */
    public int getMulitSerialNo();
}

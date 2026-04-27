package com.org.dsmms.busi.trans.service;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtend;

import java.util.List;

/**
 * 导入数据预处理扩展0Service接口
 *
 * @author Captain
 * @date 2023-01-01
 */
public interface ITransDataSourceExtendService {
    /**
     * 查询导入数据预处理扩展0
     *
     * @param transDataSourceExtendId 导入数据预处理扩展0主键
     * @return 导入数据预处理扩展0
     */
    public TransDataSourceExtend selectTransDataSourceExtendByTransDataSourceExtendId(Long transDataSourceExtendId);

    /**
     * 查询导入数据预处理扩展0列表
     *
     * @param transDataSourceExtend 导入数据预处理扩展0
     * @return 导入数据预处理扩展0集合
     */
    public List<TransDataSourceExtend> selectTransDataSourceExtendList(TransDataSourceExtend transDataSourceExtend);

    /**
     * 新增导入数据预处理扩展0
     *
     * @param transDataSourceExtend 导入数据预处理扩展0
     * @return 结果
     */
    public int insertTransDataSourceExtend(TransDataSourceExtend transDataSourceExtend);

    /**
     * 修改导入数据预处理扩展0
     *
     * @param transDataSourceExtend 导入数据预处理扩展0
     * @return 结果
     */
    public int updateTransDataSourceExtend(TransDataSourceExtend transDataSourceExtend);

    /**
     * 批量删除导入数据预处理扩展0
     *
     * @param transDataSourceExtendIds 需要删除的导入数据预处理扩展0主键集合
     * @return 结果
     */
    public int deleteTransDataSourceExtendByTransDataSourceExtendIds(String transDataSourceExtendIds);

    /**
     * 删除导入数据预处理扩展0信息
     *
     * @param transDataSourceExtendId 导入数据预处理扩展0主键
     * @return 结果
     */
    public int deleteTransDataSourceExtendByTransDataSourceExtendId(Long transDataSourceExtendId);
}

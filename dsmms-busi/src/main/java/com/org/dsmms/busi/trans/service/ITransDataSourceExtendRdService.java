package com.org.dsmms.busi.trans.service;

import com.org.dsmms.busi.trans.domain.TransDataSourceExtendRd;

import java.util.List;

/**
 * 导入数据预处理扩展3Service接口
 *
 * @author Captain
 * @date 2023-01-01
 */
public interface ITransDataSourceExtendRdService {
    /**
     * 查询导入数据预处理扩展3
     *
     * @param transDataSourceExtendRdId 导入数据预处理扩展3主键
     * @return 导入数据预处理扩展3
     */
    public TransDataSourceExtendRd selectTransDataSourceExtendRdByTransDataSourceExtendRdId(Long transDataSourceExtendRdId);

    /**
     * 查询导入数据预处理扩展3列表
     *
     * @param transDataSourceExtendRd 导入数据预处理扩展3
     * @return 导入数据预处理扩展3集合
     */
    public List<TransDataSourceExtendRd> selectTransDataSourceExtendRdList(TransDataSourceExtendRd transDataSourceExtendRd);

    /**
     * 新增导入数据预处理扩展3
     *
     * @param transDataSourceExtendRd 导入数据预处理扩展3
     * @return 结果
     */
    public int insertTransDataSourceExtendRd(TransDataSourceExtendRd transDataSourceExtendRd);

    /**
     * 修改导入数据预处理扩展3
     *
     * @param transDataSourceExtendRd 导入数据预处理扩展3
     * @return 结果
     */
    public int updateTransDataSourceExtendRd(TransDataSourceExtendRd transDataSourceExtendRd);

    /**
     * 批量删除导入数据预处理扩展3
     *
     * @param transDataSourceExtendRdIds 需要删除的导入数据预处理扩展3主键集合
     * @return 结果
     */
    public int deleteTransDataSourceExtendRdByTransDataSourceExtendRdIds(String transDataSourceExtendRdIds);

    /**
     * 删除导入数据预处理扩展3信息
     *
     * @param transDataSourceExtendRdId 导入数据预处理扩展3主键
     * @return 结果
     */
    public int deleteTransDataSourceExtendRdByTransDataSourceExtendRdId(Long transDataSourceExtendRdId);
}

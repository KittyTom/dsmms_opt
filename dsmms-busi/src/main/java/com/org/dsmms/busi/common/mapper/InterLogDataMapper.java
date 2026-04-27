package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.InterLogData;

import java.util.List;

/**
 * 外部系统调用接口日志入参出参Mapper接口
 *
 * @author Captain
 * @date 2023-09-19
 */
public interface InterLogDataMapper {
    /**
     * 查询外部系统调用接口日志入参出参
     *
     * @param interLogId 外部系统调用接口日志入参出参主键
     * @return 外部系统调用接口日志入参出参
     */
    public InterLogData selectInterLogDataByInterLogId(Long interLogId);

    /**
     * 查询外部系统调用接口日志入参出参列表
     *
     * @param interLogData 外部系统调用接口日志入参出参
     * @return 外部系统调用接口日志入参出参集合
     */
    public List<InterLogData> selectInterLogDataList(InterLogData interLogData);

    /**
     * 新增外部系统调用接口日志入参出参
     *
     * @param interLogData 外部系统调用接口日志入参出参
     * @return 结果
     */
    public int insertInterLogData(InterLogData interLogData);

    /**
     * 修改外部系统调用接口日志入参出参
     *
     * @param interLogData 外部系统调用接口日志入参出参
     * @return 结果
     */
    public int updateInterLogData(InterLogData interLogData);

    /**
     * 删除外部系统调用接口日志入参出参
     *
     * @param interLogId 外部系统调用接口日志入参出参主键
     * @return 结果
     */
    public int deleteInterLogDataByInterLogId(Long interLogId);

    /**
     * 批量删除外部系统调用接口日志入参出参
     *
     * @param interLogIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInterLogDataByInterLogIds(String[] interLogIds);
}

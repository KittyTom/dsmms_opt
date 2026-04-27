package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.InterLogDataHis;

import java.util.List;

/**
 * 外部系统调用接口日志入参出参历史Service接口
 *
 * @author Captain
 * @date 2023-09-19
 */
public interface IInterLogDataHisService {
    /**
     * 查询外部系统调用接口日志入参出参历史
     *
     * @param interLogHisId 外部系统调用接口日志入参出参历史主键
     * @return 外部系统调用接口日志入参出参历史
     */
    public InterLogDataHis selectInterLogDataHisByInterLogHisId(Long interLogHisId);

    /**
     * 查询外部系统调用接口日志入参出参历史列表
     *
     * @param interLogDataHis 外部系统调用接口日志入参出参历史
     * @return 外部系统调用接口日志入参出参历史集合
     */
    public List<InterLogDataHis> selectInterLogDataHisList(InterLogDataHis interLogDataHis);

    /**
     * 新增外部系统调用接口日志入参出参历史
     *
     * @param interLogDataHis 外部系统调用接口日志入参出参历史
     * @return 结果
     */
    public int insertInterLogDataHis(InterLogDataHis interLogDataHis);

    /**
     * 修改外部系统调用接口日志入参出参历史
     *
     * @param interLogDataHis 外部系统调用接口日志入参出参历史
     * @return 结果
     */
    public int updateInterLogDataHis(InterLogDataHis interLogDataHis);

    /**
     * 批量删除外部系统调用接口日志入参出参历史
     *
     * @param interLogHisIds 需要删除的外部系统调用接口日志入参出参历史主键集合
     * @return 结果
     */
    public int deleteInterLogDataHisByInterLogHisIds(String interLogHisIds);

    /**
     * 删除外部系统调用接口日志入参出参历史信息
     *
     * @param interLogHisId 外部系统调用接口日志入参出参历史主键
     * @return 结果
     */
    public int deleteInterLogDataHisByInterLogHisId(Long interLogHisId);
}

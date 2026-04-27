package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.InterLogHis;

import java.util.List;

/**
 * 外部系统调用接口日志历史Service接口
 *
 * @author Captain
 * @date 2023-09-19
 */
public interface IInterLogHisService {
    /**
     * 查询外部系统调用接口日志历史
     *
     * @param interLogHisId 外部系统调用接口日志历史主键
     * @return 外部系统调用接口日志历史
     */
    public InterLogHis selectInterLogHisByInterLogHisId(Long interLogHisId);

    /**
     * 查询外部系统调用接口日志历史列表
     *
     * @param interLogHis 外部系统调用接口日志历史
     * @return 外部系统调用接口日志历史集合
     */
    public List<InterLogHis> selectInterLogHisList(InterLogHis interLogHis);

    /**
     * 新增外部系统调用接口日志历史
     *
     * @param interLogHis 外部系统调用接口日志历史
     * @return 结果
     */
    public int insertInterLogHis(InterLogHis interLogHis);

    /**
     * 修改外部系统调用接口日志历史
     *
     * @param interLogHis 外部系统调用接口日志历史
     * @return 结果
     */
    public int updateInterLogHis(InterLogHis interLogHis);

    /**
     * 批量删除外部系统调用接口日志历史
     *
     * @param interLogHisIds 需要删除的外部系统调用接口日志历史主键集合
     * @return 结果
     */
    public int deleteInterLogHisByInterLogHisIds(String interLogHisIds);

    /**
     * 删除外部系统调用接口日志历史信息
     *
     * @param interLogHisId 外部系统调用接口日志历史主键
     * @return 结果
     */
    public int deleteInterLogHisByInterLogHisId(Long interLogHisId);
}

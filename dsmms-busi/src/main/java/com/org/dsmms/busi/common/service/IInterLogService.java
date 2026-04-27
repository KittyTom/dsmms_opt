package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.InterLog;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;

import java.util.List;

/**
 * 外部系统调用接口日志Service接口
 *
 * @author Captain
 * @date 2023-09-19
 */
public interface IInterLogService {
    /**
     * 查询外部系统调用接口日志
     *
     * @param interLogId 外部系统调用接口日志主键
     * @return 外部系统调用接口日志
     */
    public InterLog selectInterLogByInterLogId(Long interLogId);

    /**
     * 查询外部系统调用接口日志列表
     *
     * @param interLog 外部系统调用接口日志
     * @return 外部系统调用接口日志集合
     */
    public List<InterLog> selectInterLogList(InterLog interLog);

    /**
     * 新增外部系统调用接口日志
     *
     * @param interLog 外部系统调用接口日志
     * @return 结果
     */
    public int insertInterLog(InterLog interLog);

    /**
     * 修改外部系统调用接口日志
     *
     * @param interLog 外部系统调用接口日志
     * @return 结果
     */
    public int updateInterLog(InterLog interLog);

    /**
     * 批量删除外部系统调用接口日志
     *
     * @param interLogIds 需要删除的外部系统调用接口日志主键集合
     * @return 结果
     */
    public int deleteInterLogByInterLogIds(String interLogIds);

    /**
     * 删除外部系统调用接口日志信息
     *
     * @param interLogId 外部系统调用接口日志主键
     * @return 结果
     */
    public int deleteInterLogByInterLogId(Long interLogId);

    /**
     * @description:修改外部调用接口流水状态
     * @Param : interLog
     * @Date: 2023/9/21 18:14
     * @Return: void
     */
    void updateInterLogByGroupNbr(InterLog interLog);

    /**
     * @description: 查询最新日志结果
     * @Param : extGroupNbr
     * @Date: 2023/9/21 18:25
     * @Return: InterLog
     */
    List<InterLog> selectInterLogByExtGroupNbr(String extGroupNbr);

    /**
     * @description: 记录外部调用结果
     * @Param : originGroupData
     * @Param : message
     * @Param : type
     * @Date: 2023/9/21 22:21
     * @Return: void
     */
    void dealInterLog(OriginGroupData originGroupData, String message, Integer type);

    /**
     * @description: 记录接口调用结果
     * @Param : originGroupData
     * @Param : message
     * @Param : type
     * @Date: 2023/10/10 18:28
     * @Return: void
     */
    void dealSettleInterLog(String admissionNo, String message, Integer type);

    /**
     * @description:调整原日志状态
     * @Param : admissionNo
     * @Param : charAt
     * @Date: 2023/10/14 23:18
     * @Return: void
     */
    void deleteInterLogStatus(String admissionNo, Integer status);
}

package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.InterLog;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 外部系统调用接口日志Mapper接口
 *
 * @author Captain
 * @date 2023-09-19
 */
public interface InterLogMapper {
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
     * 删除外部系统调用接口日志
     *
     * @param interLogId 外部系统调用接口日志主键
     * @return 结果
     */
    public int deleteInterLogByInterLogId(Long interLogId);

    /**
     * 批量删除外部系统调用接口日志
     *
     * @param interLogIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteInterLogByInterLogIds(String[] interLogIds);

    /**
     * @description:修改外部流水状态
     * @Param : interLog
     * @Date: 2023/9/21 18:14
     * @Return: void
     */
    void updateInterLogByGroupNbr(InterLog interLog);

    /**
     * @description:查询最新日志结果
     * @Param : extGroupNbr
     * @Date: 2023/9/21 18:26
     * @Return: InterLog
     */
    List<InterLog> selectInterLogByExtGroupNbr(String extGroupNbr);

    /**
     * @description:查询最新日志结果
     * @Param : extGroupNbr
     * @Date: 2023/9/21 18:26
     * @Return: InterLog
     */
    InterLog selectInterLogByExtGroupNbrType(@Param("extGroupNbr") Long extGroupNbr, @Param("type") Integer type);

    /**
     * @description:删除原日志状态
     * @Param : admissionNo
     * @Param : status
     * @Date: 2023/10/14 23:21
     * @Return: void
     */
    void deleteInterLogStatus(@Param("admissionNo") String admissionNo, @Param("status") Integer status);
}

package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.LabRoutine;

/**
 * 常规检查记录Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface ILabRoutineService {
    /**
     * 查询常规检查记录
     *
     * @param labRoutineId 常规检查记录主键
     * @return 常规检查记录
     */
    public LabRoutine selectLabRoutineByLabRoutineId(Long labRoutineId);

    /**
     * 查询常规检查记录列表
     *
     * @param labRoutine 常规检查记录
     * @return 常规检查记录集合
     */
    public List<LabRoutine> selectLabRoutineList(LabRoutine labRoutine);

    /**
     * 新增常规检查记录
     *
     * @param labRoutine 常规检查记录
     * @return 结果
     */
    public int insertLabRoutine(LabRoutine labRoutine);

    /**
     * 修改常规检查记录
     *
     * @param labRoutine 常规检查记录
     * @return 结果
     */
    public int updateLabRoutine(LabRoutine labRoutine);

    /**
     * 批量删除常规检查记录
     *
     * @param labRoutineIds 需要删除的常规检查记录主键集合
     * @return 结果
     */
    public int deleteLabRoutineByLabRoutineIds(String labRoutineIds);

    /**
     * 删除常规检查记录信息
     *
     * @param labRoutineId 常规检查记录主键
     * @return 结果
     */
    public int deleteLabRoutineByLabRoutineId(Long labRoutineId);
}

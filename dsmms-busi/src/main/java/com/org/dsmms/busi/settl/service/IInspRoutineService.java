package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.InspRoutine;

/**
 * 常规检查记录Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IInspRoutineService {
    /**
     * 查询常规检查记录
     *
     * @param inspRoutineId 常规检查记录主键
     * @return 常规检查记录
     */
    public InspRoutine selectInspRoutineByInspRoutineId(Long inspRoutineId);

    /**
     * 查询常规检查记录列表
     *
     * @param inspRoutine 常规检查记录
     * @return 常规检查记录集合
     */
    public List<InspRoutine> selectInspRoutineList(InspRoutine inspRoutine);

    /**
     * 新增常规检查记录
     *
     * @param inspRoutine 常规检查记录
     * @return 结果
     */
    public int insertInspRoutine(InspRoutine inspRoutine);

    /**
     * 修改常规检查记录
     *
     * @param inspRoutine 常规检查记录
     * @return 结果
     */
    public int updateInspRoutine(InspRoutine inspRoutine);

    /**
     * 批量删除常规检查记录
     *
     * @param inspRoutineIds 需要删除的常规检查记录主键集合
     * @return 结果
     */
    public int deleteInspRoutineByInspRoutineIds(String inspRoutineIds);

    /**
     * 删除常规检查记录信息
     *
     * @param inspRoutineId 常规检查记录主键
     * @return 结果
     */
    public int deleteInspRoutineByInspRoutineId(Long inspRoutineId);
}

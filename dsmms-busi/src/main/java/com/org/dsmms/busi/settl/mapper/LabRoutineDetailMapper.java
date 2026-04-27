package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.LabRoutineDetail;

/**
 * 常规检查记录明细Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface LabRoutineDetailMapper {
    /**
     * 查询常规检查记录明细
     *
     * @param labRoutineDetailId 常规检查记录明细主键
     * @return 常规检查记录明细
     */
    public LabRoutineDetail selectLabRoutineDetailByLabRoutineDetailId(Long labRoutineDetailId);

    /**
     * 查询常规检查记录明细列表
     *
     * @param labRoutineDetail 常规检查记录明细
     * @return 常规检查记录明细集合
     */
    public List<LabRoutineDetail> selectLabRoutineDetailList(LabRoutineDetail labRoutineDetail);

    /**
     * 新增常规检查记录明细
     *
     * @param labRoutineDetail 常规检查记录明细
     * @return 结果
     */
    public int insertLabRoutineDetail(LabRoutineDetail labRoutineDetail);

    /**
     * 修改常规检查记录明细
     *
     * @param labRoutineDetail 常规检查记录明细
     * @return 结果
     */
    public int updateLabRoutineDetail(LabRoutineDetail labRoutineDetail);

    /**
     * 删除常规检查记录明细
     *
     * @param labRoutineDetailId 常规检查记录明细主键
     * @return 结果
     */
    public int deleteLabRoutineDetailByLabRoutineDetailId(Long labRoutineDetailId);

    /**
     * 批量删除常规检查记录明细
     *
     * @param labRoutineDetailIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteLabRoutineDetailByLabRoutineDetailIds(String[] labRoutineDetailIds);
}

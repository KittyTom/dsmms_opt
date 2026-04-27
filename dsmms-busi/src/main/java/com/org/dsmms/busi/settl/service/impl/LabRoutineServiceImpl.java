package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.LabRoutineMapper;
import com.org.dsmms.busi.settl.domain.LabRoutine;
import com.org.dsmms.busi.settl.service.ILabRoutineService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 常规检查记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class LabRoutineServiceImpl implements ILabRoutineService {
    @Autowired
    private LabRoutineMapper labRoutineMapper;

    /**
     * 查询常规检查记录
     *
     * @param labRoutineId 常规检查记录主键
     * @return 常规检查记录
     */
    @Override
    public LabRoutine selectLabRoutineByLabRoutineId(Long labRoutineId) {
        return labRoutineMapper.selectLabRoutineByLabRoutineId(labRoutineId);
    }

    /**
     * 查询常规检查记录列表
     *
     * @param labRoutine 常规检查记录
     * @return 常规检查记录
     */
    @Override
    public List<LabRoutine> selectLabRoutineList(LabRoutine labRoutine) {
        return labRoutineMapper.selectLabRoutineList(labRoutine);
    }

    /**
     * 新增常规检查记录
     *
     * @param labRoutine 常规检查记录
     * @return 结果
     */
    @Override
    public int insertLabRoutine(LabRoutine labRoutine) {
        labRoutine.setCreateTime(DateUtils.getNowDate());
        return labRoutineMapper.insertLabRoutine(labRoutine);
    }

    /**
     * 修改常规检查记录
     *
     * @param labRoutine 常规检查记录
     * @return 结果
     */
    @Override
    public int updateLabRoutine(LabRoutine labRoutine) {
        labRoutine.setUpdateTime(DateUtils.getNowDate());
        return labRoutineMapper.updateLabRoutine(labRoutine);
    }

    /**
     * 批量删除常规检查记录
     *
     * @param labRoutineIds 需要删除的常规检查记录主键
     * @return 结果
     */
    @Override
    public int deleteLabRoutineByLabRoutineIds(String labRoutineIds) {
        return labRoutineMapper.deleteLabRoutineByLabRoutineIds(Convert.toStrArray(labRoutineIds));
    }

    /**
     * 删除常规检查记录信息
     *
     * @param labRoutineId 常规检查记录主键
     * @return 结果
     */
    @Override
    public int deleteLabRoutineByLabRoutineId(Long labRoutineId) {
        return labRoutineMapper.deleteLabRoutineByLabRoutineId(labRoutineId);
    }
}

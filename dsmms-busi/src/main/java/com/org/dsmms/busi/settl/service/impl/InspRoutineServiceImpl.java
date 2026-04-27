package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.InspRoutineMapper;
import com.org.dsmms.busi.settl.domain.InspRoutine;
import com.org.dsmms.busi.settl.service.IInspRoutineService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 常规检查记录Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class InspRoutineServiceImpl implements IInspRoutineService {
    @Autowired
    private InspRoutineMapper inspRoutineMapper;

    /**
     * 查询常规检查记录
     *
     * @param inspRoutineId 常规检查记录主键
     * @return 常规检查记录
     */
    @Override
    public InspRoutine selectInspRoutineByInspRoutineId(Long inspRoutineId) {
        return inspRoutineMapper.selectInspRoutineByInspRoutineId(inspRoutineId);
    }

    /**
     * 查询常规检查记录列表
     *
     * @param inspRoutine 常规检查记录
     * @return 常规检查记录
     */
    @Override
    public List<InspRoutine> selectInspRoutineList(InspRoutine inspRoutine) {
        return inspRoutineMapper.selectInspRoutineList(inspRoutine);
    }

    /**
     * 新增常规检查记录
     *
     * @param inspRoutine 常规检查记录
     * @return 结果
     */
    @Override
    public int insertInspRoutine(InspRoutine inspRoutine) {
        inspRoutine.setCreateTime(DateUtils.getNowDate());
        return inspRoutineMapper.insertInspRoutine(inspRoutine);
    }

    /**
     * 修改常规检查记录
     *
     * @param inspRoutine 常规检查记录
     * @return 结果
     */
    @Override
    public int updateInspRoutine(InspRoutine inspRoutine) {
        inspRoutine.setUpdateTime(DateUtils.getNowDate());
        return inspRoutineMapper.updateInspRoutine(inspRoutine);
    }

    /**
     * 批量删除常规检查记录
     *
     * @param inspRoutineIds 需要删除的常规检查记录主键
     * @return 结果
     */
    @Override
    public int deleteInspRoutineByInspRoutineIds(String inspRoutineIds) {
        return inspRoutineMapper.deleteInspRoutineByInspRoutineIds(Convert.toStrArray(inspRoutineIds));
    }

    /**
     * 删除常规检查记录信息
     *
     * @param inspRoutineId 常规检查记录主键
     * @return 结果
     */
    @Override
    public int deleteInspRoutineByInspRoutineId(Long inspRoutineId) {
        return inspRoutineMapper.deleteInspRoutineByInspRoutineId(inspRoutineId);
    }
}

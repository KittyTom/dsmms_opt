package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.LabRoutineDetailMapper;
import com.org.dsmms.busi.settl.domain.LabRoutineDetail;
import com.org.dsmms.busi.settl.service.ILabRoutineDetailService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 常规检查记录明细Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class LabRoutineDetailServiceImpl implements ILabRoutineDetailService {
    @Autowired
    private LabRoutineDetailMapper labRoutineDetailMapper;

    /**
     * 查询常规检查记录明细
     *
     * @param labRoutineDetailId 常规检查记录明细主键
     * @return 常规检查记录明细
     */
    @Override
    public LabRoutineDetail selectLabRoutineDetailByLabRoutineDetailId(Long labRoutineDetailId) {
        return labRoutineDetailMapper.selectLabRoutineDetailByLabRoutineDetailId(labRoutineDetailId);
    }

    /**
     * 查询常规检查记录明细列表
     *
     * @param labRoutineDetail 常规检查记录明细
     * @return 常规检查记录明细
     */
    @Override
    public List<LabRoutineDetail> selectLabRoutineDetailList(LabRoutineDetail labRoutineDetail) {
        return labRoutineDetailMapper.selectLabRoutineDetailList(labRoutineDetail);
    }

    /**
     * 新增常规检查记录明细
     *
     * @param labRoutineDetail 常规检查记录明细
     * @return 结果
     */
    @Override
    public int insertLabRoutineDetail(LabRoutineDetail labRoutineDetail) {
        labRoutineDetail.setCreateTime(DateUtils.getNowDate());
        return labRoutineDetailMapper.insertLabRoutineDetail(labRoutineDetail);
    }

    /**
     * 修改常规检查记录明细
     *
     * @param labRoutineDetail 常规检查记录明细
     * @return 结果
     */
    @Override
    public int updateLabRoutineDetail(LabRoutineDetail labRoutineDetail) {
        labRoutineDetail.setUpdateTime(DateUtils.getNowDate());
        return labRoutineDetailMapper.updateLabRoutineDetail(labRoutineDetail);
    }

    /**
     * 批量删除常规检查记录明细
     *
     * @param labRoutineDetailIds 需要删除的常规检查记录明细主键
     * @return 结果
     */
    @Override
    public int deleteLabRoutineDetailByLabRoutineDetailIds(String labRoutineDetailIds) {
        return labRoutineDetailMapper.deleteLabRoutineDetailByLabRoutineDetailIds(Convert.toStrArray(labRoutineDetailIds));
    }

    /**
     * 删除常规检查记录明细信息
     *
     * @param labRoutineDetailId 常规检查记录明细主键
     * @return 结果
     */
    @Override
    public int deleteLabRoutineDetailByLabRoutineDetailId(Long labRoutineDetailId) {
        return labRoutineDetailMapper.deleteLabRoutineDetailByLabRoutineDetailId(labRoutineDetailId);
    }
}

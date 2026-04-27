package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.ClPatientMapper;
import com.org.dsmms.busi.settl.domain.ClPatient;
import com.org.dsmms.busi.settl.service.IClPatientService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 门诊患者信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class ClPatientServiceImpl implements IClPatientService {
    @Autowired
    private ClPatientMapper clPatientMapper;

    /**
     * 查询门诊患者信息
     *
     * @param clPatientId 门诊患者信息主键
     * @return 门诊患者信息
     */
    @Override
    public ClPatient selectClPatientByClPatientId(Long clPatientId) {
        return clPatientMapper.selectClPatientByClPatientId(clPatientId);
    }

    /**
     * 查询门诊患者信息列表
     *
     * @param clPatient 门诊患者信息
     * @return 门诊患者信息
     */
    @Override
    public List<ClPatient> selectClPatientList(ClPatient clPatient) {
        return clPatientMapper.selectClPatientList(clPatient);
    }

    /**
     * 新增门诊患者信息
     *
     * @param clPatient 门诊患者信息
     * @return 结果
     */
    @Override
    public int insertClPatient(ClPatient clPatient) {
        clPatient.setCreateTime(DateUtils.getNowDate());
        return clPatientMapper.insertClPatient(clPatient);
    }

    /**
     * 修改门诊患者信息
     *
     * @param clPatient 门诊患者信息
     * @return 结果
     */
    @Override
    public int updateClPatient(ClPatient clPatient) {
        clPatient.setUpdateTime(DateUtils.getNowDate());
        return clPatientMapper.updateClPatient(clPatient);
    }

    /**
     * 批量删除门诊患者信息
     *
     * @param clPatientIds 需要删除的门诊患者信息主键
     * @return 结果
     */
    @Override
    public int deleteClPatientByClPatientIds(String clPatientIds) {
        return clPatientMapper.deleteClPatientByClPatientIds(Convert.toStrArray(clPatientIds));
    }

    /**
     * 删除门诊患者信息信息
     *
     * @param clPatientId 门诊患者信息主键
     * @return 结果
     */
    @Override
    public int deleteClPatientByClPatientId(Long clPatientId) {
        return clPatientMapper.deleteClPatientByClPatientId(clPatientId);
    }
}

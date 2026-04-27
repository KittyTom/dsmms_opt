package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.ClPatient;

/**
 * 门诊患者信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IClPatientService {
    /**
     * 查询门诊患者信息
     *
     * @param clPatientId 门诊患者信息主键
     * @return 门诊患者信息
     */
    public ClPatient selectClPatientByClPatientId(Long clPatientId);

    /**
     * 查询门诊患者信息列表
     *
     * @param clPatient 门诊患者信息
     * @return 门诊患者信息集合
     */
    public List<ClPatient> selectClPatientList(ClPatient clPatient);

    /**
     * 新增门诊患者信息
     *
     * @param clPatient 门诊患者信息
     * @return 结果
     */
    public int insertClPatient(ClPatient clPatient);

    /**
     * 修改门诊患者信息
     *
     * @param clPatient 门诊患者信息
     * @return 结果
     */
    public int updateClPatient(ClPatient clPatient);

    /**
     * 批量删除门诊患者信息
     *
     * @param clPatientIds 需要删除的门诊患者信息主键集合
     * @return 结果
     */
    public int deleteClPatientByClPatientIds(String clPatientIds);

    /**
     * 删除门诊患者信息信息
     *
     * @param clPatientId 门诊患者信息主键
     * @return 结果
     */
    public int deleteClPatientByClPatientId(Long clPatientId);
}

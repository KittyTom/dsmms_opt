package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsPatient;

/**
 * 病案首页病人信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsPatientService {
    /**
     * 查询病案首页病人信息
     *
     * @param mdedrecordsPatientId 病案首页病人信息主键
     * @return 病案首页病人信息
     */
    public MdedrecordsPatient selectMdedrecordsPatientByMdedrecordsPatientId(Long mdedrecordsPatientId);

    /**
     * 查询病案首页病人信息列表
     *
     * @param mdedrecordsPatient 病案首页病人信息
     * @return 病案首页病人信息集合
     */
    public List<MdedrecordsPatient> selectMdedrecordsPatientList(MdedrecordsPatient mdedrecordsPatient);

    /**
     * 新增病案首页病人信息
     *
     * @param mdedrecordsPatient 病案首页病人信息
     * @return 结果
     */
    public int insertMdedrecordsPatient(MdedrecordsPatient mdedrecordsPatient);

    /**
     * 修改病案首页病人信息
     *
     * @param mdedrecordsPatient 病案首页病人信息
     * @return 结果
     */
    public int updateMdedrecordsPatient(MdedrecordsPatient mdedrecordsPatient);

    /**
     * 批量删除病案首页病人信息
     *
     * @param mdedrecordsPatientIds 需要删除的病案首页病人信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsPatientByMdedrecordsPatientIds(String mdedrecordsPatientIds);

    /**
     * 删除病案首页病人信息信息
     *
     * @param mdedrecordsPatientId 病案首页病人信息主键
     * @return 结果
     */
    public int deleteMdedrecordsPatientByMdedrecordsPatientId(Long mdedrecordsPatientId);
}

package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsDoctorInfo;

/**
 * 病案首页医生信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsDoctorInfoService {
    /**
     * 查询病案首页医生信息
     *
     * @param mdedrecordsDoctorInfoId 病案首页医生信息主键
     * @return 病案首页医生信息
     */
    public MdedrecordsDoctorInfo selectMdedrecordsDoctorInfoByMdedrecordsDoctorInfoId(Long mdedrecordsDoctorInfoId);

    /**
     * 查询病案首页医生信息列表
     *
     * @param mdedrecordsDoctorInfo 病案首页医生信息
     * @return 病案首页医生信息集合
     */
    public List<MdedrecordsDoctorInfo> selectMdedrecordsDoctorInfoList(MdedrecordsDoctorInfo mdedrecordsDoctorInfo);

    /**
     * 新增病案首页医生信息
     *
     * @param mdedrecordsDoctorInfo 病案首页医生信息
     * @return 结果
     */
    public int insertMdedrecordsDoctorInfo(MdedrecordsDoctorInfo mdedrecordsDoctorInfo);

    /**
     * 修改病案首页医生信息
     *
     * @param mdedrecordsDoctorInfo 病案首页医生信息
     * @return 结果
     */
    public int updateMdedrecordsDoctorInfo(MdedrecordsDoctorInfo mdedrecordsDoctorInfo);

    /**
     * 批量删除病案首页医生信息
     *
     * @param mdedrecordsDoctorInfoIds 需要删除的病案首页医生信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsDoctorInfoByMdedrecordsDoctorInfoIds(String mdedrecordsDoctorInfoIds);

    /**
     * 删除病案首页医生信息信息
     *
     * @param mdedrecordsDoctorInfoId 病案首页医生信息主键
     * @return 结果
     */
    public int deleteMdedrecordsDoctorInfoByMdedrecordsDoctorInfoId(Long mdedrecordsDoctorInfoId);
}

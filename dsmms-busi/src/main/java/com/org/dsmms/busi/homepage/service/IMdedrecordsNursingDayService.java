package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MdedrecordsNursingDay;

import java.util.List;

/**
 * 病案首页护理天数信息Service接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface IMdedrecordsNursingDayService {
    /**
     * 查询病案首页护理天数信息
     *
     * @param mdedrecordsNursingDayId 病案首页护理天数信息主键
     * @return 病案首页护理天数信息
     */
    public MdedrecordsNursingDay selectMdedrecordsNursingDayByMdedrecordsNursingDayId(Long mdedrecordsNursingDayId);

    /**
     * 查询病案首页护理天数信息列表
     *
     * @param mdedrecordsNursingDay 病案首页护理天数信息
     * @return 病案首页护理天数信息集合
     */
    public List<MdedrecordsNursingDay> selectMdedrecordsNursingDayList(MdedrecordsNursingDay mdedrecordsNursingDay);

    /**
     * 新增病案首页护理天数信息
     *
     * @param mdedrecordsNursingDay 病案首页护理天数信息
     * @return 结果
     */
    public int insertMdedrecordsNursingDay(MdedrecordsNursingDay mdedrecordsNursingDay);

    /**
     * 修改病案首页护理天数信息
     *
     * @param mdedrecordsNursingDay 病案首页护理天数信息
     * @return 结果
     */
    public int updateMdedrecordsNursingDay(MdedrecordsNursingDay mdedrecordsNursingDay);

    /**
     * 批量删除病案首页护理天数信息
     *
     * @param mdedrecordsNursingDayIds 需要删除的病案首页护理天数信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsNursingDayByMdedrecordsNursingDayIds(String mdedrecordsNursingDayIds);

    /**
     * 删除病案首页护理天数信息信息
     *
     * @param mdedrecordsNursingDayId 病案首页护理天数信息主键
     * @return 结果
     */
    public int deleteMdedrecordsNursingDayByMdedrecordsNursingDayId(Long mdedrecordsNursingDayId);

    /**
     * @description:删除护理天数信息通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:50
     * @Return: void
     */
    void deleteMdedrecordsNursingDayByAdmissionNo(String admissionNo);
}

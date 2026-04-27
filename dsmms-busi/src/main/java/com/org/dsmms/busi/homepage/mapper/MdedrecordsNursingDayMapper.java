package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MdedrecordsNursingDay;

import java.util.List;

/**
 * 病案首页护理天数信息Mapper接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface MdedrecordsNursingDayMapper {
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
     * 删除病案首页护理天数信息
     *
     * @param mdedrecordsNursingDayId 病案首页护理天数信息主键
     * @return 结果
     */
    public int deleteMdedrecordsNursingDayByMdedrecordsNursingDayId(Long mdedrecordsNursingDayId);

    /**
     * 批量删除病案首页护理天数信息
     *
     * @param mdedrecordsNursingDayIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsNursingDayByMdedrecordsNursingDayIds(String[] mdedrecordsNursingDayIds);

    /**
     * @description:删除护理天数信息通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:51
     * @Return: void
     */
    void deleteMdedrecordsNursingDayByAdmissionNo(String admissionNo);
}

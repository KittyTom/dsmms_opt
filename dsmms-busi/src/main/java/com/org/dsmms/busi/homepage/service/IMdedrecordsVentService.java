package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.MdedrecordsVent;

import java.util.List;

/**
 * 病案首页呼吸机使用时间Service接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface IMdedrecordsVentService {
    /**
     * 查询病案首页呼吸机使用时间
     *
     * @param mdedrecordsVentId 病案首页呼吸机使用时间主键
     * @return 病案首页呼吸机使用时间
     */
    public MdedrecordsVent selectMdedrecordsVentByMdedrecordsVentId(Long mdedrecordsVentId);

    /**
     * 查询病案首页呼吸机使用时间列表
     *
     * @param mdedrecordsVent 病案首页呼吸机使用时间
     * @return 病案首页呼吸机使用时间集合
     */
    public List<MdedrecordsVent> selectMdedrecordsVentList(MdedrecordsVent mdedrecordsVent);

    /**
     * 新增病案首页呼吸机使用时间
     *
     * @param mdedrecordsVent 病案首页呼吸机使用时间
     * @return 结果
     */
    public int insertMdedrecordsVent(MdedrecordsVent mdedrecordsVent);

    /**
     * 修改病案首页呼吸机使用时间
     *
     * @param mdedrecordsVent 病案首页呼吸机使用时间
     * @return 结果
     */
    public int updateMdedrecordsVent(MdedrecordsVent mdedrecordsVent);

    /**
     * 批量删除病案首页呼吸机使用时间
     *
     * @param mdedrecordsVentIds 需要删除的病案首页呼吸机使用时间主键集合
     * @return 结果
     */
    public int deleteMdedrecordsVentByMdedrecordsVentIds(String mdedrecordsVentIds);

    /**
     * 删除病案首页呼吸机使用时间信息
     *
     * @param mdedrecordsVentId 病案首页呼吸机使用时间主键
     * @return 结果
     */
    public int deleteMdedrecordsVentByMdedrecordsVentId(Long mdedrecordsVentId);

    /**
     * @description:删除呼吸机使用时间通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:53
     * @Return: void
     */
    void deleteMdedrecordsVentByAdmissionNo(String admissionNo);
}

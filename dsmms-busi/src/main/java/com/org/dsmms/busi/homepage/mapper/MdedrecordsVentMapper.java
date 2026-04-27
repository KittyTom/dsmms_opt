package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MdedrecordsVent;

import java.util.List;

/**
 * 病案首页呼吸机使用时间Mapper接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface MdedrecordsVentMapper {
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
     * 删除病案首页呼吸机使用时间
     *
     * @param mdedrecordsVentId 病案首页呼吸机使用时间主键
     * @return 结果
     */
    public int deleteMdedrecordsVentByMdedrecordsVentId(Long mdedrecordsVentId);

    /**
     * 批量删除病案首页呼吸机使用时间
     *
     * @param mdedrecordsVentIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsVentByMdedrecordsVentIds(String[] mdedrecordsVentIds);

    /**
     * @description:删除呼吸机使用时间通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:53
     * @Return: void
     */
    void deleteMdedrecordsVentByAdmissionNo(String admissionNo);
}

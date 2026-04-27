package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MdedrecordsDischarge;

import java.util.List;

/**
 * 病案首页离院信息Mapper接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface MdedrecordsDischargeMapper {
    /**
     * 查询病案首页离院信息
     *
     * @param mdedrecordsDischargeId 病案首页离院信息主键
     * @return 病案首页离院信息
     */
    public MdedrecordsDischarge selectMdedrecordsDischargeByMdedrecordsDischargeId(Long mdedrecordsDischargeId);

    /**
     * 查询病案首页离院信息列表
     *
     * @param mdedrecordsDischarge 病案首页离院信息
     * @return 病案首页离院信息集合
     */
    public List<MdedrecordsDischarge> selectMdedrecordsDischargeList(MdedrecordsDischarge mdedrecordsDischarge);

    /**
     * 新增病案首页离院信息
     *
     * @param mdedrecordsDischarge 病案首页离院信息
     * @return 结果
     */
    public int insertMdedrecordsDischarge(MdedrecordsDischarge mdedrecordsDischarge);

    /**
     * 修改病案首页离院信息
     *
     * @param mdedrecordsDischarge 病案首页离院信息
     * @return 结果
     */
    public int updateMdedrecordsDischarge(MdedrecordsDischarge mdedrecordsDischarge);

    /**
     * 删除病案首页离院信息
     *
     * @param mdedrecordsDischargeId 病案首页离院信息主键
     * @return 结果
     */
    public int deleteMdedrecordsDischargeByMdedrecordsDischargeId(Long mdedrecordsDischargeId);

    /**
     * 批量删除病案首页离院信息
     *
     * @param mdedrecordsDischargeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsDischargeByMdedrecordsDischargeIds(String[] mdedrecordsDischargeIds);

    /**
     * @description:删除离院信息通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:52
     * @Return: void
     */
    void deleteMdedrecordsDischargeByAdmissionNo(String admissionNo);
}

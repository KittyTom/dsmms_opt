package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MdedrecordsBrainInjury;

import java.util.List;

/**
 * 病案首页颅脑损伤患者昏迷时间Mapper接口
 *
 * @author Captain
 * @date 2023-01-05
 */
public interface MdedrecordsBrainInjuryMapper {
    /**
     * 查询病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjuryId 病案首页颅脑损伤患者昏迷时间主键
     * @return 病案首页颅脑损伤患者昏迷时间
     */
    public MdedrecordsBrainInjury selectMdedrecordsBrainInjuryByMdedrecordsBrainInjuryId(Long mdedrecordsBrainInjuryId);

    /**
     * 查询病案首页颅脑损伤患者昏迷时间列表
     *
     * @param mdedrecordsBrainInjury 病案首页颅脑损伤患者昏迷时间
     * @return 病案首页颅脑损伤患者昏迷时间集合
     */
    public List<MdedrecordsBrainInjury> selectMdedrecordsBrainInjuryList(MdedrecordsBrainInjury mdedrecordsBrainInjury);

    /**
     * 新增病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjury 病案首页颅脑损伤患者昏迷时间
     * @return 结果
     */
    public int insertMdedrecordsBrainInjury(MdedrecordsBrainInjury mdedrecordsBrainInjury);

    /**
     * 修改病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjury 病案首页颅脑损伤患者昏迷时间
     * @return 结果
     */
    public int updateMdedrecordsBrainInjury(MdedrecordsBrainInjury mdedrecordsBrainInjury);

    /**
     * 删除病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjuryId 病案首页颅脑损伤患者昏迷时间主键
     * @return 结果
     */
    public int deleteMdedrecordsBrainInjuryByMdedrecordsBrainInjuryId(Long mdedrecordsBrainInjuryId);

    /**
     * 批量删除病案首页颅脑损伤患者昏迷时间
     *
     * @param mdedrecordsBrainInjuryIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsBrainInjuryByMdedrecordsBrainInjuryIds(String[] mdedrecordsBrainInjuryIds);

    /**
     * @description:删除颅脑损伤通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:49
     * @Return: void
     */
    void deleteMdedrecordsBrainInjuryByAdmissionNo(String admissionNo);
}

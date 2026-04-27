package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.MdedrecordsBoold;

import java.util.List;

/**
 * 病案首页血液信息Mapper接口
 *
 * @author Captain
 * @date 2023-01-10
 */
public interface MdedrecordsBooldMapper {
    /**
     * 查询病案首页血液信息
     *
     * @param mdedrecordsBooldId 病案首页血液信息主键
     * @return 病案首页血液信息
     */
    public MdedrecordsBoold selectMdedrecordsBooldByMdedrecordsBooldId(Long mdedrecordsBooldId);

    /**
     * 查询病案首页血液信息列表
     *
     * @param mdedrecordsBoold 病案首页血液信息
     * @return 病案首页血液信息集合
     */
    public List<MdedrecordsBoold> selectMdedrecordsBooldList(MdedrecordsBoold mdedrecordsBoold);

    /**
     * 新增病案首页血液信息
     *
     * @param mdedrecordsBoold 病案首页血液信息
     * @return 结果
     */
    public int insertMdedrecordsBoold(MdedrecordsBoold mdedrecordsBoold);

    /**
     * 修改病案首页血液信息
     *
     * @param mdedrecordsBoold 病案首页血液信息
     * @return 结果
     */
    public int updateMdedrecordsBoold(MdedrecordsBoold mdedrecordsBoold);

    /**
     * 删除病案首页血液信息
     *
     * @param mdedrecordsBooldId 病案首页血液信息主键
     * @return 结果
     */
    public int deleteMdedrecordsBooldByMdedrecordsBooldId(Long mdedrecordsBooldId);

    /**
     * 批量删除病案首页血液信息
     *
     * @param mdedrecordsBooldIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsBooldByMdedrecordsBooldIds(String[] mdedrecordsBooldIds);

    /**
     * @description:删除血液信息通过清单流水号
     * @Param : admissionNo
     * @Date: 2023/10/14 23:48
     * @Return: void
     */
    void deleteMdedrecordsBooldByAdmissionNo(String admissionNo);
}

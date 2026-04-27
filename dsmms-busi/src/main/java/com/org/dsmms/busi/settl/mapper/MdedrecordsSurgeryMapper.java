package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsSurgery;

/**
 * 病案首页手术信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface MdedrecordsSurgeryMapper {
    /**
     * 查询病案首页手术信息
     *
     * @param mdedrecordsSurgeryId 病案首页手术信息主键
     * @return 病案首页手术信息
     */
    public MdedrecordsSurgery selectMdedrecordsSurgeryByMdedrecordsSurgeryId(Long mdedrecordsSurgeryId);

    /**
     * 查询病案首页手术信息列表
     *
     * @param mdedrecordsSurgery 病案首页手术信息
     * @return 病案首页手术信息集合
     */
    public List<MdedrecordsSurgery> selectMdedrecordsSurgeryList(MdedrecordsSurgery mdedrecordsSurgery);

    /**
     * 新增病案首页手术信息
     *
     * @param mdedrecordsSurgery 病案首页手术信息
     * @return 结果
     */
    public int insertMdedrecordsSurgery(MdedrecordsSurgery mdedrecordsSurgery);

    /**
     * 修改病案首页手术信息
     *
     * @param mdedrecordsSurgery 病案首页手术信息
     * @return 结果
     */
    public int updateMdedrecordsSurgery(MdedrecordsSurgery mdedrecordsSurgery);

    /**
     * 删除病案首页手术信息
     *
     * @param mdedrecordsSurgeryId 病案首页手术信息主键
     * @return 结果
     */
    public int deleteMdedrecordsSurgeryByMdedrecordsSurgeryId(Long mdedrecordsSurgeryId);

    /**
     * 批量删除病案首页手术信息
     *
     * @param mdedrecordsSurgeryIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsSurgeryByMdedrecordsSurgeryIds(String[] mdedrecordsSurgeryIds);
}

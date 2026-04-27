package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsSurgery;

/**
 * 病案首页手术信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsSurgeryService {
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
     * 批量删除病案首页手术信息
     *
     * @param mdedrecordsSurgeryIds 需要删除的病案首页手术信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsSurgeryByMdedrecordsSurgeryIds(String mdedrecordsSurgeryIds);

    /**
     * 删除病案首页手术信息信息
     *
     * @param mdedrecordsSurgeryId 病案首页手术信息主键
     * @return 结果
     */
    public int deleteMdedrecordsSurgeryByMdedrecordsSurgeryId(Long mdedrecordsSurgeryId);
}

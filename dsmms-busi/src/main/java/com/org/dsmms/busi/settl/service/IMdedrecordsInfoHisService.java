package com.org.dsmms.busi.settl.service;

import com.org.dsmms.busi.settl.domain.MdedrecordsInfoHis;

import java.util.List;

/**
 * 病案首页基本信息历史Service接口
 *
 * @author Captain
 * @date 2024-12-29
 */
public interface IMdedrecordsInfoHisService {
    /**
     * 查询病案首页基本信息历史
     *
     * @param mdedrecordsInfoHisId 病案首页基本信息历史主键
     * @return 病案首页基本信息历史
     */
    public MdedrecordsInfoHis selectMdedrecordsInfoHisByMdedrecordsInfoHisId(Long mdedrecordsInfoHisId);

    /**
     * 查询病案首页基本信息历史列表
     *
     * @param mdedrecordsInfoHis 病案首页基本信息历史
     * @return 病案首页基本信息历史集合
     */
    public List<MdedrecordsInfoHis> selectMdedrecordsInfoHisList(MdedrecordsInfoHis mdedrecordsInfoHis);

    /**
     * 新增病案首页基本信息历史
     *
     * @param mdedrecordsInfoHis 病案首页基本信息历史
     * @return 结果
     */
    public int insertMdedrecordsInfoHis(MdedrecordsInfoHis mdedrecordsInfoHis);

    /**
     * 修改病案首页基本信息历史
     *
     * @param mdedrecordsInfoHis 病案首页基本信息历史
     * @return 结果
     */
    public int updateMdedrecordsInfoHis(MdedrecordsInfoHis mdedrecordsInfoHis);

    /**
     * 批量删除病案首页基本信息历史
     *
     * @param mdedrecordsInfoHisIds 需要删除的病案首页基本信息历史主键集合
     * @return 结果
     */
    public int deleteMdedrecordsInfoHisByMdedrecordsInfoHisIds(String mdedrecordsInfoHisIds);

    /**
     * 删除病案首页基本信息历史信息
     *
     * @param mdedrecordsInfoHisId 病案首页基本信息历史主键
     * @return 结果
     */
    public int deleteMdedrecordsInfoHisByMdedrecordsInfoHisId(Long mdedrecordsInfoHisId);
}

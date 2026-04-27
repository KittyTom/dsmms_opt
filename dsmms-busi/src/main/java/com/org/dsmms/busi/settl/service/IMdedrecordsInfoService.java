package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsInfo;

/**
 * 病案首页基本信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsInfoService {
    /**
     * 查询病案首页基本信息
     *
     * @param mdedrecordsInfoId 病案首页基本信息主键
     * @return 病案首页基本信息
     */
    public MdedrecordsInfo selectMdedrecordsInfoByMdedrecordsInfoId(Long mdedrecordsInfoId);

    /**
     * 查询病案首页基本信息列表
     *
     * @param mdedrecordsInfo 病案首页基本信息
     * @return 病案首页基本信息集合
     */
    public List<MdedrecordsInfo> selectMdedrecordsInfoList(MdedrecordsInfo mdedrecordsInfo);

    /**
     * 新增病案首页基本信息
     *
     * @param mdedrecordsInfo 病案首页基本信息
     * @return 结果
     */
    public int insertMdedrecordsInfo(MdedrecordsInfo mdedrecordsInfo);

    /**
     * 修改病案首页基本信息
     *
     * @param mdedrecordsInfo 病案首页基本信息
     * @return 结果
     */
    public int updateMdedrecordsInfo(MdedrecordsInfo mdedrecordsInfo);

    /**
     * 批量删除病案首页基本信息
     *
     * @param mdedrecordsInfoIds 需要删除的病案首页基本信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsInfoByMdedrecordsInfoIds(String mdedrecordsInfoIds);

    /**
     * 删除病案首页基本信息信息
     *
     * @param mdedrecordsInfoId 病案首页基本信息主键
     * @return 结果
     */
    public int deleteMdedrecordsInfoByMdedrecordsInfoId(Long mdedrecordsInfoId);
}

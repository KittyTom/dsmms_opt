package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsStandardInfo;

/**
 * 病案首页STANDARD信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsStandardInfoService {
    /**
     * 查询病案首页STANDARD信息
     *
     * @param mdedrecordsStandardInfoId 病案首页STANDARD信息主键
     * @return 病案首页STANDARD信息
     */
    public MdedrecordsStandardInfo selectMdedrecordsStandardInfoByMdedrecordsStandardInfoId(Long mdedrecordsStandardInfoId);

    /**
     * 查询病案首页STANDARD信息列表
     *
     * @param mdedrecordsStandardInfo 病案首页STANDARD信息
     * @return 病案首页STANDARD信息集合
     */
    public List<MdedrecordsStandardInfo> selectMdedrecordsStandardInfoList(MdedrecordsStandardInfo mdedrecordsStandardInfo);

    /**
     * 新增病案首页STANDARD信息
     *
     * @param mdedrecordsStandardInfo 病案首页STANDARD信息
     * @return 结果
     */
    public int insertMdedrecordsStandardInfo(MdedrecordsStandardInfo mdedrecordsStandardInfo);

    /**
     * 修改病案首页STANDARD信息
     *
     * @param mdedrecordsStandardInfo 病案首页STANDARD信息
     * @return 结果
     */
    public int updateMdedrecordsStandardInfo(MdedrecordsStandardInfo mdedrecordsStandardInfo);

    /**
     * 批量删除病案首页STANDARD信息
     *
     * @param mdedrecordsStandardInfoIds 需要删除的病案首页STANDARD信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsStandardInfoByMdedrecordsStandardInfoIds(String mdedrecordsStandardInfoIds);

    /**
     * 删除病案首页STANDARD信息信息
     *
     * @param mdedrecordsStandardInfoId 病案首页STANDARD信息主键
     * @return 结果
     */
    public int deleteMdedrecordsStandardInfoByMdedrecordsStandardInfoId(Long mdedrecordsStandardInfoId);
}

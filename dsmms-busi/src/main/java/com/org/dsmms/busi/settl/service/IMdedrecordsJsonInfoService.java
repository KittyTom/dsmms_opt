package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsJsonInfo;

/**
 * 病案首页JSON信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsJsonInfoService {
    /**
     * 查询病案首页JSON信息
     *
     * @param mdedrecordsJsonInfoId 病案首页JSON信息主键
     * @return 病案首页JSON信息
     */
    public MdedrecordsJsonInfo selectMdedrecordsJsonInfoByMdedrecordsJsonInfoId(Long mdedrecordsJsonInfoId);

    /**
     * 查询病案首页JSON信息列表
     *
     * @param mdedrecordsJsonInfo 病案首页JSON信息
     * @return 病案首页JSON信息集合
     */
    public List<MdedrecordsJsonInfo> selectMdedrecordsJsonInfoList(MdedrecordsJsonInfo mdedrecordsJsonInfo);

    /**
     * 新增病案首页JSON信息
     *
     * @param mdedrecordsJsonInfo 病案首页JSON信息
     * @return 结果
     */
    public int insertMdedrecordsJsonInfo(MdedrecordsJsonInfo mdedrecordsJsonInfo);

    /**
     * 修改病案首页JSON信息
     *
     * @param mdedrecordsJsonInfo 病案首页JSON信息
     * @return 结果
     */
    public int updateMdedrecordsJsonInfo(MdedrecordsJsonInfo mdedrecordsJsonInfo);

    /**
     * 批量删除病案首页JSON信息
     *
     * @param mdedrecordsJsonInfoIds 需要删除的病案首页JSON信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsJsonInfoByMdedrecordsJsonInfoIds(String mdedrecordsJsonInfoIds);

    /**
     * 删除病案首页JSON信息信息
     *
     * @param mdedrecordsJsonInfoId 病案首页JSON信息主键
     * @return 结果
     */
    public int deleteMdedrecordsJsonInfoByMdedrecordsJsonInfoId(Long mdedrecordsJsonInfoId);
}

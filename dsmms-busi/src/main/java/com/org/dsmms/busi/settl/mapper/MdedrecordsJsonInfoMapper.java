package com.org.dsmms.busi.settl.mapper;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsJsonInfo;

/**
 * 病案首页JSON信息Mapper接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface MdedrecordsJsonInfoMapper {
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
     * 删除病案首页JSON信息
     *
     * @param mdedrecordsJsonInfoId 病案首页JSON信息主键
     * @return 结果
     */
    public int deleteMdedrecordsJsonInfoByMdedrecordsJsonInfoId(Long mdedrecordsJsonInfoId);

    /**
     * 批量删除病案首页JSON信息
     *
     * @param mdedrecordsJsonInfoIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteMdedrecordsJsonInfoByMdedrecordsJsonInfoIds(String[] mdedrecordsJsonInfoIds);
}

package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsFeeInfo;

/**
 * 病案首页费用信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsFeeInfoService {
    /**
     * 查询病案首页费用信息
     *
     * @param mdedrecordsFeeInfoId 病案首页费用信息主键
     * @return 病案首页费用信息
     */
    public MdedrecordsFeeInfo selectMdedrecordsFeeInfoByMdedrecordsFeeInfoId(Long mdedrecordsFeeInfoId);

    /**
     * 查询病案首页费用信息列表
     *
     * @param mdedrecordsFeeInfo 病案首页费用信息
     * @return 病案首页费用信息集合
     */
    public List<MdedrecordsFeeInfo> selectMdedrecordsFeeInfoList(MdedrecordsFeeInfo mdedrecordsFeeInfo);

    /**
     * 新增病案首页费用信息
     *
     * @param mdedrecordsFeeInfo 病案首页费用信息
     * @return 结果
     */
    public int insertMdedrecordsFeeInfo(MdedrecordsFeeInfo mdedrecordsFeeInfo);

    /**
     * 修改病案首页费用信息
     *
     * @param mdedrecordsFeeInfo 病案首页费用信息
     * @return 结果
     */
    public int updateMdedrecordsFeeInfo(MdedrecordsFeeInfo mdedrecordsFeeInfo);

    /**
     * 批量删除病案首页费用信息
     *
     * @param mdedrecordsFeeInfoIds 需要删除的病案首页费用信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsFeeInfoByMdedrecordsFeeInfoIds(String mdedrecordsFeeInfoIds);

    /**
     * 删除病案首页费用信息信息
     *
     * @param mdedrecordsFeeInfoId 病案首页费用信息主键
     * @return 结果
     */
    public int deleteMdedrecordsFeeInfoByMdedrecordsFeeInfoId(Long mdedrecordsFeeInfoId);
}

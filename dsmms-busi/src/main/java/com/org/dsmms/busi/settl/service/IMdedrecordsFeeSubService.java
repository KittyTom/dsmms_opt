package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsFeeSub;

/**
 * 病案首页费用子项目信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsFeeSubService {
    /**
     * 查询病案首页费用子项目信息
     *
     * @param mdedrecordsFeeSubId 病案首页费用子项目信息主键
     * @return 病案首页费用子项目信息
     */
    public MdedrecordsFeeSub selectMdedrecordsFeeSubByMdedrecordsFeeSubId(Long mdedrecordsFeeSubId);

    /**
     * 查询病案首页费用子项目信息列表
     *
     * @param mdedrecordsFeeSub 病案首页费用子项目信息
     * @return 病案首页费用子项目信息集合
     */
    public List<MdedrecordsFeeSub> selectMdedrecordsFeeSubList(MdedrecordsFeeSub mdedrecordsFeeSub);

    /**
     * 新增病案首页费用子项目信息
     *
     * @param mdedrecordsFeeSub 病案首页费用子项目信息
     * @return 结果
     */
    public int insertMdedrecordsFeeSub(MdedrecordsFeeSub mdedrecordsFeeSub);

    /**
     * 修改病案首页费用子项目信息
     *
     * @param mdedrecordsFeeSub 病案首页费用子项目信息
     * @return 结果
     */
    public int updateMdedrecordsFeeSub(MdedrecordsFeeSub mdedrecordsFeeSub);

    /**
     * 批量删除病案首页费用子项目信息
     *
     * @param mdedrecordsFeeSubIds 需要删除的病案首页费用子项目信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsFeeSubByMdedrecordsFeeSubIds(String mdedrecordsFeeSubIds);

    /**
     * 删除病案首页费用子项目信息信息
     *
     * @param mdedrecordsFeeSubId 病案首页费用子项目信息主键
     * @return 结果
     */
    public int deleteMdedrecordsFeeSubByMdedrecordsFeeSubId(Long mdedrecordsFeeSubId);
}

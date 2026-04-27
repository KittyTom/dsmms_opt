package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.settl.domain.MdedrecordsSurgeryExtend;

/**
 * 病案首页Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsSurgeryExtendService {
    /**
     * 查询病案首页
     *
     * @param mdedrecordsSurgeryExtendId 病案首页主键
     * @return 病案首页
     */
    public MdedrecordsSurgeryExtend selectMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendId(Long mdedrecordsSurgeryExtendId);

    /**
     * 查询病案首页列表
     *
     * @param mdedrecordsSurgeryExtend 病案首页
     * @return 病案首页集合
     */
    public List<MdedrecordsSurgeryExtend> selectMdedrecordsSurgeryExtendList(MdedrecordsSurgeryExtend mdedrecordsSurgeryExtend);

    /**
     * 新增病案首页
     *
     * @param mdedrecordsSurgeryExtend 病案首页
     * @return 结果
     */
    public int insertMdedrecordsSurgeryExtend(MdedrecordsSurgeryExtend mdedrecordsSurgeryExtend);

    /**
     * 修改病案首页
     *
     * @param mdedrecordsSurgeryExtend 病案首页
     * @return 结果
     */
    public int updateMdedrecordsSurgeryExtend(MdedrecordsSurgeryExtend mdedrecordsSurgeryExtend);

    /**
     * 批量删除病案首页
     *
     * @param mdedrecordsSurgeryExtendIds 需要删除的病案首页主键集合
     * @return 结果
     */
    public int deleteMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendIds(String mdedrecordsSurgeryExtendIds);

    /**
     * 删除病案首页信息
     *
     * @param mdedrecordsSurgeryExtendId 病案首页主键
     * @return 结果
     */
    public int deleteMdedrecordsSurgeryExtendByMdedrecordsSurgeryExtendId(Long mdedrecordsSurgeryExtendId);
}

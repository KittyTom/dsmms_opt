package com.org.dsmms.busi.settl.service;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.MedrecordQuality;
import com.org.dsmms.busi.settl.domain.MdedrecordsQuality;

/**
 * 病案首页质控信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMdedrecordsQualityService {
    /**
     * 查询病案首页质控信息
     *
     * @param mdedrecordsQualityId 病案首页质控信息主键
     * @return 病案首页质控信息
     */
    public MdedrecordsQuality selectMdedrecordsQualityByMdedrecordsQualityId(Long mdedrecordsQualityId);

    /**
     * 查询病案首页质控信息列表
     *
     * @param mdedrecordsQuality 病案首页质控信息
     * @return 病案首页质控信息集合
     */
    public List<MdedrecordsQuality> selectMdedrecordsQualityList(MdedrecordsQuality mdedrecordsQuality);

    /**
     * 新增病案首页质控信息
     *
     * @param mdedrecordsQuality 病案首页质控信息
     * @return 结果
     */
    public int insertMdedrecordsQuality(MdedrecordsQuality mdedrecordsQuality);

    /**
     * 修改病案首页质控信息
     *
     * @param mdedrecordsQuality 病案首页质控信息
     * @return 结果
     */
    public int updateMdedrecordsQuality(MdedrecordsQuality mdedrecordsQuality);

    /**
     * 批量删除病案首页质控信息
     *
     * @param mdedrecordsQualityIds 需要删除的病案首页质控信息主键集合
     * @return 结果
     */
    public int deleteMdedrecordsQualityByMdedrecordsQualityIds(String mdedrecordsQualityIds);

    /**
     * 删除病案首页质控信息信息
     *
     * @param mdedrecordsQualityId 病案首页质控信息主键
     * @return 结果
     */
    public int deleteMdedrecordsQualityByMdedrecordsQualityId(Long mdedrecordsQualityId);
}

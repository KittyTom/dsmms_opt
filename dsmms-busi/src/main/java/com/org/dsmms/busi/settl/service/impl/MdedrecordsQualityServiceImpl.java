package com.org.dsmms.busi.settl.service.impl;

import java.util.List;

import com.org.dsmms.busi.homepage.domain.MedrecordQuality;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.settl.mapper.MdedrecordsQualityMapper;
import com.org.dsmms.busi.settl.domain.MdedrecordsQuality;
import com.org.dsmms.busi.settl.service.IMdedrecordsQualityService;
import com.org.dsmms.common.core.text.Convert;

/**
 * 病案首页质控信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class MdedrecordsQualityServiceImpl implements IMdedrecordsQualityService {
    @Autowired
    private MdedrecordsQualityMapper mdedrecordsQualityMapper;

    /**
     * 查询病案首页质控信息
     *
     * @param mdedrecordsQualityId 病案首页质控信息主键
     * @return 病案首页质控信息
     */
    @Override
    public MdedrecordsQuality selectMdedrecordsQualityByMdedrecordsQualityId(Long mdedrecordsQualityId) {
        return mdedrecordsQualityMapper.selectMdedrecordsQualityByMdedrecordsQualityId(mdedrecordsQualityId);
    }

    /**
     * 查询病案首页质控信息列表
     *
     * @param mdedrecordsQuality 病案首页质控信息
     * @return 病案首页质控信息
     */
    @Override
    public List<MdedrecordsQuality> selectMdedrecordsQualityList(MdedrecordsQuality mdedrecordsQuality) {
        return mdedrecordsQualityMapper.selectMdedrecordsQualityList(mdedrecordsQuality);
    }

    /**
     * 新增病案首页质控信息
     *
     * @param mdedrecordsQuality 病案首页质控信息
     * @return 结果
     */
    @Override
    public int insertMdedrecordsQuality(MdedrecordsQuality mdedrecordsQuality) {
        return mdedrecordsQualityMapper.insertMdedrecordsQuality(mdedrecordsQuality);
    }

    /**
     * 修改病案首页质控信息
     *
     * @param mdedrecordsQuality 病案首页质控信息
     * @return 结果
     */
    @Override
    public int updateMdedrecordsQuality(MdedrecordsQuality mdedrecordsQuality) {
        return mdedrecordsQualityMapper.updateMdedrecordsQuality(mdedrecordsQuality);
    }

    /**
     * 批量删除病案首页质控信息
     *
     * @param mdedrecordsQualityIds 需要删除的病案首页质控信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsQualityByMdedrecordsQualityIds(String mdedrecordsQualityIds) {
        return mdedrecordsQualityMapper.deleteMdedrecordsQualityByMdedrecordsQualityIds(Convert.toStrArray(mdedrecordsQualityIds));
    }

    /**
     * 删除病案首页质控信息信息
     *
     * @param mdedrecordsQualityId 病案首页质控信息主键
     * @return 结果
     */
    @Override
    public int deleteMdedrecordsQualityByMdedrecordsQualityId(Long mdedrecordsQualityId) {
        return mdedrecordsQualityMapper.deleteMdedrecordsQualityByMdedrecordsQualityId(mdedrecordsQualityId);
    }
}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtendHis;
import com.org.dsmms.busi.homepage.mapper.HomepageDiagnosisExtendHisMapper;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisExtendHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页诊断信息扩展历史Service业务层处理
 *
 * @author Captain
 * @date 2022-12-23
 */
@Service
public class HomepageDiagnosisExtendHisServiceImpl implements IHomepageDiagnosisExtendHisService {
    @Autowired
    private HomepageDiagnosisExtendHisMapper homepageDiagnosisExtendHisMapper;

    /**
     * 查询病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHisId 病案首页诊断信息扩展历史主键
     * @return 病案首页诊断信息扩展历史
     */
    @Override
    public HomepageDiagnosisExtendHis selectHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisId(Long homepageDiagnosisExtendHisId) {
        return homepageDiagnosisExtendHisMapper.selectHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisId(homepageDiagnosisExtendHisId);
    }

    /**
     * 查询病案首页诊断信息扩展历史列表
     *
     * @param homepageDiagnosisExtendHis 病案首页诊断信息扩展历史
     * @return 病案首页诊断信息扩展历史
     */
    @Override
    public List<HomepageDiagnosisExtendHis> selectHomepageDiagnosisExtendHisList(HomepageDiagnosisExtendHis homepageDiagnosisExtendHis) {
        return homepageDiagnosisExtendHisMapper.selectHomepageDiagnosisExtendHisList(homepageDiagnosisExtendHis);
    }

    /**
     * 新增病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHis 病案首页诊断信息扩展历史
     * @return 结果
     */
    @Override
    public int insertHomepageDiagnosisExtendHis(HomepageDiagnosisExtendHis homepageDiagnosisExtendHis) {
        return homepageDiagnosisExtendHisMapper.insertHomepageDiagnosisExtendHis(homepageDiagnosisExtendHis);
    }

    /**
     * 修改病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHis 病案首页诊断信息扩展历史
     * @return 结果
     */
    @Override
    public int updateHomepageDiagnosisExtendHis(HomepageDiagnosisExtendHis homepageDiagnosisExtendHis) {
        return homepageDiagnosisExtendHisMapper.updateHomepageDiagnosisExtendHis(homepageDiagnosisExtendHis);
    }

    /**
     * 批量删除病案首页诊断信息扩展历史
     *
     * @param homepageDiagnosisExtendHisIds 需要删除的病案首页诊断信息扩展历史主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisIds(String homepageDiagnosisExtendHisIds) {
        return homepageDiagnosisExtendHisMapper.deleteHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisIds(Convert.toStrArray(homepageDiagnosisExtendHisIds));
    }

    /**
     * 删除病案首页诊断信息扩展历史信息
     *
     * @param homepageDiagnosisExtendHisId 病案首页诊断信息扩展历史主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisId(Long homepageDiagnosisExtendHisId) {
        return homepageDiagnosisExtendHisMapper.deleteHomepageDiagnosisExtendHisByHomepageDiagnosisExtendHisId(homepageDiagnosisExtendHisId);
    }
}

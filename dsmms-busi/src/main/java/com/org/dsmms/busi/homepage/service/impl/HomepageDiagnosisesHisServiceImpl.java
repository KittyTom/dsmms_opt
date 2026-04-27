package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisesHis;
import com.org.dsmms.busi.homepage.mapper.HomepageDiagnosisesHisMapper;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisesHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页诊断信息历史Service业务层处理
 *
 * @author Captain
 * @date 2023-09-06
 */
@Service
public class HomepageDiagnosisesHisServiceImpl implements IHomepageDiagnosisesHisService {
    @Autowired
    private HomepageDiagnosisesHisMapper homepageDiagnosisesHisMapper;

    /**
     * 查询病案首页诊断信息历史
     *
     * @param homepageDiagnosisHisId 病案首页诊断信息历史主键
     * @return 病案首页诊断信息历史
     */
    @Override
    public HomepageDiagnosisesHis selectHomepageDiagnosisesHisByHomepageDiagnosisHisId(Long homepageDiagnosisHisId) {
        return homepageDiagnosisesHisMapper.selectHomepageDiagnosisesHisByHomepageDiagnosisHisId(homepageDiagnosisHisId);
    }

    /**
     * 查询病案首页诊断信息历史列表
     *
     * @param homepageDiagnosisesHis 病案首页诊断信息历史
     * @return 病案首页诊断信息历史
     */
    @Override
    public List<HomepageDiagnosisesHis> selectHomepageDiagnosisesHisList(HomepageDiagnosisesHis homepageDiagnosisesHis) {
        return homepageDiagnosisesHisMapper.selectHomepageDiagnosisesHisList(homepageDiagnosisesHis);
    }

    /**
     * 新增病案首页诊断信息历史
     *
     * @param homepageDiagnosisesHis 病案首页诊断信息历史
     * @return 结果
     */
    @Override
    public int insertHomepageDiagnosisesHis(HomepageDiagnosisesHis homepageDiagnosisesHis) {
        return homepageDiagnosisesHisMapper.insertHomepageDiagnosisesHis(homepageDiagnosisesHis);
    }

    /**
     * 修改病案首页诊断信息历史
     *
     * @param homepageDiagnosisesHis 病案首页诊断信息历史
     * @return 结果
     */
    @Override
    public int updateHomepageDiagnosisesHis(HomepageDiagnosisesHis homepageDiagnosisesHis) {
        return homepageDiagnosisesHisMapper.updateHomepageDiagnosisesHis(homepageDiagnosisesHis);
    }

    /**
     * 批量删除病案首页诊断信息历史
     *
     * @param homepageDiagnosisHisIds 需要删除的病案首页诊断信息历史主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisesHisByHomepageDiagnosisHisIds(String homepageDiagnosisHisIds) {
        return homepageDiagnosisesHisMapper.deleteHomepageDiagnosisesHisByHomepageDiagnosisHisIds(Convert.toStrArray(homepageDiagnosisHisIds));
    }

    /**
     * 删除病案首页诊断信息历史信息
     *
     * @param homepageDiagnosisHisId 病案首页诊断信息历史主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisesHisByHomepageDiagnosisHisId(Long homepageDiagnosisHisId) {
        return homepageDiagnosisesHisMapper.deleteHomepageDiagnosisesHisByHomepageDiagnosisHisId(homepageDiagnosisHisId);
    }
}

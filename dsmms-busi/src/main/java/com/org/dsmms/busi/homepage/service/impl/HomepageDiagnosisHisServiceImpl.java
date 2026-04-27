package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisHis;
import com.org.dsmms.busi.homepage.mapper.HomepageDiagnosisHisMapper;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页诊断信息历史Service业务层处理
 *
 * @author Captain
 * @date 2023-03-27
 */
@Service
public class HomepageDiagnosisHisServiceImpl implements IHomepageDiagnosisHisService {
    @Autowired
    private HomepageDiagnosisHisMapper homepageDiagnosisHisMapper;

    /**
     * 查询病案首页诊断信息历史
     *
     * @param homepageDiagnosisHisId 病案首页诊断信息历史主键
     * @return 病案首页诊断信息历史
     */
    @Override
    public HomepageDiagnosisHis selectHomepageDiagnosisHisByHomepageDiagnosisHisId(Long homepageDiagnosisHisId) {
        return homepageDiagnosisHisMapper.selectHomepageDiagnosisHisByHomepageDiagnosisHisId(homepageDiagnosisHisId);
    }

    /**
     * 查询病案首页诊断信息历史列表
     *
     * @param homepageDiagnosisHis 病案首页诊断信息历史
     * @return 病案首页诊断信息历史
     */
    @Override
    public List<HomepageDiagnosisHis> selectHomepageDiagnosisHisList(HomepageDiagnosisHis homepageDiagnosisHis) {
        return homepageDiagnosisHisMapper.selectHomepageDiagnosisHisList(homepageDiagnosisHis);
    }

    /**
     * 新增病案首页诊断信息历史
     *
     * @param homepageDiagnosisHis 病案首页诊断信息历史
     * @return 结果
     */
    @Override
    public int insertHomepageDiagnosisHis(HomepageDiagnosisHis homepageDiagnosisHis) {
        return homepageDiagnosisHisMapper.insertHomepageDiagnosisHis(homepageDiagnosisHis);
    }

    /**
     * 修改病案首页诊断信息历史
     *
     * @param homepageDiagnosisHis 病案首页诊断信息历史
     * @return 结果
     */
    @Override
    public int updateHomepageDiagnosisHis(HomepageDiagnosisHis homepageDiagnosisHis) {
        return homepageDiagnosisHisMapper.updateHomepageDiagnosisHis(homepageDiagnosisHis);
    }

    /**
     * 批量删除病案首页诊断信息历史
     *
     * @param homepageDiagnosisHisIds 需要删除的病案首页诊断信息历史主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisHisByHomepageDiagnosisHisIds(String homepageDiagnosisHisIds) {
        return homepageDiagnosisHisMapper.deleteHomepageDiagnosisHisByHomepageDiagnosisHisIds(Convert.toStrArray(homepageDiagnosisHisIds));
    }

    /**
     * 删除病案首页诊断信息历史信息
     *
     * @param homepageDiagnosisHisId 病案首页诊断信息历史主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisHisByHomepageDiagnosisHisId(Long homepageDiagnosisHisId) {
        return homepageDiagnosisHisMapper.deleteHomepageDiagnosisHisByHomepageDiagnosisHisId(homepageDiagnosisHisId);
    }
}

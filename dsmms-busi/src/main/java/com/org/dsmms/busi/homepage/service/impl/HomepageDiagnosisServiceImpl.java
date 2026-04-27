package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosis;
import com.org.dsmms.busi.homepage.mapper.HomepageDiagnosisMapper;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 病案首页诊断信息Service业务层处理
 *
 * @author Captain
 * @date 2023-03-27
 */
@Service
public class HomepageDiagnosisServiceImpl implements IHomepageDiagnosisService {
    @Autowired
    private HomepageDiagnosisMapper homepageDiagnosisMapper;

    /**
     * 查询病案首页诊断信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 病案首页诊断信息
     */
    @Override
    public HomepageDiagnosis selectHomepageDiagnosisByHomepageDiagnosisId(Long homepageDiagnosisId) {
        return homepageDiagnosisMapper.selectHomepageDiagnosisByHomepageDiagnosisId(homepageDiagnosisId);
    }

    /**
     * 查询病案首页诊断信息列表
     *
     * @param homepageDiagnosis 病案首页诊断信息
     * @return 病案首页诊断信息
     */
    @Override
    public List<HomepageDiagnosis> selectHomepageDiagnosisList(HomepageDiagnosis homepageDiagnosis) {
        return homepageDiagnosisMapper.selectHomepageDiagnosisList(homepageDiagnosis);
    }

    /**
     * 新增病案首页诊断信息
     *
     * @param homepageDiagnosis 病案首页诊断信息
     * @return 结果
     */
    @Override
    public int insertHomepageDiagnosis(HomepageDiagnosis homepageDiagnosis) {
        return homepageDiagnosisMapper.insertHomepageDiagnosis(homepageDiagnosis);
    }

    /**
     * 修改病案首页诊断信息
     *
     * @param homepageDiagnosis 病案首页诊断信息
     * @return 结果
     */
    @Override
    public int updateHomepageDiagnosis(HomepageDiagnosis homepageDiagnosis) {
        return homepageDiagnosisMapper.updateHomepageDiagnosis(homepageDiagnosis);
    }

    /**
     * 批量删除病案首页诊断信息
     *
     * @param homepageDiagnosisIds 需要删除的病案首页诊断信息主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisByHomepageDiagnosisIds(String homepageDiagnosisIds) {
        return homepageDiagnosisMapper.deleteHomepageDiagnosisByHomepageDiagnosisIds(Convert.toStrArray(homepageDiagnosisIds));
    }

    /**
     * 删除病案首页诊断信息信息
     *
     * @param homepageDiagnosisId 病案首页诊断信息主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisByHomepageDiagnosisId(Long homepageDiagnosisId) {
        return homepageDiagnosisMapper.deleteHomepageDiagnosisByHomepageDiagnosisId(homepageDiagnosisId);
    }

    @Override
    public void updateHomepageDiagnosisByAdmission(HomepageDiagnosis homepageDiagnosis) {
        homepageDiagnosisMapper.updateHomepageDiagnosisByAdmission(homepageDiagnosis);
    }


}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisAttrHis;
import com.org.dsmms.busi.homepage.mapper.HomepageDiagnosisAttrHisMapper;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisAttrHisService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 诊断明细属性历史Service业务层处理
 *
 * @author Captain
 * @date 2023-09-06
 */
@Service
public class HomepageDiagnosisAttrHisServiceImpl implements IHomepageDiagnosisAttrHisService {
    @Autowired
    private HomepageDiagnosisAttrHisMapper homepageDiagnosisAttrHisMapper;

    /**
     * 查询诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHisId 诊断明细属性历史主键
     * @return 诊断明细属性历史
     */
    @Override
    public HomepageDiagnosisAttrHis selectHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisId(Long homepageDiagnosisAttrHisId) {
        return homepageDiagnosisAttrHisMapper.selectHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisId(homepageDiagnosisAttrHisId);
    }

    /**
     * 查询诊断明细属性历史列表
     *
     * @param homepageDiagnosisAttrHis 诊断明细属性历史
     * @return 诊断明细属性历史
     */
    @Override
    public List<HomepageDiagnosisAttrHis> selectHomepageDiagnosisAttrHisList(HomepageDiagnosisAttrHis homepageDiagnosisAttrHis) {
        return homepageDiagnosisAttrHisMapper.selectHomepageDiagnosisAttrHisList(homepageDiagnosisAttrHis);
    }

    /**
     * 新增诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHis 诊断明细属性历史
     * @return 结果
     */
    @Override
    public int insertHomepageDiagnosisAttrHis(HomepageDiagnosisAttrHis homepageDiagnosisAttrHis) {
        return homepageDiagnosisAttrHisMapper.insertHomepageDiagnosisAttrHis(homepageDiagnosisAttrHis);
    }

    /**
     * 修改诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHis 诊断明细属性历史
     * @return 结果
     */
    @Override
    public int updateHomepageDiagnosisAttrHis(HomepageDiagnosisAttrHis homepageDiagnosisAttrHis) {
        return homepageDiagnosisAttrHisMapper.updateHomepageDiagnosisAttrHis(homepageDiagnosisAttrHis);
    }

    /**
     * 批量删除诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHisIds 需要删除的诊断明细属性历史主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisIds(String homepageDiagnosisAttrHisIds) {
        return homepageDiagnosisAttrHisMapper.deleteHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisIds(Convert.toStrArray(homepageDiagnosisAttrHisIds));
    }

    /**
     * 删除诊断明细属性历史信息
     *
     * @param homepageDiagnosisAttrHisId 诊断明细属性历史主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisId(Long homepageDiagnosisAttrHisId) {
        return homepageDiagnosisAttrHisMapper.deleteHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisId(homepageDiagnosisAttrHisId);
    }
}

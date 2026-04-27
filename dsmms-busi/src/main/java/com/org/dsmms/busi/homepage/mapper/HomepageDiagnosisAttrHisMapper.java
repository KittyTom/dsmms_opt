package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisAttrHis;

import java.util.List;

/**
 * 诊断明细属性历史Mapper接口
 *
 * @author Captain
 * @date 2023-09-06
 */
public interface HomepageDiagnosisAttrHisMapper {
    /**
     * 查询诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHisId 诊断明细属性历史主键
     * @return 诊断明细属性历史
     */
    public HomepageDiagnosisAttrHis selectHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisId(Long homepageDiagnosisAttrHisId);

    /**
     * 查询诊断明细属性历史列表
     *
     * @param homepageDiagnosisAttrHis 诊断明细属性历史
     * @return 诊断明细属性历史集合
     */
    public List<HomepageDiagnosisAttrHis> selectHomepageDiagnosisAttrHisList(HomepageDiagnosisAttrHis homepageDiagnosisAttrHis);

    /**
     * 新增诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHis 诊断明细属性历史
     * @return 结果
     */
    public int insertHomepageDiagnosisAttrHis(HomepageDiagnosisAttrHis homepageDiagnosisAttrHis);

    /**
     * 修改诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHis 诊断明细属性历史
     * @return 结果
     */
    public int updateHomepageDiagnosisAttrHis(HomepageDiagnosisAttrHis homepageDiagnosisAttrHis);

    /**
     * 删除诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHisId 诊断明细属性历史主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisId(Long homepageDiagnosisAttrHisId);

    /**
     * 批量删除诊断明细属性历史
     *
     * @param homepageDiagnosisAttrHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisAttrHisByHomepageDiagnosisAttrHisIds(String[] homepageDiagnosisAttrHisIds);
}

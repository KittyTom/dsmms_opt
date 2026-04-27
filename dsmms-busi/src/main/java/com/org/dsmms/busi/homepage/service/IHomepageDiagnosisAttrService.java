package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisAttr;

import java.util.List;

/**
 * 诊断明细属性Service接口
 *
 * @author Captain
 * @date 2023-09-05
 */
public interface IHomepageDiagnosisAttrService {
    /**
     * 查询诊断明细属性
     *
     * @param homepageDiagnosisAttrId 诊断明细属性主键
     * @return 诊断明细属性
     */
    public HomepageDiagnosisAttr selectHomepageDiagnosisAttrByHomepageDiagnosisAttrId(Long homepageDiagnosisAttrId);

    /**
     * 查询诊断明细属性列表
     *
     * @param homepageDiagnosisAttr 诊断明细属性
     * @return 诊断明细属性集合
     */
    public List<HomepageDiagnosisAttr> selectHomepageDiagnosisAttrList(HomepageDiagnosisAttr homepageDiagnosisAttr);

    /**
     * 新增诊断明细属性
     *
     * @param homepageDiagnosisAttr 诊断明细属性
     * @return 结果
     */
    public int insertHomepageDiagnosisAttr(HomepageDiagnosisAttr homepageDiagnosisAttr);

    /**
     * 修改诊断明细属性
     *
     * @param homepageDiagnosisAttr 诊断明细属性
     * @return 结果
     */
    public int updateHomepageDiagnosisAttr(HomepageDiagnosisAttr homepageDiagnosisAttr);

    /**
     * 批量删除诊断明细属性
     *
     * @param homepageDiagnosisAttrIds 需要删除的诊断明细属性主键集合
     * @return 结果
     */
    public int deleteHomepageDiagnosisAttrByHomepageDiagnosisAttrIds(String homepageDiagnosisAttrIds);

    /**
     * 删除诊断明细属性信息
     *
     * @param homepageDiagnosisAttrId 诊断明细属性主键
     * @return 结果
     */
    public int deleteHomepageDiagnosisAttrByHomepageDiagnosisAttrId(Long homepageDiagnosisAttrId);
}

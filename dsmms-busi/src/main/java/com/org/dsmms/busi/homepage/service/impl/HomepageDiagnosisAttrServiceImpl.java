package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisAttr;
import com.org.dsmms.busi.homepage.mapper.HomepageDiagnosisAttrMapper;
import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisAttrService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 诊断明细属性Service业务层处理
 *
 * @author Captain
 * @date 2023-09-05
 */
@Service
public class HomepageDiagnosisAttrServiceImpl implements IHomepageDiagnosisAttrService {
    @Autowired
    private HomepageDiagnosisAttrMapper homepageDiagnosisAttrMapper;

    /**
     * 查询诊断明细属性
     *
     * @param homepageDiagnosisAttrId 诊断明细属性主键
     * @return 诊断明细属性
     */
    @Override
    public HomepageDiagnosisAttr selectHomepageDiagnosisAttrByHomepageDiagnosisAttrId(Long homepageDiagnosisAttrId) {
        return homepageDiagnosisAttrMapper.selectHomepageDiagnosisAttrByHomepageDiagnosisAttrId(homepageDiagnosisAttrId);
    }

    /**
     * 查询诊断明细属性列表
     *
     * @param homepageDiagnosisAttr 诊断明细属性
     * @return 诊断明细属性
     */
    @Override
    public List<HomepageDiagnosisAttr> selectHomepageDiagnosisAttrList(HomepageDiagnosisAttr homepageDiagnosisAttr) {
        return homepageDiagnosisAttrMapper.selectHomepageDiagnosisAttrList(homepageDiagnosisAttr);
    }

    /**
     * 新增诊断明细属性
     *
     * @param homepageDiagnosisAttr 诊断明细属性
     * @return 结果
     */
    @Override
    public int insertHomepageDiagnosisAttr(HomepageDiagnosisAttr homepageDiagnosisAttr) {
        return homepageDiagnosisAttrMapper.insertHomepageDiagnosisAttr(homepageDiagnosisAttr);
    }

    /**
     * 修改诊断明细属性
     *
     * @param homepageDiagnosisAttr 诊断明细属性
     * @return 结果
     */
    @Override
    public int updateHomepageDiagnosisAttr(HomepageDiagnosisAttr homepageDiagnosisAttr) {
        return homepageDiagnosisAttrMapper.updateHomepageDiagnosisAttr(homepageDiagnosisAttr);
    }

    /**
     * 批量删除诊断明细属性
     *
     * @param homepageDiagnosisAttrIds 需要删除的诊断明细属性主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisAttrByHomepageDiagnosisAttrIds(String homepageDiagnosisAttrIds) {
        return homepageDiagnosisAttrMapper.deleteHomepageDiagnosisAttrByHomepageDiagnosisAttrIds(Convert.toStrArray(homepageDiagnosisAttrIds));
    }

    /**
     * 删除诊断明细属性信息
     *
     * @param homepageDiagnosisAttrId 诊断明细属性主键
     * @return 结果
     */
    @Override
    public int deleteHomepageDiagnosisAttrByHomepageDiagnosisAttrId(Long homepageDiagnosisAttrId) {
        return homepageDiagnosisAttrMapper.deleteHomepageDiagnosisAttrByHomepageDiagnosisAttrId(homepageDiagnosisAttrId);
    }
}

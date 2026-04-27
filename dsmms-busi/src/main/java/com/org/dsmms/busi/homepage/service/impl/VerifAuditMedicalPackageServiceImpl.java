package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.homepage.domain.VerifAuditMedicalPackage;
import com.org.dsmms.busi.homepage.mapper.VerifAuditMedicalPackageMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditMedicalPackageService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 审核用医疗数据包关系Service业务层处理
 *
 * @author Captain
 * @date 2023-06-10
 */
@Service
public class VerifAuditMedicalPackageServiceImpl implements IVerifAuditMedicalPackageService {
    @Autowired
    private VerifAuditMedicalPackageMapper verifAuditMedicalPackageMapper;

    /**
     * 查询审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackageId 审核用医疗数据包关系主键
     * @return 审核用医疗数据包关系
     */
    @Override
    public VerifAuditMedicalPackage selectVerifAuditMedicalPackageByVerifAuditMedicalPackageId(Long verifAuditMedicalPackageId) {
        return verifAuditMedicalPackageMapper.selectVerifAuditMedicalPackageByVerifAuditMedicalPackageId(verifAuditMedicalPackageId);
    }

    /**
     * 查询审核用医疗数据包关系列表
     *
     * @param verifAuditMedicalPackage 审核用医疗数据包关系
     * @return 审核用医疗数据包关系
     */
    @Override
    public List<VerifAuditMedicalPackage> selectVerifAuditMedicalPackageList(VerifAuditMedicalPackage verifAuditMedicalPackage) {
        return verifAuditMedicalPackageMapper.selectVerifAuditMedicalPackageList(verifAuditMedicalPackage);
    }

    /**
     * 新增审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackage 审核用医疗数据包关系
     * @return 结果
     */
    @Override
    public int insertVerifAuditMedicalPackage(VerifAuditMedicalPackage verifAuditMedicalPackage) {
        return verifAuditMedicalPackageMapper.insertVerifAuditMedicalPackage(verifAuditMedicalPackage);
    }

    /**
     * 修改审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackage 审核用医疗数据包关系
     * @return 结果
     */
    @Override
    public int updateVerifAuditMedicalPackage(VerifAuditMedicalPackage verifAuditMedicalPackage) {
        return verifAuditMedicalPackageMapper.updateVerifAuditMedicalPackage(verifAuditMedicalPackage);
    }

    /**
     * 批量删除审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackageIds 需要删除的审核用医疗数据包关系主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditMedicalPackageByVerifAuditMedicalPackageIds(String verifAuditMedicalPackageIds) {
        return verifAuditMedicalPackageMapper.deleteVerifAuditMedicalPackageByVerifAuditMedicalPackageIds(Convert.toStrArray(verifAuditMedicalPackageIds));
    }

    /**
     * 删除审核用医疗数据包关系信息
     *
     * @param verifAuditMedicalPackageId 审核用医疗数据包关系主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditMedicalPackageByVerifAuditMedicalPackageId(Long verifAuditMedicalPackageId) {
        return verifAuditMedicalPackageMapper.deleteVerifAuditMedicalPackageByVerifAuditMedicalPackageId(verifAuditMedicalPackageId);
    }

    @Override
    public List<VerifAuditMedicalPackage> selectVerifAuditMedicalPackageListAndCodeNbr(Long verifAuditRuleDictId, List<String> packagesIds) {
        return verifAuditMedicalPackageMapper.selectVerifAuditMedicalPackageListAndCodeNbr(verifAuditRuleDictId, packagesIds);
    }
}

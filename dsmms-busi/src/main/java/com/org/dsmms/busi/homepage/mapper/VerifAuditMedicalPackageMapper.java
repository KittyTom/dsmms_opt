package com.org.dsmms.busi.homepage.mapper;

import com.org.dsmms.busi.homepage.domain.VerifAuditMedicalPackage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 审核用医疗数据包关系Mapper接口
 *
 * @author Captain
 * @date 2023-06-10
 */
public interface VerifAuditMedicalPackageMapper {
    /**
     * 查询审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackageId 审核用医疗数据包关系主键
     * @return 审核用医疗数据包关系
     */
    public VerifAuditMedicalPackage selectVerifAuditMedicalPackageByVerifAuditMedicalPackageId(Long verifAuditMedicalPackageId);

    /**
     * 查询审核用医疗数据包关系列表
     *
     * @param verifAuditMedicalPackage 审核用医疗数据包关系
     * @return 审核用医疗数据包关系集合
     */
    public List<VerifAuditMedicalPackage> selectVerifAuditMedicalPackageList(VerifAuditMedicalPackage verifAuditMedicalPackage);

    /**
     * 新增审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackage 审核用医疗数据包关系
     * @return 结果
     */
    public int insertVerifAuditMedicalPackage(VerifAuditMedicalPackage verifAuditMedicalPackage);

    /**
     * 修改审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackage 审核用医疗数据包关系
     * @return 结果
     */
    public int updateVerifAuditMedicalPackage(VerifAuditMedicalPackage verifAuditMedicalPackage);

    /**
     * 删除审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackageId 审核用医疗数据包关系主键
     * @return 结果
     */
    public int deleteVerifAuditMedicalPackageByVerifAuditMedicalPackageId(Long verifAuditMedicalPackageId);

    /**
     * 批量删除审核用医疗数据包关系
     *
     * @param verifAuditMedicalPackageIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteVerifAuditMedicalPackageByVerifAuditMedicalPackageIds(String[] verifAuditMedicalPackageIds);

    /**
     * @description:
     * @Param : verifAuditRuleDictId 规则id
     * @Param : packagesIds 前置规则获取id
     * @Date: 2023/6/13 18:06
     * @Return: List<VerifAuditMedicalPackage>
     */
    List<VerifAuditMedicalPackage> selectVerifAuditMedicalPackageListAndCodeNbr(@Param("verifAuditRuleDictId") Long verifAuditRuleDictId, @Param("packagesIds") List<String> packagesIds);
}

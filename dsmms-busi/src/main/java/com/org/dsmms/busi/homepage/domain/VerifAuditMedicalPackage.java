package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 审核用医疗数据包关系对象 verif_audit_medical_package
 *
 * @author Captain
 * @date 2023-06-10
 */
public class VerifAuditMedicalPackage extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifAuditMedicalPackageId;

    /**
     * 记录审核规则表主键
     */
    private Long verifAuditRuleDictId;

    /**
     * 规则序号
     */
    private String ruleDictNbr;

    /**
     * 记录关联使用数据主键
     */
    private Long verifForeignKeyId;

    /**
     * 序号
     */
    private String serialNo;

    /**
     * 关系类型
     */
    private String relType;

    /**
     * 医疗数据包A编号
     */
    private String medicalPageCodeA;

    /**
     * 医疗数据包A名称
     */
    private String medicalPageNameA;

    /**
     * 医疗数据包B编号
     */
    private String medicalPageCodeB;

    /**
     * 医疗数据包B名称
     */
    private String medicalPageNameB;

    /**
     * 医疗数据包C编号
     */
    private String medicalPageCodeC;

    /**
     * 医疗数据包C名称
     */
    private String medicalPageNameC;

    /**
     * 门诊统计周期代码
     */
    private String statisPeriodOutpatientCode;

    /**
     * 门诊统计周期名称
     */
    private String statisPeriodOutpatientName;

    /**
     * 住院统计周期代码
     */
    private String statisPeriodInpatientCode;

    /**
     * 住院统计周期名称
     */
    private String statisPeriodInpatientName;

    /**
     * 政策依据
     */
    private String auditPursuant;

    /**
     * 前端提示信息
     */
    private String promptMessage;

    /**
     * 医疗数据包A计数
     */
    private String medicalPageNumA;

    /**
     * 医疗数据包B计数
     */
    private String medicalPageNumB;


    public void setVerifAuditMedicalPackageId(Long verifAuditMedicalPackageId) {
        this.verifAuditMedicalPackageId = verifAuditMedicalPackageId;
    }

    public Long getVerifAuditMedicalPackageId() {
        return verifAuditMedicalPackageId;
    }

    public void setVerifAuditRuleDictId(Long verifAuditRuleDictId) {
        this.verifAuditRuleDictId = verifAuditRuleDictId;
    }

    public Long getVerifAuditRuleDictId() {
        return verifAuditRuleDictId;
    }

    public void setRuleDictNbr(String ruleDictNbr) {
        this.ruleDictNbr = ruleDictNbr;
    }

    public String getRuleDictNbr() {
        return ruleDictNbr;
    }

    public void setVerifForeignKeyId(Long verifForeignKeyId) {
        this.verifForeignKeyId = verifForeignKeyId;
    }

    public Long getVerifForeignKeyId() {
        return verifForeignKeyId;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setRelType(String relType) {
        this.relType = relType;
    }

    public String getRelType() {
        return relType;
    }

    public void setMedicalPageCodeA(String medicalPageCodeA) {
        this.medicalPageCodeA = medicalPageCodeA;
    }

    public String getMedicalPageCodeA() {
        return medicalPageCodeA;
    }

    public void setMedicalPageNameA(String medicalPageNameA) {
        this.medicalPageNameA = medicalPageNameA;
    }

    public String getMedicalPageNameA() {
        return medicalPageNameA;
    }

    public void setMedicalPageCodeB(String medicalPageCodeB) {
        this.medicalPageCodeB = medicalPageCodeB;
    }

    public String getMedicalPageCodeB() {
        return medicalPageCodeB;
    }

    public void setMedicalPageNameB(String medicalPageNameB) {
        this.medicalPageNameB = medicalPageNameB;
    }

    public String getMedicalPageNameB() {
        return medicalPageNameB;
    }

    public void setMedicalPageCodeC(String medicalPageCodeC) {
        this.medicalPageCodeC = medicalPageCodeC;
    }

    public String getMedicalPageCodeC() {
        return medicalPageCodeC;
    }

    public void setMedicalPageNameC(String medicalPageNameC) {
        this.medicalPageNameC = medicalPageNameC;
    }

    public String getMedicalPageNameC() {
        return medicalPageNameC;
    }

    public void setStatisPeriodOutpatientCode(String statisPeriodOutpatientCode) {
        this.statisPeriodOutpatientCode = statisPeriodOutpatientCode;
    }

    public String getStatisPeriodOutpatientCode() {
        return statisPeriodOutpatientCode;
    }

    public void setStatisPeriodOutpatientName(String statisPeriodOutpatientName) {
        this.statisPeriodOutpatientName = statisPeriodOutpatientName;
    }

    public String getStatisPeriodOutpatientName() {
        return statisPeriodOutpatientName;
    }

    public void setStatisPeriodInpatientCode(String statisPeriodInpatientCode) {
        this.statisPeriodInpatientCode = statisPeriodInpatientCode;
    }

    public String getStatisPeriodInpatientCode() {
        return statisPeriodInpatientCode;
    }

    public void setStatisPeriodInpatientName(String statisPeriodInpatientName) {
        this.statisPeriodInpatientName = statisPeriodInpatientName;
    }

    public String getPromptMessage() {
        return promptMessage;
    }

    public void setPromptMessage(String promptMessage) {
        this.promptMessage = promptMessage;
    }

    public String getStatisPeriodInpatientName() {
        return statisPeriodInpatientName;
    }

    public void setAuditPursuant(String auditPursuant) {
        this.auditPursuant = auditPursuant;
    }

    public String getAuditPursuant() {
        return auditPursuant;
    }

    public void setMedicalPageNumA(String medicalPageNumA) {
        this.medicalPageNumA = medicalPageNumA;
    }

    public String getMedicalPageNumA() {
        return medicalPageNumA;
    }

    public void setMedicalPageNumB(String medicalPageNumB) {
        this.medicalPageNumB = medicalPageNumB;
    }

    public String getMedicalPageNumB() {
        return medicalPageNumB;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifAuditMedicalPackageId", getVerifAuditMedicalPackageId())
                .append("verifAuditRuleDictId", getVerifAuditRuleDictId())
                .append("ruleDictNbr", getRuleDictNbr())
                .append("verifForeignKeyId", getVerifForeignKeyId())
                .append("serialNo", getSerialNo())
                .append("relType", getRelType())
                .append("medicalPageCodeA", getMedicalPageCodeA())
                .append("medicalPageNameA", getMedicalPageNameA())
                .append("medicalPageCodeB", getMedicalPageCodeB())
                .append("medicalPageNameB", getMedicalPageNameB())
                .append("medicalPageCodeC", getMedicalPageCodeC())
                .append("medicalPageNameC", getMedicalPageNameC())
                .append("statisPeriodOutpatientCode", getStatisPeriodOutpatientCode())
                .append("statisPeriodOutpatientName", getStatisPeriodOutpatientName())
                .append("statisPeriodInpatientCode", getStatisPeriodInpatientCode())
                .append("statisPeriodInpatientName", getStatisPeriodInpatientName())
                .append("auditPursuant", getAuditPursuant())
                .append("medicalPageNumA", getMedicalPageNumA())
                .append("medicalPageNumB", getMedicalPageNumB())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .toString();
    }
}

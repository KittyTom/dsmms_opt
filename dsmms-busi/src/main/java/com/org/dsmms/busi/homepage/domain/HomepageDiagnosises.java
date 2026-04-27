package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页诊断信息对象 homepage_diagnosises
 *
 * @author Captain
 * @date 2023-09-05
 */
public class HomepageDiagnosises extends BaseEntity {

    /**
     * 记录主键
     */
    private Long homepageDiagnosisId;

    /**
     * 病案首页基本信息表主键
     */
    private String admissionNo;

    /**
     * 诊断名称
     */
    private String diagnosisName;

    /**
     * 诊断编码
     */
    private String diagnosisCode;

    /**
     * 诊断类型
     */
    private String diagnosisType;

    /**
     * 诊断类型名称
     */
    private String diagnosisTypeName;

    /**
     * 主诊断标识
     */
    private String maindiagFlag;

    /**
     * 入院病情类型
     */
    private String admCondType;

    /**
     * 入院病情类型名称
     */
    private String admCondName;

    /**
     * 属于那个方面的诊断门诊住院出院
     */
    private String diagField;

    /**
     * 排序序号
     */
    private Long diagnosisSort;

    /**
     * 疾病编码
     */
    private String diseaseCode;

    /**
     * 疾病名称
     */
    private String diseaseName;

    /**
     * 入院病情选项说明
     */
    private String imdeptStateCode;

    /**
     * 入院病情选项说明名称
     */
    private String imdeptStateName;

    /**
     * 损伤、中毒外部原因编码
     */
    private String damageCode;

    /**
     * 损伤、中毒外部原因名称
     */
    private String damageName;

    /**
     * 死亡患者尸检
     */
    private String autopsy;

    /**
     * 病理诊断编码
     */
    private String pathologyDiagCode;

    /**
     * 病理诊断名称
     */
    private String pathologyDiagName;

    /**
     * 病理号
     */
    private String pathologyNo;

    /**
     * 标准病理诊断名称
     */
    private String pathologyDiagStandard;


    public void setHomepageDiagnosisId(Long homepageDiagnosisId) {
        this.homepageDiagnosisId = homepageDiagnosisId;
    }

    public Long getHomepageDiagnosisId() {
        return homepageDiagnosisId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setDiagnosisName(String diagnosisName) {
        this.diagnosisName = diagnosisName;
    }

    public String getDiagnosisName() {
        return diagnosisName;
    }

    public void setDiagnosisCode(String diagnosisCode) {
        this.diagnosisCode = diagnosisCode;
    }

    public String getDiagnosisCode() {
        return diagnosisCode;
    }

    public void setDiagnosisType(String diagnosisType) {
        this.diagnosisType = diagnosisType;
    }

    public String getDiagnosisType() {
        return diagnosisType;
    }

    public void setDiagnosisTypeName(String diagnosisTypeName) {
        this.diagnosisTypeName = diagnosisTypeName;
    }

    public String getDiagnosisTypeName() {
        return diagnosisTypeName;
    }

    public void setMaindiagFlag(String maindiagFlag) {
        this.maindiagFlag = maindiagFlag;
    }

    public String getMaindiagFlag() {
        return maindiagFlag;
    }

    public void setAdmCondType(String admCondType) {
        this.admCondType = admCondType;
    }

    public String getAdmCondType() {
        return admCondType;
    }

    public void setAdmCondName(String admCondName) {
        this.admCondName = admCondName;
    }

    public String getAdmCondName() {
        return admCondName;
    }

    public void setDiagField(String diagField) {
        this.diagField = diagField;
    }

    public String getDiagField() {
        return diagField;
    }

    public void setDiagnosisSort(Long diagnosisSort) {
        this.diagnosisSort = diagnosisSort;
    }

    public Long getDiagnosisSort() {
        return diagnosisSort;
    }

    public void setDiseaseCode(String diseaseCode) {
        this.diseaseCode = diseaseCode;
    }

    public String getDiseaseCode() {
        return diseaseCode;
    }

    public void setDiseaseName(String diseaseName) {
        this.diseaseName = diseaseName;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public void setImdeptStateCode(String imdeptStateCode) {
        this.imdeptStateCode = imdeptStateCode;
    }

    public String getImdeptStateCode() {
        return imdeptStateCode;
    }

    public void setImdeptStateName(String imdeptStateName) {
        this.imdeptStateName = imdeptStateName;
    }

    public String getImdeptStateName() {
        return imdeptStateName;
    }

    public void setDamageCode(String damageCode) {
        this.damageCode = damageCode;
    }

    public String getDamageCode() {
        return damageCode;
    }

    public void setDamageName(String damageName) {
        this.damageName = damageName;
    }

    public String getDamageName() {
        return damageName;
    }

    public void setAutopsy(String autopsy) {
        this.autopsy = autopsy;
    }

    public String getAutopsy() {
        return autopsy;
    }

    public void setPathologyDiagCode(String pathologyDiagCode) {
        this.pathologyDiagCode = pathologyDiagCode;
    }

    public String getPathologyDiagCode() {
        return pathologyDiagCode;
    }

    public void setPathologyDiagName(String pathologyDiagName) {
        this.pathologyDiagName = pathologyDiagName;
    }

    public String getPathologyDiagName() {
        return pathologyDiagName;
    }

    public void setPathologyNo(String pathologyNo) {
        this.pathologyNo = pathologyNo;
    }

    public String getPathologyNo() {
        return pathologyNo;
    }

    public void setPathologyDiagStandard(String pathologyDiagStandard) {
        this.pathologyDiagStandard = pathologyDiagStandard;
    }

    public String getPathologyDiagStandard() {
        return pathologyDiagStandard;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("homepageDiagnosisId", getHomepageDiagnosisId())
                .append("admissionNo", getAdmissionNo())
                .append("diagnosisName", getDiagnosisName())
                .append("diagnosisCode", getDiagnosisCode())
                .append("diagnosisType", getDiagnosisType())
                .append("diagnosisTypeName", getDiagnosisTypeName())
                .append("maindiagFlag", getMaindiagFlag())
                .append("admCondType", getAdmCondType())
                .append("admCondName", getAdmCondName())
                .append("diagField", getDiagField())
                .append("diagnosisSort", getDiagnosisSort())
                .append("diseaseCode", getDiseaseCode())
                .append("diseaseName", getDiseaseName())
                .append("imdeptStateCode", getImdeptStateCode())
                .append("imdeptStateName", getImdeptStateName())
                .append("damageCode", getDamageCode())
                .append("damageName", getDamageName())
                .append("autopsy", getAutopsy())
                .append("pathologyDiagCode", getPathologyDiagCode())
                .append("pathologyDiagName", getPathologyDiagName())
                .append("pathologyNo", getPathologyNo())
                .append("pathologyDiagStandard", getPathologyDiagStandard())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("tenantCode", getTenantCode())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页病理信息对象 medrecord_pathology
 *
 * @author Captain
 * @date 2023-03-26
 */
public class MedrecordPathology extends BaseEntity {
    /**
     * 记录主键
     */
    private Long medrecordPathologyId;

    /**
     * 病案首页主键
     */
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    private String admissionNo;

    /**
     * 病案号
     */
    private String medicalRecordId;

    /**
     * 病理信息排序
     */
    private Long sort;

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

    /**
     * 来源医师ID
     */
    private String sourceDoctorId;

    /**
     * 来源部门ID
     */
    private String sourceDeptId;

    /**
     * 来源部门编码
     */
    private String sourceDeptCode;

    /**
     * 外部流水
     */
    private String extPathologyNo;

    /**
     * 外部流水2
     */
    private String extPathologyNbr;

    public void setMedrecordPathologyId(Long medrecordPathologyId) {
        this.medrecordPathologyId = medrecordPathologyId;
    }

    public Long getMedrecordPathologyId() {
        return medrecordPathologyId;
    }

    public void setMedicalHomePageId(Long medicalHomePageId) {
        this.medicalHomePageId = medicalHomePageId;
    }

    public Long getMedicalHomePageId() {
        return medicalHomePageId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setSort(Long sort) {
        this.sort = sort;
    }

    public Long getSort() {
        return sort;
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

    public void setSourceDoctorId(String sourceDoctorId) {
        this.sourceDoctorId = sourceDoctorId;
    }

    public String getSourceDoctorId() {
        return sourceDoctorId;
    }

    public void setSourceDeptId(String sourceDeptId) {
        this.sourceDeptId = sourceDeptId;
    }

    public String getSourceDeptId() {
        return sourceDeptId;
    }

    public void setSourceDeptCode(String sourceDeptCode) {
        this.sourceDeptCode = sourceDeptCode;
    }

    public String getSourceDeptCode() {
        return sourceDeptCode;
    }

    public void setExtPathologyNo(String extPathologyNo) {
        this.extPathologyNo = extPathologyNo;
    }

    public String getExtPathologyNo() {
        return extPathologyNo;
    }

    public void setExtPathologyNbr(String extPathologyNbr) {
        this.extPathologyNbr = extPathologyNbr;
    }

    public String getExtPathologyNbr() {
        return extPathologyNbr;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("medrecordPathologyId", getMedrecordPathologyId())
                .append("medicalHomePageId", getMedicalHomePageId()).append("admissionNo", getAdmissionNo())
                .append("medicalRecordId", getMedicalRecordId()).append("sort", getSort())
                .append("pathologyDiagCode", getPathologyDiagCode()).append("pathologyDiagName", getPathologyDiagName())
                .append("pathologyNo", getPathologyNo()).append("pathologyDiagStandard", getPathologyDiagStandard())
                .append("sourceDoctorId", getSourceDoctorId()).append("sourceDeptId", getSourceDeptId())
                .append("sourceDeptCode", getSourceDeptCode()).append("extPathologyNo", getExtPathologyNo())
                .append("extPathologyNbr", getExtPathologyNbr()).append("statusCd", getStatusCd())
                .append("createDate", getCreateDate()).append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff()).toString();
    }
}

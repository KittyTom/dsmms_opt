package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页质控信息对象 medrecord_quality
 *
 * @author Captain
 * @date 2023-03-22
 */
@ApiModel(value = "病案首页质控信息对象", description = "病案首页质控信息对象")
public class MedrecordQualityExc {

    /**
     * 记录主键
     */
    private Long medrecordQualityId;

    /**
     * 病案首页主键
     */
    @ApiModelProperty("病案首页主键")
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    private String admissionNo;

    /**
     * 病案号
     */
    @ApiModelProperty("病案号")
    private String medicalRecordId;

    /**
     * 病案质量
     */
    @ApiModelProperty("病案质量")
    private String mdedrecordsQualCode;

    /**
     * 病案质量名称
     */
    @ApiModelProperty("病案质量名称")
    private String mdedrecordsQualName;

    /**
     * 质控医师
     */
    @ApiModelProperty("质控医师")
    private String qualDoctor;

    /**
     * 质控医师编码
     */
    @ApiModelProperty(" 质控医师编码")
    private String qualDoctorCode;

    /**
     * 质控医师名称
     */
    @ApiModelProperty("质控医师名称")
    private String qualDoctorName;

    /**
     * 质控医师部门编码
     */
    @ApiModelProperty("质控医师部门编码")
    private String qualDoctorDeptCode;

    /**
     * 质控医师部门ID
     */
    @ApiModelProperty("质控医师部门ID")
    private String qualDoctorDeptId;

    /**
     * 质控医师部门名称
     */
    @ApiModelProperty("质控医师部门名称")
    private String qualDoctorDeptName;

    /**
     * 质控日期
     */
    @ApiModelProperty("质控日期")
    private Date qualDoctorTime;

    /**
     * 质控护师
     */
    @ApiModelProperty("质控护师")
    private String qualNurse;

    /**
     * 质控护师编码
     */
    @ApiModelProperty(" 质控护师编码")
    private String qualNurseCode;

    /**
     * 质控护师名称
     */
    @ApiModelProperty("质控护师名称")
    private String qualNurseName;

    /**
     * 质控护师部门编码
     */
    @ApiModelProperty("质控护师部门编码")
    private String qualNurseDeptCode;

    /**
     * 质控护师部门ID
     */
    @ApiModelProperty("质控护师部门ID")
    private String qualNurseDeptId;

    /**
     * 质控护师部门名称
     */
    @ApiModelProperty("质控护师部门名称")
    private String qualNurseDeptName;

    /**
     * 质控日期2
     */
    @ApiModelProperty("质控日期2")
    private Date qualNurseTime;

    public void setMedrecordQualityId(Long medrecordQualityId) {
        this.medrecordQualityId = medrecordQualityId;
    }

    public Long getMedrecordQualityId() {
        return medrecordQualityId;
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

    public void setMdedrecordsQualCode(String mdedrecordsQualCode) {
        this.mdedrecordsQualCode = mdedrecordsQualCode;
    }

    public String getMdedrecordsQualCode() {
        return mdedrecordsQualCode;
    }

    public void setMdedrecordsQualName(String mdedrecordsQualName) {
        this.mdedrecordsQualName = mdedrecordsQualName;
    }

    public String getMdedrecordsQualName() {
        return mdedrecordsQualName;
    }

    public void setQualDoctor(String qualDoctor) {
        this.qualDoctor = qualDoctor;
    }

    public String getQualDoctor() {
        return qualDoctor;
    }

    public void setQualDoctorCode(String qualDoctorCode) {
        this.qualDoctorCode = qualDoctorCode;
    }

    public String getQualDoctorCode() {
        return qualDoctorCode;
    }

    public void setQualDoctorName(String qualDoctorName) {
        this.qualDoctorName = qualDoctorName;
    }

    public String getQualDoctorName() {
        return qualDoctorName;
    }

    public void setQualDoctorDeptCode(String qualDoctorDeptCode) {
        this.qualDoctorDeptCode = qualDoctorDeptCode;
    }

    public String getQualDoctorDeptCode() {
        return qualDoctorDeptCode;
    }

    public void setQualDoctorDeptId(String qualDoctorDeptId) {
        this.qualDoctorDeptId = qualDoctorDeptId;
    }

    public String getQualDoctorDeptId() {
        return qualDoctorDeptId;
    }

    public void setQualDoctorDeptName(String qualDoctorDeptName) {
        this.qualDoctorDeptName = qualDoctorDeptName;
    }

    public String getQualDoctorDeptName() {
        return qualDoctorDeptName;
    }

    public void setQualDoctorTime(Date qualDoctorTime) {
        this.qualDoctorTime = qualDoctorTime;
    }

    public Date getQualDoctorTime() {
        return qualDoctorTime;
    }

    public void setQualNurse(String qualNurse) {
        this.qualNurse = qualNurse;
    }

    public String getQualNurse() {
        return qualNurse;
    }

    public void setQualNurseCode(String qualNurseCode) {
        this.qualNurseCode = qualNurseCode;
    }

    public String getQualNurseCode() {
        return qualNurseCode;
    }

    public void setQualNurseName(String qualNurseName) {
        this.qualNurseName = qualNurseName;
    }

    public String getQualNurseName() {
        return qualNurseName;
    }

    public void setQualNurseDeptCode(String qualNurseDeptCode) {
        this.qualNurseDeptCode = qualNurseDeptCode;
    }

    public String getQualNurseDeptCode() {
        return qualNurseDeptCode;
    }

    public void setQualNurseDeptId(String qualNurseDeptId) {
        this.qualNurseDeptId = qualNurseDeptId;
    }

    public String getQualNurseDeptId() {
        return qualNurseDeptId;
    }

    public void setQualNurseDeptName(String qualNurseDeptName) {
        this.qualNurseDeptName = qualNurseDeptName;
    }

    public String getQualNurseDeptName() {
        return qualNurseDeptName;
    }

    public void setQualNurseTime(Date qualNurseTime) {
        this.qualNurseTime = qualNurseTime;
    }

    public Date getQualNurseTime() {
        return qualNurseTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("medrecordQualityId", getMedrecordQualityId()).append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo()).append("medicalRecordId", getMedicalRecordId())
                .append("mdedrecordsQualCode", getMdedrecordsQualCode()).append("mdedrecordsQualName", getMdedrecordsQualName())
                .append("qualDoctor", getQualDoctor()).append("qualDoctorCode", getQualDoctorCode())
                .append("qualDoctorName", getQualDoctorName()).append("qualDoctorDeptCode", getQualDoctorDeptCode())
                .append("qualDoctorDeptId", getQualDoctorDeptId()).append("qualDoctorDeptName", getQualDoctorDeptName())
                .append("qualDoctorTime", getQualDoctorTime()).append("qualNurse", getQualNurse())
                .append("qualNurseCode", getQualNurseCode()).append("qualNurseName", getQualNurseName())
                .append("qualNurseDeptCode", getQualNurseDeptCode()).append("qualNurseDeptId", getQualNurseDeptId())
                .append("qualNurseDeptName", getQualNurseDeptName()).append("qualNurseTime", getQualNurseTime())
                .toString();
    }
}

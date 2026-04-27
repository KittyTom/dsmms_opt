package com.org.dsmms.busi.homepage.vo.exc;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页医生信息对象 medrecord_doctor_info
 *
 * @author Captain
 * @date 2023-03-22
 */
@ApiModel(value = " 病案首页医生信息对象", description = " 病案首页医生信息对象")
public class MedrecordDoctorInfoExc {

    /**
     * 记录主键
     */
    private Long medrecordDoctorInfoId;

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
     * 医师排序
     */
    @ApiModelProperty("医师排序")
    private Long sort;

    /**
     * 医师类型，科主任，副主任，主治医师等
     */
    @ApiModelProperty("医师类型，科主任，副主任，主治医师等")
    private String doctorType;

    /**
     * 医师名称
     */
    @ApiModelProperty("医师名称")
    private String doctorName;

    /**
     * 医师编码
     */
    @ApiModelProperty("医师编码")
    private String doctorCode;

    /**
     * 医师员工ID
     */
    @ApiModelProperty("医师员工ID")
    private String doctorId;

    /**
     * 部门ID
     */
    @ApiModelProperty("部门ID")
    private String deptId;

    /**
     * 部门编码
     */
    @ApiModelProperty("部门编码")
    private String deptCode;

    /**
     * 部门名称
     */
    @ApiModelProperty("部门名称")
    private String deptName;

    public void setMedrecordDoctorInfoId(Long medrecordDoctorInfoId) {
        this.medrecordDoctorInfoId = medrecordDoctorInfoId;
    }

    public Long getMedrecordDoctorInfoId() {
        return medrecordDoctorInfoId;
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

    public void setDoctorType(String doctorType) {
        this.doctorType = doctorType;
    }

    public String getDoctorType() {
        return doctorType;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }

    public String getDoctorCode() {
        return doctorCode;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("medrecordDoctorInfoId", getMedrecordDoctorInfoId())
                .append("medicalHomePageId", getMedicalHomePageId()).append("admissionNo", getAdmissionNo())
                .append("medicalRecordId", getMedicalRecordId()).append("sort", getSort())
                .append("doctorType", getDoctorType()).append("doctorName", getDoctorName())
                .append("doctorCode", getDoctorCode()).append("doctorId", getDoctorId())
                .append("deptId", getDeptId()).append("deptCode", getDeptCode())
                .append("deptName", getDeptName()).toString();
    }
}

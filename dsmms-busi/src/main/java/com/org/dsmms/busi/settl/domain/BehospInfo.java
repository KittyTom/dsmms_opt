package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 住院患者信息对象 behosp_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BehospInfo extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long behospInfoId;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private String patientId;

    /**
     * 单次就诊唯一标识号(与b02_1强关联且唯一)
     */
    @Excel(name = "单次就诊唯一标识号(与b02_1强关联且唯一)")
    private String visitSn;

    /**
     * 就诊卡号
     */
    @Excel(name = "就诊卡号")
    private String visitCardNo;

    /**
     * 病案号
     */
    @Excel(name = "病案号")
    private String medicalRecordNo;

    /**
     * 住院号
     */
    @Excel(name = "住院号")
    private String inpatientNo;

    /**
     * 住院次数
     */
    @Excel(name = "住院次数")
    private String hospitalizationTimes;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    private String NAME;

    /**
     * 入院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入院时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date admissionDatetime;

    /**
     * 当前科室代码
     */
    @Excel(name = "当前科室代码")
    private String currentDeptCode;

    /**
     * 当前科室名称
     */
    @Excel(name = "当前科室名称")
    private String currentDeptName;

    /**
     * 当前病房名称
     */
    @Excel(name = "当前病房名称")
    private String currentWardName;

    /**
     * 当前床位名称
     */
    @Excel(name = "当前床位名称")
    private String currentBedName;

    /**
     * 管床医生代码
     */
    @Excel(name = "管床医生代码")
    private String visitDoctorNo;

    /**
     * 出院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出院时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dischargeDatetime;

    /**
     * 出院科室编码
     */
    @Excel(name = "出院科室编码")
    private String dischargeDeptCode;

    /**
     * 出院科室名称
     */
    @Excel(name = "出院科室名称")
    private String dischargeDeptName;

    /**
     * 扩展字段1
     */
    @Excel(name = "扩展字段1")
    private String extendData1;

    /**
     * 扩展字段2
     */
    @Excel(name = "扩展字段2")
    private String extendData2;

    /**
     * 当前科室名称
     */
    @Excel(name = "当前科室名称")
    private String standardCurrentDeptName;

    /**
     * 出院科室名称
     */
    @Excel(name = "出院科室名称")
    private String standardDischargeDeptName;

    /**
     * 当前科室名称
     */
    @Excel(name = "当前科室名称")
    private String jsonCurrentDeptName;

    /**
     * 出院科室名称
     */
    @Excel(name = "出院科室名称")
    private String jsonDischargeDeptName;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setBehospInfoId(Long behospInfoId) {
        this.behospInfoId = behospInfoId;
    }

    public Long getBehospInfoId() {
        return behospInfoId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setVisitSn(String visitSn) {
        this.visitSn = visitSn;
    }

    public String getVisitSn() {
        return visitSn;
    }

    public void setVisitCardNo(String visitCardNo) {
        this.visitCardNo = visitCardNo;
    }

    public String getVisitCardNo() {
        return visitCardNo;
    }

    public void setMedicalRecordNo(String medicalRecordNo) {
        this.medicalRecordNo = medicalRecordNo;
    }

    public String getMedicalRecordNo() {
        return medicalRecordNo;
    }

    public void setInpatientNo(String inpatientNo) {
        this.inpatientNo = inpatientNo;
    }

    public String getInpatientNo() {
        return inpatientNo;
    }

    public void setHospitalizationTimes(String hospitalizationTimes) {
        this.hospitalizationTimes = hospitalizationTimes;
    }

    public String getHospitalizationTimes() {
        return hospitalizationTimes;
    }

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }

    public String getNAME() {
        return NAME;
    }

    public void setAdmissionDatetime(Date admissionDatetime) {
        this.admissionDatetime = admissionDatetime;
    }

    public Date getAdmissionDatetime() {
        return admissionDatetime;
    }

    public void setCurrentDeptCode(String currentDeptCode) {
        this.currentDeptCode = currentDeptCode;
    }

    public String getCurrentDeptCode() {
        return currentDeptCode;
    }

    public void setCurrentDeptName(String currentDeptName) {
        this.currentDeptName = currentDeptName;
    }

    public String getCurrentDeptName() {
        return currentDeptName;
    }

    public void setCurrentWardName(String currentWardName) {
        this.currentWardName = currentWardName;
    }

    public String getCurrentWardName() {
        return currentWardName;
    }

    public void setCurrentBedName(String currentBedName) {
        this.currentBedName = currentBedName;
    }

    public String getCurrentBedName() {
        return currentBedName;
    }

    public void setVisitDoctorNo(String visitDoctorNo) {
        this.visitDoctorNo = visitDoctorNo;
    }

    public String getVisitDoctorNo() {
        return visitDoctorNo;
    }

    public void setDischargeDatetime(Date dischargeDatetime) {
        this.dischargeDatetime = dischargeDatetime;
    }

    public Date getDischargeDatetime() {
        return dischargeDatetime;
    }

    public void setDischargeDeptCode(String dischargeDeptCode) {
        this.dischargeDeptCode = dischargeDeptCode;
    }

    public String getDischargeDeptCode() {
        return dischargeDeptCode;
    }

    public void setDischargeDeptName(String dischargeDeptName) {
        this.dischargeDeptName = dischargeDeptName;
    }

    public String getDischargeDeptName() {
        return dischargeDeptName;
    }

    public void setExtendData1(String extendData1) {
        this.extendData1 = extendData1;
    }

    public String getExtendData1() {
        return extendData1;
    }

    public void setExtendData2(String extendData2) {
        this.extendData2 = extendData2;
    }

    public String getExtendData2() {
        return extendData2;
    }

    public void setStandardCurrentDeptName(String standardCurrentDeptName) {
        this.standardCurrentDeptName = standardCurrentDeptName;
    }

    public String getStandardCurrentDeptName() {
        return standardCurrentDeptName;
    }

    public void setStandardDischargeDeptName(String standardDischargeDeptName) {
        this.standardDischargeDeptName = standardDischargeDeptName;
    }

    public String getStandardDischargeDeptName() {
        return standardDischargeDeptName;
    }

    public void setJsonCurrentDeptName(String jsonCurrentDeptName) {
        this.jsonCurrentDeptName = jsonCurrentDeptName;
    }

    public String getJsonCurrentDeptName() {
        return jsonCurrentDeptName;
    }

    public void setJsonDischargeDeptName(String jsonDischargeDeptName) {
        this.jsonDischargeDeptName = jsonDischargeDeptName;
    }

    public String getJsonDischargeDeptName() {
        return jsonDischargeDeptName;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("behospInfoId", getBehospInfoId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("visitCardNo", getVisitCardNo())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("NAME", getNAME())
                .append("admissionDatetime", getAdmissionDatetime())
                .append("currentDeptCode", getCurrentDeptCode())
                .append("currentDeptName", getCurrentDeptName())
                .append("currentWardName", getCurrentWardName())
                .append("currentBedName", getCurrentBedName())
                .append("visitDoctorNo", getVisitDoctorNo())
                .append("dischargeDatetime", getDischargeDatetime())
                .append("dischargeDeptCode", getDischargeDeptCode())
                .append("dischargeDeptName", getDischargeDeptName())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardCurrentDeptName", getStandardCurrentDeptName())
                .append("standardDischargeDeptName", getStandardDischargeDeptName())
                .append("jsonCurrentDeptName", getJsonCurrentDeptName())
                .append("jsonDischargeDeptName", getJsonDischargeDeptName())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

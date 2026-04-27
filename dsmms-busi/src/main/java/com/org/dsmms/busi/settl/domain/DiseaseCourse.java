package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病程记录信息对象 disease_course
 *
 * @author Captain
 * @date 2022-11-06
 */
public class DiseaseCourse extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long diseaseCourseId;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private String patientId;

    /**
     * 单次就诊唯一标识号(与b02_1强关联)
     */
    @Excel(name = "单次就诊唯一标识号(与b02_1强关联)")
    private String visitSn;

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
     * 病程记录流水号
     */
    @Excel(name = "病程记录流水号")
    private String recordSn;

    /**
     * 病程记录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "病程记录时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDatetime;

    /**
     * 病程记录类型代码
     */
    @Excel(name = "病程记录类型代码")
    private String recordTitleCode;

    /**
     * 病程记录类型
     */
    @Excel(name = "病程记录类型")
    private String recordTitle;

    /**
     * 病程记录
     */
    @Excel(name = "病程记录")
    private String recordContent;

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
     * 病程记录类型
     */
    @Excel(name = "病程记录类型")
    private String standardRecordTitle;

    /**
     * 病程记录类型
     */
    @Excel(name = "病程记录类型")
    private String jsonRecordTitle;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setDiseaseCourseId(Long diseaseCourseId) {
        this.diseaseCourseId = diseaseCourseId;
    }

    public Long getDiseaseCourseId() {
        return diseaseCourseId;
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

    public void setRecordSn(String recordSn) {
        this.recordSn = recordSn;
    }

    public String getRecordSn() {
        return recordSn;
    }

    public void setRecordDatetime(Date recordDatetime) {
        this.recordDatetime = recordDatetime;
    }

    public Date getRecordDatetime() {
        return recordDatetime;
    }

    public void setRecordTitleCode(String recordTitleCode) {
        this.recordTitleCode = recordTitleCode;
    }

    public String getRecordTitleCode() {
        return recordTitleCode;
    }

    public void setRecordTitle(String recordTitle) {
        this.recordTitle = recordTitle;
    }

    public String getRecordTitle() {
        return recordTitle;
    }

    public void setRecordContent(String recordContent) {
        this.recordContent = recordContent;
    }

    public String getRecordContent() {
        return recordContent;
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

    public void setStandardRecordTitle(String standardRecordTitle) {
        this.standardRecordTitle = standardRecordTitle;
    }

    public String getStandardRecordTitle() {
        return standardRecordTitle;
    }

    public void setJsonRecordTitle(String jsonRecordTitle) {
        this.jsonRecordTitle = jsonRecordTitle;
    }

    public String getJsonRecordTitle() {
        return jsonRecordTitle;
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
                .append("diseaseCourseId", getDiseaseCourseId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("recordSn", getRecordSn())
                .append("recordDatetime", getRecordDatetime())
                .append("recordTitleCode", getRecordTitleCode())
                .append("recordTitle", getRecordTitle())
                .append("recordContent", getRecordContent())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardRecordTitle", getStandardRecordTitle())
                .append("jsonRecordTitle", getJsonRecordTitle())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

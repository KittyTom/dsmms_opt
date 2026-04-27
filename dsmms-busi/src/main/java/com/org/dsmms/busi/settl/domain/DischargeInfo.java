package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 出院记录信息对象 discharge_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class DischargeInfo extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long dischargeInfoId;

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
     * 出院记录流水号
     */
    @Excel(name = "出院记录流水号")
    private String recordSn;

    /**
     * 出院记录创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出院记录创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDatetime;

    /**
     * 入院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "入院时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date admissionDatetime;

    /**
     * 出院医嘱
     */
    @Excel(name = "出院医嘱")
    private String dischargeOrder;

    /**
     * 出院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出院时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dischargeDatetime;

    /**
     * 实际住院天数
     */
    @Excel(name = "实际住院天数")
    private Long lengthOfStay;

    /**
     * KPS评分
     */
    @Excel(name = "KPS评分")
    private String kpsScore;

    /**
     * ECOG PS评分
     */
    @Excel(name = "ECOG PS评分")
    private String ecogScore;

    /**
     * 文书内容
     */
    @Excel(name = "文书内容")
    private String recordText;

    /**
     * 入院情况
     */
    @Excel(name = "入院情况")
    private String admissionCondition;

    /**
     * 诊疗经过
     */
    @Excel(name = "诊疗经过")
    private String treatmentInfo;

    /**
     * 出院情况
     */
    @Excel(name = "出院情况")
    private String dischargeCondition;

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
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setDischargeInfoId(Long dischargeInfoId) {
        this.dischargeInfoId = dischargeInfoId;
    }

    public Long getDischargeInfoId() {
        return dischargeInfoId;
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

    public void setAdmissionDatetime(Date admissionDatetime) {
        this.admissionDatetime = admissionDatetime;
    }

    public Date getAdmissionDatetime() {
        return admissionDatetime;
    }

    public void setDischargeOrder(String dischargeOrder) {
        this.dischargeOrder = dischargeOrder;
    }

    public String getDischargeOrder() {
        return dischargeOrder;
    }

    public void setDischargeDatetime(Date dischargeDatetime) {
        this.dischargeDatetime = dischargeDatetime;
    }

    public Date getDischargeDatetime() {
        return dischargeDatetime;
    }

    public void setLengthOfStay(Long lengthOfStay) {
        this.lengthOfStay = lengthOfStay;
    }

    public Long getLengthOfStay() {
        return lengthOfStay;
    }

    public void setKpsScore(String kpsScore) {
        this.kpsScore = kpsScore;
    }

    public String getKpsScore() {
        return kpsScore;
    }

    public void setEcogScore(String ecogScore) {
        this.ecogScore = ecogScore;
    }

    public String getEcogScore() {
        return ecogScore;
    }

    public void setRecordText(String recordText) {
        this.recordText = recordText;
    }

    public String getRecordText() {
        return recordText;
    }

    public void setAdmissionCondition(String admissionCondition) {
        this.admissionCondition = admissionCondition;
    }

    public String getAdmissionCondition() {
        return admissionCondition;
    }

    public void setTreatmentInfo(String treatmentInfo) {
        this.treatmentInfo = treatmentInfo;
    }

    public String getTreatmentInfo() {
        return treatmentInfo;
    }

    public void setDischargeCondition(String dischargeCondition) {
        this.dischargeCondition = dischargeCondition;
    }

    public String getDischargeCondition() {
        return dischargeCondition;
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

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("dischargeInfoId", getDischargeInfoId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("recordSn", getRecordSn())
                .append("recordDatetime", getRecordDatetime())
                .append("admissionDatetime", getAdmissionDatetime())
                .append("dischargeOrder", getDischargeOrder())
                .append("dischargeDatetime", getDischargeDatetime())
                .append("lengthOfStay", getLengthOfStay())
                .append("kpsScore", getKpsScore())
                .append("ecogScore", getEcogScore())
                .append("recordText", getRecordText())
                .append("admissionCondition", getAdmissionCondition())
                .append("treatmentInfo", getTreatmentInfo())
                .append("dischargeCondition", getDischargeCondition())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

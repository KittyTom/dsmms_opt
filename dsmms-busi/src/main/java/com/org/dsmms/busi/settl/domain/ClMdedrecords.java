package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 门诊病历记录对象 cl_mdedrecords
 *
 * @author Captain
 * @date 2022-11-06
 */
public class ClMdedrecords extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long clMdedrecordsId;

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
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String visitType;

    /**
     * 就诊卡号
     */
    @Excel(name = "就诊卡号")
    private String visitCardNo;

    /**
     * 门诊号
     */
    @Excel(name = "门诊号")
    private String outpatientNo;

    /**
     * 就诊次数
     */
    @Excel(name = "就诊次数")
    private Long visitTimes;

    /**
     * 就诊时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "就诊时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date visitDatetime;

    /**
     * 病历记录流水号
     */
    @Excel(name = "病历记录流水号")
    private String recordSn;

    /**
     * 病历记录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "病历记录时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDatetime;

    /**
     * 病历文书内容
     */
    @Excel(name = "病历文书内容")
    private String recordText;

    /**
     * 诊疗经过
     */
    @Excel(name = "诊疗经过")
    private String treatmentInfo;

    /**
     * 操作记录
     */
    @Excel(name = "操作记录")
    private String operationInfo;

    /**
     * 主诉
     */
    @Excel(name = "主诉")
    private String chiefComplaint;

    /**
     * 现病史
     */
    @Excel(name = "现病史")
    private String currentMedhistory;

    /**
     * 既往史
     */
    @Excel(name = "既往史")
    private String pastMedhistory;

    /**
     * 个人史
     */
    @Excel(name = "个人史")
    private String personalMedhistory;

    /**
     * 家族史
     */
    @Excel(name = "家族史")
    private String familyHistory;

    /**
     * 婚育史
     */
    @Excel(name = "婚育史")
    private String marriageBirthHistory;

    /**
     * 月经史
     */
    @Excel(name = "月经史")
    private String menstrualHistory;

    /**
     * 体格检查
     */
    @Excel(name = "体格检查")
    private String physicalExam;

    /**
     * 中医病名
     */
    @Excel(name = "中医病名")
    private String tcmDiseaseName;

    /**
     * 中医证候
     */
    @Excel(name = "中医证候")
    private String tcmSyndromeName;

    /**
     * 诊断时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "诊断时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date diagnoseDatetime;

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
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String jsonVisitType;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setClMdedrecordsId(Long clMdedrecordsId) {
        this.clMdedrecordsId = clMdedrecordsId;
    }

    public Long getClMdedrecordsId() {
        return clMdedrecordsId;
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

    public void setVisitType(String visitType) {
        this.visitType = visitType;
    }

    public String getVisitType() {
        return visitType;
    }

    public void setVisitCardNo(String visitCardNo) {
        this.visitCardNo = visitCardNo;
    }

    public String getVisitCardNo() {
        return visitCardNo;
    }

    public void setOutpatientNo(String outpatientNo) {
        this.outpatientNo = outpatientNo;
    }

    public String getOutpatientNo() {
        return outpatientNo;
    }

    public void setVisitTimes(Long visitTimes) {
        this.visitTimes = visitTimes;
    }

    public Long getVisitTimes() {
        return visitTimes;
    }

    public void setVisitDatetime(Date visitDatetime) {
        this.visitDatetime = visitDatetime;
    }

    public Date getVisitDatetime() {
        return visitDatetime;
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

    public void setRecordText(String recordText) {
        this.recordText = recordText;
    }

    public String getRecordText() {
        return recordText;
    }

    public void setTreatmentInfo(String treatmentInfo) {
        this.treatmentInfo = treatmentInfo;
    }

    public String getTreatmentInfo() {
        return treatmentInfo;
    }

    public void setOperationInfo(String operationInfo) {
        this.operationInfo = operationInfo;
    }

    public String getOperationInfo() {
        return operationInfo;
    }

    public void setChiefComplaint(String chiefComplaint) {
        this.chiefComplaint = chiefComplaint;
    }

    public String getChiefComplaint() {
        return chiefComplaint;
    }

    public void setCurrentMedhistory(String currentMedhistory) {
        this.currentMedhistory = currentMedhistory;
    }

    public String getCurrentMedhistory() {
        return currentMedhistory;
    }

    public void setPastMedhistory(String pastMedhistory) {
        this.pastMedhistory = pastMedhistory;
    }

    public String getPastMedhistory() {
        return pastMedhistory;
    }

    public void setPersonalMedhistory(String personalMedhistory) {
        this.personalMedhistory = personalMedhistory;
    }

    public String getPersonalMedhistory() {
        return personalMedhistory;
    }

    public void setFamilyHistory(String familyHistory) {
        this.familyHistory = familyHistory;
    }

    public String getFamilyHistory() {
        return familyHistory;
    }

    public void setMarriageBirthHistory(String marriageBirthHistory) {
        this.marriageBirthHistory = marriageBirthHistory;
    }

    public String getMarriageBirthHistory() {
        return marriageBirthHistory;
    }

    public void setMenstrualHistory(String menstrualHistory) {
        this.menstrualHistory = menstrualHistory;
    }

    public String getMenstrualHistory() {
        return menstrualHistory;
    }

    public void setPhysicalExam(String physicalExam) {
        this.physicalExam = physicalExam;
    }

    public String getPhysicalExam() {
        return physicalExam;
    }

    public void setTcmDiseaseName(String tcmDiseaseName) {
        this.tcmDiseaseName = tcmDiseaseName;
    }

    public String getTcmDiseaseName() {
        return tcmDiseaseName;
    }

    public void setTcmSyndromeName(String tcmSyndromeName) {
        this.tcmSyndromeName = tcmSyndromeName;
    }

    public String getTcmSyndromeName() {
        return tcmSyndromeName;
    }

    public void setDiagnoseDatetime(Date diagnoseDatetime) {
        this.diagnoseDatetime = diagnoseDatetime;
    }

    public Date getDiagnoseDatetime() {
        return diagnoseDatetime;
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

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setJsonVisitType(String jsonVisitType) {
        this.jsonVisitType = jsonVisitType;
    }

    public String getJsonVisitType() {
        return jsonVisitType;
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
                .append("clMdedrecordsId", getClMdedrecordsId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("visitType", getVisitType())
                .append("visitCardNo", getVisitCardNo())
                .append("outpatientNo", getOutpatientNo())
                .append("visitTimes", getVisitTimes())
                .append("visitDatetime", getVisitDatetime())
                .append("recordSn", getRecordSn())
                .append("recordDatetime", getRecordDatetime())
                .append("recordText", getRecordText())
                .append("treatmentInfo", getTreatmentInfo())
                .append("operationInfo", getOperationInfo())
                .append("chiefComplaint", getChiefComplaint())
                .append("currentMedhistory", getCurrentMedhistory())
                .append("pastMedhistory", getPastMedhistory())
                .append("personalMedhistory", getPersonalMedhistory())
                .append("familyHistory", getFamilyHistory())
                .append("marriageBirthHistory", getMarriageBirthHistory())
                .append("menstrualHistory", getMenstrualHistory())
                .append("physicalExam", getPhysicalExam())
                .append("tcmDiseaseName", getTcmDiseaseName())
                .append("tcmSyndromeName", getTcmSyndromeName())
                .append("diagnoseDatetime", getDiagnoseDatetime())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardVisitType", getStandardVisitType())
                .append("jsonVisitType", getJsonVisitType())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

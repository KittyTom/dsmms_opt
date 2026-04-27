package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 入院记录信息对象 behosp_records
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BehospRecords extends BaseEntity {
    /**
     * 数据行唯一记录
     */
    private Long behospRecordsId;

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
     * 入院记录流水号
     */
    @Excel(name = "入院记录流水号")
    private String recordSn;

    /**
     * 入院记录创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入院记录创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDatetime;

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
     * 收缩压
     */
    @Excel(name = "收缩压")
    private String systolicPressure;

    /**
     * 舒张压
     */
    @Excel(name = "舒张压")
    private String diastolicPressure;

    /**
     * 呼吸
     */
    @Excel(name = "呼吸")
    private String respiratoryRate;

    /**
     * 体温
     */
    @Excel(name = "体温")
    private String bodyTemperature;

    /**
     * 心率
     */
    @Excel(name = "心率")
    private String heartRate;

    /**
     * 身高
     */
    @Excel(name = "身高")
    private String HEIGHT;

    /**
     * 体重
     */
    @Excel(name = "体重")
    private String WEIGHT;

    /**
     * 体表面积
     */
    @Excel(name = "体表面积")
    private String bodySurfaceArea;

    /**
     * 体格检查
     */
    @Excel(name = "体格检查")
    private String physicalExam;

    /**
     * 专科检查
     */
    @Excel(name = "专科检查")
    private String specialExam;

    /**
     * 辅助检查
     */
    @Excel(name = "辅助检查")
    private String auxiliaryExam;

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

    public void setBehospRecordsId(Long behospRecordsId) {
        this.behospRecordsId = behospRecordsId;
    }

    public Long getBehospRecordsId() {
        return behospRecordsId;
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

    public void setSystolicPressure(String systolicPressure) {
        this.systolicPressure = systolicPressure;
    }

    public String getSystolicPressure() {
        return systolicPressure;
    }

    public void setDiastolicPressure(String diastolicPressure) {
        this.diastolicPressure = diastolicPressure;
    }

    public String getDiastolicPressure() {
        return diastolicPressure;
    }

    public void setRespiratoryRate(String respiratoryRate) {
        this.respiratoryRate = respiratoryRate;
    }

    public String getRespiratoryRate() {
        return respiratoryRate;
    }

    public void setBodyTemperature(String bodyTemperature) {
        this.bodyTemperature = bodyTemperature;
    }

    public String getBodyTemperature() {
        return bodyTemperature;
    }

    public void setHeartRate(String heartRate) {
        this.heartRate = heartRate;
    }

    public String getHeartRate() {
        return heartRate;
    }

    public void setHEIGHT(String HEIGHT) {
        this.HEIGHT = HEIGHT;
    }

    public String getHEIGHT() {
        return HEIGHT;
    }

    public void setWEIGHT(String WEIGHT) {
        this.WEIGHT = WEIGHT;
    }

    public String getWEIGHT() {
        return WEIGHT;
    }

    public void setBodySurfaceArea(String bodySurfaceArea) {
        this.bodySurfaceArea = bodySurfaceArea;
    }

    public String getBodySurfaceArea() {
        return bodySurfaceArea;
    }

    public void setPhysicalExam(String physicalExam) {
        this.physicalExam = physicalExam;
    }

    public String getPhysicalExam() {
        return physicalExam;
    }

    public void setSpecialExam(String specialExam) {
        this.specialExam = specialExam;
    }

    public String getSpecialExam() {
        return specialExam;
    }

    public void setAuxiliaryExam(String auxiliaryExam) {
        this.auxiliaryExam = auxiliaryExam;
    }

    public String getAuxiliaryExam() {
        return auxiliaryExam;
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
                .append("behospRecordsId", getBehospRecordsId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("recordSn", getRecordSn())
                .append("recordDatetime", getRecordDatetime())
                .append("kpsScore", getKpsScore())
                .append("ecogScore", getEcogScore())
                .append("recordText", getRecordText())
                .append("chiefComplaint", getChiefComplaint())
                .append("currentMedhistory", getCurrentMedhistory())
                .append("pastMedhistory", getPastMedhistory())
                .append("personalMedhistory", getPersonalMedhistory())
                .append("familyHistory", getFamilyHistory())
                .append("marriageBirthHistory", getMarriageBirthHistory())
                .append("menstrualHistory", getMenstrualHistory())
                .append("systolicPressure", getSystolicPressure())
                .append("diastolicPressure", getDiastolicPressure())
                .append("respiratoryRate", getRespiratoryRate())
                .append("bodyTemperature", getBodyTemperature())
                .append("heartRate", getHeartRate())
                .append("HEIGHT", getHEIGHT())
                .append("WEIGHT", getWEIGHT())
                .append("bodySurfaceArea", getBodySurfaceArea())
                .append("physicalExam", getPhysicalExam())
                .append("specialExam", getSpecialExam())
                .append("auxiliaryExam", getAuxiliaryExam())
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

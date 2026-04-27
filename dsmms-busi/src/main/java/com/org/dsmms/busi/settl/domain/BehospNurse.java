package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 住院护理记录对象 behosp_nurse
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BehospNurse extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long behospNurseId;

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
     * 护理记录流水号
     */
    @Excel(name = "护理记录流水号")
    private String recordSn;

    /**
     * 科室代码
     */
    @Excel(name = "科室代码")
    private String deptCode;

    /**
     * 科室名称
     */
    @Excel(name = "科室名称")
    private String deptName;

    /**
     * 床号
     */
    @Excel(name = "床号")
    private String bedNo;

    /**
     * 护理记录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "护理记录时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDatetime;

    /**
     * 护理测量时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "护理测量时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date testDatetime;

    /**
     * 测量方式
     */
    @Excel(name = "测量方式")
    private String testMethod;

    /**
     * 测量项目代码
     */
    @Excel(name = "测量项目代码")
    private String itemCode;

    /**
     * 测量项目名称
     */
    @Excel(name = "测量项目名称")
    private String itemName;

    /**
     * 疼痛评分
     */
    @Excel(name = "疼痛评分")
    private String painScores;

    /**
     * 测量结果值1
     */
    @Excel(name = "测量结果值1")
    private String itemResultValue1;

    /**
     * 测量结果单位1
     */
    @Excel(name = "测量结果单位1")
    private String itemResultUnit1;

    /**
     * 测量结果值2
     */
    @Excel(name = "测量结果值2")
    private String itemResultValue2;

    /**
     * 测量结果单位2
     */
    @Excel(name = "测量结果单位2")
    private String itemResultUnit2;

    /**
     * 病情观察及措施
     */
    @Excel(name = "病情观察及措施")
    private String observationMeasures;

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
     * 测量项目名称
     */
    @Excel(name = "测量项目名称")
    private String standardItemName;

    /**
     * 测量结果单位1
     */
    @Excel(name = "测量结果单位1")
    private String standardItemResultUnit1;

    /**
     * 测量结果单位2
     */
    @Excel(name = "测量结果单位2")
    private String standardItemResultUnit2;

    /**
     * 测量项目名称
     */
    @Excel(name = "测量项目名称")
    private String jsonItemName;

    /**
     * 测量结果单位1
     */
    @Excel(name = "测量结果单位1")
    private String jsonItemResultUnit1;

    /**
     * 测量结果单位2
     */
    @Excel(name = "测量结果单位2")
    private String jsonItemResultUnit2;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setBehospNurseId(Long behospNurseId) {
        this.behospNurseId = behospNurseId;
    }

    public Long getBehospNurseId() {
        return behospNurseId;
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

    public void setBedNo(String bedNo) {
        this.bedNo = bedNo;
    }

    public String getBedNo() {
        return bedNo;
    }

    public void setRecordDatetime(Date recordDatetime) {
        this.recordDatetime = recordDatetime;
    }

    public Date getRecordDatetime() {
        return recordDatetime;
    }

    public void setTestDatetime(Date testDatetime) {
        this.testDatetime = testDatetime;
    }

    public Date getTestDatetime() {
        return testDatetime;
    }

    public void setTestMethod(String testMethod) {
        this.testMethod = testMethod;
    }

    public String getTestMethod() {
        return testMethod;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setPainScores(String painScores) {
        this.painScores = painScores;
    }

    public String getPainScores() {
        return painScores;
    }

    public void setItemResultValue1(String itemResultValue1) {
        this.itemResultValue1 = itemResultValue1;
    }

    public String getItemResultValue1() {
        return itemResultValue1;
    }

    public void setItemResultUnit1(String itemResultUnit1) {
        this.itemResultUnit1 = itemResultUnit1;
    }

    public String getItemResultUnit1() {
        return itemResultUnit1;
    }

    public void setItemResultValue2(String itemResultValue2) {
        this.itemResultValue2 = itemResultValue2;
    }

    public String getItemResultValue2() {
        return itemResultValue2;
    }

    public void setItemResultUnit2(String itemResultUnit2) {
        this.itemResultUnit2 = itemResultUnit2;
    }

    public String getItemResultUnit2() {
        return itemResultUnit2;
    }

    public void setObservationMeasures(String observationMeasures) {
        this.observationMeasures = observationMeasures;
    }

    public String getObservationMeasures() {
        return observationMeasures;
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


    public void setStandardItemName(String standardItemName) {
        this.standardItemName = standardItemName;
    }

    public String getStandardItemName() {
        return standardItemName;
    }

    public void setStandardItemResultUnit1(String standardItemResultUnit1) {
        this.standardItemResultUnit1 = standardItemResultUnit1;
    }

    public String getStandardItemResultUnit1() {
        return standardItemResultUnit1;
    }

    public void setStandardItemResultUnit2(String standardItemResultUnit2) {
        this.standardItemResultUnit2 = standardItemResultUnit2;
    }

    public String getStandardItemResultUnit2() {
        return standardItemResultUnit2;
    }

    public void setJsonItemName(String jsonItemName) {
        this.jsonItemName = jsonItemName;
    }

    public String getJsonItemName() {
        return jsonItemName;
    }

    public void setJsonItemResultUnit1(String jsonItemResultUnit1) {
        this.jsonItemResultUnit1 = jsonItemResultUnit1;
    }

    public String getJsonItemResultUnit1() {
        return jsonItemResultUnit1;
    }

    public void setJsonItemResultUnit2(String jsonItemResultUnit2) {
        this.jsonItemResultUnit2 = jsonItemResultUnit2;
    }

    public String getJsonItemResultUnit2() {
        return jsonItemResultUnit2;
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
                .append("behospNurseId", getBehospNurseId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("recordSn", getRecordSn())
                .append("deptCode", getDeptCode())
                .append("deptName", getDeptName())
                .append("bedNo", getBedNo())
                .append("recordDatetime", getRecordDatetime())
                .append("testDatetime", getTestDatetime())
                .append("testMethod", getTestMethod())
                .append("itemCode", getItemCode())
                .append("itemName", getItemName())
                .append("painScores", getPainScores())
                .append("itemResultValue1", getItemResultValue1())
                .append("itemResultUnit1", getItemResultUnit1())
                .append("itemResultValue2", getItemResultValue2())
                .append("itemResultUnit2", getItemResultUnit2())
                .append("observationMeasures", getObservationMeasures())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardItemName", getStandardItemName())
                .append("standardItemResultUnit1", getStandardItemResultUnit1())
                .append("standardItemResultUnit2", getStandardItemResultUnit2())
                .append("jsonItemName", getJsonItemName())
                .append("jsonItemResultUnit1", getJsonItemResultUnit1())
                .append("jsonItemResultUnit2", getJsonItemResultUnit2())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

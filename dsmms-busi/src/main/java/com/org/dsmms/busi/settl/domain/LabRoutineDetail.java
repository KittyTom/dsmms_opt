package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 常规检查记录明细对象 lab_routine_detail
 *
 * @author Captain
 * @date 2022-11-06
 */
public class LabRoutineDetail extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long labRoutineDetailId;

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
     * 患者姓名
     */
    @Excel(name = "患者姓名")
    private String NAME;

    /**
     * 申请单号
     */
    @Excel(name = "申请单号")
    private String applyNo;

    /**
     * 申请医嘱流水号
     */
    @Excel(name = "申请医嘱流水号")
    private String orderSn;

    /**
     * 申请时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyDatetime;

    /**
     * 标本类型代码
     */
    @Excel(name = "标本类型代码")
    private String specimenTypeCode;

    /**
     * 标本类型名称
     */
    @Excel(name = "标本类型名称")
    private String specimenTypeName;

    /**
     * 标本编号
     */
    @Excel(name = "标本编号")
    private String specimenCode;

    /**
     * 检验流水号
     */
    @Excel(name = "检验流水号")
    private String labSn;

    /**
     * 检验时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "检验时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date testDatetime;

    /**
     * 检验方法代码
     */
    @Excel(name = "检验方法代码")
    private String testMethodCode;

    /**
     * 检验方法
     */
    @Excel(name = "检验方法")
    private String testMethod;

    /**
     * 检验类型
     */
    @Excel(name = "检验类型")
    private String labType;

    /**
     * 组合项目代码
     */
    @Excel(name = "组合项目代码")
    private String itemGroupCode;

    /**
     * 组合项目名称
     */
    @Excel(name = "组合项目名称")
    private String itemGroupName;

    /**
     * 明细项目代码
     */
    @Excel(name = "明细项目代码")
    private String itemCode;

    /**
     * 明细项目名称
     */
    @Excel(name = "明细项目名称")
    private String itemName;

    /**
     * 明细项目序号
     */
    @Excel(name = "明细项目序号")
    private String itemNo;

    /**
     * 检验-结果(数值)
     */
    @Excel(name = "检验-结果(数值)")
    private String resultQuantitative;

    /**
     * 检验-结果(定性)
     */
    @Excel(name = "检验-结果(定性)")
    private String resultQualitative;

    /**
     * 检验-计量单位
     */
    @Excel(name = "检验-计量单位")
    private String resultUnit;

    /**
     * 参考值
     */
    @Excel(name = "参考值")
    private String referenceRange;

    /**
     * 参考值提醒
     */
    @Excel(name = "参考值提醒")
    private String referenceRangeAlert;

    /**
     * 报告单号(与b17_1关联)
     */
    @Excel(name = "报告单号(与b17_1关联)")
    private String reportNo;

    /**
     * 报告时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "报告时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportDatetime;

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
     * 标本类型名称
     */
    @Excel(name = "标本类型名称")
    private String standardSpecimenTypeName;

    /**
     * 检验方法
     */
    @Excel(name = "检验方法")
    private String standardTestMethod;

    /**
     * 检验类型
     */
    @Excel(name = "检验类型")
    private String standardLabType;

    /**
     * 组合项目名称
     */
    @Excel(name = "组合项目名称")
    private String standardItemGroupName;

    /**
     * 明细项目名称
     */
    @Excel(name = "明细项目名称")
    private String standardItemName;

    /**
     * 检验-计量单位
     */
    @Excel(name = "检验-计量单位")
    private String standardResultUnit;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 标本类型名称
     */
    @Excel(name = "标本类型名称")
    private String jsonSpecimenTypeName;

    /**
     * 检验方法
     */
    @Excel(name = "检验方法")
    private String jsonTestMethod;

    /**
     * 检验类型
     */
    @Excel(name = "检验类型")
    private String jsonLabType;

    /**
     * 组合项目名称
     */
    @Excel(name = "组合项目名称")
    private String jsonItemGroupName;

    /**
     * 明细项目名称
     */
    @Excel(name = "明细项目名称")
    private String jsonItemName;

    /**
     * 检验-计量单位
     */
    @Excel(name = "检验-计量单位")
    private String jsonResultUnit;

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

    /**
     * B17_1唯一数据标识YY_ID关联
     */
    @Excel(name = "B17_1唯一数据标识YY_ID关联")
    private String fkYyId;

    public void setLabRoutineDetailId(Long labRoutineDetailId) {
        this.labRoutineDetailId = labRoutineDetailId;
    }

    public Long getLabRoutineDetailId() {
        return labRoutineDetailId;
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

    public void setApplyNo(String applyNo) {
        this.applyNo = applyNo;
    }

    public String getApplyNo() {
        return applyNo;
    }

    public void setOrderSn(String orderSn) {
        this.orderSn = orderSn;
    }

    public String getOrderSn() {
        return orderSn;
    }

    public void setApplyDatetime(Date applyDatetime) {
        this.applyDatetime = applyDatetime;
    }

    public Date getApplyDatetime() {
        return applyDatetime;
    }

    public void setSpecimenTypeCode(String specimenTypeCode) {
        this.specimenTypeCode = specimenTypeCode;
    }

    public String getSpecimenTypeCode() {
        return specimenTypeCode;
    }

    public void setSpecimenTypeName(String specimenTypeName) {
        this.specimenTypeName = specimenTypeName;
    }

    public String getSpecimenTypeName() {
        return specimenTypeName;
    }

    public void setSpecimenCode(String specimenCode) {
        this.specimenCode = specimenCode;
    }

    public String getSpecimenCode() {
        return specimenCode;
    }

    public void setLabSn(String labSn) {
        this.labSn = labSn;
    }

    public String getLabSn() {
        return labSn;
    }

    public void setTestDatetime(Date testDatetime) {
        this.testDatetime = testDatetime;
    }

    public Date getTestDatetime() {
        return testDatetime;
    }

    public void setTestMethodCode(String testMethodCode) {
        this.testMethodCode = testMethodCode;
    }

    public String getTestMethodCode() {
        return testMethodCode;
    }

    public void setTestMethod(String testMethod) {
        this.testMethod = testMethod;
    }

    public String getTestMethod() {
        return testMethod;
    }

    public void setLabType(String labType) {
        this.labType = labType;
    }

    public String getLabType() {
        return labType;
    }

    public void setItemGroupCode(String itemGroupCode) {
        this.itemGroupCode = itemGroupCode;
    }

    public String getItemGroupCode() {
        return itemGroupCode;
    }

    public void setItemGroupName(String itemGroupName) {
        this.itemGroupName = itemGroupName;
    }

    public String getItemGroupName() {
        return itemGroupName;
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

    public void setItemNo(String itemNo) {
        this.itemNo = itemNo;
    }

    public String getItemNo() {
        return itemNo;
    }

    public void setResultQuantitative(String resultQuantitative) {
        this.resultQuantitative = resultQuantitative;
    }

    public String getResultQuantitative() {
        return resultQuantitative;
    }

    public void setResultQualitative(String resultQualitative) {
        this.resultQualitative = resultQualitative;
    }

    public String getResultQualitative() {
        return resultQualitative;
    }

    public void setResultUnit(String resultUnit) {
        this.resultUnit = resultUnit;
    }

    public String getResultUnit() {
        return resultUnit;
    }

    public void setReferenceRange(String referenceRange) {
        this.referenceRange = referenceRange;
    }

    public String getReferenceRange() {
        return referenceRange;
    }

    public void setReferenceRangeAlert(String referenceRangeAlert) {
        this.referenceRangeAlert = referenceRangeAlert;
    }

    public String getReferenceRangeAlert() {
        return referenceRangeAlert;
    }

    public void setReportNo(String reportNo) {
        this.reportNo = reportNo;
    }

    public String getReportNo() {
        return reportNo;
    }

    public void setReportDatetime(Date reportDatetime) {
        this.reportDatetime = reportDatetime;
    }

    public Date getReportDatetime() {
        return reportDatetime;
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

    public void setStandardSpecimenTypeName(String standardSpecimenTypeName) {
        this.standardSpecimenTypeName = standardSpecimenTypeName;
    }

    public String getStandardSpecimenTypeName() {
        return standardSpecimenTypeName;
    }

    public void setStandardTestMethod(String standardTestMethod) {
        this.standardTestMethod = standardTestMethod;
    }

    public String getStandardTestMethod() {
        return standardTestMethod;
    }

    public void setStandardLabType(String standardLabType) {
        this.standardLabType = standardLabType;
    }

    public String getStandardLabType() {
        return standardLabType;
    }

    public void setStandardItemGroupName(String standardItemGroupName) {
        this.standardItemGroupName = standardItemGroupName;
    }

    public String getStandardItemGroupName() {
        return standardItemGroupName;
    }

    public void setStandardItemName(String standardItemName) {
        this.standardItemName = standardItemName;
    }

    public String getStandardItemName() {
        return standardItemName;
    }

    public void setStandardResultUnit(String standardResultUnit) {
        this.standardResultUnit = standardResultUnit;
    }

    public String getStandardResultUnit() {
        return standardResultUnit;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setJsonSpecimenTypeName(String jsonSpecimenTypeName) {
        this.jsonSpecimenTypeName = jsonSpecimenTypeName;
    }

    public String getJsonSpecimenTypeName() {
        return jsonSpecimenTypeName;
    }

    public void setJsonTestMethod(String jsonTestMethod) {
        this.jsonTestMethod = jsonTestMethod;
    }

    public String getJsonTestMethod() {
        return jsonTestMethod;
    }

    public void setJsonLabType(String jsonLabType) {
        this.jsonLabType = jsonLabType;
    }

    public String getJsonLabType() {
        return jsonLabType;
    }

    public void setJsonItemGroupName(String jsonItemGroupName) {
        this.jsonItemGroupName = jsonItemGroupName;
    }

    public String getJsonItemGroupName() {
        return jsonItemGroupName;
    }

    public void setJsonItemName(String jsonItemName) {
        this.jsonItemName = jsonItemName;
    }

    public String getJsonItemName() {
        return jsonItemName;
    }

    public void setJsonResultUnit(String jsonResultUnit) {
        this.jsonResultUnit = jsonResultUnit;
    }

    public String getJsonResultUnit() {
        return jsonResultUnit;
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

    public void setFkYyId(String fkYyId) {
        this.fkYyId = fkYyId;
    }

    public String getFkYyId() {
        return fkYyId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("labRoutineDetailId", getLabRoutineDetailId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("visitType", getVisitType())
                .append("visitCardNo", getVisitCardNo())
                .append("outpatientNo", getOutpatientNo())
                .append("visitTimes", getVisitTimes())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("NAME", getNAME())
                .append("applyNo", getApplyNo())
                .append("orderSn", getOrderSn())
                .append("applyDatetime", getApplyDatetime())
                .append("specimenTypeCode", getSpecimenTypeCode())
                .append("specimenTypeName", getSpecimenTypeName())
                .append("specimenCode", getSpecimenCode())
                .append("labSn", getLabSn())
                .append("testDatetime", getTestDatetime())
                .append("testMethodCode", getTestMethodCode())
                .append("testMethod", getTestMethod())
                .append("labType", getLabType())
                .append("itemGroupCode", getItemGroupCode())
                .append("itemGroupName", getItemGroupName())
                .append("itemCode", getItemCode())
                .append("itemName", getItemName())
                .append("itemNo", getItemNo())
                .append("resultQuantitative", getResultQuantitative())
                .append("resultQualitative", getResultQualitative())
                .append("resultUnit", getResultUnit())
                .append("referenceRange", getReferenceRange())
                .append("referenceRangeAlert", getReferenceRangeAlert())
                .append("reportNo", getReportNo())
                .append("reportDatetime", getReportDatetime())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardSpecimenTypeName", getStandardSpecimenTypeName())
                .append("standardTestMethod", getStandardTestMethod())
                .append("standardLabType", getStandardLabType())
                .append("standardItemGroupName", getStandardItemGroupName())
                .append("standardItemName", getStandardItemName())
                .append("standardResultUnit", getStandardResultUnit())
                .append("standardVisitType", getStandardVisitType())
                .append("jsonSpecimenTypeName", getJsonSpecimenTypeName())
                .append("jsonTestMethod", getJsonTestMethod())
                .append("jsonLabType", getJsonLabType())
                .append("jsonItemGroupName", getJsonItemGroupName())
                .append("jsonItemName", getJsonItemName())
                .append("jsonResultUnit", getJsonResultUnit())
                .append("jsonVisitType", getJsonVisitType())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("fkYyId", getFkYyId())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

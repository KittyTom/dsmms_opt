package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 微生物检验记录明细对象 lab_microbio_detail
 *
 * @author Captain
 * @date 2022-11-06
 */
public class LabMicrobioDetail extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long labMicrobioDetailId;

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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "申请时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date applyDatetime;

    /**
     * 微生物检验流水号
     */
    @Excel(name = "微生物检验流水号")
    private String labSn;

    /**
     * 检验时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "检验时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date testDatetime;

    /**
     * 报告单号(与b17_2关联)
     */
    @Excel(name = "报告单号(与b17_2关联)")
    private String reportNo;

    /**
     * 报告时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报告时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportDatetime;

    /**
     * 标本编号
     */
    @Excel(name = "标本编号")
    private String specimenCode;

    /**
     * 标本来源
     */
    @Excel(name = "标本来源")
    private String sampleType;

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
     * 培养结果
     */
    @Excel(name = "培养结果")
    private String cultivationResult;

    /**
     * 结果代码
     */
    @Excel(name = "结果代码")
    private String resultCode;

    /**
     * 结果阴阳性
     */
    @Excel(name = "结果阴阳性")
    private String resultPosNeg;

    /**
     * 药敏方法
     */
    @Excel(name = "药敏方法")
    private String sensTestMethod;

    /**
     * 耐药机制
     */
    @Excel(name = "耐药机制")
    private String resisMechanism;

    /**
     * 检测抗生素编码
     */
    @Excel(name = "检测抗生素编码")
    private String antibioticsCode;

    /**
     * 检测抗生素名称
     */
    @Excel(name = "检测抗生素名称")
    private String ANTIBIOTICS;

    /**
     * 抗生素检测结果
     */
    @Excel(name = "抗生素检测结果")
    private String antibioResult;

    /**
     * 药敏结果
     */
    @Excel(name = "药敏结果")
    private String sensitivityResult;

    /**
     * 结果参考值
     */
    @Excel(name = "结果参考值")
    private String resultReference;

    /**
     * 多重耐药名称
     */
    @Excel(name = "多重耐药名称")
    private String mdroName;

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
     * 培养代码
     */
    @Excel(name = "培养代码")
    private String cultivationCode;

    /**
     * 标本来源
     */
    @Excel(name = "标本来源")
    private String standardSampleType;

    /**
     * 检验方法
     */
    @Excel(name = "检验方法")
    private String standardTestMethod;

    /**
     * 检测抗生素名称
     */
    @Excel(name = "检测抗生素名称")
    private String standardAntibiotics;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 标本来源
     */
    @Excel(name = "标本来源")
    private String jsonSampleType;

    /**
     * 检验方法
     */
    @Excel(name = "检验方法")
    private String jsonTestMethod;

    /**
     * 检测抗生素名称
     */
    @Excel(name = "检测抗生素名称")
    private String jsonAntibiotics;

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
     * B17_2唯一数据标识YY_ID关联
     */
    @Excel(name = "B17_2唯一数据标识YY_ID关联")
    private String fkYyId;


    public void setLabMicrobioDetailId(Long labMicrobioDetailId) {
        this.labMicrobioDetailId = labMicrobioDetailId;
    }

    public Long getLabMicrobioDetailId() {
        return labMicrobioDetailId;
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

    public void setSpecimenCode(String specimenCode) {
        this.specimenCode = specimenCode;
    }

    public String getSpecimenCode() {
        return specimenCode;
    }

    public void setSampleType(String sampleType) {
        this.sampleType = sampleType;
    }

    public String getSampleType() {
        return sampleType;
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

    public void setCultivationResult(String cultivationResult) {
        this.cultivationResult = cultivationResult;
    }

    public String getCultivationResult() {
        return cultivationResult;
    }

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultCode() {
        return resultCode;
    }

    public void setResultPosNeg(String resultPosNeg) {
        this.resultPosNeg = resultPosNeg;
    }

    public String getResultPosNeg() {
        return resultPosNeg;
    }

    public void setSensTestMethod(String sensTestMethod) {
        this.sensTestMethod = sensTestMethod;
    }

    public String getSensTestMethod() {
        return sensTestMethod;
    }

    public void setResisMechanism(String resisMechanism) {
        this.resisMechanism = resisMechanism;
    }

    public String getResisMechanism() {
        return resisMechanism;
    }

    public void setAntibioticsCode(String antibioticsCode) {
        this.antibioticsCode = antibioticsCode;
    }

    public String getAntibioticsCode() {
        return antibioticsCode;
    }

    public void setANTIBIOTICS(String ANTIBIOTICS) {
        this.ANTIBIOTICS = ANTIBIOTICS;
    }

    public String getANTIBIOTICS() {
        return ANTIBIOTICS;
    }

    public void setAntibioResult(String antibioResult) {
        this.antibioResult = antibioResult;
    }

    public String getAntibioResult() {
        return antibioResult;
    }

    public void setSensitivityResult(String sensitivityResult) {
        this.sensitivityResult = sensitivityResult;
    }

    public String getSensitivityResult() {
        return sensitivityResult;
    }

    public void setResultReference(String resultReference) {
        this.resultReference = resultReference;
    }

    public String getResultReference() {
        return resultReference;
    }

    public void setMdroName(String mdroName) {
        this.mdroName = mdroName;
    }

    public String getMdroName() {
        return mdroName;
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


    public void setCultivationCode(String cultivationCode) {
        this.cultivationCode = cultivationCode;
    }

    public String getCultivationCode() {
        return cultivationCode;
    }

    public void setStandardSampleType(String standardSampleType) {
        this.standardSampleType = standardSampleType;
    }

    public String getStandardSampleType() {
        return standardSampleType;
    }

    public void setStandardTestMethod(String standardTestMethod) {
        this.standardTestMethod = standardTestMethod;
    }

    public String getStandardTestMethod() {
        return standardTestMethod;
    }

    public void setStandardAntibiotics(String standardAntibiotics) {
        this.standardAntibiotics = standardAntibiotics;
    }

    public String getStandardAntibiotics() {
        return standardAntibiotics;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setJsonSampleType(String jsonSampleType) {
        this.jsonSampleType = jsonSampleType;
    }

    public String getJsonSampleType() {
        return jsonSampleType;
    }

    public void setJsonTestMethod(String jsonTestMethod) {
        this.jsonTestMethod = jsonTestMethod;
    }

    public String getJsonTestMethod() {
        return jsonTestMethod;
    }

    public void setJsonAntibiotics(String jsonAntibiotics) {
        this.jsonAntibiotics = jsonAntibiotics;
    }

    public String getJsonAntibiotics() {
        return jsonAntibiotics;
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
                .append("labMicrobioDetailId", getLabMicrobioDetailId())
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
                .append("labSn", getLabSn())
                .append("testDatetime", getTestDatetime())
                .append("reportNo", getReportNo())
                .append("reportDatetime", getReportDatetime())
                .append("specimenCode", getSpecimenCode())
                .append("sampleType", getSampleType())
                .append("testMethodCode", getTestMethodCode())
                .append("testMethod", getTestMethod())
                .append("cultivationResult", getCultivationResult())
                .append("resultCode", getResultCode())
                .append("resultPosNeg", getResultPosNeg())
                .append("sensTestMethod", getSensTestMethod())
                .append("resisMechanism", getResisMechanism())
                .append("antibioticsCode", getAntibioticsCode())
                .append("ANTIBIOTICS", getANTIBIOTICS())
                .append("antibioResult", getAntibioResult())
                .append("sensitivityResult", getSensitivityResult())
                .append("resultReference", getResultReference())
                .append("mdroName", getMdroName())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("cultivationCode", getCultivationCode())
                .append("standardSampleType", getStandardSampleType())
                .append("standardTestMethod", getStandardTestMethod())
                .append("standardAntibiotics", getStandardAntibiotics())
                .append("standardVisitType", getStandardVisitType())
                .append("jsonSampleType", getJsonSampleType())
                .append("jsonTestMethod", getJsonTestMethod())
                .append("jsonAntibiotics", getJsonAntibiotics())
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

package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 常规检查记录对象 insp_routine
 *
 * @author Captain
 * @date 2022-11-06
 */
public class InspRoutine extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long inspRoutineId;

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
     * 申请科室代码
     */
    @Excel(name = "申请科室代码")
    private String applyDeptCode;

    /**
     * 申请科室名称
     */
    @Excel(name = "申请科室名称")
    private String applyDeptName;

    /**
     * 检查流水号
     */
    @Excel(name = "检查流水号")
    private String examSn;

    /**
     * 检查时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "检查时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date examDatetime;

    /**
     * 检查类型
     */
    @Excel(name = "检查类型")
    private String examType;

    /**
     * 检查项目类型
     */
    @Excel(name = "检查项目类型")
    private String examItemType;

    /**
     * 检查项目代码
     */
    @Excel(name = "检查项目代码")
    private String examItemCode;

    /**
     * 检查项目名称
     */
    @Excel(name = "检查项目名称")
    private String examItemName;

    /**
     * 检查部位
     */
    @Excel(name = "检查部位")
    private String examSites;

    /**
     * 报告单号
     */
    @Excel(name = "报告单号")
    private String reportNo;

    /**
     * 报告时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "报告时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date reportDatetime;

    /**
     * 报告科室代码
     */
    @Excel(name = "报告科室代码")
    private String reportDeptCode;

    /**
     * 报告科室名称
     */
    @Excel(name = "报告科室名称")
    private String reportDeptName;

    /**
     * 检查所见
     */
    @Excel(name = "检查所见")
    private String examDiagDescription;

    /**
     * 检查结论
     */
    @Excel(name = "检查结论")
    private String examDiagConclusion;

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
     * 申请科室名称
     */
    @Excel(name = "申请科室名称")
    private String standardApplyDeptName;

    /**
     * 检查项目名称
     */
    @Excel(name = "检查项目名称")
    private String standardExamItemName;

    /**
     * 检查部位
     */
    @Excel(name = "检查部位")
    private String standardExamSites;

    /**
     * 报告科室名称
     */
    @Excel(name = "报告科室名称")
    private String standardReportDeptName;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 申请科室名称
     */
    @Excel(name = "申请科室名称")
    private String jsonApplyDeptName;

    /**
     * 检查项目名称
     */
    @Excel(name = "检查项目名称")
    private String jsonExamItemName;

    /**
     * 检查部位
     */
    @Excel(name = "检查部位")
    private String jsonExamSites;

    /**
     * 报告科室名称
     */
    @Excel(name = "报告科室名称")
    private String jsonReportDeptName;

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

    public void setInspRoutineId(Long inspRoutineId) {
        this.inspRoutineId = inspRoutineId;
    }

    public Long getInspRoutineId() {
        return inspRoutineId;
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

    public void setApplyDeptCode(String applyDeptCode) {
        this.applyDeptCode = applyDeptCode;
    }

    public String getApplyDeptCode() {
        return applyDeptCode;
    }

    public void setApplyDeptName(String applyDeptName) {
        this.applyDeptName = applyDeptName;
    }

    public String getApplyDeptName() {
        return applyDeptName;
    }

    public void setExamSn(String examSn) {
        this.examSn = examSn;
    }

    public String getExamSn() {
        return examSn;
    }

    public void setExamDatetime(Date examDatetime) {
        this.examDatetime = examDatetime;
    }

    public Date getExamDatetime() {
        return examDatetime;
    }

    public void setExamType(String examType) {
        this.examType = examType;
    }

    public String getExamType() {
        return examType;
    }

    public void setExamItemType(String examItemType) {
        this.examItemType = examItemType;
    }

    public String getExamItemType() {
        return examItemType;
    }

    public void setExamItemCode(String examItemCode) {
        this.examItemCode = examItemCode;
    }

    public String getExamItemCode() {
        return examItemCode;
    }

    public void setExamItemName(String examItemName) {
        this.examItemName = examItemName;
    }

    public String getExamItemName() {
        return examItemName;
    }

    public void setExamSites(String examSites) {
        this.examSites = examSites;
    }

    public String getExamSites() {
        return examSites;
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

    public void setReportDeptCode(String reportDeptCode) {
        this.reportDeptCode = reportDeptCode;
    }

    public String getReportDeptCode() {
        return reportDeptCode;
    }

    public void setReportDeptName(String reportDeptName) {
        this.reportDeptName = reportDeptName;
    }

    public String getReportDeptName() {
        return reportDeptName;
    }

    public void setExamDiagDescription(String examDiagDescription) {
        this.examDiagDescription = examDiagDescription;
    }

    public String getExamDiagDescription() {
        return examDiagDescription;
    }

    public void setExamDiagConclusion(String examDiagConclusion) {
        this.examDiagConclusion = examDiagConclusion;
    }

    public String getExamDiagConclusion() {
        return examDiagConclusion;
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

    public void setStandardApplyDeptName(String standardApplyDeptName) {
        this.standardApplyDeptName = standardApplyDeptName;
    }

    public String getStandardApplyDeptName() {
        return standardApplyDeptName;
    }

    public void setStandardExamItemName(String standardExamItemName) {
        this.standardExamItemName = standardExamItemName;
    }

    public String getStandardExamItemName() {
        return standardExamItemName;
    }

    public void setStandardExamSites(String standardExamSites) {
        this.standardExamSites = standardExamSites;
    }

    public String getStandardExamSites() {
        return standardExamSites;
    }

    public void setStandardReportDeptName(String standardReportDeptName) {
        this.standardReportDeptName = standardReportDeptName;
    }

    public String getStandardReportDeptName() {
        return standardReportDeptName;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setJsonApplyDeptName(String jsonApplyDeptName) {
        this.jsonApplyDeptName = jsonApplyDeptName;
    }

    public String getJsonApplyDeptName() {
        return jsonApplyDeptName;
    }

    public void setJsonExamItemName(String jsonExamItemName) {
        this.jsonExamItemName = jsonExamItemName;
    }

    public String getJsonExamItemName() {
        return jsonExamItemName;
    }

    public void setJsonExamSites(String jsonExamSites) {
        this.jsonExamSites = jsonExamSites;
    }

    public String getJsonExamSites() {
        return jsonExamSites;
    }

    public void setJsonReportDeptName(String jsonReportDeptName) {
        this.jsonReportDeptName = jsonReportDeptName;
    }

    public String getJsonReportDeptName() {
        return jsonReportDeptName;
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
                .append("inspRoutineId", getInspRoutineId())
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
                .append("applyDeptCode", getApplyDeptCode())
                .append("applyDeptName", getApplyDeptName())
                .append("examSn", getExamSn())
                .append("examDatetime", getExamDatetime())
                .append("examType", getExamType())
                .append("examItemType", getExamItemType())
                .append("examItemCode", getExamItemCode())
                .append("examItemName", getExamItemName())
                .append("examSites", getExamSites())
                .append("reportNo", getReportNo())
                .append("reportDatetime", getReportDatetime())
                .append("reportDeptCode", getReportDeptCode())
                .append("reportDeptName", getReportDeptName())
                .append("examDiagDescription", getExamDiagDescription())
                .append("examDiagConclusion", getExamDiagConclusion())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardApplyDeptName", getStandardApplyDeptName())
                .append("standardExamItemName", getStandardExamItemName())
                .append("standardExamSites", getStandardExamSites())
                .append("standardReportDeptName", getStandardReportDeptName())
                .append("standardVisitType", getStandardVisitType())
                .append("jsonApplyDeptName", getJsonApplyDeptName())
                .append("jsonExamItemName", getJsonExamItemName())
                .append("jsonExamSites", getJsonExamSites())
                .append("jsonReportDeptName", getJsonReportDeptName())
                .append("jsonVisitType", getJsonVisitType())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

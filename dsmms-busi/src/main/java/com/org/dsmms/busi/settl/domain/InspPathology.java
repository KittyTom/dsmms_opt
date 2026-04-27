package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病理检查记录对象 insp_pathology
 *
 * @author Captain
 * @date 2022-11-06
 */
public class InspPathology extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long inspPathologyId;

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
     * 性别
     */
    @Excel(name = "性别")
    private String GENDER;

    /**
     * 年龄（岁）
     */
    @Excel(name = "年龄", readConverterExp = "岁=")
    private Long AGE;

    /**
     * 出生日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出生日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dateOfBirth;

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
     * 病理号
     */
    @Excel(name = "病理号")
    private String pathologyNo;

    /**
     * 病理检查流水号
     */
    @Excel(name = "病理检查流水号")
    private String pathologySn;

    /**
     * 检查时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "检查时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date examDatetime;

    /**
     * 病理检查类型代码
     */
    @Excel(name = "病理检查类型代码")
    private String pathologyTestTypeCode;

    /**
     * 病理检查类型
     */
    @Excel(name = "病理检查类型")
    private String pathologyTestType;

    /**
     * 标本部位
     */
    @Excel(name = "标本部位")
    private String specimenSite;

    /**
     * 标本来源
     */
    @Excel(name = "标本来源")
    private String specimenObtainMethod;

    /**
     * 标本类型
     */
    @Excel(name = "标本类型")
    private String specimenType;

    /**
     * 标本编号
     */
    @Excel(name = "标本编号")
    private String specimenCode;

    /**
     * 标本采集时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "标本采集时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date collectedDatetime;

    /**
     * 标本接收时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "标本接收时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date receivedDatetime;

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
     * TNM分期版本
     */
    @Excel(name = "TNM分期版本")
    private String stagingVersion;

    /**
     * 病理分期
     */
    @Excel(name = "病理分期")
    private String clinicalStage;

    /**
     * pT分期
     */
    @Excel(name = "pT分期")
    private String pathoTStaging;

    /**
     * pN分期
     */
    @Excel(name = "pN分期")
    private String pathoNStaging;

    /**
     * pM分期
     */
    @Excel(name = "pM分期")
    private String pathoMStaging;

    /**
     * 肉眼所见
     */
    @Excel(name = "肉眼所见")
    private String grossDescription;

    /**
     * 镜下所见
     */
    @Excel(name = "镜下所见")
    private String microDescription;

    /**
     * 病理诊断结论
     */
    @Excel(name = "病理诊断结论")
    private String pathoDiagConclusion;

    /**
     * 免疫组化检测结果
     */
    @Excel(name = "免疫组化检测结果")
    private String ihcResults;

    /**
     * 有无分子检测
     */
    @Excel(name = "有无分子检测")
    private String molTestMark;

    /**
     * 分子检测项目及方法
     */
    @Excel(name = "分子检测项目及方法")
    private String molTestGeneAndMethod;

    /**
     * 分子检测结果
     */
    @Excel(name = "分子检测结果")
    private String molTestResult;

    /**
     * 分化程度
     */
    @Excel(name = "分化程度")
    private String differentiationDegree;

    /**
     * 血管浸润
     */
    @Excel(name = "血管浸润")
    private String bloodVesselInfil;

    /**
     * 淋巴浸润
     */
    @Excel(name = "淋巴浸润")
    private String lymphInfilt;

    /**
     * 淋巴结转移
     */
    @Excel(name = "淋巴结转移")
    private String lymphMet;

    /**
     * 脉管瘤栓
     */
    @Excel(name = "脉管瘤栓")
    private String vascTumourThrombus;

    /**
     * 神经侵犯
     */
    @Excel(name = "神经侵犯")
    private String nerveInvasion;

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
     * 术中冰冻结果
     */
    @Excel(name = "术中冰冻结果")
    private String intraoperativeFreezingResult;

    /**
     * 记录人1
     */
    @Excel(name = "记录人1")
    private String RECORDER1;

    /**
     * 记录人2
     */
    @Excel(name = "记录人2")
    private String RECORDER2;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String standardGender;

    /**
     * 标本部位
     */
    @Excel(name = "标本部位")
    private String standardSpecimenSite;

    /**
     * 标本类型
     */
    @Excel(name = "标本类型")
    private String standardSpecimenType;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 病理分期
     */
    @Excel(name = "病理分期")
    private String standardClinicalStage;

    /**
     * pT分期
     */
    @Excel(name = "pT分期")
    private String standardPathoTStaging;

    /**
     * pN分期
     */
    @Excel(name = "pN分期")
    private String standardPathoNStaging;

    /**
     * pM分期
     */
    @Excel(name = "pM分期")
    private String standardPathoMStaging;

    /**
     * 分化程度
     */
    @Excel(name = "分化程度")
    private String standardDifferentiationDegree;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String jsonGender;

    /**
     * 标本部位
     */
    @Excel(name = "标本部位")
    private String jsonSpecimenSite;

    /**
     * 标本类型
     */
    @Excel(name = "标本类型")
    private String jsonSpecimenType;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String jsonVisitType;

    /**
     * 病理分期
     */
    @Excel(name = "病理分期")
    private String jsonClinicalStage;

    /**
     * pT分期
     */
    @Excel(name = "pT分期")
    private String jsonPathoTStaging;

    /**
     * pN分期
     */
    @Excel(name = "pN分期")
    private String jsonPathoNStaging;

    /**
     * pM分期
     */
    @Excel(name = "pM分期")
    private String jsonPathoMStaging;

    /**
     * 分化程度
     */
    @Excel(name = "分化程度")
    private String jsonDifferentiationDegree;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;


    public void setInspPathologyId(Long inspPathologyId) {
        this.inspPathologyId = inspPathologyId;
    }

    public Long getInspPathologyId() {
        return inspPathologyId;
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

    public void setGENDER(String GENDER) {
        this.GENDER = GENDER;
    }

    public String getGENDER() {
        return GENDER;
    }

    public void setAGE(Long AGE) {
        this.AGE = AGE;
    }

    public Long getAGE() {
        return AGE;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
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

    public void setPathologyNo(String pathologyNo) {
        this.pathologyNo = pathologyNo;
    }

    public String getPathologyNo() {
        return pathologyNo;
    }

    public void setPathologySn(String pathologySn) {
        this.pathologySn = pathologySn;
    }

    public String getPathologySn() {
        return pathologySn;
    }

    public void setExamDatetime(Date examDatetime) {
        this.examDatetime = examDatetime;
    }

    public Date getExamDatetime() {
        return examDatetime;
    }

    public void setPathologyTestTypeCode(String pathologyTestTypeCode) {
        this.pathologyTestTypeCode = pathologyTestTypeCode;
    }

    public String getPathologyTestTypeCode() {
        return pathologyTestTypeCode;
    }

    public void setPathologyTestType(String pathologyTestType) {
        this.pathologyTestType = pathologyTestType;
    }

    public String getPathologyTestType() {
        return pathologyTestType;
    }

    public void setSpecimenSite(String specimenSite) {
        this.specimenSite = specimenSite;
    }

    public String getSpecimenSite() {
        return specimenSite;
    }

    public void setSpecimenObtainMethod(String specimenObtainMethod) {
        this.specimenObtainMethod = specimenObtainMethod;
    }

    public String getSpecimenObtainMethod() {
        return specimenObtainMethod;
    }

    public void setSpecimenType(String specimenType) {
        this.specimenType = specimenType;
    }

    public String getSpecimenType() {
        return specimenType;
    }

    public void setSpecimenCode(String specimenCode) {
        this.specimenCode = specimenCode;
    }

    public String getSpecimenCode() {
        return specimenCode;
    }

    public void setCollectedDatetime(Date collectedDatetime) {
        this.collectedDatetime = collectedDatetime;
    }

    public Date getCollectedDatetime() {
        return collectedDatetime;
    }

    public void setReceivedDatetime(Date receivedDatetime) {
        this.receivedDatetime = receivedDatetime;
    }

    public Date getReceivedDatetime() {
        return receivedDatetime;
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

    public void setStagingVersion(String stagingVersion) {
        this.stagingVersion = stagingVersion;
    }

    public String getStagingVersion() {
        return stagingVersion;
    }

    public void setClinicalStage(String clinicalStage) {
        this.clinicalStage = clinicalStage;
    }

    public String getClinicalStage() {
        return clinicalStage;
    }

    public void setPathoTStaging(String pathoTStaging) {
        this.pathoTStaging = pathoTStaging;
    }

    public String getPathoTStaging() {
        return pathoTStaging;
    }

    public void setPathoNStaging(String pathoNStaging) {
        this.pathoNStaging = pathoNStaging;
    }

    public String getPathoNStaging() {
        return pathoNStaging;
    }

    public void setPathoMStaging(String pathoMStaging) {
        this.pathoMStaging = pathoMStaging;
    }

    public String getPathoMStaging() {
        return pathoMStaging;
    }

    public void setGrossDescription(String grossDescription) {
        this.grossDescription = grossDescription;
    }

    public String getGrossDescription() {
        return grossDescription;
    }

    public void setMicroDescription(String microDescription) {
        this.microDescription = microDescription;
    }

    public String getMicroDescription() {
        return microDescription;
    }

    public void setPathoDiagConclusion(String pathoDiagConclusion) {
        this.pathoDiagConclusion = pathoDiagConclusion;
    }

    public String getPathoDiagConclusion() {
        return pathoDiagConclusion;
    }

    public void setIhcResults(String ihcResults) {
        this.ihcResults = ihcResults;
    }

    public String getIhcResults() {
        return ihcResults;
    }

    public void setMolTestMark(String molTestMark) {
        this.molTestMark = molTestMark;
    }

    public String getMolTestMark() {
        return molTestMark;
    }

    public void setMolTestGeneAndMethod(String molTestGeneAndMethod) {
        this.molTestGeneAndMethod = molTestGeneAndMethod;
    }

    public String getMolTestGeneAndMethod() {
        return molTestGeneAndMethod;
    }

    public void setMolTestResult(String molTestResult) {
        this.molTestResult = molTestResult;
    }

    public String getMolTestResult() {
        return molTestResult;
    }

    public void setDifferentiationDegree(String differentiationDegree) {
        this.differentiationDegree = differentiationDegree;
    }

    public String getDifferentiationDegree() {
        return differentiationDegree;
    }

    public void setBloodVesselInfil(String bloodVesselInfil) {
        this.bloodVesselInfil = bloodVesselInfil;
    }

    public String getBloodVesselInfil() {
        return bloodVesselInfil;
    }

    public void setLymphInfilt(String lymphInfilt) {
        this.lymphInfilt = lymphInfilt;
    }

    public String getLymphInfilt() {
        return lymphInfilt;
    }

    public void setLymphMet(String lymphMet) {
        this.lymphMet = lymphMet;
    }

    public String getLymphMet() {
        return lymphMet;
    }

    public void setVascTumourThrombus(String vascTumourThrombus) {
        this.vascTumourThrombus = vascTumourThrombus;
    }

    public String getVascTumourThrombus() {
        return vascTumourThrombus;
    }

    public void setNerveInvasion(String nerveInvasion) {
        this.nerveInvasion = nerveInvasion;
    }

    public String getNerveInvasion() {
        return nerveInvasion;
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

    public void setIntraoperativeFreezingResult(String intraoperativeFreezingResult) {
        this.intraoperativeFreezingResult = intraoperativeFreezingResult;
    }

    public String getIntraoperativeFreezingResult() {
        return intraoperativeFreezingResult;
    }

    public void setRECORDER1(String RECORDER1) {
        this.RECORDER1 = RECORDER1;
    }

    public String getRECORDER1() {
        return RECORDER1;
    }

    public void setRECORDER2(String RECORDER2) {
        this.RECORDER2 = RECORDER2;
    }

    public String getRECORDER2() {
        return RECORDER2;
    }

    public void setStandardGender(String standardGender) {
        this.standardGender = standardGender;
    }

    public String getStandardGender() {
        return standardGender;
    }

    public void setStandardSpecimenSite(String standardSpecimenSite) {
        this.standardSpecimenSite = standardSpecimenSite;
    }

    public String getStandardSpecimenSite() {
        return standardSpecimenSite;
    }

    public void setStandardSpecimenType(String standardSpecimenType) {
        this.standardSpecimenType = standardSpecimenType;
    }

    public String getStandardSpecimenType() {
        return standardSpecimenType;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setStandardClinicalStage(String standardClinicalStage) {
        this.standardClinicalStage = standardClinicalStage;
    }

    public String getStandardClinicalStage() {
        return standardClinicalStage;
    }

    public void setStandardPathoTStaging(String standardPathoTStaging) {
        this.standardPathoTStaging = standardPathoTStaging;
    }

    public String getStandardPathoTStaging() {
        return standardPathoTStaging;
    }

    public void setStandardPathoNStaging(String standardPathoNStaging) {
        this.standardPathoNStaging = standardPathoNStaging;
    }

    public String getStandardPathoNStaging() {
        return standardPathoNStaging;
    }

    public void setStandardPathoMStaging(String standardPathoMStaging) {
        this.standardPathoMStaging = standardPathoMStaging;
    }

    public String getStandardPathoMStaging() {
        return standardPathoMStaging;
    }

    public void setStandardDifferentiationDegree(String standardDifferentiationDegree) {
        this.standardDifferentiationDegree = standardDifferentiationDegree;
    }

    public String getStandardDifferentiationDegree() {
        return standardDifferentiationDegree;
    }

    public void setJsonGender(String jsonGender) {
        this.jsonGender = jsonGender;
    }

    public String getJsonGender() {
        return jsonGender;
    }

    public void setJsonSpecimenSite(String jsonSpecimenSite) {
        this.jsonSpecimenSite = jsonSpecimenSite;
    }

    public String getJsonSpecimenSite() {
        return jsonSpecimenSite;
    }

    public void setJsonSpecimenType(String jsonSpecimenType) {
        this.jsonSpecimenType = jsonSpecimenType;
    }

    public String getJsonSpecimenType() {
        return jsonSpecimenType;
    }

    public void setJsonVisitType(String jsonVisitType) {
        this.jsonVisitType = jsonVisitType;
    }

    public String getJsonVisitType() {
        return jsonVisitType;
    }

    public void setJsonClinicalStage(String jsonClinicalStage) {
        this.jsonClinicalStage = jsonClinicalStage;
    }

    public String getJsonClinicalStage() {
        return jsonClinicalStage;
    }

    public void setJsonPathoTStaging(String jsonPathoTStaging) {
        this.jsonPathoTStaging = jsonPathoTStaging;
    }

    public String getJsonPathoTStaging() {
        return jsonPathoTStaging;
    }

    public void setJsonPathoNStaging(String jsonPathoNStaging) {
        this.jsonPathoNStaging = jsonPathoNStaging;
    }

    public String getJsonPathoNStaging() {
        return jsonPathoNStaging;
    }

    public void setJsonPathoMStaging(String jsonPathoMStaging) {
        this.jsonPathoMStaging = jsonPathoMStaging;
    }

    public String getJsonPathoMStaging() {
        return jsonPathoMStaging;
    }

    public void setJsonDifferentiationDegree(String jsonDifferentiationDegree) {
        this.jsonDifferentiationDegree = jsonDifferentiationDegree;
    }

    public String getJsonDifferentiationDegree() {
        return jsonDifferentiationDegree;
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
                .append("inspPathologyId", getInspPathologyId())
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
                .append("GENDER", getGENDER())
                .append("AGE", getAGE())
                .append("dateOfBirth", getDateOfBirth())
                .append("applyNo", getApplyNo())
                .append("orderSn", getOrderSn())
                .append("applyDatetime", getApplyDatetime())
                .append("pathologyNo", getPathologyNo())
                .append("pathologySn", getPathologySn())
                .append("examDatetime", getExamDatetime())
                .append("pathologyTestTypeCode", getPathologyTestTypeCode())
                .append("pathologyTestType", getPathologyTestType())
                .append("specimenSite", getSpecimenSite())
                .append("specimenObtainMethod", getSpecimenObtainMethod())
                .append("specimenType", getSpecimenType())
                .append("specimenCode", getSpecimenCode())
                .append("collectedDatetime", getCollectedDatetime())
                .append("receivedDatetime", getReceivedDatetime())
                .append("reportNo", getReportNo())
                .append("reportDatetime", getReportDatetime())
                .append("stagingVersion", getStagingVersion())
                .append("clinicalStage", getClinicalStage())
                .append("pathoTStaging", getPathoTStaging())
                .append("pathoNStaging", getPathoNStaging())
                .append("pathoMStaging", getPathoMStaging())
                .append("grossDescription", getGrossDescription())
                .append("microDescription", getMicroDescription())
                .append("pathoDiagConclusion", getPathoDiagConclusion())
                .append("ihcResults", getIhcResults())
                .append("molTestMark", getMolTestMark())
                .append("molTestGeneAndMethod", getMolTestGeneAndMethod())
                .append("molTestResult", getMolTestResult())
                .append("differentiationDegree", getDifferentiationDegree())
                .append("bloodVesselInfil", getBloodVesselInfil())
                .append("lymphInfilt", getLymphInfilt())
                .append("lymphMet", getLymphMet())
                .append("vascTumourThrombus", getVascTumourThrombus())
                .append("nerveInvasion", getNerveInvasion())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("intraoperativeFreezingResult", getIntraoperativeFreezingResult())
                .append("RECORDER1", getRECORDER1())
                .append("RECORDER2", getRECORDER2())
                .append("standardGender", getStandardGender())
                .append("standardSpecimenSite", getStandardSpecimenSite())
                .append("standardSpecimenType", getStandardSpecimenType())
                .append("standardVisitType", getStandardVisitType())
                .append("standardClinicalStage", getStandardClinicalStage())
                .append("standardPathoTStaging", getStandardPathoTStaging())
                .append("standardPathoNStaging", getStandardPathoNStaging())
                .append("standardPathoMStaging", getStandardPathoMStaging())
                .append("standardDifferentiationDegree", getStandardDifferentiationDegree())
                .append("jsonGender", getJsonGender())
                .append("jsonSpecimenSite", getJsonSpecimenSite())
                .append("jsonSpecimenType", getJsonSpecimenType())
                .append("jsonVisitType", getJsonVisitType())
                .append("jsonClinicalStage", getJsonClinicalStage())
                .append("jsonPathoTStaging", getJsonPathoTStaging())
                .append("jsonPathoNStaging", getJsonPathoNStaging())
                .append("jsonPathoMStaging", getJsonPathoMStaging())
                .append("jsonDifferentiationDegree", getJsonDifferentiationDegree())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

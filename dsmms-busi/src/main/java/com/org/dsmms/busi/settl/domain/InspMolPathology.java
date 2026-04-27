package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 分子病理检查记录对象 insp_mol_pathology
 *
 * @author Captain
 * @date 2022-11-06
 */
public class InspMolPathology extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long inspMolPathologyId;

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
     * 分子病理号
     */
    @Excel(name = "分子病理号")
    private String molPathoNo;

    /**
     * 检测流水号
     */
    @Excel(name = "检测流水号")
    private String labSn;

    /**
     * 检测时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "检测时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date examDatetime;

    /**
     * 标本编号
     */
    @Excel(name = "标本编号")
    private String sampleNo;

    /**
     * 标本类型
     */
    @Excel(name = "标本类型")
    private String sampleType;

    /**
     * 检测平台
     */
    @Excel(name = "检测平台")
    private String testPlatform;

    /**
     * 检测项目
     */
    @Excel(name = "检测项目")
    private String testItem;

    /**
     * 检测方法
     */
    @Excel(name = "检测方法")
    private String testMethod;

    /**
     * 检测内容
     */
    @Excel(name = "检测内容")
    private String testContent;

    /**
     * 检测结果
     */
    @Excel(name = "检测结果")
    private String testResult;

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
     * 外显子
     */
    @Excel(name = "外显子")
    private String testExon;

    /**
     * 位点
     */
    @Excel(name = "位点")
    private String testLocus;

    /**
     * 检测基因
     */
    @Excel(name = "检测基因")
    private String testGene;

    /**
     * 转录本
     */
    @Excel(name = "转录本")
    private String TRANSCRIPT;

    /**
     * 核苷酸改变
     */
    @Excel(name = "核苷酸改变")
    private String nucleAlt;

    /**
     * 氨基酸改变
     */
    @Excel(name = "氨基酸改变")
    private String aminoAcidAlt;

    /**
     * 丰度
     */
    @Excel(name = "丰度")
    private String mutAbundance;

    /**
     * 变异类型
     */
    @Excel(name = "变异类型")
    private String variationType;

    /**
     * 变异解读
     */
    @Excel(name = "变异解读")
    private String mutInterpretation;

    /**
     * 基因型
     */
    @Excel(name = "基因型")
    private String genoType;

    /**
     * 取材部位
     */
    @Excel(name = "取材部位")
    private String samplingSite;

    /**
     * 测序深度
     */
    @Excel(name = "测序深度")
    private String geneSequencingDepth;

    /**
     * 肿瘤突变负荷
     */
    @Excel(name = "肿瘤突变负荷")
    private String TMB;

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
     * 性别
     */
    @Excel(name = "性别")
    private String standardGender;

    /**
     * 标本类型
     */
    @Excel(name = "标本类型")
    private String standardSampleType;

    /**
     * 检测项目
     */
    @Excel(name = "检测项目")
    private String standardTestItem;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 取材部位
     */
    @Excel(name = "取材部位")
    private String standardSamplingSite;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String jsonGender;

    /**
     * 标本类型
     */
    @Excel(name = "标本类型")
    private String jsonSampleType;

    /**
     * 检测项目
     */
    @Excel(name = "检测项目")
    private String jsonTestItem;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String jsonVisitType;

    /**
     * 取材部位
     */
    @Excel(name = "取材部位")
    private String jsonSamplingSite;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setInspMolPathologyId(Long inspMolPathologyId) {
        this.inspMolPathologyId = inspMolPathologyId;
    }

    public Long getInspMolPathologyId() {
        return inspMolPathologyId;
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

    public void setMolPathoNo(String molPathoNo) {
        this.molPathoNo = molPathoNo;
    }

    public String getMolPathoNo() {
        return molPathoNo;
    }

    public void setLabSn(String labSn) {
        this.labSn = labSn;
    }

    public String getLabSn() {
        return labSn;
    }

    public void setExamDatetime(Date examDatetime) {
        this.examDatetime = examDatetime;
    }

    public Date getExamDatetime() {
        return examDatetime;
    }

    public void setSampleNo(String sampleNo) {
        this.sampleNo = sampleNo;
    }

    public String getSampleNo() {
        return sampleNo;
    }

    public void setSampleType(String sampleType) {
        this.sampleType = sampleType;
    }

    public String getSampleType() {
        return sampleType;
    }

    public void setTestPlatform(String testPlatform) {
        this.testPlatform = testPlatform;
    }

    public String getTestPlatform() {
        return testPlatform;
    }

    public void setTestItem(String testItem) {
        this.testItem = testItem;
    }

    public String getTestItem() {
        return testItem;
    }

    public void setTestMethod(String testMethod) {
        this.testMethod = testMethod;
    }

    public String getTestMethod() {
        return testMethod;
    }

    public void setTestContent(String testContent) {
        this.testContent = testContent;
    }

    public String getTestContent() {
        return testContent;
    }

    public void setTestResult(String testResult) {
        this.testResult = testResult;
    }

    public String getTestResult() {
        return testResult;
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

    public void setTestExon(String testExon) {
        this.testExon = testExon;
    }

    public String getTestExon() {
        return testExon;
    }

    public void setTestLocus(String testLocus) {
        this.testLocus = testLocus;
    }

    public String getTestLocus() {
        return testLocus;
    }

    public void setTestGene(String testGene) {
        this.testGene = testGene;
    }

    public String getTestGene() {
        return testGene;
    }

    public void setTRANSCRIPT(String TRANSCRIPT) {
        this.TRANSCRIPT = TRANSCRIPT;
    }

    public String getTRANSCRIPT() {
        return TRANSCRIPT;
    }

    public void setNucleAlt(String nucleAlt) {
        this.nucleAlt = nucleAlt;
    }

    public String getNucleAlt() {
        return nucleAlt;
    }

    public void setAminoAcidAlt(String aminoAcidAlt) {
        this.aminoAcidAlt = aminoAcidAlt;
    }

    public String getAminoAcidAlt() {
        return aminoAcidAlt;
    }

    public void setMutAbundance(String mutAbundance) {
        this.mutAbundance = mutAbundance;
    }

    public String getMutAbundance() {
        return mutAbundance;
    }

    public void setVariationType(String variationType) {
        this.variationType = variationType;
    }

    public String getVariationType() {
        return variationType;
    }

    public void setMutInterpretation(String mutInterpretation) {
        this.mutInterpretation = mutInterpretation;
    }

    public String getMutInterpretation() {
        return mutInterpretation;
    }

    public void setGenoType(String genoType) {
        this.genoType = genoType;
    }

    public String getGenoType() {
        return genoType;
    }

    public void setSamplingSite(String samplingSite) {
        this.samplingSite = samplingSite;
    }

    public String getSamplingSite() {
        return samplingSite;
    }

    public void setGeneSequencingDepth(String geneSequencingDepth) {
        this.geneSequencingDepth = geneSequencingDepth;
    }

    public String getGeneSequencingDepth() {
        return geneSequencingDepth;
    }

    public void setTMB(String TMB) {
        this.TMB = TMB;
    }

    public String getTMB() {
        return TMB;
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

    public void setStandardGender(String standardGender) {
        this.standardGender = standardGender;
    }

    public String getStandardGender() {
        return standardGender;
    }

    public void setStandardSampleType(String standardSampleType) {
        this.standardSampleType = standardSampleType;
    }

    public String getStandardSampleType() {
        return standardSampleType;
    }

    public void setStandardTestItem(String standardTestItem) {
        this.standardTestItem = standardTestItem;
    }

    public String getStandardTestItem() {
        return standardTestItem;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setStandardSamplingSite(String standardSamplingSite) {
        this.standardSamplingSite = standardSamplingSite;
    }

    public String getStandardSamplingSite() {
        return standardSamplingSite;
    }

    public void setJsonGender(String jsonGender) {
        this.jsonGender = jsonGender;
    }

    public String getJsonGender() {
        return jsonGender;
    }

    public void setJsonSampleType(String jsonSampleType) {
        this.jsonSampleType = jsonSampleType;
    }

    public String getJsonSampleType() {
        return jsonSampleType;
    }

    public void setJsonTestItem(String jsonTestItem) {
        this.jsonTestItem = jsonTestItem;
    }

    public String getJsonTestItem() {
        return jsonTestItem;
    }

    public void setJsonVisitType(String jsonVisitType) {
        this.jsonVisitType = jsonVisitType;
    }

    public String getJsonVisitType() {
        return jsonVisitType;
    }

    public void setJsonSamplingSite(String jsonSamplingSite) {
        this.jsonSamplingSite = jsonSamplingSite;
    }

    public String getJsonSamplingSite() {
        return jsonSamplingSite;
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
                .append("inspMolPathologyId", getInspMolPathologyId())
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
                .append("molPathoNo", getMolPathoNo())
                .append("labSn", getLabSn())
                .append("examDatetime", getExamDatetime())
                .append("sampleNo", getSampleNo())
                .append("sampleType", getSampleType())
                .append("testPlatform", getTestPlatform())
                .append("testItem", getTestItem())
                .append("testMethod", getTestMethod())
                .append("testContent", getTestContent())
                .append("testResult", getTestResult())
                .append("reportNo", getReportNo())
                .append("reportDatetime", getReportDatetime())
                .append("testExon", getTestExon())
                .append("testLocus", getTestLocus())
                .append("testGene", getTestGene())
                .append("TRANSCRIPT", getTRANSCRIPT())
                .append("nucleAlt", getNucleAlt())
                .append("aminoAcidAlt", getAminoAcidAlt())
                .append("mutAbundance", getMutAbundance())
                .append("variationType", getVariationType())
                .append("mutInterpretation", getMutInterpretation())
                .append("genoType", getGenoType())
                .append("samplingSite", getSamplingSite())
                .append("geneSequencingDepth", getGeneSequencingDepth())
                .append("TMB", getTMB())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardGender", getStandardGender())
                .append("standardSampleType", getStandardSampleType())
                .append("standardTestItem", getStandardTestItem())
                .append("standardVisitType", getStandardVisitType())
                .append("standardSamplingSite", getStandardSamplingSite())
                .append("jsonGender", getJsonGender())
                .append("jsonSampleType", getJsonSampleType())
                .append("jsonTestItem", getJsonTestItem())
                .append("jsonVisitType", getJsonVisitType())
                .append("jsonSamplingSite", getJsonSamplingSite())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

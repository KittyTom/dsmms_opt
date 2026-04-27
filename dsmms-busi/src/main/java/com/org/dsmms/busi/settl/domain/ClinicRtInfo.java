package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 临床放疗记录对象 clinic_rt_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class ClinicRtInfo extends BaseEntity {
    /**
     * 数据行唯一记录
     */
    private Long clinicRtInfoId;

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
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "出生日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dateOfBirth;

    /**
     * 放疗流水号
     */
    @Excel(name = "放疗流水号")
    private String radioSn;

    /**
     * 疗程号
     */
    @Excel(name = "疗程号")
    private String courseSn;

    /**
     * 放疗开始日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "放疗开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date radioStartTime;

    /**
     * 放疗结束日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "放疗结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date radioEndTime;

    /**
     * 放疗技术
     */
    @Excel(name = "放疗技术")
    private String radioTech;

    /**
     * 放疗部位
     */
    @Excel(name = "放疗部位")
    private String radioSite;

    /**
     * 靶区部位
     */
    @Excel(name = "靶区部位")
    private String targetVolume;

    /**
     * 处方天数
     */
    @Excel(name = "处方天数")
    private Long presDays;

    /**
     * 处方总剂量
     */
    @Excel(name = "处方总剂量")
    private String presTotalDose;

    /**
     * 处方放疗次数
     */
    @Excel(name = "处方放疗次数")
    private Long presRadioCount;

    /**
     * 处方分次剂量
     */
    @Excel(name = "处方分次剂量")
    private String radioSingleDose;

    /**
     * 是否同步化疗
     */
    @Excel(name = "是否同步化疗")
    private String synChemoMark;

    /**
     * 同步化疗方案
     */
    @Excel(name = "同步化疗方案")
    private String synChemoScheme;

    /**
     * 是否同步其他药物治疗
     */
    @Excel(name = "是否同步其他药物治疗")
    private String synOtherSchemeMark;

    /**
     * 其他同步治疗方案
     */
    @Excel(name = "其他同步治疗方案")
    private String synOtherScheme;

    /**
     * 疗效评价日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "疗效评价日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date effectEvalTime;

    /**
     * 疗效评价
     */
    @Excel(name = "疗效评价")
    private String effectEval;

    /**
     * 不良反应
     */
    @Excel(name = "不良反应")
    private String adverseDrugReaction;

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
     * 治疗目的
     */
    @Excel(name = "治疗目的")
    private String therapeuticPurposes;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String standardGender;

    /**
     * 放疗部位
     */
    @Excel(name = "放疗部位")
    private String standardRadioSite;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String jsonGender;

    /**
     * 放疗部位
     */
    @Excel(name = "放疗部位")
    private String jsonRadioSite;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String jsonVisitType;

    /**
     * 不良反应
     */
    @Excel(name = "不良反应")
    private String jsonAdverseDrugReaction;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;


    public void setClinicRtInfoId(Long clinicRtInfoId) {
        this.clinicRtInfoId = clinicRtInfoId;
    }

    public Long getClinicRtInfoId() {
        return clinicRtInfoId;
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

    public void setRadioSn(String radioSn) {
        this.radioSn = radioSn;
    }

    public String getRadioSn() {
        return radioSn;
    }

    public void setCourseSn(String courseSn) {
        this.courseSn = courseSn;
    }

    public String getCourseSn() {
        return courseSn;
    }

    public void setRadioStartTime(Date radioStartTime) {
        this.radioStartTime = radioStartTime;
    }

    public Date getRadioStartTime() {
        return radioStartTime;
    }

    public void setRadioEndTime(Date radioEndTime) {
        this.radioEndTime = radioEndTime;
    }

    public Date getRadioEndTime() {
        return radioEndTime;
    }

    public void setRadioTech(String radioTech) {
        this.radioTech = radioTech;
    }

    public String getRadioTech() {
        return radioTech;
    }

    public void setRadioSite(String radioSite) {
        this.radioSite = radioSite;
    }

    public String getRadioSite() {
        return radioSite;
    }

    public void setTargetVolume(String targetVolume) {
        this.targetVolume = targetVolume;
    }

    public String getTargetVolume() {
        return targetVolume;
    }

    public void setPresDays(Long presDays) {
        this.presDays = presDays;
    }

    public Long getPresDays() {
        return presDays;
    }

    public void setPresTotalDose(String presTotalDose) {
        this.presTotalDose = presTotalDose;
    }

    public String getPresTotalDose() {
        return presTotalDose;
    }

    public void setPresRadioCount(Long presRadioCount) {
        this.presRadioCount = presRadioCount;
    }

    public Long getPresRadioCount() {
        return presRadioCount;
    }

    public void setRadioSingleDose(String radioSingleDose) {
        this.radioSingleDose = radioSingleDose;
    }

    public String getRadioSingleDose() {
        return radioSingleDose;
    }

    public void setSynChemoMark(String synChemoMark) {
        this.synChemoMark = synChemoMark;
    }

    public String getSynChemoMark() {
        return synChemoMark;
    }

    public void setSynChemoScheme(String synChemoScheme) {
        this.synChemoScheme = synChemoScheme;
    }

    public String getSynChemoScheme() {
        return synChemoScheme;
    }

    public void setSynOtherSchemeMark(String synOtherSchemeMark) {
        this.synOtherSchemeMark = synOtherSchemeMark;
    }

    public String getSynOtherSchemeMark() {
        return synOtherSchemeMark;
    }

    public void setSynOtherScheme(String synOtherScheme) {
        this.synOtherScheme = synOtherScheme;
    }

    public String getSynOtherScheme() {
        return synOtherScheme;
    }

    public void setEffectEvalTime(Date effectEvalTime) {
        this.effectEvalTime = effectEvalTime;
    }

    public Date getEffectEvalTime() {
        return effectEvalTime;
    }

    public void setEffectEval(String effectEval) {
        this.effectEval = effectEval;
    }

    public String getEffectEval() {
        return effectEval;
    }

    public void setAdverseDrugReaction(String adverseDrugReaction) {
        this.adverseDrugReaction = adverseDrugReaction;
    }

    public String getAdverseDrugReaction() {
        return adverseDrugReaction;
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

    public void setTherapeuticPurposes(String therapeuticPurposes) {
        this.therapeuticPurposes = therapeuticPurposes;
    }

    public String getTherapeuticPurposes() {
        return therapeuticPurposes;
    }

    public void setStandardGender(String standardGender) {
        this.standardGender = standardGender;
    }

    public String getStandardGender() {
        return standardGender;
    }

    public void setStandardRadioSite(String standardRadioSite) {
        this.standardRadioSite = standardRadioSite;
    }

    public String getStandardRadioSite() {
        return standardRadioSite;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setJsonGender(String jsonGender) {
        this.jsonGender = jsonGender;
    }

    public String getJsonGender() {
        return jsonGender;
    }

    public void setJsonRadioSite(String jsonRadioSite) {
        this.jsonRadioSite = jsonRadioSite;
    }

    public String getJsonRadioSite() {
        return jsonRadioSite;
    }

    public void setJsonVisitType(String jsonVisitType) {
        this.jsonVisitType = jsonVisitType;
    }

    public String getJsonVisitType() {
        return jsonVisitType;
    }

    public void setJsonAdverseDrugReaction(String jsonAdverseDrugReaction) {
        this.jsonAdverseDrugReaction = jsonAdverseDrugReaction;
    }

    public String getJsonAdverseDrugReaction() {
        return jsonAdverseDrugReaction;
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
                .append("clinicRtInfoId", getClinicRtInfoId())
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
                .append("radioSn", getRadioSn())
                .append("courseSn", getCourseSn())
                .append("radioStartTime", getRadioStartTime())
                .append("radioEndTime", getRadioEndTime())
                .append("radioTech", getRadioTech())
                .append("radioSite", getRadioSite())
                .append("targetVolume", getTargetVolume())
                .append("presDays", getPresDays())
                .append("presTotalDose", getPresTotalDose())
                .append("presRadioCount", getPresRadioCount())
                .append("radioSingleDose", getRadioSingleDose())
                .append("synChemoMark", getSynChemoMark())
                .append("synChemoScheme", getSynChemoScheme())
                .append("synOtherSchemeMark", getSynOtherSchemeMark())
                .append("synOtherScheme", getSynOtherScheme())
                .append("effectEvalTime", getEffectEvalTime())
                .append("effectEval", getEffectEval())
                .append("adverseDrugReaction", getAdverseDrugReaction())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("therapeuticPurposes", getTherapeuticPurposes())
                .append("standardGender", getStandardGender())
                .append("standardRadioSite", getStandardRadioSite())
                .append("standardVisitType", getStandardVisitType())
                .append("jsonGender", getJsonGender())
                .append("jsonRadioSite", getJsonRadioSite())
                .append("jsonVisitType", getJsonVisitType())
                .append("jsonAdverseDrugReaction", getJsonAdverseDrugReaction())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

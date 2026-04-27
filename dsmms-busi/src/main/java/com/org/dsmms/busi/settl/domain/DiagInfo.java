package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 诊断记录信息对象 diag_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class DiagInfo extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long diagInfoId;

    /**
     * 患者ID(与b02_1一定有值)
     */
    @Excel(name = "患者ID(与b02_1一定有值)")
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
     * 病案号
     */
    @Excel(name = "病案号")
    private String medicalRecordNo;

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
     * 诊断ID号
     */
    @Excel(name = "诊断ID号")
    private String diagId;

    /**
     * 诊断序号
     */
    @Excel(name = "诊断序号")
    private String diagSerialNumber;

    /**
     * 诊断类型
     */
    @Excel(name = "诊断类型")
    private String diagType;

    /**
     * 诊断编码
     */
    @Excel(name = "诊断编码")
    private String diagCode;

    /**
     * 诊断名称
     */
    @Excel(name = "诊断名称")
    private String diagName;

    /**
     * 诊断说明
     */
    @Excel(name = "诊断说明")
    private String diagExplanation;

    /**
     * 诊断时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "诊断时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date diagDatetime;

    /**
     * 是否明确诊断
     */
    @Excel(name = "是否明确诊断")
    private String confirmedDiagMark;

    /**
     * 是否主要诊断
     */
    @Excel(name = "是否主要诊断")
    private String maindiagMark;

    /**
     * 诊断医生代码
     */
    @Excel(name = "诊断医生代码")
    private String diagDoctorNo;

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
     * 诊断类型
     */
    @Excel(name = "诊断类型")
    private String standardDiagType;

    /**
     * 诊断名称
     */
    @Excel(name = "诊断名称")
    private String standardDiagNameD;

    /**
     * 病理诊断名称
     */
    @Excel(name = "病理诊断名称")
    private String standardDiagNameP;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 诊断类型
     */
    @Excel(name = "诊断类型")
    private String jsonDiagType;

    /**
     * 诊断名称
     */
    @Excel(name = "诊断名称")
    private String jsonDiagNameD;

    /**
     * 病理诊断名称
     */
    @Excel(name = "病理诊断名称")
    private String jsonDiagNameP;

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

    public void setDiagInfoId(Long diagInfoId) {
        this.diagInfoId = diagInfoId;
    }

    public Long getDiagInfoId() {
        return diagInfoId;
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

    public void setMedicalRecordNo(String medicalRecordNo) {
        this.medicalRecordNo = medicalRecordNo;
    }

    public String getMedicalRecordNo() {
        return medicalRecordNo;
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

    public void setDiagId(String diagId) {
        this.diagId = diagId;
    }

    public String getDiagId() {
        return diagId;
    }

    public void setDiagSerialNumber(String diagSerialNumber) {
        this.diagSerialNumber = diagSerialNumber;
    }

    public String getDiagSerialNumber() {
        return diagSerialNumber;
    }

    public void setDiagType(String diagType) {
        this.diagType = diagType;
    }

    public String getDiagType() {
        return diagType;
    }

    public void setDiagCode(String diagCode) {
        this.diagCode = diagCode;
    }

    public String getDiagCode() {
        return diagCode;
    }

    public void setDiagName(String diagName) {
        this.diagName = diagName;
    }

    public String getDiagName() {
        return diagName;
    }

    public void setDiagExplanation(String diagExplanation) {
        this.diagExplanation = diagExplanation;
    }

    public String getDiagExplanation() {
        return diagExplanation;
    }

    public void setDiagDatetime(Date diagDatetime) {
        this.diagDatetime = diagDatetime;
    }

    public Date getDiagDatetime() {
        return diagDatetime;
    }

    public void setConfirmedDiagMark(String confirmedDiagMark) {
        this.confirmedDiagMark = confirmedDiagMark;
    }

    public String getConfirmedDiagMark() {
        return confirmedDiagMark;
    }

    public void setMaindiagMark(String maindiagMark) {
        this.maindiagMark = maindiagMark;
    }

    public String getMaindiagMark() {
        return maindiagMark;
    }

    public void setDiagDoctorNo(String diagDoctorNo) {
        this.diagDoctorNo = diagDoctorNo;
    }

    public String getDiagDoctorNo() {
        return diagDoctorNo;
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

    public void setStandardDiagType(String standardDiagType) {
        this.standardDiagType = standardDiagType;
    }

    public String getStandardDiagType() {
        return standardDiagType;
    }

    public void setStandardDiagNameD(String standardDiagNameD) {
        this.standardDiagNameD = standardDiagNameD;
    }

    public String getStandardDiagNameD() {
        return standardDiagNameD;
    }

    public void setStandardDiagNameP(String standardDiagNameP) {
        this.standardDiagNameP = standardDiagNameP;
    }

    public String getStandardDiagNameP() {
        return standardDiagNameP;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setJsonDiagType(String jsonDiagType) {
        this.jsonDiagType = jsonDiagType;
    }

    public String getJsonDiagType() {
        return jsonDiagType;
    }

    public void setJsonDiagNameD(String jsonDiagNameD) {
        this.jsonDiagNameD = jsonDiagNameD;
    }

    public String getJsonDiagNameD() {
        return jsonDiagNameD;
    }

    public void setJsonDiagNameP(String jsonDiagNameP) {
        this.jsonDiagNameP = jsonDiagNameP;
    }

    public String getJsonDiagNameP() {
        return jsonDiagNameP;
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
                .append("diagInfoId", getDiagInfoId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("visitType", getVisitType())
                .append("visitCardNo", getVisitCardNo())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("outpatientNo", getOutpatientNo())
                .append("visitTimes", getVisitTimes())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("NAME", getNAME())
                .append("diagId", getDiagId())
                .append("diagSerialNumber", getDiagSerialNumber())
                .append("diagType", getDiagType())
                .append("diagCode", getDiagCode())
                .append("diagName", getDiagName())
                .append("diagExplanation", getDiagExplanation())
                .append("diagDatetime", getDiagDatetime())
                .append("confirmedDiagMark", getConfirmedDiagMark())
                .append("maindiagMark", getMaindiagMark())
                .append("diagDoctorNo", getDiagDoctorNo())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardDiagType", getStandardDiagType())
                .append("standardDiagNameD", getStandardDiagNameD())
                .append("standardDiagNameP", getStandardDiagNameP())
                .append("standardVisitType", getStandardVisitType())
                .append("jsonDiagType", getJsonDiagType())
                .append("jsonDiagNameD", getJsonDiagNameD())
                .append("jsonDiagNameP", getJsonDiagNameP())
                .append("jsonVisitType", getJsonVisitType())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

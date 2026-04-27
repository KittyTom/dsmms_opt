package com.org.dsmms.busi.settl.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 门诊患者信息对象 cl_patient
 *
 * @author Captain
 * @date 2022-11-06
 */
public class ClPatient extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long clPatientId;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private String patientId;

    /**
     * 单次就诊唯一标识号(与b02_1强关联且唯一)
     */
    @Excel(name = "单次就诊唯一标识号(与b02_1强关联且唯一)")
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
     * 患者姓名
     */
    @Excel(name = "患者姓名")
    private String NAME;

    /**
     * 挂号流水号
     */
    @Excel(name = "挂号流水号")
    private String regisSn;

    /**
     * 挂号时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "挂号时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date regisDatetime;

    /**
     * 就诊时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "就诊时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date visitDatetime;

    /**
     * 是否初诊
     */
    @Excel(name = "是否初诊")
    private String firstVisitMark;

    /**
     * 挂号渠道代码
     */
    @Excel(name = "挂号渠道代码")
    private String regisMethodCode;

    /**
     * 挂号渠道名称
     */
    @Excel(name = "挂号渠道名称")
    private String regisMethod;

    /**
     * 挂号类型代码
     */
    @Excel(name = "挂号类型代码")
    private String regisTypeCode;

    /**
     * 挂号类型
     */
    @Excel(name = "挂号类型")
    private String regisType;

    /**
     * 挂号金额（元）
     */
    @Excel(name = "挂号金额", readConverterExp = "元=")
    private BigDecimal regisChargePrice;

    /**
     * 实付金额（元）
     */
    @Excel(name = "实付金额", readConverterExp = "元=")
    private BigDecimal regisPaidPrice;

    /**
     * 挂号科室代码
     */
    @Excel(name = "挂号科室代码")
    private String regisDeptCode;

    /**
     * 挂号科室名称
     */
    @Excel(name = "挂号科室名称")
    private String regisDeptName;

    /**
     * 就诊医生代码
     */
    @Excel(name = "就诊医生代码")
    private String visitDoctorNo;

    /**
     * 医师职称名称
     */
    @Excel(name = "医师职称名称")
    private String technicalTitle;

    /**
     * 医师职务名称
     */
    @Excel(name = "医师职务名称")
    private String jobTitle;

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
     * 挂号渠道名称
     */
    @Excel(name = "挂号渠道名称")
    private String standardRegisMethod;

    /**
     * 挂号类型
     */
    @Excel(name = "挂号类型")
    private String standardRegisType;

    /**
     * 挂号科室名称
     */
    @Excel(name = "挂号科室名称")
    private String standardRegisDeptName;

    /**
     * 医师职称名称
     */
    @Excel(name = "医师职称名称")
    private String standardTechnicalTitle;

    /**
     * 医师职务名称
     */
    @Excel(name = "医师职务名称")
    private String standardJobTitle;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 挂号渠道名称
     */
    @Excel(name = "挂号渠道名称")
    private String jsonRegisMethod;

    /**
     * 挂号类型
     */
    @Excel(name = "挂号类型")
    private String jsonRegisType;

    /**
     * 挂号科室名称
     */
    @Excel(name = "挂号科室名称")
    private String jsonRegisDeptName;

    /**
     * 医师职称名称
     */
    @Excel(name = "医师职称名称")
    private String jsonTechnicalTitle;

    /**
     * 医师职务名称
     */
    @Excel(name = "医师职务名称")
    private String jsonJobTitle;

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

    public void setClPatientId(Long clPatientId) {
        this.clPatientId = clPatientId;
    }

    public Long getClPatientId() {
        return clPatientId;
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

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }

    public String getNAME() {
        return NAME;
    }

    public void setRegisSn(String regisSn) {
        this.regisSn = regisSn;
    }

    public String getRegisSn() {
        return regisSn;
    }

    public void setRegisDatetime(Date regisDatetime) {
        this.regisDatetime = regisDatetime;
    }

    public Date getRegisDatetime() {
        return regisDatetime;
    }

    public void setVisitDatetime(Date visitDatetime) {
        this.visitDatetime = visitDatetime;
    }

    public Date getVisitDatetime() {
        return visitDatetime;
    }

    public void setFirstVisitMark(String firstVisitMark) {
        this.firstVisitMark = firstVisitMark;
    }

    public String getFirstVisitMark() {
        return firstVisitMark;
    }

    public void setRegisMethodCode(String regisMethodCode) {
        this.regisMethodCode = regisMethodCode;
    }

    public String getRegisMethodCode() {
        return regisMethodCode;
    }

    public void setRegisMethod(String regisMethod) {
        this.regisMethod = regisMethod;
    }

    public String getRegisMethod() {
        return regisMethod;
    }

    public void setRegisTypeCode(String regisTypeCode) {
        this.regisTypeCode = regisTypeCode;
    }

    public String getRegisTypeCode() {
        return regisTypeCode;
    }

    public void setRegisType(String regisType) {
        this.regisType = regisType;
    }

    public String getRegisType() {
        return regisType;
    }

    public void setRegisChargePrice(BigDecimal regisChargePrice) {
        this.regisChargePrice = regisChargePrice;
    }

    public BigDecimal getRegisChargePrice() {
        return regisChargePrice;
    }

    public void setRegisPaidPrice(BigDecimal regisPaidPrice) {
        this.regisPaidPrice = regisPaidPrice;
    }

    public BigDecimal getRegisPaidPrice() {
        return regisPaidPrice;
    }

    public void setRegisDeptCode(String regisDeptCode) {
        this.regisDeptCode = regisDeptCode;
    }

    public String getRegisDeptCode() {
        return regisDeptCode;
    }

    public void setRegisDeptName(String regisDeptName) {
        this.regisDeptName = regisDeptName;
    }

    public String getRegisDeptName() {
        return regisDeptName;
    }

    public void setVisitDoctorNo(String visitDoctorNo) {
        this.visitDoctorNo = visitDoctorNo;
    }

    public String getVisitDoctorNo() {
        return visitDoctorNo;
    }

    public void setTechnicalTitle(String technicalTitle) {
        this.technicalTitle = technicalTitle;
    }

    public String getTechnicalTitle() {
        return technicalTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() {
        return jobTitle;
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

    public void setStandardRegisMethod(String standardRegisMethod) {
        this.standardRegisMethod = standardRegisMethod;
    }

    public String getStandardRegisMethod() {
        return standardRegisMethod;
    }

    public void setStandardRegisType(String standardRegisType) {
        this.standardRegisType = standardRegisType;
    }

    public String getStandardRegisType() {
        return standardRegisType;
    }

    public void setStandardRegisDeptName(String standardRegisDeptName) {
        this.standardRegisDeptName = standardRegisDeptName;
    }

    public String getStandardRegisDeptName() {
        return standardRegisDeptName;
    }

    public void setStandardTechnicalTitle(String standardTechnicalTitle) {
        this.standardTechnicalTitle = standardTechnicalTitle;
    }

    public String getStandardTechnicalTitle() {
        return standardTechnicalTitle;
    }

    public void setStandardJobTitle(String standardJobTitle) {
        this.standardJobTitle = standardJobTitle;
    }

    public String getStandardJobTitle() {
        return standardJobTitle;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setJsonRegisMethod(String jsonRegisMethod) {
        this.jsonRegisMethod = jsonRegisMethod;
    }

    public String getJsonRegisMethod() {
        return jsonRegisMethod;
    }

    public void setJsonRegisType(String jsonRegisType) {
        this.jsonRegisType = jsonRegisType;
    }

    public String getJsonRegisType() {
        return jsonRegisType;
    }

    public void setJsonRegisDeptName(String jsonRegisDeptName) {
        this.jsonRegisDeptName = jsonRegisDeptName;
    }

    public String getJsonRegisDeptName() {
        return jsonRegisDeptName;
    }

    public void setJsonTechnicalTitle(String jsonTechnicalTitle) {
        this.jsonTechnicalTitle = jsonTechnicalTitle;
    }

    public String getJsonTechnicalTitle() {
        return jsonTechnicalTitle;
    }

    public void setJsonJobTitle(String jsonJobTitle) {
        this.jsonJobTitle = jsonJobTitle;
    }

    public String getJsonJobTitle() {
        return jsonJobTitle;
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
                .append("clPatientId", getClPatientId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("visitType", getVisitType())
                .append("visitCardNo", getVisitCardNo())
                .append("outpatientNo", getOutpatientNo())
                .append("visitTimes", getVisitTimes())
                .append("NAME", getNAME())
                .append("regisSn", getRegisSn())
                .append("regisDatetime", getRegisDatetime())
                .append("visitDatetime", getVisitDatetime())
                .append("firstVisitMark", getFirstVisitMark())
                .append("regisMethodCode", getRegisMethodCode())
                .append("regisMethod", getRegisMethod())
                .append("regisTypeCode", getRegisTypeCode())
                .append("regisType", getRegisType())
                .append("regisChargePrice", getRegisChargePrice())
                .append("regisPaidPrice", getRegisPaidPrice())
                .append("regisDeptCode", getRegisDeptCode())
                .append("regisDeptName", getRegisDeptName())
                .append("visitDoctorNo", getVisitDoctorNo())
                .append("technicalTitle", getTechnicalTitle())
                .append("jobTitle", getJobTitle())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardRegisMethod", getStandardRegisMethod())
                .append("standardRegisType", getStandardRegisType())
                .append("standardRegisDeptName", getStandardRegisDeptName())
                .append("standardTechnicalTitle", getStandardTechnicalTitle())
                .append("standardJobTitle", getStandardJobTitle())
                .append("standardVisitType", getStandardVisitType())
                .append("jsonRegisMethod", getJsonRegisMethod())
                .append("jsonRegisType", getJsonRegisType())
                .append("jsonRegisDeptName", getJsonRegisDeptName())
                .append("jsonTechnicalTitle", getJsonTechnicalTitle())
                .append("jsonJobTitle", getJsonJobTitle())
                .append("jsonVisitType", getJsonVisitType())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

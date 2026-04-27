package com.org.dsmms.busi.homepage.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 手术列对象 list_operation
 *
 * @author Captain
 * @date 2022-11-06
 */
@ApiModel("手术列对象")
public class ListOperation extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long listOperationId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    @Excel(name = "就诊流水号")
    private String admissionNo;

    /**
     * 手术医师编码
     */
    @ApiModelProperty("手术医师编码")
    @Excel(name = "手术医师编码")
    private String operationDoctorCode;

    /**
     * 手术医师姓名
     */
    @ApiModelProperty("手术医师姓名")
    @Excel(name = "手术医师姓名")
    private String operationDoctorName;

    /**
     * 手术医师I助编码
     */
    @ApiModelProperty("手术医师I助编码")
    @Excel(name = "手术医师I助编码")
    private String firstOperdoctorcode;

    /**
     * 手术医师I助姓名
     */
    @ApiModelProperty("手术医师I助姓名")
    @Excel(name = "手术医师I助姓名")
    private String firstOperdoctorname;

    /**
     * 手术医师II助编码
     */
    @ApiModelProperty("手术医师II助编码")
    @Excel(name = "手术医师II助编码")
    private String secondOperdoctorcode;

    /**
     * 手术医师II助姓名
     */
    @ApiModelProperty("手术医师II助姓名")
    @Excel(name = "手术医师II助姓名")
    private String secondOperdoctorname;

    /**
     * 麻醉师编码
     */
    @ApiModelProperty("麻醉师编码")
    @Excel(name = "麻醉师编码")
    private String anesthesiologistCode;

    /**
     * 麻醉师姓名
     */
    @ApiModelProperty("麻醉师姓名")
    @Excel(name = "麻醉师姓名")
    private String anesthesiologistName;

    /**
     * 手术执行日期时间（精确到秒）
     */
    @ApiModelProperty("手术执行日期时间（精确到秒）")
    @Excel(name = "手术执行日期时间", readConverterExp = "精=确到秒")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date operationDate;

    /**
     * 麻醉方式字典表
     */
    @ApiModelProperty("麻醉方式字典表")
    @Excel(name = "麻醉方式字典表")
    private String anaesthesiaType;

    /**
     * 麻醉开始时间
     */
    @ApiModelProperty("麻醉开始时间")
    @Excel(name = "麻醉开始时间")
    private Date anaesthesiaStartDate;

    /**
     * 麻醉结束时间
     */
    @ApiModelProperty("麻醉结束时间")
    @Excel(name = "麻醉结束时间")
    private Date anaesthesiaEndDate;
    /**
     * 手术并发症编码
     */
    @ApiModelProperty("手术并发症编码")
    @Excel(name = "手术并发症编码")
    private String complicationCode;

    /**
     * 手术并发症名称
     */
    @ApiModelProperty("手术并发症名称")
    @Excel(name = "手术并发症名称")
    private String complicationName;

    /**
     * 手术记录医师编码
     */
    @ApiModelProperty("手术记录医师编码")
    @Excel(name = "手术记录医师编码")
    private String recordDoctorCode;

    /**
     * 手术记录医师名字
     */
    @ApiModelProperty("手术记录医师名字")
    @Excel(name = "手术记录医师名字")
    private String recordDoctorName;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createDate;

    /**
     * 手术执行结束时间(精确到秒)等于开始时间
     */
    @ApiModelProperty("手术执行结束时间(精确到秒)等于开始时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "手术执行结束时间(精确到秒)等于开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationFinishDate;

    /**
     * 是否有手术并发症(0否，1是)
     */
    @ApiModelProperty("是否有手术并发症(0否，1是)")
    @Excel(name = "是否有手术并发症(0否，1是)")
    private String isComplication;

    /**
     * 医院的手术记录序号
     */
    @ApiModelProperty("医院的手术记录序号")
    @Excel(name = "医院的手术记录序号")
    private String operationRecordNo;

    /**
     * 外部标识字段
     */
    @ApiModelProperty("外部标识字段")
    @Excel(name = "外部标识字段")
    private String yyId;

    /**
     * 数据状态
     */
    @ApiModelProperty("数据状态")
    @Excel(name = "数据状态")
    private Integer statusCd;

    /**
     * 参保人编码
     */
    @ApiModelProperty("参保人编码")
    @Excel(name = "参保人编码")
    private String patientId;

    /**
     * 患者就诊唯一标识
     */
    @ApiModelProperty("患者就诊唯一标识")
    @Excel(name = "患者就诊唯一标识")
    private String visitSn;
    //手术详细
    private List<ListOperationDetail> operationDetails;

    public void setListOperationId(Long listOperationId) {
        this.listOperationId = listOperationId;
    }

    public Long getListOperationId() {
        return listOperationId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setOperationDoctorCode(String operationDoctorCode) {
        this.operationDoctorCode = operationDoctorCode;
    }

    public String getOperationDoctorCode() {
        return operationDoctorCode;
    }

    public void setOperationDoctorName(String operationDoctorName) {
        this.operationDoctorName = operationDoctorName;
    }

    public String getOperationDoctorName() {
        return operationDoctorName;
    }

    public void setFirstOperdoctorcode(String firstOperdoctorcode) {
        this.firstOperdoctorcode = firstOperdoctorcode;
    }

    public String getFirstOperdoctorcode() {
        return firstOperdoctorcode;
    }

    public void setFirstOperdoctorname(String firstOperdoctorname) {
        this.firstOperdoctorname = firstOperdoctorname;
    }

    public String getFirstOperdoctorname() {
        return firstOperdoctorname;
    }

    public void setSecondOperdoctorcode(String secondOperdoctorcode) {
        this.secondOperdoctorcode = secondOperdoctorcode;
    }

    public String getSecondOperdoctorcode() {
        return secondOperdoctorcode;
    }

    public void setSecondOperdoctorname(String secondOperdoctorname) {
        this.secondOperdoctorname = secondOperdoctorname;
    }

    public String getSecondOperdoctorname() {
        return secondOperdoctorname;
    }

    public void setAnesthesiologistCode(String anesthesiologistCode) {
        this.anesthesiologistCode = anesthesiologistCode;
    }

    public String getAnesthesiologistCode() {
        return anesthesiologistCode;
    }

    public void setAnesthesiologistName(String anesthesiologistName) {
        this.anesthesiologistName = anesthesiologistName;
    }

    public String getAnesthesiologistName() {
        return anesthesiologistName;
    }

    public void setOperationDate(Date operationDate) {
        this.operationDate = operationDate;
    }

    public Date getOperationDate() {
        return operationDate;
    }

    public void setAnaesthesiaType(String anaesthesiaType) {
        this.anaesthesiaType = anaesthesiaType;
    }

    public String getAnaesthesiaType() {
        return anaesthesiaType;
    }

    public Date getAnaesthesiaStartDate() {
        return anaesthesiaStartDate;
    }

    public void setAnaesthesiaStartDate(Date anaesthesiaStartDate) {
        this.anaesthesiaStartDate = anaesthesiaStartDate;
    }

    public Date getAnaesthesiaEndDate() {
        return anaesthesiaEndDate;
    }

    public void setAnaesthesiaEndDate(Date anaesthesiaEndDate) {
        this.anaesthesiaEndDate = anaesthesiaEndDate;
    }

    public void setComplicationCode(String complicationCode) {
        this.complicationCode = complicationCode;
    }

    public String getComplicationCode() {
        return complicationCode;
    }

    public void setComplicationName(String complicationName) {
        this.complicationName = complicationName;
    }

    public String getComplicationName() {
        return complicationName;
    }

    public void setRecordDoctorCode(String recordDoctorCode) {
        this.recordDoctorCode = recordDoctorCode;
    }

    public String getRecordDoctorCode() {
        return recordDoctorCode;
    }

    public void setRecordDoctorName(String recordDoctorName) {
        this.recordDoctorName = recordDoctorName;
    }

    public String getRecordDoctorName() {
        return recordDoctorName;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setOperationFinishDate(Date operationFinishDate) {
        this.operationFinishDate = operationFinishDate;
    }

    public Date getOperationFinishDate() {
        return operationFinishDate;
    }

    public void setIsComplication(String isComplication) {
        this.isComplication = isComplication;
    }

    public String getIsComplication() {
        return isComplication;
    }

    public void setOperationRecordNo(String operationRecordNo) {
        this.operationRecordNo = operationRecordNo;
    }

    public String getOperationRecordNo() {
        return operationRecordNo;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    public void setStatusCd(Integer statusCd) {
        this.statusCd = statusCd;
    }

    public Integer getStatusCd() {
        return statusCd;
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

    public List<ListOperationDetail> getOperationDetails() {
        return operationDetails;
    }

    public void setOperationDetails(List<ListOperationDetail> operationDetails) {
        this.operationDetails = operationDetails;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("listOperationId", getListOperationId())
                .append("admissionNo", getAdmissionNo())
                .append("operationDoctorCode", getOperationDoctorCode())
                .append("operationDoctorName", getOperationDoctorName())
                .append("firstOperdoctorcode", getFirstOperdoctorcode())
                .append("firstOperdoctorname", getFirstOperdoctorname())
                .append("secondOperdoctorcode", getSecondOperdoctorcode())
                .append("secondOperdoctorname", getSecondOperdoctorname())
                .append("anesthesiologistCode", getAnesthesiologistCode())
                .append("anesthesiologistName", getAnesthesiologistName())
                .append("operationDate", getOperationDate())
                .append("anaesthesiaType", getAnaesthesiaType())
                .append("anaesthesiaStartDate", getComplicationCode())
                .append("complicationCode", getAnaesthesiaStartDate())
                .append("anaesthesiaEndDate", getAnaesthesiaEndDate())
                .append("complicationName", getComplicationName())
                .append("recordDoctorCode", getRecordDoctorCode())
                .append("recordDoctorName", getRecordDoctorName())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("operationFinishDate", getOperationFinishDate())
                .append("isComplication", getIsComplication())
                .append("operationRecordNo", getOperationRecordNo())
                .append("yyId", getYyId())
                .append("statusCd", getStatusCd())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

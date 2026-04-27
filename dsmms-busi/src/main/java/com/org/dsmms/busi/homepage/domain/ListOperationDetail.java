package com.org.dsmms.busi.homepage.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 手术明细对象 list_operation_detail
 *
 * @author Captain
 * @date 2022-11-06
 */
@ApiModel("手术明细对象")
public class ListOperationDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long listOperationDetailId;

    /**
     * 手术列表主键
     */
    @ApiModelProperty("手术列表主键")
    private Long listOperationId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("")
    @Excel(name = "就诊流水号")
    private String admissionNo;

    /**
     * 手术编码
     */
    @ApiModelProperty("手术编码")
    @Excel(name = "手术编码")
    private String operationCode;

    /**
     * 手术名称
     */
    @ApiModelProperty("手术名称")
    @Excel(name = "手术名称")
    private String operationName;

    /**
     * 参考手术等级字典表
     */
    @ApiModelProperty("参考手术等级字典表")
    @Excel(name = "参考手术等级字典表")
    private String operationLevel;

    /**
     * 参考手术切口分类
     */
    @ApiModelProperty("参考手术切口分类")
    @Excel(name = "参考手术切口分类")
    private String operationIncisionClass;

    /**
     * 参考手术切口愈合等级字典
     */
    @ApiModelProperty("参考手术切口愈合等级字典")
    @Excel(name = "参考手术切口愈合等级字典")
    private String operationHealClass;

    /**
     * 指本条记录的是第几个手术
     */
    @ApiModelProperty("指本条记录的是第几个手术")
    @Excel(name = "指本条记录的是第几个手术")
    private String operationNo;

    /**
     * 主次标识，0-非主手术；1-主手术;一次手术记录，有且只有一个主手术
     */
    @ApiModelProperty("主次标识，0-非主手术；1-主手术;一次手术记录，有且只有一个主手术")
    @Excel(name = "主次标识，0-非主手术；1-主手术;一次手术记录，有且只有一个主手术")
    private String isMajorIden;

    /**
     * 创建时间
     */
    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date createDate;

    /**
     * 医院记录序号
     */
    @ApiModelProperty("医院的手术记录序号")
    @Excel(name = "医院的手术记录序号")
    private String operationRecordNo;

    /**
     * 属于那个方面的手术
     */
    @ApiModelProperty("属于那个方面的手术")
    private String operField;

    /**
     * 外部标识字段
     */
    @ApiModelProperty("外部标识字段")
    @Excel(name = "外部标识字段")
    private String yyId;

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

    public void setListOperationDetailId(Long listOperationDetailId) {
        this.listOperationDetailId = listOperationDetailId;
    }

    public Long getListOperationDetailId() {
        return listOperationDetailId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setOperationCode(String operationCode) {
        this.operationCode = operationCode;
    }

    public String getOperationCode() {
        return operationCode;
    }

    public void setOperationName(String operationName) {
        this.operationName = operationName;
    }

    public String getOperationName() {
        return operationName;
    }

    public void setOperationLevel(String operationLevel) {
        this.operationLevel = operationLevel;
    }

    public String getOperationLevel() {
        return operationLevel;
    }

    public void setOperationIncisionClass(String operationIncisionClass) {
        this.operationIncisionClass = operationIncisionClass;
    }

    public String getOperationIncisionClass() {
        return operationIncisionClass;
    }

    public void setOperationHealClass(String operationHealClass) {
        this.operationHealClass = operationHealClass;
    }

    public String getOperationHealClass() {
        return operationHealClass;
    }

    public void setOperationNo(String operationNo) {
        this.operationNo = operationNo;
    }

    public String getOperationNo() {
        return operationNo;
    }

    public void setIsMajorIden(String isMajorIden) {
        this.isMajorIden = isMajorIden;
    }

    public String getIsMajorIden() {
        return isMajorIden;
    }

    public void setOperationRecordNo(String operationRecordNo) {
        this.operationRecordNo = operationRecordNo;
    }

    public String getOperationRecordNo() {
        return operationRecordNo;
    }

    public void setOperField(String operField) {
        this.operField = operField;
    }

    public String getOperField() {
        return operField;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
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

    public Long getListOperationId() {
        return listOperationId;
    }

    public void setListOperationId(Long listOperationId) {
        this.listOperationId = listOperationId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("listOperationDetailId", getListOperationDetailId()).append("listOperationId", getListOperationId())
                .append("admissionNo", getAdmissionNo()).append("operationCode", getOperationCode())
                .append("operationName", getOperationName()).append("operationLevel", getOperationLevel())
                .append("operationIncisionClass", getOperationIncisionClass()).append("operationHealClass", getOperationHealClass())
                .append("operationNo", getOperationNo()).append("isMajorIden", getIsMajorIden())
                .append("createStaff", getCreateStaff()).append("createDate", getCreateDate())
                .append("operationRecordNo", getOperationRecordNo()).append("operField", getOperField()).append("yyId", getYyId()).append("statusCd", getStatusCd())
                .append("patientId", getPatientId()).append("visitSn", getVisitSn())
                .append("updateDate", getUpdateDate()).append("updateStaff", getUpdateStaff()).toString();
    }

}

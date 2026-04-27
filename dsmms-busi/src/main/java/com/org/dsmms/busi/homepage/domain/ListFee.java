package com.org.dsmms.busi.homepage.domain;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 收费明细对象 list_fee
 *
 * @author Captain
 * @date 2022-11-06
 */
@ApiModel("收费明细对象")
public class ListFee extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long listFeeId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    @Excel(name = "就诊流水号")
    private String admissionNo;

    /**
     * 结算日期
     */
    @ApiModelProperty("结算日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结算日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date BILLDATE;

    /**
     * 交易流水号（就诊流水号）
     */
    @ApiModelProperty("交易流水号（就诊流水号）")
    @Excel(name = "交易流水号", readConverterExp = "就=诊流水号")
    private String PID;

    /**
     * 产品类型（0：药品，1：项目）
     */
    @ApiModelProperty("产品类型（0：药品，1：项目）")
    @Excel(name = "产品类型", readConverterExp = "0=：药品，1：项目")
    private String PTYPE;

    /**
     * 费用类型名称
     */
    @ApiModelProperty("费用类型名称")
    @Excel(name = "费用类型名称")
    private String FEETYPE;

    /**
     * 服务日期
     */
    @ApiModelProperty("服务日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "服务日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date itemDate;

    /**
     * 项目ID
     */
    @ApiModelProperty(" 项目ID")
    @Excel(name = "项目ID")
    private String itemId;

    /**
     * 项目名称
     */
    @ApiModelProperty(" 项目名称")
    @Excel(name = "项目名称")
    private String itemName;

    /**
     * 项目类型ID（如A、B）
     */
    @ApiModelProperty("项目类型ID（如A、B）")
    @Excel(name = "项目类型ID", readConverterExp = "如=A、B")
    private String itemTypeId;

    /**
     * 项目类型名称（如：手术费、西药费、检查费···）
     */
    @ApiModelProperty("项目类型名称（如：手术费、西药费、检查费···）")
    @Excel(name = "项目类型名称", readConverterExp = "如=：手术费、西药费、检查费···")
    private String itemTypeName;

    /**
     * 单价
     */
    @ApiModelProperty("单价")
    @Excel(name = "单价")
    private BigDecimal PRICE;

    /**
     * 数量
     */
    @ApiModelProperty("数量")
    @Excel(name = "数量")
    private Integer NUMBERS;

    /**
     * 总费用
     */
    @ApiModelProperty("总费用")
    @Excel(name = "总费用")
    private BigDecimal COSTS;

    /**
     * 医生编码
     */
    @ApiModelProperty("医生编码")
    @Excel(name = "医生编码")
    private String physicianId;

    /**
     * 医生名称
     */
    @ApiModelProperty("医生名称")
    @Excel(name = "医生名称")
    private String physicianName;

    /**
     * 科室编码
     */
    @ApiModelProperty("科室编码")
    @Excel(name = "科室编码")
    private String deptId;

    /**
     * 科室名称
     */
    @ApiModelProperty("科室名称")
    @Excel(name = "科室名称")
    private String deptName;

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

    /**
     * 扩展数据
     */
    private ListFeeExt listFeeExt;

    @JsonIgnore
    private List<ListFeeAttr> listFeeAttrs;

    public void setListFeeId(Long listFeeId) {
        this.listFeeId = listFeeId;
    }

    public Long getListFeeId() {
        return listFeeId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public String getPTYPE() {
        return PTYPE;
    }

    public void setPTYPE(String PTYPE) {
        this.PTYPE = PTYPE;
    }

    public void setPID(String PID) {
        this.PID = PID;
    }

    public String getPID() {
        return PID;
    }

    public Date getBILLDATE() {
        return BILLDATE;
    }

    public void setBILLDATE(Date BILLDATE) {
        this.BILLDATE = BILLDATE;
    }

    public String getFEETYPE() {
        return FEETYPE;
    }

    public void setFEETYPE(String FEETYPE) {
        this.FEETYPE = FEETYPE;
    }

    public void setItemDate(Date itemDate) {
        this.itemDate = itemDate;
    }

    public Date getItemDate() {
        return itemDate;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemTypeId(String itemTypeId) {
        this.itemTypeId = itemTypeId;
    }

    public String getItemTypeId() {
        return itemTypeId;
    }

    public void setItemTypeName(String itemTypeName) {
        this.itemTypeName = itemTypeName;
    }

    public String getItemTypeName() {
        return itemTypeName;
    }

    public BigDecimal getPRICE() {
        return PRICE;
    }

    public void setPRICE(BigDecimal PRICE) {
        this.PRICE = PRICE;
    }

    public Integer getNUMBERS() {
        return NUMBERS;
    }

    public void setNUMBERS(Integer NUMBERS) {
        this.NUMBERS = NUMBERS;
    }

    public BigDecimal getCosts() {
        return COSTS;
    }

    public void setCosts(BigDecimal COSTS) {
        this.COSTS = COSTS;
    }

    public void setPhysicianId(String physicianId) {
        this.physicianId = physicianId;
    }

    public String getPhysicianId() {
        return physicianId;
    }

    public void setPhysicianName(String physicianName) {
        this.physicianName = physicianName;
    }

    public String getPhysicianName() {
        return physicianName;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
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

    public List<ListFeeAttr> getListFeeAttrs() {
        return listFeeAttrs;
    }

    public void setListFeeAttrs(List<ListFeeAttr> listFeeAttrs) {
        this.listFeeAttrs = listFeeAttrs;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("listFeeId", getListFeeId()).append("admissionNo", getAdmissionNo()).append("BILLDATE", getBILLDATE()).append("PID", getPID()).append("PTYPE", getPTYPE()).append("FEETYPE", getFEETYPE()).append("itemDate", getItemDate()).append("itemId", getItemId()).append("itemName", getItemName()).append("itemTypeId", getItemTypeId()).append("itemTypeName", getItemTypeName()).append("PRICE", getPRICE()).append("NUMBERS", getNUMBERS()).append("COSTS", getCosts()).append("physicianId", getPhysicianId()).append("physicianName", getPhysicianName()).append("deptId", getDeptId()).append("deptName", getDeptName()).append("yyId", getYyId()).append("statusCd", getStatusCd()).append("patientId", getPatientId()).append("visitSn", getVisitSn()).append("createDate", getCreateDate()).append("updateDate", getUpdateDate()).append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff()).toString();
    }

    public ListFeeExt getListFeeExt() {
        return listFeeExt;
    }

    public void setListFeeExt(ListFeeExt listFeeExt) {
        this.listFeeExt = listFeeExt;
    }
}

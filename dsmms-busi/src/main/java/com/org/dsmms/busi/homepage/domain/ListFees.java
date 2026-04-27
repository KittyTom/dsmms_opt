package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 费用明细对象 list_fees
 *
 * @author Captain
 * @date 2023-09-05
 */
public class ListFees extends BaseEntity {

    /**
     * 记录主键
     */
    private Long listFeeId;

    /**
     * 就诊流水号
     */
    private String admissionNo;

    /**
     * 结算日期
     */
    private Date billDate;

    /**
     * 交易流水号（就诊流水号）
     */
    @Excel(name = "交易流水号", readConverterExp = "就=诊流水号")
    private String pid;

    /**
     * 产品类型（0：药品，1：项目）
     */
    @Excel(name = "产品类型", readConverterExp = "0=：药品，1：项目")
    private String ptype;

    /**
     * 费用类型名称
     */
    private String feeType;

    /**
     * 服务日期
     */
    private Date itemDate;

    /**
     * 项目ID
     */
    private String itemId;

    /**
     * 项目名称
     */
    private String itemName;

    /**
     * 项目类型ID（如A、B）
     */
    @Excel(name = "项目类型ID", readConverterExp = "如=A、B")
    private String itemTypeId;

    /**
     * 项目类型名称（如：手术费、西药费、检查费···）
     */
    @Excel(name = "项目类型名称", readConverterExp = "如=：手术费、西药费、检查费···")
    private String itemTypeName;

    /**
     * 单价
     */
    private BigDecimal price;

    /**
     * 数量
     */
    private Integer numbers;

    /**
     * 总费用
     */
    private BigDecimal costs;

    /**
     * 自费费用
     */
    private BigDecimal itemOwnpayAmt;

    /**
     * 甲类费用
     */
    private BigDecimal itemClaaAmt;

    /**
     * 乙类费用
     */
    private BigDecimal itemClabAmt;

    /**
     * 其他费用
     */
    private BigDecimal itemOthAmt;

    /**
     * 自费费用1
     */
    private BigDecimal itemFulamtOwnpayAmt;

    /**
     * 甲类费用1
     */
    private BigDecimal itemClaaSumfee;

    /**
     * 备用费用1
     */
    private BigDecimal itemBack1Amt;

    /**
     * 备用费用2
     */
    private BigDecimal itemBack2Amt;

    /**
     * 单病种代码
     */
    private String sindiseCodeCode;

    /**
     * 单病种代码名称
     */
    private String sindiseCodeName;

    /**
     * 日间手术代码
     */
    private String daysrgCodeCode;

    /**
     * 日间手术代码名称
     */
    private String daysrgCodeName;

    /**
     * 医生编码
     */
    private String physicianId;

    /**
     * 医生名称
     */
    private String physicianName;

    /**
     * 科室编码
     */
    private String deptId;

    /**
     * 科室名称
     */
    private String deptName;

    /**
     * 外部标识字段
     */
    private String yyId;

    /**
     * 参保人编码
     */
    private String patientId;

    /**
     * 患者就诊唯一标识
     */
    private String visitSn;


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

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    public String getPid() {
        return pid;
    }

    public void setPtype(String ptype) {
        this.ptype = ptype;
    }

    public String getPtype() {
        return ptype;
    }

    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    public String getFeeType() {
        return feeType;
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

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setNumbers(Integer numbers) {
        this.numbers = numbers;
    }

    public Integer getNumbers() {
        return numbers;
    }

    public void setCosts(BigDecimal costs) {
        this.costs = costs;
    }

    public BigDecimal getCosts() {
        return costs;
    }

    public void setItemOwnpayAmt(BigDecimal itemOwnpayAmt) {
        this.itemOwnpayAmt = itemOwnpayAmt;
    }

    public BigDecimal getItemOwnpayAmt() {
        return itemOwnpayAmt;
    }

    public void setItemClaaAmt(BigDecimal itemClaaAmt) {
        this.itemClaaAmt = itemClaaAmt;
    }

    public BigDecimal getItemClaaAmt() {
        return itemClaaAmt;
    }

    public void setItemClabAmt(BigDecimal itemClabAmt) {
        this.itemClabAmt = itemClabAmt;
    }

    public BigDecimal getItemClabAmt() {
        return itemClabAmt;
    }

    public void setItemOthAmt(BigDecimal itemOthAmt) {
        this.itemOthAmt = itemOthAmt;
    }

    public BigDecimal getItemOthAmt() {
        return itemOthAmt;
    }

    public void setItemFulamtOwnpayAmt(BigDecimal itemFulamtOwnpayAmt) {
        this.itemFulamtOwnpayAmt = itemFulamtOwnpayAmt;
    }

    public BigDecimal getItemFulamtOwnpayAmt() {
        return itemFulamtOwnpayAmt;
    }

    public void setItemClaaSumfee(BigDecimal itemClaaSumfee) {
        this.itemClaaSumfee = itemClaaSumfee;
    }

    public BigDecimal getItemClaaSumfee() {
        return itemClaaSumfee;
    }

    public void setItemBack1Amt(BigDecimal itemBack1Amt) {
        this.itemBack1Amt = itemBack1Amt;
    }

    public BigDecimal getItemBack1Amt() {
        return itemBack1Amt;
    }

    public void setItemBack2Amt(BigDecimal itemBack2Amt) {
        this.itemBack2Amt = itemBack2Amt;
    }

    public BigDecimal getItemBack2Amt() {
        return itemBack2Amt;
    }

    public void setSindiseCodeCode(String sindiseCodeCode) {
        this.sindiseCodeCode = sindiseCodeCode;
    }

    public String getSindiseCodeCode() {
        return sindiseCodeCode;
    }

    public void setSindiseCodeName(String sindiseCodeName) {
        this.sindiseCodeName = sindiseCodeName;
    }

    public String getSindiseCodeName() {
        return sindiseCodeName;
    }

    public void setDaysrgCodeCode(String daysrgCodeCode) {
        this.daysrgCodeCode = daysrgCodeCode;
    }

    public String getDaysrgCodeCode() {
        return daysrgCodeCode;
    }

    public void setDaysrgCodeName(String daysrgCodeName) {
        this.daysrgCodeName = daysrgCodeName;
    }

    public String getDaysrgCodeName() {
        return daysrgCodeName;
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


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("listFeeId", getListFeeId())
                .append("admissionNo", getAdmissionNo())
                .append("billDate", getBillDate())
                .append("pid", getPid())
                .append("ptype", getPtype())
                .append("feeType", getFeeType())
                .append("itemDate", getItemDate())
                .append("itemId", getItemId())
                .append("itemName", getItemName())
                .append("itemTypeId", getItemTypeId())
                .append("itemTypeName", getItemTypeName())
                .append("price", getPrice())
                .append("numbers", getNumbers())
                .append("costs", getCosts())
                .append("itemOwnpayAmt", getItemOwnpayAmt())
                .append("itemClaaAmt", getItemClaaAmt())
                .append("itemClabAmt", getItemClabAmt())
                .append("itemOthAmt", getItemOthAmt())
                .append("itemFulamtOwnpayAmt", getItemFulamtOwnpayAmt())
                .append("itemClaaSumfee", getItemClaaSumfee())
                .append("itemBack1Amt", getItemBack1Amt())
                .append("itemBack2Amt", getItemBack2Amt())
                .append("sindiseCodeCode", getSindiseCodeCode())
                .append("sindiseCodeName", getSindiseCodeName())
                .append("daysrgCodeCode", getDaysrgCodeCode())
                .append("daysrgCodeName", getDaysrgCodeName())
                .append("physicianId", getPhysicianId())
                .append("physicianName", getPhysicianName())
                .append("deptId", getDeptId())
                .append("deptName", getDeptName())
                .append("yyId", getYyId())
                .append("statusCd", getStatusCd())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("tenantCode", getTenantCode())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

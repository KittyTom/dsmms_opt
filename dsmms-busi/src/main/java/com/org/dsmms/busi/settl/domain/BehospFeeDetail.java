package com.org.dsmms.busi.settl.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 住院收费记录信息对象 behosp_fee_detail
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BehospFeeDetail extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long behospFeeDetailId;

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
     * 费用明细流水号
     */
    @Excel(name = "费用明细流水号")
    private String expenseSn;

    /**
     * 收据号
     */
    @Excel(name = "收据号")
    private String receiptNo;

    /**
     * 医嘱流水号
     */
    @Excel(name = "医嘱流水号")
    private String orderSn;

    /**
     * 医嘱类别
     */
    @Excel(name = "医嘱类别")
    private String orderType;

    /**
     * 收费时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "收费时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date expenseDatetime;

    /**
     * 交易类别代码
     */
    @Excel(name = "交易类别代码")
    private String transactionTypeCode;

    /**
     * 交易类别名称
     */
    @Excel(name = "交易类别名称")
    private String transactionTypeName;

    /**
     * 收费项目类型代码
     */
    @Excel(name = "收费项目类型代码")
    private String itemTypeCode;

    /**
     * 收费项目类型名称
     */
    @Excel(name = "收费项目类型名称")
    private String itemTypeName;

    /**
     * 收费项目代码
     */
    @Excel(name = "收费项目代码")
    private String itemCode;

    /**
     * 收费项目名称
     */
    @Excel(name = "收费项目名称")
    private String itemName;

    /**
     * 收费项目单位
     */
    @Excel(name = "收费项目单位")
    private String itemUnit;

    /**
     * 费用明细项目单价（元）
     */
    @Excel(name = "费用明细项目单价", readConverterExp = "元=")
    private BigDecimal itemUnitPrice;

    /**
     * 费用明细项目数量
     */
    @Excel(name = "费用明细项目数量")
    private BigDecimal itemAmount;

    /**
     * 收费项目总金额（元）
     */
    @Excel(name = "收费项目总金额", readConverterExp = "元=")
    private BigDecimal itemTotalPrice;

    /**
     * 交易流水号（就诊流水号）
     */
    @Excel(name = "交易流水号", readConverterExp = "就=诊流水号")
    private String PID;

    /**
     * 产品类型（0：药品，1：项目）
     */
    @Excel(name = "产品类型", readConverterExp = "0=：药品，1：项目")
    private String PTYPE;

    /**
     * 服务日期
     */
    @Excel(name = "服务日期")
    private String itemDate;

    /**
     * 医生编码
     */
    @Excel(name = "医生编码")
    private String physicianId;

    /**
     * 医生名称
     */
    @Excel(name = "医生名称")
    private String physicianName;

    /**
     * 科室编码
     */
    @Excel(name = "科室编码")
    private String deptId;

    /**
     * 科室名称
     */
    @Excel(name = "科室名称")
    private String deptName;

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
     * 交易类别名称
     */
    @Excel(name = "交易类别名称")
    private String standardTransactionTypeName;

    /**
     * 收费项目类型名称
     */
    @Excel(name = "收费项目类型名称")
    private String standardItemTypeName;

    /**
     * 收费项目单位
     */
    @Excel(name = "收费项目单位")
    private String standardItemUnit;

    /**
     * 医嘱类别
     */
    @Excel(name = "医嘱类别")
    private String standardOrderType;

    /**
     * 交易类别名称
     */
    @Excel(name = "交易类别名称")
    private String jsonTransactionTypeName;

    /**
     * 收费项目类型名称
     */
    @Excel(name = "收费项目类型名称")
    private String jsonItemTypeName;

    /**
     * 收费项目单位
     */
    @Excel(name = "收费项目单位")
    private String jsonItemUnit;

    /**
     * 医嘱类别
     */
    @Excel(name = "医嘱类别")
    private String jsonOrderType;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setBehospFeeDetailId(Long behospFeeDetailId) {
        this.behospFeeDetailId = behospFeeDetailId;
    }

    public Long getBehospFeeDetailId() {
        return behospFeeDetailId;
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

    public void setExpenseSn(String expenseSn) {
        this.expenseSn = expenseSn;
    }

    public String getExpenseSn() {
        return expenseSn;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getReceiptNo() {
        return receiptNo;
    }

    public void setOrderSn(String orderSn) {
        this.orderSn = orderSn;
    }

    public String getOrderSn() {
        return orderSn;
    }

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setExpenseDatetime(Date expenseDatetime) {
        this.expenseDatetime = expenseDatetime;
    }

    public Date getExpenseDatetime() {
        return expenseDatetime;
    }

    public void setTransactionTypeCode(String transactionTypeCode) {
        this.transactionTypeCode = transactionTypeCode;
    }

    public String getTransactionTypeCode() {
        return transactionTypeCode;
    }

    public void setTransactionTypeName(String transactionTypeName) {
        this.transactionTypeName = transactionTypeName;
    }

    public String getTransactionTypeName() {
        return transactionTypeName;
    }

    public void setItemTypeCode(String itemTypeCode) {
        this.itemTypeCode = itemTypeCode;
    }

    public String getItemTypeCode() {
        return itemTypeCode;
    }

    public void setItemTypeName(String itemTypeName) {
        this.itemTypeName = itemTypeName;
    }

    public String getItemTypeName() {
        return itemTypeName;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemUnit(String itemUnit) {
        this.itemUnit = itemUnit;
    }

    public String getItemUnit() {
        return itemUnit;
    }

    public void setItemUnitPrice(BigDecimal itemUnitPrice) {
        this.itemUnitPrice = itemUnitPrice;
    }

    public BigDecimal getItemUnitPrice() {
        return itemUnitPrice;
    }

    public void setItemAmount(BigDecimal itemAmount) {
        this.itemAmount = itemAmount;
    }

    public BigDecimal getItemAmount() {
        return itemAmount;
    }

    public void setItemTotalPrice(BigDecimal itemTotalPrice) {
        this.itemTotalPrice = itemTotalPrice;
    }

    public BigDecimal getItemTotalPrice() {
        return itemTotalPrice;
    }

    public void setPID(String PID) {
        this.PID = PID;
    }

    public String getPID() {
        return PID;
    }

    public void setPTYPE(String PTYPE) {
        this.PTYPE = PTYPE;
    }

    public String getPTYPE() {
        return PTYPE;
    }

    public void setItemDate(String itemDate) {
        this.itemDate = itemDate;
    }

    public String getItemDate() {
        return itemDate;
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

    public void setStandardTransactionTypeName(String standardTransactionTypeName) {
        this.standardTransactionTypeName = standardTransactionTypeName;
    }

    public String getStandardTransactionTypeName() {
        return standardTransactionTypeName;
    }

    public void setStandardItemTypeName(String standardItemTypeName) {
        this.standardItemTypeName = standardItemTypeName;
    }

    public String getStandardItemTypeName() {
        return standardItemTypeName;
    }

    public void setStandardItemUnit(String standardItemUnit) {
        this.standardItemUnit = standardItemUnit;
    }

    public String getStandardItemUnit() {
        return standardItemUnit;
    }

    public void setStandardOrderType(String standardOrderType) {
        this.standardOrderType = standardOrderType;
    }

    public String getStandardOrderType() {
        return standardOrderType;
    }

    public void setJsonTransactionTypeName(String jsonTransactionTypeName) {
        this.jsonTransactionTypeName = jsonTransactionTypeName;
    }

    public String getJsonTransactionTypeName() {
        return jsonTransactionTypeName;
    }

    public void setJsonItemTypeName(String jsonItemTypeName) {
        this.jsonItemTypeName = jsonItemTypeName;
    }

    public String getJsonItemTypeName() {
        return jsonItemTypeName;
    }

    public void setJsonItemUnit(String jsonItemUnit) {
        this.jsonItemUnit = jsonItemUnit;
    }

    public String getJsonItemUnit() {
        return jsonItemUnit;
    }

    public void setJsonOrderType(String jsonOrderType) {
        this.jsonOrderType = jsonOrderType;
    }

    public String getJsonOrderType() {
        return jsonOrderType;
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
                .append("behospFeeDetailId", getBehospFeeDetailId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("expenseSn", getExpenseSn())
                .append("receiptNo", getReceiptNo())
                .append("orderSn", getOrderSn())
                .append("orderType", getOrderType())
                .append("expenseDatetime", getExpenseDatetime())
                .append("transactionTypeCode", getTransactionTypeCode())
                .append("transactionTypeName", getTransactionTypeName())
                .append("itemTypeCode", getItemTypeCode())
                .append("itemTypeName", getItemTypeName())
                .append("itemCode", getItemCode())
                .append("itemName", getItemName())
                .append("itemUnit", getItemUnit())
                .append("itemUnitPrice", getItemUnitPrice())
                .append("itemAmount", getItemAmount())
                .append("itemTotalPrice", getItemTotalPrice())
                .append("PID", getPID())
                .append("PTYPE", getPTYPE())
                .append("itemDate", getItemDate())
                .append("physicianId", getPhysicianId())
                .append("physicianName", getPhysicianName())
                .append("deptId", getDeptId())
                .append("deptName", getDeptName())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardTransactionTypeName", getStandardTransactionTypeName())
                .append("standardItemTypeName", getStandardItemTypeName())
                .append("standardItemUnit", getStandardItemUnit())
                .append("standardOrderType", getStandardOrderType())
                .append("jsonTransactionTypeName", getJsonTransactionTypeName())
                .append("jsonItemTypeName", getJsonItemTypeName())
                .append("jsonItemUnit", getJsonItemUnit())
                .append("jsonOrderType", getJsonOrderType())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

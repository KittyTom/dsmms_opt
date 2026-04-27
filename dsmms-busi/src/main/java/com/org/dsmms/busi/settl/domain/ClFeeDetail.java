package com.org.dsmms.busi.settl.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 门诊收费记录信息对象 cl_fee_detail
 *
 * @author Captain
 * @date 2022-11-06
 */
public class ClFeeDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long clFeeDetailId;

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
     * 收费记录明细流水号
     */
    @Excel(name = "收费记录明细流水号")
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
     * 费用明细项目金额（元）
     */
    @Excel(name = "费用明细项目金额", readConverterExp = "元=")
    private BigDecimal itemTotalPrice;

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
     * 收费项目名称
     */
    @Excel(name = "收费项目名称")
    private String standardItemName;

    /**
     * 收费项目单位
     */
    @Excel(name = "收费项目单位")
    private String standardItemUnit;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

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
     * 收费项目名称
     */
    @Excel(name = "收费项目名称")
    private String jsonItemName;

    /**
     * 收费项目单位
     */
    @Excel(name = "收费项目单位")
    private String jsonItemUnit;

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

    public void setClFeeDetailId(Long clFeeDetailId) {
        this.clFeeDetailId = clFeeDetailId;
    }

    public Long getClFeeDetailId() {
        return clFeeDetailId;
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

    public void setStandardItemName(String standardItemName) {
        this.standardItemName = standardItemName;
    }

    public String getStandardItemName() {
        return standardItemName;
    }

    public void setStandardItemUnit(String standardItemUnit) {
        this.standardItemUnit = standardItemUnit;
    }

    public String getStandardItemUnit() {
        return standardItemUnit;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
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

    public void setJsonItemName(String jsonItemName) {
        this.jsonItemName = jsonItemName;
    }

    public String getJsonItemName() {
        return jsonItemName;
    }

    public void setJsonItemUnit(String jsonItemUnit) {
        this.jsonItemUnit = jsonItemUnit;
    }

    public String getJsonItemUnit() {
        return jsonItemUnit;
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
                .append("clFeeDetailId", getClFeeDetailId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("visitType", getVisitType())
                .append("visitCardNo", getVisitCardNo())
                .append("outpatientNo", getOutpatientNo())
                .append("visitTimes", getVisitTimes())
                .append("expenseSn", getExpenseSn())
                .append("receiptNo", getReceiptNo())
                .append("orderSn", getOrderSn())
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
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardTransactionTypeName", getStandardTransactionTypeName())
                .append("standardItemTypeName", getStandardItemTypeName())
                .append("standardItemName", getStandardItemName())
                .append("standardItemUnit", getStandardItemUnit())
                .append("standardVisitType", getStandardVisitType())
                .append("jsonTransactionTypeName", getJsonTransactionTypeName())
                .append("jsonItemTypeName", getJsonItemTypeName())
                .append("jsonItemName", getJsonItemName())
                .append("jsonItemUnit", getJsonItemUnit())
                .append("jsonVisitType", getJsonVisitType())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 费用明细信息记录对象 list_fees_detail
 *
 * @author Captain
 * @date 2023-12-26
 */
public class ListFeesDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long listFeesDetailId;

    /**
     * 记录费用表主键
     */
    private Long listFeesId;

    /**
     * 清单流水号清单流水号
     */
    private String admissionNo;

    /**
     * 患者ID患者在本院的唯一标识
     */
    private String patientId;

    /**
     * 用于区分门诊、住院0（门诊）1（住院）
     */
    private Integer listFeeDetailType;

    /**
     * 就诊类型就诊类型：门诊、急诊
     */
    private String visitType;

    /**
     * 门诊号患者门诊就诊时对应的门诊号或者病历号
     */
    private String outpatientNo;

    /**
     * 病案号患者在本院就诊时使用的病案号
     */
    private String medicalRecordNo;

    /**
     * 住院号患者住院号
     */
    private String inpatientNo;

    /**
     * 医嘱类别医嘱类别：长期医嘱、临时医嘱、出院带药
     */
    private String orderType;

    /**
     * 医嘱流水号与表14-1医嘱流水号关联
     */
    private String orderSn;

    /**
     * 收据号记录每次收费行为唯一号
     */
    private String receiptNo;

    /**
     * 交易类别代码填写医院原始代码
     */
    private String transactionTypeCode;

    /**
     * 交易类别名称交易类别中文名称，如收费、退费、红冲等。
     */
    private String transactionTypeName;

    /**
     * 收费项目类型代码填写医院原始代码
     */
    private String itemTypeCode;

    /**
     * 收费项目类型名称收费项目对应的类型
     */
    private String itemTypeName;

    /**
     * 收费项目代码本系统收费项目标准编码
     */
    private String itemCode;

    /**
     * 收费项目代码本系统收费项目标准名称
     */
    private String itemName;

    /**
     * 药品剂量单位 药品项目必填
     */
    private String doseUnit;

    /**
     * 剂型 药品项目必填
     */
    private String dosageForm;

    /**
     * 规格
     */
    private String specifications;

    /**
     * 收费项目单位
     */
    private String itemUnit;

    /**
     * 费用明细项目单价（元）类型为数值，且精度小于等于4。
     */
    private BigDecimal itemUnitPrice;

    /**
     * 费用明细项目数量类型为数值，且精度小于等于4。
     */
    private BigDecimal itemAmount;

    /**
     * 费用明细项目金额（元）类型为数值，且精度小于等于4。
     */
    private BigDecimal itemTotalPrice;

    /**
     * 扩展字段1用于填写补充信息
     */
    private String extendData1;

    /**
     * 扩展字段2用于填写补充信息
     */
    private String extendData2;

    /**
     * 服务日期
     */
    private Date itemDate;

    /**
     * 数据唯一标识
     */
    private String yyId;

    public void setListFeesDetailId(Long listFeesDetailId) {
        this.listFeesDetailId = listFeesDetailId;
    }

    public Long getListFeesDetailId() {
        return listFeesDetailId;
    }

    public void setListFeesId(Long listFeesId) {
        this.listFeesId = listFeesId;
    }

    public Long getListFeesId() {
        return listFeesId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setListFeeDetailType(Integer listFeeDetailType) {
        this.listFeeDetailType = listFeeDetailType;
    }

    public Integer getListFeeDetailType() {
        return listFeeDetailType;
    }

    public void setVisitType(String visitType) {
        this.visitType = visitType;
    }

    public String getVisitType() {
        return visitType;
    }

    public void setOutpatientNo(String outpatientNo) {
        this.outpatientNo = outpatientNo;
    }

    public String getOutpatientNo() {
        return outpatientNo;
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

    public void setOrderType(String orderType) {
        this.orderType = orderType;
    }

    public String getOrderType() {
        return orderType;
    }

    public void setOrderSn(String orderSn) {
        this.orderSn = orderSn;
    }

    public String getOrderSn() {
        return orderSn;
    }

    public void setReceiptNo(String receiptNo) {
        this.receiptNo = receiptNo;
    }

    public String getReceiptNo() {
        return receiptNo;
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

    public void setDoseUnit(String doseUnit) {
        this.doseUnit = doseUnit;
    }

    public String getDoseUnit() {
        return doseUnit;
    }

    public void setDosageForm(String dosageForm) {
        this.dosageForm = dosageForm;
    }

    public String getDosageForm() {
        return dosageForm;
    }

    public void setSpecifications(String specifications) {
        this.specifications = specifications;
    }

    public String getSpecifications() {
        return specifications;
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

    public void setItemDate(Date itemDate) {
        this.itemDate = itemDate;
    }

    public Date getItemDate() {
        return itemDate;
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
                .append("listFeesDetailId", getListFeesDetailId())
                .append("listFeesId", getListFeesId())
                .append("admissionNo", getAdmissionNo())
                .append("patientId", getPatientId())
                .append("listFeeDetailType", getListFeeDetailType())
                .append("visitType", getVisitType())
                .append("outpatientNo", getOutpatientNo())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("orderType", getOrderType())
                .append("orderSn", getOrderSn())
                .append("receiptNo", getReceiptNo())
                .append("transactionTypeCode", getTransactionTypeCode())
                .append("transactionTypeName", getTransactionTypeName())
                .append("itemTypeCode", getItemTypeCode())
                .append("itemTypeName", getItemTypeName())
                .append("itemCode", getItemCode())
                .append("itemName", getItemName())
                .append("doseUnit", getDoseUnit())
                .append("dosageForm", getDosageForm())
                .append("specifications", getSpecifications())
                .append("itemUnit", getItemUnit())
                .append("itemUnitPrice", getItemUnitPrice())
                .append("itemAmount", getItemAmount())
                .append("itemTotalPrice", getItemTotalPrice())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("itemDate", getItemDate())
                .append("yyId", getYyId())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .toString();
    }
}

package com.org.dsmms.busi.settl.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 费用结算明细对象 bill_fee_detail
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BillFeeDetail extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long billFeeDetailId;

    /**
     * 患者ID(患者唯一)
     */
    @Excel(name = "患者ID(患者唯一)")
    private String patientId;

    /**
     * 单次就诊唯一标识号(唯一)
     */
    @Excel(name = "单次就诊唯一标识号(唯一)")
    private String visitSn;

    /**
     * 交易流水号
     */
    @Excel(name = "交易流水号")
    private String TRADENO;

    /**
     * 就医方式编码
     */
    @Excel(name = "就医方式编码")
    private String claimTypeId;

    /**
     * 就医方式名称
     */
    @Excel(name = "就医方式名称")
    private String claimTypeName;

    /**
     * 是否异地就医（0：否，1：是）
     */
    @Excel(name = "是否异地就医", readConverterExp = "0=：否，1：是")
    private String unusualFlag;

    /**
     * 是否转入院
     */
    @Excel(name = "是否转入院")
    private String inPatientTransferFlag;

    /**
     * 费用发生医院编码
     */
    @Excel(name = "费用发生医院编码")
    private String hospitalFeeId;

    /**
     * 费用发生医院名称
     */
    @Excel(name = "费用发生医院名称")
    private String hospitalFeeName;

    /**
     * 转外医院名称
     */
    @Excel(name = "转外医院名称")
    private String hospitalOutName;

    /**
     * 统筹区编码（参保地）
     */
    @Excel(name = "统筹区编码", readConverterExp = "参=保地")
    private String areaId;

    /**
     * 统筹区名称
     */
    @Excel(name = "统筹区名称")
    private String areaName;

    /**
     * 基金类型编码（200：职工，202：居民，999其他）
     */
    @Excel(name = "基金类型编码", readConverterExp = "2=00：职工，202：居民，999其他")
    private String fundTypeId;

    /**
     * 基金类型名称
     */
    @Excel(name = "基金类型名称")
    private String fundTypeName;

    /**
     * 参保类型编码
     */
    @Excel(name = "参保类型编码")
    private String benefitTypeId;

    /**
     * 参保类型名称（如基本医疗保险|居民医疗保险|农民工当期住院）
     */
    @Excel(name = "参保类型名称", readConverterExp = "如=基本医疗保险|居民医疗保险|农民工当期住院")
    private String benefitTypeName;

    /**
     * 人员类别编码
     */
    @Excel(name = "人员类别编码")
    private String benefitGroupId;

    /**
     * 人员类别名称（如 城镇居民| 学生儿童|大学生| 在职 | 在职-灵活就业 |退休-灵活就业 |灵活就业 |退休| 离休 ）
     */
    @Excel(name = "人员类别名称", readConverterExp = "如=,城=镇居民|,学=生儿童|大学生|,在=职,|=,在=职-灵活就业,|=退休-灵活就业,|=灵活就业,|=退休|,离=休")
    private String benefitGroupName;

    /**
     * 结算日期
     */
    @Excel(name = "结算日期")
    private String BILLDATE;

    /**
     * 单据号（可传医保端的住院流水号）
     */
    @Excel(name = "单据号", readConverterExp = "可=传医保端的住院流水号")
    private String billNo;

    /**
     * 医保审核医保中心代码,就医地统筹区（医保报销统筹区，999999：其他）
     */
    @Excel(name = "医保审核医保中心代码,就医地统筹区", readConverterExp = "医=保报销统筹区，999999：其他")
    private String bmiCode;

    /**
     * 医保审核医保中心名称,就医地统筹区
     */
    @Excel(name = "医保审核医保中心名称,就医地统筹区")
    private String bmiName;

    /**
     * 单据总金额(申报值)
     */
    @Excel(name = "单据总金额(申报值)")
    private String totalAmount;

    /**
     * 项目付费对应的统筹基金额度（具体根据当地账户结构对接决定）
     */
    @Excel(name = "项目付费对应的统筹基金额度", readConverterExp = "具=体根据当地账户结构对接决定")
    private String TCZF;

    /**
     * 规定病种名称
     */
    @Excel(name = "规定病种名称")
    private String specifiedDiseases;

    /**
     * 报销金额（所有报销金额，单据总金额-报销金额=患者自付）
     */
    @Excel(name = "报销金额", readConverterExp = "所=有报销金额，单据总金额-报销金额=患者自付")
    private String wipedMoney;

    /**
     * 现金支付金额（计算自费）
     */
    @Excel(name = "现金支付金额", readConverterExp = "计=算自费")
    private String cashPay;

    /**
     * 按床日标志
     */
    @Excel(name = "按床日标志")
    private String LONGTERM;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    /**
     * 记录的创建员工
     */
    @Excel(name = "记录的创建员工")
    private Long createStaff;

    /**
     * 记录的修改员工
     */
    @Excel(name = "记录的修改员工")
    private Long updateStaff;

    public void setBillFeeDetailId(Long billFeeDetailId) {
        this.billFeeDetailId = billFeeDetailId;
    }

    public Long getBillFeeDetailId() {
        return billFeeDetailId;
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

    public void setTRADENO(String TRADENO) {
        this.TRADENO = TRADENO;
    }

    public String getTRADENO() {
        return TRADENO;
    }

    public void setClaimTypeId(String claimTypeId) {
        this.claimTypeId = claimTypeId;
    }

    public String getClaimTypeId() {
        return claimTypeId;
    }

    public void setClaimTypeName(String claimTypeName) {
        this.claimTypeName = claimTypeName;
    }

    public String getClaimTypeName() {
        return claimTypeName;
    }

    public void setUnusualFlag(String unusualFlag) {
        this.unusualFlag = unusualFlag;
    }

    public String getUnusualFlag() {
        return unusualFlag;
    }

    public void setInPatientTransferFlag(String inPatientTransferFlag) {
        this.inPatientTransferFlag = inPatientTransferFlag;
    }

    public String getInPatientTransferFlag() {
        return inPatientTransferFlag;
    }

    public void setHospitalFeeId(String hospitalFeeId) {
        this.hospitalFeeId = hospitalFeeId;
    }

    public String getHospitalFeeId() {
        return hospitalFeeId;
    }

    public void setHospitalFeeName(String hospitalFeeName) {
        this.hospitalFeeName = hospitalFeeName;
    }

    public String getHospitalFeeName() {
        return hospitalFeeName;
    }

    public void setHospitalOutName(String hospitalOutName) {
        this.hospitalOutName = hospitalOutName;
    }

    public String getHospitalOutName() {
        return hospitalOutName;
    }

    public void setAreaId(String areaId) {
        this.areaId = areaId;
    }

    public String getAreaId() {
        return areaId;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public String getAreaName() {
        return areaName;
    }

    public void setFundTypeId(String fundTypeId) {
        this.fundTypeId = fundTypeId;
    }

    public String getFundTypeId() {
        return fundTypeId;
    }

    public void setFundTypeName(String fundTypeName) {
        this.fundTypeName = fundTypeName;
    }

    public String getFundTypeName() {
        return fundTypeName;
    }

    public void setBenefitTypeId(String benefitTypeId) {
        this.benefitTypeId = benefitTypeId;
    }

    public String getBenefitTypeId() {
        return benefitTypeId;
    }

    public void setBenefitTypeName(String benefitTypeName) {
        this.benefitTypeName = benefitTypeName;
    }

    public String getBenefitTypeName() {
        return benefitTypeName;
    }

    public void setBenefitGroupId(String benefitGroupId) {
        this.benefitGroupId = benefitGroupId;
    }

    public String getBenefitGroupId() {
        return benefitGroupId;
    }

    public void setBenefitGroupName(String benefitGroupName) {
        this.benefitGroupName = benefitGroupName;
    }

    public String getBenefitGroupName() {
        return benefitGroupName;
    }

    public void setBILLDATE(String BILLDATE) {
        this.BILLDATE = BILLDATE;
    }

    public String getBILLDATE() {
        return BILLDATE;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBmiCode(String bmiCode) {
        this.bmiCode = bmiCode;
    }

    public String getBmiCode() {
        return bmiCode;
    }

    public void setBmiName(String bmiName) {
        this.bmiName = bmiName;
    }

    public String getBmiName() {
        return bmiName;
    }

    public void setTotalAmount(String totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getTotalAmount() {
        return totalAmount;
    }

    public void setTCZF(String TCZF) {
        this.TCZF = TCZF;
    }

    public String getTCZF() {
        return TCZF;
    }

    public void setSpecifiedDiseases(String specifiedDiseases) {
        this.specifiedDiseases = specifiedDiseases;
    }

    public String getSpecifiedDiseases() {
        return specifiedDiseases;
    }

    public void setWipedMoney(String wipedMoney) {
        this.wipedMoney = wipedMoney;
    }

    public String getWipedMoney() {
        return wipedMoney;
    }

    public void setCashPay(String cashPay) {
        this.cashPay = cashPay;
    }

    public String getCashPay() {
        return cashPay;
    }

    public void setLONGTERM(String LONGTERM) {
        this.LONGTERM = LONGTERM;
    }

    public String getLONGTERM() {
        return LONGTERM;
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
                .append("billFeeDetailId", getBillFeeDetailId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("TRADENO", getTRADENO())
                .append("claimTypeId", getClaimTypeId())
                .append("claimTypeName", getClaimTypeName())
                .append("unusualFlag", getUnusualFlag())
                .append("inPatientTransferFlag", getInPatientTransferFlag())
                .append("hospitalFeeId", getHospitalFeeId())
                .append("hospitalFeeName", getHospitalFeeName())
                .append("hospitalOutName", getHospitalOutName())
                .append("areaId", getAreaId())
                .append("areaName", getAreaName())
                .append("fundTypeId", getFundTypeId())
                .append("fundTypeName", getFundTypeName())
                .append("benefitTypeId", getBenefitTypeId())
                .append("benefitTypeName", getBenefitTypeName())
                .append("benefitGroupId", getBenefitGroupId())
                .append("benefitGroupName", getBenefitGroupName())
                .append("BILLDATE", getBILLDATE())
                .append("billNo", getBillNo())
                .append("bmiCode", getBmiCode())
                .append("bmiName", getBmiName())
                .append("totalAmount", getTotalAmount())
                .append("TCZF", getTCZF())
                .append("specifiedDiseases", getSpecifiedDiseases())
                .append("wipedMoney", getWipedMoney())
                .append("cashPay", getCashPay())
                .append("LONGTERM", getLONGTERM())
                .append("statusCd", getStatusCd())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

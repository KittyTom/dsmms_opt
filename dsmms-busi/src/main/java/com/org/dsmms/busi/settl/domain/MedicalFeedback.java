package com.org.dsmms.busi.settl.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.annotation.Excels;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import javax.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 医保反馈数据信息对象 medical_feedback
 *
 * @author Captain
 * @date 2022-12-25
 */
@ApiModel("医保反馈数据信息对象")
public class MedicalFeedback extends BaseEntity {
    /**
     * 记录主键
     */
    private Long medicalFeedbackId;

    /**
     * 结算流水号
     */
    @Excel(name = "*结算流水号")
    @ApiModelProperty("结算流水号")
    private String billNo;

    /**
     * 结算日期
     */
    @Excel(name = "*结算日期")
    @ApiModelProperty("结算日期")
    private Date billDate;

    private String billMouthStr;

    private String billYearStr;
    /**
     * 病案号
     */
    @ApiModelProperty("病案号")
    @Excel(name = "*病案号")
    private String medicalRecordId;
    @ApiModelProperty("清单号")
    private String medicalHomepageId;

    /**
     * 姓名
     */
    @ApiModelProperty("*姓名")
    @Excel(name = "*姓名")
    private String patientName;

    /**
     * 内部病案号，为了防止和导入数据区分
     */
    @ApiModelProperty("内部病案号，为了防止和导入数据区分")
    private String medicalRecordInnerId;

    /**
     * 出院科室
     */
    @ApiModelProperty("出院科室")
    private String deptCode;

    /**
     * 出院科室名称
     */
    @Excel(name = "*出院科室")
    @ApiModelProperty("出院科室名称")
    private String deptName;

    /**
     * 出院时间
     */
    @ApiModelProperty("出院时间")
    private Date dischargeDate;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    private String admissionNo;

    /**
     * 医保类型
     */

    @ApiModelProperty("医保类型")
    private String insuranceType;

    /**
     * 医保类型名称
     */
    @Excel(name = "*医保类型")
    @ApiModelProperty(" 医保类型名称")
    private String insuranceTypeName;

    /**
     * 医保统筹病种类型
     */

    @ApiModelProperty("医保统筹病种类型")
    private String medicalPlanDiagType;

    /**
     * 医保统筹病种类型名称
     */
    @Excel(name = "医保统筹病种类型")
    @ApiModelProperty("医保统筹病种类型名称")
    private String medicalPlanDiagName;

    /**
     * 医保统筹入组结算类型
     */
    @ApiModelProperty("医保统筹入组结算类型")
    private String medicalPlanGroupSettType;

    /**
     * 医保统筹入组结算类型名称
     */
    @Excel(name = "医保统筹入组结算类型")
    @ApiModelProperty("医保统筹入组结算类型名称")
    private String medicalPlanGroupSettName;

    /**
     * 医保统筹入组编码
     */
    @Excel(name = "*医保统筹入组编码")
    @ApiModelProperty("医保统筹入组编码")
    private String medicalPlanGroupCode;

    /**
     * 医保统筹入组名称
     */
    @Excel(name = "*医保统筹入组名称")
    @ApiModelProperty("医保统筹入组名称")
    private String medicalPlanGroupName;

    /**
     * 医保统筹医疗总费用
     */
    @Excel(name = "医保统筹医疗总费用")
    @ApiModelProperty("医保统筹医疗总费用")
    private BigDecimal medicalPlanTotalAmount;

    /**
     * 医保统筹医疗总费用（字符）
     */
    @ApiModelProperty("医保统筹医疗总费用（字符）")
    private String medicalPlanTotal;

    /**
     * 医保统筹标准RW
     */
    @Excel(name = "医保统筹标准RW")
    @ApiModelProperty("医保统筹标准RW")
    private String medicalPlanLevel;

    /**
     * 医保统筹结算RW
     */
    @Excel(name = "*医保统筹结算RW")
    @ApiModelProperty("医保统筹结算RW")
    private String medicalPlanSettRw;

    /**
     * 医保统筹支付点值（费率）
     */
    @Excel(name = "医保统筹支付点值（费率）")
    @ApiModelProperty("医保统筹支付点值（费率）")
    private String medicalPlanPayRatio;

    /**
     * 医保统筹支付标准
     */
    @Excel(name = "*医保统筹支付标准")
    @ApiModelProperty("医保统筹支付标准")
    private BigDecimal medicalPlanLevelAmount;

    /**
     * 医保统筹应付金额
     */
    @Excel(name = "*医保统筹应付金额（元）")
    @ApiModelProperty("医保统筹应付金额")
    private BigDecimal medicalPlanShouldAmount;

    /**
     * 原统筹支付金额
     */
    @Excel(name = "原统筹支付金额（元）")
    @ApiModelProperty("原统筹支付金额")
    private BigDecimal originalPlanPayAmount;

    /**
     * 个人自付
     */
    @Excel(name = "个人自付（元）")
    @ApiModelProperty("个人自付")
    private BigDecimal personalPayAmount;

    /**
     * 主诊断编码
     */
    @Excel(name = "主诊断编码")
    @ApiModelProperty("主诊断编码")
    private String mainDiagCode;

    /**
     * 主诊断名称
     */
    @Excel(name = "主诊断名称")
    @ApiModelProperty("主诊断名称")
    private String mainDiagName;

    /**
     * 次要诊断编码
     */
    @Excel(name = "次要诊断编码")
    @ApiModelProperty("次要诊断编码")
    private String subDiagCodeSt;

    /**
     * 次要诊断名称
     */
    @Excel(name = "次要诊断名称")
    @ApiModelProperty("次要诊断名称")
    private String subDiagNameSt;

    /**
     * 次要诊断编码2
     */
    @ApiModelProperty("次要诊断编码2")
    private String subDiagCodeNd;

    /**
     * 次要诊断名称2
     */
    @ApiModelProperty("次要诊断名称2")
    private String subDiagNameNd;

    /**
     * 主要手术及操作编码
     */
    @Excel(name = "主要手术及操作编码")
    @ApiModelProperty("主要手术及操作编码")
    private String mainOperCode;

    /**
     * 主要手术及操作名称
     */
    @Excel(name = "主要手术及操作名称")
    @ApiModelProperty("主要手术及操作名称")
    private String mainOperName;

    /**
     * 次要手术及操作编码
     */
    @ApiModelProperty("次要手术及操作编码")
    private String subOperCodeSt;

    /**
     * 次要手术及操作名称
     */
    @ApiModelProperty("次要手术及操作名称")
    private String subOperNameSt;
    //DIP统筹基金收入
    @ApiModelProperty("DIP统筹基金收入")
    private BigDecimal dipPlanAsWholeAmount;
    //统筹基金收入变化
    @ApiModelProperty("统筹基金收入变化")
    private BigDecimal poolOfIncomeChange;
    /**
     * 备份字段编码
     */
    @ApiModelProperty("")
    private String backCode;

    /**
     * 备份字段名称
     */
    @ApiModelProperty("")
    private String backName;

    /**
     * 备份字段编码1
     */
    @ApiModelProperty("")
    private String backCodeSt;

    /**
     * 备份字段名称1
     */
    @ApiModelProperty("")
    private String backNameSt;

    /**
     * 备份字段编码2
     */
    @ApiModelProperty("")
    private String backCodeNd;

    /**
     * 备份字段名称2
     */
    @ApiModelProperty("")
    private String backNameNd;
    //医生姓名
    private String doctorName;
    //费用比
    @ApiModelProperty(name = "费用比")
    private double feeRatio;

    public Long getMedicalFeedbackId() {
        return medicalFeedbackId;
    }

    public void setMedicalFeedbackId(Long medicalFeedbackId) {
        this.medicalFeedbackId = medicalFeedbackId;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public String getBillMouthStr() {
        return billMouthStr;
    }

    public void setBillMouthStr(String billMouthStr) {
        this.billMouthStr = billMouthStr;
    }

    public String getBillYearStr() {
        return billYearStr;
    }

    public void setBillYearStr(String billYearStr) {
        this.billYearStr = billYearStr;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMedicalHomepageId() {
        return medicalHomepageId;
    }

    public void setMedicalHomepageId(String medicalHomepageId) {
        this.medicalHomepageId = medicalHomepageId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getMedicalRecordInnerId() {
        return medicalRecordInnerId;
    }

    public void setMedicalRecordInnerId(String medicalRecordInnerId) {
        this.medicalRecordInnerId = medicalRecordInnerId;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public String getInsuranceTypeName() {
        return insuranceTypeName;
    }

    public void setInsuranceTypeName(String insuranceTypeName) {
        this.insuranceTypeName = insuranceTypeName;
    }

    public String getMedicalPlanDiagType() {
        return medicalPlanDiagType;
    }

    public void setMedicalPlanDiagType(String medicalPlanDiagType) {
        this.medicalPlanDiagType = medicalPlanDiagType;
    }

    public String getMedicalPlanDiagName() {
        return medicalPlanDiagName;
    }

    public void setMedicalPlanDiagName(String medicalPlanDiagName) {
        this.medicalPlanDiagName = medicalPlanDiagName;
    }

    public String getMedicalPlanGroupSettType() {
        return medicalPlanGroupSettType;
    }

    public void setMedicalPlanGroupSettType(String medicalPlanGroupSettType) {
        this.medicalPlanGroupSettType = medicalPlanGroupSettType;
    }

    public String getMedicalPlanGroupSettName() {
        return medicalPlanGroupSettName;
    }

    public void setMedicalPlanGroupSettName(String medicalPlanGroupSettName) {
        this.medicalPlanGroupSettName = medicalPlanGroupSettName;
    }

    public String getMedicalPlanGroupCode() {
        return medicalPlanGroupCode;
    }

    public void setMedicalPlanGroupCode(String medicalPlanGroupCode) {
        this.medicalPlanGroupCode = medicalPlanGroupCode;
    }

    public String getMedicalPlanGroupName() {
        return medicalPlanGroupName;
    }

    public void setMedicalPlanGroupName(String medicalPlanGroupName) {
        this.medicalPlanGroupName = medicalPlanGroupName;
    }

    public BigDecimal getMedicalPlanTotalAmount() {
        return medicalPlanTotalAmount;
    }

    public void setMedicalPlanTotalAmount(BigDecimal medicalPlanTotalAmount) {
        this.medicalPlanTotalAmount = medicalPlanTotalAmount;
    }

    public String getMedicalPlanTotal() {
        return medicalPlanTotal;
    }

    public void setMedicalPlanTotal(String medicalPlanTotal) {
        this.medicalPlanTotal = medicalPlanTotal;
    }

    public String getMedicalPlanLevel() {
        return medicalPlanLevel;
    }

    public void setMedicalPlanLevel(String medicalPlanLevel) {
        this.medicalPlanLevel = medicalPlanLevel;
    }

    public String getMedicalPlanSettRw() {
        return medicalPlanSettRw;
    }

    public void setMedicalPlanSettRw(String medicalPlanSettRw) {
        this.medicalPlanSettRw = medicalPlanSettRw;
    }

    public String getMedicalPlanPayRatio() {
        return medicalPlanPayRatio;
    }

    public void setMedicalPlanPayRatio(String medicalPlanPayRatio) {
        this.medicalPlanPayRatio = medicalPlanPayRatio;
    }

    public BigDecimal getMedicalPlanLevelAmount() {
        return medicalPlanLevelAmount;
    }

    public void setMedicalPlanLevelAmount(BigDecimal medicalPlanLevelAmount) {
        this.medicalPlanLevelAmount = medicalPlanLevelAmount;
    }

    public BigDecimal getMedicalPlanShouldAmount() {
        return medicalPlanShouldAmount;
    }

    public void setMedicalPlanShouldAmount(BigDecimal medicalPlanShouldAmount) {
        this.medicalPlanShouldAmount = medicalPlanShouldAmount;
    }

    public BigDecimal getOriginalPlanPayAmount() {
        return originalPlanPayAmount;
    }

    public void setOriginalPlanPayAmount(BigDecimal originalPlanPayAmount) {
        this.originalPlanPayAmount = originalPlanPayAmount;
    }

    public BigDecimal getPersonalPayAmount() {
        return personalPayAmount;
    }

    public void setPersonalPayAmount(BigDecimal personalPayAmount) {
        this.personalPayAmount = personalPayAmount;
    }

    public String getMainDiagCode() {
        return mainDiagCode;
    }

    public void setMainDiagCode(String mainDiagCode) {
        this.mainDiagCode = mainDiagCode;
    }

    public String getMainDiagName() {
        return mainDiagName;
    }

    public void setMainDiagName(String mainDiagName) {
        this.mainDiagName = mainDiagName;
    }

    public String getSubDiagCodeSt() {
        return subDiagCodeSt;
    }

    public void setSubDiagCodeSt(String subDiagCodeSt) {
        this.subDiagCodeSt = subDiagCodeSt;
    }

    public String getSubDiagNameSt() {
        return subDiagNameSt;
    }

    public void setSubDiagNameSt(String subDiagNameSt) {
        this.subDiagNameSt = subDiagNameSt;
    }

    public String getSubDiagCodeNd() {
        return subDiagCodeNd;
    }

    public void setSubDiagCodeNd(String subDiagCodeNd) {
        this.subDiagCodeNd = subDiagCodeNd;
    }

    public String getSubDiagNameNd() {
        return subDiagNameNd;
    }

    public void setSubDiagNameNd(String subDiagNameNd) {
        this.subDiagNameNd = subDiagNameNd;
    }

    public String getMainOperCode() {
        return mainOperCode;
    }

    public void setMainOperCode(String mainOperCode) {
        this.mainOperCode = mainOperCode;
    }

    public String getMainOperName() {
        return mainOperName;
    }

    public void setMainOperName(String mainOperName) {
        this.mainOperName = mainOperName;
    }

    public Date getDischargeDate() {
        return dischargeDate;
    }

    public void setDischargeDate(Date dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public String getSubOperCodeSt() {
        return subOperCodeSt;
    }

    public void setSubOperCodeSt(String subOperCodeSt) {
        this.subOperCodeSt = subOperCodeSt;
    }

    public String getSubOperNameSt() {
        return subOperNameSt;
    }

    public void setSubOperNameSt(String subOperNameSt) {
        this.subOperNameSt = subOperNameSt;
    }

    public BigDecimal getDipPlanAsWholeAmount() {
        return dipPlanAsWholeAmount;
    }

    public void setDipPlanAsWholeAmount(BigDecimal dipPlanAsWholeAmount) {
        this.dipPlanAsWholeAmount = dipPlanAsWholeAmount;
    }

    public BigDecimal getPoolOfIncomeChange() {
        return poolOfIncomeChange;
    }

    public void setPoolOfIncomeChange(BigDecimal poolOfIncomeChange) {
        this.poolOfIncomeChange = poolOfIncomeChange;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }

    public String getBackName() {
        return backName;
    }

    public void setBackName(String backName) {
        this.backName = backName;
    }

    public String getBackCodeSt() {
        return backCodeSt;
    }

    public void setBackCodeSt(String backCodeSt) {
        this.backCodeSt = backCodeSt;
    }

    public String getBackNameSt() {
        return backNameSt;
    }

    public void setBackNameSt(String backNameSt) {
        this.backNameSt = backNameSt;
    }

    public String getBackCodeNd() {
        return backCodeNd;
    }

    public void setBackCodeNd(String backCodeNd) {
        this.backCodeNd = backCodeNd;
    }

    public String getBackNameNd() {
        return backNameNd;
    }

    public void setBackNameNd(String backNameNd) {
        this.backNameNd = backNameNd;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public double getFeeRatio() {
        return feeRatio;
    }

    public void setFeeRatio(double feeRatio) {
        this.feeRatio = feeRatio;
    }

    @Override
    public String toString() {
        return "MedicalFeedback{" +
                "medicalFeedbackId=" + medicalFeedbackId +
                ", billNo='" + billNo + '\'' +
                ", billDate=" + billDate +
                ", billMouthStr='" + billMouthStr + '\'' +
                ", billYearStr='" + billYearStr + '\'' +
                ", medicalRecordId='" + medicalRecordId + '\'' +
                ", medicalHomepageId='" + medicalHomepageId + '\'' +
                ", patientName='" + patientName + '\'' +
                ", medicalRecordInnerId='" + medicalRecordInnerId + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", deptName='" + deptName + '\'' +
                ", dischargeDate=" + dischargeDate +
                ", admissionNo='" + admissionNo + '\'' +
                ", insuranceType='" + insuranceType + '\'' +
                ", insuranceTypeName='" + insuranceTypeName + '\'' +
                ", medicalPlanDiagType='" + medicalPlanDiagType + '\'' +
                ", medicalPlanDiagName='" + medicalPlanDiagName + '\'' +
                ", medicalPlanGroupSettType='" + medicalPlanGroupSettType + '\'' +
                ", medicalPlanGroupSettName='" + medicalPlanGroupSettName + '\'' +
                ", medicalPlanGroupCode='" + medicalPlanGroupCode + '\'' +
                ", medicalPlanGroupName='" + medicalPlanGroupName + '\'' +
                ", medicalPlanTotalAmount=" + medicalPlanTotalAmount +
                ", medicalPlanTotal='" + medicalPlanTotal + '\'' +
                ", medicalPlanLevel='" + medicalPlanLevel + '\'' +
                ", medicalPlanSettRw='" + medicalPlanSettRw + '\'' +
                ", medicalPlanPayRatio='" + medicalPlanPayRatio + '\'' +
                ", medicalPlanLevelAmount=" + medicalPlanLevelAmount +
                ", medicalPlanShouldAmount=" + medicalPlanShouldAmount +
                ", originalPlanPayAmount=" + originalPlanPayAmount +
                ", personalPayAmount=" + personalPayAmount +
                ", mainDiagCode='" + mainDiagCode + '\'' +
                ", mainDiagName='" + mainDiagName + '\'' +
                ", subDiagCodeSt='" + subDiagCodeSt + '\'' +
                ", subDiagNameSt='" + subDiagNameSt + '\'' +
                ", subDiagCodeNd='" + subDiagCodeNd + '\'' +
                ", subDiagNameNd='" + subDiagNameNd + '\'' +
                ", mainOperCode='" + mainOperCode + '\'' +
                ", mainOperName='" + mainOperName + '\'' +
                ", subOperCodeSt='" + subOperCodeSt + '\'' +
                ", subOperNameSt='" + subOperNameSt + '\'' +
                ", dipPlanAsWholeAmount=" + dipPlanAsWholeAmount +
                ", poolOfIncomeChange=" + poolOfIncomeChange +
                ", backCode='" + backCode + '\'' +
                ", backName='" + backName + '\'' +
                ", backCodeSt='" + backCodeSt + '\'' +
                ", backNameSt='" + backNameSt + '\'' +
                ", backCodeNd='" + backCodeNd + '\'' +
                ", backNameNd='" + backNameNd + '\'' +
                ", doctorName='" + doctorName + '\'' +
                ", feeRatio=" + feeRatio +
                '}';
    }
}

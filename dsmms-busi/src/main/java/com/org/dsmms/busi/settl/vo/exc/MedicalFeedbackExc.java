package com.org.dsmms.busi.settl.vo.exc;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 医保反馈数据信息对象 medical_feedback
 *
 * @author Captain
 * @date 2022-12-25
 */
@ApiModel("医保反馈数据信息对象")
public class MedicalFeedbackExc{
    /**
     * 记录主键
     */
    private Long medicalFeedbackId;

    /**
     * 结算流水号
     */
    @ApiModelProperty(" 结算流水号")
    private String billNo;

    /**
     * 结算日期
     */
    @ApiModelProperty("结算日期")
    private Date billDate;

    private String billMouthStr;
    private String billYearStr;
    /**
     * 病案号
     */
    @ApiModelProperty("病案号")
    private String medicalRecordId;

    /**
     * 姓名
     */
    @ApiModelProperty("姓名")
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
    @ApiModelProperty("出院科室名称")
    private String deptName;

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
    @ApiModelProperty("医保统筹入组结算类型名称")
    private String medicalPlanGroupSettName;

    /**
     * 医保统筹入组编码
     */
    @ApiModelProperty("医保统筹入组编码")
    private String medicalPlanGroupCode;

    /**
     * 医保统筹入组名称
     */
    @ApiModelProperty("医保统筹入组名称")
    private String medicalPlanGroupName;

    /**
     * 医保统筹医疗总费用
     */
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
    @ApiModelProperty("医保统筹标准RW")
    private String medicalPlanLevel;

    /**
     * 医保统筹结算RW
     */
    @ApiModelProperty("医保统筹结算RW")
    private String medicalPlanSettRw;

    /**
     * 医保统筹支付点值（费率）
     */
    @ApiModelProperty("医保统筹支付点值（费率）")
    private String medicalPlanPayRatio;

    /**
     * 医保统筹支付标准
     */
    @ApiModelProperty("医保统筹支付标准")
    private BigDecimal medicalPlanLevelAmount;

    /**
     * 医保统筹应付金额
     */
    @ApiModelProperty("医保统筹应付金额")
    private BigDecimal medicalPlanShouldAmount;

    /**
     * 原统筹支付金额
     */
    @ApiModelProperty("原统筹支付金额")
    private BigDecimal originalPlanPayAmount;

    /**
     * 个人自付
     */
    @ApiModelProperty("个人自付")
    private BigDecimal personalPayAmount;

    /**
     * 主诊断编码
     */
    @ApiModelProperty("主诊断编码")
    private String mainDiagCode;

    /**
     * 主诊断名称
     */
    @ApiModelProperty("主诊断名称")
    private String mainDiagName;

    /**
     * 次要诊断编码
     */
    @ApiModelProperty("次要诊断编码")
    private String subDiagCodeSt;

    /**
     * 次要诊断名称
     */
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
    @ApiModelProperty("主要手术及操作编码")
    private String mainOperCode;

    /**
     * 主要手术及操作名称
     */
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

    public void setMedicalFeedbackId(Long medicalFeedbackId) {
        this.medicalFeedbackId = medicalFeedbackId;
    }

    public Long getMedicalFeedbackId() {
        return medicalFeedbackId;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setMedicalRecordInnerId(String medicalRecordInnerId) {
        this.medicalRecordInnerId = medicalRecordInnerId;
    }

    public String getMedicalRecordInnerId() {
        return medicalRecordInnerId;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceTypeName(String insuranceTypeName) {
        this.insuranceTypeName = insuranceTypeName;
    }

    public String getInsuranceTypeName() {
        return insuranceTypeName;
    }

    public void setMedicalPlanDiagType(String medicalPlanDiagType) {
        this.medicalPlanDiagType = medicalPlanDiagType;
    }

    public String getMedicalPlanDiagType() {
        return medicalPlanDiagType;
    }

    public void setMedicalPlanDiagName(String medicalPlanDiagName) {
        this.medicalPlanDiagName = medicalPlanDiagName;
    }

    public String getMedicalPlanDiagName() {
        return medicalPlanDiagName;
    }

    public void setMedicalPlanGroupSettType(String medicalPlanGroupSettType) {
        this.medicalPlanGroupSettType = medicalPlanGroupSettType;
    }

    public String getMedicalPlanGroupSettType() {
        return medicalPlanGroupSettType;
    }

    public void setMedicalPlanGroupSettName(String medicalPlanGroupSettName) {
        this.medicalPlanGroupSettName = medicalPlanGroupSettName;
    }

    public String getMedicalPlanGroupSettName() {
        return medicalPlanGroupSettName;
    }

    public void setMedicalPlanGroupCode(String medicalPlanGroupCode) {
        this.medicalPlanGroupCode = medicalPlanGroupCode;
    }

    public String getMedicalPlanGroupCode() {
        return medicalPlanGroupCode;
    }

    public void setMedicalPlanGroupName(String medicalPlanGroupName) {
        this.medicalPlanGroupName = medicalPlanGroupName;
    }

    public String getMedicalPlanGroupName() {
        return medicalPlanGroupName;
    }

    public void setMedicalPlanTotalAmount(BigDecimal medicalPlanTotalAmount) {
        this.medicalPlanTotalAmount = medicalPlanTotalAmount;
    }

    public BigDecimal getMedicalPlanTotalAmount() {
        return medicalPlanTotalAmount;
    }

    public void setMedicalPlanTotal(String medicalPlanTotal) {
        this.medicalPlanTotal = medicalPlanTotal;
    }

    public String getMedicalPlanTotal() {
        return medicalPlanTotal;
    }

    public void setMedicalPlanLevel(String medicalPlanLevel) {
        this.medicalPlanLevel = medicalPlanLevel;
    }

    public String getMedicalPlanLevel() {
        return medicalPlanLevel;
    }

    public void setMedicalPlanSettRw(String medicalPlanSettRw) {
        this.medicalPlanSettRw = medicalPlanSettRw;
    }

    public String getMedicalPlanSettRw() {
        return medicalPlanSettRw;
    }

    public void setMedicalPlanPayRatio(String medicalPlanPayRatio) {
        this.medicalPlanPayRatio = medicalPlanPayRatio;
    }

    public String getMedicalPlanPayRatio() {
        return medicalPlanPayRatio;
    }

    public void setMedicalPlanLevelAmount(BigDecimal medicalPlanLevelAmount) {
        this.medicalPlanLevelAmount = medicalPlanLevelAmount;
    }

    public BigDecimal getMedicalPlanLevelAmount() {
        return medicalPlanLevelAmount;
    }

    public void setMedicalPlanShouldAmount(BigDecimal medicalPlanShouldAmount) {
        this.medicalPlanShouldAmount = medicalPlanShouldAmount;
    }

    public BigDecimal getMedicalPlanShouldAmount() {
        return medicalPlanShouldAmount;
    }

    public void setOriginalPlanPayAmount(BigDecimal originalPlanPayAmount) {
        this.originalPlanPayAmount = originalPlanPayAmount;
    }

    public BigDecimal getOriginalPlanPayAmount() {
        return originalPlanPayAmount;
    }

    public void setPersonalPayAmount(BigDecimal personalPayAmount) {
        this.personalPayAmount = personalPayAmount;
    }

    public BigDecimal getPersonalPayAmount() {
        return personalPayAmount;
    }

    public void setMainDiagCode(String mainDiagCode) {
        this.mainDiagCode = mainDiagCode;
    }

    public String getMainDiagCode() {
        return mainDiagCode;
    }

    public void setMainDiagName(String mainDiagName) {
        this.mainDiagName = mainDiagName;
    }

    public String getMainDiagName() {
        return mainDiagName;
    }

    public void setSubDiagCodeSt(String subDiagCodeSt) {
        this.subDiagCodeSt = subDiagCodeSt;
    }

    public String getSubDiagCodeSt() {
        return subDiagCodeSt;
    }

    public void setSubDiagNameSt(String subDiagNameSt) {
        this.subDiagNameSt = subDiagNameSt;
    }

    public String getSubDiagNameSt() {
        return subDiagNameSt;
    }

    public void setSubDiagCodeNd(String subDiagCodeNd) {
        this.subDiagCodeNd = subDiagCodeNd;
    }

    public String getSubDiagCodeNd() {
        return subDiagCodeNd;
    }

    public void setSubDiagNameNd(String subDiagNameNd) {
        this.subDiagNameNd = subDiagNameNd;
    }

    public String getSubDiagNameNd() {
        return subDiagNameNd;
    }

    public void setMainOperCode(String mainOperCode) {
        this.mainOperCode = mainOperCode;
    }

    public String getMainOperCode() {
        return mainOperCode;
    }

    public void setMainOperName(String mainOperName) {
        this.mainOperName = mainOperName;
    }

    public String getMainOperName() {
        return mainOperName;
    }

    public void setSubOperCodeSt(String subOperCodeSt) {
        this.subOperCodeSt = subOperCodeSt;
    }

    public String getSubOperCodeSt() {
        return subOperCodeSt;
    }

    public void setSubOperNameSt(String subOperNameSt) {
        this.subOperNameSt = subOperNameSt;
    }

    public String getSubOperNameSt() {
        return subOperNameSt;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackName(String backName) {
        this.backName = backName;
    }

    public String getBackName() {
        return backName;
    }

    public void setBackCodeSt(String backCodeSt) {
        this.backCodeSt = backCodeSt;
    }

    public String getBackCodeSt() {
        return backCodeSt;
    }

    public void setBackNameSt(String backNameSt) {
        this.backNameSt = backNameSt;
    }

    public String getBackNameSt() {
        return backNameSt;
    }

    public void setBackCodeNd(String backCodeNd) {
        this.backCodeNd = backCodeNd;
    }

    public String getBackCodeNd() {
        return backCodeNd;
    }

    public void setBackNameNd(String backNameNd) {
        this.backNameNd = backNameNd;
    }

    public String getBackNameNd() {
        return backNameNd;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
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

    public double getFeeRatio() {
        return feeRatio;
    }

    public void setFeeRatio(double feeRatio) {
        this.feeRatio = feeRatio;
    }

    @Override
    public String toString() {
        return "MedicalFeedbackExc{" +
                "medicalFeedbackId=" + medicalFeedbackId +
                ", billNo='" + billNo + '\'' +
                ", billDate=" + billDate +
                ", billMouthStr='" + billMouthStr + '\'' +
                ", billYearStr='" + billYearStr + '\'' +
                ", medicalRecordId='" + medicalRecordId + '\'' +
                ", patientName='" + patientName + '\'' +
                ", medicalRecordInnerId='" + medicalRecordInnerId + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", deptName='" + deptName + '\'' +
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

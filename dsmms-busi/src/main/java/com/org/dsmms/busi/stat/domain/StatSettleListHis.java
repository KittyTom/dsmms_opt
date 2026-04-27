package com.org.dsmms.busi.stat.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 报统计结算清单数据对象 stat_settle_list_his
 *
 * @author Captain
 * @date 2022-12-29
 */
public class StatSettleListHis extends BaseEntity {
    /**
     * 记录主键
     */
    private Long statSettleListHisId;

    /**
     * 记录主键
     */
    private Long statSettleListId;

    /**
     * 记录病案首页加结算主单信息表主键
     */
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    private String admissionNo;

    /**
     * 医保类型
     */
    private String insuranceType;

    /**
     * 出入院状态
     */
    private String isDischarge;

    /**
     * 参保人编码
     */
    private String patientId;

    /**
     * 姓名
     */
    private String patientName;

    /**
     * 性别
     */
    private String patientGender;

    /**
     * 入院科室编码
     */
    private String imdeptCode;

    /**
     * 转科科室编码
     */
    private String transferdeptCode;

    /**
     * 出院科室编码
     */
    private String deptCode;

    /**
     * 主诊组编码
     */
    private String doctorGroupCode;

    /**
     * 责任医生编码
     */
    private String doctorCode;

    /**
     * 责任医生名称
     */
    private String doctorName;

    /**
     * 住院时长
     */
    private String hospitalTime;

    /**
     * 入院诊断编码
     */
    private String admissionDiseaseId;

    /**
     * 入院时间
     */
    private Date admissionDate;

    /**
     * 结算日期
     */
    private Date billDate;

    /**
     * 单据号
     */
    private String billNo;

    /**
     * 交易流水号
     */
    private String tradeNo;

    /**
     * 总费用
     */
    private BigDecimal totalAmount;

    /**
     * 原统筹支付费用
     */
    private BigDecimal planTotalAmount;

    /**
     * 统筹基金收入
     */
    private BigDecimal planFundAmount;

    /**
     * 大病保险
     */
    private BigDecimal planStrickenFund;

    /**
     * 医疗救助
     */
    private BigDecimal planRescueFund;

    /**
     * 公务员医疗补助
     */
    private BigDecimal planFunctionaryFund;

    /**
     * 大额补充
     */
    private BigDecimal planLargeFund;

    /**
     * 企业补充
     */
    private BigDecimal planCorpFund;

    /**
     * 商业保险
     */
    private BigDecimal planBizFund;

    /**
     * 居民大病保险
     */
    private BigDecimal planCivilStrickenFund;

    /**
     * 职工大额补助
     */
    private BigDecimal planStaffLargeFund;

    /**
     * DIP统筹基金收入
     */
    private BigDecimal dipPlanFundAmount;

    /**
     * DRG统筹基金收入
     */
    private BigDecimal drgPlanFundAmount;

    /**
     * 个人自付
     */
    private BigDecimal selfPayAmount;

    /**
     * 个人自费
     */
    private BigDecimal selfCostAmount;

    /**
     * 个人账户支付
     */
    private BigDecimal selfPayAcct;

    /**
     * 个人现金支付
     */
    private BigDecimal selfPayCash;

    /**
     * 备份金额
     */
    private BigDecimal backAmount;

    /**
     * 备份金额1
     */
    private BigDecimal backAmountSt;

    /**
     * 备份金额2
     */
    private BigDecimal backAmountNd;

    /**
     * 备份金额3
     */
    private BigDecimal backAmountRd;

    /**
     * 备份字段
     */
    private String backCode;

    /**
     * 备份字段1
     */
    private String backCodeSt;

    /**
     * 备份字段2
     */
    private String backCodeNd;

    /**
     * 备份字段3
     */
    private String backCodeRd;

    /**
     * 备份字段4
     */
    private String backCodeTh;

    /**
     * 备份字段5
     */
    private String backCodeFth;

    /**
     * 备份字段6
     */
    private String backCodeSth;

    /**
     * 备份字段
     */
    private String backCond;

    /**
     * 备份字段1
     */
    private String backCondSt;

    /**
     * 备份字段2
     */
    private String backCondNd;

    /**
     * 备份字段3
     */
    private String backCondRd;

    /**
     * 备份字段4
     */
    private String backCondTh;

    /**
     * 备份时间字段
     */
    private Date backDate;

    /**
     * 备份时间字段1
     */
    private Date backDateSt;

    /**
     * 备份时间字段2
     */
    private Date backDateNd;

    /**
     * 备份时间字段3
     */
    private Date backDateRd;

    /**
     * 备份时间字段4
     */
    private Date backDateTh;

    /**
     * 备份时间字段5
     */
    private Date backDateFth;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setStatSettleListHisId(Long statSettleListHisId) {
        this.statSettleListHisId = statSettleListHisId;
    }

    public Long getStatSettleListHisId() {
        return statSettleListHisId;
    }

    public void setStatSettleListId(Long statSettleListId) {
        this.statSettleListId = statSettleListId;
    }

    public Long getStatSettleListId() {
        return statSettleListId;
    }

    public void setMedicalHomePageId(Long medicalHomePageId) {
        this.medicalHomePageId = medicalHomePageId;
    }

    public Long getMedicalHomePageId() {
        return medicalHomePageId;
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

    public void setIsDischarge(String isDischarge) {
        this.isDischarge = isDischarge;
    }

    public String getIsDischarge() {
        return isDischarge;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getPatientGender() {
        return patientGender;
    }

    public void setImdeptCode(String imdeptCode) {
        this.imdeptCode = imdeptCode;
    }

    public String getImdeptCode() {
        return imdeptCode;
    }

    public void setTransferdeptCode(String transferdeptCode) {
        this.transferdeptCode = transferdeptCode;
    }

    public String getTransferdeptCode() {
        return transferdeptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDoctorGroupCode(String doctorGroupCode) {
        this.doctorGroupCode = doctorGroupCode;
    }

    public String getDoctorGroupCode() {
        return doctorGroupCode;
    }

    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }

    public String getDoctorCode() {
        return doctorCode;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setHospitalTime(String hospitalTime) {
        this.hospitalTime = hospitalTime;
    }

    public String getHospitalTime() {
        return hospitalTime;
    }

    public void setAdmissionDiseaseId(String admissionDiseaseId) {
        this.admissionDiseaseId = admissionDiseaseId;
    }

    public String getAdmissionDiseaseId() {
        return admissionDiseaseId;
    }

    public void setAdmissionDate(Date admissionDate) {
        this.admissionDate = admissionDate;
    }

    public Date getAdmissionDate() {
        return admissionDate;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setBillNo(String billNo) {
        this.billNo = billNo;
    }

    public String getBillNo() {
        return billNo;
    }

    public void setTradeNo(String tradeNo) {
        this.tradeNo = tradeNo;
    }

    public String getTradeNo() {
        return tradeNo;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setPlanTotalAmount(BigDecimal planTotalAmount) {
        this.planTotalAmount = planTotalAmount;
    }

    public BigDecimal getPlanTotalAmount() {
        return planTotalAmount;
    }

    public void setPlanFundAmount(BigDecimal planFundAmount) {
        this.planFundAmount = planFundAmount;
    }

    public BigDecimal getPlanFundAmount() {
        return planFundAmount;
    }

    public void setPlanStrickenFund(BigDecimal planStrickenFund) {
        this.planStrickenFund = planStrickenFund;
    }

    public BigDecimal getPlanStrickenFund() {
        return planStrickenFund;
    }

    public void setPlanRescueFund(BigDecimal planRescueFund) {
        this.planRescueFund = planRescueFund;
    }

    public BigDecimal getPlanRescueFund() {
        return planRescueFund;
    }

    public void setPlanFunctionaryFund(BigDecimal planFunctionaryFund) {
        this.planFunctionaryFund = planFunctionaryFund;
    }

    public BigDecimal getPlanFunctionaryFund() {
        return planFunctionaryFund;
    }

    public void setPlanLargeFund(BigDecimal planLargeFund) {
        this.planLargeFund = planLargeFund;
    }

    public BigDecimal getPlanLargeFund() {
        return planLargeFund;
    }

    public void setPlanCorpFund(BigDecimal planCorpFund) {
        this.planCorpFund = planCorpFund;
    }

    public BigDecimal getPlanCorpFund() {
        return planCorpFund;
    }

    public void setPlanBizFund(BigDecimal planBizFund) {
        this.planBizFund = planBizFund;
    }

    public BigDecimal getPlanBizFund() {
        return planBizFund;
    }

    public void setPlanCivilStrickenFund(BigDecimal planCivilStrickenFund) {
        this.planCivilStrickenFund = planCivilStrickenFund;
    }

    public BigDecimal getPlanCivilStrickenFund() {
        return planCivilStrickenFund;
    }

    public void setPlanStaffLargeFund(BigDecimal planStaffLargeFund) {
        this.planStaffLargeFund = planStaffLargeFund;
    }

    public BigDecimal getPlanStaffLargeFund() {
        return planStaffLargeFund;
    }

    public void setDipPlanFundAmount(BigDecimal dipPlanFundAmount) {
        this.dipPlanFundAmount = dipPlanFundAmount;
    }

    public BigDecimal getDipPlanFundAmount() {
        return dipPlanFundAmount;
    }

    public void setDrgPlanFundAmount(BigDecimal drgPlanFundAmount) {
        this.drgPlanFundAmount = drgPlanFundAmount;
    }

    public BigDecimal getDrgPlanFundAmount() {
        return drgPlanFundAmount;
    }

    public void setSelfPayAmount(BigDecimal selfPayAmount) {
        this.selfPayAmount = selfPayAmount;
    }

    public BigDecimal getSelfPayAmount() {
        return selfPayAmount;
    }

    public void setSelfCostAmount(BigDecimal selfCostAmount) {
        this.selfCostAmount = selfCostAmount;
    }

    public BigDecimal getSelfCostAmount() {
        return selfCostAmount;
    }

    public void setSelfPayAcct(BigDecimal selfPayAcct) {
        this.selfPayAcct = selfPayAcct;
    }

    public BigDecimal getSelfPayAcct() {
        return selfPayAcct;
    }

    public void setSelfPayCash(BigDecimal selfPayCash) {
        this.selfPayCash = selfPayCash;
    }

    public BigDecimal getSelfPayCash() {
        return selfPayCash;
    }

    public void setBackAmount(BigDecimal backAmount) {
        this.backAmount = backAmount;
    }

    public BigDecimal getBackAmount() {
        return backAmount;
    }

    public void setBackAmountSt(BigDecimal backAmountSt) {
        this.backAmountSt = backAmountSt;
    }

    public BigDecimal getBackAmountSt() {
        return backAmountSt;
    }

    public void setBackAmountNd(BigDecimal backAmountNd) {
        this.backAmountNd = backAmountNd;
    }

    public BigDecimal getBackAmountNd() {
        return backAmountNd;
    }

    public void setBackAmountRd(BigDecimal backAmountRd) {
        this.backAmountRd = backAmountRd;
    }

    public BigDecimal getBackAmountRd() {
        return backAmountRd;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackCodeSt(String backCodeSt) {
        this.backCodeSt = backCodeSt;
    }

    public String getBackCodeSt() {
        return backCodeSt;
    }

    public void setBackCodeNd(String backCodeNd) {
        this.backCodeNd = backCodeNd;
    }

    public String getBackCodeNd() {
        return backCodeNd;
    }

    public void setBackCodeRd(String backCodeRd) {
        this.backCodeRd = backCodeRd;
    }

    public String getBackCodeRd() {
        return backCodeRd;
    }

    public void setBackCodeTh(String backCodeTh) {
        this.backCodeTh = backCodeTh;
    }

    public String getBackCodeTh() {
        return backCodeTh;
    }

    public void setBackCodeFth(String backCodeFth) {
        this.backCodeFth = backCodeFth;
    }

    public String getBackCodeFth() {
        return backCodeFth;
    }

    public void setBackCodeSth(String backCodeSth) {
        this.backCodeSth = backCodeSth;
    }

    public String getBackCodeSth() {
        return backCodeSth;
    }

    public void setBackCond(String backCond) {
        this.backCond = backCond;
    }

    public String getBackCond() {
        return backCond;
    }

    public void setBackCondSt(String backCondSt) {
        this.backCondSt = backCondSt;
    }

    public String getBackCondSt() {
        return backCondSt;
    }

    public void setBackCondNd(String backCondNd) {
        this.backCondNd = backCondNd;
    }

    public String getBackCondNd() {
        return backCondNd;
    }

    public void setBackCondRd(String backCondRd) {
        this.backCondRd = backCondRd;
    }

    public String getBackCondRd() {
        return backCondRd;
    }

    public void setBackCondTh(String backCondTh) {
        this.backCondTh = backCondTh;
    }

    public String getBackCondTh() {
        return backCondTh;
    }

    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    public Date getBackDate() {
        return backDate;
    }

    public void setBackDateSt(Date backDateSt) {
        this.backDateSt = backDateSt;
    }

    public Date getBackDateSt() {
        return backDateSt;
    }

    public void setBackDateNd(Date backDateNd) {
        this.backDateNd = backDateNd;
    }

    public Date getBackDateNd() {
        return backDateNd;
    }

    public void setBackDateRd(Date backDateRd) {
        this.backDateRd = backDateRd;
    }

    public Date getBackDateRd() {
        return backDateRd;
    }

    public void setBackDateTh(Date backDateTh) {
        this.backDateTh = backDateTh;
    }

    public Date getBackDateTh() {
        return backDateTh;
    }

    public void setBackDateFth(Date backDateFth) {
        this.backDateFth = backDateFth;
    }

    public Date getBackDateFth() {
        return backDateFth;
    }

    public void setDumpDate(Date dumpDate) {
        this.dumpDate = dumpDate;
    }

    public Date getDumpDate() {
        return dumpDate;
    }

    public void setDumpStaff(String dumpStaff) {
        this.dumpStaff = dumpStaff;
    }

    public String getDumpStaff() {
        return dumpStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("statSettleListHisId" , getStatSettleListHisId())
                .append("statSettleListId" , getStatSettleListId())
                .append("medicalHomePageId" , getMedicalHomePageId())
                .append("admissionNo" , getAdmissionNo())
                .append("insuranceType" , getInsuranceType())
                .append("isDischarge" , getIsDischarge())
                .append("patientId" , getPatientId())
                .append("patientName" , getPatientName())
                .append("patientGender" , getPatientGender())
                .append("imdeptCode" , getImdeptCode())
                .append("transferdeptCode" , getTransferdeptCode())
                .append("deptCode" , getDeptCode())
                .append("doctorGroupCode" , getDoctorGroupCode())
                .append("doctorCode" , getDoctorCode())
                .append("doctorName" , getDoctorName())
                .append("hospitalTime" , getHospitalTime())
                .append("admissionDiseaseId" , getAdmissionDiseaseId())
                .append("admissionDate" , getAdmissionDate())
                .append("billDate" , getBillDate())
                .append("billNo" , getBillNo())
                .append("tradeNo" , getTradeNo())
                .append("totalAmount" , getTotalAmount())
                .append("planTotalAmount" , getPlanTotalAmount())
                .append("planFundAmount" , getPlanFundAmount())
                .append("planStrickenFund" , getPlanStrickenFund())
                .append("planRescueFund" , getPlanRescueFund())
                .append("planFunctionaryFund" , getPlanFunctionaryFund())
                .append("planLargeFund" , getPlanLargeFund())
                .append("planCorpFund" , getPlanCorpFund())
                .append("planBizFund" , getPlanBizFund())
                .append("planCivilStrickenFund" , getPlanCivilStrickenFund())
                .append("planStaffLargeFund" , getPlanStaffLargeFund())
                .append("dipPlanFundAmount" , getDipPlanFundAmount())
                .append("drgPlanFundAmount" , getDrgPlanFundAmount())
                .append("selfPayAmount" , getSelfPayAmount())
                .append("selfCostAmount" , getSelfCostAmount())
                .append("selfPayAcct" , getSelfPayAcct())
                .append("selfPayCash" , getSelfPayCash())
                .append("backAmount" , getBackAmount())
                .append("backAmountSt" , getBackAmountSt())
                .append("backAmountNd" , getBackAmountNd())
                .append("backAmountRd" , getBackAmountRd())
                .append("backCode" , getBackCode())
                .append("backCodeSt" , getBackCodeSt())
                .append("backCodeNd" , getBackCodeNd())
                .append("backCodeRd" , getBackCodeRd())
                .append("backCodeTh" , getBackCodeTh())
                .append("backCodeFth" , getBackCodeFth())
                .append("backCodeSth" , getBackCodeSth())
                .append("backCond" , getBackCond())
                .append("backCondSt" , getBackCondSt())
                .append("backCondNd" , getBackCondNd())
                .append("backCondRd" , getBackCondRd())
                .append("backCondTh" , getBackCondTh())
                .append("backDate" , getBackDate())
                .append("backDateSt" , getBackDateSt())
                .append("backDateNd" , getBackDateNd())
                .append("backDateRd" , getBackDateRd())
                .append("backDateTh" , getBackDateTh())
                .append("backDateFth" , getBackDateFth())
                .append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff())
                .append("createDate" , getCreateDate())
                .append("updateStaff" , getUpdateStaff())
                .append("updateDate" , getUpdateDate())
                .append("dumpDate" , getDumpDate())
                .append("dumpStaff" , getDumpStaff())
                .toString();
    }
}

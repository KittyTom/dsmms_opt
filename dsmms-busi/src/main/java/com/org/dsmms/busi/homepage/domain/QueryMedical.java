package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 病案首页加结算主单查询条件对象 query_medical
 *
 * @author Captain
 * @date 2023-09-05
 */
public class QueryMedical extends BaseEntity {

    /**
     * 记录主键
     */
    private Long queryMedicalId;

    /**
     * 病案首页加结算主单信息表主键，外键
     */
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    private String admissionNo;

    /**
     * 病案号
     */
    private String medicalRecordId;

    /**
     * 住院号
     */
    private String hospitalizedNo;

    /**
     * 病理号
     */
    private String pathologyCode;

    /**
     * 入院科室ID
     */
    private String imdeptId;

    /**
     * 入院科室代码
     */
    private String imdeptCode;

    /**
     * 出院科室ID
     */
    private String deptId;

    /**
     * 出院科室代码
     */
    private String deptCode;

    /**
     * 主诊医师代码
     */
    private String doctorCode;

    /**
     * 住院天数
     */
    private String hospitalTime;

    /**
     * 入院时间
     */
    private Date admissionDate;

    /**
     * 出院时间
     */
    private Date dischargeDate;

    /**
     * 分组编码
     */
    private String groupDiseCode;

    /**
     * 重点追踪
     */
    private String diagType;

    /**
     * 编码员代码
     */
    private String staffCode;

    /**
     * 质控问题类型编码
     */
    private String problemType;

    /**
     * 结算时间
     */
    private Date billDate;

    /**
     * 参保地
     */
    private String unusualFlag;

    /**
     * 统筹基金收入变化
     */
    private BigDecimal poolOfIncomeChange;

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
     * 备份时间字段2
     */
    private Date backDateRd;

    /**
     * 备份数字字段
     */
    private BigDecimal backNumber;

    /**
     * 备份数字字段1
     */
    private BigDecimal backNumberSt;

    /**
     * 备份数字字段2
     */
    private BigDecimal backNumberNd;

    /**
     * 备份数字字段3
     */
    private BigDecimal backNumberRd;

    public void setQueryMedicalId(Long queryMedicalId) {
        this.queryMedicalId = queryMedicalId;
    }

    public Long getQueryMedicalId() {
        return queryMedicalId;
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

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setHospitalizedNo(String hospitalizedNo) {
        this.hospitalizedNo = hospitalizedNo;
    }

    public String getHospitalizedNo() {
        return hospitalizedNo;
    }

    public void setPathologyCode(String pathologyCode) {
        this.pathologyCode = pathologyCode;
    }

    public String getPathologyCode() {
        return pathologyCode;
    }

    public void setImdeptId(String imdeptId) {
        this.imdeptId = imdeptId;
    }

    public String getImdeptId() {
        return imdeptId;
    }

    public void setImdeptCode(String imdeptCode) {
        this.imdeptCode = imdeptCode;
    }

    public String getImdeptCode() {
        return imdeptCode;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }

    public String getDoctorCode() {
        return doctorCode;
    }

    public void setHospitalTime(String hospitalTime) {
        this.hospitalTime = hospitalTime;
    }

    public String getHospitalTime() {
        return hospitalTime;
    }

    public void setAdmissionDate(Date admissionDate) {
        this.admissionDate = admissionDate;
    }

    public Date getAdmissionDate() {
        return admissionDate;
    }

    public void setDischargeDate(Date dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public Date getDischargeDate() {
        return dischargeDate;
    }

    public void setGroupDiseCode(String groupDiseCode) {
        this.groupDiseCode = groupDiseCode;
    }

    public String getGroupDiseCode() {
        return groupDiseCode;
    }

    public void setDiagType(String diagType) {
        this.diagType = diagType;
    }

    public String getDiagType() {
        return diagType;
    }

    public void setStaffCode(String staffCode) {
        this.staffCode = staffCode;
    }

    public String getStaffCode() {
        return staffCode;
    }

    public void setProblemType(String problemType) {
        this.problemType = problemType;
    }

    public String getProblemType() {
        return problemType;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setUnusualFlag(String unusualFlag) {
        this.unusualFlag = unusualFlag;
    }

    public String getUnusualFlag() {
        return unusualFlag;
    }

    public void setPoolOfIncomeChange(BigDecimal poolOfIncomeChange) {
        this.poolOfIncomeChange = poolOfIncomeChange;
    }

    public BigDecimal getPoolOfIncomeChange() {
        return poolOfIncomeChange;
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

    public void setBackNumber(BigDecimal backNumber) {
        this.backNumber = backNumber;
    }

    public BigDecimal getBackNumber() {
        return backNumber;
    }

    public void setBackNumberSt(BigDecimal backNumberSt) {
        this.backNumberSt = backNumberSt;
    }

    public BigDecimal getBackNumberSt() {
        return backNumberSt;
    }

    public void setBackNumberNd(BigDecimal backNumberNd) {
        this.backNumberNd = backNumberNd;
    }

    public BigDecimal getBackNumberNd() {
        return backNumberNd;
    }

    public void setBackNumberRd(BigDecimal backNumberRd) {
        this.backNumberRd = backNumberRd;
    }

    public BigDecimal getBackNumberRd() {
        return backNumberRd;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("queryMedicalId", getQueryMedicalId())
                .append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo())
                .append("medicalRecordId", getMedicalRecordId())
                .append("hospitalizedNo", getHospitalizedNo())
                .append("pathologyCode", getPathologyCode())
                .append("imdeptId", getImdeptId())
                .append("imdeptCode", getImdeptCode())
                .append("deptId", getDeptId())
                .append("deptCode", getDeptCode())
                .append("doctorCode", getDoctorCode())
                .append("hospitalTime", getHospitalTime())
                .append("admissionDate", getAdmissionDate())
                .append("dischargeDate", getDischargeDate())
                .append("groupDiseCode", getGroupDiseCode())
                .append("diagType", getDiagType())
                .append("staffCode", getStaffCode())
                .append("problemType", getProblemType())
                .append("billDate", getBillDate())
                .append("unusualFlag", getUnusualFlag())
                .append("poolOfIncomeChange", getPoolOfIncomeChange())
                .append("backCode", getBackCode())
                .append("backCodeSt", getBackCodeSt())
                .append("backCodeNd", getBackCodeNd())
                .append("backCodeRd", getBackCodeRd())
                .append("backCond", getBackCond())
                .append("backCondSt", getBackCondSt())
                .append("backCondNd", getBackCondNd())
                .append("backCondRd", getBackCondRd())
                .append("backDate", getBackDate())
                .append("backDateSt", getBackDateSt())
                .append("backDateNd", getBackDateNd())
                .append("backDateRd", getBackDateRd())
                .append("backNumber", getBackNumber())
                .append("backNumberSt", getBackNumberSt())
                .append("backNumberNd", getBackNumberNd())
                .append("backNumberRd", getBackNumberRd())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("statusDate", getStatusDate())
                .append("createStaff", getCreateStaff())
                .append("tenantCode", getTenantCode())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

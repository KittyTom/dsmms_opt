package com.org.dsmms.busi.dip.vo.invoke;

import io.swagger.models.auth.In;
import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2023-09-19 19:42
 * @Describe
 */
@Data
public class InvokeSettle {

    private String mainDiagCode;
    private String mainDiagName;
    private String mainOperCode;
    private String mainOperName;
    private String diagType;
    private String diagTypeName;
    private Integer priorityLevel;
    private Integer basicFlag;
    private Integer coreFlag;
    private String groupDiseCode;
    private String groupDiseName;
    private Long levelRw;
    private Long settleRw;
    private Long settleLevel;
    private Long payLevel;
    private Long topRateLevel;
    private Long bottomRateLevel;
    private Double diffRatio;
    private Long hospDayAv;
    private Integer hospitalTime;
    private String riskLevel;
    private String riskLevelName;
    private Long totalAmount;
    private Long costRatio;
    private String settCode;
    private String settName;
    private String insuranceTypeCode;
    private String insuranceTypeName;
    private String payMethodCode;
    private String payMethodName;
    private Long groupPoolOfIncome;
    private Long oldPoolOfIncome;
    private Long poolOfIncomeChange;
    private String admissionNo;
    private String medicalRecordId;
    private String hospitalizedNo;
    private String hospitalId;
    private String hospitalName;
    private String patientId;
    private String patientIdno;
    private String patientName;
    private String patientGender;
    private String inBedNo;
    private String outBedNo;
    private String imdeptCode;
    private String imdeptName;
    private String transferdeptCode;
    private String transferdeptName;
    private String deptCode;
    private String deptName;
    private String doctorGroupCode;
    private String doctorGroupName;
    private String doctorCode;
    private String doctorName;
    private String statusCd;
    private String dataVersion;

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

    public String getDiagType() {
        return diagType;
    }

    public void setDiagType(String diagType) {
        this.diagType = diagType;
    }

    public String getDiagTypeName() {
        return diagTypeName;
    }

    public void setDiagTypeName(String diagTypeName) {
        this.diagTypeName = diagTypeName;
    }

    public Integer getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(Integer priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public Integer getBasicFlag() {
        return basicFlag;
    }

    public void setBasicFlag(Integer basicFlag) {
        this.basicFlag = basicFlag;
    }

    public Integer getCoreFlag() {
        return coreFlag;
    }

    public void setCoreFlag(Integer coreFlag) {
        this.coreFlag = coreFlag;
    }

    public String getGroupDiseCode() {
        return groupDiseCode;
    }

    public void setGroupDiseCode(String groupDiseCode) {
        this.groupDiseCode = groupDiseCode;
    }

    public String getGroupDiseName() {
        return groupDiseName;
    }

    public void setGroupDiseName(String groupDiseName) {
        this.groupDiseName = groupDiseName;
    }

    public Long getLevelRw() {
        return levelRw;
    }

    public void setLevelRw(Long levelRw) {
        this.levelRw = levelRw;
    }

    public Long getSettleRw() {
        return settleRw;
    }

    public void setSettleRw(Long settleRw) {
        this.settleRw = settleRw;
    }

    public Long getSettleLevel() {
        return settleLevel;
    }

    public void setSettleLevel(Long settleLevel) {
        this.settleLevel = settleLevel;
    }

    public Long getPayLevel() {
        return payLevel;
    }

    public void setPayLevel(Long payLevel) {
        this.payLevel = payLevel;
    }

    public Long getTopRateLevel() {
        return topRateLevel;
    }

    public void setTopRateLevel(Long topRateLevel) {
        this.topRateLevel = topRateLevel;
    }

    public Long getBottomRateLevel() {
        return bottomRateLevel;
    }

    public void setBottomRateLevel(Long bottomRateLevel) {
        this.bottomRateLevel = bottomRateLevel;
    }

    public Double getDiffRatio() {
        return diffRatio;
    }

    public void setDiffRatio(Double diffRatio) {
        this.diffRatio = diffRatio;
    }

    public Long getHospDayAv() {
        return hospDayAv;
    }

    public void setHospDayAv(Long hospDayAv) {
        this.hospDayAv = hospDayAv;
    }

    public Integer getHospitalTime() {
        return hospitalTime;
    }

    public void setHospitalTime(Integer hospitalTime) {
        this.hospitalTime = hospitalTime;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getRiskLevelName() {
        return riskLevelName;
    }

    public void setRiskLevelName(String riskLevelName) {
        this.riskLevelName = riskLevelName;
    }

    public Long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getCostRatio() {
        return costRatio;
    }

    public void setCostRatio(Long costRatio) {
        this.costRatio = costRatio;
    }

    public String getSettCode() {
        return settCode;
    }

    public void setSettCode(String settCode) {
        this.settCode = settCode;
    }

    public String getSettName() {
        return settName;
    }

    public void setSettName(String settName) {
        this.settName = settName;
    }

    public String getInsuranceTypeCode() {
        return insuranceTypeCode;
    }

    public void setInsuranceTypeCode(String insuranceTypeCode) {
        this.insuranceTypeCode = insuranceTypeCode;
    }

    public String getInsuranceTypeName() {
        return insuranceTypeName;
    }

    public void setInsuranceTypeName(String insuranceTypeName) {
        this.insuranceTypeName = insuranceTypeName;
    }

    public String getPayMethodCode() {
        return payMethodCode;
    }

    public void setPayMethodCode(String payMethodCode) {
        this.payMethodCode = payMethodCode;
    }

    public String getPayMethodName() {
        return payMethodName;
    }

    public void setPayMethodName(String payMethodName) {
        this.payMethodName = payMethodName;
    }

    public Long getGroupPoolOfIncome() {
        return groupPoolOfIncome;
    }

    public void setGroupPoolOfIncome(Long groupPoolOfIncome) {
        this.groupPoolOfIncome = groupPoolOfIncome;
    }

    public Long getOldPoolOfIncome() {
        return oldPoolOfIncome;
    }

    public void setOldPoolOfIncome(Long oldPoolOfIncome) {
        this.oldPoolOfIncome = oldPoolOfIncome;
    }

    public Long getPoolOfIncomeChange() {
        return poolOfIncomeChange;
    }

    public void setPoolOfIncomeChange(Long poolOfIncomeChange) {
        this.poolOfIncomeChange = poolOfIncomeChange;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getHospitalizedNo() {
        return hospitalizedNo;
    }

    public void setHospitalizedNo(String hospitalizedNo) {
        this.hospitalizedNo = hospitalizedNo;
    }

    public String getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(String hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientIdno() {
        return patientIdno;
    }

    public void setPatientIdno(String patientIdno) {
        this.patientIdno = patientIdno;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientGender() {
        return patientGender;
    }

    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getInBedNo() {
        return inBedNo;
    }

    public void setInBedNo(String inBedNo) {
        this.inBedNo = inBedNo;
    }

    public String getOutBedNo() {
        return outBedNo;
    }

    public void setOutBedNo(String outBedNo) {
        this.outBedNo = outBedNo;
    }

    public String getImdeptCode() {
        return imdeptCode;
    }

    public void setImdeptCode(String imdeptCode) {
        this.imdeptCode = imdeptCode;
    }

    public String getImdeptName() {
        return imdeptName;
    }

    public void setImdeptName(String imdeptName) {
        this.imdeptName = imdeptName;
    }

    public String getTransferdeptCode() {
        return transferdeptCode;
    }

    public void setTransferdeptCode(String transferdeptCode) {
        this.transferdeptCode = transferdeptCode;
    }

    public String getTransferdeptName() {
        return transferdeptName;
    }

    public void setTransferdeptName(String transferdeptName) {
        this.transferdeptName = transferdeptName;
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

    public String getDoctorGroupCode() {
        return doctorGroupCode;
    }

    public void setDoctorGroupCode(String doctorGroupCode) {
        this.doctorGroupCode = doctorGroupCode;
    }

    public String getDoctorGroupName() {
        return doctorGroupName;
    }

    public void setDoctorGroupName(String doctorGroupName) {
        this.doctorGroupName = doctorGroupName;
    }

    public String getDoctorCode() {
        return doctorCode;
    }

    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getStatusCd() {
        return statusCd;
    }

    public void setStatusCd(String statusCd) {
        this.statusCd = statusCd;
    }

    public String getDataVersion() {
        return dataVersion;
    }

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }
}

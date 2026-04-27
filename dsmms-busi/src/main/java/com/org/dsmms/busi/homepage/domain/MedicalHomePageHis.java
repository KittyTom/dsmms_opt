package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页加结算主单历史信息对象 medical_home_page_his
 *
 * @author Captain
 * @date 2022-12-23
 */
public class MedicalHomePageHis extends MedicalHomePage {

    /**
     * 记录主键
     */
    private Long medicalHomePageHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setMedicalHomePageHisId(Long medicalHomePageHisId) {
        this.medicalHomePageHisId = medicalHomePageHisId;
    }

    public Long getMedicalHomePageHisId() {
        return medicalHomePageHisId;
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
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("medicalHomePageHisId" , getMedicalHomePageHisId()).
                append("medicalHomePageId" , getMedicalHomePageId()).append("statusCd" , getStatusCd()).
                append("admissionNo" , getAdmissionNo()).append("medicalRecordId" , getMedicalRecordId()).
                append("hospitalizedNo" , getHospitalizedNo()).append("hospitalId" , getHospitalId()).
                append("hospitalName" , getHospitalName()).append("hospitalLevel" , getHospitalLevel()).
                append("isDischarge" , getIsDischarge()).append("patientId" , getPatientId()).
                append("patientIdno" , getPatientIdno()).append("patientName" , getPatientName()).
                append("patientGender" , getPatientGender()).append("patientBirthday" , getPatientBirthday()).
                append("patienIdentity" , getPatienIdentity()).append("bloodTypeS" , getBloodTypeS()).
                append("bloodTypeE" , getBloodTypeE()).append("HEIGHT" , getHEIGHT()).append("WEIGHT" , getWEIGHT())
                .append("MARRIAGE" , getMARRIAGE()).append("newbornDate" , getNewbornDate()).
                append("newbornWeight" , getNewbornWeight()).append("newbornCurrentWeight" , getNewbornCurrentWeight()).
                append("isDrugAllergy" , getIsDrugAllergy()).append("allergyDrugCode" , getAllergyDrugCode()).
                append("allergyDrugName" , getAllergyDrugName()).append("patientPregnant" , getPatientPregnant()).
                append("patientLactating" , getPatientLactating()).append("firstDate" , getFirstDate()).
                append("inBedNo" , getInBedNo()).append("outBedNo" , getOutBedNo()).
                append("imdeptCode" , getImdeptCode()).append("imdeptName" , getImdeptName()).
                append("transferdeptCode" , getTransferdeptCode()).append("transferdeptName" , getTransferdeptName()).
                append("deptCode" , getDeptCode()).append("deptName" , getDeptName()).
                append("doctorGroupCode" , getDoctorGroupCode()).append("doctorGroupName" , getDoctorGroupName()).
                append("doctorCode" , getDoctorCode()).append("doctorName" , getDoctorName()).
                append("hospitalTime" , getHospitalTime()).append("leaveHospitalType" , getLeaveHospitalType()).
                append("isUploadDate" , getIsUploadDate()).append("admissionDiseaseId" , getAdmissionDiseaseId()).
                append("admissionDiseaseName" , getAdmissionDiseaseName()).append("admissionDate" , getAdmissionDate()).
                append("dischargeDiseaseId" , getDischargeDiseaseId()).append("dischargeDiseaseName" , getDischargeDiseaseName())
                .append("dischargeReason" , getDischargeReason()).append("dischargeDate" , getDischargeDate()).
                append("TSBLBS" , getTSBLBS()).append("diagnosePosition1" , getDiagnosePosition1()).
                append("diagnosePosition2" , getDiagnosePosition2()).
                append("isPathologicalExamination" , getIsPathologicalExamination()).
                append("pathologyCode" , getPathologyCode()).append("isHospitalInfected" , getIsHospitalInfected()).
                append("hospitalInfectedCode" , getHospitalInfectedCode()).append("diseaseType" , getDiseaseType()).
                append("specialDiseaseCode" , getSpecialDiseaseCode()).append("dischargeOutcome" , getDischargeOutcome()).
                append("claimTypeId" , getClaimTypeId()).append("claimTypeName" , getClaimTypeName()).
                append("unusualFlag" , getUnusualFlag()).append("inPatientTransferFlag" , getInPatientTransferFlag()).
                append("hospitalFeeId" , getHospitalFeeId()).append("hospitalFeeName" , getHospitalFeeName()).
                append("hospitalOutName" , getHospitalOutName()).append("areaId" , getAreaId()).
                append("areaName" , getAreaName()).append("fundTypeId" , getFundTypeId()).
                append("fundTypeName" , getFundTypeName()).append("benefitTypeId" , getBenefitTypeId()).
                append("benefitTypeName" , getBenefitTypeName()).append("benefitGroupId" , getBenefitGroupId()).
                append("benefitGroupName" , getBenefitGroupName()).append("billDate" , getBillDate()).
                append("billNo" , getBillNo()).append("bmiCode" , getBmiCode()).append("bmiName" , getBmiName()).
                append("totalAmount" , getTotalAmount()).append("TCZF" , getTCZF()).append("tradeNo" , getTradeNo()).
                append("specifiedDiseases" , getSpecifiedDiseases()).append("wipedMoney" , getWipedMoney()).
                append("cashPay" , getCashPay()).append("LONGTERM" , getLONGTERM()).
                append("createStaff" , getCreateStaff()).append("createDate" , getCreateDate()).
                append("isUpload" , getIsUpload()).append("isValid" , getIsValid()).
                append("OPERATOR" , getOPERATOR()).append("operatingDate" , getOperatingDate()).
                append("yyId" , getYyId()).append("updateDate" , getUpdateDate()).
                append("updateStaff" , getUpdateStaff()).append("dumpDate" , getDumpDate()).
                append("dumpStaff" , getDumpStaff()).toString();
    }
}

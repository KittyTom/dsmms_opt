package com.org.dsmms.busi.settl.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 患者基本信息历史对象 patient_info_his
 *
 * @author Captain
 * @date 2023-01-05
 */
public class PatientInfoHis extends PatientInfo {
    /**
     * 记录主键
     */
    private Long patientInfoHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setPatientInfoHisId(Long patientInfoHisId) {
        this.patientInfoHisId = patientInfoHisId;
    }

    public Long getPatientInfoHisId() {
        return patientInfoHisId;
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
                .append("patientInfoHisId", getPatientInfoHisId()).append("patientInfoId", getPatientInfoId())
                .append("patientId", getPatientId()).append("name", getName())
                .append("gender", getGender()).append("dateOfBirth", getDateOfBirth())
                .append("age", getAge()).append("occupationCode", getOccupationCode())
                .append("occupationName", getOccupationName()).append("nationality", getNationality())
                .append("ethnicity", getEthnicity()).append("education", getEducation())
                .append("maritalStatus", getMaritalStatus()).append("newbronMark", getNewbronMark())
                .append("certificateType", getCertificateType()).append("certificateNo", getCertificateNo()).append("healthCardType", getHealthCardType())
                .append("healthCardNo", getHealthCardNo()).append("insuranceType", getInsuranceType())
                .append("insuranceNo", getInsuranceNo()).append("hiPaymtd", getHiPaymtd())
                .append("hiSetlLv", getHiSetlLv()).append("residenceProvince", getResidenceProvince()).append("residenceCity", getResidenceCity())
                .append("residenceCounty", getResidenceCounty()).append("currentAddress", getCurrentAddress())
                .append("phoneNo", getPhoneNo()).append("phoneNo2", getPhoneNo2()).append("email", getEmail()).append("weixin", getWeixin())
                .append("postCode", getPostCode()).append("contactPerson1", getContactPerson1()).append("contactPhoneNo1", getContactPhoneNo1())
                .append("contactCurrentAddress1", getContactCurrentAddress1()).append("contactPerson2", getContactPerson2())
                .append("contactPhoneNo2", getContactPhoneNo2()).append("contactCurrentAddress2", getContactCurrentAddress2())
                .append("aboBloodType", getAboBloodType()).append("rhBloodType", getRhBloodType()).append("contactPersonRel1", getContactPersonRel1())
                .append("contactPersonRel2", getContactPersonRel2()).append("ageDays", getAgeDays()).append("spPsnType", getSpPsnType())
                .append("workUnitName", getWorkUnitName()).append("workUnitAddr", getWorkUnitAddr())
                .append("workUnitPhone", getWorkUnitPhone()).append("workUnitPostCode", getWorkUnitPostCode()).append("statusCd", getStatusCd())
                .append("yyId", getYyId()).append("updateTime", getUpdateTime()).append("createTime", getCreateTime()).append("statusDate", getStatusDate())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff()).append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff()).toString();
    }
}

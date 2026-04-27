package com.org.dsmms.busi.dip.vo.invoke;

import com.org.dsmms.busi.homepage.domain.ListFee;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import lombok.Data;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-09-18 18:11
 * @Describe
 */
@Data
public class OriginGroupData {

    private String extGroupNbr;
    private String orgName;
    private String orgCode;
    private String sysSource;
    private String orderSource;
    private String staffCode;
    private Date acceptDate;
    private Integer medicalType;
    private String dataVersion;
    private OriginPatientInfo patientInfo;
    private OriginListFee listFee;
    private OriginDiagnosis diagnosis;
    private OriginOperation operation;

    public String getExtGroupNbr() {
        return extGroupNbr;
    }

    public void setExtGroupNbr(String extGroupNbr) {
        this.extGroupNbr = extGroupNbr;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public String getSysSource() {
        return sysSource;
    }

    public void setSysSource(String sysSource) {
        this.sysSource = sysSource;
    }

    public String getOrderSource() {
        return orderSource;
    }

    public void setOrderSource(String orderSource) {
        this.orderSource = orderSource;
    }

    public String getStaffCode() {
        return staffCode;
    }

    public void setStaffCode(String staffCode) {
        this.staffCode = staffCode;
    }

    public Date getAcceptDate() {
        return acceptDate;
    }

    public void setAcceptDate(Date acceptDate) {
        this.acceptDate = acceptDate;
    }

    public Integer getMedicalType() {
        return medicalType;
    }

    public void setMedicalType(Integer medicalType) {
        this.medicalType = medicalType;
    }

    public OriginPatientInfo getPatientInfo() {
        return patientInfo;
    }

    public void setPatientInfo(OriginPatientInfo patientInfo) {
        this.patientInfo = patientInfo;
    }

    public OriginListFee getListFee() {
        return listFee;
    }

    public void setListFee(OriginListFee listFee) {
        this.listFee = listFee;
    }

    public OriginDiagnosis getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(OriginDiagnosis diagnosis) {
        this.diagnosis = diagnosis;
    }

    public OriginOperation getOperation() {
        return operation;
    }

    public void setOperation(OriginOperation operation) {

        this.operation = operation;
    }

    public String getDataVersion() {
        return dataVersion;
    }

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }
}

package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页加结算主单查询条件历史对象 query_medical_his
 *
 * @author Captain
 * @date 2023-09-06
 */
public class QueryMedicalHis extends QueryMedical {

    /**
     * 记录主键
     */
    private Long queryMedicalHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setQueryMedicalHisId(Long queryMedicalHisId) {
        this.queryMedicalHisId = queryMedicalHisId;
    }

    public Long getQueryMedicalHisId() {
        return queryMedicalHisId;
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
                .append("queryMedicalHisId", getQueryMedicalHisId())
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
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

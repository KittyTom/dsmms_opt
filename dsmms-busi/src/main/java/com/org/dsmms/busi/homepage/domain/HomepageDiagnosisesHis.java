package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页诊断信息历史对象 homepage_diagnosises_his
 *
 * @author Captain
 * @date 2023-09-06
 */
public class HomepageDiagnosisesHis extends HomepageDiagnosises {

    /**
     * 记录主键
     */
    private Long homepageDiagnosisHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setHomepageDiagnosisHisId(Long homepageDiagnosisHisId) {
        this.homepageDiagnosisHisId = homepageDiagnosisHisId;
    }

    public Long getHomepageDiagnosisHisId() {
        return homepageDiagnosisHisId;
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
                .append("homepageDiagnosisHisId", getHomepageDiagnosisHisId())
                .append("homepageDiagnosisId", getHomepageDiagnosisId())
                .append("admissionNo", getAdmissionNo())
                .append("diagnosisName", getDiagnosisName())
                .append("diagnosisCode", getDiagnosisCode())
                .append("diagnosisType", getDiagnosisType())
                .append("diagnosisTypeName", getDiagnosisTypeName())
                .append("maindiagFlag", getMaindiagFlag())
                .append("admCondType", getAdmCondType())
                .append("admCondName", getAdmCondName())
                .append("diagField", getDiagField())
                .append("diagnosisSort", getDiagnosisSort())
                .append("diseaseCode", getDiseaseCode())
                .append("diseaseName", getDiseaseName())
                .append("imdeptStateCode", getImdeptStateCode())
                .append("imdeptStateName", getImdeptStateName())
                .append("damageCode", getDamageCode())
                .append("damageName", getDamageName())
                .append("autopsy", getAutopsy())
                .append("pathologyDiagCode", getPathologyDiagCode())
                .append("pathologyDiagName", getPathologyDiagName())
                .append("pathologyNo", getPathologyNo())
                .append("pathologyDiagStandard", getPathologyDiagStandard())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("tenantCode", getTenantCode())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

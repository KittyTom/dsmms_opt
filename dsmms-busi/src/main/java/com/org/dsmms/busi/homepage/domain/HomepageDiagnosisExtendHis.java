package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页诊断信息扩展历史对象 homepage_diagnosis_extend_his
 *
 * @author Captain
 * @date 2022-12-23
 */
public class HomepageDiagnosisExtendHis extends HomepageDiagnosisExtend {
    /**
     * 记录主键
     */
    private Long homepageDiagnosisExtendHisId;
    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setHomepageDiagnosisExtendHisId(Long homepageDiagnosisExtendHisId) {
        this.homepageDiagnosisExtendHisId = homepageDiagnosisExtendHisId;
    }

    public Long getHomepageDiagnosisExtendHisId() {
        return homepageDiagnosisExtendHisId;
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
                .append("homepageDiagnosisExtendHisId" , getHomepageDiagnosisExtendHisId())
                .append("homepageDiagnosisExtendId" , getHomepageDiagnosisExtendId())
                .append("admissionNo" , getAdmissionNo())
                .append("diagnosisSort" , getDiagnosisSort())
                .append("diagnosisName" , getDiagnosisName())
                .append("diagnosisCode" , getDiagnosisCode())
                .append("diagnosisType" , getDiagnosisType())
                .append("diagnosisTypeName" , getDiagnosisTypeName())
                .append("maindiagFlag" , getMaindiagFlag())
                .append("admCondType" , getAdmCondType())
                .append("admCondName" , getAdmCondName())
                .append("diagField" , getDiagField())
                .append("backCode" , getBackCode())
                .append("backCodeSt" , getBackCodeSt())
                .append("backCodeNd" , getBackCodeNd())
                .append("backCodeRd" , getBackCodeRd())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("remark" , getRemark())
                .append("dumpDate" , getDumpDate())
                .append("dumpStaff" , getDumpStaff())
                .toString();
    }

}

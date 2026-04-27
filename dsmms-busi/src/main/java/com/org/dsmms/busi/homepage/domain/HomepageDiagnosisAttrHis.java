package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 诊断明细属性历史对象 homepage_diagnosis_attr_his
 *
 * @author Captain
 * @date 2023-09-06
 */
public class HomepageDiagnosisAttrHis extends HomepageDiagnosisAttr {

    /**
     * 记录主键
     */
    private Long homepageDiagnosisAttrHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setHomepageDiagnosisAttrHisId(Long homepageDiagnosisAttrHisId) {
        this.homepageDiagnosisAttrHisId = homepageDiagnosisAttrHisId;
    }

    public Long getHomepageDiagnosisAttrHisId() {
        return homepageDiagnosisAttrHisId;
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
                .append("homepageDiagnosisAttrHisId", getHomepageDiagnosisAttrHisId())
                .append("homepageDiagnosisAttrId", getHomepageDiagnosisAttrId())
                .append("homepageDiagnosisId", getHomepageDiagnosisId())
                .append("admissionNo", getAdmissionNo())
                .append("attrId", getAttrId())
                .append("attrValueId", getAttrValueId())
                .append("attrValue", getAttrValue())
                .append("attrValueName", getAttrValueName())
                .append("attrDesc", getAttrDesc())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("statusDate", getStatusDate())
                .append("createStaff", getCreateStaff())
                .append("tenantCode", getTenantCode())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

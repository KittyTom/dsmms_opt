package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页加结算主单信息属性历史对象 medical_home_page_attr_his
 *
 * @author Captain
 * @date 2023-06-18
 */
public class MedicalHomePageAttrHis extends MedicalHomePageAttr {

    /**
     * 记录主键
     */
    private Long medicalHomePageAttrHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setMedicalHomePageAttrHisId(Long medicalHomePageAttrHisId) {
        this.medicalHomePageAttrHisId = medicalHomePageAttrHisId;
    }

    public Long getMedicalHomePageAttrHisId() {
        return medicalHomePageAttrHisId;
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
                .append("medicalHomePageAttrHisId", getMedicalHomePageAttrHisId())
                .append("medicalHomePageAttrId", getMedicalHomePageAttrId())
                .append("medicalHomePageId", getMedicalHomePageId())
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
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

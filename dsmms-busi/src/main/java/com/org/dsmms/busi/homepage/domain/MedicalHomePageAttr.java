package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页加结算主单信息属性对象 medical_home_page_attr
 *
 * @author Captain
 * @date 2023-06-18
 */
public class MedicalHomePageAttr extends BaseEntity {
    /**
     * 记录主键
     */
    private Long medicalHomePageAttrId;

    /**
     * 病案首页加结算主单信息表主键，外键
     */
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    private String admissionNo;

    /**
     * 记录属性标识，外键。
     */
    private Long attrId;

    /**
     * 属性值标识
     */
    private Long attrValueId;

    /**
     * 记录属性值
     */
    private String attrValue;

    /**
     * 记录属性值名称
     */
    private String attrValueName;

    /**
     * 记录属性备注
     */
    private String attrDesc;


    public void setMedicalHomePageAttrId(Long medicalHomePageAttrId) {
        this.medicalHomePageAttrId = medicalHomePageAttrId;
    }

    public Long getMedicalHomePageAttrId() {
        return medicalHomePageAttrId;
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

    public void setAttrId(Long attrId) {
        this.attrId = attrId;
    }

    public Long getAttrId() {
        return attrId;
    }

    public void setAttrValueId(Long attrValueId) {
        this.attrValueId = attrValueId;
    }

    public Long getAttrValueId() {
        return attrValueId;
    }

    public void setAttrValue(String attrValue) {
        this.attrValue = attrValue;
    }

    public String getAttrValue() {
        return attrValue;
    }

    public void setAttrValueName(String attrValueName) {
        this.attrValueName = attrValueName;
    }

    public String getAttrValueName() {
        return attrValueName;
    }

    public void setAttrDesc(String attrDesc) {
        this.attrDesc = attrDesc;
    }

    public String getAttrDesc() {
        return attrDesc;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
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
                .toString();
    }
}

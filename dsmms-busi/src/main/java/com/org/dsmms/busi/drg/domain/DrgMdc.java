package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * MDC对象 drg_mdc
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgMdc extends BaseEntity {

    /**
     * 记录主键
     */
    private Long drgMdcId;

    /**
     * MDC编码
     */
    private String mdcCode;

    /**
     * MDC名称
     */
    private String mdcName;

    /**
     * MDC判断是否使用诊断
     */
    private String isUseDiag;

    /**
     * MDC判断是否使用手术
     */
    private String isUseOper;

    /**
     * MDC判断是否使用性别
     */
    private String isUseSex;

    /**
     * MDC判断是否使用年龄
     */
    private String isUseAge;

    /**
     * MDC判断是否使用使用不足一周岁年龄
     */
    private String isUseOngAge;

    /**
     * MDC类型
     */
    private String mdcType;

    /**
     * MDC备注
     */
    private String mdcRemaek;

    public void setDrgMdcId(Long drgMdcId) {
        this.drgMdcId = drgMdcId;
    }

    public Long getDrgMdcId() {
        return drgMdcId;
    }

    public void setMdcCode(String mdcCode) {
        this.mdcCode = mdcCode;
    }

    public String getMdcCode() {
        return mdcCode;
    }

    public void setMdcName(String mdcName) {
        this.mdcName = mdcName;
    }

    public String getMdcName() {
        return mdcName;
    }

    public void setIsUseDiag(String isUseDiag) {
        this.isUseDiag = isUseDiag;
    }

    public String getIsUseDiag() {
        return isUseDiag;
    }

    public void setIsUseOper(String isUseOper) {
        this.isUseOper = isUseOper;
    }

    public String getIsUseOper() {
        return isUseOper;
    }

    public void setIsUseSex(String isUseSex) {
        this.isUseSex = isUseSex;
    }

    public String getIsUseSex() {
        return isUseSex;
    }

    public void setIsUseAge(String isUseAge) {
        this.isUseAge = isUseAge;
    }

    public String getIsUseAge() {
        return isUseAge;
    }

    public void setIsUseOngAge(String isUseOngAge) {
        this.isUseOngAge = isUseOngAge;
    }

    public String getIsUseOngAge() {
        return isUseOngAge;
    }

    public void setMdcType(String mdcType) {
        this.mdcType = mdcType;
    }

    public String getMdcType() {
        return mdcType;
    }

    public void setMdcRemaek(String mdcRemaek) {
        this.mdcRemaek = mdcRemaek;
    }

    public String getMdcRemaek() {
        return mdcRemaek;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgMdcId", getDrgMdcId())
                .append("mdcCode", getMdcCode())
                .append("mdcName", getMdcName())
                .append("isUseDiag", getIsUseDiag())
                .append("isUseOper", getIsUseOper())
                .append("isUseSex", getIsUseSex())
                .append("isUseAge", getIsUseAge())
                .append("isUseOngAge", getIsUseOngAge())
                .append("mdcType", getMdcType())
                .append("mdcRemaek", getMdcRemaek())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * ADRG对象 drg_adrg
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgAdrg extends BaseEntity {

    /**
     * 记录主键
     */
    private Long drgAdrgId;

    /**
     * MDC编码
     */
    private String mdcCode;

    /**
     * MDC名称
     */
    private String mdcName;

    /**
     * ADRG编码
     */
    private String adrgCode;

    /**
     * ADRG名称
     */
    private String adrgName;

    /**
     * ADRG判断是否使用诊断
     */
    private String isUseDiag;

    /**
     * ADRG判断是否使用手术
     */
    private String isUseOper;

    /**
     * ADRG判断是否使用使用不足一周岁年龄
     */
    private String isUseOngAge;

    /**
     * ADRG判断是否使用使用新生儿体重
     */
    private String isUseBabyWeight;

    /**
     * ADRG大分类
     */
    private String adrgBigClassify;

    /**
     * ADRG分类
     */
    private String adrgClassify;

    /**
     * ADRG类型
     */
    private String adrgType;

    /**
     * ADRG备注
     */
    private String adrgRemaek;

    public void setDrgAdrgId(Long drgAdrgId) {
        this.drgAdrgId = drgAdrgId;
    }

    public Long getDrgAdrgId() {
        return drgAdrgId;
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

    public void setAdrgCode(String adrgCode) {
        this.adrgCode = adrgCode;
    }

    public String getAdrgCode() {
        return adrgCode;
    }

    public void setAdrgName(String adrgName) {
        this.adrgName = adrgName;
    }

    public String getAdrgName() {
        return adrgName;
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

    public void setIsUseOngAge(String isUseOngAge) {
        this.isUseOngAge = isUseOngAge;
    }

    public String getIsUseOngAge() {
        return isUseOngAge;
    }

    public void setIsUseBabyWeight(String isUseBabyWeight) {
        this.isUseBabyWeight = isUseBabyWeight;
    }

    public String getIsUseBabyWeight() {
        return isUseBabyWeight;
    }

    public void setAdrgBigClassify(String adrgBigClassify) {
        this.adrgBigClassify = adrgBigClassify;
    }

    public String getAdrgBigClassify() {
        return adrgBigClassify;
    }

    public void setAdrgClassify(String adrgClassify) {
        this.adrgClassify = adrgClassify;
    }

    public String getAdrgClassify() {
        return adrgClassify;
    }

    public void setAdrgType(String adrgType) {
        this.adrgType = adrgType;
    }

    public String getAdrgType() {
        return adrgType;
    }

    public void setAdrgRemaek(String adrgRemaek) {
        this.adrgRemaek = adrgRemaek;
    }

    public String getAdrgRemaek() {
        return adrgRemaek;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgAdrgId", getDrgAdrgId())
                .append("mdcCode", getMdcCode())
                .append("mdcName", getMdcName())
                .append("adrgCode", getAdrgCode())
                .append("adrgName", getAdrgName())
                .append("isUseDiag", getIsUseDiag())
                .append("isUseOper", getIsUseOper())
                .append("isUseOngAge", getIsUseOngAge())
                .append("isUseBabyWeight", getIsUseBabyWeight())
                .append("adrgBigClassify", getAdrgBigClassify())
                .append("adrgClassify", getAdrgClassify())
                .append("adrgType", getAdrgType())
                .append("adrgRemaek", getAdrgRemaek())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * DRG对象 drg_drg
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgDrg extends BaseEntity {

    /**
     * 记录主键
     */
    private Long drgDrgId;

    /**
     * adrg_code
     */
    private String adrgCode;

    /**
     * drg_code
     */
    private String drgCode;

    /**
     * drg_name
     */
    private String drgName;

    /**
     * DRG大分类
     */
    private String drgBigClassify;

    /**
     * DRG分类
     */
    private String drgClassify;

    /**
     * DRG类型
     */
    private String drgType;


    public void setDrgDrgId(Long drgDrgId) {
        this.drgDrgId = drgDrgId;
    }

    public Long getDrgDrgId() {
        return drgDrgId;
    }

    public void setAdrgCode(String adrgCode) {
        this.adrgCode = adrgCode;
    }

    public String getAdrgCode() {
        return adrgCode;
    }

    public void setDrgCode(String drgCode) {
        this.drgCode = drgCode;
    }

    public String getDrgCode() {
        return drgCode;
    }

    public void setDrgName(String drgName) {
        this.drgName = drgName;
    }

    public String getDrgName() {
        return drgName;
    }

    public void setDrgBigClassify(String drgBigClassify) {
        this.drgBigClassify = drgBigClassify;
    }

    public String getDrgBigClassify() {
        return drgBigClassify;
    }

    public void setDrgClassify(String drgClassify) {
        this.drgClassify = drgClassify;
    }

    public String getDrgClassify() {
        return drgClassify;
    }

    public void setDrgType(String drgType) {
        this.drgType = drgType;
    }

    public String getDrgType() {
        return drgType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgDrgId", getDrgDrgId())
                .append("adrgCode", getAdrgCode())
                .append("drgCode", getDrgCode())
                .append("drgName", getDrgName())
                .append("drgBigClassify", getDrgBigClassify())
                .append("drgClassify", getDrgClassify())
                .append("drgType", getDrgType())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

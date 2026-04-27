package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * DRG分组规则对象 drg_group_rule
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgGroupRule extends BaseEntity {

    /**
     * 记录主键
     */
    private Long drgGroupRuleId;

    /**
     * MDC编码
     */
    @Excel(name = "mdc_code")
    private String mdcCode;

    /**
     * ADRG编码
     */

    @Excel(name = "adrg_code")
    private String adrgCode;

    /**
     * DRG编码
     */

    @Excel(name = "drg_code")
    private String drgCode;

    /**
     * MDC规则
     */

    @Excel(name = "mdc_rule")
    private String mdcRule;

    /**
     * ADRG规则
     */

    @Excel(name = "adrg_rule")
    private String adrgRule;

    /**
     * DRG规则
     */

    @Excel(name = "drg_rule")
    private String drgRule;

    /**
     * op
     */

    @Excel(name = "op")
    private String opFlag;

    /**
     * mcc
     */

    @Excel(name = "mcc")
    private String mccFlag;

    /**
     * cc
     */

    @Excel(name = "cc")
    private String ccFlag;

    public void setDrgGroupRuleId(Long drgGroupRuleId) {
        this.drgGroupRuleId = drgGroupRuleId;
    }

    public Long getDrgGroupRuleId() {
        return drgGroupRuleId;
    }

    public void setMdcCode(String mdcCode) {
        this.mdcCode = mdcCode;
    }

    public String getMdcCode() {
        return mdcCode;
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

    public void setMdcRule(String mdcRule) {
        this.mdcRule = mdcRule;
    }

    public String getMdcRule() {
        return mdcRule;
    }

    public void setAdrgRule(String adrgRule) {
        this.adrgRule = adrgRule;
    }

    public String getAdrgRule() {
        return adrgRule;
    }

    public void setDrgRule(String drgRule) {
        this.drgRule = drgRule;
    }

    public String getDrgRule() {
        return drgRule;
    }

    public void setOpFlag(String opFlag) {
        this.opFlag = opFlag;
    }

    public String getOpFlag() {
        return opFlag;
    }

    public void setMccFlag(String mccFlag) {
        this.mccFlag = mccFlag;
    }

    public String getMccFlag() {
        return mccFlag;
    }

    public void setCcFlag(String ccFlag) {
        this.ccFlag = ccFlag;
    }

    public String getCcFlag() {
        return ccFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgGroupRuleId", getDrgGroupRuleId())
                .append("mdcCode", getMdcCode())
                .append("adrgCode", getAdrgCode())
                .append("drgCode", getDrgCode())
                .append("mdcRule", getMdcRule())
                .append("adrgRule", getAdrgRule())
                .append("drgRule", getDrgRule())
                .append("opFlag", getOpFlag())
                .append("mccFlag", getMccFlag())
                .append("ccFlag", getCcFlag())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

package com.org.dsmms.busi.attr.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 描述一个属性的属性值的范围对象 attr_restrict_value
 *
 * @author Captain
 * @date 2022-11-07
 */
public class AttrRestrictValue extends BaseEntity {

    /**
     * 属性约束值的主键
     */
    private Long restrictValueId;

    /**
     * 属性限制主键
     */
    @Excel(name = "属性限制主键")
    private Long restrictId;

    /**
     * 属性值标识
     */
    @Excel(name = "属性值标识")
    private Long attrValueId;

    /**
     * 适用区域标识
     */
    @Excel(name = "适用区域标识")
    private Long applyRegionId;

    public void setRestrictValueId(Long restrictValueId) {
        this.restrictValueId = restrictValueId;
    }

    public Long getRestrictValueId() {
        return restrictValueId;
    }

    public void setRestrictId(Long restrictId) {
        this.restrictId = restrictId;
    }

    public Long getRestrictId() {
        return restrictId;
    }

    public void setAttrValueId(Long attrValueId) {
        this.attrValueId = attrValueId;
    }

    public Long getAttrValueId() {
        return attrValueId;
    }

    public void setApplyRegionId(Long applyRegionId) {
        this.applyRegionId = applyRegionId;
    }

    public Long getApplyRegionId() {
        return applyRegionId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("restrictValueId" , getRestrictValueId())
                .append("restrictId" , getRestrictId())
                .append("attrValueId" , getAttrValueId())
                .append("applyRegionId" , getApplyRegionId())
                .append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .append("REMARK" , getRemark())
                .toString();
    }
}

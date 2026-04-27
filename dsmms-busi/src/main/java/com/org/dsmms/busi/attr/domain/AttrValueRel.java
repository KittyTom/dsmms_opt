package com.org.dsmms.busi.attr.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 属性值关联关系对象 attr_value_rel
 *
 * @author Captain
 * @date 2022-11-07
 */
public class AttrValueRel extends BaseEntity {
    /**
     * 记录属性值的主键
     */
    private Long attrValueRelId;

    /**
     * A端属性值标识
     */
    @Excel(name = "A端属性值标识")
    private Long aAttrValueId;

    /**
     * Z端属性值标识
     */
    @Excel(name = "Z端属性值标识")
    private Long zAttrValueId;

    /**
     * 转换类型，由Z属性值联动A属性值的方式类型，0 直接联动, -1表达控制A端的属性不可见；1表达控制A端的属性可见；-2表达控制A端的属性不可改；2表达控制A端的属性可改；3表达控制A端的属性必填
     */
    @Excel(name = "转换类型，由Z属性值联动A属性值的方式类型，0 直接联动, -1表达控制A端的属性不可见；1表达控制A端的属性可见；-2表达控制A端的属性不可改；2表达控制A端的属性可改；3表达控制A端的属性必填")
    private Long transType;

    /**
     * 是否默认，1 默认；0 不默认
     */
    @Excel(name = "是否默认，1 默认；0 不默认")
    private Long isDefault;

    /**
     * 被控制属性标识，与A_ATTR_VALUE_ID任意配置一个，标识被控制端
     */
    @Excel(name = "被控制属性标识，与A_ATTR_VALUE_ID任意配置一个，标识被控制端")
    private Long aAttrId;

    public void setAttrValueRelId(Long attrValueRelId) {
        this.attrValueRelId = attrValueRelId;
    }

    public Long getAttrValueRelId() {
        return attrValueRelId;
    }

    public void setaAttrValueId(Long aAttrValueId) {
        this.aAttrValueId = aAttrValueId;
    }

    public Long getaAttrValueId() {
        return aAttrValueId;
    }

    public void setzAttrValueId(Long zAttrValueId) {
        this.zAttrValueId = zAttrValueId;
    }

    public Long getzAttrValueId() {
        return zAttrValueId;
    }

    public void setTransType(Long transType) {
        this.transType = transType;
    }

    public Long getTransType() {
        return transType;
    }

    public void setIsDefault(Long isDefault) {
        this.isDefault = isDefault;
    }

    public Long getIsDefault() {
        return isDefault;
    }

    public void setaAttrId(Long aAttrId) {
        this.aAttrId = aAttrId;
    }

    public Long getaAttrId() {
        return aAttrId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("attrValueRelId" , getAttrValueRelId())
                .append("aAttrValueId" , getaAttrValueId())
                .append("zAttrValueId" , getzAttrValueId())
                .append("transType" , getTransType())
                .append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .append("REMARK" , getRemark())
                .append("isDefault" , getIsDefault())
                .append("aAttrId" , getaAttrId())
                .toString();
    }
}

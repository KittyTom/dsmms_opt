package com.org.dsmms.busi.attr.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 属性取值范围对象 attr_value
 *
 * @author Captain
 * @date 2022-11-07
 */
public class AttrValue extends BaseEntity {
    /**
     * 记录属性值的主键
     */
    private Long attrValueId;

    /**
     * 记录业务对象属性规格业务编码
     */
    @Excel(name = "记录业务对象属性规格业务编码")
    private Long attrId;

    /**
     *
     */
    @Excel(name = "")
        private String attrValueName;

    /**
     *
     */
    @Excel(name = "")
    private String attrValueDesc;

    /**
     * 记录属性值。
     */
    @Excel(name = "记录属性值。")
    private String attrValue;

    /**
     *
     */
    @Excel(name = "")
    private Long attrValueSort;

    /**
     * 外部属性值标识
     */
    @Excel(name = "外部属性值标识")
    private String extAttrValueId;

    /**
     * 第二种外部属性值标识
     */
    @Excel(name = "第二种外部属性值标识")
    private String grpAttrValueNbr;

    public void setAttrValueId(Long attrValueId) {
        this.attrValueId = attrValueId;
    }

    public Long getAttrValueId() {
        return attrValueId;
    }

    public void setAttrId(Long attrId) {
        this.attrId = attrId;
    }

    public Long getAttrId() {
        return attrId;
    }

    public void setAttrValueName(String attrValueName) {
        this.attrValueName = attrValueName;
    }

    public String getAttrValueName() {
        return attrValueName;
    }

    public void setAttrValueDesc(String attrValueDesc) {
        this.attrValueDesc = attrValueDesc;
    }

    public String getAttrValueDesc() {
        return attrValueDesc;
    }

    public void setAttrValue(String attrValue) {
        this.attrValue = attrValue;
    }

    public String getAttrValue() {
        return attrValue;
    }

    public void setAttrValueSort(Long attrValueSort) {
        this.attrValueSort = attrValueSort;
    }

    public Long getAttrValueSort() {
        return attrValueSort;
    }

    public void setExtAttrValueId(String extAttrValueId) {
        this.extAttrValueId = extAttrValueId;
    }

    public String getExtAttrValueId() {
        return extAttrValueId;
    }

    public void setGrpAttrValueNbr(String grpAttrValueNbr) {
        this.grpAttrValueNbr = grpAttrValueNbr;
    }

    public String getGrpAttrValueNbr() {
        return grpAttrValueNbr;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("attrValueId" , getAttrValueId())
                .append("attrId" , getAttrId())
                .append("attrValueName" , getAttrValueName())
                .append("attrValueDesc" , getAttrValueDesc())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("attrValue" , getAttrValue())
                .append("statusCd" , getStatusCd())
                .append("updateDate" , getUpdateDate())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("attrValueSort" , getAttrValueSort())
                .append("REMARK" , getRemark())
                .append("extAttrValueId" , getExtAttrValueId())
                .append("grpAttrValueNbr" , getGrpAttrValueNbr())
                .toString();
    }
}

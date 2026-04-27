package com.org.dsmms.busi.attr.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 属性配置信息对象 attr_spec
 *
 * @author Captain
 * @date 2022-11-07
 */
public class AttrSpec extends BaseEntity {
    /**
     * 记录属性的主键
     */
    private Long attrId;

    /**
     * 记录业务大类主键
     */
    @Excel(name = "记录业务大类主键")
    private Long busiTypeId;

    /**
     * 记录父级属性的标识
     */
    @Excel(name = "记录父级属性的标识")
    private Long parAttrId;

    /**
     * 记录属性编码
     */
    @Excel(name = "记录属性编码")
    private String attrNbr;

    /**
     * 记录属性名称
     */
    @Excel(name = "记录属性名称")
    private String attrName;

    /**
     * 记录属性备注
     */
    @Excel(name = "记录属性备注")
    private String attrDesc;

    /**
     * 记录属性规格默认取值
     */
    @Excel(name = "记录属性规格默认取值")
    private String defaultValue;

    /**
     * 记录属性规格取值范围之最小值
     */
    @Excel(name = "记录属性规格取值范围之最小值")
    private String valueFrom;

    /**
     *
     */
    @Excel(name = "")
    private String valueTo;

    /**
     * 记录属性值在业务对象实例中唯一。ATTR_NBR=SYS-0001
     */
    @Excel(name = "记录属性值在业务对象实例中唯一。ATTR_NBR=SYS-0001")
    private Long isUnique;

    /**
     * 记录是否可空
     */
    @Excel(name = "记录是否可空")
    private Long isNullable;

    /**
     * 记录属性值数据类型。ATTR_NBR=SYS-0002
     */
    @Excel(name = "记录属性值数据类型。ATTR_NBR=SYS-0002")
    private String attrValueDataType;

    /**
     * 记录是否动态属性，动态属性在横表，静态属性在纵表。ATTR_NBR=SYS-0001
     */
    @Excel(name = "记录是否动态属性，动态属性在横表，静态属性在纵表。ATTR_NBR=SYS-0001")
    private Long isDanyAttr;

    /**
     * 记录属性值类型.ATTR_NBR=SYS-0003
     */
    @Excel(name = "记录属性值类型.ATTR_NBR=SYS-0003")
    private String attrValueType;

    /**
     *
     */
    @Excel(name = "")
    private String attrFormat;

    /**
     * 记录属性规格值长度
     */
    @Excel(name = "记录属性规格值长度")
    private Long attrLength;

    /**
     * 属性的单位
     */
    @Excel(name = "属性的单位")
    private Long unitCd;

    /**
     * 外部属性标识
     */
    @Excel(name = "外部属性标识")
    private String extAttrId;

    /**
     * 第二种外部属性标识
     */
    @Excel(name = "第二种外部属性标识")
    private String grpAttrNbr;

    /**
     *
     */
    @Excel(name = "")
    private String formatMsg;

    /**
     * 本属性的属性值是否会联动其他属性（ATTR_VALUE_REL中的Z端有值）,1 表示存在；0或空表示不存在
     */
    @Excel(name = "本属性的属性值是否会联动其他属性" , readConverterExp = "A=TTR_VALUE_REL中的Z端有值")
    private String hasLinkCtrl;

    /**
     * 控制属性可改的特定权限控制，如果配置为非空，标识属性的变化要求员工有对应权限，否则不允许修改
     */
    @Excel(name = "控制属性可改的特定权限控制，如果配置为非空，标识属性的变化要求员工有对应权限，否则不允许修改")
    private String privCode;

    /**
     * 控制属性值要求在特殊数据维度范围，如果配置为非空，表示所选择的属性值必须在员工对应权限数据维度范围，否则不允许设置
     */
    @Excel(name = "控制属性值要求在特殊数据维度范围，如果配置为非空，表示所选择的属性值必须在员工对应权限数据维度范围，否则不允许设置")
    private String busiObjNbr;

    /**
     * 前台是否显示，ATTR_NBR=SYS-0001
     */
    @Excel(name = "前台是否显示，ATTR_NBR=SYS-0001")
    private Long showFlag;

    /**
     * 前台是否可修改，ATTR_NBR=SYS-0001
     */
    @Excel(name = "前台是否可修改，ATTR_NBR=SYS-0001")
    private Long modFlag;

    public void setAttrId(Long attrId) {
        this.attrId = attrId;
    }

    public Long getAttrId() {
        return attrId;
    }

    public void setBusiTypeId(Long busiTypeId) {
        this.busiTypeId = busiTypeId;
    }

    public Long getBusiTypeId() {
        return busiTypeId;
    }

    public void setParAttrId(Long parAttrId) {
        this.parAttrId = parAttrId;
    }

    public Long getParAttrId() {
        return parAttrId;
    }

    public void setAttrNbr(String attrNbr) {
        this.attrNbr = attrNbr;
    }

    public String getAttrNbr() {
        return attrNbr;
    }

    public void setAttrName(String attrName) {
        this.attrName = attrName;
    }

    public String getAttrName() {
        return attrName;
    }

    public void setAttrDesc(String attrDesc) {
        this.attrDesc = attrDesc;
    }

    public String getAttrDesc() {
        return attrDesc;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public void setValueFrom(String valueFrom) {
        this.valueFrom = valueFrom;
    }

    public String getValueFrom() {
        return valueFrom;
    }

    public void setValueTo(String valueTo) {
        this.valueTo = valueTo;
    }

    public String getValueTo() {
        return valueTo;
    }

    public void setIsUnique(Long isUnique) {
        this.isUnique = isUnique;
    }

    public Long getIsUnique() {
        return isUnique;
    }

    public void setIsNullable(Long isNullable) {
        this.isNullable = isNullable;
    }

    public Long getIsNullable() {
        return isNullable;
    }

    public void setAttrValueDataType(String attrValueDataType) {
        this.attrValueDataType = attrValueDataType;
    }

    public String getAttrValueDataType() {
        return attrValueDataType;
    }

    public void setIsDanyAttr(Long isDanyAttr) {
        this.isDanyAttr = isDanyAttr;
    }

    public Long getIsDanyAttr() {
        return isDanyAttr;
    }

    public void setAttrValueType(String attrValueType) {
        this.attrValueType = attrValueType;
    }

    public String getAttrValueType() {
        return attrValueType;
    }

    public void setAttrFormat(String attrFormat) {
        this.attrFormat = attrFormat;
    }

    public String getAttrFormat() {
        return attrFormat;
    }

    public void setAttrLength(Long attrLength) {
        this.attrLength = attrLength;
    }

    public Long getAttrLength() {
        return attrLength;
    }

    public void setUnitCd(Long unitCd) {
        this.unitCd = unitCd;
    }

    public Long getUnitCd() {
        return unitCd;
    }

    public void setExtAttrId(String extAttrId) {
        this.extAttrId = extAttrId;
    }

    public String getExtAttrId() {
        return extAttrId;
    }

    public void setGrpAttrNbr(String grpAttrNbr) {
        this.grpAttrNbr = grpAttrNbr;
    }

    public String getGrpAttrNbr() {
        return grpAttrNbr;
    }

    public void setFormatMsg(String formatMsg) {
        this.formatMsg = formatMsg;
    }

    public String getFormatMsg() {
        return formatMsg;
    }

    public void setHasLinkCtrl(String hasLinkCtrl) {
        this.hasLinkCtrl = hasLinkCtrl;
    }

    public String getHasLinkCtrl() {
        return hasLinkCtrl;
    }

    public void setPrivCode(String privCode) {
        this.privCode = privCode;
    }

    public String getPrivCode() {
        return privCode;
    }

    public void setBusiObjNbr(String busiObjNbr) {
        this.busiObjNbr = busiObjNbr;
    }

    public String getBusiObjNbr() {
        return busiObjNbr;
    }

    public void setShowFlag(Long showFlag) {
        this.showFlag = showFlag;
    }

    public Long getShowFlag() {
        return showFlag;
    }

    public void setModFlag(Long modFlag) {
        this.modFlag = modFlag;
    }

    public Long getModFlag() {
        return modFlag;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("attrId" , getAttrId())
                .append("busiTypeId" , getBusiTypeId())
                .append("parAttrId" , getParAttrId())
                .append("attrNbr" , getAttrNbr())
                .append("attrName" , getAttrName())
                .append("attrDesc" , getAttrDesc())
                .append("defaultValue" , getDefaultValue())
                .append("valueFrom" , getValueFrom())
                .append("valueTo" , getValueTo())
                .append("isUnique" , getIsUnique())
                .append("isNullable" , getIsNullable())
                .append("attrValueDataType" , getAttrValueDataType())
                .append("isDanyAttr" , getIsDanyAttr())
                .append("attrValueType" , getAttrValueType())
                .append("attrFormat" , getAttrFormat())
                .append("attrLength" , getAttrLength())
                .append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .append("REMARK" , getRemark())
                .append("unitCd" , getUnitCd())
                .append("extAttrId" , getExtAttrId())
                .append("grpAttrNbr" , getGrpAttrNbr())
                .append("formatMsg" , getFormatMsg())
                .append("hasLinkCtrl" , getHasLinkCtrl())
                .append("privCode" , getPrivCode())
                .append("busiObjNbr" , getBusiObjNbr())
                .append("showFlag" , getShowFlag())
                .append("modFlag" , getModFlag())
                .toString();
    }
}

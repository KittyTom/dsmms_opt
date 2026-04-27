package com.org.dsmms.busi.dip.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * DIP操作属性对象 opertion_attr
 *
 * @author Captain
 * @date 2022-11-11
 */
public class OpertionAttr extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long opertionAttrId;

    /**
     * 序号
     */
    @Excel(name = "序号")
    private String serialNo;

    /**
     * 操作编码
     */
    @Excel(name = "操作编码")
    private String operCode;

    /**
     * 操作名称
     */
    @Excel(name = "操作名称")
    private String operName;

    /**
     * 代码
     */
    @Excel(name = "代码")
    private String codeType;

    /**
     * 诊疗属性ID
     */
    @Excel(name = "诊疗属性ID")
    private String operAttrId;

    /**
     * 诊疗属性编码
     */
    @Excel(name = "诊疗属性编码")
    private String operAttrCode;

    /**
     * 诊疗属性名称
     */
    @Excel(name = "诊疗属性")
    private String operAttrName;

    /**
     * 诊治方式ID
     */
    @Excel(name = "诊治方式ID")
    private String operModeId;

    /**
     * 诊治方式编码
     */
    @Excel(name = "诊治方式编码")
    private String operModerCode;

    /**
     * 诊疗属性名称
     */
    @Excel(name = "诊治方式")
    private String operModeName;

    public void setOpertionAttrId(Long opertionAttrId) {
        this.opertionAttrId = opertionAttrId;
    }

    public Long getOpertionAttrId() {
        return opertionAttrId;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setOperCode(String operCode) {
        this.operCode = operCode;
    }

    public String getOperCode() {
        return operCode;
    }

    public void setOperName(String operName) {
        this.operName = operName;
    }

    public String getOperName() {
        return operName;
    }

    public void setCodeType(String codeType) {
        this.codeType = codeType;
    }

    public String getCodeType() {
        return codeType;
    }

    public void setOperAttrId(String operAttrId) {
        this.operAttrId = operAttrId;
    }

    public String getOperAttrId() {
        return operAttrId;
    }

    public void setOperAttrCode(String operAttrCode) {
        this.operAttrCode = operAttrCode;
    }

    public String getOperAttrCode() {
        return operAttrCode;
    }

    public void setOperAttrName(String operAttrName) {
        this.operAttrName = operAttrName;
    }

    public String getOperAttrName() {
        return operAttrName;
    }

    public void setOperModeId(String operModeId) {
        this.operModeId = operModeId;
    }

    public String getOperModeId() {
        return operModeId;
    }

    public void setOperModerCode(String operModerCode) {
        this.operModerCode = operModerCode;
    }

    public String getOperModerCode() {
        return operModerCode;
    }

    public void setOperModeName(String operModeName) {
        this.operModeName = operModeName;
    }

    public String getOperModeName() {
        return operModeName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("opertionAttrId", getOpertionAttrId())
                .append("serialNo", getSerialNo())
                .append("operCode", getOperCode())
                .append("operName", getOperName())
                .append("codeType", getCodeType())
                .append("operAttrId", getOperAttrId())
                .append("operAttrCode", getOperAttrCode())
                .append("operAttrName", getOperAttrName())
                .append("operModeId", getOperModeId())
                .append("operModerCode", getOperModerCode())
                .append("operModeName", getOperModeName())
                .append("statusCd", getStatusCd())
                .append("updateDate", getUpdateDate())
                .append("createDate", getCreateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页费用子项目信息对象 mdedrecords_fee_sub
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsFeeSub extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long mdedrecordsFeeSubId;

    /**
     * 病案首页基本信息表主键
     */
    @Excel(name = "病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 记录父项目主键
     */
    @Excel(name = "记录父项目主键")
    private Long parFeeSubId;

    /**
     * 住院费用项目排序
     */
    @Excel(name = "住院费用项目排序")
    private Long feeItemSort;

    /**
     * 住院费用
     */
    @Excel(name = "住院费用")
    private Long feeType;

    /**
     * 住院费用名称
     */
    @Excel(name = "住院费用名称")
    private Long feeTypeName;

    /**
     * 住院费用项目类型
     */
    @Excel(name = "住院费用项目类型")
    private Long feeItemType;

    /**
     * 住院费用类型名称
     */
    @Excel(name = "住院费用类型名称")
    private Long feeItemTypeName;

    /**
     * 住院费用项目ID
     */
    @Excel(name = "住院费用项目ID")
    private Long feeItemId;

    /**
     * 住院费用项目类型名称
     */
    @Excel(name = "住院费用项目类型名称")
    private Long feeItemName;

    /**
     * 住院费用金额
     */
    @Excel(name = "住院费用金额")
    private Long feeItemPrice;

    /**
     * 住院费用日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "住院费用日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date feeItemDate;

    /**
     * 是否有子项
     */
    @Excel(name = "是否有子项")
    private String huaeSub;

    public void setMdedrecordsFeeSubId(Long mdedrecordsFeeSubId) {
        this.mdedrecordsFeeSubId = mdedrecordsFeeSubId;
    }

    public Long getMdedrecordsFeeSubId() {
        return mdedrecordsFeeSubId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setParFeeSubId(Long parFeeSubId) {
        this.parFeeSubId = parFeeSubId;
    }

    public Long getParFeeSubId() {
        return parFeeSubId;
    }

    public void setFeeItemSort(Long feeItemSort) {
        this.feeItemSort = feeItemSort;
    }

    public Long getFeeItemSort() {
        return feeItemSort;
    }

    public void setFeeType(Long feeType) {
        this.feeType = feeType;
    }

    public Long getFeeType() {
        return feeType;
    }

    public void setFeeTypeName(Long feeTypeName) {
        this.feeTypeName = feeTypeName;
    }

    public Long getFeeTypeName() {
        return feeTypeName;
    }

    public void setFeeItemType(Long feeItemType) {
        this.feeItemType = feeItemType;
    }

    public Long getFeeItemType() {
        return feeItemType;
    }

    public void setFeeItemTypeName(Long feeItemTypeName) {
        this.feeItemTypeName = feeItemTypeName;
    }

    public Long getFeeItemTypeName() {
        return feeItemTypeName;
    }

    public void setFeeItemId(Long feeItemId) {
        this.feeItemId = feeItemId;
    }

    public Long getFeeItemId() {
        return feeItemId;
    }

    public void setFeeItemName(Long feeItemName) {
        this.feeItemName = feeItemName;
    }

    public Long getFeeItemName() {
        return feeItemName;
    }

    public void setFeeItemPrice(Long feeItemPrice) {
        this.feeItemPrice = feeItemPrice;
    }

    public Long getFeeItemPrice() {
        return feeItemPrice;
    }

    public void setFeeItemDate(Date feeItemDate) {
        this.feeItemDate = feeItemDate;
    }

    public Date getFeeItemDate() {
        return feeItemDate;
    }

    public void setHuaeSub(String huaeSub) {
        this.huaeSub = huaeSub;
    }

    public String getHuaeSub() {
        return huaeSub;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsFeeSubId", getMdedrecordsFeeSubId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("parFeeSubId", getParFeeSubId())
                .append("feeItemSort", getFeeItemSort())
                .append("feeType", getFeeType())
                .append("feeTypeName", getFeeTypeName())
                .append("feeItemType", getFeeItemType())
                .append("feeItemTypeName", getFeeItemTypeName())
                .append("feeItemId", getFeeItemId())
                .append("feeItemName", getFeeItemName())
                .append("feeItemPrice", getFeeItemPrice())
                .append("feeItemDate", getFeeItemDate())
                .append("huaeSub", getHuaeSub())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}

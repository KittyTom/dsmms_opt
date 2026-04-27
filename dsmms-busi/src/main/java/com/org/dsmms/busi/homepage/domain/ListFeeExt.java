package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 收费明细扩展对象 list_fee_ext
 *
 * @author Captain
 * @date 2023-01-05
 */
@ApiModel("收费明细扩展对象")
public class ListFeeExt extends BaseEntity {

    /**
     * 记录主键
     */
    private Long listFeeExtId;

    /**
     * 记录收费明细表主键
     */
    @ApiModelProperty("记录收费明细表主键")
    private Long listFeeId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    private String admissionNo;

    /**
     * 甲类费用合计
     */
    @ApiModelProperty("甲类费用合计")
    private BigDecimal itemClaaSumfee;

    /**
     * 乙类金额合计
     */
    @ApiModelProperty("乙类金额合计")
    private BigDecimal itemClabAmt;

    /**
     * 全自费金额
     */
    @ApiModelProperty("全自费金额")
    private BigDecimal itemFulamtOwnpayAmt;

    /**
     * 全自费金额
     */
    @ApiModelProperty("全自费金额")
    private BigDecimal itemOwnpayAmt;

    /**
     * 单病种代码
     */
    @ApiModelProperty("单病种代码")
    private String sindiseCodeCode;

    /**
     * 单病种代码名称
     */
    @ApiModelProperty("单病种代码名称")
    private String sindiseCodeName;

    /**
     * 日间手术代码
     */
    @ApiModelProperty("日间手术代码")
    private String daysrgCodeCode;

    /**
     * 日间手术代码名称
     */
    @ApiModelProperty("日间手术代码名称")
    private String daysrgCodeName;

    /**
     * 甲类费用合计
     */
    @ApiModelProperty("甲类费用合计")
    private BigDecimal itemClaaAmt;

    /**
     * 项目其他金额
     */
    @ApiModelProperty("项目其他金额")
    private BigDecimal itemOthAmt;

    /**
     * 备份金额
     */
    @ApiModelProperty("")
    private BigDecimal backAmount;

    /**
     * 备份金额1
     */
    @ApiModelProperty("")
    private BigDecimal backAmountSt;

    /**
     * 备份金额2
     */
    @ApiModelProperty("")
    private BigDecimal backAmountNd;

    /**
     * 备份金额3
     */
    @ApiModelProperty("")
    private BigDecimal backAmountRd;

    /**
     * 备份字段
     */
    @ApiModelProperty("")
    private String backCode;

    /**
     * 备份字段1
     */
    @ApiModelProperty("")
    private String backCodeSt;

    /**
     * 备份字段2
     */
    @ApiModelProperty("")
    private String backCodeNd;

    /**
     * 备份字段3
     */
    @ApiModelProperty("")
    private String backCodeRd;

    /**
     * 备份时间字段
     */
    @ApiModelProperty("")
    private Date backDate;

    /**
     * 备份时间字段1
     */
    private Date backDateSt;

    /**
     * 备份时间字段2
     */
    private Date backDateNd;

    /**
     * 备份时间字段3
     */
    private Date backDateRd;


    public void setListFeeExtId(Long listFeeExtId) {
        this.listFeeExtId = listFeeExtId;
    }

    public Long getListFeeExtId() {
        return listFeeExtId;
    }

    public void setListFeeId(Long listFeeId) {
        this.listFeeId = listFeeId;
    }

    public Long getListFeeId() {
        return listFeeId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setItemClaaSumfee(BigDecimal itemClaaSumfee) {
        this.itemClaaSumfee = itemClaaSumfee;
    }

    public BigDecimal getItemClaaSumfee() {
        return itemClaaSumfee;
    }

    public void setItemClabAmt(BigDecimal itemClabAmt) {
        this.itemClabAmt = itemClabAmt;
    }

    public BigDecimal getItemClabAmt() {
        return itemClabAmt;
    }

    public void setItemFulamtOwnpayAmt(BigDecimal itemFulamtOwnpayAmt) {
        this.itemFulamtOwnpayAmt = itemFulamtOwnpayAmt;
    }

    public BigDecimal getItemFulamtOwnpayAmt() {
        return itemFulamtOwnpayAmt;
    }

    public void setItemOwnpayAmt(BigDecimal itemOwnpayAmt) {
        this.itemOwnpayAmt = itemOwnpayAmt;
    }

    public BigDecimal getItemOwnpayAmt() {
        return itemOwnpayAmt;
    }

    public void setSindiseCodeCode(String sindiseCodeCode) {
        this.sindiseCodeCode = sindiseCodeCode;
    }

    public String getSindiseCodeCode() {
        return sindiseCodeCode;
    }

    public void setSindiseCodeName(String sindiseCodeName) {
        this.sindiseCodeName = sindiseCodeName;
    }

    public String getSindiseCodeName() {
        return sindiseCodeName;
    }

    public void setDaysrgCodeCode(String daysrgCodeCode) {
        this.daysrgCodeCode = daysrgCodeCode;
    }

    public String getDaysrgCodeCode() {
        return daysrgCodeCode;
    }

    public void setDaysrgCodeName(String daysrgCodeName) {
        this.daysrgCodeName = daysrgCodeName;
    }

    public String getDaysrgCodeName() {
        return daysrgCodeName;
    }

    public void setItemClaaAmt(BigDecimal itemClaaAmt) {
        this.itemClaaAmt = itemClaaAmt;
    }

    public BigDecimal getItemClaaAmt() {
        return itemClaaAmt;
    }

    public void setItemOthAmt(BigDecimal itemOthAmt) {
        this.itemOthAmt = itemOthAmt;
    }

    public BigDecimal getItemOthAmt() {
        return itemOthAmt;
    }

    public void setBackAmount(BigDecimal backAmount) {
        this.backAmount = backAmount;
    }

    public BigDecimal getBackAmount() {
        return backAmount;
    }

    public void setBackAmountSt(BigDecimal backAmountSt) {
        this.backAmountSt = backAmountSt;
    }

    public BigDecimal getBackAmountSt() {
        return backAmountSt;
    }

    public void setBackAmountNd(BigDecimal backAmountNd) {
        this.backAmountNd = backAmountNd;
    }

    public BigDecimal getBackAmountNd() {
        return backAmountNd;
    }

    public void setBackAmountRd(BigDecimal backAmountRd) {
        this.backAmountRd = backAmountRd;
    }

    public BigDecimal getBackAmountRd() {
        return backAmountRd;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackCodeSt(String backCodeSt) {
        this.backCodeSt = backCodeSt;
    }

    public String getBackCodeSt() {
        return backCodeSt;
    }

    public void setBackCodeNd(String backCodeNd) {
        this.backCodeNd = backCodeNd;
    }

    public String getBackCodeNd() {
        return backCodeNd;
    }

    public void setBackCodeRd(String backCodeRd) {
        this.backCodeRd = backCodeRd;
    }

    public String getBackCodeRd() {
        return backCodeRd;
    }

    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    public Date getBackDate() {
        return backDate;
    }

    public void setBackDateSt(Date backDateSt) {
        this.backDateSt = backDateSt;
    }

    public Date getBackDateSt() {
        return backDateSt;
    }

    public void setBackDateNd(Date backDateNd) {
        this.backDateNd = backDateNd;
    }

    public Date getBackDateNd() {
        return backDateNd;
    }

    public void setBackDateRd(Date backDateRd) {
        this.backDateRd = backDateRd;
    }

    public Date getBackDateRd() {
        return backDateRd;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("listFeeExtId" , getListFeeExtId())
                .append("listFeeId" , getListFeeId())
                .append("admissionNo" , getAdmissionNo())
                .append("itemClaaSumfee" , getItemClaaSumfee())
                .append("itemClabAmt" , getItemClabAmt())
                .append("itemFulamtOwnpayAmt" , getItemFulamtOwnpayAmt())
                .append("itemOwnpayAmt" , getItemOwnpayAmt())
                .append("sindiseCodeCode" , getSindiseCodeCode())
                .append("sindiseCodeName" , getSindiseCodeName())
                .append("daysrgCodeCode" , getDaysrgCodeCode())
                .append("daysrgCodeName" , getDaysrgCodeName())
                .append("itemClaaAmt" , getItemClaaAmt())
                .append("itemOthAmt" , getItemOthAmt())
                .append("backAmount" , getBackAmount())
                .append("backAmountSt" , getBackAmountSt())
                .append("backAmountNd" , getBackAmountNd())
                .append("backAmountRd" , getBackAmountRd())
                .append("backCode" , getBackCode())
                .append("backCodeSt" , getBackCodeSt())
                .append("backCodeNd" , getBackCodeNd())
                .append("backCodeRd" , getBackCodeRd())
                .append("backDate" , getBackDate())
                .append("backDateSt" , getBackDateSt())
                .append("backDateNd" , getBackDateNd())
                .append("backDateRd" , getBackDateRd())
                .append("createDate" , getCreateDate())
                .append("updateDate" , getUpdateDate())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .toString();
    }
}

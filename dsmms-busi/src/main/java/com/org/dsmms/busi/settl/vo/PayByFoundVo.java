package com.org.dsmms.busi.settl.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.busi.homepage.vo.exc.ListFeeExtExc;
import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-02-22 14:07
 * @Describe
 */
public class PayByFoundVo {
    /**
     * 数据行唯一记录
     */
    private Long listFeeId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    @Excel(name = "就诊流水号")
    private String admissionNo;

    /**
     * 结算日期
     */
    @ApiModelProperty("结算日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结算日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date BILLDATE;

    /**
     * 交易流水号（就诊流水号）
     */
    @ApiModelProperty("交易流水号（就诊流水号）")
    @Excel(name = "交易流水号", readConverterExp = "就=诊流水号")
    private String PID;

    /**
     * 产品类型（0：药品，1：项目）
     */
    @ApiModelProperty("产品类型（0：药品，1：项目）")
    @Excel(name = "产品类型", readConverterExp = "0=：药品，1：项目")
    private String ptype;

    /**
     * 费用类型名称
     */
    @ApiModelProperty("费用类型名称")
    @Excel(name = "费用类型名称")
    private String feeType;

    /**
     * 服务日期
     */
    @ApiModelProperty("服务日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "服务日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date itemDate;

    /**
     * 项目ID
     */
    @ApiModelProperty(" 项目ID")
    @Excel(name = "项目ID")
    private String itemId;

    /**
     * 项目名称
     */
    @ApiModelProperty(" 项目名称")
    @Excel(name = "项目名称")
    private String itemName;

    /**
     * 项目类型ID（如A、B）
     */
    @ApiModelProperty("项目类型ID（如A、B）")
    @Excel(name = "项目类型ID", readConverterExp = "如=A、B")
    private String itemTypeId;

    /**
     * 项目类型名称（如：手术费、西药费、检查费···）
     */
    @ApiModelProperty("项目类型名称（如：手术费、西药费、检查费···）")
    @Excel(name = "项目类型名称", readConverterExp = "如=：手术费、西药费、检查费···")
    private String itemTypeName;

    /**
     * 单价
     */
    @ApiModelProperty("单价")
    @Excel(name = "单价")
    private BigDecimal PRICE;

    /**
     * 数量
     */
    @ApiModelProperty("数量")
    @Excel(name = "数量")
    private Integer NUMBERS;

    /**
     * 总费用
     */
    @ApiModelProperty("总费用")
    @Excel(name = "总费用")
    private BigDecimal costs;

    @ApiModelProperty("医保统筹支付、个人支付、其他支付")
    private String fundPayType;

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

    public void setPID(String PID) {
        this.PID = PID;
    }

    public String getPID() {
        return PID;
    }

    public Date getBILLDATE() {
        return BILLDATE;
    }

    public void setBILLDATE(Date BILLDATE) {
        this.BILLDATE = BILLDATE;
    }



    public void setItemDate(Date itemDate) {
        this.itemDate = itemDate;
    }

    public Date getItemDate() {
        return itemDate;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setItemTypeId(String itemTypeId) {
        this.itemTypeId = itemTypeId;
    }

    public String getItemTypeId() {
        return itemTypeId;
    }

    public void setItemTypeName(String itemTypeName) {
        this.itemTypeName = itemTypeName;
    }

    public String getItemTypeName() {
        return itemTypeName;
    }

    public BigDecimal getPRICE() {
        return PRICE;
    }

    public void setPRICE(BigDecimal PRICE) {
        this.PRICE = PRICE;
    }

    public Integer getNUMBERS() {
        return NUMBERS;
    }

    public void setNUMBERS(Integer NUMBERS) {
        this.NUMBERS = NUMBERS;
    }

    public String getPtype() {
        return ptype;
    }

    public void setPtype(String ptype) {
        this.ptype = ptype;
    }

    public String getFeeType() {
        return feeType;
    }

    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    public BigDecimal getCosts() {
        return costs;
    }

    public void setCosts(BigDecimal costs) {
        this.costs = costs;
    }

    public String getFundPayType() {
        return fundPayType;
    }

    public void setFundPayType(String fundPayType) {
        this.fundPayType = fundPayType;
    }

    @Override
    public String toString() {
        return "PayByFoundVo{" +
                "listFeeId=" + listFeeId +
                ", admissionNo='" + admissionNo + '\'' +
                ", BILLDATE=" + BILLDATE +
                ", PID='" + PID + '\'' +
                ", Ptype='" + ptype + '\'' +
                ", feeType='" + feeType + '\'' +
                ", itemDate=" + itemDate +
                ", itemId='" + itemId + '\'' +
                ", itemName='" + itemName + '\'' +
                ", itemTypeId='" + itemTypeId + '\'' +
                ", itemTypeName='" + itemTypeName + '\'' +
                ", PRICE=" + PRICE +
                ", NUMBERS=" + NUMBERS +
                ", costs=" + costs +
                ", fundPayType='" + fundPayType + '\'' +
                '}';
    }
}

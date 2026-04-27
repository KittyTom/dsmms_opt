package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

import java.math.BigDecimal;

/**
 * 结算点值费率对象 settle_ratio_dict
 *
 * @author Captain
 * @date 2022-11-26
 */
public class SettleRatioDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long settleRatioDictId;

    /**
     * 结算方式主键
     */
    private Long settleDictId;

    /**
     * 结算方式编码
     */

    private String settleCode;

    /**
     * 结算方式编码名称
     */
    @Excel(name = "*结算方式（根据当地结算方式选择）")
    private String settleName;

    /**
     * 结算预估点值类型
     */
    private String settleRatioType;

    /**
     * 结算预估点值
     */
    @Excel(name = "*医保反馈点值（费率）")
    private BigDecimal settleRatio;

    /**
     * 结算预估点值2
     */
    private String settleRatioNd;

    /**
     * 年度
     */
    @Excel(name = "*年度")
    private String settleRatioYear;

    /**
     * 月份
     */
    @Excel(name = "*月份")
    private String settleRatioMonth;

    /**
     * 基金类型主键
     */
    private Long funcTypeDictId;
    /**
     * 基金类型编码
     */
    private String fundTypeCode;

    /**
     * 基金类型名称编码
     */
    @Excel(name = "*基金类型")
    private String funTypeName;

    public void setSettleRatioDictId(Long settleRatioDictId) {
        this.settleRatioDictId = settleRatioDictId;
    }

    public Long getSettleRatioDictId() {
        return settleRatioDictId;
    }

    public void setSettleDictId(Long settleDictId) {
        this.settleDictId = settleDictId;
    }

    public Long getSettleDictId() {
        return settleDictId;
    }

    public void setSettleCode(String settleCode) {
        this.settleCode = settleCode;
    }

    public String getSettleCode() {
        return settleCode;
    }

    public void setSettleRatioType(String settleRatioType) {
        this.settleRatioType = settleRatioType;
    }

    public String getSettleRatioType() {
        return settleRatioType;
    }

    public BigDecimal getSettleRatio() {
        return settleRatio;
    }

    public void setSettleRatio(BigDecimal settleRatio) {
        this.settleRatio = settleRatio;
    }

    public void setSettleRatioNd(String settleRatioNd) {
        this.settleRatioNd = settleRatioNd;
    }

    public String getSettleRatioNd() {
        return settleRatioNd;
    }

    public void setSettleRatioYear(String settleRatioYear) {
        this.settleRatioYear = settleRatioYear;
    }

    public String getSettleRatioYear() {
        return settleRatioYear;
    }

    public void setSettleRatioMonth(String settleRatioMonth) {
        this.settleRatioMonth = settleRatioMonth;
    }

    public String getSettleRatioMonth() {
        return settleRatioMonth;
    }

    public void setFuncTypeDictId(Long funcTypeDictId) {
        this.funcTypeDictId = funcTypeDictId;
    }

    public Long getFuncTypeDictId() {
        return funcTypeDictId;
    }

    public void setFundTypeCode(String fundTypeCode) {
        this.fundTypeCode = fundTypeCode;
    }

    public String getFundTypeCode() {
        return fundTypeCode;
    }

    public String getFunTypeName() {
        return funTypeName;
    }

    public void setFunTypeName(String funTypeName) {
        this.funTypeName = funTypeName;
    }

    public String getSettleName() {
        return settleName;
    }

    public void setSettleName(String settleName) {
        this.settleName = settleName;
    }

    @Override
    public String toString() {
        return "SettleRatioDict{" +
                "settleRatioDictId=" + settleRatioDictId +
                ", settleDictId=" + settleDictId +
                ", settleCode='" + settleCode + '\'' +
                ", settleRatioType='" + settleRatioType + '\'' +
                ", settleRatio='" + settleRatio + '\'' +
                ", settleRatioNd='" + settleRatioNd + '\'' +
                ", settleRatioYear='" + settleRatioYear + '\'' +
                ", settleRatioMonth='" + settleRatioMonth + '\'' +
                ", funcTypeDictId=" + funcTypeDictId +
                ", fundTypeCode='" + fundTypeCode + '\'' +
                ", funTypeName='" + funTypeName + '\'' +
                ", settleName='" + settleName + '\'' +
                '}';
    }
}

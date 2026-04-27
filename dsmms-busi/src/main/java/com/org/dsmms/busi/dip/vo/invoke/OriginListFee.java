package com.org.dsmms.busi.dip.vo.invoke;

/**
 * @author 不知名小卒
 * @create 2023-09-18 18:13
 * @Describe
 */
public class OriginListFee {

    private Long totalAmount;
    private Long fundedIncomeAmount;

    public Long getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Long totalAmount) {
        this.totalAmount = totalAmount;
    }

    public Long getFundedIncomeAmount() {
        return fundedIncomeAmount;
    }

    public void setFundedIncomeAmount(Long fundedIncomeAmount) {
        this.fundedIncomeAmount = fundedIncomeAmount;
    }
}

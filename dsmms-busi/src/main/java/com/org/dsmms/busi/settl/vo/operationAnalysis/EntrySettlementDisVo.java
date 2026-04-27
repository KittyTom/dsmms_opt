package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-02 10:32
 * @Describe 入组结算分布视图
 */
@Data
public class EntrySettlementDisVo {

    //住院总费用（万元）
    @ApiModelProperty("住院总费用（万元）")
    private BigDecimal totalAmount;
    //住院总费用（万元）环比
    @ApiModelProperty("环比")
    private Double totalAmountMoMPercentage;
    //住院总费用（万元）同比
    @ApiModelProperty("同比")
    private Double totalAmountYoYPercentage;

    //模拟收入变化总费用（万元）
    @ApiModelProperty("模拟收入变化总费用（万元）")
    private BigDecimal poolOfIncomeChange;
    //模拟收入变化总费用（万元）环比
    @ApiModelProperty("环比")
    private Double poolOfIncomeChangeMoMPercentage;
    //模拟收入变化总费用（万元）同比
    @ApiModelProperty("同比")
    private Double poolOfIncomeChangeYoYPercentage;

    //模拟统筹基金收入总费用（万元）
    @ApiModelProperty("模拟统筹基金收入总费用（万元）")
    private BigDecimal dipPlanAsWholeAmount;
    //模拟统筹基金收入总费用（万元）环比
    @ApiModelProperty("环比")
    private Double dipPlanAsWholeAmountMoMPercentage;
    //模拟统筹基金收入总费用（万元）同比
    @ApiModelProperty("同比")
    private Double dipPlanAsWholeAmountYoYPercentage;

    //按项目支付部分总费用（万元）
        @ApiModelProperty("按项目支付部分总费用（万元）")
    private BigDecimal groupActualAmount;
    //按项目支付部分总费用（万元）环比
    @ApiModelProperty("环比")
    private Double groupActualMoMPercentage;
    //按项目支付部分总费用（万元）同比
    @ApiModelProperty("同比")
    private Double groupActualYoYPercentage;

    //平均住院日（院内）
    @ApiModelProperty("平均住院日（院内）")
    private BigDecimal hospDayAv;
    //平均住院日（院内环比
    @ApiModelProperty("环比")
    private Double hospDayAvMoMPercentage;
    //平均住院日（院内同比
    @ApiModelProperty("同比")
    private Double hospDayAvYoYPercentage;

    //例均住院费用（院内）
    @ApiModelProperty("例均住院费用（院内）")
    private BigDecimal hosExpensesAv;
    //例均住院费用（院内）环比
    @ApiModelProperty("环比")
    private Double hosExpensesAvMoMPercentage;
    //例均住院费用（院内）同比
    @ApiModelProperty("同比")
    private Double hosExpensesAvYoYPercentage;

    //模拟亏损部分病例总数
    @ApiModelProperty("模拟亏损部分病例总数")
    private Integer lossMedicalNumber;
    //模拟亏损部分病例总数环比
    @ApiModelProperty("环比")
    private Double lossMedicalNumMoMPercentage;
    //模拟亏损部分病例总数同比
    @ApiModelProperty("同比")
    private Double lossMedicalNumYoYPercentage;

    //模拟亏损部分总费用（万元）
    @ApiModelProperty("模拟亏损部分总费用（万元）")
    private BigDecimal lossMedicalAmount;
    //模拟亏损部分总费用（万元）环比
    @ApiModelProperty("环比")
    private Double lossMedicalAmMoMPercentage;
    //模拟亏损部分总费用（万元）同比
    @ApiModelProperty("同比")
    private Double lossMedicalAmYoYPercentage;

}

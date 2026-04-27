package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-02 10:32
 * @Describe 入组结算分布视图, 绩效评价专用
 */
@Data
public class EntrySettlementDisPerVo {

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


}

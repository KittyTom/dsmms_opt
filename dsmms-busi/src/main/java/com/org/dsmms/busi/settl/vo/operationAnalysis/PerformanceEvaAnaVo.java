package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-02 11:53
 * @Describe 绩效评价分析模块视图
 */
@Data
@ApiModel("绩效评价分析模块视图")
public class PerformanceEvaAnaVo {
    //出院病例总数
    @ApiModelProperty("出院病例总数")
    private Integer dischargeNumber;
    //出院病历环比
    @ApiModelProperty("出院病历环比")
    private Double dischargeMoMPercentage;
    //出院病历同比
    @ApiModelProperty("出院病历同比")
    private Double dischargeYoYPercentage;
    //入组病例总数
    @ApiModelProperty("入组病例总数")
    private Integer normalCaseNumber;
    //入组病例总数环比
    @ApiModelProperty("入组病例总数环比")
    private Double normalCaseMoMPercentage;
    //入组病例总数同比
    @ApiModelProperty("入组病例总数同比")
    private Double normalCaseYoYPercentage;
    //总RW
    @ApiModelProperty("总RW")
    private BigDecimal rwTotal;
    //总RW环比
    @ApiModelProperty("总RW环比")
    private Double rwTotalMoMPercentage;
    //总RW同比
    @ApiModelProperty("总RW同比")
    private Double rwTotalYoYPercentage;
    //病例组合指数（CMI）
    @ApiModelProperty("病例组合指数（CMI）")
    private BigDecimal CMIIndex;
    //病例组合指数（CMI）环比
    @ApiModelProperty("病例组合指数（CMI）环比")
    private Double CMIIndexMoMPercentage;
    //病例组合指数（CMI）同比
    @ApiModelProperty("病例组合指数（CMI）同比")
    private Double CMIIndexYoYPercentage;
    //住院总费用（万元）
    @ApiModelProperty("住院总费用（万元）")
    private BigDecimal totalAmount;
    //住院总费用（万元）环比
    @ApiModelProperty("环比")
    private Double totalAmountMoMPercentage;
    //住院总费用（万元）同比
    @ApiModelProperty("同比")
    private Double totalAmountYoYPercentage;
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
    //模拟收入变化总费用（万元）
    @ApiModelProperty("模拟收入变化总费用（万元）")
    private BigDecimal poolOfIncomeChange;
    //模拟收入变化总费用（万元）环比
    @ApiModelProperty("环比")
    private Double poolOfIncomeChangeMoMPercentage;
    //模拟收入变化总费用（万元）同比
    @ApiModelProperty("同比")
    private Double poolOfIncomeChangeYoYPercentage;

}

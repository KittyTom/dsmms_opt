package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-02 10:29
 * @Describe 分组入组分布视图
 */
@ApiModel("分组入组分布视图")
@Data
public class GroupEntryDisVo {
    //出院病例总数
    @ApiModelProperty("出院病例总数")
    private Integer dischargeNumber;
    //出院病历环比
    @ApiModelProperty("出院病历环比")
    private Double dischargeMoMPercentage;
    //出院病历同比
    @ApiModelProperty("出院病历同比")
    private Double dischargeYoYPercentage;
    //医保病例总数
    @ApiModelProperty("医保病例总数")
    private Integer medicalHomepageNumber;
    //医保病例总数
    @ApiModelProperty("医保病例总数环比")
    private Double medicalHomepageMoMPercentage;
    //医保病例总数
    @ApiModelProperty("医保病例总数同比")
    private Double medicalHomepageYoYPercentage;
    //入组病例总数
    @ApiModelProperty("入组病例总数")
    private Integer normalCaseNumber;
    //入组病例总数环比
    @ApiModelProperty("入组病例总数环比")
    private Double normalCaseMoMPercentage;
    //入组病例总数同比
    @ApiModelProperty("入组病例总数同比")
    private Double normalCaseYoYPercentage;
    //入组率
    @ApiModelProperty("入组率")
    private BigDecimal enrollmentRate;
    //入组率环比
    @ApiModelProperty("入组率环比")
    private Double enrollmentMoMPercentage;
    //入组率同比
    @ApiModelProperty("入组率同比")
    private Double enrollmentYoYPercentage;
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

    //00&QY组病例总数
    @ApiModelProperty("00&QY组病例总数")
    private Integer QYAnd00Number;
    //00&QY组病例总数环比
    @ApiModelProperty("00&QY组病例总数环比")
    private Double QYAnd00MoMPercentage;
    //00&QY组病例总数同比
    @ApiModelProperty("00&QY组病例总数同比")
    private Double QYAnd00YoYPercentage;
    //按项目支付部分病例总数
    @ApiModelProperty("按项目支付部分病例总数")
    private Integer groupActualNumber;
    //按项目支付部分病例总数环比
    @ApiModelProperty("按项目支付部分病例总数环比")
    private Double groupActualMoMPercentage;
    //按项目支付部分病例总数同比
    @ApiModelProperty("按项目支付部分病例总数同比")
    private Double groupActualYoYPercentage;
}

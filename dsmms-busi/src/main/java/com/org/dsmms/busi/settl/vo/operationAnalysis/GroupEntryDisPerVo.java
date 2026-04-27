package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-02 10:29
 * @Describe 分组入组分布视图, 绩效专用
 */
@ApiModel("分组入组分布视图")
@Data
public class GroupEntryDisPerVo {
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
}

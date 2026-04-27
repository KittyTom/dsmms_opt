package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-06 11:32
 * @Describe
 */
@ApiModel("住院费用构成趋势图")
@Data
public class HosCostCompositionTrendVo {

    @ApiModelProperty("时间字段")
    private String dateStr;

    @ApiModelProperty("诊疗费用")
    private BigDecimal diagnosisCost;

    @ApiModelProperty("药品费用")
    private BigDecimal drugCost;

    @ApiModelProperty("耗材费用")
    private BigDecimal consumablesCost;

}

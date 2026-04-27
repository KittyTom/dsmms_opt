package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-06 9:56
 * @Describe 住院费用构成
 */
@Data
@ApiModel("住院费用构成分布图")
public class HosCostCompositionDisVo {

    @ApiModelProperty("时间字段")
    private String dateStr;
    @ApiModelProperty("诊疗费用")
    private BigDecimal diagnosisCost;
    @ApiModelProperty("诊疗费用占比")
    private Double diagnosisCostProportion;
    @ApiModelProperty("药品费用")
    private BigDecimal drugCost;
    @ApiModelProperty("药品费用占比")
    private Double drugCostProportion;
    @ApiModelProperty("耗材费用")
    private BigDecimal consumablesCost;
    @ApiModelProperty("耗材费用占比")
    private Double consumablesCostProportion;
}

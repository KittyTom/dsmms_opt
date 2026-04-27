package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-06 11:55
 * @Describe 药品、耗材费用占比图
 */
@Data
@ApiModel("药品、耗材费用占比")
public class MedicalCostVo {
    @ApiModelProperty("时间字段")
    private String dateStr;

    @ApiModelProperty("药品费用占比")
    private Double MedicalCostProportion;

    @ApiModelProperty("耗材费用占比")
    private Double ConsumablesCostProportion;
}

package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-06 9:45
 * @Describe 模拟收入变化图
 */
@Data
@ApiModel("模拟收入变化图")
public class IncomeChangeSimVo {

    @ApiModelProperty("时间字段")
    private String dateStr;

    @ApiModelProperty("超支结余金额")
    private BigDecimal overdraftBalance;

    @ApiModelProperty("超出金额")
    private BigDecimal exceededAmount;
}

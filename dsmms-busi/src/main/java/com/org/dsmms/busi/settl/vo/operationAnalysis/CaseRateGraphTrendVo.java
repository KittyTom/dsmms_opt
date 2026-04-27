package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2023-11-06 11:42
 * @Describe高、低、正常倍率等病例数趋势图
 */
@Data
@ApiModel("高、低、正常倍率等病例数趋势图")
public class CaseRateGraphTrendVo {

    @ApiModelProperty("时间字段")
    private String dateStr;

    @ApiModelProperty("高倍率病例数")
    private Integer highCaseNumber;


    @ApiModelProperty("正常倍率病例数")
    private Integer normalCaseNumber;


    @ApiModelProperty("低倍率病例数")
    private Integer lowCaseNumber;

}

package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-10 13:18
 * @Describe 时间 / 费用消耗指数图
 */
@ApiModel("时间 / 费用消耗指数图")
@Data
public class PerformanceDisVo {
    //出院时间
    @ApiModelProperty("出院时间")
    private String dateStr;
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("科室名称")
    private String deptName;
    //入组病例数
    @ApiModelProperty("入组病例数")
    private Integer inGroupNum;
    //费用消耗指数
    @ApiModelProperty("费用消耗指数")
    private BigDecimal feeCostIndex;
    //费用消耗指数平均
    @ApiModelProperty("费用消耗指数平均")
    private Double feeCostComWithAve;
    //时间消耗指数
    @ApiModelProperty("时间消耗指数")
    private BigDecimal timeCostIndex;
    //时间消耗指数平均
    @ApiModelProperty("时间消耗指数平均")
    private Double timeCostComWithAve;
}

package com.org.dsmms.busi.settl.vo.operationAnalysis;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-21 15:22
 * @Describe
 */
@Data
@ApiModel("例均费用和XX的图")
public class AveCostAndVo {
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("科室名称")
    private String deptName;
    //例均费用
    @ApiModelProperty("例均费用")
    private BigDecimal hosExpensesAv;
    //例均费用平均值比较
    @ApiModelProperty("例均费用平均值比较")
    private Double hosExpenseComWithAve;
    //病例数
    @ApiModelProperty("病例数")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Integer medicalHomeNumber;
    //病例数平均值比较
    @ApiModelProperty("病例数平均值比较")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Double medicalHomeNumberComWithAve;
    //CMI
    @ApiModelProperty("CMI")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private BigDecimal CMIIndex;
    //CMI平均值比较
    @ApiModelProperty("CMI平均值比较")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Double CMIComWithAve;
    //平均RW
    @ApiModelProperty("平均RW")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private BigDecimal rwAvIndex;
    //平均RW平均值比较
    @ApiModelProperty("平均RW平均值比较")
    @JsonInclude(JsonInclude.Include.NON_NULL)
    private Double rwAvComWithAve;


}

package com.org.dsmms.busi.settl.vo.operationAnalysis;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-11-10 11:15
 * @Describe 病种（组）结构分布视图
 */
@Data
@ApiModel("病种（组）结构分布视图")
public class DiseaseStructureDisVo {
    //一级目录编码
    private String firstLevelNo;
    //一级目录代码
    private String firstLevelCode;
    //MDC编码
    private String MDCCode;
    //MDC病组名称
    private String MDCName;
    //病种覆盖率
    private Double diseaseCoverage;
}

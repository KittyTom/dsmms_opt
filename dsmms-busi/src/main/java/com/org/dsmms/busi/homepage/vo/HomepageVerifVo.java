package com.org.dsmms.busi.homepage.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-04-03 16:59
 * @Describe
 */
@Data
@ApiModel("质控结果分析页面总对象")
public class HomepageVerifVo {
    //本期病案数量(例)
    @ApiModelProperty("本期病案数量(例)")
    private Integer medicalRecordNumber;
    //编码问题病案数   （例）
    @ApiModelProperty("编码问题病案数   （例）")
    private BigDecimal codeMedicalRecordNumber;
    //编码问题病案数   （例）占比
    @ApiModelProperty("编码问题病案数   （例）占比")
    private BigDecimal codeMedicalRecordNumberProportion;
    //编码问题病案数   （例）同比
    @ApiModelProperty("编码问题病案数   （例）同比")
    private BigDecimal codeMedicalRecordNumberOnYear;
    //非编码问题病案数  （例）
    @ApiModelProperty("非编码问题病案数  （例）")
    private BigDecimal unCodeMedicalRecordNumber;
    //非编码问题病案数  （例）占比
    @ApiModelProperty("非编码问题病案数  （例）占比")
    private BigDecimal unCodeMedicalRecordNumberProportion;
    //非编码问题病案数  （例）同比
    @ApiModelProperty("非编码问题病案数  （例）同比")
    private BigDecimal unCodeMedicalRecordNumberOnYear;

    //问题病案数汇总表
    @ApiModelProperty("问题病案数汇总表")
    private List<HomepageVerifDetailVo> homepageVerifDetailVos;
    //编码问题列表
    @ApiModelProperty("编码问题列表")
    private List<HomepageCodeVerifDeptVo> homepageCodeVerifDeptVos;
    //编码问题列表问题分布分析
    @ApiModelProperty("编码问题列表问题分布分析")
    private List<HomepageProblemAnalyseVo> homepageCodeProblemAnalyseVos;
    //非编码问题列表
    @ApiModelProperty("非编码问题列表")
    private List<HomepageCodeVerifDeptVo> homepageUnCodeVerifDeptVos;
    //非编码问题列表问题分布分析
    @ApiModelProperty("非编码问题列表问题分布分析")
    private List<HomepageProblemAnalyseVo> homepageUnCodeProblemAnalyseVos;
}

package com.org.dsmms.busi.homepage.vo;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-04-03 17:14
 * @Describe
 */
@Data
@ApiModel("问题病案数汇总表")
public class HomepageVerifDetailVo {
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @Excel(name = "科室名称")
    @ApiModelProperty("科室名称")
    private String deptName;
    //本期病案数量(例)
    @Excel(name = "本期病案数(例)")
    @ApiModelProperty("本期病案数(例)")
    private Integer medicalRecordNumber;
    //编码问题病案数   （例）
    @Excel(name = "编码问题病案数（例）")
    @ApiModelProperty("编码问题病案数（例）")
    private BigDecimal codeMedicalRecordNumber;
    //编码问题病案数   （例）占比
    @Excel(name = "占比")
    @ApiModelProperty("编码问题病案数   （例）占比")
    private BigDecimal codeMedicalRecordNumberProportion;
    //编码问题病案数   （例）同比
    @Excel(name = "同比",defaultValue = "0")
    @ApiModelProperty("编码问题病案数   （例）同比")
    private BigDecimal codeMedicalRecordNumberOnYear;
    //非编码问题病案数  （例）
    @Excel(name = "非编码问题病案数（例）")
    @ApiModelProperty("非编码问题病案数  （例）")
    private BigDecimal unCodeMedicalRecordNumber;
    //非编码问题病案数  （例）占比
    @Excel(name = "占比")
    @ApiModelProperty("非编码问题病案数  （例）占比")
    private BigDecimal unCodeMedicalRecordNumberProportion;
    //非编码问题病案数  （例）同比
    @Excel(name = "同比",defaultValue = "0")
    @ApiModelProperty("非编码问题病案数  （例）同比")
    private BigDecimal unCodeMedicalRecordNumberOnYear;
}

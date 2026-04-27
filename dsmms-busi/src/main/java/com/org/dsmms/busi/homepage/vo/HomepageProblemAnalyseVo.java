package com.org.dsmms.busi.homepage.vo;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-04-03 17:23
 * @Describe
 */
@Data
@ApiModel("问题列表问题分布分析")
public class HomepageProblemAnalyseVo {
    //序号
//    @Excel(name = "序号")
    @ApiModelProperty("序号")
    private String serialNo;
    //编码问题错误描述
    @Excel(name = "规则序号")
    @ApiModelProperty("规则序号")
    private String ruleDictNbr;
    //编码问题错误描述
    @Excel(name = "编码问题错误描述")
    @ApiModelProperty("编码问题错误描述")
    private String mainTipsMsg;
    //记录错误数量，计算占比用
    private Integer problemNumber;
    //问题病案数(例)
    @Excel(name = "问题病案数(例)")
    @ApiModelProperty("问题病案数(例)")
    private BigDecimal medicalRecordNumber;
    //问题病案占比
    @Excel(name = "问题病案占比")
    @ApiModelProperty("问题病案占比")
    private BigDecimal medicalRecordNumberProportion;
    //上期问题病案数(例)
    @Excel(name = "上期问题病案数(例)",defaultValue = "0")
    @ApiModelProperty("上期问题病案数(例)")
    private BigDecimal lastMedicalRecordNumber;
    //上期问题病案占比
    @Excel(name = "上期问题病案占比",defaultValue = "0")
    @ApiModelProperty("上期问题病案占比")
    private BigDecimal lastMedicalRecordNumberProportion;
}

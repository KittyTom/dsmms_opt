package com.org.dsmms.busi.homepage.vo;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-04-03 17:23
 * @Describe
 */
@Data
@ApiModel("问题列表问题分布分析病案列表")
public class HomepageProblemAnalyseRecordVo {

    @ApiModelProperty("就诊流水号")
    private String admissionNo;
    //病案号
    @ApiModelProperty("病案号")
    @Excel(name = "病案号")
    private String medicalRecordId;
    //科室编码
    @ApiModelProperty("出院科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("出院科室名称")
    @Excel(name = "出院科室")
    private String deptName;
    @ApiModelProperty("住院医生编码")
    private String doctorCode;
    //住院医师
    @ApiModelProperty("住院医师名称")
    @Excel(name = "住院医师")
    private String doctorName;
    //更新时间
    @ApiModelProperty("出院时间")
    @Excel(name = "出院时间", dateFormat = "yyyy-MM-dd")
    private Date dischargeDate;
    @ApiModelProperty("主要诊断编码")
    private String mainDiagCode;
    @ApiModelProperty("主要诊断名称")
    @Excel(name = "主要诊断操作")
    private String mainDiagName;
    //手术主要标识
    private String isMajorIden;
    @ApiModelProperty("主要手术操作编码")
    private String mainOperationCode;
    @ApiModelProperty("主要手术操作名称")
    @Excel(name = "主要手术操作")
    private String mainOperationName;
    @ApiModelProperty("得分")
    @Excel(name = "得分")
    private BigDecimal score;
    //病历主键
    @ApiModelProperty("病历主键")
    private Long medicalHomePageId;
}

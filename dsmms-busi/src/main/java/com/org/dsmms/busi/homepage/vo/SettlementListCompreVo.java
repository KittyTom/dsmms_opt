package com.org.dsmms.busi.homepage.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.org.dsmms.busi.homepage.domain.MedicalHomePageAttr;
import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-18 10:02
 * @Describe
 */
@Data
@ApiModel("结算清单综合对象")
public class SettlementListCompreVo {
    //清单号
    @ApiModelProperty("清单号")
    @Excel(name = "清单号")
    private String admissionNo;
    //病案号
    @ApiModelProperty("病案号")
    @Excel(name = "病案号")
    private String medicalRecordId;
    @ApiModelProperty("病案首页主键")
    private Long medicalHomePageId;
    //病人姓名
    @ApiModelProperty("病人姓名")
    @Excel(name = "病人姓名")
    private String patientName;
    //住院号
    @ApiModelProperty("住院号")
//    @Excel(name = "住院号")
    private String hospitalNo;
    //总费用
    @ApiModelProperty("总费用")
    @Excel(name = "总费用")
    private BigDecimal totalAmount;
    //入组名称
    @ApiModelProperty("入组名称")
    @Excel(name = "入组名称")
    private String dipName;
    //入组编码
    @ApiModelProperty("入组编码")
    @Excel(name = "入组编码")
    private String dipCode;
    //重点追踪
    @ApiModelProperty("重点追踪")
    @Excel(name = "重点追踪", readConverterExp = "0000=00组,low=费用极低,high=费用极高,normal=费用正常,long=超长住院,qy=歧义组,empty=无分类结果")
    private String focusOnTrack;
    //DIP统筹基金收入
    @ApiModelProperty("DIP统筹基金收入")
    @Excel(name = "DIP统筹基金收入")
    private BigDecimal dipPoolOfIncome;
    //统筹基金收入变化
    @ApiModelProperty("统筹基金收入变化")
    @Excel(name = "统筹基金收入变化")
    private BigDecimal poolOfIncomeChange;
    //原统筹支付费用（元）
    @ApiModelProperty("原统筹支付费用（元）")
    @Excel(name = "原统筹支付费用（元）")
    private BigDecimal oldPoolOfIncome;
    //主要诊断
    @ApiModelProperty("主要诊断编码")
//    @Excel(name = "主要诊断")
    private String mainDiagCode;
    @ApiModelProperty("主要诊断")
    @Excel(name = "主要诊断")
    private String mainDiagName;
    //主要手术编码
    @ApiModelProperty("主要手术及操作编码")
    @Excel(name = "主要手术及操作编码")
    private String mainOperCode;
    //主要手术及操作
    @ApiModelProperty("主要手术及操作")
    @Excel(name = "主要手术及操作")
    private String mainOperName;
    //出院科室
    @ApiModelProperty("出院科室代码")
//    @Excel(name = "出院科室")
    private String deptCode;
    //出院科室
    @ApiModelProperty("出院科室")
    @Excel(name = "出院科室")
    private String deptName;
    //主诊医师
    @ApiModelProperty("主诊医师编码")
//    @Excel(name = "主诊医师")
    private String doctorCode;
    //主诊医师
    @ApiModelProperty("主诊医师")
    @Excel(name = "主诊医师")
    private String doctorName;
    //编码员
    @ApiModelProperty("编码员")
    @Excel(name = "编码员")
    private String createBy;
    //编码员
    @ApiModelProperty("编码员")
    @Excel(name = "编码员")
    private String createStaff;
    //参保地
    @ApiModelProperty("参保地名称")
    @Excel(name = "参保地")
    private String areaName;
    //参保地id
    @ApiModelProperty("参保地Id")
    private String areaId;
    //质控问题类型
    @ApiModelProperty("质控问题类型")
    private String problemType;
    //结算时间
    @ApiModelProperty("结算时间")
    @Excel(name = "结算时间", dateFormat = "yyyy-MM-dd")
    private Date billDate;
    //审核状态
    @ApiModelProperty("审核状态")
    @Excel(name = "审核状态", readConverterExp = "1=审核通过,2=审核不通过,0=待审核", defaultValue = "待审核")
    private Integer statusCd;
    //审核原因
    @ApiModelProperty("审核原因")
    @Excel(name = "审核原因")
    private String reviewReason;
    //attr类
    @JsonIgnore
    private List<MedicalHomePageAttr> medicalHomePageAttrs;
}

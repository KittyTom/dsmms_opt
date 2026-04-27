package com.org.dsmms.busi.homepage.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.MedicalHomePageAttr;
import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-03-16 15:11
 * @Describe
 */
@Data
public class HomepageListVo {
    //病历主键
    @ApiModelProperty("病历主键")
    private Long medicalHomePageId;
    //病案号
    @ApiModelProperty("病案号")
    @Excel(name = "病案号")
    private String medicalRecordId;
    //住院号
    @ApiModelProperty("住院号")
    @Excel(name = "住院号")
    private String hospitalizedNo;
    @ApiModelProperty("就诊流水号")
    private String admissionNo;
    //患者姓名
    @ApiModelProperty("患者姓名")
    @Excel(name = "病人姓名")
    private String patientName;
    @ApiModelProperty("得分")
    @Excel(name = "得分（分）")
    private BigDecimal score;
    @ApiModelProperty("总费用（元）")
    @Excel(name = "总费用（元）")
    private BigDecimal totalAmount;
    @ApiModelProperty("入组编码")
    @Excel(name = "入组编码")
    private String groupDiseCode;
    //入组名称（待确认）
    @ApiModelProperty("入组名称")
    @Excel(name = "入组名称")
    private String groupDiseName;
    //支付标准
    @ApiModelProperty("支付标准")
    @Excel(name = "支付标准(元)")
    private BigDecimal payLevel;
    //主要诊断
    @ApiModelProperty("主要诊断编码")
    private String mainDiagCode;
    @ApiModelProperty("主要诊断名称")
    @Excel(name = "主要诊断")
    private String mainDiagName;
    //主要手术及操作
    @ApiModelProperty("主要手术及操作编码")
    private String mainOperCode;
    @ApiModelProperty("主要手术及操作名称")
    @Excel(name = "主要手术及操作")
    private String mainOperName;
    @ApiModelProperty("重点追踪")
    @Excel(name = "重点追踪", readConverterExp = "0000=00组,low=费用极低,high=费用极高,normal=费用正常,long=超长住院,qy=歧义组,empty=无分类结果")
    private String diagType;
    //科室编码
    @ApiModelProperty("出院科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("出院科室名称")
    @Excel(name = "出院科室")
    private String deptName;

    @ApiModelProperty("主诊医师编码")
    private String doctorCode;

    @ApiModelProperty("主诊医师姓名")
    @Excel(name = "主诊医师")
    private String doctorName;

    @ApiModelProperty("编码员编码")
    private String staffCode;

    @ApiModelProperty("编码员姓名")
    @Excel(name = "编码员")
    private String staffName;
    //质控问题类型
    @Excel(name = "质控问题类型")
    @ApiModelProperty("质控问题类型")
    private String problemType;

    @ApiModelProperty("出院时间")
    // @Excel(name = "出院时间",dateFormat = "yyyy-MM-dd")
    private Date billDate;

    @ApiModelProperty("审核状态")
    @Excel(name = "审核状态", readConverterExp = "1=审核通过,2=审核不通过,0=待审核", defaultValue = "待审核")
    private Integer statusCd;
    //审核原因
    @ApiModelProperty("审核原因")
    @Excel(name = "审核原因")
    private String reviewReason;
    @JsonIgnore
    private List<MedicalHomePageAttr> medicalHomePageAttrs;
}

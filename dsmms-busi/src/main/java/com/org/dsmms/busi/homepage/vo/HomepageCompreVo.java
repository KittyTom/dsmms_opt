package com.org.dsmms.busi.homepage.vo;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2022-11-17 12:45
 * @Describe
 */
@Data
@ApiModel("病案首页综合对象")
public class HomepageCompreVo {
    //住院号
    @ApiModelProperty("住院号")
    @Excel(name = "住院号")
    private String hospitalizedNo;
    @ApiModelProperty("就诊流水号")
    private String admissionNo;
    //患者姓名
    @ApiModelProperty("患者姓名")
    @Excel(name = "患者姓名")
    private String patientName;
    //病案号
    @ApiModelProperty("病案号")
    @Excel(name = "病案号")
    private String medicalRecordId;
    //医疗总费用
    @ApiModelProperty("医疗总费用")
    @Excel(name = "医疗总费用")
    private BigDecimal totalAmount;
    //支付标准
    private BigDecimal avgAmount;
    //费用比
    @ApiModelProperty("费用比")
    @Excel(name = "费用比")
    private BigDecimal costRatio;
    //入组编码（待确认）
    @ApiModelProperty("入组编码")
    @Excel(name = "入组编码")
    private String dipDiseCode;
    //入组名称（待确认）
    @ApiModelProperty("入组名称")
    @Excel(name = "入组名称")
    private String dipDiseName;
    //实际住院日
    @ApiModelProperty("实际住院日")
    @Excel(name = "实际住院日")
    private Integer hospitalTime;
    //平均住院日
    @ApiModelProperty("平均住院日")
    @Excel(name = "平均住院日")
    private BigDecimal hospDayAv;
    //科室编码
    @ApiModelProperty("科室编码")
//    @Excel(name = "科室")
    private String deptCode;
    @ApiModelProperty("重点追踪")
//    @Excel(name = "重点追踪")
    private String diagType;
    //科室名称
    @ApiModelProperty("科室名称")
    @Excel(name = "科室")
    private String deptName;
    //主诊组
//    @ApiModelProperty("主诊组")
//    @Excel(name = "主诊组")
    private String doctorGroupCode;
    @ApiModelProperty("主诊组名称")

    @Excel(name = "主诊组")
    private String doctorGroupName;
    //主诊医师(待确认)
    @ApiModelProperty("主诊医师(待确认)")
    @Excel(name = "主诊医师")
    private String attending;
    //更新时间
    @ApiModelProperty("更新时间")
    @Excel(name = "更新时间",dateFormat = "yyyy-MM-dd")
    private Date updateDate;
    //入院时间
    private Date admissionDate;
    //出院时间
    private Date dischargeDate;
    //病历主键
    @ApiModelProperty("病历主键")
    private Long medicalHomePageId;
}

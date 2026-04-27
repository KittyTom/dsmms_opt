package com.org.dsmms.busi.homepage.vo;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-03-21 15:07
 * @Describe
 */
@Data
@ApiModel("模拟结算入组列表")
public class SimulatedListVo {
    @ApiModelProperty("科室Id")
    private Long deptId;
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @Excel(name = "科室")
    @ApiModelProperty("科室名称")
    private String deptName;
    //医生编码
    @ApiModelProperty("医生编码")
    private String doctorCode;
    //医生名称
    @Excel(name = "医生")
    @ApiModelProperty("医生名称")
    private String doctorName;
    //入组病种编码
    @ApiModelProperty("入组病种编码")
    private String groupCode;
    //入组病种名称
    @Excel(name = "入组病种")
    @ApiModelProperty("入组病种名称")
    private String groupName;
    //本期病案数量
    @Excel(name = "本期病案数（例）")
    @ApiModelProperty("本期病案数量")
    private Integer medicalRecordNumber;
    //正常入组病例
    @Excel(name = "正常入组病例（例）")
    @ApiModelProperty("正常入组病例")
    private Integer normalCaseNumber;
    //占比%%
    @Excel(name = "占比%")
    @ApiModelProperty("占比%")
    private BigDecimal normalCaseNumberProportion;
    //同比%
    @Excel(name = "同比%",defaultValue = "0")
    @ApiModelProperty("同比%")
    private BigDecimal normalCaseNumberIncomeOnYear;
    //费用极高病例 （例）
    @Excel(name = "费用极高病例 （例）")
    @ApiModelProperty("费用极高病例 （例）")
    private Integer highCaseNumber;
    //占比%%
    @Excel(name = "占比%")
    @ApiModelProperty("占比%")
    private BigDecimal highCaseNumberProportion;
    //同比%
    @Excel(name = "同比%",defaultValue = "0")
    @ApiModelProperty("同比%")
    private BigDecimal highCaseNumberIncomeOnYear;
    //费用极低病例 （例）
    @Excel(name = "费用极低病例 （例）")
    @ApiModelProperty("费用极低病例 （例）")
    private Integer lowCaseNumber;
    //占比%
    @Excel(name = "占比%")
    @ApiModelProperty("占比%")
    private BigDecimal lowCaseNumberProportion;
    //同比%
    @Excel(name = "同比%",defaultValue = "0")
    @ApiModelProperty("同比%")
    private BigDecimal lowCaseNumberIncomeOnYear;
    //未入组病例（例）
    @Excel(name = "未入组病例（例）")
    @ApiModelProperty("未入组病例（例）")
    private Integer problemNumber;
    //占比%
    @Excel(name = "占比%")
    @ApiModelProperty("占比%")
    private BigDecimal problemNumberProportion;
    //同比%
    @Excel(name = "同比%",defaultValue = "0")
    @ApiModelProperty("同比%")
    private BigDecimal problemNumberIncomeOnYear;
}

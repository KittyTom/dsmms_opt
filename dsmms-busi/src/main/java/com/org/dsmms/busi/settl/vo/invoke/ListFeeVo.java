package com.org.dsmms.busi.settl.vo.invoke;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-09-22 16:52
 * @Describe
 */
@Data
public class ListFeeVo extends BaseEntity {
    /**
     * 数据行唯一记录
     */
    private Long listFeeId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    @Excel(name = "就诊流水号")
    private String admissionNo;

    /**
     * 结算日期
     */
    @ApiModelProperty("结算日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "结算日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date BILLDATE;

    /**
     * 交易流水号（就诊流水号）
     */
    @ApiModelProperty("交易流水号（就诊流水号）")
    @Excel(name = "交易流水号", readConverterExp = "就=诊流水号")
    private String PID;

    /**
     * 产品类型（0：药品，1：项目）
     */
    @ApiModelProperty("产品类型（0：药品，1：项目）")
    @Excel(name = "产品类型", readConverterExp = "0=：药品，1：项目")
    private String PTYPE;

    /**
     * 费用类型名称
     */
    @ApiModelProperty("费用类型名称")
    @Excel(name = "费用类型名称")
    private String FEETYPE;

    /**
     * 服务日期
     */
    @ApiModelProperty("服务日期")
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "服务日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date itemDate;

    /**
     * 项目ID
     */
    @ApiModelProperty(" 项目ID")
    @Excel(name = "项目ID")
    private String itemId;

    /**
     * 项目名称
     */
    @ApiModelProperty(" 项目名称")
    @Excel(name = "项目名称")
    private String itemName;

    /**
     * 项目类型ID（如A、B）
     */
    @ApiModelProperty("项目类型ID（如A、B）")
    @Excel(name = "项目类型ID", readConverterExp = "如=A、B")
    private String itemTypeId;

    /**
     * 项目类型名称（如：手术费、西药费、检查费···）
     */
    @ApiModelProperty("项目类型名称（如：手术费、西药费、检查费···）")
    @Excel(name = "项目类型名称", readConverterExp = "如=：手术费、西药费、检查费···")
    private String itemTypeName;

    /**
     * 单价
     */
    @ApiModelProperty("单价")
    @Excel(name = "单价")
    private BigDecimal PRICE;

    /**
     * 数量
     */
    @ApiModelProperty("数量")
    @Excel(name = "数量")
    private Integer NUMBERS;

    /**
     * 总费用
     */
    @ApiModelProperty("总费用")
    @Excel(name = "总费用")
    private BigDecimal COSTS;


    /**
     * 甲类费用合计
     */
    @ApiModelProperty("甲类费用(备用)")
    private BigDecimal itemClaaSumfee;

    /**
     * 乙类金额合计
     */
    @ApiModelProperty("乙类金额合计")
    private BigDecimal itemClabAmt;

    /**
     * 全自费金额
     */
    @ApiModelProperty("自费金额(备用)")
    private BigDecimal itemFulamtOwnpayAmt;

    /**
     * 全自费金额
     */
    @ApiModelProperty("全自费金额")
    private BigDecimal itemOwnpayAmt;

    /**
     * 单病种代码
     */
    @ApiModelProperty("单病种代码")
    private String sindiseCodeCode;

    /**
     * 单病种代码名称
     */
    @ApiModelProperty("单病种代码名称")
    private String sindiseCodeName;

    /**
     * 日间手术代码
     */
    @ApiModelProperty("日间手术代码")
    private String daysrgCodeCode;

    /**
     * 日间手术代码名称
     */
    @ApiModelProperty("日间手术代码名称")
    private String daysrgCodeName;

    /**
     * 甲类费用合计
     */
    @ApiModelProperty("甲类费用合计")
    private BigDecimal itemClaaAmt;

    /**
     * 项目其他金额
     */
    @ApiModelProperty("项目其他金额")
    private BigDecimal itemOthAmt;


    /**
     * 项目其他金额
     */
    @ApiModelProperty("备用费用1（备用字段）")
    private BigDecimal itemBack1Amt;

    /**
     * 项目其他金额
     */
    @ApiModelProperty("备用费用2（备用字段）")
    private BigDecimal itemBack2Amt;

    /**
     * 医生编码
     */
    @ApiModelProperty("医生编码")
    @Excel(name = "医生编码")
    private String physicianId;

    /**
     * 医生名称
     */
    @ApiModelProperty("医生名称")
    @Excel(name = "医生名称")
    private String physicianName;

    /**
     * 科室编码
     */
    @ApiModelProperty("科室编码")
    @Excel(name = "科室编码")
    private String deptId;

    /**
     * 科室名称
     */
    @ApiModelProperty("科室名称")
    @Excel(name = "科室名称")
    private String deptName;

    /**
     * 外部标识字段
     */
    @ApiModelProperty("外部标识字段")
    @Excel(name = "外部标识字段")
    private String yyId;

    /**
     * 数据状态
     */
    @ApiModelProperty("数据状态")
    @Excel(name = "数据状态")
    private Integer statusCd;

    /**
     * 参保人编码
     */
    @ApiModelProperty("参保人编码")
    @Excel(name = "参保人编码")
    private String patientId;

    /**
     * 患者就诊唯一标识
     */
    @ApiModelProperty("患者就诊唯一标识")
    @Excel(name = "患者就诊唯一标识")
    private String visitSn;

}

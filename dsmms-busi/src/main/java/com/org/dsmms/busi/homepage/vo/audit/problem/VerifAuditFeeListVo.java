package com.org.dsmms.busi.homepage.vo.audit.problem;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-06-19 11:49
 * @Describe 审核违规费用列表
 */
@Data
@ApiModel("审核费用分析列表")
public class VerifAuditFeeListVo {
    @ApiModelProperty("科室Id")
    private Long deptId;
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("科室名称")
    private String deptName;
    @ApiModelProperty("出院病例总费用")
    //出院病例总费用
    private BigDecimal dischargeTotalAmount;
    @ApiModelProperty("医保病例总费用")
    //医保病例总费用
    private BigDecimal medicalHomeTotalAmount;
    @ApiModelProperty("违规病例总费用")
    //违规病例总费用
    private BigDecimal illegalTotalAmount;
    @ApiModelProperty("违规总费用占比")
    //违规总费用占比
    private BigDecimal illegalFeeProportion;
    @ApiModelProperty("医保政策类违规病例总费用")
    //医保政策类违规病例总费用
    private BigDecimal insurancePolicyTotalAmount;
    @ApiModelProperty("医保政策类违规病例数占比")
    //医保政策类违规病例数占比
    private BigDecimal insurancePolicyFeeProportion;
    @ApiModelProperty("逻辑类违规病例总费用")
    //逻辑类违规病例总费用
    private BigDecimal logicTotalAmount;
    @ApiModelProperty("逻辑类违规病例数占比")
    //逻辑类违规病例数占比
    private BigDecimal logicFeeProportion;
    @ApiModelProperty("异常行为类违规病例总费用")
    //异常行为类违规病例总费用
    private BigDecimal abnormalBehaviorTotalAmount;
    @ApiModelProperty("异常行为类违规病例数占比")
    //异常行为类违规病例数占比
    private BigDecimal abnormalBehaviorFeeProportion;
    @ApiModelProperty("临床诊疗类违规病例总费用")
    //临床诊疗类违规病例总费用
    private BigDecimal clinicTotalAmount;
    @ApiModelProperty("临床诊疗类违规病例数占比")
    //临床诊疗类违规病例数占比
    private BigDecimal clinicFeeProportion;
    @ApiModelProperty("统计类违规病例总费用")
    //统计类违规病例总费用
    private BigDecimal statisticalTotalAmount;
    @ApiModelProperty("统计类违规病例数占比")
    //统计类违规病例数占比
    private BigDecimal statisticalFeeProportion;
    @ApiModelProperty("结算时间")
    //结算时间
    private Date billDate;
    @ApiModelProperty("出院时间")
    //出院时间
    private Date dischargeDate;
}

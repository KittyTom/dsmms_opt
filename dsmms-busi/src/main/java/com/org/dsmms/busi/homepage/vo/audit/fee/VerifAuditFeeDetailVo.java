package com.org.dsmms.busi.homepage.vo.audit.fee;


import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-06-19 12:06
 * @Describe 审核违规问题分析详情
 */
@Data
@ApiModel("审核费用分析详情")
public class VerifAuditFeeDetailVo {
    @ApiModelProperty("科室Id")
    private Long deptId;
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("科室名称")
    private String deptName;
    @ApiModelProperty("违规总费用")
    //违规病例总数
    private BigDecimal illegalTotalAmount;
    @ApiModelProperty("违规费用占比")
    //违规病例占比
    private BigDecimal illegalProportion;
    @ApiModelProperty("医保政策类违规费用")
    //医保政策类违规费用
    private BigDecimal insurancePolicyAmount;
    @ApiModelProperty("医保政策类违规费用占比")
    //医保政策类违规费用占比
    private BigDecimal insurancePolicyProportion;
    @ApiModelProperty("医保政策类二级列表")
    //医保政策类二级列表
    private List<VerifAuditSecondTypeFeeVo> insurancePolicySec;
    @ApiModelProperty("逻辑类违规费用")
    //逻辑类违规费用
    private BigDecimal logicAmount;
    @ApiModelProperty("逻辑类违规费用占比")
    //逻辑类违规费用占比
    private BigDecimal logicProportion;
    @ApiModelProperty("逻辑类二级列表")
    //逻辑类二级列表
    private List<VerifAuditSecondTypeFeeVo> logicSec;
    @ApiModelProperty("异常行为类违规费用")
    //异常行为类违规费用
    private BigDecimal abnormalBehaviorAmount;
    @ApiModelProperty("异常行为类违规费用占比")
    //异常行为类违规费用占比
    private BigDecimal abnormalBehaviorProportion;
    @ApiModelProperty("异常行为类二级列表")
    //异常行为类二级列表
    private List<VerifAuditSecondTypeFeeVo> abnormalBehaviorSec;
    @ApiModelProperty("临床诊疗类违规费用")
    //临床诊疗类违规费用
    private BigDecimal clinicAmount;
    @ApiModelProperty("临床诊疗类违规费用占比")
    //临床诊疗类违规费用占比
    private BigDecimal clinicProportion;
    @ApiModelProperty("临床诊疗类二级列表")
    //临床诊疗类二级列表
    private List<VerifAuditSecondTypeFeeVo> clinicSec;
    @ApiModelProperty("统计类违规费用")
    //统计类违规费用
    private BigDecimal statisticalAmount;
    @ApiModelProperty("统计类违规费用占比")
    //统计类违规费用占比
    private BigDecimal statisticalProportion;
    @ApiModelProperty("统计类二级列表")
    //统计类二级列表
    private List<VerifAuditSecondTypeFeeVo> statisticalSec;
    @ApiModelProperty("结算时间")
    //结算时间
    private Date billDate;
    @ApiModelProperty("出院时间")
    //出院时间
    private Date dischargeDate;
}

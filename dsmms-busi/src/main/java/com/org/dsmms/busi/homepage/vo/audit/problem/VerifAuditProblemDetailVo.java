package com.org.dsmms.busi.homepage.vo.audit.problem;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-06-19 12:06
 * @Describe 审核违规问题分析详情
 */
@Data
@ApiModel("审核问题分析详情")
public class VerifAuditProblemDetailVo {
    @ApiModelProperty("科室Id")
    private Long deptId;
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("科室名称")
    private String deptName;
    @ApiModelProperty("违规病例总数")
    //违规病例总数
    private Integer illegalNumber;
    @ApiModelProperty("违规病例占比")
    //违规病例占比
    private Double illegalProportion;
    @ApiModelProperty("医保政策类违规病例数")
    //医保政策类违规病例数
    private Integer insurancePolicyNumber;
    @ApiModelProperty("医保政策类违规病例数占比")
    //医保政策类违规病例数占比
    private Double insurancePolicyProportion;
    @ApiModelProperty("医保政策类二级列表")
    //医保政策类二级列表
    private List<VerifAuditSecondTypeVo> insurancePolicySec;
    @ApiModelProperty("逻辑类违规病例数")
    //逻辑类违规病例数
    private Integer logicNumber;
    @ApiModelProperty("逻辑类违规病例数占比")
    //逻辑类违规病例数占比
    private Double logicProportion;
    @ApiModelProperty("逻辑类二级列表")
    //逻辑类二级列表
    private List<VerifAuditSecondTypeVo> logicSec;
    @ApiModelProperty("异常行为类违规病例数")
    //异常行为类违规病例数
    private Integer abnormalBehaviorNumber;
    @ApiModelProperty("异常行为类违规病例数占比")
    //异常行为类违规病例数占比
    private Double abnormalBehaviorProportion;
    @ApiModelProperty("异常行为类二级列表")
    //异常行为类二级列表
    private List<VerifAuditSecondTypeVo> abnormalBehaviorSec;
    @ApiModelProperty("临床诊疗类违规病例数")
    //临床诊疗类违规病例数
    private Integer clinicNumber;
    @ApiModelProperty("临床诊疗类违规病例数占比")
    //临床诊疗类违规病例数占比
    private Double clinicProportion;
    @ApiModelProperty("临床诊疗类二级列表")
    //临床诊疗类二级列表
    private List<VerifAuditSecondTypeVo> clinicSec;
    @ApiModelProperty("统计类违规病例数")
    //统计类违规病例数
    private Integer statisticalNumber;
    @ApiModelProperty("统计类违规病例数占比")
    //统计类违规病例数占比
    private Double statisticalProportion;
    @ApiModelProperty("统计类二级列表")
    //统计类二级列表
    private List<VerifAuditSecondTypeVo> statisticalSec;
    @ApiModelProperty("结算时间")
    //结算时间
    private Date billDate;
    @ApiModelProperty("出院时间")
    //出院时间
    private Date dischargeDate;
}

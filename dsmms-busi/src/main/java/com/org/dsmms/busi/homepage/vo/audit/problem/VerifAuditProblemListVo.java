package com.org.dsmms.busi.homepage.vo.audit.problem;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-06-19 11:49
 * @Describe 审核违规问题列表
 */
@Data
@ApiModel("审核问题分析列表")
public class VerifAuditProblemListVo {
    @ApiModelProperty("科室Id")
    private Long deptId;
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("科室名称")
    private String deptName;
    @ApiModelProperty("出院病例总数")
    //出院病例总数
    private Integer dischargeNumber;
    @ApiModelProperty("出院病历环比")
    //出院病历环比
    private Double dischargeChainRelRatio;
    @ApiModelProperty("医保病例总数")
    //医保病例总数
    private Integer medicalHomepageNumber;
    @ApiModelProperty("医保病例总数环比")
    //医保病例总数环比
    private Double medicalHomepageChainRelRatio;
    @ApiModelProperty("违规病例总数")
    //违规病例总数
    private Integer illegalNumber;
    @ApiModelProperty("违规病例占比")
    //违规病例占比
    private Double illegalProportion;
    @ApiModelProperty("违规病例环比")
    //违规病例环比
    private Double illegalChainRelRatio;
    @ApiModelProperty("医保政策类违规病例数")
    //医保政策类违规病例数
    private Integer insurancePolicyNumber;
    @ApiModelProperty("医保政策类违规病例数占比")
    //医保政策类违规病例数占比
    private Double insurancePolicyProportion;
    @ApiModelProperty("逻辑类违规病例数")
    //逻辑类违规病例数
    private Integer logicNumber;
    @ApiModelProperty("逻辑类违规病例数占比")
    //逻辑类违规病例数占比
    private Double logicProportion;
    @ApiModelProperty("异常行为类违规病例数")
    //异常行为类违规病例数
    private Integer abnormalBehaviorNumber;
    @ApiModelProperty("异常行为类违规病例数占比")
    //异常行为类违规病例数占比
    private Double abnormalBehaviorProportion;
    @ApiModelProperty("临床诊疗类违规病例数")
    //临床诊疗类违规病例数
    private Integer clinicNumber;
    @ApiModelProperty("临床诊疗类违规病例数占比")
    //临床诊疗类违规病例数占比
    private Double clinicProportion;
    @ApiModelProperty("统计类违规病例数")
    //统计类违规病例数
    private Integer statisticalNumber;
    @ApiModelProperty("统计类违规病例数占比")
    //统计类违规病例数占比
    private Double statisticalProportion;
    @ApiModelProperty("结算时间")
    //结算时间
    private Date billDate;
    @ApiModelProperty("出院时间")
    //出院时间
    private Date dischargeDate;
}

package com.org.dsmms.busi.homepage.vo.audit.problem;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-06-19 11:08
 * @Describe
 */
@Data
@ApiModel("审核综合信息")
public class VerifAuditCompreVo {
    @ApiModelProperty("科室Id")
    private Long deptId;
    //科室编码
    @ApiModelProperty("科室编码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("科室名称")
    private String deptName;
    //出院病例总数
    @ApiModelProperty("出院病例总数")
    private Integer dischargeNumber;
    //出院病历环比
    @ApiModelProperty("出院病历环比")
    private Double dischargeChainRelRatio;
    //医保病例总数
    @ApiModelProperty("医保病例总数")
    private Integer medicalHomepageNumber;
    //医保病例总数环比
    @ApiModelProperty("医保病例总数环比")
    private Double medicalHomepageChainRelRatio;
    //违规病例总数
    @ApiModelProperty("违规病例总数")
    private Integer illegalNumber;
    //违规病例占比
    @ApiModelProperty("违规病例占比")
    private Double illegalProportion;
    //违规病例环比
    @ApiModelProperty("违规病例环比")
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

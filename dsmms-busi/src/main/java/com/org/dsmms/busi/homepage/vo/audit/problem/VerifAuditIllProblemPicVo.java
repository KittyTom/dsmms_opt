package com.org.dsmms.busi.homepage.vo.audit.problem;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-06-25 10:40
 * @Describe
 */
@Data
@ApiModel("审核用违规问题趋势图")
public class VerifAuditIllProblemPicVo {
    //时间类型
    @ApiModelProperty("时间")
    private String dateType;
    //时间
    @ApiModelProperty("时间类型")
    private String date;
    //违规病例总数
    @ApiModelProperty("违规病例总数")
    private Integer illegalNumber;
    @ApiModelProperty("出院病例总数")
    private Integer dischargeNumber;
    //医保病例总数
    @ApiModelProperty("医保病例总数")
    private Integer medicalHomepageNumber;
}

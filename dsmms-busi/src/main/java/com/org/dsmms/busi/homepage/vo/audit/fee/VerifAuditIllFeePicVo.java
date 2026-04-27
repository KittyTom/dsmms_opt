package com.org.dsmms.busi.homepage.vo.audit.fee;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-06-25 10:40
 * @Describe
 */
@Data
@ApiModel("审核用违规费用趋势图")
public class VerifAuditIllFeePicVo {
    //时间类型
    @ApiModelProperty("时间")
    private String dateType;
    //时间
    @ApiModelProperty("时间类型")
    private String date;
    //违规病例总数
    @ApiModelProperty("违规病例总费用")
    private BigDecimal illegalTotalAmount;
//
//    @ApiModelProperty("出院病例总费用")
//    private BigDecimal dischargeNumber;
//    //医保病例总数
//    @ApiModelProperty("医保病例总费用")
//    private BigDecimal medicalHomepageNumber;
}

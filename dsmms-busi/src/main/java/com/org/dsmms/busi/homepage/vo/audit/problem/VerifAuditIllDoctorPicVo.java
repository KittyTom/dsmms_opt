package com.org.dsmms.busi.homepage.vo.audit.problem;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-06-25 10:41
 * @Describe
 */
@Data
@ApiModel("审核用违规问题排名图")
public class VerifAuditIllDoctorPicVo {
    //时间类型
    @ApiModelProperty("时间")
    private String dateType;
    //时间
    @ApiModelProperty("时间类型")
    private String date;
    //主治医生代码
    @ApiModelProperty("主治医生代码")
    private String doctorCode;
    //主治医生名称
    @ApiModelProperty("主治医生名称")
    private String doctorName;
    //违规病例总数
    @ApiModelProperty("违规病例总数")
    private Integer illegalNumber;
//    @ApiModelProperty("出院病例总数")
//    private Integer dischargeNumber;
//    //医保病例总数
//    @ApiModelProperty("医保病例总数")
//    private Integer medicalHomepageNumber;
}

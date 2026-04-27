package com.org.dsmms.busi.homepage.vo.audit.problem;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-06-19 13:27
 * @Describe 审核违规病例列表
 */
@Data
@ApiModel("审核违规病例列表")
public class VerifAuditMedicalList {
    //清单号
    @ApiModelProperty("清单号")
    private String admissionNo;
    @ApiModelProperty("病案号")
    //病案号
    private String medicalRecordId;
    //主键
    private String medicalHomepageId;
    @ApiModelProperty("出院科室代码")
    //出院科室代码
    private String deptCode;
    @ApiModelProperty("出院科室名称")
    //出院科室名称
    private String deptName;
    @ApiModelProperty("主治医生代码")
    //主治医生代码
    private String doctorCode;
    @ApiModelProperty("主治医生名称")
    //主治医生名称
    private String doctorName;
    @ApiModelProperty("违规金额")
    //违规金额
    private BigDecimal illegalFee;
    @ApiModelProperty("违规原因")
    //违规原因
    private String tipMsg;
    @ApiModelProperty("分组编码")
    //分组编码
    private String groupCode;
    @ApiModelProperty("分组名称")
    //分组名称
    private String groupName;
    @ApiModelProperty("结算方式")
    /**
     * 结算方式
     */
    private String settleCode;
    @ApiModelProperty("结算方式名称")

    /**
     * 结算方式名称
     */
    private String settleName;
    @ApiModelProperty("保险类型编码")
    //险种类型
    /**
     * 保险类型编码
     */
    private String insuranceTypeCode;
    @ApiModelProperty("保险类型名称")

    /**
     * 保险类型名称
     */
    private String insuranceTypeName;
    @ApiModelProperty("主要诊断代码")
    //主要诊断代码
    private String mainDiagCode;
    @ApiModelProperty("主要诊断名称")
    //主要诊断名称
    private String mainDiagName;
    @ApiModelProperty("主要手术代码")
    //主要手术代码
    private String mainOperCode;
    @ApiModelProperty("主要手术名称")
    //主要手术名称
    private String mainOperName;
    @ApiModelProperty("出院时间")
    //出院时间
    private Date dischargeDate;
}

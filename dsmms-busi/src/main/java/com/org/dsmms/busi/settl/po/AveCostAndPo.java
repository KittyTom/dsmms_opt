package com.org.dsmms.busi.settl.po;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-11-21 15:22
 * @Describe
 */
@Data
public class AveCostAndPo {
    //主键
    private Long medicalHomePageId;
    //清单流水号
    private String admissionNo;
    //出入院状态（0：在院 1：出院）
    private String isDischarge;
    //科室编码
    private String deptCode;
    //科室名称
    private String deptName;
    //医生编码
    private String doctorCode;
    //医生名称
    private String doctorName;
    //统筹收入变化
    private BigDecimal poolOfIncomeChange;
    //住院总费用
    private BigDecimal totalAmount;
    //支付RW
    private BigDecimal levelRw;
    //结算RW
    private BigDecimal settleRw;
    //出院时间
    private Date dischargeDate;


}

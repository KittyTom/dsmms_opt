package com.org.dsmms.busi.settl.po;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-11-10 14:31
 * @Describe 时间 / 费用消耗指数
 */
@Data
public class PerformanceDisPo {
    //主键
    private Long medicalHomePageId;
    //清单流水号
    private String admissionNo;
    //出院时间
    private Date dischargeDate;
    //出院科室代码
    private String deptCode;
    //出院科室名称
    private String deptName;
    //入组编码
    private String groupDiseCode;
    //入组名称
    private String groupDiseName;
    //平均住院日
    private BigDecimal hospDayAv;
    //住院时长
    private BigDecimal hospitalTime;
    //总费用
    private BigDecimal totalAmount;
    //支付标准
    private BigDecimal payLevel;
}

package com.org.dsmms.busi.settl.po;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-11-07 20:24
 * @Describe 入结算组分配数据库对象
 */
@Data
public class GroupEntryDisPo {
    //主键
    private Long medicalHomePageId;

    //清单流水号
    private String admissionNo;
    /**
     * 出入院状态（0：在院 1：出院）
     */
    private String isDischarge;
    //医保病例总数
    private Integer isMedicalHome;
    //入组代码
    private String groupDiseCode;
    //入组名称
    private String groupDiseName;
    /**
     * 支付RW
     */
    private BigDecimal levelRw;
    /**
     * 结算RW
     */
    private BigDecimal settleRw;
    /**
     * 类型
     */
    private String diagType;

    /**
     * 类型名称
     */
    private String diagTypeName;
    //出院时间
    private Date dischargeDate;
}

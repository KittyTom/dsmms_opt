package com.org.dsmms.busi.settl.po;

import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-11-15 13:54
 * @Describe 多维报表分析用查询
 */
@Data
public class ReportListPo {
    //主键
    private Long medicalHomePageId;
    //清单流水号
    private String admissionNo;
    //住院总费用
    private BigDecimal totalAmount;
    //是否出院
    private String isDischarge;
    //模拟收入变化费用
    private BigDecimal poolOfIncomeChange;
    //统筹基金收入总费用
    private BigDecimal groupPoolOfIncome;
    //入组编码
    private String groupDiseCode;
    //类型
    private String diagType;
    //类型名称
    private String diagTypeName;
    //平均住院日
    private BigDecimal hospDayAv;
    //住院时长
    private BigDecimal hospitalTime;
    //原统筹基金收入
    private BigDecimal oldPoolOfIncome;
    //出院时间
    private Date dischargeDate;
    //支付RW
    private BigDecimal levelRw;
    //结算RW
    private BigDecimal settleRw;
    //支付标准
    private BigDecimal payLevel;
    //结算标准
    private BigDecimal settleLevel;
    //科室
    private String deptCode;
    //科室名称
    private String deptName;
    //主诊组
    private String doctorGroupCode;
    //主诊组
    private String doctorGroupName;
    //医生
    private String doctorCode;
    //医生名称
    private String doctorName;
    //参保地
    private String unusualFlag;
    //"出院转归（1-治愈/2-好转/3-未治愈/4-死亡/5-其它）在院病例为5"
    private String dischargeOutCome;

}

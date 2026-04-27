package com.org.dsmms.busi.settl.po;


import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-11-07 20:16
 * @Describe 分组入组分配数据库对象
 */
@Data
public class EntrySettlementDisPo {
    //主键
    private Long medicalHomePageId;
    //清单流水号
    private String admissionNo;
    //住院总费用
    private BigDecimal totalAmount;
    //模拟收入变化费用
    private BigDecimal poolOfIncomeChange;
    //统筹基金收入总费用
    private BigDecimal groupPoolOfIncome;
    //类型
    private String diagType;
    //入组结果
    private String groupDiseCode;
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
}

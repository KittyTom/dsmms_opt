package com.org.dsmms.busi.settl.vo;

import com.org.dsmms.common.annotation.Excel;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2022-12-28 16:26
 * @Describe
 */
@Data
public class SimulatedVo {
    //部门名称
    @Excel(name = "部门名称")
    private String departmentName;
    //部门id
    private String deptId;
    //医保分组名称
    @Excel(name = "DIP分组编码")
    private String groupCode;
    @Excel(name = "DIP分组名称")
    private String groupName;
    @Excel(name = "医生名称")
    private String doctorName;
//    @Excel(name = "医生编号")
    private String doctorCode;
    //总金额
    @Excel(name = "总金额")
    private BigDecimal totalAmount;

    //总金额占比
    @Excel(name = "总金额占比")
    private BigDecimal amountProportion;
    //总金额同比
    @Excel(name = "总金额同比",defaultValue = "0")
    private BigDecimal amountOnYear;
    //DIP统筹基金收入
    @Excel(name = "DIP统筹基金收入")
    private BigDecimal dipPoolOfIncome;
    @Excel(name = "DIP统筹基金收入占比")
    private BigDecimal dipPoolOfIncomeProportion;
    @Excel(name = "DIP统筹基金收入同比",defaultValue = "0")
    private BigDecimal dipPoolOfIncomeOnYear;
    //统筹基金收入变化
    @Excel(name = "统筹基金收入变化")
    private BigDecimal poolOfIncomeChange;
    @Excel(name = "统筹基金收入变化占比")
    private BigDecimal poolOfIncomeChangeProportion;
    @Excel(name = "统筹基金收入变化同比",defaultValue = "0")
    private BigDecimal poolOfIncomeChangeOnYear;
    //原统筹支付费用（元）
    @Excel(name = "原统筹支付费用")
    private BigDecimal oldPoolOfIncome;
    @Excel(name = "原统筹支付费用占比")
    private BigDecimal oldPoolOfIncomeProportion;
    @Excel(name = "原统筹支付费用同比",defaultValue = "0")
    private BigDecimal oldPoolOfIncomeOnYear;

}

package com.org.dsmms.busi.settl.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author 不知名小卒
 * @create 2023-01-05 12:43
 * @Describe
 */
@Data
@ApiModel("总览数据")
public class SettleMentListOverVo {
    //总金额
    @ApiModelProperty("总金额")
    private BigDecimal totalAmount;
    //总金额占比

    @ApiModelProperty("总金占比")
    private Double amountProportion;
    //总金额同比
    @ApiModelProperty("总金额同比")
    private Double amountOnYear;
    //DIP统筹基金收入

    @ApiModelProperty("DIP统筹基金收入")
    private BigDecimal dipPoolOfIncome;


    @ApiModelProperty("DIP统筹基金占比")
    private Double dipPoolOfIncomeProportion;

    @ApiModelProperty("DIP统筹基金同比")
    private Double dipPoolOfIncomeOnYear;
    //统筹基金收入变化
    @ApiModelProperty("DIP统筹基金收入变化")
    private BigDecimal poolOfIncomeChange;
    @ApiModelProperty("DIP统筹基金收入变化占比")
    private Double poolOfIncomeChangeProportion;
    @ApiModelProperty("DIP统筹基金收入同比")
    private Double poolOfIncomeChangeOnYear;
    //原统筹支付费用（元）
    @ApiModelProperty("原统筹支付费用")
    private BigDecimal oldPoolOfIncome;
    @ApiModelProperty("原统筹支付费用占比")
    private Double oldPoolOfIncomeProportion;
    @ApiModelProperty("原统筹支付费用同比")
    private Double oldPoolOfIncomeOnYear;
    //亏损费用
    @ApiModelProperty("亏损费用")
    private BigDecimal lossCost;
    @ApiModelProperty("亏损费用同比")
    private Double lossCostIncomeOnYear;
    //亏损数
    @ApiModelProperty("亏损数")
    private Double lostNumber;
    @ApiModelProperty("亏损数同比")
    private Double lostNumberIncomeOnYear;
    //亏损科室数量
    @ApiModelProperty("亏损科室数量")
    private int lostDeptNumber;
    @ApiModelProperty("亏损科室数量同比")
    private Double lostDeptNumberIncomeOnYear;

    //费用正常病例
    private Double AllNumber;
    @ApiModelProperty("费用正常病例")
    private Double normalCaseNumber;
    @ApiModelProperty("费用正常病例占比")
    private Double normalCaseNumberProportion;
    @ApiModelProperty("费用正常病例同比")
    private Double normalCaseNumberIncomeOnYear;
    //费用高病例
    @ApiModelProperty("费用高病例")
    private Double highCaseNumber;
    @ApiModelProperty("费用高病例占比")
    private Double highCaseNumberProportion;
    @ApiModelProperty("费用高病例同比")
    private Double highCaseNumberIncomeOnYear;
    //未入组病例
    @ApiModelProperty("未入组病例")
    private int problemNumber;
    @ApiModelProperty("未入组病例占比")
    private Double problemNumberProportion;
    @ApiModelProperty("未入组病例同比")
    private Double problemNumberIncomeOnYear;
    //质控总清单数量
    @ApiModelProperty("质控清单总数")
    private Double verifTotalNumber;
    @ApiModelProperty("质控清单总数同比")
    private Double verifTotalNumberIncomeOnYear;
    //质控总问题数量
    @ApiModelProperty("质控总问题数量")
    private Double verifProblemNumber;
    @ApiModelProperty("总控总问题数量同比")
    private Double verifProblemNumberIncomeOnYear;

}



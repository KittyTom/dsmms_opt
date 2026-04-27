package com.org.dsmms.busi.settl.vo.operationAnalysis;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.org.dsmms.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

/**
 * @author 不知名小卒
 * @create 2023-11-10 16:29
 * @Describe 多维报表分析列表
 */
@ApiModel("多维报表分析列表")
@Data
public class ReportListVo implements Comparable<ReportListVo> {
    //科室代码
    @ApiModelProperty("科室代码")
    private String deptCode;
    //科室名称
    @ApiModelProperty("科室名称")
    @Excel(name = "科室名称", defaultValue = "-")
    private String deptName;
    //医保病例总数
    @ApiModelProperty("医保病例总数")
    ////@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "医保病例总数", defaultValue = "-")
    private Integer medicalNum;
    @ApiModelProperty("医保病例总数占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "医保病例总数占比", defaultValue = "-")
    private Double medicalNumProportion;
    @ApiModelProperty("医保病例总数同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "医保病例总数同比", defaultValue = "-")
    private Double medicalNumMoMPercentage;
    @ApiModelProperty("医保病例总数环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "医保病例总数环比", defaultValue = "-")
    private Double medicalNumYoYPercentage;
    //出院病例数
    @ApiModelProperty("出院病例总数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "出院病例总数", defaultValue = "-")
    private Integer disChargeNum;
    @ApiModelProperty("出院病例总数占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "出院病例总数占比", defaultValue = "-")
    private Double disChargeNumProportion;
    @ApiModelProperty("出院病例总数同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "出院病例总数同比", defaultValue = "-")
    private Double disChargeNumMoMPercentage;
    @ApiModelProperty("出院病例总数环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "出院病例总数环比", defaultValue = "-")
    private Double disChargeNumYoYPercentage;
    //入组病例数
    @ApiModelProperty("入组病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "入组病例数", defaultValue = "-")
    private Integer inGroupNum;
    @ApiModelProperty("入组病例数占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "入组病例数占比", defaultValue = "-")
    private Double inGroupNumProportion;
    @ApiModelProperty("入组病例数同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "入组病例数同比", defaultValue = "-")
    private Double inGroupNumMoMPercentage;
    @ApiModelProperty("入组病例数环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "入组病例数环比", defaultValue = "-")
    private Double inGroupNumYoYPercentage;
    //未入组病例（例）
    @ApiModelProperty("未入组病例（例）")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "未入组病例（例）", defaultValue = "-")
    private Integer notIntoGroupNum;
    //占比%
    @ApiModelProperty("未入组病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "未入组病例占比", defaultValue = "-")
    private Double notIntoGroupNumProportion;
    //同比%
    @ApiModelProperty("未入组病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "未入组病例同比", defaultValue = "-")
    private Double notIntoGroupNumYoYPercentage;
    //环比
    @ApiModelProperty("未入组病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "未入组病例环比", defaultValue = "-")
    private Double notIntoGroupNumMoMPercentage;

    //入组率
    @ApiModelProperty("入组率")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "入组率", defaultValue = "-")
    private BigDecimal enrollmentRate;
    //占比%
    @ApiModelProperty("入组率占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "入组率占比", defaultValue = "-")
    private Double enrollmentRateProportion;
    //入组率环比
    @ApiModelProperty("入组率环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "入组率环比", defaultValue = "-")
    private Double enrollmentRateMoMPercentage;
    //入组率同比
    @ApiModelProperty("入组率同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "入组率同比", defaultValue = "-")
    private Double enrollmentRateYoYPercentage;


    //病组（种）数
    @ApiModelProperty("病组（种）数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "病组（种）数", defaultValue = "-")
    private Integer diseaseNum;
    @ApiModelProperty("病组（种）数占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "病组（种）数占比", defaultValue = "-")
    private Double diseaseNumProportion;
    @ApiModelProperty("病组（种）数环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "病组（种）数环比", defaultValue = "-")
    private Double diseaseNumMoMPercentage;
    @ApiModelProperty("病组（种）数同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "病组（种）数同比", defaultValue = "-")
    private Double diseaseNumYoYPercentage;
    @JsonIgnore
    private Set<String> groupCodeList;

    //低风险组死亡率%
    @JsonIgnore
    private Integer lowCaseGroupDeathNum;
    @ApiModelProperty("低风险组死亡率%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "低风险组死亡率", defaultValue = "-")
    private BigDecimal lowCaseGroupDeathRate;
    @ApiModelProperty("低风险组死亡率占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "低风险组死亡率占比", defaultValue = "-")
    private Double lowCaseGroupDeathRateProportion;
    @ApiModelProperty("低风险组死亡率环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "低风险组死亡率环比", defaultValue = "-")
    private Double lowCaseGroupDeathRateMoMPercentage;
    @ApiModelProperty("低风险组死亡率同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "低风险组死亡率同比", defaultValue = "-")
    private Double lowCaseGroupDeathRateYoYPercentage;

    //排除组病例数
    @ApiModelProperty("排除组病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "排除组病例数", defaultValue = "-")
    private Integer excludeNum;
    @ApiModelProperty("排除组病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "排除组病例占比", defaultValue = "-")
    private Double excludeNumProportion;
    @ApiModelProperty("排除组病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "排除组病例环比", defaultValue = "-")
    private Double excludeNumYoYPercentage;
    @ApiModelProperty("排除组病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "排除组病例同比", defaultValue = "-")
    private Double excludeNumMoMPercentage;


    //标准RW
    @ApiModelProperty("标准RW")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "标准RW", defaultValue = "-")
    private BigDecimal levelRw;
    @ApiModelProperty("标准RW占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "标准RW占比", defaultValue = "-")
    private Double levelRwProportion;
    @ApiModelProperty("标准RW环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "标准RW环比", defaultValue = "-")
    private Double levelRwMoMPercentage;
    @ApiModelProperty("标准RW同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "标准RW同比", defaultValue = "-")
    private Double levelRwYoYPercentage;


    //结算RW   SETTLE_RW
    @ApiModelProperty("结算RW")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "结算RW", defaultValue = "-")
    private BigDecimal settleRw;
    @ApiModelProperty("结算RW占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "结算RW占比", defaultValue = "-")
    private Double settleRwProportion;
    @ApiModelProperty("结算RW环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "结算RW环比", defaultValue = "-")
    private Double settleRwMoMPercentage;
    @ApiModelProperty("结算RW同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "结算RW同比", defaultValue = "-")
    private Double settleRwYoYPercentage;

    //支付标注  PAY_LEVEL
    @ApiModelProperty("支付标准")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "支付标准", defaultValue = "-")
    private BigDecimal payLevel;
    @JsonIgnore
    private BigDecimal payLevelSum;
    @ApiModelProperty("支付标准占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "支付标准占比", defaultValue = "-")
    private Double payLevelProportion;
    @ApiModelProperty("支付标准环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "支付标准环比", defaultValue = "-")
    private Double payLevelMoMPercentage;
    @ApiModelProperty("支付标准同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "支付标准同比", defaultValue = "-")
    private Double payLevelYoYPercentage;

    //结算标准  SETTLE_LEVEL
    @ApiModelProperty("结算标准")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "结算标准", defaultValue = "-")
    private BigDecimal settleLevel;
    @ApiModelProperty("结算标准占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "结算标准占比", defaultValue = "-")
    private Double settleLevelProportion;
    @ApiModelProperty("结算标准环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "结算标准环比", defaultValue = "-")
    private Double settleLevelMoMPercentage;
    @ApiModelProperty("结算标准同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "结算标准同比", defaultValue = "-")
    private Double settleLevelYoYPercentage;

    //    住院总费用      TOTAL_AMOUNT
    @ApiModelProperty("住院总费用")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "住院总费用", defaultValue = "-")
    private BigDecimal totalAmount;
    @ApiModelProperty("住院总费用占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "住院总费用占比", defaultValue = "-")
    private Double totalAmountProportion;
    @ApiModelProperty("住院总费用环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "住院总费用环比", defaultValue = "-")
    private Double totalAmountMoMPercentage;
    @ApiModelProperty("住院总费用同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "住院总费用同比", defaultValue = "-")
    private Double totalAmountYoYPercentage;

    //    例均住院费用   HOS_EXPENSES_AV
    @ApiModelProperty("例均住院费用")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均住院费用", defaultValue = "-")
    private BigDecimal hosExpensesAv;
    @ApiModelProperty("例均住院费用占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均住院费用占比", defaultValue = "-")
    private Double hosExpensesAvProportion;
    @ApiModelProperty("例均住院费用环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均住院费用环比", defaultValue = "-")
    private Double hosExpensesAvMoMPercentage;
    @ApiModelProperty("例均住院费用同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均住院费用同比", defaultValue = "-")
    private Double hosExpensesAvYoYPercentage;

    //    原统筹支付总费用  oldPoolOfIncome
    @ApiModelProperty("原统筹支付总费用")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "原统筹支付总费用", defaultValue = "-")
    private BigDecimal oldPoolOfIncome;
    @ApiModelProperty("原统筹支付总费用占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "原统筹支付总费用占比", defaultValue = "-")
    private Double oldPoolOfIncomeProportion;
    @ApiModelProperty("原统筹支付总费用环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "原统筹支付总费用环比", defaultValue = "-")
    private Double oldPoolOfIncomeMoMPercentage;
    @ApiModelProperty("原统筹支付总费用同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "原统筹支付总费用同比", defaultValue = "-")
    private Double oldPoolOfIncomeYoYPercentage;

    //    模拟统筹基金收入  GROUP_PLAN_AS_WHOLE_AMOUNT
    @ApiModelProperty("模拟统筹基金收入")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "模拟统筹基金收入", defaultValue = "-")
    private BigDecimal groupPlanAsWholeAmount;
    @ApiModelProperty("模拟统筹基金收入占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "模拟统筹基金收入占比", defaultValue = "-")
    private Double groupPlanAsWholeAmountProportion;
    @ApiModelProperty("模拟统筹基金收入环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "模拟统筹基金收入环比", defaultValue = "-")
    private Double groupPlanAsWholeAmountMoMPercentage;
    @ApiModelProperty("模拟统筹基金收入同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "模拟统筹基金收入同比", defaultValue = "-")
    private Double groupPlanAsWholeAmountYoYPercentage;

    //    模拟统筹基金收入变化 POOL_OF_IN_COME_CHANGE
    @ApiModelProperty("模拟统筹基金收入变化")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "模拟统筹基金收入变化", defaultValue = "-")
    private BigDecimal poolOfIncomeChange;
    @ApiModelProperty("模拟统筹基金收入变化占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "模拟统筹基金收入变化占比", defaultValue = "-")
    private Double poolOfIncomeChangeProportion;
    @ApiModelProperty("模拟统筹基金收入变化环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "模拟统筹基金收入变化环比", defaultValue = "-")
    private Double poolOfIncomeChangeMoMPercentage;
    @ApiModelProperty("模拟统筹基金收入变化同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "模拟统筹基金收入变化同比", defaultValue = "-")
    private Double poolOfIncomeChangeYoYPercentage;
    //    例均模拟统筹基金收入变化 POOL_OF_IN_COME_CHANGE_AV
    @ApiModelProperty("例均模拟统筹基金收入变化")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均模拟统筹基金收入变化", defaultValue = "-")
    private BigDecimal poolOfIncomeChangeAv;
    @ApiModelProperty("例均模拟统筹基金收入变化占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均模拟统筹基金收入变化占比", defaultValue = "-")
    private Double poolOfIncomeChangeAvProportion;
    @ApiModelProperty("例均模拟统筹基金收入变化环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均模拟统筹基金收入变化环比", defaultValue = "-")
    private Double poolOfIncomeChangeAvMoMPercentage;
    @ApiModelProperty("例均模拟统筹基金收入变化同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均模拟统筹基金收入变化同比", defaultValue = "-")
    private Double poolOfIncomeChangeAvYoYPercentage;

    //    平均住院日总和院内
    @JsonIgnore
    private BigDecimal hospActDayAvSum;
    @ApiModelProperty("例均平均住院日 (院内）")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均平均住院日 (院内", defaultValue = "-")
    private BigDecimal hospActDayAv;
    @ApiModelProperty("例均平均住院日 (院内）占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均平均住院日 (院内）占比", defaultValue = "-")
    private Double hospActDayAvProportion;
    @ApiModelProperty("例均平均住院日 (院内）环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均平均住院日 (院内）环比", defaultValue = "-")
    private Double hospActDayAvMoMPercentage;
    @ApiModelProperty("例均平均住院日 (院内）同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均平均住院日 (院内）同比", defaultValue = "-")
    private Double hospActDayAvYoYPercentage;
    @JsonIgnore
    private BigDecimal hospDayAvSum;
    //    例均平均住院日  hospDayAv
    @ApiModelProperty("例均平均住院日(标准)")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均平均住院日(标准)", defaultValue = "-")
    private BigDecimal hospDayAv;
    @ApiModelProperty("例均平均住院日(标准)占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均平均住院日(标准)占比", defaultValue = "-")
    private Double hospDayAvProportion;
    @ApiModelProperty("例均平均住院日(标准)环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均平均住院日(标准)环比", defaultValue = "-")
    private Double hospDayAvMoMPercentage;
    @ApiModelProperty("例均平均住院日(标准)同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "例均平均住院日(标准)同比", defaultValue = "-")
    private Double hospDayAvYoYPercentage;
    //    总标准RW        levelRwTotal
    @ApiModelProperty("总标准RW ")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "总标准RW", defaultValue = "-")
    private BigDecimal levelRwTotal;
    @ApiModelProperty("总标准RW 占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "总标准RW 占比", defaultValue = "-")
    private Double levelRwTotalProportion;
    @ApiModelProperty("总标准RW 环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "总标准RW 环比", defaultValue = "-")
    private Double levelRwTotalMoMPercentage;
    @ApiModelProperty("总标准RW 同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "总标准RW 同比", defaultValue = "-")
    private Double levelRwTotalYoYPercentage;
    //    总结算RW        settleRwTotal
    @ApiModelProperty("总结算RW")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "总结算RW", defaultValue = "-")
    private BigDecimal settleRwTotal;
    @ApiModelProperty("总结算RW占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "总结算RW占比", defaultValue = "-")
    private Double settleRwTotalProportion;
    @ApiModelProperty("总结算RW环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "总结算RW环比", defaultValue = "-")
    private Double settleRwTotalMoMPercentage;
    @ApiModelProperty("总结算RW同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "总结算RW同比", defaultValue = "-")
    private Double settleRwTotalYoYPercentage;
    //    CMI                   CMI
    @ApiModelProperty("CMI")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "CMI", defaultValue = "-")
    private BigDecimal CMIIndex;
    @ApiModelProperty("CMI占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "CMI占比", defaultValue = "-")
    private Double CMIIndexProportion;
    @ApiModelProperty("CMI环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "CMI环比", defaultValue = "-")
    private Double CMIIndexMoMPercentage;
    @ApiModelProperty("CMI 同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "CMI 同比", defaultValue = "-")
    private Double CMIIndexYoYPercentage;
    //    费用消耗指数   feeCostIndex
    @ApiModelProperty("费用消耗指数 ")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用消耗指数", defaultValue = "-")
    private BigDecimal feeCostIndex;
    @ApiModelProperty("费用消耗指数 占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用消耗指数 占比", defaultValue = "-")
    private Double feeCostIndexProportion;
    @ApiModelProperty("费用消耗指数 环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用消耗指数 环比", defaultValue = "-")
    private Double feeCostIndexMoMPercentage;
    @ApiModelProperty("费用消耗指数 同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用消耗指数 同比", defaultValue = "-")
    private Double feeCostIndexYoYPercentage;
    //    时间消耗指数   timeCostIndex
    @ApiModelProperty("时间消耗指数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "时间消耗指数", defaultValue = "-")
    private BigDecimal timeCostIndex;
    @ApiModelProperty("时间消耗指数占比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "时间消耗指数占比", defaultValue = "-")
    private Double timeCostIndexProportion;
    @ApiModelProperty("时间消耗指数环比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "时间消耗指数环比", defaultValue = "-")
    private Double timeCostIndexMoMPercentage;
    @ApiModelProperty("时间消耗指数同比")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "时间消耗指数同比", defaultValue = "-")
    private Double timeCostIndexYoYPercentage;

    //费用极高
    @ApiModelProperty("费用极高病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用极高病例数", defaultValue = "-")
    private Integer highCaseNum;
    @ApiModelProperty("费用极高病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用极高病例占比", defaultValue = "-")
    private Double highCaseNumProportion;
    @ApiModelProperty("费用极高病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用极高病例环比", defaultValue = "-")
    private Double highCaseNumYoYPercentage;
    @ApiModelProperty("费用极高病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用极高病例同比", defaultValue = "-")
    private Double highCaseNumMoMPercentage;

    //费用正常
    @ApiModelProperty("费用正常病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用正常病例数", defaultValue = "-")
    private Integer normalCaseNum;
    @ApiModelProperty("费用正常病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用正常病例占比", defaultValue = "-")
    private Double normalCaseNumProportion;
    @ApiModelProperty("费用正常病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用正常病例环比", defaultValue = "-")
    private Double normalCaseNumYoYPercentage;
    @ApiModelProperty("费用正常病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用正常病例同比", defaultValue = "-")
    private Double normalCaseNumMoMPercentage;
    //费用极低
    @ApiModelProperty("费用极低病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用极低病例数", defaultValue = "-")
    private Integer lowCaseNum;
    @ApiModelProperty("费用极低病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用极低病例占比", defaultValue = "-")
    private Double lowCaseNumProportion;
    @ApiModelProperty("费用极低病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用极低病例环比", defaultValue = "-")
    private Double lowCaseNumYoYPercentage;
    @ApiModelProperty("费用极低病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "费用极低病例同比", defaultValue = "-")
    private Double lowCaseNumMoMPercentage;
    //超长住院
    @ApiModelProperty("超长住院病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "超长住院病例数", defaultValue = "-")
    private Integer longCaseNum;
    @ApiModelProperty("超长住院病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "超长住院病例占比", defaultValue = "-")
    private Double longCaseNumProportion;
    @ApiModelProperty("超长住院病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "超长住院病例环比", defaultValue = "-")
    private Double longCaseNumYoYPercentage;
    @ApiModelProperty("超长住院病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "超长住院病例同比", defaultValue = "-")
    private Double longCaseNumMoMPercentage;
    //QY组
    @ApiModelProperty("QY组病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "QY组病例数", defaultValue = "-")
    private Integer qyCaseNum;
    @ApiModelProperty("QY组病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "QY组病例占比", defaultValue = "-")
    private Double qyCaseNumProportion;
    @ApiModelProperty("QY组病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "QY组病例环比", defaultValue = "-")
    private Double qyCaseNumYoYPercentage;
    @ApiModelProperty("QY组病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "QY组病例同比", defaultValue = "-")
    private Double qyCaseNumMoMPercentage;
    //00组
    @ApiModelProperty("00组病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "00组病例数", defaultValue = "-")
    private Integer _00CaseNum;
    @ApiModelProperty("00组病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "00组病例占比", defaultValue = "-")
    private Double _00CaseNumProportion;
    @ApiModelProperty("00组病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "00组病例环比", defaultValue = "-")
    private Double _00CaseNumYoYPercentage;
    @ApiModelProperty("00组病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "00组病例同比", defaultValue = "-")
    private Double _00CaseNumMoMPercentage;
    //无分组结果病例数
    @ApiModelProperty("无分组结果病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "无分组结果病例数", defaultValue = "-")
    private Integer emptyNum;
    @ApiModelProperty("无分组结果率%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "无分组结果率", defaultValue = "-")
    private Double emptyNumProportion;
    @ApiModelProperty("无分组结果环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "无分组结果环比", defaultValue = "-")
    private Double emptyNumMoMPercentage;
    @ApiModelProperty("无分组结果同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "无分组结果同比", defaultValue = "-")
    private Double emptyNumYoYPercentage;
    //新技术
    @ApiModelProperty("新技术病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "新技术病例数", defaultValue = "-")
    private Integer innovateCaseNum;
    @ApiModelProperty("新技术组病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "新技术组病例占比", defaultValue = "-")
    private Double innovateCaseNumProportion;
    @ApiModelProperty("新技术组病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "新技术组病例环比", defaultValue = "-")
    private Double innovateCaseNumYoYPercentage;
    @ApiModelProperty("新技术组病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "新技术组病例同比", defaultValue = "-")
    private Double innovateCaseNumMoMPercentage;
    //据实支付
    @ApiModelProperty("据实支付病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "据实支付病例数", defaultValue = "-")
    private Integer actualCaseNum;
    @ApiModelProperty("据实支付病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "据实支付病例占比", defaultValue = "-")
    private Double actualCaseNumProportion;
    @ApiModelProperty("据实支付病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "据实支付病例环比", defaultValue = "-")
    private Double actualCaseNumYoYPercentage;
    @ApiModelProperty("据实支付病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "据实支付病例同比", defaultValue = "-")
    private Double actualCaseNumMoMPercentage;
    //未知结果
    @ApiModelProperty("未知结果病例数")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "未知结果病例数", defaultValue = "-")
    private Integer problemCaseNum;
    @ApiModelProperty("未知结果病例占比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "未知结果病例占比", defaultValue = "-")
    private Double problemCaseNumProportion;
    @ApiModelProperty("未知结果病例环比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "未知结果病例环比", defaultValue = "-")
    private Double problemCaseNumYoYPercentage;
    @ApiModelProperty("未知结果病例同比%")
    //@JsonInclude(JsonInclude.Include.NON_NULL)
    @Excel(name = "未知结果病例同比", defaultValue = "-")
    private Double problemCaseNumMoMPercentage;

    @Override
    public int compareTo(ReportListVo reportListVo) {
        if (this.getEnrollmentRate() != null && reportListVo.getEnrollmentRate() != null) {
            if (reportListVo.getEnrollmentRate().compareTo(this.getEnrollmentRate()) < 0) {
                return -1;
            } else if (reportListVo.getEnrollmentRate().compareTo(this.getEnrollmentRate()) > 0) {
                return 1;
            } else {
                return 0;
            }
        }
        return -1;
    }

}

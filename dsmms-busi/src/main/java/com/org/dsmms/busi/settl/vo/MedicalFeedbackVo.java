package com.org.dsmms.busi.settl.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-02-17 17:38
 * @Describe
 */
@Data
public class MedicalFeedbackVo {
    /**
     * 记录主键
     */
    private Long medicalFeedbackId;

    /**
     * 结算流水号
     */
    @ApiModelProperty("结算流水号")
    private String billNo;

    /**
     * 结算日期
     */
    @ApiModelProperty("结算日期")
    private Date billDate;
    /**
     * 病案号
     */
    @ApiModelProperty("病案号")
    private String medicalRecordId;

    @ApiModelProperty("清单号")
    private String medicalHomepageId;

    /**
     * 姓名
     */
    @ApiModelProperty("姓名")
    private String patientName;

    /**
     * 内部病案号，为了防止和导入数据区分
     */
    @ApiModelProperty("内部病案号，为了防止和导入数据区分")
    private String medicalRecordInnerId;

    /**
     * 出院科室
     */
    @ApiModelProperty("出院科室")
    private String deptCode;

    /**
     * 出院科室名称
     */
    @ApiModelProperty("出院科室名称")
    private String deptName;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    private String admissionNo;

    /**
     * 医保类型
     */
    @ApiModelProperty("医保类型")
    private String insuranceType;

    /**
     * 医保类型名称
     */
    @ApiModelProperty("医保类型名称")
    private String insuranceTypeName;

    /**
     * 医保统筹病种类型
     */
    @ApiModelProperty("医保统筹病种类型")
    private String medicalPlanDiagType;

    /**
     * 医保统筹病种类型名称
     */
    @ApiModelProperty("医保统筹病种类型名称")
    private String medicalPlanDiagName;

    /**
     * 医保统筹入组结算类型
     */
    @ApiModelProperty("医保统筹入组结算类型")
    private String medicalPlanGroupSettType;

    /**
     * 出院时间
     */
    @ApiModelProperty("出院时间")
    private Date dischargeDate;


    /**
     * 医保统筹入组结算类型名称
     */
    @ApiModelProperty("医保统筹入组结算类型名称")
    private String medicalPlanGroupSettName;

    /**
     * 医保统筹入组编码
     */
    @ApiModelProperty("医保统筹入组编码")
    private String medicalPlanGroupCode;

    /**
     * 医保统筹入组名称
     */
    @ApiModelProperty("医保统筹入组名称")
    private String medicalPlanGroupName;

    /**
     * 医保统筹医疗总费用
     */
    @ApiModelProperty("医保统筹医疗总费用")
    private BigDecimal medicalPlanTotalAmount;


    /**
     * 医保统筹医疗总费用（字符）
     */
    @ApiModelProperty("医保统筹医疗总费用（字符）")
    private String medicalPlanTotal;

    /**
     * 医保统筹标准RW
     */
    @ApiModelProperty("医保统筹标准RW")
    private String medicalPlanLevel;

    /**
     * 医保统筹结算RW
     */
    @ApiModelProperty("医保统筹结算RW")
    private String medicalPlanSettRw;

    /**
     * 医保统筹支付点值（费率）
     */
    @ApiModelProperty("医保统筹支付点值（费率）")
    private String medicalPlanPayRatio;

    /**
     * 医保统筹支付标准
     */
    @ApiModelProperty("医保统筹支付标准")
    private BigDecimal medicalPlanLevelAmount;

    /**
     * 医保统筹应付金额
     */
    @ApiModelProperty("医保统筹应付金额")
    private BigDecimal medicalPlanShouldAmount;

    /**
     * 原统筹支付金额
     */
    @ApiModelProperty("原统筹支付金额")
    private BigDecimal originalPlanPayAmount;

    /**
     * 原统筹支付金额
     */
    @ApiModelProperty("原统筹支付金额(元)")
    private BigDecimal simulateOriginalPlanPayAmount;

    /**
     * 个人自付
     */
    @ApiModelProperty("个人自付")
    private BigDecimal personalPayAmount;

    /**
     * 次要手术及操作名称
     */
    @ApiModelProperty("次要手术及操作名称")
    private String subOperNameSt;
    //DIP统筹基金收入
    @ApiModelProperty("DIP统筹基金收入")
    private BigDecimal dipPlanAsWholeAmount;
    //统筹基金收入变化
    @ApiModelProperty("统筹基金收入变化")
    private BigDecimal PlanAsWholeChange;

    /**
     * 备份字段名称2
     */
    @ApiModelProperty("")
    private String backNameNd;
    //医生姓名
    private String doctorName;
    @ApiModelProperty("模拟入组编码")
    private String simulateGroupCode;
    @ApiModelProperty("模拟入组名称")
    private String simulateGroupName;
    @ApiModelProperty("模拟医保统筹医疗总费用")
    private BigDecimal simulateMedicalPlanTotalAmount;
    @ApiModelProperty("模拟分值")
    private BigDecimal simulateScore;
    @ApiModelProperty("模拟医保统筹支付")
    private BigDecimal simulateAmount;
    @ApiModelProperty("总费用与原总费用差异")
    private BigDecimal totalDifference;
    @ApiModelProperty("医保统筹支付与原统筹差异")
    private BigDecimal medicalPlanDifference;

    /**
     * 离院方式
     */
    @ApiModelProperty("离院方式")
    private String leaveHospitalType;
    /**
     * 分组一致性
     */
    @ApiModelProperty("分组一致性")
    private String isSame;


}

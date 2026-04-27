package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 数据编码校验结果明细对象 verif_audit_batch_detail
 *
 * @author Captain
 * @date 2023-06-08
 */
@ApiModel("审核详情结果")
public class VerifAuditBatchDetail extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifAuditBatchDetailId;

    /**
     * 数据编码校验结果表主键
     */
    private Long verifAuditBatchId;

    /**
     * 校验数据的主键
     */
    private String objId;

    /**
     * 校验数据的序号
     */
    private String objNbr;

    /**
     * 校验数据其他关键属性
     */
    private String objOtherId;

    /**
     * 校验数据其他关键序号
     */
    private String objOtherNbr;

    /**
     * 记录审核规则表主键
     */
    @ApiModelProperty("记录审核规则表主键")
    private Long verifAuditRuleDictId;

    /**
     * 审核规则代码
     */
    @ApiModelProperty("审核规则代码")
    private String verifAuditRuleDictCode;

    /**
     * 审核规则名称
     */
    @ApiModelProperty("审核规则名称")
    private String verifAuditRuleDictName;

    /**
     * 审核字段代码
     */
    @ApiModelProperty("审核字段代码")
    private String auditColumnCode;

    /**
     * 审核字段名称
     */
    @ApiModelProperty("审核字段名称")
    private String auditColumnName;

    /**
     * 审核字段数量
     */
    @ApiModelProperty("审核字段数量")
    private String auditColumnNumber;

    /**
     * 一级违规类型编码
     */
    @ApiModelProperty("一级违规类型编码")
    private String firstAuditTypeCode;

    /**
     * 一级违规类型名称
     */
    @ApiModelProperty("一级违规类型名称")
    private String firstAuditTypeName;

    /**
     * 一级违规类型编码
     */
    @ApiModelProperty("一级违规类型编码")
    private String secondAuditTypeCode;

    /**
     * 一级违规类型名称
     */
    @ApiModelProperty("一级违规类型名称")
    private String secondAuditTypeName;

    /**
     * 违规金额
     */
    @ApiModelProperty("违规金额")
    private BigDecimal illegalAmount;

    /**
     * 审核结论
     */
    @ApiModelProperty("审核结论")
    private String auditMsg;

    /**
     * 审核依据
     */
    @ApiModelProperty("审核依据")
    private String auditPursuant;

    /**
     * 医保支付方式代码
     */
    @ApiModelProperty("医保支付方式代码")
    private String hipaymtdCode;

    /**
     * 医保支付方式名称
     */
    @ApiModelProperty("医保支付方式名称")
    private String hipaymtdName;

    /**
     * 应用场景代码
     */
    @ApiModelProperty("应用场景代码")
    private String usePositionCode;

    /**
     * 应用场景名称
     */
    @ApiModelProperty("应用场景名称")
    private String usePositionName;

    /**
     * 审核医疗类别代码
     */
    @ApiModelProperty("审核医疗类别代码")
    private String auditCureTypeCode;

    /**
     * 审核医疗类别名称
     */
    @ApiModelProperty("审核医疗类别名称")
    private String auditCureTypeName;

    /**
     * 门诊统计周期代码
     */
    @ApiModelProperty("门诊统计周期代码")
    private String statisPeriodOutpatientCode;

    /**
     * 门诊统计周期名称
     */
    @ApiModelProperty("门诊统计周期名称")
    private String statisPeriodOutpatientName;

    /**
     * 住院统计周期代码
     */
    @ApiModelProperty("住院统计周期代码")
    private String statisPeriodInpatientCode;

    /**
     * 住院统计周期名称
     */
    @ApiModelProperty("住院统计周期名称")
    private String statisPeriodInpatientName;

    /**
     * 规则性质代码
     */
    @ApiModelProperty("规则性质代码")
    private String auditNatureCode;

    /**
     * 规则性质名称
     */
    @ApiModelProperty("规则性质名称")
    private String auditNatureName;

    /**
     * 前端提示信息
     */
    @ApiModelProperty("前端提示信息")
    private String promptMessage;

    /**
     * 显示顺序
     */
    @ApiModelProperty("显示顺序")
    private Long showSort;


    public void setVerifAuditBatchDetailId(Long verifAuditBatchDetailId) {
        this.verifAuditBatchDetailId = verifAuditBatchDetailId;
    }

    public Long getVerifAuditBatchDetailId() {
        return verifAuditBatchDetailId;
    }

    public void setVerifAuditBatchId(Long verifAuditBatchId) {
        this.verifAuditBatchId = verifAuditBatchId;
    }

    public Long getVerifAuditBatchId() {
        return verifAuditBatchId;
    }

    public void setObjId(String objId) {
        this.objId = objId;
    }

    public String getObjId() {
        return objId;
    }

    public void setObjNbr(String objNbr) {
        this.objNbr = objNbr;
    }

    public String getObjNbr() {
        return objNbr;
    }

    public void setObjOtherId(String objOtherId) {
        this.objOtherId = objOtherId;
    }

    public String getObjOtherId() {
        return objOtherId;
    }

    public void setObjOtherNbr(String objOtherNbr) {
        this.objOtherNbr = objOtherNbr;
    }

    public String getObjOtherNbr() {
        return objOtherNbr;
    }

    public void setVerifAuditRuleDictId(Long verifAuditRuleDictId) {
        this.verifAuditRuleDictId = verifAuditRuleDictId;
    }

    public Long getVerifAuditRuleDictId() {
        return verifAuditRuleDictId;
    }

    public void setVerifAuditRuleDictCode(String verifAuditRuleDictCode) {
        this.verifAuditRuleDictCode = verifAuditRuleDictCode;
    }

    public String getVerifAuditRuleDictCode() {
        return verifAuditRuleDictCode;
    }

    public void setVerifAuditRuleDictName(String verifAuditRuleDictName) {
        this.verifAuditRuleDictName = verifAuditRuleDictName;
    }

    public String getVerifAuditRuleDictName() {
        return verifAuditRuleDictName;
    }

    public void setAuditColumnCode(String auditColumnCode) {
        this.auditColumnCode = auditColumnCode;
    }

    public String getAuditColumnCode() {
        return auditColumnCode;
    }

    public void setAuditColumnName(String auditColumnName) {
        this.auditColumnName = auditColumnName;
    }

    public String getAuditColumnName() {
        return auditColumnName;
    }

    public void setAuditColumnNumber(String auditColumnNumber) {
        this.auditColumnNumber = auditColumnNumber;
    }

    public String getAuditColumnNumber() {
        return auditColumnNumber;
    }

    public String getPromptMessage() {
        return promptMessage;
    }

    public void setPromptMessage(String promptMessage) {
        this.promptMessage = promptMessage;
    }

    public void setFirstAuditTypeCode(String firstAuditTypeCode) {
        this.firstAuditTypeCode = firstAuditTypeCode;
    }

    public String getFirstAuditTypeCode() {
        return firstAuditTypeCode;
    }

    public void setFirstAuditTypeName(String firstAuditTypeName) {
        this.firstAuditTypeName = firstAuditTypeName;
    }

    public String getFirstAuditTypeName() {
        return firstAuditTypeName;
    }

    public void setSecondAuditTypeCode(String secondAuditTypeCode) {
        this.secondAuditTypeCode = secondAuditTypeCode;
    }

    public String getSecondAuditTypeCode() {
        return secondAuditTypeCode;
    }

    public void setSecondAuditTypeName(String secondAuditTypeName) {
        this.secondAuditTypeName = secondAuditTypeName;
    }

    public String getSecondAuditTypeName() {
        return secondAuditTypeName;
    }

    public void setIllegalAmount(BigDecimal illegalAmount) {
        this.illegalAmount = illegalAmount;
    }

    public BigDecimal getIllegalAmount() {
        return illegalAmount;
    }

    public void setAuditMsg(String auditMsg) {
        this.auditMsg = auditMsg;
    }

    public String getAuditMsg() {
        return auditMsg;
    }

    public void setAuditPursuant(String auditPursuant) {
        this.auditPursuant = auditPursuant;
    }

    public String getAuditPursuant() {
        return auditPursuant;
    }

    public void setHipaymtdCode(String hipaymtdCode) {
        this.hipaymtdCode = hipaymtdCode;
    }

    public String getHipaymtdCode() {
        return hipaymtdCode;
    }

    public void setHipaymtdName(String hipaymtdName) {
        this.hipaymtdName = hipaymtdName;
    }

    public String getHipaymtdName() {
        return hipaymtdName;
    }

    public void setUsePositionCode(String usePositionCode) {
        this.usePositionCode = usePositionCode;
    }

    public String getUsePositionCode() {
        return usePositionCode;
    }

    public void setUsePositionName(String usePositionName) {
        this.usePositionName = usePositionName;
    }

    public String getUsePositionName() {
        return usePositionName;
    }

    public void setAuditCureTypeCode(String auditCureTypeCode) {
        this.auditCureTypeCode = auditCureTypeCode;
    }

    public String getAuditCureTypeCode() {
        return auditCureTypeCode;
    }

    public void setAuditCureTypeName(String auditCureTypeName) {
        this.auditCureTypeName = auditCureTypeName;
    }

    public String getAuditCureTypeName() {
        return auditCureTypeName;
    }

    public void setStatisPeriodOutpatientCode(String statisPeriodOutpatientCode) {
        this.statisPeriodOutpatientCode = statisPeriodOutpatientCode;
    }

    public String getStatisPeriodOutpatientCode() {
        return statisPeriodOutpatientCode;
    }

    public void setStatisPeriodOutpatientName(String statisPeriodOutpatientName) {
        this.statisPeriodOutpatientName = statisPeriodOutpatientName;
    }

    public String getStatisPeriodOutpatientName() {
        return statisPeriodOutpatientName;
    }

    public void setStatisPeriodInpatientCode(String statisPeriodInpatientCode) {
        this.statisPeriodInpatientCode = statisPeriodInpatientCode;
    }

    public String getStatisPeriodInpatientCode() {
        return statisPeriodInpatientCode;
    }

    public void setStatisPeriodInpatientName(String statisPeriodInpatientName) {
        this.statisPeriodInpatientName = statisPeriodInpatientName;
    }

    public String getStatisPeriodInpatientName() {
        return statisPeriodInpatientName;
    }

    public void setAuditNatureCode(String auditNatureCode) {
        this.auditNatureCode = auditNatureCode;
    }

    public String getAuditNatureCode() {
        return auditNatureCode;
    }

    public void setAuditNatureName(String auditNatureName) {
        this.auditNatureName = auditNatureName;
    }

    public String getAuditNatureName() {
        return auditNatureName;
    }

    public void setShowSort(Long showSort) {
        this.showSort = showSort;
    }

    public Long getShowSort() {
        return showSort;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifAuditBatchDetailId", getVerifAuditBatchDetailId())
                .append("verifAuditBatchId", getVerifAuditBatchId())
                .append("objId", getObjId())
                .append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId())
                .append("objOtherNbr", getObjOtherNbr())
                .append("verifAuditRuleDictId", getVerifAuditRuleDictId())
                .append("verifAuditRuleDictCode", getVerifAuditRuleDictCode())
                .append("verifAuditRuleDictName", getVerifAuditRuleDictName())
                .append("auditColumnCode", getAuditColumnCode())
                .append("auditColumnName", getAuditColumnName())
                .append("auditColumnNumber", getAuditColumnNumber())
                .append("firstAuditTypeCode", getFirstAuditTypeCode())
                .append("firstAuditTypeName", getFirstAuditTypeName())
                .append("secondAuditTypeCode", getSecondAuditTypeCode())
                .append("secondAuditTypeName", getSecondAuditTypeName())
                .append("illegalAmount", getIllegalAmount())
                .append("auditMsg", getAuditMsg())
                .append("auditPursuant", getAuditPursuant())
                .append("hipaymtdCode", getHipaymtdCode())
                .append("hipaymtdName", getHipaymtdName())
                .append("usePositionCode", getUsePositionCode())
                .append("usePositionName", getUsePositionName())
                .append("auditCureTypeCode", getAuditCureTypeCode())
                .append("auditCureTypeName", getAuditCureTypeName())
                .append("statisPeriodOutpatientCode", getStatisPeriodOutpatientCode())
                .append("statisPeriodOutpatientName", getStatisPeriodOutpatientName())
                .append("statisPeriodInpatientCode", getStatisPeriodInpatientCode())
                .append("statisPeriodInpatientName", getStatisPeriodInpatientName())
                .append("auditNatureCode", getAuditNatureCode())
                .append("auditNatureName", getAuditNatureName())
                .append("showSort", getShowSort())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("remark", getRemark())
                .toString();
    }
}

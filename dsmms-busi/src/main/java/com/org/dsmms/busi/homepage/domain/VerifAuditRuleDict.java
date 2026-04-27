package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 审核用数据校验规则信息对象 verif_audit_rule_dict
 *
 * @author Captain
 * @date 2023-06-10
 */
public class VerifAuditRuleDict extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifAuditRuleDictId;

    /**
     * 规则序号
     */
    private String ruleDictNbr;

    /**
     * 使用的方法名称
     */
    private String applyMethod;

    /**
     * 前置条件
     */
    private String preconditions;

    /**
     * 前置条件说明
     */
    private String preconditionsName;

    /**
     * 列英文名
     */
    private String enColumnName;

    /**
     * 列中文名
     */
    private String cnColumnName;

    /**
     * 规则提示信
     */
    private String tipsMsg;

    /**
     * 一级违规类型编码
     */
    private String firstAuditTypeCode;

    /**
     * 一级违规类型名称
     */
    private String firstAuditTypeName;

    /**
     * 一级违规类型编码
     */
    private String secondAuditTypeCode;

    /**
     * 一级违规类型名称
     */
    private String secondAuditTypeName;

    /**
     * 审核规则代码
     */
    private String verifAuditRuleDictCode;

    /**
     * 审核规则名称
     */
    private String verifAuditRuleDictName;

    /**
     * 规则性质代码
     */
    private String auditNatureCode;

    /**
     * 规则性质名称
     */
    private String auditNatureName;

    /**
     * 医保支付方式代码
     */
    private String hipaymtdCode;

    /**
     * 医保支付方式名称
     */
    private String hipaymtdName;

    /**
     * 应用场景代码
     */
    private String usePositionCode;

    /**
     * 应用场景名称
     */
    private String usePositionName;

    /**
     * 审核医疗类别代码
     */
    private String auditCureTypeCode;

    /**
     * 审核医疗类别名称
     */
    private String auditCureTypeName;

    /**
     * 显示顺序
     */
    private Long showSort;

    /**
     * 使用的入参类型
     */
    private String paramType;

    /**
     * 前置规则审核表达式
     */
    private String verifAuditRulePreExpression;

    /**
     * 核心规则审核表达式
     */
    private String verifAuditRuleExpression;

    /**
     * 记录属性规格默认取值
     */
    private String defaultValue;

    /**
     * 外部属性标识
     */
    private String extAttrId;

    /**
     * 第二种外部属性标识
     */
    private String grpAttrNbr;

    /**
     * 前置条件计算公式
     */
    private String precondFormulaMsg;

    /**
     * 条件计算公式
     */
    private String columnFormulaMsg;

    public void setVerifAuditRuleDictId(Long verifAuditRuleDictId) {
        this.verifAuditRuleDictId = verifAuditRuleDictId;
    }

    public Long getVerifAuditRuleDictId() {
        return verifAuditRuleDictId;
    }

    public void setRuleDictNbr(String ruleDictNbr) {
        this.ruleDictNbr = ruleDictNbr;
    }

    public String getRuleDictNbr() {
        return ruleDictNbr;
    }

    public void setApplyMethod(String applyMethod) {
        this.applyMethod = applyMethod;
    }

    public String getApplyMethod() {
        return applyMethod;
    }

    public void setPreconditions(String preconditions) {
        this.preconditions = preconditions;
    }

    public String getPreconditions() {
        return preconditions;
    }

    public void setPreconditionsName(String preconditionsName) {
        this.preconditionsName = preconditionsName;
    }

    public String getPreconditionsName() {
        return preconditionsName;
    }

    public void setEnColumnName(String enColumnName) {
        this.enColumnName = enColumnName;
    }

    public String getEnColumnName() {
        return enColumnName;
    }

    public void setCnColumnName(String cnColumnName) {
        this.cnColumnName = cnColumnName;
    }

    public String getCnColumnName() {
        return cnColumnName;
    }

    public void setTipsMsg(String tipsMsg) {
        this.tipsMsg = tipsMsg;
    }

    public String getTipsMsg() {
        return tipsMsg;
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

    public void setShowSort(Long showSort) {
        this.showSort = showSort;
    }

    public Long getShowSort() {
        return showSort;
    }

    public void setParamType(String paramType) {
        this.paramType = paramType;
    }

    public String getParamType() {
        return paramType;
    }

    public void setVerifAuditRulePreExpression(String verifAuditRulePreExpression) {
        this.verifAuditRulePreExpression = verifAuditRulePreExpression;
    }

    public String getVerifAuditRulePreExpression() {
        return verifAuditRulePreExpression;
    }

    public void setVerifAuditRuleExpression(String verifAuditRuleExpression) {
        this.verifAuditRuleExpression = verifAuditRuleExpression;
    }

    public String getVerifAuditRuleExpression() {
        return verifAuditRuleExpression;
    }

    public void setDefaultValue(String defaultValue) {
        this.defaultValue = defaultValue;
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public void setExtAttrId(String extAttrId) {
        this.extAttrId = extAttrId;
    }

    public String getExtAttrId() {
        return extAttrId;
    }

    public void setGrpAttrNbr(String grpAttrNbr) {
        this.grpAttrNbr = grpAttrNbr;
    }

    public String getGrpAttrNbr() {
        return grpAttrNbr;
    }

    public void setPrecondFormulaMsg(String precondFormulaMsg) {
        this.precondFormulaMsg = precondFormulaMsg;
    }

    public String getPrecondFormulaMsg() {
        return precondFormulaMsg;
    }

    public void setColumnFormulaMsg(String columnFormulaMsg) {
        this.columnFormulaMsg = columnFormulaMsg;
    }

    public String getColumnFormulaMsg() {
        return columnFormulaMsg;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifAuditRuleDictId", getVerifAuditRuleDictId())
                .append("ruleDictNbr", getRuleDictNbr())
                .append("applyMethod", getApplyMethod())
                .append("preconditions", getPreconditions())
                .append("preconditionsName", getPreconditionsName())
                .append("enColumnName", getEnColumnName())
                .append("cnColumnName", getCnColumnName())
                .append("tipsMsg", getTipsMsg())
                .append("firstAuditTypeCode", getFirstAuditTypeCode())
                .append("firstAuditTypeName", getFirstAuditTypeName())
                .append("secondAuditTypeCode", getSecondAuditTypeCode())
                .append("secondAuditTypeName", getSecondAuditTypeName())
                .append("verifAuditRuleDictCode", getVerifAuditRuleDictCode())
                .append("verifAuditRuleDictName", getVerifAuditRuleDictName())
                .append("auditNatureCode", getAuditNatureCode())
                .append("auditNatureName", getAuditNatureName())
                .append("hipaymtdCode", getHipaymtdCode())
                .append("hipaymtdName", getHipaymtdName())
                .append("usePositionCode", getUsePositionCode())
                .append("usePositionName", getUsePositionName())
                .append("auditCureTypeCode", getAuditCureTypeCode())
                .append("auditCureTypeName", getAuditCureTypeName())
                .append("showSort", getShowSort())
                .append("paramType", getParamType())
                .append("verifAuditRulePreExpression", getVerifAuditRulePreExpression())
                .append("verifAuditRuleExpression", getVerifAuditRuleExpression())
                .append("defaultValue", getDefaultValue())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("remark", getRemark())
                .append("extAttrId", getExtAttrId())
                .append("grpAttrNbr", getGrpAttrNbr())
                .append("precondFormulaMsg", getPrecondFormulaMsg())
                .append("columnFormulaMsg", getColumnFormulaMsg())
                .toString();
    }
}

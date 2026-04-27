package com.org.dsmms.busi.homepage.domain;

import java.math.BigDecimal;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 数据校验规则明细信息对象 verif_batch_detail
 *
 * @author Captain
 * @date 2022-11-17
 */
public class VerifBatchDetail extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifBatchDetailId;

    /**
     * 校验批次主键
     */
    private Long verifBatchId;

    /**
     * 记录规则主键
     */
    private Long verifRuleDictId;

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
     * 规则类型
     */
    private String verifRuleType;

    /**
     * 规则类型名称
     */
    private String verifRuleName;

    /**
     * 项目类别
     */
    private String ruleCtlg;

    /**
     * 项目类别名称
     */
    private String ruleCtlgName;

    /**
     * 信息分类
     */
    private String infoCtlg;

    /**
     * 信息分类名称
     */
    private String infoCtlgName;

    /**
     * 信息分类总分
     */
    private BigDecimal infoCtlgTotalScore;

    /**
     * 信息分类下同项目权重总分
     */
    private BigDecimal ruleCtlgTotalScore;

    /**
     * 信息分类下同项目权重最后减到截至的分数
     */
    private BigDecimal ruleCtlgLastScore;

    /**
     * 每项扣除的分数
     */
    private BigDecimal ruleItemScore;

    /**
     * 相同项扣除的总分数，针对编码，病情等数组类型
     */
    private BigDecimal ruleItemTotalScore;

    /**
     * 相同项扣除的剩余分数，针对编码，病情等数组类型
     */
    private BigDecimal ruleItemTotalLastScore;

    /**
     * 严重等级
     */
    private String majorLevel;

    /**
     * 同类项目编码
     */
    private String sameItem;

    /**
     * 扣除分数
     */
    private BigDecimal lessScore;

    /**
     * 显示顺序
     */
    private Long showSort;

    /**
     * 是否重要
     */
    private Long majorFlag;

    /**
     * 是否显示
     */
    private Long showFlag;

    /**
     * 是否可修改
     */
    private Long modFlag;

    /**
     * 使用的入参类型
     */
    private String paramType;

    /**
     * 使用的入参取值路径
     */
    private String paramPath;

    /**
     * 使用的入参取值路径
     */
    private String paramKey;

    /**
     * MAP类型入参取值
     */
    private String paramMapKey;

    /**
     * 值域属性值ID
     */
    private Long attrId;

    /**
     * 记录属性编码
     */
    private String attrNbr;

    /**
     * 校验的值
     */
    private String verifValue;

    /**
     * 校验的结果
     */
    private String verifResult;

    public void setVerifBatchDetailId(Long verifBatchDetailId) {
        this.verifBatchDetailId = verifBatchDetailId;
    }

    public Long getVerifBatchDetailId() {
        return verifBatchDetailId;
    }

    public void setVerifBatchId(Long verifBatchId) {
        this.verifBatchId = verifBatchId;
    }

    public Long getVerifBatchId() {
        return verifBatchId;
    }

    public void setVerifRuleDictId(Long verifRuleDictId) {
        this.verifRuleDictId = verifRuleDictId;
    }

    public Long getVerifRuleDictId() {
        return verifRuleDictId;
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

    public void setVerifRuleType(String verifRuleType) {
        this.verifRuleType = verifRuleType;
    }

    public String getVerifRuleType() {
        return verifRuleType;
    }

    public void setVerifRuleName(String verifRuleName) {
        this.verifRuleName = verifRuleName;
    }

    public String getVerifRuleName() {
        return verifRuleName;
    }

    public void setRuleCtlg(String ruleCtlg) {
        this.ruleCtlg = ruleCtlg;
    }

    public String getRuleCtlg() {
        return ruleCtlg;
    }

    public void setRuleCtlgName(String ruleCtlgName) {
        this.ruleCtlgName = ruleCtlgName;
    }

    public String getRuleCtlgName() {
        return ruleCtlgName;
    }

    public void setInfoCtlg(String infoCtlg) {
        this.infoCtlg = infoCtlg;
    }

    public String getInfoCtlg() {
        return infoCtlg;
    }

    public void setInfoCtlgName(String infoCtlgName) {
        this.infoCtlgName = infoCtlgName;
    }

    public String getInfoCtlgName() {
        return infoCtlgName;
    }

    public void setInfoCtlgTotalScore(BigDecimal infoCtlgTotalScore) {
        this.infoCtlgTotalScore = infoCtlgTotalScore;
    }

    public BigDecimal getInfoCtlgTotalScore() {
        return infoCtlgTotalScore;
    }

    public void setRuleCtlgTotalScore(BigDecimal ruleCtlgTotalScore) {
        this.ruleCtlgTotalScore = ruleCtlgTotalScore;
    }

    public BigDecimal getRuleCtlgTotalScore() {
        return ruleCtlgTotalScore;
    }

    public void setRuleCtlgLastScore(BigDecimal ruleCtlgLastScore) {
        this.ruleCtlgLastScore = ruleCtlgLastScore;
    }

    public BigDecimal getRuleCtlgLastScore() {
        return ruleCtlgLastScore;
    }

    public void setRuleItemScore(BigDecimal ruleItemScore) {
        this.ruleItemScore = ruleItemScore;
    }

    public BigDecimal getRuleItemScore() {
        return ruleItemScore;
    }

    public void setRuleItemTotalScore(BigDecimal ruleItemTotalScore) {
        this.ruleItemTotalScore = ruleItemTotalScore;
    }

    public BigDecimal getRuleItemTotalScore() {
        return ruleItemTotalScore;
    }

    public void setRuleItemTotalLastScore(BigDecimal ruleItemTotalLastScore) {
        this.ruleItemTotalLastScore = ruleItemTotalLastScore;
    }

    public BigDecimal getRuleItemTotalLastScore() {
        return ruleItemTotalLastScore;
    }

    public void setMajorLevel(String majorLevel) {
        this.majorLevel = majorLevel;
    }

    public String getMajorLevel() {
        return majorLevel;
    }

    public void setSameItem(String sameItem) {
        this.sameItem = sameItem;
    }

    public String getSameItem() {
        return sameItem;
    }

    public void setLessScore(BigDecimal lessScore) {
        this.lessScore = lessScore;
    }

    public BigDecimal getLessScore() {
        return lessScore;
    }

    public void setShowSort(Long showSort) {
        this.showSort = showSort;
    }

    public Long getShowSort() {
        return showSort;
    }

    public void setMajorFlag(Long majorFlag) {
        this.majorFlag = majorFlag;
    }

    public Long getMajorFlag() {
        return majorFlag;
    }

    public void setShowFlag(Long showFlag) {
        this.showFlag = showFlag;
    }

    public Long getShowFlag() {
        return showFlag;
    }

    public void setModFlag(Long modFlag) {
        this.modFlag = modFlag;
    }

    public Long getModFlag() {
        return modFlag;
    }

    public void setParamType(String paramType) {
        this.paramType = paramType;
    }

    public String getParamType() {
        return paramType;
    }

    public void setParamPath(String paramPath) {
        this.paramPath = paramPath;
    }

    public String getParamPath() {
        return paramPath;
    }

    public void setParamKey(String paramKey) {
        this.paramKey = paramKey;
    }

    public String getParamKey() {
        return paramKey;
    }

    public void setParamMapKey(String paramMapKey) {
        this.paramMapKey = paramMapKey;
    }

    public String getParamMapKey() {
        return paramMapKey;
    }

    public void setAttrId(Long attrId) {
        this.attrId = attrId;
    }

    public Long getAttrId() {
        return attrId;
    }

    public void setAttrNbr(String attrNbr) {
        this.attrNbr = attrNbr;
    }

    public String getAttrNbr() {
        return attrNbr;
    }

    public void setVerifValue(String verifValue) {
        this.verifValue = verifValue;
    }

    public String getVerifValue() {
        return verifValue;
    }

    public String getVerifResult() {
        return verifResult;
    }

    public void setVerifResult(String verifResult) {
        this.verifResult = verifResult;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifBatchDetailId" , getVerifBatchDetailId())
                .append("verifBatchId" , getVerifBatchId()).append("verifRuleDictId" , getVerifRuleDictId())
                .append("ruleDictNbr" , getRuleDictNbr()).append("applyMethod" , getApplyMethod())
                .append("preconditions" , getPreconditions()).append("preconditionsName" , getPreconditionsName())
                .append("enColumnName" , getEnColumnName()).append("cnColumnName" , getCnColumnName())
                .append("tipsMsg" , getTipsMsg()).append("verifRuleType" , getVerifRuleType())
                .append("verifRuleName" , getVerifRuleName()).append("ruleCtlg" , getRuleCtlg())
                .append("ruleCtlgName" , getRuleCtlgName()).append("infoCtlg" , getInfoCtlg())
                .append("infoCtlgName" , getInfoCtlgName()).append("infoCtlgTotalScore" , getInfoCtlgTotalScore())
                .append("ruleCtlgTotalScore" , getRuleCtlgTotalScore()).append("ruleCtlgLastScore" , getRuleCtlgLastScore())
                .append("ruleItemScore" , getRuleItemScore()).append("ruleItemTotalScore" , getRuleItemTotalScore())
                .append("ruleItemTotalLastScore" , getRuleItemTotalLastScore()).append("majorLevel" , getMajorLevel())
                .append("sameItem" , getSameItem()).append("lessScore" , getLessScore())
                .append("showSort" , getShowSort()).append("majorFlag" , getMajorFlag())
                .append("showFlag" , getShowFlag()).append("modFlag" , getModFlag())
                .append("paramType" , getParamType()).append("paramPath" , getParamPath())
                .append("paramKey" , getParamKey()).append("paramMapKey" , getParamMapKey())
                .append("attrId" , getAttrId()).append("attrNbr" , getAttrNbr())
                .append("verifValue" , getVerifValue()).append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff()).append("updateStaff" , getUpdateStaff()).append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate()).append("updateDate" , getUpdateDate())
                .append("remark" , getRemark()).toString();
    }
}

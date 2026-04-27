package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 数据编码校验规则信息对象 verif_code_rule_dict
 *
 * @author Captain
 * @date 2023-04-10
 */
public class VerifCodeRuleDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long verifCodeRuleDictId;

    /**
     * 规则序号
     */
    private String codeRuleNbr;

    /**
     * 关键亚码目
     */
    private String majorSubCodeItem;

    /**
     * 关键亚码目类型
     */
    private String majorSubCodeItemType;

    /**
     * 关键亚码目关系
     */
    private String majorSubCodeItemRel;

    /**
     * 其他诊断
     */
    private String verifOtherDiag;

    /**
     * 其他诊断类型
     */
    private String verifOtherDiagType;

    /**
     * 其他诊断关系
     */
    private String verifOtherDiagRel;

    /**
     * 手术编码
     */
    private String verifOperCode;

    /**
     * 手术编码类型
     */
    private String verifOperCodeType;

    /**
     * 手术编码关系
     */
    private String verifOperCodeRel;

    /**
     * 手术编码
     */
    private String verifOperName;

    /**
     * 附加条件1
     */
    private String verifCondition;

    /**
     * 附加条件1类型
     */
    private String verifConditionType;

    /**
     * 附加条件1关系
     */
    private String verifConditionRel;

    /**
     * 附加条件2
     */
    private String verifConditionNd;

    /**
     * 附加条件3
     */
    private String verifConditionRd;

    /**
     * 是否主要诊断
     */
    private String majorDiagFalg;

    /**
     * 错误类型
     */
    private String verifWrongType;

    /**
     * 错误名称
     */
    private String verifWrongName;

    /**
     * 规则提示信
     */
    private String tipsMsg;

    /**
     * 编码提示
     */
    private String backCondit;

    /**
     * 显示顺序
     */
    private Long showSort;

    public void setVerifCodeRuleDictId(Long verifCodeRuleDictId) {
        this.verifCodeRuleDictId = verifCodeRuleDictId;
    }

    public Long getVerifCodeRuleDictId() {
        return verifCodeRuleDictId;
    }

    public void setCodeRuleNbr(String codeRuleNbr) {
        this.codeRuleNbr = codeRuleNbr;
    }

    public String getCodeRuleNbr() {
        return codeRuleNbr;
    }

    public void setMajorSubCodeItem(String majorSubCodeItem) {
        this.majorSubCodeItem = majorSubCodeItem;
    }

    public String getMajorSubCodeItem() {
        return majorSubCodeItem;
    }

    public void setMajorSubCodeItemType(String majorSubCodeItemType) {
        this.majorSubCodeItemType = majorSubCodeItemType;
    }

    public String getMajorSubCodeItemType() {
        return majorSubCodeItemType;
    }

    public void setMajorSubCodeItemRel(String majorSubCodeItemRel) {
        this.majorSubCodeItemRel = majorSubCodeItemRel;
    }

    public String getMajorSubCodeItemRel() {
        return majorSubCodeItemRel;
    }

    public void setVerifOtherDiag(String verifOtherDiag) {
        this.verifOtherDiag = verifOtherDiag;
    }

    public String getVerifOtherDiag() {
        return verifOtherDiag;
    }

    public void setVerifOtherDiagType(String verifOtherDiagType) {
        this.verifOtherDiagType = verifOtherDiagType;
    }

    public String getVerifOtherDiagType() {
        return verifOtherDiagType;
    }

    public void setVerifOtherDiagRel(String verifOtherDiagRel) {
        this.verifOtherDiagRel = verifOtherDiagRel;
    }

    public String getVerifOtherDiagRel() {
        return verifOtherDiagRel;
    }

    public void setVerifOperCode(String verifOperCode) {
        this.verifOperCode = verifOperCode;
    }

    public String getVerifOperCode() {
        return verifOperCode;
    }

    public void setVerifOperCodeType(String verifOperCodeType) {
        this.verifOperCodeType = verifOperCodeType;
    }

    public String getVerifOperCodeType() {
        return verifOperCodeType;
    }

    public void setVerifOperCodeRel(String verifOperCodeRel) {
        this.verifOperCodeRel = verifOperCodeRel;
    }

    public String getVerifOperCodeRel() {
        return verifOperCodeRel;
    }

    public void setVerifOperName(String verifOperName) {
        this.verifOperName = verifOperName;
    }

    public String getVerifOperName() {
        return verifOperName;
    }

    public void setVerifCondition(String verifCondition) {
        this.verifCondition = verifCondition;
    }

    public String getVerifCondition() {
        return verifCondition;
    }

    public void setVerifConditionType(String verifConditionType) {
        this.verifConditionType = verifConditionType;
    }

    public String getVerifConditionType() {
        return verifConditionType;
    }

    public void setVerifConditionRel(String verifConditionRel) {
        this.verifConditionRel = verifConditionRel;
    }

    public String getVerifConditionRel() {
        return verifConditionRel;
    }

    public void setVerifConditionNd(String verifConditionNd) {
        this.verifConditionNd = verifConditionNd;
    }

    public String getVerifConditionNd() {
        return verifConditionNd;
    }

    public void setVerifConditionRd(String verifConditionRd) {
        this.verifConditionRd = verifConditionRd;
    }

    public String getVerifConditionRd() {
        return verifConditionRd;
    }

    public void setMajorDiagFalg(String majorDiagFalg) {
        this.majorDiagFalg = majorDiagFalg;
    }

    public String getMajorDiagFalg() {
        return majorDiagFalg;
    }

    public void setVerifWrongType(String verifWrongType) {
        this.verifWrongType = verifWrongType;
    }

    public String getVerifWrongType() {
        return verifWrongType;
    }

    public void setVerifWrongName(String verifWrongName) {
        this.verifWrongName = verifWrongName;
    }

    public String getVerifWrongName() {
        return verifWrongName;
    }

    public void setTipsMsg(String tipsMsg) {
        this.tipsMsg = tipsMsg;
    }

    public String getTipsMsg() {
        return tipsMsg;
    }

    public void setBackCondit(String backCondit) {
        this.backCondit = backCondit;
    }

    public String getBackCondit() {
        return backCondit;
    }

    public void setShowSort(Long showSort) {
        this.showSort = showSort;
    }

    public Long getShowSort() {
        return showSort;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("verifCodeRuleDictId", getVerifCodeRuleDictId())
                .append("codeRuleNbr", getCodeRuleNbr()).append("majorSubCodeItem", getMajorSubCodeItem())
                .append("majorSubCodeItemType", getMajorSubCodeItemType()).append("majorSubCodeItemRel", getMajorSubCodeItemRel())
                .append("verifOtherDiag", getVerifOtherDiag()).append("verifOtherDiagType", getVerifOtherDiagType())
                .append("verifOtherDiagRel", getVerifOtherDiagRel()).append("verifOperCode", getVerifOperCode())
                .append("verifOperCodeType", getVerifOperCodeType()).append("verifOperCodeRel", getVerifOperCodeRel())
                .append("verifOperName", getVerifOperName()).append("verifCondition", getVerifCondition())
                .append("verifConditionType", getVerifConditionType()).append("verifConditionRel", getVerifConditionRel())
                .append("verifConditionNd", getVerifConditionNd()).append("verifConditionRd", getVerifConditionRd())
                .append("majorDiagFalg", getMajorDiagFalg()).append("verifWrongType", getVerifWrongType())
                .append("verifWrongName", getVerifWrongName()).append("tipsMsg", getTipsMsg())
                .append("backCondit", getBackCondit()).append("showSort", getShowSort())
                .append("statusCd", getStatusCd()).append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff()).append("createDate", getCreateDate())
                .append("statusDate", getStatusDate()).append("updateDate", getUpdateDate()).append("remark", getRemark()).toString();
    }
}

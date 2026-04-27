package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 审核用数据校验项目前置条件关联关系对象 verif_audit_precond_column_rel
 *
 * @author Captain
 * @date 2023-06-10
 */
public class VerifAuditPrecondColumnRel extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifAuditPrecondColumnRelId;

    /**
     * 规则字典表主键
     */
    private Long verifAuditRuleDictId;

    /**
     * 规则序号
     */
    private String ruleDictNbr;

    /**
     * 校验的项目的列名称
     */
    private String verifColumnName;

    /**
     * 第一个关联的项目列名称
     */
    private String relColumnSt;

    /**
     * 关系类型
     */
    private String relType;

    /**
     * 校验项目类型
     */
    private String ruleCloumnType;

    /**
     * 范围值类型对应的属性值ID
     */
    private Long rangeAttrId;

    /**
     * 范围值类型对应的属性值NBR
     */
    private String rangeAttrNbr;

    /**
     * 值不允许包含的值
     */
    private String rangeNotStr;

    /**
     * 值不允许包含的值类型
     */
    private String rangeNotStrType;

    /**
     * 值必须包含的字符
     */
    private String rangeNeedStr;

    /**
     * 项目的参照值的类型
     */
    private String columnValueType;

    /**
     * 项目的参照值
     */
    private String columnValueTarget;

    /**
     * 单条规则代码标识
     */
    private String columnValueRelation;

    /**
     * 统计周期代码
     */
    private String statisPeriodCode;

    /**
     * 统计周期名称
     */
    private String statisPeriodName;

    /**
     * 顺序
     */
    private Long showSort;


    public void setVerifAuditPrecondColumnRelId(Long verifAuditPrecondColumnRelId) {
        this.verifAuditPrecondColumnRelId = verifAuditPrecondColumnRelId;
    }

    public Long getVerifAuditPrecondColumnRelId() {
        return verifAuditPrecondColumnRelId;
    }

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

    public void setVerifColumnName(String verifColumnName) {
        this.verifColumnName = verifColumnName;
    }

    public String getVerifColumnName() {
        return verifColumnName;
    }

    public void setRelColumnSt(String relColumnSt) {
        this.relColumnSt = relColumnSt;
    }

    public String getRelColumnSt() {
        return relColumnSt;
    }

    public void setRelType(String relType) {
        this.relType = relType;
    }

    public String getRelType() {
        return relType;
    }

    public void setRuleCloumnType(String ruleCloumnType) {
        this.ruleCloumnType = ruleCloumnType;
    }

    public String getRuleCloumnType() {
        return ruleCloumnType;
    }

    public void setRangeAttrId(Long rangeAttrId) {
        this.rangeAttrId = rangeAttrId;
    }

    public Long getRangeAttrId() {
        return rangeAttrId;
    }

    public void setRangeAttrNbr(String rangeAttrNbr) {
        this.rangeAttrNbr = rangeAttrNbr;
    }

    public String getRangeAttrNbr() {
        return rangeAttrNbr;
    }

    public void setRangeNotStr(String rangeNotStr) {
        this.rangeNotStr = rangeNotStr;
    }

    public String getRangeNotStr() {
        return rangeNotStr;
    }

    public void setRangeNotStrType(String rangeNotStrType) {
        this.rangeNotStrType = rangeNotStrType;
    }

    public String getRangeNotStrType() {
        return rangeNotStrType;
    }

    public void setRangeNeedStr(String rangeNeedStr) {
        this.rangeNeedStr = rangeNeedStr;
    }

    public String getRangeNeedStr() {
        return rangeNeedStr;
    }

    public void setColumnValueType(String columnValueType) {
        this.columnValueType = columnValueType;
    }

    public String getColumnValueType() {
        return columnValueType;
    }

    public void setColumnValueTarget(String columnValueTarget) {
        this.columnValueTarget = columnValueTarget;
    }

    public String getColumnValueTarget() {
        return columnValueTarget;
    }

    public void setColumnValueRelation(String columnValueRelation) {
        this.columnValueRelation = columnValueRelation;
    }

    public String getColumnValueRelation() {
        return columnValueRelation;
    }

    public void setStatisPeriodCode(String statisPeriodCode) {
        this.statisPeriodCode = statisPeriodCode;
    }

    public String getStatisPeriodCode() {
        return statisPeriodCode;
    }

    public void setStatisPeriodName(String statisPeriodName) {
        this.statisPeriodName = statisPeriodName;
    }

    public String getStatisPeriodName() {
        return statisPeriodName;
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
                .append("verifAuditPrecondColumnRelId", getVerifAuditPrecondColumnRelId())
                .append("verifAuditRuleDictId", getVerifAuditRuleDictId())
                .append("ruleDictNbr", getRuleDictNbr())
                .append("verifColumnName", getVerifColumnName())
                .append("relColumnSt", getRelColumnSt())
                .append("relType", getRelType())
                .append("ruleCloumnType", getRuleCloumnType())
                .append("rangeAttrId", getRangeAttrId())
                .append("rangeAttrNbr", getRangeAttrNbr())
                .append("rangeNotStr", getRangeNotStr())
                .append("rangeNotStrType", getRangeNotStrType())
                .append("rangeNeedStr", getRangeNeedStr())
                .append("columnValueType", getColumnValueType())
                .append("columnValueTarget", getColumnValueTarget())
                .append("columnValueRelation", getColumnValueRelation())
                .append("statisPeriodCode", getStatisPeriodCode())
                .append("statisPeriodName", getStatisPeriodName())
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

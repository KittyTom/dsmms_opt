package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 数据校验项目前置条件关联关系对象 precondition_column_rel
 *
 * @author Captain
 * @date 2022-11-23
 */
public class PreconditionColumnRel extends BaseEntity {
    /**
     * 记录主键
     */
    private Long preconditionColumnRelId;

    /**
     * 记录主键
     */
    private Long verifRuleDictId;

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
     * 第二个关联的项目列名称
     */
    private String relColumnNd;

    /**
     * 第三个关联的项目列名称
     */
    private String relColumnRd;

    /**
     * 第四个关联的项目列名称
     */
    private String relColumnTh;

    /**
     * 第五个关联的项目列名称
     */
    private String relColumnFth;

    /**
     * 关系类型
     */
    private String relType;

    /**
     * 范围值类型对应的属性值ID
     */
    private Long rangeAttrId;

    /**
     * 范围值类型对应的属性值NBR
     */
    private String rangeAttrNbr;

    /**
     * 值不允许包含的字符
     */
    private String rangeNotStr;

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
    private String columnValueSt;

    /**
     * 项目的参照值
     */
    private String columnValueNd;

    /**
     * 项目的参照值
     */
    private String columnValueRd;

    /**
     * 项目的参照值
     */
    private String columnValueTh;

    /**
     * 项目的参照值
     */
    private String columnValueFth;

    /**
     * 是否为整数
     */
    private String wholeNumberFlag;

    /**
     * 严重等级
     */
    private String majorLevel;

    /**
     * 顺序
     */
    private Long showSort;

    /**
     * 前置条件
     */
    private String PRECONDITION;

    /**
     * 前置条件说明
     */
    private String preconditionName;

    public void setPreconditionColumnRelId(Long preconditionColumnRelId) {
        this.preconditionColumnRelId = preconditionColumnRelId;
    }

    public Long getPreconditionColumnRelId() {
        return preconditionColumnRelId;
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

    public void setRelColumnNd(String relColumnNd) {
        this.relColumnNd = relColumnNd;
    }

    public String getRelColumnNd() {
        return relColumnNd;
    }

    public void setRelColumnRd(String relColumnRd) {
        this.relColumnRd = relColumnRd;
    }

    public String getRelColumnRd() {
        return relColumnRd;
    }

    public void setRelColumnTh(String relColumnTh) {
        this.relColumnTh = relColumnTh;
    }

    public String getRelColumnTh() {
        return relColumnTh;
    }

    public void setRelColumnFth(String relColumnFth) {
        this.relColumnFth = relColumnFth;
    }

    public String getRelColumnFth() {
        return relColumnFth;
    }

    public void setRelType(String relType) {
        this.relType = relType;
    }

    public String getRelType() {
        return relType;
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

    public void setColumnValueSt(String columnValueSt) {
        this.columnValueSt = columnValueSt;
    }

    public String getColumnValueSt() {
        return columnValueSt;
    }

    public void setColumnValueNd(String columnValueNd) {
        this.columnValueNd = columnValueNd;
    }

    public String getColumnValueNd() {
        return columnValueNd;
    }

    public void setColumnValueRd(String columnValueRd) {
        this.columnValueRd = columnValueRd;
    }

    public String getColumnValueRd() {
        return columnValueRd;
    }

    public void setColumnValueTh(String columnValueTh) {
        this.columnValueTh = columnValueTh;
    }

    public String getColumnValueTh() {
        return columnValueTh;
    }

    public void setColumnValueFth(String columnValueFth) {
        this.columnValueFth = columnValueFth;
    }

    public String getColumnValueFth() {
        return columnValueFth;
    }

    public void setWholeNumberFlag(String wholeNumberFlag) {
        this.wholeNumberFlag = wholeNumberFlag;
    }

    public String getWholeNumberFlag() {
        return wholeNumberFlag;
    }

    public void setMajorLevel(String majorLevel) {
        this.majorLevel = majorLevel;
    }

    public String getMajorLevel() {
        return majorLevel;
    }

    public void setShowSort(Long showSort) {
        this.showSort = showSort;
    }

    public Long getShowSort() {
        return showSort;
    }

    public void setPRECONDITION(String PRECONDITION) {
        this.PRECONDITION = PRECONDITION;
    }

    public String getPRECONDITION() {
        return PRECONDITION;
    }

    public void setPreconditionName(String preconditionName) {
        this.preconditionName = preconditionName;
    }

    public String getPreconditionName() {
        return preconditionName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("preconditionColumnRelId" , getPreconditionColumnRelId())
                .append("verifRuleDictId" , getVerifRuleDictId())
                .append("ruleDictNbr" , getRuleDictNbr())
                .append("verifColumnName" , getVerifColumnName())
                .append("relColumnSt" , getRelColumnSt())
                .append("relColumnNd" , getRelColumnNd())
                .append("relColumnRd" , getRelColumnRd())
                .append("relColumnTh" , getRelColumnTh())
                .append("relColumnFth" , getRelColumnFth())
                .append("relType" , getRelType())
                .append("rangeAttrId" , getRangeAttrId())
                .append("rangeAttrNbr" , getRangeAttrNbr())
                .append("rangeNotStr" , getRangeNotStr())
                .append("rangeNeedStr" , getRangeNeedStr())
                .append("columnValueType" , getColumnValueType())
                .append("columnValueSt" , getColumnValueSt())
                .append("columnValueNd" , getColumnValueNd())
                .append("columnValueRd" , getColumnValueRd())
                .append("columnValueTh" , getColumnValueTh())
                .append("columnValueFth" , getColumnValueFth())
                .append("wholeNumberFlag" , getWholeNumberFlag())
                .append("majorLevel" , getMajorLevel())
                .append("showSort" , getShowSort())
                .append("PRECONDITION" , getPRECONDITION())
                .append("preconditionName" , getPreconditionName())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .append("REMARK" , getRemark())
                .toString();
    }
}

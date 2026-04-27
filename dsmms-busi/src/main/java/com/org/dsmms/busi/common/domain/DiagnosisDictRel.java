package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 诊断编码对照关系对象 diagnosis_dict_rel
 *
 * @author Captain
 * @date 2023-04-25
 */
public class DiagnosisDictRel extends BaseEntity {

    /**
     * 记录主键
     */
    private Long diagnosisDictRelId;

    /**
     * 记录外部主键
     */
    private Long diagDictId;

    /**
     * 诊断编码
     */
    private String diagCode;

    /**
     * 诊断名称
     */
    private String diagName;

    /**
     * 诊断类型编码
     */
    private String diagTypeCode;

    /**
     * 诊断类型名称
     */
    private String diagTypeName;

    /**
     * 数据版本编码
     */
    private String dataCode;

    /**
     * 数据版本名称
     */
    private String dataName;

    /**
     * 记录外部主键
     */
    private Long compDiagDictId;

    /**
     * 对照诊断编码
     */
    private String compDiagCode;

    /**
     * 对照诊断名称
     */
    private String compDiagName;

    /**
     * 对照诊断类型编码
     */
    private String compDiagTypeCode;

    /**
     * 对照诊断类型名称
     */
    private String compDiagTypeName;

    /**
     * 对照数据版本编码
     */
    private String compDataCode;

    /**
     * 对照数据版本名称
     */
    private String compDataName;

    /**
     * 外部标识字段
     */
    private String yyId;

    public void setDiagnosisDictRelId(Long diagnosisDictRelId) {
        this.diagnosisDictRelId = diagnosisDictRelId;
    }

    public Long getDiagnosisDictRelId() {
        return diagnosisDictRelId;
    }

    public void setDiagDictId(Long diagDictId) {
        this.diagDictId = diagDictId;
    }

    public Long getDiagDictId() {
        return diagDictId;
    }

    public void setDiagCode(String diagCode) {
        this.diagCode = diagCode;
    }

    public String getDiagCode() {
        return diagCode;
    }

    public void setDiagName(String diagName) {
        this.diagName = diagName;
    }

    public String getDiagName() {
        return diagName;
    }

    public void setDiagTypeCode(String diagTypeCode) {
        this.diagTypeCode = diagTypeCode;
    }

    public String getDiagTypeCode() {
        return diagTypeCode;
    }

    public void setDiagTypeName(String diagTypeName) {
        this.diagTypeName = diagTypeName;
    }

    public String getDiagTypeName() {
        return diagTypeName;
    }

    public void setDataCode(String dataCode) {
        this.dataCode = dataCode;
    }

    public String getDataCode() {
        return dataCode;
    }

    public void setDataName(String dataName) {
        this.dataName = dataName;
    }

    public String getDataName() {
        return dataName;
    }

    public void setCompDiagDictId(Long compDiagDictId) {
        this.compDiagDictId = compDiagDictId;
    }

    public Long getCompDiagDictId() {
        return compDiagDictId;
    }

    public void setCompDiagCode(String compDiagCode) {
        this.compDiagCode = compDiagCode;
    }

    public String getCompDiagCode() {
        return compDiagCode;
    }

    public void setCompDiagName(String compDiagName) {
        this.compDiagName = compDiagName;
    }

    public String getCompDiagName() {
        return compDiagName;
    }

    public void setCompDiagTypeCode(String compDiagTypeCode) {
        this.compDiagTypeCode = compDiagTypeCode;
    }

    public String getCompDiagTypeCode() {
        return compDiagTypeCode;
    }

    public void setCompDiagTypeName(String compDiagTypeName) {
        this.compDiagTypeName = compDiagTypeName;
    }

    public String getCompDiagTypeName() {
        return compDiagTypeName;
    }

    public void setCompDataCode(String compDataCode) {
        this.compDataCode = compDataCode;
    }

    public String getCompDataCode() {
        return compDataCode;
    }

    public void setCompDataName(String compDataName) {
        this.compDataName = compDataName;
    }

    public String getCompDataName() {
        return compDataName;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("diagnosisDictRelId", getDiagnosisDictRelId())
                .append("diagDictId", getDiagDictId()).append("diagCode", getDiagCode())
                .append("diagName", getDiagName()).append("diagTypeCode", getDiagTypeCode())
                .append("diagTypeName", getDiagTypeName()).append("dataCode", getDataCode())
                .append("dataName", getDataName()).append("compDiagDictId", getCompDiagDictId())
                .append("compDiagCode", getCompDiagCode()).append("compDiagName", getCompDiagName())
                .append("compDiagTypeCode", getCompDiagTypeCode()).append("compDiagTypeName", getCompDiagTypeName())
                .append("compDataCode", getCompDataCode()).append("compDataName", getCompDataName())
                .append("yyId", getYyId()).append("statusCd", getStatusCd()).append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff()).append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate()).append("remark", getRemark()).toString();
    }
}

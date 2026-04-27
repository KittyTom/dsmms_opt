package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 手术编码对照关系对象 operation_dict_rel
 *
 * @author Captain
 * @date 2023-04-25
 */
public class OperationDictRel extends BaseEntity {

    /**
     * 记录主键
     */
    private Long operationDictRelId;

    /**
     * 记录外部主键
     */
    private Long operDictId;

    /**
     * 手术编码
     */
    private String operCode;

    /**
     * 手术名称
     */
    private String operName;

    /**
     * 手术类型编码
     */
    private String operTypeCode;

    /**
     * 手术类型名称
     */
    private String operTypeName;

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
    private Long compOperDictId;

    /**
     * 对照手术编码
     */
    private String compOperCode;

    /**
     * 对照手术名称
     */
    private String compOperName;

    /**
     * 对照手术类型编码
     */
    private String compOperTypeCode;

    /**
     * 对照手术类型名称
     */
    private String compOperTypeName;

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

    public void setOperationDictRelId(Long operationDictRelId) {
        this.operationDictRelId = operationDictRelId;
    }

    public Long getOperationDictRelId() {
        return operationDictRelId;
    }

    public void setOperDictId(Long operDictId) {
        this.operDictId = operDictId;
    }

    public Long getOperDictId() {
        return operDictId;
    }

    public void setOperCode(String operCode) {
        this.operCode = operCode;
    }

    public String getOperCode() {
        return operCode;
    }

    public void setOperName(String operName) {
        this.operName = operName;
    }

    public String getOperName() {
        return operName;
    }

    public void setOperTypeCode(String operTypeCode) {
        this.operTypeCode = operTypeCode;
    }

    public String getOperTypeCode() {
        return operTypeCode;
    }

    public void setOperTypeName(String operTypeName) {
        this.operTypeName = operTypeName;
    }

    public String getOperTypeName() {
        return operTypeName;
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

    public void setCompOperDictId(Long compOperDictId) {
        this.compOperDictId = compOperDictId;
    }

    public Long getCompOperDictId() {
        return compOperDictId;
    }

    public void setCompOperCode(String compOperCode) {
        this.compOperCode = compOperCode;
    }

    public String getCompOperCode() {
        return compOperCode;
    }

    public void setCompOperName(String compOperName) {
        this.compOperName = compOperName;
    }

    public String getCompOperName() {
        return compOperName;
    }

    public void setCompOperTypeCode(String compOperTypeCode) {
        this.compOperTypeCode = compOperTypeCode;
    }

    public String getCompOperTypeCode() {
        return compOperTypeCode;
    }

    public void setCompOperTypeName(String compOperTypeName) {
        this.compOperTypeName = compOperTypeName;
    }

    public String getCompOperTypeName() {
        return compOperTypeName;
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
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("operationDictRelId", getOperationDictRelId())
                .append("operDictId", getOperDictId()).append("operCode", getOperCode()).append("operName", getOperName())
                .append("operTypeCode", getOperTypeCode()).append("operTypeName", getOperTypeName())
                .append("dataCode", getDataCode()).append("dataName", getDataName()).append("compOperDictId", getCompOperDictId())
                .append("compOperCode", getCompOperCode()).append("compOperName", getCompOperName())
                .append("compOperTypeCode", getCompOperTypeCode()).append("compOperTypeName", getCompOperTypeName())
                .append("compDataCode", getCompDataCode()).append("compDataName", getCompDataName())
                .append("yyId", getYyId()).append("statusCd", getStatusCd()).append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff()).append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate()).append("remark", getRemark()).toString();
    }
}

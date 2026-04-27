package com.org.dsmms.busi.common.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 手术编码对照对象 operation_dict
 *
 * @author Captain
 * @date 2022-11-19
 */
public class OperationDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long operationDictId;

    /**
     * 手术编码
     */
    @Excel(name = "operation_code")
    private String operationCode;

    /**
     * 手术名称
     */
    @Excel(name="operation_name")
    private String operationName;

    /**
     * 数据版本编码
     */
    private String dataVersionCode="1100";

    /**
     * 数据版本名称
     */
    private String dataVersionName="医保2.0版本";

    /**
     * 手术类型编码
     */
    private String operTypeCode;

    /**
     * 手术类型名称
     */
    private String operTypeName;

    /**
     * 外部标识字段
     */
    private String yyId;

    public void setOperationDictId(Long operationDictId) {
        this.operationDictId = operationDictId;
    }

    public Long getOperationDictId() {
        return operationDictId;
    }

    public void setOperationCode(String operationCode) {
        this.operationCode = operationCode;
    }

    public String getOperationCode() {
        return operationCode;
    }

    public void setOperationName(String operationName) {
        this.operationName = operationName;
    }

    public String getOperationName() {
        return operationName;
    }

    public void setDataVersionCode(String dataVersionCode) {
        this.dataVersionCode = dataVersionCode;
    }

    public String getDataVersionCode() {
        return dataVersionCode;
    }

    public void setDataVersionName(String dataVersionName) {
        this.dataVersionName = dataVersionName;
    }

    public String getDataVersionName() {
        return dataVersionName;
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

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("operationDictId", getOperationDictId())
                .append("operationCode", getOperationCode())
                .append("operationName", getOperationName())
                .append("dataVersionCode", getDataVersionCode())
                .append("dataVersionName", getDataVersionName())
                .append("operTypeCode", getOperTypeCode())
                .append("operTypeName", getOperTypeName())
                .append("yyId", getYyId())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}

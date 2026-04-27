package com.org.dsmms.busi.common.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 诊断编码对照对象 diagnosis_dict
 *
 * @author Captain
 * @date 2022-11-19
 */
@ApiModel(value = "DiagnosisDict",description = "诊断编码对照对象")
public class DiagnosisDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long operationDictId;

    /**
     * 诊断编码
     */
    @ApiModelProperty("编码类型")
    @Excel(name = "国临版编码")
    private String diagCode;

    /**
     * 诊断名称
     */
    @Excel(name = "国临版名称")
    private String diagName;

    /**
     * 数据版本编码
     */
    private String dataVersionCode="1000";

    /**
     * 数据版本名称
     */
    private String dataVersionName="国临版";

    /**
     * 诊断类型编码
     */
    private String diagTypeCode;

    /**
     * 诊断类型名称
     */
    private String diagTypeName;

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
                .append("diagCode", getDiagCode())
                .append("diagName", getDiagName())
                .append("dataVersionCode", getDataVersionCode())
                .append("dataVersionName", getDataVersionName())
                .append("diagTypeCode", getDiagTypeCode())
                .append("diagTypeName", getDiagTypeName())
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

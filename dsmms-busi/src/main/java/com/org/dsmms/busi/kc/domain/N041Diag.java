package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 出院（在院）患者诊断对象 n041_diag
 *
 * @author Captain
 * @date 2023-12-03
 */
public class N041Diag extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long n041DiagId;

    /**
     * 就诊记录号
     */
    private String aaz217;

    /**
     * 诊断类型
     */
    private Long diagKind;

    /**
     * 诊断编码
     */
    private String diagCode;

    /**
     * 诊断名称
     */
    private String diagName;

    /**
     * 入院病情
     */
    private Long rybq;

    /**
     * 顺序号
     */
    private Long diagNo;

    /**
     * $column.columnComment
     */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long nId;

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 编码员
     */
    private String createStaff;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate;

    /**
     * 确认上传标记
     */
    private String isUpload;

    /**
     * 作废标记
     */
    private String isValid;

    /**
     * 作废操作人
     */
    private String operator;

    /**
     * 作废操作时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date operatingDate;

    /**
     * 外部标识字段
     */
    private String yyId;

    /**
     * 记录的修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateDate;

    /**
     * 记录的修改员工
     */
    private String updateStaff;

    public void setN041DiagId(Long n041DiagId) {
        this.n041DiagId = n041DiagId;
    }

    public Long getN041DiagId() {
        return n041DiagId;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setDiagKind(Long diagKind) {
        this.diagKind = diagKind;
    }

    public Long getDiagKind() {
        return diagKind;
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

    public void setRybq(Long rybq) {
        this.rybq = rybq;
    }

    public Long getRybq() {
        return rybq;
    }

    public void setDiagNo(Long diagNo) {
        this.diagNo = diagNo;
    }

    public Long getDiagNo() {
        return diagNo;
    }

    public void setnId(Long nId) {
        this.nId = nId;
    }

    public Long getnId() {
        return nId;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setCreateStaff(String createStaff) {
        this.createStaff = createStaff;
    }

    public String getCreateStaff() {
        return createStaff;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setIsUpload(String isUpload) {
        this.isUpload = isUpload;
    }

    public String getIsUpload() {
        return isUpload;
    }

    public void setIsValid(String isValid) {
        this.isValid = isValid;
    }

    public String getIsValid() {
        return isValid;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperatingDate(Date operatingDate) {
        this.operatingDate = operatingDate;
    }

    public Date getOperatingDate() {
        return operatingDate;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateStaff(String updateStaff) {
        this.updateStaff = updateStaff;
    }

    public String getUpdateStaff() {
        return updateStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("n041DiagId", getN041DiagId())
                .append("aaz217", getAaz217())
                .append("diagKind", getDiagKind())
                .append("diagCode", getDiagCode())
                .append("diagName", getDiagName())
                .append("rybq", getRybq())
                .append("diagNo", getDiagNo())
                .append("nId", getnId())
                .append("id", getId())
                .append("createBy", getCreateBy())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("isUpload", getIsUpload())
                .append("isValid", getIsValid())
                .append("operator", getOperator())
                .append("operatingDate", getOperatingDate())
                .append("yyId", getYyId())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

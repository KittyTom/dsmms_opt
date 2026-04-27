package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 审核规则名称补充明细对象 verif_audit_detail_ext
 *
 * @author Captain
 * @date 2023-06-08
 */
public class VerifAuditDetailExt extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifAuditDetailExtId;

    /**
     * 数据编码校验结果明细表
     */
    private Long verifAuditBatchDetailId;

    /**
     * 审核字段代码
     */
    private String auditColumnCode;

    /**
     * 审核字段名称
     */
    private String auditColumnName;

    /**
     * 审核字段数量
     */
    private String auditColumnNumber;

    /**
     * 备份字段
     */
    private String backCode;

    /**
     * 备份字段1
     */
    private String backCodeSt;

    /**
     * 备份字段2
     */
    private String backCodeNd;

    /**
     * 备份字段3
     */
    private String backCodeRd;

    /**
     * 备份字段4
     */
    private String backCodeTh;

    /**
     * 违规金额
     */
    private BigDecimal illegalAmount;


    public void setVerifAuditDetailExtId(Long verifAuditDetailExtId) {
        this.verifAuditDetailExtId = verifAuditDetailExtId;
    }

    public Long getVerifAuditDetailExtId() {
        return verifAuditDetailExtId;
    }

    public void setVerifAuditBatchDetailId(Long verifAuditBatchDetailId) {
        this.verifAuditBatchDetailId = verifAuditBatchDetailId;
    }

    public Long getVerifAuditBatchDetailId() {
        return verifAuditBatchDetailId;
    }

    public void setAuditColumnCode(String auditColumnCode) {
        this.auditColumnCode = auditColumnCode;
    }

    public String getAuditColumnCode() {
        return auditColumnCode;
    }

    public void setAuditColumnName(String auditColumnName) {
        this.auditColumnName = auditColumnName;
    }

    public String getAuditColumnName() {
        return auditColumnName;
    }

    public void setAuditColumnNumber(String auditColumnNumber) {
        this.auditColumnNumber = auditColumnNumber;
    }

    public String getAuditColumnNumber() {
        return auditColumnNumber;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackCodeSt(String backCodeSt) {
        this.backCodeSt = backCodeSt;
    }

    public String getBackCodeSt() {
        return backCodeSt;
    }

    public void setBackCodeNd(String backCodeNd) {
        this.backCodeNd = backCodeNd;
    }

    public String getBackCodeNd() {
        return backCodeNd;
    }

    public void setBackCodeRd(String backCodeRd) {
        this.backCodeRd = backCodeRd;
    }

    public String getBackCodeRd() {
        return backCodeRd;
    }

    public void setBackCodeTh(String backCodeTh) {
        this.backCodeTh = backCodeTh;
    }

    public String getBackCodeTh() {
        return backCodeTh;
    }

    public void setIllegalAmount(BigDecimal illegalAmount) {
        this.illegalAmount = illegalAmount;
    }

    public BigDecimal getIllegalAmount() {
        return illegalAmount;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifAuditDetailExtId", getVerifAuditDetailExtId())
                .append("verifAuditBatchDetailId", getVerifAuditBatchDetailId())
                .append("auditColumnCode", getAuditColumnCode())
                .append("auditColumnName", getAuditColumnName())
                .append("auditColumnNumber", getAuditColumnNumber())
                .append("backCode", getBackCode())
                .append("backCodeSt", getBackCodeSt())
                .append("backCodeNd", getBackCodeNd())
                .append("backCodeRd", getBackCodeRd())
                .append("backCodeTh", getBackCodeTh())
                .append("illegalAmount", getIllegalAmount())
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

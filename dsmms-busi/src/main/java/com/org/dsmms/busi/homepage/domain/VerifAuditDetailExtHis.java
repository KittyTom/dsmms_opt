package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 审核规则名称补充明细历史对象 verif_audit_detail_ext_his
 *
 * @author Captain
 * @date 2023-06-08
 */
public class VerifAuditDetailExtHis extends VerifAuditDetailExt {

    /**
     * 记录主键
     */
    private Long verifAuditDetailExtHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setVerifAuditDetailExtHisId(Long verifAuditDetailExtHisId) {
        this.verifAuditDetailExtHisId = verifAuditDetailExtHisId;
    }

    public Long getVerifAuditDetailExtHisId() {
        return verifAuditDetailExtHisId;
    }

    public void setDumpDate(Date dumpDate) {
        this.dumpDate = dumpDate;
    }

    public Date getDumpDate() {
        return dumpDate;
    }

    public void setDumpStaff(String dumpStaff) {
        this.dumpStaff = dumpStaff;
    }

    public String getDumpStaff() {
        return dumpStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifAuditDetailExtHisId", getVerifAuditDetailExtHisId())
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
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

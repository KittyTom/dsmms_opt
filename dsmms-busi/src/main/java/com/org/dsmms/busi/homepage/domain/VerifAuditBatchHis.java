package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 数据编码校验结果历史对象 verif_audit_batch_his
 *
 * @author Captain
 * @date 2023-06-08
 */
public class VerifAuditBatchHis extends VerifAuditBatch {

    /**
     * 记录主键
     */
    private Long verifAuditBatchHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setVerifAuditBatchHisId(Long verifAuditBatchHisId) {
        this.verifAuditBatchHisId = verifAuditBatchHisId;
    }

    public Long getVerifAuditBatchHisId() {
        return verifAuditBatchHisId;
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
                .append("verifAuditBatchHisId", getVerifAuditBatchHisId())
                .append("verifAuditBatchId", getVerifAuditBatchId())
                .append("objId", getObjId())
                .append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId())
                .append("objOtherNbr", getObjOtherNbr())
                .append("deptId", getDeptId())
                .append("deptCode", getDeptCode())
                .append("deptName", getDeptName())
                .append("billDate", getBillDate())
                .append("isDischarge", getIsDischarge())
                .append("dischargeDate", getDischargeDate())
                .append("totalAmount", getTotalAmount())
                .append("isIllegal", getIsIllegal())
                .append("totalAmountIllegal", getTotalAmountIllegal())
                .append("doctorCode", getDoctorCode())
                .append("doctorName", getDoctorName())
                .append("phaseCode", getPhaseCode())
                .append("phaseName", getPhaseName())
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

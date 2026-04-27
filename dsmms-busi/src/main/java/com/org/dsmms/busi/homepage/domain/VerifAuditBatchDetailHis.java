package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 数据编码校验结果明细历史对象 verif_audit_batch_detail_his
 *
 * @author Captain
 * @date 2023-06-08
 */
public class VerifAuditBatchDetailHis extends VerifAuditBatchDetail {
    /**
     * 记录主键
     */
    private Long verifAuditBatchDetailHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setVerifAuditBatchDetailHisId(Long verifAuditBatchDetailHisId) {
        this.verifAuditBatchDetailHisId = verifAuditBatchDetailHisId;
    }

    public Long getVerifAuditBatchDetailHisId() {
        return verifAuditBatchDetailHisId;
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
                .append("verifAuditBatchDetailHisId", getVerifAuditBatchDetailHisId())
                .append("verifAuditBatchDetailId", getVerifAuditBatchDetailId())
                .append("verifAuditBatchId", getVerifAuditBatchId())
                .append("objId", getObjId())
                .append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId())
                .append("objOtherNbr", getObjOtherNbr())
                .append("verifAuditRuleDictId", getVerifAuditRuleDictId())
                .append("verifAuditRuleDictCode", getVerifAuditRuleDictCode())
                .append("verifAuditRuleDictName", getVerifAuditRuleDictName())
                .append("auditColumnCode", getAuditColumnCode())
                .append("auditColumnName", getAuditColumnName())
                .append("auditColumnNumber", getAuditColumnNumber())
                .append("firstAuditTypeCode", getFirstAuditTypeCode())
                .append("firstAuditTypeName", getFirstAuditTypeName())
                .append("secondAuditTypeCode", getSecondAuditTypeCode())
                .append("secondAuditTypeName", getSecondAuditTypeName())
                .append("illegalAmount", getIllegalAmount())
                .append("auditMsg", getAuditMsg())
                .append("auditPursuant", getAuditPursuant())
                .append("hipaymtdCode", getHipaymtdCode())
                .append("hipaymtdName", getHipaymtdName())
                .append("usePositionCode", getUsePositionCode())
                .append("usePositionName", getUsePositionName())
                .append("auditCureTypeCode", getAuditCureTypeCode())
                .append("auditCureTypeName", getAuditCureTypeName())
                .append("statisPeriodOutpatientCode", getStatisPeriodOutpatientCode())
                .append("statisPeriodOutpatientName", getStatisPeriodOutpatientName())
                .append("statisPeriodInpatientCode", getStatisPeriodInpatientCode())
                .append("statisPeriodInpatientName", getStatisPeriodInpatientName())
                .append("auditNatureCode", getAuditNatureCode())
                .append("auditNatureName", getAuditNatureName())
                .append("showSort", getShowSort())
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

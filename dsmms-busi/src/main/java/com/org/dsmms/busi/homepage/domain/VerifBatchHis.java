package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 数据校验结果历史对象 verif_batch_his
 *
 * @author Captain
 * @date 2023-03-04
 */
public class VerifBatchHis extends VerifBatch {
    /**
     * 记录主键
     */
    private Long verifBatchHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setVerifBatchHisId(Long verifBatchHisId) {
        this.verifBatchHisId = verifBatchHisId;
    }

    public Long getVerifBatchHisId() {
        return verifBatchHisId;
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
                .append("verifBatchHisId", getVerifBatchHisId()).append("verifBatchId", getVerifBatchId())
                .append("objId", getObjId()).append("objNbr", getObjNbr()).append("objOtherId", getObjOtherId())
                .append("objOtherNbr", getObjOtherNbr()).append("verifRuleDictId", getVerifRuleDictId())
                .append("ruleDictNbr", getRuleDictNbr()).append("applyMethod", getApplyMethod())
                .append("enColumnName", getEnColumnName()).append("cnColumnName", getCnColumnName())
                .append("deptCode", getDeptCode()).append("deptName", getDeptName())
                .append("billDate", getBillDate()).append("mainTipsMsg", getMainTipsMsg())
                .append("mainVerifRuleType", getMainVerifRuleType()).append("mainVerifRuleName", getMainVerifRuleName())
                .append("mainRuleCtlg", getMainRuleCtlg()).append("mainRuleCtlgName", getMainRuleCtlgName())
                .append("mainInfoCtlg", getMainInfoCtlg()).append("mainInfoCtlgName", getMainInfoCtlgName())
                .append("verifBatchScore", getVerifBatchScore()).append("itemCount", getItemCount())
                .append("verifValue", getVerifValue()).append("phaseCode", getPhaseCode())
                .append("phaseName", getPhaseName()).append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate()).append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate()).append("remark", getRemark())
                .append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff()).toString();
    }
}

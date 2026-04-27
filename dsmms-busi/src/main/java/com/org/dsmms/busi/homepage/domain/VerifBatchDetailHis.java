package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 数据校验规则明细信息历史对象 verif_batch_detail_his
 *
 * @author Captain
 * @date 2023-03-04
 */
public class VerifBatchDetailHis extends VerifBatchDetail {

    /**
     * 记录主键
     */
    private Long verifBatchDetailHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setVerifBatchDetailHisId(Long verifBatchDetailHisId) {
        this.verifBatchDetailHisId = verifBatchDetailHisId;
    }

    public Long getVerifBatchDetailHisId() {
        return verifBatchDetailHisId;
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
                .append("verifBatchDetailHisId", getVerifBatchDetailHisId())
                .append("verifBatchDetailId", getVerifBatchDetailId()).append("verifBatchId", getVerifBatchId())
                .append("verifRuleDictId", getVerifRuleDictId()).append("ruleDictNbr", getRuleDictNbr())
                .append("applyMethod", getApplyMethod()).append("preconditions", getPreconditions()).append("preconditionsName", getPreconditionsName())
                .append("enColumnName", getEnColumnName()).append("cnColumnName", getCnColumnName())
                .append("tipsMsg", getTipsMsg()).append("verifRuleType", getVerifRuleType())
                .append("verifRuleName", getVerifRuleName()).append("ruleCtlg", getRuleCtlg())
                .append("ruleCtlgName", getRuleCtlgName()).append("infoCtlg", getInfoCtlg())
                .append("infoCtlgName", getInfoCtlgName()).append("infoCtlgTotalScore", getInfoCtlgTotalScore())
                .append("ruleCtlgTotalScore", getRuleCtlgTotalScore()).append("ruleCtlgLastScore", getRuleCtlgLastScore())
                .append("ruleItemScore", getRuleItemScore()).append("ruleItemTotalScore", getRuleItemTotalScore())
                .append("ruleItemTotalLastScore", getRuleItemTotalLastScore()).append("majorLevel", getMajorLevel())
                .append("sameItem", getSameItem()).append("lessScore", getLessScore())
                .append("showSort", getShowSort()).append("majorFlag", getMajorFlag())
                .append("showFlag", getShowFlag()).append("modFlag", getModFlag())
                .append("paramType", getParamType()).append("paramPath", getParamPath())
                .append("paramKey", getParamKey()).append("paramMapKey", getParamMapKey())
                .append("attrId", getAttrId()).append("attrNbr", getAttrNbr())
                .append("verifValue", getVerifValue()).append("verifResult", getVerifResult())
                .append("statusCd", getStatusCd()).append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff()).append("createDate", getCreateDate())
                .append("statusDate", getStatusDate()).append("updateDate", getUpdateDate())
                .append("remark", getRemark()).append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff()).toString();
    }
}

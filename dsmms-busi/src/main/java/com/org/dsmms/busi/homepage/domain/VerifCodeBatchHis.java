package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 数据编码校验结果历史对象 verif_code_batch_his
 *
 * @author Captain
 * @date 2023-04-10
 */
public class VerifCodeBatchHis extends VerifCodeBatch {
    /**
     * 记录主键
     */
    private Long verifCodeBatchHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setVerifCodeBatchHisId(Long verifCodeBatchHisId) {
        this.verifCodeBatchHisId = verifCodeBatchHisId;
    }

    public Long getVerifCodeBatchHisId() {
        return verifCodeBatchHisId;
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
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("verifCodeBatchHisId", getVerifCodeBatchHisId())
                .append("verifCodeBatchId", getVerifCodeBatchId())
                .append("objId", getObjId()).append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId()).append("objOtherNbr", getObjOtherNbr())
                .append("verifCodeRuleDictId", getVerifCodeRuleDictId()).append("mainTipsMsg", getMainTipsMsg())
                .append("mainVerifWrongType", getMainVerifWrongType()).append("mainVerifWrongName", getMainVerifWrongName())
                .append("deptCode", getDeptCode()).append("deptName", getDeptName()).append("billDate", getBillDate())
                .append("mainDiagCode", getMainDiagCode()).append("mainDiagName", getMainDiagName())
                .append("otherDiagCode", getOtherDiagCode()).append("otherDiagName", getOtherDiagName())
                .append("operCode", getOperCode()).append("operName", getOperName())
                .append("itemCount", getItemCount()).append("verifValue", getVerifValue())
                .append("verifValueType", getVerifValueType()).append("phaseCode", getPhaseCode())
                .append("phaseName", getPhaseName()).append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate()).append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate()).append("remark", getRemark())
                .append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff()).toString();
    }
}

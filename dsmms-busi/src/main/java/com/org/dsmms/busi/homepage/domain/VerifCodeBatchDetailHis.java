package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 数据编码校验结果明细历史对象 verif_code_batch_detail_his
 *
 * @author Captain
 * @date 2023-04-10
 */
public class VerifCodeBatchDetailHis extends VerifCodeBatchDetail {
    /**
     * 记录主键
     */
    private Long verifCodeBatchDetailHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setVerifCodeBatchDetailHisId(Long verifCodeBatchDetailHisId) {
        this.verifCodeBatchDetailHisId = verifCodeBatchDetailHisId;
    }

    public Long getVerifCodeBatchDetailHisId() {
        return verifCodeBatchDetailHisId;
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
                .append("verifCodeBatchDetailHisId", getVerifCodeBatchDetailHisId())
                .append("verifCodeBatchDetailId", getVerifCodeBatchDetailId()).append("verifCodeBatchId", getVerifCodeBatchId())
                .append("objId", getObjId()).append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId()).append("objOtherNbr", getObjOtherNbr())
                .append("verifCodeRuleDictId", getVerifCodeRuleDictId()).append("tipsMsg", getTipsMsg())
                .append("verifWrongType", getVerifWrongType()).append("verifWrongName", getVerifWrongName())
                .append("mainDiagCode", getMainDiagCode()).append("mainDiagName", getMainDiagName())
                .append("otherDiagCode", getOtherDiagCode()).append("otherDiagName", getOtherDiagName())
                .append("operCode", getOperCode()).append("operName", getOperName())
                .append("verifValue", getVerifValue()).append("verifValueType", getVerifValueType())
                .append("showSort", getShowSort()).append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate()).append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate()).append("remark", getRemark())
                .append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff()).toString();
    }
}

package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页住院相关信息历史对象 medrecord_inhosp_info_his
 *
 * @author Captain
 * @date 2023-05-05
 */
public class MedrecordInhospInfoHis extends MedrecordInhospInfo {

    /**
     * 记录主键
     */
    private Long medrecordInhospInfoHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setMedrecordInhospInfoHisId(Long medrecordInhospInfoHisId) {
        this.medrecordInhospInfoHisId = medrecordInhospInfoHisId;
    }

    public Long getMedrecordInhospInfoHisId() {
        return medrecordInhospInfoHisId;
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
                .append("medrecordInhospInfoHisId", getMedrecordInhospInfoHisId())
                .append("medrecordInhospInfoId", getMedrecordInhospInfoId())
                .append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo())
                .append("medicalRecordId", getMedicalRecordId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("username", getUsername())
                .append("inHospChannel", getInHospChannel())
                .append("zllb", getZllb())
                .append("imdeptStateCode", getImdeptStateCode())
                .append("imdeptStateName", getImdeptStateName())
                .append("imdeptStateExt", getImdeptStateExt())
                .append("rysj", getRysj())
                .append("rysjS", getRysjS())
                .append("rykb", getRykb())
                .append("ryhospRoom", getRyhospRoom())
                .append("inBedNo", getInBedNo())
                .append("transferSj", getTransferSj())
                .append("transferKb", getTransferKb())
                .append("transferRoom", getTransferRoom())
                .append("transferBedNo", getTransferBedNo())
                .append("cysj", getCysj())
                .append("cysjS", getCysjS())
                .append("cykb", getCykb())
                .append("cyhospRoom", getCyhospRoom())
                .append("outBedNo", getOutBedNo())
                .append("actualzyday", getActualzyday())
                .append("backCode", getBackCode())
                .append("backCodeSt", getBackCodeSt())
                .append("backCodeNd", getBackCodeNd())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

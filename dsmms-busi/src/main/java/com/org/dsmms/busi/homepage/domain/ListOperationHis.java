package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 手术列历史对象 list_operation_his
 *
 * @author Captain
 * @date 2022-12-23
 */
public class ListOperationHis extends ListOperation {

    /**
     * 记录主键
     */
    private Long listOperationHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setListOperationHisId(Long listOperationHisId) {
        this.listOperationHisId = listOperationHisId;
    }

    public Long getListOperationHisId() {
        return listOperationHisId;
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
                .append("listOperationHisId", getListOperationHisId())
                .append("listOperationId", getListOperationId())
                .append("admissionNo", getAdmissionNo())
                .append("operationDoctorCode", getOperationDoctorCode())
                .append("operationDoctorName", getOperationDoctorName())
                .append("firstOperdoctorcode", getFirstOperdoctorcode())
                .append("firstOperdoctorname", getFirstOperdoctorname())
                .append("secondOperdoctorcode", getSecondOperdoctorcode())
                .append("secondOperdoctorname", getSecondOperdoctorname())
                .append("anesthesiologistCode", getAnesthesiologistCode())
                .append("anesthesiologistName", getAnesthesiologistName())
                .append("operationDate", getOperationDate())
                .append("anaesthesiaType", getAnaesthesiaType())
                .append("complicationCode", getComplicationCode())
                .append("complicationName", getComplicationName())
                .append("recordDoctorCode", getRecordDoctorCode())
                .append("recordDoctorName", getRecordDoctorName())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("operationFinishDate", getOperationFinishDate())
                .append("isComplication", getIsComplication())
                .append("operationRecordNo", getOperationRecordNo())
                .append("yyId", getYyId())
                .append("statusCd", getStatusCd())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 手术明细历史对象 list_operation_detail_his
 *
 * @author Captain
 * @date 2022-12-23
 */
public class ListOperationDetailHis extends ListOperationDetail {
    /**
     * 记录主键
     */
    private Long listOperationDetailHisId;
    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setListOperationDetailHisId(Long listOperationDetailHisId) {
        this.listOperationDetailHisId = listOperationDetailHisId;
    }

    public Long getListOperationDetailHisId() {
        return listOperationDetailHisId;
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
                .append("listOperationDetailHisId", getListOperationDetailHisId()).append("listOperationId", getListOperationId())
                .append("admissionNo", getAdmissionNo()).append("operationCode", getOperationCode()).append("operationName", getOperationName())
                .append("operationLevel", getOperationLevel()).append("operationIncisionClass", getOperationIncisionClass())
                .append("operationHealClass", getOperationHealClass()).append("operationNo", getOperationNo())
                .append("isMajorIden", getIsMajorIden()).append("createStaff", getCreateStaff()).append("createDate", getCreateDate())
                .append("operationRecordNo", getOperationRecordNo()).append("yyId", getYyId()).append("statusCd", getStatusCd())
                .append("patientId", getPatientId()).append("visitSn", getVisitSn()).append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff()).append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff())
                .toString();
    }
}

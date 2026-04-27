package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 费用明细信息记录历史对象 list_fees_detail_his
 *
 * @author Captain
 * @date 2023-12-26
 */
public class ListFeesDetailHis extends ListFeesDetail {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long listFeesDetailHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setListFeesDetailHisId(Long listFeesDetailHisId) {
        this.listFeesDetailHisId = listFeesDetailHisId;
    }

    public Long getListFeesDetailHisId() {
        return listFeesDetailHisId;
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
                .append("listFeesDetailHisId", getListFeesDetailHisId())
                .append("listFeesDetailId", getListFeesDetailId())
                .append("listFeesId", getListFeesId())
                .append("admissionNo", getAdmissionNo())
                .append("patientId", getPatientId())
                .append("listFeeDetailType", getListFeeDetailType())
                .append("visitType", getVisitType())
                .append("outpatientNo", getOutpatientNo())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("orderType", getOrderType())
                .append("orderSn", getOrderSn())
                .append("receiptNo", getReceiptNo())
                .append("transactionTypeCode", getTransactionTypeCode())
                .append("transactionTypeName", getTransactionTypeName())
                .append("itemTypeCode", getItemTypeCode())
                .append("itemTypeName", getItemTypeName())
                .append("itemCode", getItemCode())
                .append("itemName", getItemName())
                .append("doseUnit", getDoseUnit())
                .append("dosageForm", getDosageForm())
                .append("specifications", getSpecifications())
                .append("itemUnit", getItemUnit())
                .append("itemUnitPrice", getItemUnitPrice())
                .append("itemAmount", getItemAmount())
                .append("itemTotalPrice", getItemTotalPrice())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("itemDate", getItemDate())
                .append("yyId", getYyId())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

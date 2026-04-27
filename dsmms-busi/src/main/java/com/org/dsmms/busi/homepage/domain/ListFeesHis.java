package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 费用明细历史对象 list_fees_his
 *
 * @author Captain
 * @date 2023-09-06
 */
public class ListFeesHis extends ListFees {
    /**
     * 记录主键
     */
    private Long listFeeHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setListFeeHisId(Long listFeeHisId) {
        this.listFeeHisId = listFeeHisId;
    }

    public Long getListFeeHisId() {
        return listFeeHisId;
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
                .append("listFeeHisId", getListFeeHisId())
                .append("listFeeId", getListFeeId())
                .append("admissionNo", getAdmissionNo())
                .append("billDate", getBillDate())
                .append("pid", getPid())
                .append("ptype", getPtype())
                .append("feeType", getFeeType())
                .append("itemDate", getItemDate())
                .append("itemId", getItemId())
                .append("itemName", getItemName())
                .append("itemTypeId", getItemTypeId())
                .append("itemTypeName", getItemTypeName())
                .append("price", getPrice())
                .append("numbers", getNumbers())
                .append("costs", getCosts())
                .append("itemOwnpayAmt", getItemOwnpayAmt())
                .append("itemClaaAmt", getItemClaaAmt())
                .append("itemClabAmt", getItemClabAmt())
                .append("itemOthAmt", getItemOthAmt())
                .append("itemFulamtOwnpayAmt", getItemFulamtOwnpayAmt())
                .append("itemClaaSumfee", getItemClaaSumfee())
                .append("itemBack1Amt", getItemBack1Amt())
                .append("itemBack2Amt", getItemBack2Amt())
                .append("sindiseCodeCode", getSindiseCodeCode())
                .append("sindiseCodeName", getSindiseCodeName())
                .append("daysrgCodeCode", getDaysrgCodeCode())
                .append("daysrgCodeName", getDaysrgCodeName())
                .append("physicianId", getPhysicianId())
                .append("physicianName", getPhysicianName())
                .append("deptId", getDeptId())
                .append("deptName", getDeptName())
                .append("yyId", getYyId())
                .append("statusCd", getStatusCd())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("tenantCode", getTenantCode())
                .append("updateStaff", getUpdateStaff())
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

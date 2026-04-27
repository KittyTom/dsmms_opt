package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 收费明细扩展历史对象 list_fee_ext_his
 *
 * @author Captain
 * @date 2023-01-05
 */
public class ListFeeExtHis extends ListFeeExt {

    /**
     * 记录主键
     */
    private Long listFeeExtHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setListFeeExtHisId(Long listFeeExtHisId) {
        this.listFeeExtHisId = listFeeExtHisId;
    }

    public Long getListFeeExtHisId() {
        return listFeeExtHisId;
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
                .append("listFeeExtHisId" , getListFeeExtHisId())
                .append("listFeeExtId" , getListFeeExtId())
                .append("listFeeId" , getListFeeId())
                .append("admissionNo" , getAdmissionNo())
                .append("itemClaaSumfee" , getItemClaaSumfee())
                .append("itemClabAmt" , getItemClabAmt())
                .append("itemFulamtOwnpayAmt" , getItemFulamtOwnpayAmt())
                .append("itemOwnpayAmt" , getItemOwnpayAmt())
                .append("sindiseCodeCode" , getSindiseCodeCode())
                .append("sindiseCodeName" , getSindiseCodeName())
                .append("daysrgCodeCode" , getDaysrgCodeCode())
                .append("daysrgCodeName" , getDaysrgCodeName())
                .append("itemClaaAmt" , getItemClaaAmt())
                .append("itemOthAmt" , getItemOthAmt())
                .append("backAmount" , getBackAmount())
                .append("backAmountSt" , getBackAmountSt())
                .append("backAmountNd" , getBackAmountNd())
                .append("backAmountRd" , getBackAmountRd())
                .append("backCode" , getBackCode())
                .append("backCodeSt" , getBackCodeSt())
                .append("backCodeNd" , getBackCodeNd())
                .append("backCodeRd" , getBackCodeRd())
                .append("backDate" , getBackDate())
                .append("backDateSt" , getBackDateSt())
                .append("backDateNd" , getBackDateNd())
                .append("backDateRd" , getBackDateRd())
                .append("createDate" , getCreateDate())
                .append("updateDate" , getUpdateDate())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("dumpDate" , getDumpDate())
                .append("dumpStaff" , getDumpStaff())
                .toString();
    }
}

package com.org.dsmms.busi.homepage.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 费用明细详细历史对象 list_fee_detail_his
 *
 * @author Captain
 * @date 2023-09-21
 */
public class ListFeeDetailHis extends ListFeeDetail {
    /**
     * 记录主键
     */
    private Long listFeeDetailHisId;
    /**
     * 历史转储时间
     */
    private Date dumpDate;
    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setListFeeDetailHisId(Long listFeeDetailHisId) {
        this.listFeeDetailHisId = listFeeDetailHisId;
    }

    public Long getListFeeDetailHisId() {
        return listFeeDetailHisId;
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
                .append("listFeeDetailHisId", getListFeeDetailHisId()).append("listFeeDetailId", getListFeeDetailId())
                .append("admissionNo", getAdmissionNo()).append("patientId", getPatientId())
                .append("visitSn", getVisitSn()).append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo()).append("orderSn", getOrderSn()).append("orderType", getOrderType())
                .append("transactionTypeCode", getTransactionTypeCode()).append("transactionTypeName", getTransactionTypeName()).append("billdate", getBilldate())
                .append("pid", getPid()).append("ptype", getPtype()).append("feetype", getFeetype())
                .append("itemDate", getItemDate()).append("yzxh", getYzxh()).append("xh", getXh()).append("bzjs", getBzjs())
                .append("threeCategoriesItemCode", getThreeCategoriesItemCode()).append("threeCategoriesItemName", getThreeCategoriesItemName())
                .append("threeCategoriesItemType", getThreeCategoriesItemType()).append("threeCategoriesHospitalCode", getThreeCategoriesHospitalCode())
                .append("threeCategoriesHospitalName", getThreeCategoriesHospitalName()).append("terminologyType", getTerminologyType())
                .append("terminologyCode", getTerminologyCode()).append("terminologyName", getTerminologyName())
                .append("medicalInsuranceType", getMedicalInsuranceType()).append("itemId", getItemId())
                .append("itemName", getItemName()).append("itemTypeId", getItemTypeId()).append("itemTypeName", getItemTypeName()).append("gg", getGg())
                .append("price", getPrice()).append("numbers", getNumbers()).append("dw", getDw()).append("doseUnit", getDoseUnit())
                .append("dosageForm", getDosageForm()).append("costs", getCosts()).append("itemOwnpayAmt", getItemOwnpayAmt()).append("itemOwnpayUltralimitAmt", getItemOwnpayUltralimitAmt()).append("itemClaaAmt", getItemClaaAmt())
                .append("itemClabAmt", getItemClabAmt()).append("itemOthAmt", getItemOthAmt())
                .append("sindiseCodeCode", getSindiseCodeCode()).append("sindiseCodeName", getSindiseCodeName())
                .append("daysrgCodeCode", getDaysrgCodeCode()).append("daysrgCodeName", getDaysrgCodeName())
                .append("physicianId", getPhysicianId()).append("physicianName", getPhysicianName())
                .append("kdksmc", getKdksmc()).append("kdksdm", getKdksdm()).append("ksdm", getKsdm())
                .append("ksmc", getKsmc()).append("ynxmmc", getYnxmmc()).append("tfxh", getTfxh()).append("ybdm", getYbdm()).append("standardTransactionTypeName", getStandardTransactionTypeName())
                .append("standardItemTypeName", getStandardItemTypeName()).append("standardItemUnit", getStandardItemUnit()).append("standardOrderType", getStandardOrderType())
                .append("jsonTransactionTypeName", getJsonTransactionTypeName()).append("jsonItemTypeName", getJsonItemTypeName())
                .append("jsonItemUnit", getJsonItemUnit()).append("jsonOrderType", getJsonOrderType())
                .append("yyId", getYyId()).append("statusCd", getStatusCd())
                .append("createDate", getCreateDate()).append("updateDate", getUpdateDate()).append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff()).append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff())
                .toString();
    }
}

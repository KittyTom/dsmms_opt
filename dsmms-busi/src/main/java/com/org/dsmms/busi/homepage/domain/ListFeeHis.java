package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 收费明细历史对象 list_fee_his
 *
 * @author Captain
 * @date 2022-12-23
 */
public class ListFeeHis extends ListFee {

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
                .append("BILLDATE", getBILLDATE())
                .append("PID", getPID())
                .append("PTYPE", getPTYPE())
                .append("FEETYPE", getFEETYPE())
                .append("itemDate", getItemDate())
                .append("itemId", getItemId())
                .append("itemName", getItemName())
                .append("itemTypeId", getItemTypeId())
                .append("itemTypeName", getItemTypeName())
                .append("PRICE", getPRICE())
                .append("NUMBERS", getNUMBERS())
                .append("Costs", getCosts())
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
                .append("updateStaff", getUpdateStaff())
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

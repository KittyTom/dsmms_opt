package com.org.dsmms.busi.drg.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 病历DRG分组结果历史对象 home_page_drg_lot_his
 *
 * @author Captain
 * @date 2023-03-19
 */
public class HomePageDrgLotHis extends HomePageDrgLotInfo {
    /**
     * 记录主键
     */
    private Long homePageDrgLotHisId;

    /**
     * 入组统筹基金收入
     */
    private BigDecimal groupPoolOfIncome;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setHomePageDrgLotHisId(Long homePageDrgLotHisId) {
        this.homePageDrgLotHisId = homePageDrgLotHisId;
    }

    public Long getHomePageDrgLotHisId() {
        return homePageDrgLotHisId;
    }

    public BigDecimal getGroupPoolOfIncome() {
        return groupPoolOfIncome;
    }

    public void setGroupPoolOfIncome(BigDecimal groupPoolOfIncome) {
        this.groupPoolOfIncome = groupPoolOfIncome;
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
                .append("homePageDrgLotHisId", getHomePageDrgLotHisId()).append("homePageDrgLotInfoId", getHomePageDrgLotInfoId())
                .append("serialNo", getSerialNo()).append("diagCode", getDiagCode())
                .append("diagName", getDiagName()).append("operCode", getOperCode())
                .append("operName", getOperName()).append("calcWeight", getCalcWeight())
                .append("diagType", getDiagType()).append("diagTypeName", getDiagTypeName())
                .append("priorityLevel", getPriorityLevel()).append("basicFlag", getBasicFlag())
                .append("drgDiseCode", getDrgDiseCode()).append("levelRw", getLevelRw())
                .append("settleRw", getSettleRw()).append("drgDiseName", getDrgDiseName())
                .append("settleLevel", getSettleLevel()).append("payLevel", getPayLevel())
                .append("diffRatio", getDiffRatio()).append("topRateLevel", getTopRateLevel())
                .append("bottomRateLevel", getBottomRateLevel()).append("hospDayAv", getHospDayAv())
                .append("riskLevel", getRiskLevel()).append("riskLevelName", getRiskLevelName())
                .append("totalAmount", getTotalAmount()).append("groupPoolOfIncome", getGroupPoolOfIncome())
                .append("oldPoolOfIncome", getOldPoolOfIncome()).append("poolOfIncomeChange", getPoolOfIncomeChange())
                .append("dataVersion", getDataVersion()).append("settCode", getSettCode())
                .append("settName", getSettName()).append("payMethodCode", getPayMethodCode())
                .append("payMethodName", getPayMethodName()).append("ctlgIdRd", getCtlgIdRd())
                .append("ctlgCodeRd", getCtlgCodeRd()).append("ctlgNameRd", getCtlgNameRd())
                .append("ctlgIdRdn", getCtlgIdRdn()).append("ctlgCodeRdn", getCtlgCodeRdn())
                .append("ctlgNameRdn", getCtlgNameRdn()).append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo()).append("medicalRecordId", getMedicalRecordId())
                .append("hospitalizedNo", getHospitalizedNo()).append("hospitalId", getHospitalId())
                .append("hospitalName", getHospitalName()).append("patientId", getPatientId())
                .append("patientIdno", getPatientIdno()).append("patientName", getPatientName())
                .append("patientGender", getPatientGender()).append("inBedNo", getInBedNo())
                .append("outBedNo", getOutBedNo()).append("imdeptCode", getImdeptCode())
                .append("transferdeptCode", getTransferdeptCode()).append("deptCode", getDeptCode())
                .append("doctorGroupCode", getDoctorGroupCode()).append("doctorGroupName", getDoctorGroupName())
                .append("doctorCode", getDoctorCode()).append("statusCd", getStatusCd())
                .append("updateDate", getUpdateDate()).append("createDate", getCreateDate())
                .append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff())
                .append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff()).toString();
    }
}

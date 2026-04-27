package com.org.dsmms.busi.dip.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 病历DIP分组结果历史对象 home_page_dip_lot_his
 *
 * @author Captain
 * @date 2023-03-19
 */
@ApiModel("病历DIP分组结果历史对象")
public class HomePageDipLotHis extends HomePageDipLotInfo {

    /**
     * 记录主键
     */
    private Long homePageDipLotHisId;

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

    public void setHomePageDipLotHisId(Long homePageDipLotHisId) {
        this.homePageDipLotHisId = homePageDipLotHisId;
    }

    public Long getHomePageDipLotHisId() {
        return homePageDipLotHisId;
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
                .append("homePageDipLotHisId", getHomePageDipLotHisId()).append("homePageDipLotInfoId", getHomePageDipLotInfoId())
                .append("serialNo", getSerialNo()).append("diagCode", getDiagCode())
                .append("diagName", getDiagName()).append("operCode", getOperCode())
                .append("operName", getOperName()).append("calcWeight", getCalcWeight())
                .append("diagType", getDiagType()).append("diagTypeName", getDiagTypeName())
                .append("priorityLevel", getPriorityLevel()).append("basicFlag", getBasicFlag())
                .append("dipDiseCode", getDipDiseCode()).append("dipDiseName", getDipDiseName())
                .append("levelRw", getLevelRw()).append("settleRw", getSettleRw())
                .append("settleLevel", getSettleLevel()).append("payLevel", getPayLevel())
                .append("diffRatio", getDiffRatio()).append("topRateLevel", getTopRateLevel())
                .append("bottomRateLevel", getBottomRateLevel()).append("hospDayAv", getHospDayAv())
                .append("riskLevel", getRiskLevel()).append("riskLevelName", getRiskLevelName())
                .append("dataVersion", getDataVersion()).append("totalAmount", getTotalAmount())
                .append("groupPoolOfIncome", getGroupPoolOfIncome()).append("oldPoolOfIncome", getOldPoolOfIncome())
                .append("poolOfIncomeChange", getPoolOfIncomeChange()).append("settCode", getSettCode())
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
                .append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff())
                .toString();
    }
}

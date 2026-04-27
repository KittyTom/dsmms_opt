package com.org.dsmms.busi.homepage.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 数据编码校验结果对象 verif_audit_batch
 *
 * @author Captain
 * @date 2023-06-08
 */
@ApiModel("审核结果")
public class VerifAuditBatch extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifAuditBatchId;

    /**
     * 校验数据的主键
     */
    private String objId;

    /**
     * 校验数据的序号
     */
    private String objNbr;

    /**
     * 校验数据其他关键属性
     */
    private String objOtherId;

    /**
     * 校验数据其他关键序号
     */
    private String objOtherNbr;

    /**
     * 记录科室主键
     */
    @ApiModelProperty("科室主键")
    private Long deptId;

    /**
     * 记录科室代码
     */
    @ApiModelProperty("科室代码")
    private String deptCode;

    /**
     * 记录科室名称
     */
    @ApiModelProperty("科室名称")
    private String deptName;

    /**
     * 记录结算时间
     */
    @ApiModelProperty("结算时间")
    private Date billDate;

    /**
     * 是否出院
     */
    @ApiModelProperty("是否出院")
    private String isDischarge;

    /**
     * 记录出院时间
     */
    @ApiModelProperty("出院时间")
    private Date dischargeDate;

    /**
     * 总费用
     */
    @ApiModelProperty("总费用")
    private BigDecimal totalAmount;

    /**
     * 是否有违规项目
     */
    @ApiModelProperty("是否有违规项目")
    private String isIllegal;

    /**
     * 违规总费用
     */
    @ApiModelProperty("违规总费用")
    private BigDecimal totalAmountIllegal;

    /**
     * 医生编码
     */
    @ApiModelProperty("医生编码")
    private String doctorCode;

    /**
     * 医生名称
     */
    @ApiModelProperty("医生名称")
    private String doctorName;

    /**
     * 期数编码
     */
    @ApiModelProperty("期数编码")
    private String phaseCode;

    /**
     * 期数名称
     */
    @ApiModelProperty("期数名称")
    private String phaseName;
    //dip结果
    @JsonIgnore
    private HomePageDipLotInfo homePageDipLotInfo;
    //drg结果
    @JsonIgnore
    private HomePageDrgLotInfo homePageDrgLotInfo;
    //审核明细
    @JsonIgnore
    private List<VerifAuditBatchDetail> verifAuditBatchDetailList;

    public void setVerifAuditBatchId(Long verifAuditBatchId) {
        this.verifAuditBatchId = verifAuditBatchId;
    }

    public Long getVerifAuditBatchId() {
        return verifAuditBatchId;
    }

    public void setObjId(String objId) {
        this.objId = objId;
    }

    public String getObjId() {
        return objId;
    }

    public void setObjNbr(String objNbr) {
        this.objNbr = objNbr;
    }

    public String getObjNbr() {
        return objNbr;
    }

    public void setObjOtherId(String objOtherId) {
        this.objOtherId = objOtherId;
    }

    public String getObjOtherId() {
        return objOtherId;
    }

    public void setObjOtherNbr(String objOtherNbr) {
        this.objOtherNbr = objOtherNbr;
    }

    public String getObjOtherNbr() {
        return objOtherNbr;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setBillDate(Date billDate) {
        this.billDate = billDate;
    }

    public Date getBillDate() {
        return billDate;
    }

    public void setIsDischarge(String isDischarge) {
        this.isDischarge = isDischarge;
    }

    public String getIsDischarge() {
        return isDischarge;
    }

    public void setDischargeDate(Date dischargeDate) {
        this.dischargeDate = dischargeDate;
    }

    public Date getDischargeDate() {
        return dischargeDate;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setIsIllegal(String isIllegal) {
        this.isIllegal = isIllegal;
    }

    public String getIsIllegal() {
        return isIllegal;
    }

    public void setTotalAmountIllegal(BigDecimal totalAmountIllegal) {
        this.totalAmountIllegal = totalAmountIllegal;
    }

    public BigDecimal getTotalAmountIllegal() {
        return totalAmountIllegal;
    }

    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }

    public String getDoctorCode() {
        return doctorCode;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setPhaseCode(String phaseCode) {
        this.phaseCode = phaseCode;
    }

    public String getPhaseCode() {
        return phaseCode;
    }

    public void setPhaseName(String phaseName) {
        this.phaseName = phaseName;
    }

    public String getPhaseName() {
        return phaseName;
    }

    public List<VerifAuditBatchDetail> getVerifAuditBatchDetailList() {
        return verifAuditBatchDetailList;
    }

    public void setVerifAuditBatchDetailList(List<VerifAuditBatchDetail> verifAuditBatchDetailList) {
        this.verifAuditBatchDetailList = verifAuditBatchDetailList;
    }

    public HomePageDipLotInfo getHomePageDipLotInfo() {
        return homePageDipLotInfo;
    }

    public void setHomePageDipLotInfo(HomePageDipLotInfo homePageDipLotInfo) {
        this.homePageDipLotInfo = homePageDipLotInfo;
    }

    public HomePageDrgLotInfo getHomePageDrgLotInfo() {
        return homePageDrgLotInfo;
    }

    public void setHomePageDrgLotInfo(HomePageDrgLotInfo homePageDrgLotInfo) {
        this.homePageDrgLotInfo = homePageDrgLotInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifAuditBatchId", getVerifAuditBatchId())
                .append("objId", getObjId())
                .append("objNbr", getObjNbr())
                .append("objOtherId", getObjOtherId())
                .append("objOtherNbr", getObjOtherNbr())
                .append("deptId", getDeptId())
                .append("deptCode", getDeptCode())
                .append("deptName", getDeptName())
                .append("billDate", getBillDate())
                .append("isDischarge", getIsDischarge())
                .append("dischargeDate", getDischargeDate())
                .append("totalAmount", getTotalAmount())
                .append("isIllegal", getIsIllegal())
                .append("totalAmountIllegal", getTotalAmountIllegal())
                .append("doctorCode", getDoctorCode())
                .append("doctorName", getDoctorName())
                .append("phaseCode", getPhaseCode())
                .append("phaseName", getPhaseName())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("remark", getRemark())
                .toString();
    }
}

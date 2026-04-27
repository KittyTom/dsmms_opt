package com.org.dsmms.busi.dip.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;

/**
 * 病历DIP分组结果对象 home_page_dip_lot_info
 *
 * @author Captain
 * @date 2022-11-13
 */
@ApiModel("病历DIP分组结果对象")
public class HomePageDipLotInfo extends BaseEntity {
    /**
     * 主键
     */
    private Long homePageDipLotInfoId;

    /**
     * 序号
     */
    @ApiModelProperty("序号")
    private String serialNo;

    /**
     * 诊断编码
     */
    @ApiModelProperty("诊断编码")
    private String diagCode;

    /**
     * 诊断名称
     */
    @ApiModelProperty(" 诊断名称")
    private String diagName;

    /**
     * 操作编码
     */
    @ApiModelProperty("操作编码")
    private String operCode;

    /**
     * 操作名称
     */
    @ApiModelProperty("操作名称")
    private String operName;

    /**
     * 校正分值
     */
    @ApiModelProperty("校正分值")
    private Double calcWeight;

    /**
     * 类型
     */
    @ApiModelProperty("类型")
    private String diagType;

    /**
     * 类型名称
     */
    @ApiModelProperty("类型名称")
    private String diagTypeName;

    /**
     * 分组优先级别
     */
    @ApiModelProperty(" 分组优先级别")
    private Integer priorityLevel;

    /**
     * 是否基层病种
     */
    @ApiModelProperty("是否基层病种")
    private Integer basicFlag;

    /**
     * 是否核心病种
     */
    @ApiModelProperty("是否核心病种")
    private String coreFlag;

    /**
     * DIP病种编码
     */
    @ApiModelProperty("DIP病种编码")
    private String dipDiseCode;

    /**
     * DIP病种编码
     */
    @ApiModelProperty(" DIP病种编码")
    private String dipDiseName;
    /**
     * 支付RW
     */
    @ApiModelProperty("支付rw")
    private BigDecimal levelRw;
    /**
     * 结算RW
     */
    @ApiModelProperty("结算rw")
    private BigDecimal settleRw;
    /**
     * 结算标准
     */
    @ApiModelProperty("结算标准")
    private BigDecimal settleLevel;

    /**
     * 支付标准
     */
    @ApiModelProperty("支付标准")
    private BigDecimal payLevel;

    /**
     * 差异系数
     */
    @ApiModelProperty("差异系数")
    private Double diffRatio;

    /**
     * 高倍率线
     */
    @ApiModelProperty("高倍率线")
    private BigDecimal topRateLevel;

    /**
     * 低倍率线
     */
    @ApiModelProperty("低倍率线")
    private BigDecimal bottomRateLevel;

    /**
     * 平均住院日
     */
    @ApiModelProperty("平均住院日")

    private BigDecimal hospDayAv;

    /**
     * 风险等级
     */
    @ApiModelProperty("风险等级")
    private String riskLevel;

    /**
     * 风险等级名称
     */
    @ApiModelProperty("风险等级名称")
    private String riskLevelName;

    /**
     * 总费用
     */
    @ApiModelProperty("总费用")
    private BigDecimal totalAmount;

    /**
     * 入组统筹基金收入
     */
    @ApiModelProperty("入组统筹基金收入")
    private BigDecimal groupPoolOfIncome;

    /**
     * 原统筹基金收入
     */
    @ApiModelProperty("原统筹基金收入")
    private BigDecimal oldPoolOfIncome;

    /**
     * 统筹基金收入变化
     */
    @ApiModelProperty("统筹基金收入变化")
    private BigDecimal poolOfIncomeChange;


    /**
     * 数据版本
     */
    @ApiModelProperty("数据版本")
    private String dataVersion;

    /**
     * 结算方式编码
     */
    @ApiModelProperty("结算方式编码")
    private String settCode;

    /**
     * 结算方式名称
     */
    @ApiModelProperty("结算方式名称")
    private String settName;

    /**
     * 保险类型编码
     */
    @ApiModelProperty("保险类型编码")
    private String insuranceTypeCode;

    /**
     * 保险类型名称
     */
    @ApiModelProperty("保险类型名称")
    private String insuranceTypeName;

    /**
     * 医疗付款方式编码
     */
    @ApiModelProperty("医疗付款方式编码")
    private String payMethodCode;

    /**
     * 医疗付款方式名称
     */
    @ApiModelProperty("医疗付款方式名称")
    private String payMethodName;

    /**
     * 病种编码-三级目录代码ID
     */
    @ApiModelProperty("病种编码-三级目录代码ID")
    private String ctlgIdRd;

    /**
     * 病种编码-三级目录编码
     */
    @ApiModelProperty("病种编码-三级目录编码")
    private String ctlgCodeRd;

    /**
     * 病种编码-三级目录名称
     */
    @ApiModelProperty("病种编码-三级目录名称")
    private String ctlgNameRd;

    /**
     * 病种编码-新编码方式
     */
    @ApiModelProperty("病种编码-新编码方式")
    private String ctlgIdRdn;

    /**
     * 病种编码-新编码方式
     */
    @ApiModelProperty("病种编码-新编码方式")
    private String ctlgCodeRdn;

    /**
     * 病种编码-新编码方式
     */
    @ApiModelProperty("病种编码-新编码方式")
    private String ctlgNameRdn;

    /**
     * 病案首页的主键
     */
    @ApiModelProperty("病案首页的主键")
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    private String admissionNo;

    /**
     * 病案号
     */
    @ApiModelProperty("病案号")
    private String medicalRecordId;

    /**
     * 住院号
     */
    @ApiModelProperty("住院号")
    private String hospitalizedNo;

    /**
     * 医院编号
     */
    @ApiModelProperty("医院编号")
    private String hospitalId;

    /**
     * 医院名称
     */
    @ApiModelProperty("医院名称")
    private String hospitalName;

    /**
     * 参保人编码
     */
    @ApiModelProperty("参保人编码")
    private String patientId;

    /**
     * 参保人身份证号
     */
    @ApiModelProperty("参保人身份证号")
    private String patientIdno;

    /**
     * 参保人名称
     */
    @ApiModelProperty("参保人名称")
    private String patientName;

    /**
     * 性别
     */
    @ApiModelProperty("性别")
    private String patientGender;

    /**
     * 入院床位号
     */
    @ApiModelProperty("入院床位号")
    private String inBedNo;

    /**
     * 出院床位号
     */
    @ApiModelProperty(" 出院床位号")
    private String outBedNo;

    /**
     * 入院科室编码
     */
    @ApiModelProperty("入院科室编码")
    private String imdeptCode;

    /**
     * 入院科室名称
     */
    @ApiModelProperty("入院科室名称")
    private String imdeptName;

    /**
     * 转科科室编码
     */
    @ApiModelProperty("转科科室编码")
    private String transferdeptCode;

    /**
     * 转科科室名称
     */
    @ApiModelProperty("转科科室名称")
    private String transferdeptName;

    /**
     * 出院科室编码
     */
    @ApiModelProperty("出院科室编码")
    private String deptCode;
    /**
     * 出院科室名称
     */
    @ApiModelProperty("出院科室名称")
    private String deptName;
    /**
     * 主诊组编码
     */
    @ApiModelProperty("主诊组编码")
    private String doctorGroupCode;

    //费用比
    @ApiModelProperty(name = "费用比")
    private double feeRatio;
    //实际住院日
    @ApiModelProperty(name = "实际住院日")
    private Integer actualDay;

    /**
     * 主诊组名称
     */
    @ApiModelProperty("主诊组名称")
    private String doctorGroupName;

    private String dateMouthStr;

    private String dateYearStr;

    /**
     * 责任医生编码（经治医生）
     */
    @ApiModelProperty("责任医生编码（经治医生）")
    private String doctorCode;

    /**
     * 责任医生名称（经治医生）
     */
    @ApiModelProperty("责任医生名称（经治医生）")
    private String doctorName;

    public Long getHomePageDipLotInfoId() {
        return homePageDipLotInfoId;
    }

    public void setHomePageDipLotInfoId(Long homePageDipLotInfoId) {
        this.homePageDipLotInfoId = homePageDipLotInfoId;
    }

    public String getCoreFlag() {
        return coreFlag;
    }

    public void setCoreFlag(String coreFlag) {
        this.coreFlag = coreFlag;
    }

    public String getInsuranceTypeCode() {
        return insuranceTypeCode;
    }

    public void setInsuranceTypeCode(String insuranceTypeCode) {
        this.insuranceTypeCode = insuranceTypeCode;
    }

    public String getInsuranceTypeName() {
        return insuranceTypeName;
    }

    public void setInsuranceTypeName(String insuranceTypeName) {
        this.insuranceTypeName = insuranceTypeName;
    }

    public String getImdeptName() {
        return imdeptName;
    }

    public void setImdeptName(String imdeptName) {
        this.imdeptName = imdeptName;
    }

    public String getTransferdeptName() {
        return transferdeptName;
    }

    public void setTransferdeptName(String transferdeptName) {
        this.transferdeptName = transferdeptName;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        this.deptName = deptName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setDiagCode(String diagCode) {
        this.diagCode = diagCode;
    }

    public String getDiagCode() {
        return diagCode;
    }

    public void setDiagName(String diagName) {
        this.diagName = diagName;
    }

    public String getDiagName() {
        return diagName;
    }

    public void setOperCode(String operCode) {
        this.operCode = operCode;
    }

    public String getOperCode() {
        return operCode;
    }

    public void setOperName(String operName) {
        this.operName = operName;
    }

    public String getOperName() {
        return operName;
    }


    public void setDiagType(String diagType) {
        this.diagType = diagType;
    }

    public String getDiagType() {
        return diagType;
    }

    public void setDiagTypeName(String diagTypeName) {
        this.diagTypeName = diagTypeName;
    }

    public String getDiagTypeName() {
        return diagTypeName;
    }


    public void setDipDiseCode(String dipDiseCode) {
        this.dipDiseCode = dipDiseCode;
    }

    public String getDipDiseCode() {
        return dipDiseCode;
    }

    public void setDipDiseName(String dipDiseName) {
        this.dipDiseName = dipDiseName;
    }

    public String getDipDiseName() {
        return dipDiseName;
    }

    public void setPayLevel(BigDecimal payLevel) {
        this.payLevel = payLevel;
    }

    public BigDecimal getPayLevel() {
        return payLevel;
    }

    public Double getDiffRatio() {
        return diffRatio;
    }

    public void setTopRateLevel(BigDecimal topRateLevel) {
        this.topRateLevel = topRateLevel;
    }

    public BigDecimal getTopRateLevel() {
        return topRateLevel;
    }

    public void setBottomRateLevel(BigDecimal bottomRateLevel) {
        this.bottomRateLevel = bottomRateLevel;
    }

    public BigDecimal getBottomRateLevel() {
        return bottomRateLevel;
    }

    public void setHospDayAv(BigDecimal hospDayAv) {
        this.hospDayAv = hospDayAv;
    }

    public BigDecimal getHospDayAv() {
        return hospDayAv;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevelName(String riskLevelName) {
        this.riskLevelName = riskLevelName;
    }

    public String getRiskLevelName() {
        return riskLevelName;
    }

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }

    public String getDataVersion() {
        return dataVersion;
    }

    public void setSettCode(String settCode) {
        this.settCode = settCode;
    }

    public String getSettCode() {
        return settCode;
    }

    public void setSettName(String settName) {
        this.settName = settName;
    }

    public String getSettName() {
        return settName;
    }

    public void setPayMethodCode(String payMethodCode) {
        this.payMethodCode = payMethodCode;
    }

    public String getPayMethodCode() {
        return payMethodCode;
    }

    public void setPayMethodName(String payMethodName) {
        this.payMethodName = payMethodName;
    }

    public String getPayMethodName() {
        return payMethodName;
    }

    public void setCtlgIdRd(String ctlgIdRd) {
        this.ctlgIdRd = ctlgIdRd;
    }

    public String getCtlgIdRd() {
        return ctlgIdRd;
    }

    public void setCtlgCodeRd(String ctlgCodeRd) {
        this.ctlgCodeRd = ctlgCodeRd;
    }

    public String getCtlgCodeRd() {
        return ctlgCodeRd;
    }

    public void setCtlgNameRd(String ctlgNameRd) {
        this.ctlgNameRd = ctlgNameRd;
    }

    public String getCtlgNameRd() {
        return ctlgNameRd;
    }

    public void setCtlgIdRdn(String ctlgIdRdn) {
        this.ctlgIdRdn = ctlgIdRdn;
    }

    public String getCtlgIdRdn() {
        return ctlgIdRdn;
    }

    public void setCtlgCodeRdn(String ctlgCodeRdn) {
        this.ctlgCodeRdn = ctlgCodeRdn;
    }

    public String getCtlgCodeRdn() {
        return ctlgCodeRdn;
    }

    public void setCtlgNameRdn(String ctlgNameRdn) {
        this.ctlgNameRdn = ctlgNameRdn;
    }

    public String getCtlgNameRdn() {
        return ctlgNameRdn;
    }

    public BigDecimal getSettleLevel() {
        return settleLevel;
    }

    public BigDecimal getLevelRw() {
        return levelRw;
    }

    public void setLevelRw(BigDecimal levelRw) {
        this.levelRw = levelRw;
    }

    public BigDecimal getSettleRw() {
        return settleRw;
    }

    public void setSettleRw(BigDecimal settleRw) {
        this.settleRw = settleRw;
    }

    public void setSettleLevel(BigDecimal settleLevel) {
        this.settleLevel = settleLevel;
    }

    public void setMedicalHomePageId(Long medicalHomePageId) {
        this.medicalHomePageId = medicalHomePageId;
    }

    public Long getMedicalHomePageId() {
        return medicalHomePageId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
    }

    public void setHospitalizedNo(String hospitalizedNo) {
        this.hospitalizedNo = hospitalizedNo;
    }

    public String getHospitalizedNo() {
        return hospitalizedNo;
    }

    public void setHospitalId(String hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalId() {
        return hospitalId;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setPatientIdno(String patientIdno) {
        this.patientIdno = patientIdno;
    }

    public String getPatientIdno() {
        return patientIdno;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientGender(String patientGender) {
        this.patientGender = patientGender;
    }

    public String getPatientGender() {
        return patientGender;
    }

    public void setInBedNo(String inBedNo) {
        this.inBedNo = inBedNo;
    }

    public String getInBedNo() {
        return inBedNo;
    }

    public void setOutBedNo(String outBedNo) {
        this.outBedNo = outBedNo;
    }

    public String getOutBedNo() {
        return outBedNo;
    }

    public void setImdeptCode(String imdeptCode) {
        this.imdeptCode = imdeptCode;
    }

    public String getImdeptCode() {
        return imdeptCode;
    }

    public void setTransferdeptCode(String transferdeptCode) {
        this.transferdeptCode = transferdeptCode;
    }

    public String getTransferdeptCode() {
        return transferdeptCode;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDoctorGroupCode(String doctorGroupCode) {
        this.doctorGroupCode = doctorGroupCode;
    }

    public String getDoctorGroupCode() {
        return doctorGroupCode;
    }

    public void setDoctorGroupName(String doctorGroupName) {
        this.doctorGroupName = doctorGroupName;
    }

    public String getDoctorGroupName() {
        return doctorGroupName;
    }

    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }

    public String getDoctorCode() {
        return doctorCode;
    }

    public String getDateMouthStr() {
        return dateMouthStr;
    }

    public void setDateMouthStr(String dateMouthStr) {
        this.dateMouthStr = dateMouthStr;
    }

    public String getDateYearStr() {
        return dateYearStr;
    }

    public void setDateYearStr(String dateYearStr) {
        this.dateYearStr = dateYearStr;
    }

    public Double getCalcWeight() {
        return calcWeight;
    }

    public void setCalcWeight(Double calcWeight) {
        this.calcWeight = calcWeight;
    }

    public Integer getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(Integer priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public Integer getBasicFlag() {
        return basicFlag;
    }

    public void setBasicFlag(Integer basicFlag) {
        this.basicFlag = basicFlag;
    }

    public void setDiffRatio(Double diffRatio) {
        this.diffRatio = diffRatio;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getGroupPoolOfIncome() {
        return groupPoolOfIncome;
    }

    public void setGroupPoolOfIncome(BigDecimal groupPoolOfIncome) {
        this.groupPoolOfIncome = groupPoolOfIncome;
    }

    public BigDecimal getOldPoolOfIncome() {
        return oldPoolOfIncome;
    }

    public void setOldPoolOfIncome(BigDecimal oldPoolOfIncome) {
        this.oldPoolOfIncome = oldPoolOfIncome;
    }

    public BigDecimal getPoolOfIncomeChange() {
        return poolOfIncomeChange;
    }

    public void setPoolOfIncomeChange(BigDecimal poolOfIncomeChange) {
        this.poolOfIncomeChange = poolOfIncomeChange;
    }

    public double getFeeRatio() {
        return feeRatio;
    }

    public void setFeeRatio(double feeRatio) {
        this.feeRatio = feeRatio;
    }

    public Integer getActualDay() {
        return actualDay;
    }

    public void setActualDay(Integer actualDay) {
        this.actualDay = actualDay;
    }

    @Override
    public String toString() {
        return "HomePageDipLotInfo{" +
                "homePageDipLotInfoId=" + homePageDipLotInfoId +
                ", serialNo='" + serialNo + '\'' +
                ", diagCode='" + diagCode + '\'' +
                ", diagName='" + diagName + '\'' +
                ", operCode='" + operCode + '\'' +
                ", operName='" + operName + '\'' +
                ", calcWeight=" + calcWeight +
                ", diagType='" + diagType + '\'' +
                ", diagTypeName='" + diagTypeName + '\'' +
                ", priorityLevel=" + priorityLevel +
                ", basicFlag=" + basicFlag +
                ", coreFlag='" + coreFlag + '\'' +
                ", dipDiseCode='" + dipDiseCode + '\'' +
                ", dipDiseName='" + dipDiseName + '\'' +
                ", levelRw=" + levelRw +
                ", settleRw=" + settleRw +
                ", settleLevel=" + settleLevel +
                ", payLevel=" + payLevel +
                ", diffRatio=" + diffRatio +
                ", topRateLevel=" + topRateLevel +
                ", bottomRateLevel=" + bottomRateLevel +
                ", hospDayAv=" + hospDayAv +
                ", riskLevel='" + riskLevel + '\'' +
                ", riskLevelName='" + riskLevelName + '\'' +
                ", totalAmount=" + totalAmount +
                ", groupPoolOfIncome=" + groupPoolOfIncome +
                ", oldPoolOfIncome=" + oldPoolOfIncome +
                ", poolOfIncomeChange=" + poolOfIncomeChange +
                ", dataVersion='" + dataVersion + '\'' +
                ", settCode='" + settCode + '\'' +
                ", settName='" + settName + '\'' +
                ", insuranceTypeCode='" + insuranceTypeCode + '\'' +
                ", insuranceTypeName='" + insuranceTypeName + '\'' +
                ", payMethodCode='" + payMethodCode + '\'' +
                ", payMethodName='" + payMethodName + '\'' +
                ", ctlgIdRd='" + ctlgIdRd + '\'' +
                ", ctlgCodeRd='" + ctlgCodeRd + '\'' +
                ", ctlgNameRd='" + ctlgNameRd + '\'' +
                ", ctlgIdRdn='" + ctlgIdRdn + '\'' +
                ", ctlgCodeRdn='" + ctlgCodeRdn + '\'' +
                ", ctlgNameRdn='" + ctlgNameRdn + '\'' +
                ", medicalHomePageId=" + medicalHomePageId +
                ", admissionNo='" + admissionNo + '\'' +
                ", medicalRecordId='" + medicalRecordId + '\'' +
                ", hospitalizedNo='" + hospitalizedNo + '\'' +
                ", hospitalId='" + hospitalId + '\'' +
                ", hospitalName='" + hospitalName + '\'' +
                ", patientId='" + patientId + '\'' +
                ", patientIdno='" + patientIdno + '\'' +
                ", patientName='" + patientName + '\'' +
                ", patientGender='" + patientGender + '\'' +
                ", inBedNo='" + inBedNo + '\'' +
                ", outBedNo='" + outBedNo + '\'' +
                ", imdeptCode='" + imdeptCode + '\'' +
                ", imdeptName='" + imdeptName + '\'' +
                ", transferdeptCode='" + transferdeptCode + '\'' +
                ", transferdeptName='" + transferdeptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", deptName='" + deptName + '\'' +
                ", doctorGroupCode='" + doctorGroupCode + '\'' +
                ", feeRatio=" + feeRatio +
                ", actualDay=" + actualDay +
                ", doctorGroupName='" + doctorGroupName + '\'' +
                ", dateMouthStr='" + dateMouthStr + '\'' +
                ", dateYearStr='" + dateYearStr + '\'' +
                ", doctorCode='" + doctorCode + '\'' +
                ", doctorName='" + doctorName + '\'' +
                '}';
    }
}
//TOTAL_AMOUNT
//GROUP_POOL_OF_INCOME
//OLD_POOL_OF_INCOME
//POOL_OF_INCOME_CHANGE

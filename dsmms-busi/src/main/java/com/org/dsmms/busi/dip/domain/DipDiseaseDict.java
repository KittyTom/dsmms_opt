package com.org.dsmms.busi.dip.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * DIP病种库配置信息对象 dip_disease_dict
 *
 * @author Captain
 * @date 2022-11-13
 */
public class DipDiseaseDict extends BaseEntity {
    /**
     * 主键
     */
    private Long dipDiseaseDictId;

    /**
     * 序号
     */
    private String serialNo;

    /**
     * 诊断编码
     */
    private String diagCode;

    /**
     * 诊断名称
     */
    private String diagName;

    /**
     * 操作编码
     */
    private String operCode;

    /**
     * 操作名称
     */
    private String operName;

    /**
     * 校正分值
     */
    private String calcWeight;

    /**
     * 类型
     */
    private String diagType;

    /**
     * 类型名称
     */
    private String diagTypeName;

    /**
     * 分组优先级别
     */
    private String priorityLevel;

    /**
     * 是否基层病种
     */
    private String basicFlag;

    /**
     * DIP病种编码
     */
    private String dipDiseCode;

    /**
     * DIP病种编码
     */
    private String dipDiseName;

    /**
     * 支付标准
     */
    private BigDecimal payLevel;

    /**
     * 差异系数
     */
    private String diffRatio;

    /**
     * 高倍率线
     */
    private BigDecimal topRateLevel;

    /**
     * 低倍率线
     */
    private BigDecimal bottomRateLevel;

    /**
     * 平均住院日
     */
    private BigDecimal hospDayAv;

    /**
     * 风险等级
     */
    private String riskLevel;

    /**
     * 风险等级名称
     */
    private String riskLevelName;

    /**
     * 数据版本
     */
    private String dataVersion;

    /**
     * 结算方式编码
     */
    private String settCode;

    /**
     * 结算方式名称
     */
    private String settName;

    /**
     * 医疗付款方式编码
     */
    private String payMethodCode;

    /**
     * 医疗付款方式名称
     */
    private String payMethodName;

    /**
     * 一级目录编码ID
     */
    private String ctlgIdSt;

    /**
     * 一级目录编码
     */
    private String ctlgCodeSt;

    /**
     * 一级目录名称
     */
    private String ctlgNameSt;

    /**
     * 二级目录编码ID
     */
    private String ctlgIdNd;

    /**
     * 二级目录编码
     */
    private String ctlgCodeNd;

    /**
     * 二级目录名称
     */
    private String ctlgNameNd;

    /**
     * 病种编码-三级目录代码ID
     */
    private String ctlgIdRd;

    /**
     * 病种编码-三级目录编码
     */
    private String ctlgCodeRd;

    /**
     * 病种编码-三级目录名称
     */
    private String ctlgNameRd;

    /**
     * 病种编码-新编码方式
     */
    private String ctlgIdRdn;

    /**
     * 病种编码-新编码方式
     */
    private String ctlgCodeRdn;

    /**
     * 病种编码-新编码方式
     */
    private String ctlgNameRdn;

    public void setDipDiseaseDictId(Long dipDiseaseDictId) {
        this.dipDiseaseDictId = dipDiseaseDictId;
    }

    public Long getDipDiseaseDictId() {
        return dipDiseaseDictId;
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

    public void setCalcWeight(String calcWeight) {
        this.calcWeight = calcWeight;
    }

    public String getCalcWeight() {
        return calcWeight;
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

    public void setPriorityLevel(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }

    public void setBasicFlag(String basicFlag) {
        this.basicFlag = basicFlag;
    }

    public String getBasicFlag() {
        return basicFlag;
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

    public void setDiffRatio(String diffRatio) {
        this.diffRatio = diffRatio;
    }

    public String getDiffRatio() {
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

    public void setCtlgIdSt(String ctlgIdSt) {
        this.ctlgIdSt = ctlgIdSt;
    }

    public String getCtlgIdSt() {
        return ctlgIdSt;
    }

    public void setCtlgCodeSt(String ctlgCodeSt) {
        this.ctlgCodeSt = ctlgCodeSt;
    }

    public String getCtlgCodeSt() {
        return ctlgCodeSt;
    }

    public void setCtlgNameSt(String ctlgNameSt) {
        this.ctlgNameSt = ctlgNameSt;
    }

    public String getCtlgNameSt() {
        return ctlgNameSt;
    }

    public void setCtlgIdNd(String ctlgIdNd) {
        this.ctlgIdNd = ctlgIdNd;
    }

    public String getCtlgIdNd() {
        return ctlgIdNd;
    }

    public void setCtlgCodeNd(String ctlgCodeNd) {
        this.ctlgCodeNd = ctlgCodeNd;
    }

    public String getCtlgCodeNd() {
        return ctlgCodeNd;
    }

    public void setCtlgNameNd(String ctlgNameNd) {
        this.ctlgNameNd = ctlgNameNd;
    }

    public String getCtlgNameNd() {
        return ctlgNameNd;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("dipDiseaseDictId", getDipDiseaseDictId())
                .append("serialNo", getSerialNo())
                .append("diagCode", getDiagCode())
                .append("diagName", getDiagName())
                .append("operCode", getOperCode())
                .append("operName", getOperName())
                .append("calcWeight", getCalcWeight())
                .append("diagType", getDiagType())
                .append("diagTypeName", getDiagTypeName())
                .append("priorityLevel", getPriorityLevel())
                .append("basicFlag", getBasicFlag())
                .append("dipDiseCode", getDipDiseCode())
                .append("dipDiseName", getDipDiseName())
                .append("payLevel", getPayLevel())
                .append("diffRatio", getDiffRatio())
                .append("topRateLevel", getTopRateLevel())
                .append("bottomRateLevel", getBottomRateLevel())
                .append("hospDayAv", getHospDayAv())
                .append("riskLevel", getRiskLevel())
                .append("riskLevelName", getRiskLevelName())
                .append("dataVersion", getDataVersion())
                .append("settCode", getSettCode())
                .append("settName", getSettName())
                .append("payMethodCode", getPayMethodCode())
                .append("payMethodName", getPayMethodName())
                .append("ctlgIdSt", getCtlgIdSt())
                .append("ctlgCodeSt", getCtlgCodeSt())
                .append("ctlgNameSt", getCtlgNameSt())
                .append("ctlgIdNd", getCtlgIdNd())
                .append("ctlgCodeNd", getCtlgCodeNd())
                .append("ctlgNameNd", getCtlgNameNd())
                .append("ctlgIdRd", getCtlgIdRd())
                .append("ctlgCodeRd", getCtlgCodeRd())
                .append("ctlgNameRd", getCtlgNameRd())
                .append("ctlgIdRdn", getCtlgIdRdn())
                .append("ctlgCodeRdn", getCtlgCodeRdn())
                .append("ctlgNameRdn", getCtlgNameRdn())
                .append("statusCd", getStatusCd())
                .append("updateDate", getUpdateDate())
                .append("createDate", getCreateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 当地分组病种字典对象 local_disease_dict
 *
 * @author Captain
 * @date 2022-11-20
 */
public class LocalDiseaseDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long localDiseaseDictId;

    /**
     * 序号
     */
    @Excel(name = "序号")
    private String serialNo;

    /**
     * 数据应用类型，DIP、DGR权重、DRG点数
     */
    private String dataType;

    /**
     * 年度
     */
    @Excel(name = "年度")
    private String yearVersion;

    /**
     * 医疗付款方式编码
     */
    private String payMethodCode;

    /**
     * 医疗付款方式名称
     */
    @Excel(name = "基金类型")
    private String payMethodName;

    /**
     * 结算方式
     */
    private String settleCode;

    /**
     * 结算方式名称
     */
    @Excel(name = "结算方式")
    private String settleName;

    /**
     * 数据版本
     */
    @Excel(name = "版本")
    private String dataVersion;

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

    /**
     * 病种类型
     */
    private String dzType;

    /**
     * 病种类型名称
     */
    @Excel(name = "病种类型")
    private String dzTypeName;

    /**
     * 校正分值/病种分值RW
     */
    @Excel(name = "病种分值")
    private BigDecimal calcWeight;

    /**
     * 基准点数RW
     */
    @Excel(name ="基准点数")
    private BigDecimal basisPoint;

    /**
     * 病种权重RW
     */
    @Excel(name = "病种权重")
    private BigDecimal dzWeight;

    /**
     * 分组优先级别
     */
    private Integer priorityLevel;

    /**
     * 是否基层病种
     */
    private Integer basicFlag;

    /**
     * DIP病种编码
     */
    @Excel(name = "入组编码")
    private String dipDiseCode;

    /**
     * DIP病种编码
     */
    @Excel(name = "入组名称")
    private String dipDiseName;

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
     * 支付标准
     */
    @Excel(name = "支付标准")
    private BigDecimal payLevel;

    /**
     * 差异系数
     */
    @Excel(name = "差异调整系数")
    private Double diffRatio;

    /**
     * 高倍率线
     */
    @Excel(name = "高倍率线")
    private BigDecimal topRateLevel;

    /**
     * 低倍率线
     */

    @Excel(name = "低倍率线")
    private BigDecimal bottomRateLevel;

    /**
     * 平均住院日
     */
    @Excel(name = "平均住院日")
    private BigDecimal hospDayAv;

    /**
     * 风险等级
     */
    private String riskLevel;

    /**
     * 风险等级名称
     */
    @Excel(name = "风险等级")
    private String riskLevelName;

    public LocalDiseaseDict(Long localDiseaseDictId) {
        super();
    }

    public LocalDiseaseDict() {
        super();
    }

    public void setLocalDiseaseDictId(Long localDiseaseDictId) {
        this.localDiseaseDictId = localDiseaseDictId;
    }

    public Long getLocalDiseaseDictId() {
        return localDiseaseDictId;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public String getDataType() {
        return dataType;
    }

    public void setYearVersion(String yearVersion) {
        this.yearVersion = yearVersion;
    }

    public String getYearVersion() {
        return yearVersion;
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

    public void setSettleCode(String settleCode) {
        this.settleCode = settleCode;
    }

    public String getSettleCode() {
        return settleCode;
    }

    public void setSettleName(String settleName) {
        this.settleName = settleName;
    }

    public String getSettleName() {
        return settleName;
    }

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }

    public String getDataVersion() {
        return dataVersion;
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

    public void setDzType(String dzType) {
        this.dzType = dzType;
    }

    public String getDzType() {
        return dzType;
    }

    public void setDzTypeName(String dzTypeName) {
        this.dzTypeName = dzTypeName;
    }

    public String getDzTypeName() {
        return dzTypeName;
    }

    public BigDecimal getCalcWeight() {
        return calcWeight;
    }

    public void setCalcWeight(BigDecimal calcWeight) {
        this.calcWeight = calcWeight;
    }

    public BigDecimal getBasisPoint() {
        return basisPoint;
    }

    public void setBasisPoint(BigDecimal basisPoint) {
        this.basisPoint = basisPoint;
    }

    public BigDecimal getDzWeight() {
        return dzWeight;
    }

    public void setDzWeight(BigDecimal dzWeight) {
        this.dzWeight = dzWeight;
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

    public void setPayLevel(BigDecimal payLevel) {
        this.payLevel = payLevel;
    }

    public BigDecimal getPayLevel() {
        return payLevel;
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

    public Double getDiffRatio() {
        return diffRatio;
    }

    public void setDiffRatio(Double diffRatio) {
        this.diffRatio = diffRatio;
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


    @Override
    public String toString() {
        return "LocalDiseaseDict{" +
                "localDiseaseDictId=" + localDiseaseDictId +
                ", serialNo='" + serialNo + '\'' +
                ", dataType='" + dataType + '\'' +
                ", yearVersion='" + yearVersion + '\'' +
                ", payMethodCode='" + payMethodCode + '\'' +
                ", payMethodName='" + payMethodName + '\'' +
                ", settleCode='" + settleCode + '\'' +
                ", settleName='" + settleName + '\'' +
                ", dataVersion='" + dataVersion + '\'' +
                ", ctlgIdSt='" + ctlgIdSt + '\'' +
                ", ctlgCodeSt='" + ctlgCodeSt + '\'' +
                ", ctlgNameSt='" + ctlgNameSt + '\'' +
                ", ctlgIdNd='" + ctlgIdNd + '\'' +
                ", ctlgCodeNd='" + ctlgCodeNd + '\'' +
                ", ctlgNameNd='" + ctlgNameNd + '\'' +
                ", ctlgIdRd='" + ctlgIdRd + '\'' +
                ", ctlgCodeRd='" + ctlgCodeRd + '\'' +
                ", ctlgNameRd='" + ctlgNameRd + '\'' +
                ", ctlgIdRdn='" + ctlgIdRdn + '\'' +
                ", ctlgCodeRdn='" + ctlgCodeRdn + '\'' +
                ", ctlgNameRdn='" + ctlgNameRdn + '\'' +
                ", dzType='" + dzType + '\'' +
                ", dzTypeName='" + dzTypeName + '\'' +
                ", calcWeight=" + calcWeight +
                ", basisPoint=" + basisPoint +
                ", dzWeight=" + dzWeight +
                ", priorityLevel=" + priorityLevel +
                ", basicFlag=" + basicFlag +
                ", dipDiseCode='" + dipDiseCode + '\'' +
                ", dipDiseName='" + dipDiseName + '\'' +
                ", diagCode='" + diagCode + '\'' +
                ", diagName='" + diagName + '\'' +
                ", operCode='" + operCode + '\'' +
                ", operName='" + operName + '\'' +
                ", payLevel=" + payLevel +
                ", diffRatio=" + diffRatio +
                ", topRateLevel=" + topRateLevel +
                ", bottomRateLevel=" + bottomRateLevel +
                ", hospDayAv=" + hospDayAv +
                ", riskLevel='" + riskLevel + '\'' +
                ", riskLevelName='" + riskLevelName + '\'' +
                '}';
    }
}

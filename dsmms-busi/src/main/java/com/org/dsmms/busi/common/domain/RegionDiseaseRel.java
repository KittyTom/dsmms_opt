package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.math.BigDecimal;

/**
 * 系统分组和当地分组病对照关系对象 region_disease_rel
 *
 * @author Captain
 * @date 2023-02-25
 */
public class RegionDiseaseRel extends BaseEntity {

    /**
     * 记录主键
     */
    private Long regionDiseaseRelId;

    /**
     * 序号
     */
    @Excel(name = "序号")
    private String serialNo;

    /**
     * 数据应用类型
     */
    private String dataType;

    /**
     * 年度
     */
    private String yearVersion;

    /**
     * 数据版本
     */
    private String dataVersion;

    /**
     * 地区
     */
    private String regionId;

    /**
     * 地区编码
     */
    private String regionCode;

    /**
     * 地区名称
     */
    private String regionName;

    /**
     * 病种类型
     */
    private String dzType;

    /**
     * 病种类型名称
     */
    private String dzTypeName;

    /**
     * 校正分值/病种分值RW
     */
    private String calcWeight;

    /**
     * 基准点数RW
     */
    private String basisPoint;

    /**
     * 病种权重RW
     */
    private String dzWeight;

    /**
     * 分组优先级别
     */
    private String priorityLevel;

    /**
     * 系统病种编码
     */
    @Excel(name = "DRG编码-系统分组")
    private String sysDiseCode;

    /**
     * 系统病种名称
     */
    private String sysDiseName;

    /**
     * 联系病种编码
     */
    @Excel(name = "DRG编码-临汾")
    private String regionDiseCode;

    /**
     * 联系病种名称
     */
    @Excel(name = "DRG名称-临汾")
    private String regionDiseName;

    /**
     * 分组类型
     */
    private String groupType;

    /**
     * 分组编码
     */
    private String groupCode;

    /**
     * 分组名称
     */
    private String groupName;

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
     * 费率-备用字段
     */
    private BigDecimal payRate;

    /**
     * 成本-备用字段
     */
    private BigDecimal costRate;

    /**
     * 备用字段
     */
    private BigDecimal backSt;

    public void setRegionDiseaseRelId(Long regionDiseaseRelId) {
        this.regionDiseaseRelId = regionDiseaseRelId;
    }

    public Long getRegionDiseaseRelId() {
        return regionDiseaseRelId;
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

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }

    public String getDataVersion() {
        return dataVersion;
    }

    public void setRegionId(String regionId) {
        this.regionId = regionId;
    }

    public String getRegionId() {
        return regionId;
    }

    public void setRegionCode(String regionCode) {
        this.regionCode = regionCode;
    }

    public String getRegionCode() {
        return regionCode;
    }

    public void setRegionName(String regionName) {
        this.regionName = regionName;
    }

    public String getRegionName() {
        return regionName;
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

    public void setCalcWeight(String calcWeight) {
        this.calcWeight = calcWeight;
    }

    public String getCalcWeight() {
        return calcWeight;
    }

    public void setBasisPoint(String basisPoint) {
        this.basisPoint = basisPoint;
    }

    public String getBasisPoint() {
        return basisPoint;
    }

    public void setDzWeight(String dzWeight) {
        this.dzWeight = dzWeight;
    }

    public String getDzWeight() {
        return dzWeight;
    }

    public void setPriorityLevel(String priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    public String getPriorityLevel() {
        return priorityLevel;
    }

    public void setSysDiseCode(String sysDiseCode) {
        this.sysDiseCode = sysDiseCode;
    }

    public String getSysDiseCode() {
        return sysDiseCode;
    }

    public void setSysDiseName(String sysDiseName) {
        this.sysDiseName = sysDiseName;
    }

    public String getSysDiseName() {
        return sysDiseName;
    }

    public void setRegionDiseCode(String regionDiseCode) {
        this.regionDiseCode = regionDiseCode;
    }

    public String getRegionDiseCode() {
        return regionDiseCode;
    }

    public void setRegionDiseName(String regionDiseName) {
        this.regionDiseName = regionDiseName;
    }

    public String getRegionDiseName() {
        return regionDiseName;
    }

    public void setGroupType(String groupType) {
        this.groupType = groupType;
    }

    public String getGroupType() {
        return groupType;
    }

    public void setGroupCode(String groupCode) {
        this.groupCode = groupCode;
    }

    public String getGroupCode() {
        return groupCode;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getGroupName() {
        return groupName;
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

    public void setPayRate(BigDecimal payRate) {
        this.payRate = payRate;
    }

    public BigDecimal getPayRate() {
        return payRate;
    }

    public void setCostRate(BigDecimal costRate) {
        this.costRate = costRate;
    }

    public BigDecimal getCostRate() {
        return costRate;
    }

    public void setBackSt(BigDecimal backSt) {
        this.backSt = backSt;
    }

    public BigDecimal getBackSt() {
        return backSt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("regionDiseaseRelId", getRegionDiseaseRelId())
                .append("serialNo", getSerialNo())
                .append("dataType", getDataType())
                .append("yearVersion", getYearVersion())
                .append("dataVersion", getDataVersion())
                .append("regionId", getRegionId())
                .append("regionCode", getRegionCode())
                .append("regionName", getRegionName())
                .append("dzType", getDzType())
                .append("dzTypeName", getDzTypeName())
                .append("calcWeight", getCalcWeight())
                .append("basisPoint", getBasisPoint())
                .append("dzWeight", getDzWeight())
                .append("priorityLevel", getPriorityLevel())
                .append("sysDiseCode", getSysDiseCode())
                .append("sysDiseName", getSysDiseName())
                .append("regionDiseCode", getRegionDiseCode())
                .append("regionDiseName", getRegionDiseName())
                .append("groupType", getGroupType())
                .append("groupCode", getGroupCode())
                .append("groupName", getGroupName())
                .append("diagCode", getDiagCode())
                .append("diagName", getDiagName())
                .append("operCode", getOperCode())
                .append("operName", getOperName())
                .append("payRate", getPayRate())
                .append("costRate", getCostRate())
                .append("backSt", getBackSt())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

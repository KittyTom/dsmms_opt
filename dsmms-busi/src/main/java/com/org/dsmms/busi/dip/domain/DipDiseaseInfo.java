package com.org.dsmms.busi.dip.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * DIP病种配置信息对象 dip_disease_info
 *
 * @author Captain
 * @date 2022-11-11
 */
public class DipDiseaseInfo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long dipDiseaseInfoId;

    /**
     * 序号
     */
    @Excel(name = "序号")
    private String serialNo;

    /**
     * 诊断编码
     */
    @Excel(name = "诊断编码")
    private String diagCode;

    /**
     * 诊断名称
     */
    @Excel(name = "诊断名称")
    private String diagName;

    /**
     * 操作编码
     */
    @Excel(name = "操作编码")
    private String operCode;

    /**
     * 操作名称
     */
    @Excel(name = "操作名称")
    private String operName;

    /**
     * 类型
     */
    @Excel(name = "类型")
    private String diagType;
    /**
     * 校正分值
     */
    @Excel(name = "校正分值")
    private Double corrected_score;

    /**
     * 类型名称
     */
    @Excel(name = "类别")
    private String diagTypeName;

    /**
     * 分组优先级别
     */
    @Excel(name = "分组优先级别")
    private Integer priorityLevel;

    /**
     * 是否基层病种
     */
    @Excel(name = "是否基层病种")
    private String basicFlag;

    /**
     * DIP病种编码
     */
    @Excel(name = "病种编码")
    private String dipDiseCode;

    /**
     * DIP病种编码
     */
    @Excel(name = "病种名称")
    private String dipDiseName;

    public void setDipDiseaseInfoId(Long dipDiseaseInfoId) {
        this.dipDiseaseInfoId = dipDiseaseInfoId;
    }

    public Long getDipDiseaseInfoId() {
        return dipDiseaseInfoId;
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

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public void setCorrected_score(Double corrected_score) {
        this.corrected_score = corrected_score;
    }

    public Integer getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(Integer priorityLevel) {
        this.priorityLevel = priorityLevel;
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

    public Double getCorrected_score() {
        return corrected_score;
    }

    public String getBasicFlag() {
        return basicFlag;
    }

    public void setBasicFlag(String basicFlag) {
        this.basicFlag = basicFlag;
    }

    @Override
    public String toString() {
        return "DipDiseaseInfo{" +
                "dipDiseaseInfoId=" + dipDiseaseInfoId +
                ", serialNo='" + serialNo + '\'' +
                ", diagCode='" + diagCode + '\'' +
                ", diagName='" + diagName + '\'' +
                ", operCode='" + operCode + '\'' +
                ", operName='" + operName + '\'' +
                ", diagType='" + diagType + '\'' +
                ", corrected_score=" + corrected_score +
                ", diagTypeName='" + diagTypeName + '\'' +
                ", priorityLevel=" + priorityLevel +
                ", basicFlag=" + basicFlag +
                ", dipDiseCode='" + dipDiseCode + '\'' +
                ", dipDiseName='" + dipDiseName + '\'' +
                '}';
    }
}

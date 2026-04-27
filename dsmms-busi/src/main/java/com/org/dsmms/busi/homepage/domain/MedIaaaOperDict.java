package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 医保手术编码对象 med_iaaa_oper_dict
 *
 * @author Captain
 * @date 2022-12-06
 */
public class MedIaaaOperDict extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long medIaaaOperDictId;

    /**
     * 数据版本
     */
    private String dataVersion;

    /**
     * 年度
     */
    private String dataYear;

    /**
     * 手术编码
     */
    private String operationCode;

    /**
     * 手术名称
     */
    private String operationName;

    /**
     * 手术类型编码
     */
    private String operTypeCode;

    /**
     * 手术类型名称
     */
    private String operTypeName;

    /**
     * 是否需要麻醉
     */
    private String anaesFlag;

    /**
     * 是否需要麻醉名称
     */
    private String anaesFlagName;

    /**
     * 是否标记阴影
     */
    private String signShadowFlag;

    /**
     * 是否标记阴影名称
     */
    private String signShadowFlagName;

    /**
     * 亚目编码
     */
    private String suborderCode;

    /**
     * 亚目名称
     */
    private String suborderName;

    /**
     * 类目编码
     */
    private String categoryCode;

    /**
     * 类目名称
     */
    private String categoryName;

    /**
     * 编码分类名称1000，正常；2000灰码
     */
    private String codeType;

    /**
     * 手术操作目录编码
     */
    private String operCtlg;

    /**
     * 手术操作目录名称
     */
    private String operCtlgName;

    public void setMedIaaaOperDictId(Long medIaaaOperDictId) {
        this.medIaaaOperDictId = medIaaaOperDictId;
    }

    public Long getMedIaaaOperDictId() {
        return medIaaaOperDictId;
    }

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }

    public String getDataVersion() {
        return dataVersion;
    }

    public void setDataYear(String dataYear) {
        this.dataYear = dataYear;
    }

    public String getDataYear() {
        return dataYear;
    }

    public void setOperationCode(String operationCode) {
        this.operationCode = operationCode;
    }

    public String getOperationCode() {
        return operationCode;
    }

    public void setOperationName(String operationName) {
        this.operationName = operationName;
    }

    public String getOperationName() {
        return operationName;
    }

    public void setOperTypeCode(String operTypeCode) {
        this.operTypeCode = operTypeCode;
    }

    public String getOperTypeCode() {
        return operTypeCode;
    }

    public void setOperTypeName(String operTypeName) {
        this.operTypeName = operTypeName;
    }

    public String getOperTypeName() {
        return operTypeName;
    }

    public void setAnaesFlag(String anaesFlag) {
        this.anaesFlag = anaesFlag;
    }

    public String getAnaesFlag() {
        return anaesFlag;
    }

    public void setAnaesFlagName(String anaesFlagName) {
        this.anaesFlagName = anaesFlagName;
    }

    public String getAnaesFlagName() {
        return anaesFlagName;
    }

    public void setSignShadowFlag(String signShadowFlag) {
        this.signShadowFlag = signShadowFlag;
    }

    public String getSignShadowFlag() {
        return signShadowFlag;
    }

    public void setSignShadowFlagName(String signShadowFlagName) {
        this.signShadowFlagName = signShadowFlagName;
    }

    public String getSignShadowFlagName() {
        return signShadowFlagName;
    }

    public void setSuborderCode(String suborderCode) {
        this.suborderCode = suborderCode;
    }

    public String getSuborderCode() {
        return suborderCode;
    }

    public void setSuborderName(String suborderName) {
        this.suborderName = suborderName;
    }

    public String getSuborderName() {
        return suborderName;
    }

    public void setCategoryCode(String categoryCode) {
        this.categoryCode = categoryCode;
    }

    public String getCategoryCode() {
        return categoryCode;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCodeType(String codeType) {
        this.codeType = codeType;
    }

    public String getCodeType() {
        return codeType;
    }

    public void setOperCtlg(String operCtlg) {
        this.operCtlg = operCtlg;
    }

    public String getOperCtlg() {
        return operCtlg;
    }

    public void setOperCtlgName(String operCtlgName) {
        this.operCtlgName = operCtlgName;
    }

    public String getOperCtlgName() {
        return operCtlgName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("medIaaaOperDictId" , getMedIaaaOperDictId())
                .append("dataVersion" , getDataVersion())
                .append("dataYear" , getDataYear())
                .append("operationCode" , getOperationCode())
                .append("operationName" , getOperationName())
                .append("operTypeCode" , getOperTypeCode())
                .append("operTypeName" , getOperTypeName())
                .append("anaesFlag" , getAnaesFlag())
                .append("anaesFlagName" , getAnaesFlagName())
                .append("signShadowFlag" , getSignShadowFlag())
                .append("signShadowFlagName" , getSignShadowFlagName())
                .append("suborderCode" , getSuborderCode())
                .append("suborderName" , getSuborderName())
                .append("categoryCode" , getCategoryCode())
                .append("categoryName" , getCategoryName())
                .append("codeType" , getCodeType())
                .append("operCtlg" , getOperCtlg())
                .append("operCtlgName" , getOperCtlgName())
                .append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .toString();
    }
}

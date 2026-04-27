package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 质控校验基础数据配置对象 verif_audit_config_dict
 *
 * @author Captain
 * @date 2023-06-08
 */
public class VerifAuditConfigDict extends BaseEntity {

    /**
     * 记录主键
     */
    private Long verifAuditConfigDictId;

    /**
     * 数据版本
     */
    private String dataVersion;

    /**
     * 年度
     */
    private String dataYear;

    /**
     * 包序列号类型,1000
     */
    private String codeNbrType;

    /**
     * 包序列号
     */
    private String codeNbr;

    /**
     * 包序列号名称
     */
    private String codeNbrName;

    /**
     * 项目编码
     */
    private String itemCode;

    /**
     * 附加编码
     */
    private String addItemCode;

    /**
     * 项目名称
     */
    private String itemName;

    /**
     * 调用规则
     */
    private String callRule;

    /**
     * 调用规则ID
     */
    private String callRuleId;

    /**
     * 数据包数据类型
     */
    private String dataPackageType;

    /**
     * 数据来源
     */
    private String dataSource;

    /**
     * 备用字段
     */
    private String backCond;

    /**
     * 备用字段1
     */
    private String backCondSt;

    /**
     * 备用字段2
     */
    private String backCondNd;


    public void setVerifAuditConfigDictId(Long verifAuditConfigDictId) {
        this.verifAuditConfigDictId = verifAuditConfigDictId;
    }

    public Long getVerifAuditConfigDictId() {
        return verifAuditConfigDictId;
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

    public void setCodeNbrType(String codeNbrType) {
        this.codeNbrType = codeNbrType;
    }

    public String getCodeNbrType() {
        return codeNbrType;
    }

    public void setCodeNbr(String codeNbr) {
        this.codeNbr = codeNbr;
    }

    public String getCodeNbr() {
        return codeNbr;
    }

    public void setCodeNbrName(String codeNbrName) {
        this.codeNbrName = codeNbrName;
    }

    public String getCodeNbrName() {
        return codeNbrName;
    }

    public void setItemCode(String itemCode) {
        this.itemCode = itemCode;
    }

    public String getItemCode() {
        return itemCode;
    }

    public void setAddItemCode(String addItemCode) {
        this.addItemCode = addItemCode;
    }

    public String getAddItemCode() {
        return addItemCode;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public String getItemName() {
        return itemName;
    }

    public void setCallRule(String callRule) {
        this.callRule = callRule;
    }

    public String getCallRule() {
        return callRule;
    }

    public void setCallRuleId(String callRuleId) {
        this.callRuleId = callRuleId;
    }

    public String getCallRuleId() {
        return callRuleId;
    }

    public void setDataPackageType(String dataPackageType) {
        this.dataPackageType = dataPackageType;
    }

    public String getDataPackageType() {
        return dataPackageType;
    }

    public void setDataSource(String dataSource) {
        this.dataSource = dataSource;
    }

    public String getDataSource() {
        return dataSource;
    }

    public void setBackCond(String backCond) {
        this.backCond = backCond;
    }

    public String getBackCond() {
        return backCond;
    }

    public void setBackCondSt(String backCondSt) {
        this.backCondSt = backCondSt;
    }

    public String getBackCondSt() {
        return backCondSt;
    }

    public void setBackCondNd(String backCondNd) {
        this.backCondNd = backCondNd;
    }

    public String getBackCondNd() {
        return backCondNd;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("verifAuditConfigDictId", getVerifAuditConfigDictId())
                .append("dataVersion", getDataVersion())
                .append("dataYear", getDataYear())
                .append("codeNbrType", getCodeNbrType())
                .append("codeNbr", getCodeNbr())
                .append("codeNbrName", getCodeNbrName())
                .append("itemCode", getItemCode())
                .append("addItemCode", getAddItemCode())
                .append("itemName", getItemName())
                .append("callRule", getCallRule())
                .append("callRuleId", getCallRuleId())
                .append("dataPackageType", getDataPackageType())
                .append("dataSource", getDataSource())
                .append("backCond", getBackCond())
                .append("backCondSt", getBackCondSt())
                .append("backCondNd", getBackCondNd())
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

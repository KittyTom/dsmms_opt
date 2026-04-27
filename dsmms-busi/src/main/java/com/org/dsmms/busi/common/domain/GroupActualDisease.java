package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 根据实际项目支付数据配置对象 group_actual_disease
 *
 * @author Captain
 * @date 2023-08-23
 */
public class GroupActualDisease extends BaseEntity {
    /**
     * 记录主键
     */
    private Long groupActualDiseaseId;

    /**
     * 序号
     */
    private String serialNo;

    /**
     * 结算方式主键
     */
    private Long settleDictId;

    /**
     * 结算方式
     */
    private String settleCode;

    /**
     * 结算方式名称
     */
    @Excel(name = "*结算方式")
    private String settleName;

    /**
     * 结算方式类型编码
     */
    private String settleTypeCode;

    /**
     * 结算方式类型名称
     */
    private String settleTypeName;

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
     * 病种编码
     */
    @Excel(name = "*病种编码")
    private String groupDiseCode;

    /**
     * 病种名称
     */
    @Excel(name = "*病种名称")
    private String groupDiseName;

    /**
     * 病种分类
     */
    private String groupActualStatus;

    public void setGroupActualDiseaseId(Long groupActualDiseaseId) {
        this.groupActualDiseaseId = groupActualDiseaseId;
    }

    public Long getGroupActualDiseaseId() {
        return groupActualDiseaseId;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setSettleDictId(Long settleDictId) {
        this.settleDictId = settleDictId;
    }

    public Long getSettleDictId() {
        return settleDictId;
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

    public void setSettleTypeCode(String settleTypeCode) {
        this.settleTypeCode = settleTypeCode;
    }

    public String getSettleTypeCode() {
        return settleTypeCode;
    }

    public void setSettleTypeName(String settleTypeName) {
        this.settleTypeName = settleTypeName;
    }

    public String getSettleTypeName() {
        return settleTypeName;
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

    public void setGroupDiseCode(String groupDiseCode) {
        this.groupDiseCode = groupDiseCode;
    }

    public String getGroupDiseCode() {
        return groupDiseCode;
    }

    public void setGroupDiseName(String groupDiseName) {
        this.groupDiseName = groupDiseName;
    }

    public String getGroupDiseName() {
        return groupDiseName;
    }

    public void setGroupActualStatus(String groupActualStatus) {
        this.groupActualStatus = groupActualStatus;
    }

    public String getGroupActualStatus() {
        return groupActualStatus;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("groupActualDiseaseId", getGroupActualDiseaseId()).append("serialNo", getSerialNo())
                .append("settleDictId", getSettleDictId()).append("settleCode", getSettleCode())
                .append("settleName", getSettleName()).append("settleTypeCode", getSettleTypeCode())
                .append("settleTypeName", getSettleTypeName()).append("diagCode", getDiagCode())
                .append("diagName", getDiagName()).append("operCode", getOperCode())
                .append("operName", getOperName()).append("groupDiseCode", getGroupDiseCode())
                .append("groupDiseName", getGroupDiseName()).append("groupActualStatus", getGroupActualStatus())
                .append("statusCd", getStatusCd()).append("updateDate", getUpdateDate())
                .append("createDate", getCreateDate()).append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff()).append("remark", getRemark()).toString();
    }
}

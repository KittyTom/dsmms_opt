package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 结算方式对象 settle_dict
 *
 * @author Captain
 * @date 2022-11-20
 */
public class SettleDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long settleDictId;

    /**
     * 结算方式
     */
    private String settleCode;

    /**
     * 结算方式名称
     */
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
     * 结算等级编码
     */
    private String settleLevelCode;

    /**
     * 结算等级名称
     */
    private String settleLevelName;

    /**
     * RW结算公式
     */
    private String rwSettleFormula;

    private List<String> rwList;
    /**
     * 标准结算公式
     */
    private String stSettleFormula;

    private List<String> stList;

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

    public void setSettleLevelCode(String settleLevelCode) {
        this.settleLevelCode = settleLevelCode;
    }

    public String getSettleLevelCode() {
        return settleLevelCode;
    }

    public void setSettleLevelName(String settleLevelName) {
        this.settleLevelName = settleLevelName;
    }

    public String getSettleLevelName() {
        return settleLevelName;
    }

    public void setRwSettleFormula(String rwSettleFormula) {
        this.rwSettleFormula = rwSettleFormula;
    }

    public String getRwSettleFormula() {
        return rwSettleFormula;
    }

    public void setStSettleFormula(String stSettleFormula) {
        this.stSettleFormula = stSettleFormula;
    }

    public String getStSettleFormula() {
        return stSettleFormula;
    }

    public List<String> getRwList() {
        return rwList;
    }

    public void setRwList(List<String> rwList) {
        this.rwList = rwList;
    }

    public List<String> getStList() {
        return stList;
    }

    public void setStList(List<String> stList) {
        this.stList = stList;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("settleDictId", getSettleDictId())
                .append("settleCode", getSettleCode())
                .append("settleName", getSettleName())
                .append("settleTypeCode", getSettleTypeCode())
                .append("settleTypeName", getSettleTypeName())
                .append("settleLevelCode", getSettleLevelCode())
                .append("settleLevelName", getSettleLevelName())
                .append("rwSettleFormula", getRwSettleFormula())
                .append("stSettleFormula", getStSettleFormula())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}

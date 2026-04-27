package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.models.auth.In;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 基金类型对象 func_type_dict
 *
 * @author Captain
 * @date 2023-08-18
 */
public class FuncTypeDict extends BaseEntity {
    /**
     * 记录主键
     */
    private Long funcTypeDictId;

    /**
     * 基金类型编码
     */
    private String fundTypeCode;

    /**
     * 基金类型名称
     */
    private String fundTypeName;

    /**
     * 结算方式
     */
    private String settleCode;

    /**
     * 结算方式名称
     */
    private String settleName;

    /**
     * 基金类型状态
     */
    private Integer fundTypeStatus;

    /**
     * 医院统筹区省级id
     */
    private Long opaPrId;

    /**
     * 医院统筹区省级编码
     */
    private String opaPrCode;

    /**
     * 医院统筹区省级名称
     */
    private String opaPrName;

    /**
     * 医院统筹区市级id
     */
    private Long opaCityId;

    /**
     * 医院统筹区市级编码
     */
    private String opaCityCode;

    /**
     * 医院统筹区市级名称
     */
    private String opaCityName;

    /**
     * 医院统筹区县级id
     */
    private Long opaCountyId;

    /**
     * 医院统筹区县级编码
     */
    private String opaCountyCode;

    /**
     * 医院统筹区县级名称
     */
    private String opaCountyName;

    /**
     * 医院统筹区镇级id
     */
    private Long opaTownId;

    /**
     * 医院统筹区镇级编码
     */
    private String opaTownCode;

    /**
     * 医院统筹区镇级名称
     */
    private String opaTownName;

    /**
     * 排序
     */
    private Long grouperSort;

    /**
     * 病人参保地类型，全部，本地参保地，外地参保地
     */
    private String insuredCd;

    /**
     * 病人参保地类型名称
     */
    private String insuredCdName;

    /**
     * 病人参保地省级id
     */
    private Long insuredPrId;

    /**
     * 病人参保地省级编码
     */
    private String insuredPrCode;

    /**
     * 病人参保地省级名称
     */
    private String insuredPrName;

    /**
     * 病人参保地市级id
     */
    private Long insuredCityId;

    /**
     * 病人参保地市级编码
     */
    private String insuredCityCode;

    /**
     * 病人参保地市级名称
     */
    private String insuredCityName;

    /**
     * 病人参保地县级id
     */
    private Long insuredCountyId;

    /**
     * 病人参保地县级编码
     */
    private String insuredCountyCode;

    /**
     * 病人参保地县级名称
     */
    private String insuredCountyName;


    public void setFuncTypeDictId(Long funcTypeDictId) {
        this.funcTypeDictId = funcTypeDictId;
    }

    public Long getFuncTypeDictId() {
        return funcTypeDictId;
    }

    public void setFundTypeCode(String fundTypeCode) {
        this.fundTypeCode = fundTypeCode;
    }

    public String getFundTypeCode() {
        return fundTypeCode;
    }

    public void setFundTypeName(String fundTypeName) {
        this.fundTypeName = fundTypeName;
    }

    public String getFundTypeName() {
        return fundTypeName;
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

    public Integer getFundTypeStatus() {
        return fundTypeStatus;
    }

    public void setFundTypeStatus(Integer fundTypeStatus) {
        this.fundTypeStatus = fundTypeStatus;
    }

    public void setOpaPrId(Long opaPrId) {
        this.opaPrId = opaPrId;
    }

    public Long getOpaPrId() {
        return opaPrId;
    }

    public void setOpaPrCode(String opaPrCode) {
        this.opaPrCode = opaPrCode;
    }

    public String getOpaPrCode() {
        return opaPrCode;
    }

    public void setOpaPrName(String opaPrName) {
        this.opaPrName = opaPrName;
    }

    public String getOpaPrName() {
        return opaPrName;
    }

    public void setOpaCityId(Long opaCityId) {
        this.opaCityId = opaCityId;
    }

    public Long getOpaCityId() {
        return opaCityId;
    }

    public void setOpaCityCode(String opaCityCode) {
        this.opaCityCode = opaCityCode;
    }

    public String getOpaCityCode() {
        return opaCityCode;
    }

    public void setOpaCityName(String opaCityName) {
        this.opaCityName = opaCityName;
    }

    public String getOpaCityName() {
        return opaCityName;
    }

    public void setOpaCountyId(Long opaCountyId) {
        this.opaCountyId = opaCountyId;
    }

    public Long getOpaCountyId() {
        return opaCountyId;
    }

    public void setOpaCountyCode(String opaCountyCode) {
        this.opaCountyCode = opaCountyCode;
    }

    public String getOpaCountyCode() {
        return opaCountyCode;
    }

    public void setOpaCountyName(String opaCountyName) {
        this.opaCountyName = opaCountyName;
    }

    public String getOpaCountyName() {
        return opaCountyName;
    }

    public void setOpaTownId(Long opaTownId) {
        this.opaTownId = opaTownId;
    }

    public Long getOpaTownId() {
        return opaTownId;
    }

    public void setOpaTownCode(String opaTownCode) {
        this.opaTownCode = opaTownCode;
    }

    public String getOpaTownCode() {
        return opaTownCode;
    }

    public void setOpaTownName(String opaTownName) {
        this.opaTownName = opaTownName;
    }

    public String getOpaTownName() {
        return opaTownName;
    }

    public void setGrouperSort(Long grouperSort) {
        this.grouperSort = grouperSort;
    }

    public Long getGrouperSort() {
        return grouperSort;
    }

    public void setInsuredCd(String insuredCd) {
        this.insuredCd = insuredCd;
    }

    public String getInsuredCd() {
        return insuredCd;
    }

    public void setInsuredCdName(String insuredCdName) {
        this.insuredCdName = insuredCdName;
    }

    public String getInsuredCdName() {
        return insuredCdName;
    }

    public void setInsuredPrId(Long insuredPrId) {
        this.insuredPrId = insuredPrId;
    }

    public Long getInsuredPrId() {
        return insuredPrId;
    }

    public void setInsuredPrCode(String insuredPrCode) {
        this.insuredPrCode = insuredPrCode;
    }

    public String getInsuredPrCode() {
        return insuredPrCode;
    }

    public void setInsuredPrName(String insuredPrName) {
        this.insuredPrName = insuredPrName;
    }

    public String getInsuredPrName() {
        return insuredPrName;
    }

    public void setInsuredCityId(Long insuredCityId) {
        this.insuredCityId = insuredCityId;
    }

    public Long getInsuredCityId() {
        return insuredCityId;
    }

    public void setInsuredCityCode(String insuredCityCode) {
        this.insuredCityCode = insuredCityCode;
    }

    public String getInsuredCityCode() {
        return insuredCityCode;
    }

    public void setInsuredCityName(String insuredCityName) {
        this.insuredCityName = insuredCityName;
    }

    public String getInsuredCityName() {
        return insuredCityName;
    }

    public void setInsuredCountyId(Long insuredCountyId) {
        this.insuredCountyId = insuredCountyId;
    }

    public Long getInsuredCountyId() {
        return insuredCountyId;
    }

    public void setInsuredCountyCode(String insuredCountyCode) {
        this.insuredCountyCode = insuredCountyCode;
    }

    public String getInsuredCountyCode() {
        return insuredCountyCode;
    }

    public void setInsuredCountyName(String insuredCountyName) {
        this.insuredCountyName = insuredCountyName;
    }

    public String getInsuredCountyName() {
        return insuredCountyName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("funcTypeDictId", getFuncTypeDictId())
                .append("fundTypeCode", getFundTypeCode())
                .append("fundTypeName", getFundTypeName())
                .append("settleCode", getSettleCode())
                .append("settleName", getSettleName())
                .append("fundTypeStatus", getFundTypeStatus())
                .append("opaPrId", getOpaPrId())
                .append("opaPrCode", getOpaPrCode())
                .append("opaPrName", getOpaPrName())
                .append("opaCityId", getOpaCityId())
                .append("opaCityCode", getOpaCityCode())
                .append("opaCityName", getOpaCityName())
                .append("opaCountyId", getOpaCountyId())
                .append("opaCountyCode", getOpaCountyCode())
                .append("opaCountyName", getOpaCountyName())
                .append("opaTownId", getOpaTownId())
                .append("opaTownCode", getOpaTownCode())
                .append("opaTownName", getOpaTownName())
                .append("grouperSort", getGrouperSort())
                .append("statusCd", getStatusCd())
                .append("insuredCd", getInsuredCd())
                .append("insuredCdName", getInsuredCdName())
                .append("insuredPrId", getInsuredPrId())
                .append("insuredPrCode", getInsuredPrCode())
                .append("insuredPrName", getInsuredPrName())
                .append("insuredCityId", getInsuredCityId())
                .append("insuredCityCode", getInsuredCityCode())
                .append("insuredCityName", getInsuredCityName())
                .append("insuredCountyId", getInsuredCountyId())
                .append("insuredCountyCode", getInsuredCountyCode())
                .append("insuredCountyName", getInsuredCountyName())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

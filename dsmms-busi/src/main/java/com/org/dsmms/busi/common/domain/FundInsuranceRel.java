package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 险种基金关系对象 fund_insurance_rel
 *
 * @author Captain
 * @date 2022-11-20
 */
public class FundInsuranceRel extends BaseEntity {

    /**
     * 记录主键
     */
    private Long fundInsuranceRelId;

    /**
     * 基金类型主键
     */
    private Long funcTypeDictId;

    /**
     * 险种类型主键
     */
    private Long insuranceTypeDictId;

    public FundInsuranceRel(Long funcTypeDictId) {
        super();
    }
    public FundInsuranceRel() {
    }

    public FundInsuranceRel(Long funcTypeDictId, Long insuranceTypeDictId) {
        super();
    }

    public void setFundInsuranceRelId(Long fundInsuranceRelId) {
        this.fundInsuranceRelId = fundInsuranceRelId;
    }

    public Long getFundInsuranceRelId() {
        return fundInsuranceRelId;
    }

    public void setFuncTypeDictId(Long funcTypeDictId) {
        this.funcTypeDictId = funcTypeDictId;
    }

    public Long getFuncTypeDictId() {
        return funcTypeDictId;
    }

    public void setInsuranceTypeDictId(Long insuranceTypeDictId) {
        this.insuranceTypeDictId = insuranceTypeDictId;
    }

    public Long getInsuranceTypeDictId() {
        return insuranceTypeDictId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("fundInsuranceRelId" , getFundInsuranceRelId())
                .append("funcTypeDictId" , getFuncTypeDictId())
                .append("insuranceTypeDictId" , getInsuranceTypeDictId())
                .append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff())
                .append("createDate" , getCreateDate())
                .append("updateDate" , getUpdateDate())
                .append("updateStaff" , getUpdateStaff())
                .append("REMARK" , getRemark())
                .toString();
    }
}

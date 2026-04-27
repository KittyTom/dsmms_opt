package com.org.dsmms.busi.kc.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 参保人员住院费用信息对象 misl_fee
 *
 * @author Captain
 * @date 2022-11-08
 */
public class MislFee extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mislFeeId;

    /**
     * 记录就诊记录号，住院流水号，唯一
     */
    @Excel(name = "记录就诊记录号，住院流水号，唯一")
    private String aaz217;

    /**
     * 记录医疗收费项目类别
     */
    @Excel(name = "记录医疗收费项目类别")
    private Long feeKind;

    /**
     * 记录项目总金额
     */
    @Excel(name = "记录项目总金额")
    private Long fee;

    /**
     * 记录项目甲类金额
     */
    @Excel(name = "记录项目甲类金额")
    private Long feeJl;

    /**
     * 记录项目乙类金额
     */
    @Excel(name = "记录项目乙类金额")
    private Long feeYx;

    /**
     * 记录项目自费金额
     */
    @Excel(name = "记录项目自费金额")
    private Long feeZf;

    /**
     * 记录项目其他金额
     */
    @Excel(name = "记录项目其他金额")
    private Long feeQt;

    /**
     * 记录结算清单中的主键
     */
    @Excel(name = "记录结算清单中的主键")
    private Long mislId;

    /**
     * 记录有效状态,系统内自用接口可以没有
     */
    @Excel(name = "记录有效状态,系统内自用接口可以没有")
    private Long aae100;

    public void setMislFeeId(Long mislFeeId) {
        this.mislFeeId = mislFeeId;
    }

    public Long getMislFeeId() {
        return mislFeeId;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setFeeKind(Long feeKind) {
        this.feeKind = feeKind;
    }

    public Long getFeeKind() {
        return feeKind;
    }

    public void setFee(Long fee) {
        this.fee = fee;
    }

    public Long getFee() {
        return fee;
    }

    public void setFeeJl(Long feeJl) {
        this.feeJl = feeJl;
    }

    public Long getFeeJl() {
        return feeJl;
    }

    public void setFeeYx(Long feeYx) {
        this.feeYx = feeYx;
    }

    public Long getFeeYx() {
        return feeYx;
    }

    public void setFeeZf(Long feeZf) {
        this.feeZf = feeZf;
    }

    public Long getFeeZf() {
        return feeZf;
    }

    public void setFeeQt(Long feeQt) {
        this.feeQt = feeQt;
    }

    public Long getFeeQt() {
        return feeQt;
    }

    public void setMislId(Long mislId) {
        this.mislId = mislId;
    }

    public Long getMislId() {
        return mislId;
    }

    public void setAae100(Long aae100) {
        this.aae100 = aae100;
    }

    public Long getAae100() {
        return aae100;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mislFeeId", getMislFeeId())
                .append("aaz217", getAaz217())
                .append("feeKind", getFeeKind())
                .append("fee", getFee())
                .append("feeJl", getFeeJl())
                .append("feeYx", getFeeYx())
                .append("feeZf", getFeeZf())
                .append("feeQt", getFeeQt())
                .append("mislId", getMislId())
                .append("aae100", getAae100())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}

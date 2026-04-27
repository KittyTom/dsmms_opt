package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * CC对象 drg_cc
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgCc extends BaseEntity {

    /**
     * 记录主键
     */
    private Long drgCcId;

    /**
     * 诊断编码
     */
    @Excel(name = "diagnosis_code")
    private String ccOperCode;

    /**
     * 诊断名称
     */
    @Excel(name = "diagnosis_name")
    private String ccOperName;

    /**
     * 排除表编号
     */
    @Excel(name = "excluded_table")
    private String ccExcludeTableId;


    public void setDrgCcId(Long drgCcId) {
        this.drgCcId = drgCcId;
    }

    public Long getDrgCcId() {
        return drgCcId;
    }

    public void setCcOperCode(String ccOperCode) {
        this.ccOperCode = ccOperCode;
    }

    public String getCcOperCode() {
        return ccOperCode;
    }

    public void setCcOperName(String ccOperName) {
        this.ccOperName = ccOperName;
    }

    public String getCcOperName() {
        return ccOperName;
    }

    public void setCcExcludeTableId(String ccExcludeTableId) {
        this.ccExcludeTableId = ccExcludeTableId;
    }

    public String getCcExcludeTableId() {
        return ccExcludeTableId;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgCcId", getDrgCcId())
                .append("ccOperCode", getCcOperCode())
                .append("ccOperName", getCcOperName())
                .append("ccExcludeTableId", getCcExcludeTableId())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

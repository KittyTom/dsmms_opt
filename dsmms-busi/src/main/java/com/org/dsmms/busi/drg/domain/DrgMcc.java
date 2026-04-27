package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * MCC对象 drg_mcc
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgMcc extends BaseEntity {

    /**
     * 记录主键
     */
    private Long drgMccId;

    /**
     * 诊断编码
     */
    @Excel(name = "diagnosis_code")
    private String mccOperCode;

    /**
     * 诊断名称
     */

    @Excel(name = "diagnosis_name")
    private String mccOperName;

    /**
     * 排除表编号
     */

    @Excel(name = "excluded_table")
    private String mccExcludeTableId;

    public void setDrgMccId(Long drgMccId) {
        this.drgMccId = drgMccId;
    }

    public Long getDrgMccId() {
        return drgMccId;
    }

    public void setMccOperCode(String mccOperCode) {
        this.mccOperCode = mccOperCode;
    }

    public String getMccOperCode() {
        return mccOperCode;
    }

    public void setMccOperName(String mccOperName) {
        this.mccOperName = mccOperName;
    }

    public String getMccOperName() {
        return mccOperName;
    }

    public void setMccExcludeTableId(String mccExcludeTableId) {
        this.mccExcludeTableId = mccExcludeTableId;
    }

    public String getMccExcludeTableId() {
        return mccExcludeTableId;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgMccId", getDrgMccId())
                .append("mccOperCode", getMccOperCode())
                .append("mccOperName", getMccOperName())
                .append("mccExcludeTableId", getMccExcludeTableId())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

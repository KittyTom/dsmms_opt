package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import com.org.dsmms.common.xss.Xss;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 排除诊断对象 drg_exclude
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgExclude extends BaseEntity {
    /**
     * 记录主键
     */
    private Long drgExcludeId;

    /**
     * 排除表编号
     */
    @Excel(name = "table_name")
    private String excludeExcludeTableId;

    /**
     * 诊断编码
     */
    @Excel(name = "diagnosis_code")
    private String excludeOperCode;

    /**
     * 诊断名称
     */
    @Excel(name = "diagnosis_name")
    private String excludeOperName;

    public void setDrgExcludeId(Long drgExcludeId) {
        this.drgExcludeId = drgExcludeId;
    }

    public Long getDrgExcludeId() {
        return drgExcludeId;
    }

    public void setExcludeExcludeTableId(String excludeExcludeTableId) {
        this.excludeExcludeTableId = excludeExcludeTableId;
    }

    public String getExcludeExcludeTableId() {
        return excludeExcludeTableId;
    }

    public void setExcludeOperCode(String excludeOperCode) {
        this.excludeOperCode = excludeOperCode;
    }

    public String getExcludeOperCode() {
        return excludeOperCode;
    }

    public void setExcludeOperName(String excludeOperName) {
        this.excludeOperName = excludeOperName;
    }

    public String getExcludeOperName() {
        return excludeOperName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgExcludeId", getDrgExcludeId())
                .append("excludeExcludeTableId", getExcludeExcludeTableId())
                .append("excludeOperCode", getExcludeOperCode())
                .append("excludeOperName", getExcludeOperName())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

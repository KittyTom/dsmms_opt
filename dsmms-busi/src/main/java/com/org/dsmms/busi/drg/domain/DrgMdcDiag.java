package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * MDC诊断对象 drg_mdc_diag
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgMdcDiag extends BaseEntity {
    /**
     * 记录主键
     */
    private Long drgMdcDiagId;

    /**
     * MDC编码
     */
    @Excel(name = "mdc_code")
    private String mdcCode;

    /**
     * MDC分类
     */
    @Excel(name = "classification")
    private String mdcClassify;

    /**
     * MDC诊断编码
     */
    @Excel(name = "diagnosis_code")
    private String mdcDiagcode;

    /**
     * MDC诊断名称
     */
    @Excel(name = "diagnosis_name")
    private String mdcDiagname;

    public void setDrgMdcDiagId(Long drgMdcDiagId) {
        this.drgMdcDiagId = drgMdcDiagId;
    }

    public Long getDrgMdcDiagId() {
        return drgMdcDiagId;
    }

    public void setMdcCode(String mdcCode) {
        this.mdcCode = mdcCode;
    }

    public String getMdcCode() {
        return mdcCode;
    }

    public void setMdcClassify(String mdcClassify) {
        this.mdcClassify = mdcClassify;
    }

    public String getMdcClassify() {
        return mdcClassify;
    }

    public void setMdcDiagcode(String mdcDiagcode) {
        this.mdcDiagcode = mdcDiagcode;
    }

    public String getMdcDiagcode() {
        return mdcDiagcode;
    }

    public void setMdcDiagname(String mdcDiagname) {
        this.mdcDiagname = mdcDiagname;
    }

    public String getMdcDiagname() {
        return mdcDiagname;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgMdcDiagId", getDrgMdcDiagId())
                .append("mdcCode", getMdcCode())
                .append("mdcClassify", getMdcClassify())
                .append("mdcDiagcode", getMdcDiagcode())
                .append("mdcDiagname", getMdcDiagname())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

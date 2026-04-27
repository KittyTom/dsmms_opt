package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * ADRG诊断对象 drg_adrg_diag
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgAdrgDiag extends BaseEntity {

    /**
     * 记录主键
     */
    private Long drgAdrgDiagId;

    /**
     * MDC编码
     */
    @Excel(name = "mdc_code")
    private String mdcCode;

    /**
     * ADRG分类
     */
    @Excel(name = "classification")
    private String adrgClassify;

    /**
     * ADTG诊断编码
     */
    @Excel(name = "diagnosis_code")
    private String adrgDiagcode;

    /**
     * ADRG诊断名称
     */
    @Excel(name = "diagnosis_name")
    private String adrgDiagname;

    public void setDrgAdrgDiagId(Long drgAdrgDiagId) {
        this.drgAdrgDiagId = drgAdrgDiagId;
    }

    public Long getDrgAdrgDiagId() {
        return drgAdrgDiagId;
    }

    public void setMdcCode(String mdcCode) {
        this.mdcCode = mdcCode;
    }

    public String getMdcCode() {
        return mdcCode;
    }

    public void setAdrgClassify(String adrgClassify) {
        this.adrgClassify = adrgClassify;
    }

    public String getAdrgClassify() {
        return adrgClassify;
    }

    public void setAdrgDiagcode(String adrgDiagcode) {
        this.adrgDiagcode = adrgDiagcode;
    }

    public String getAdrgDiagcode() {
        return adrgDiagcode;
    }

    public void setAdrgDiagname(String adrgDiagname) {
        this.adrgDiagname = adrgDiagname;
    }

    public String getAdrgDiagname() {
        return adrgDiagname;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgAdrgDiagId", getDrgAdrgDiagId())
                .append("mdcCode", getMdcCode())
                .append("adrgClassify", getAdrgClassify())
                .append("adrgDiagcode", getAdrgDiagcode())
                .append("adrgDiagname", getAdrgDiagname())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

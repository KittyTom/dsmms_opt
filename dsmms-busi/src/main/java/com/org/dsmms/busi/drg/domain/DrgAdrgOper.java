package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * ADRG手术对象 drg_adrg_oper
 *
 * @author Captain
 * @date 2022-12-11
 */
public class DrgAdrgOper extends BaseEntity {
    /**
     * 记录主键
     */
    private Long drgAdrgOperId;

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
     * 手术及操作编码
     */
    @Excel(name = "operation_code")
    private String adrgOpercode;

    /**
     * 手术及操作名称
     */
    @Excel(name = "operation_name")
    private String adrgOpername;

    public void setDrgAdrgOperId(Long drgAdrgOperId) {
        this.drgAdrgOperId = drgAdrgOperId;
    }

    public Long getDrgAdrgOperId() {
        return drgAdrgOperId;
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

    public void setAdrgOpercode(String adrgOpercode) {
        this.adrgOpercode = adrgOpercode;
    }

    public String getAdrgOpercode() {
        return adrgOpercode;
    }

    public void setAdrgOpername(String adrgOpername) {
        this.adrgOpername = adrgOpername;
    }

    public String getAdrgOpername() {
        return adrgOpername;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("drgAdrgOperId", getDrgAdrgOperId())
                .append("mdcCode", getMdcCode())
                .append("adrgClassify", getAdrgClassify())
                .append("adrgOpercode", getAdrgOpercode())
                .append("adrgOpername", getAdrgOpername())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

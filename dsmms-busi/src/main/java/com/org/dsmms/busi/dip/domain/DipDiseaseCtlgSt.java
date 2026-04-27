package com.org.dsmms.busi.dip.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * DIP病种一级目录信息对象 dip_disease_ctlg_st
 *
 * @author Captain
 * @date 2022-11-13
 */
public class DipDiseaseCtlgSt extends BaseEntity {

    /**
     * 主键
     */
    private Long ctlgStId;

    /**
     * 序号
     */
    private String serialNo;

    /**
     * 数据版本
     */
    private String dataVersion;

    /**
     * 年度
     */
    private String dataYear;

    /**
     * 一级目录编码ID
     */
    private String ctlgIdSt;

    /**
     * 一级目录编码
     */
    private String ctlgCodeSt;

    /**
     * 一级目录名称
     */
    private String ctlgNameSt;

    public void setCtlgStId(Long ctlgStId) {
        this.ctlgStId = ctlgStId;
    }

    public Long getCtlgStId() {
        return ctlgStId;
    }

    public void setSerialNo(String serialNo) {
        this.serialNo = serialNo;
    }

    public String getSerialNo() {
        return serialNo;
    }

    public void setDataVersion(String dataVersion) {
        this.dataVersion = dataVersion;
    }

    public String getDataVersion() {
        return dataVersion;
    }

    public void setDataYear(String dataYear) {
        this.dataYear = dataYear;
    }

    public String getDataYear() {
        return dataYear;
    }

    public void setCtlgIdSt(String ctlgIdSt) {
        this.ctlgIdSt = ctlgIdSt;
    }

    public String getCtlgIdSt() {
        return ctlgIdSt;
    }

    public void setCtlgCodeSt(String ctlgCodeSt) {
        this.ctlgCodeSt = ctlgCodeSt;
    }

    public String getCtlgCodeSt() {
        return ctlgCodeSt;
    }

    public void setCtlgNameSt(String ctlgNameSt) {
        this.ctlgNameSt = ctlgNameSt;
    }

    public String getCtlgNameSt() {
        return ctlgNameSt;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("ctlgStId", getCtlgStId())
                .append("serialNo", getSerialNo())
                .append("dataVersion", getDataVersion())
                .append("dataYear", getDataYear())
                .append("ctlgIdSt", getCtlgIdSt())
                .append("ctlgCodeSt", getCtlgCodeSt())
                .append("ctlgNameSt", getCtlgNameSt())
                .append("statusCd", getStatusCd())
                .append("updateDate", getUpdateDate())
                .append("createDate", getCreateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

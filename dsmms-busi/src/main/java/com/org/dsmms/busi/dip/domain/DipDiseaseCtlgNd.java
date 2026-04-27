package com.org.dsmms.busi.dip.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * DIP病种二级目录信息对象 dip_disease_ctlg_nd
 *
 * @author Captain
 * @date 2022-11-13
 */
public class DipDiseaseCtlgNd extends BaseEntity {

    /**
     * 主键
     */
    private Long ctlgIdStId;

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
     * 二级目录编码ID
     */
    private String ctlgIdNd;

    /**
     * 二级目录编码
     */
    private String ctlgCodeNd;

    /**
     * 二级目录名称
     */
    private String ctlgNameNd;

    /**
     * 治疗方式ID
     */
    private String treatId;

    /**
     * 治疗方式编码
     */
    private String treatCode;

    /**
     * 治疗方式名称
     */
    private String treatName;

    public void setCtlgIdStId(Long ctlgIdStId) {
        this.ctlgIdStId = ctlgIdStId;
    }

    public Long getCtlgIdStId() {
        return ctlgIdStId;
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

    public void setCtlgIdNd(String ctlgIdNd) {
        this.ctlgIdNd = ctlgIdNd;
    }

    public String getCtlgIdNd() {
        return ctlgIdNd;
    }

    public void setCtlgCodeNd(String ctlgCodeNd) {
        this.ctlgCodeNd = ctlgCodeNd;
    }

    public String getCtlgCodeNd() {
        return ctlgCodeNd;
    }

    public void setCtlgNameNd(String ctlgNameNd) {
        this.ctlgNameNd = ctlgNameNd;
    }

    public String getCtlgNameNd() {
        return ctlgNameNd;
    }

    public void setTreatId(String treatId) {
        this.treatId = treatId;
    }

    public String getTreatId() {
        return treatId;
    }

    public void setTreatCode(String treatCode) {
        this.treatCode = treatCode;
    }

    public String getTreatCode() {
        return treatCode;
    }

    public void setTreatName(String treatName) {
        this.treatName = treatName;
    }

    public String getTreatName() {
        return treatName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("ctlgIdStId", getCtlgIdStId())
                .append("serialNo", getSerialNo())
                .append("dataVersion", getDataVersion())
                .append("dataYear", getDataYear())
                .append("ctlgIdNd", getCtlgIdNd())
                .append("ctlgCodeNd", getCtlgCodeNd())
                .append("ctlgNameNd", getCtlgNameNd())
                .append("treatId", getTreatId())
                .append("treatCode", getTreatCode())
                .append("treatName", getTreatName())
                .append("statusCd", getStatusCd())
                .append("updateDate", getUpdateDate())
                .append("createDate", getCreateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

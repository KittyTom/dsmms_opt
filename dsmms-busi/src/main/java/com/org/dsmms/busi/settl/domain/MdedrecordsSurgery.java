package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页手术信息对象 mdedrecords_surgery
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsSurgery extends BaseEntity {
    /**
     * 数据行唯一记录
     */
    private Long mdedrecordsSurgeryId;

    /**
     * 手术性质
     */
    @Excel(name = "手术性质")
    private String jsonSsxz;

    /**
     * 手术入路
     */
    @Excel(name = "手术入路")
    private String jsonSsrl;

    /**
     * 手术部位
     */
    @Excel(name = "手术部位")
    private String jsonSsbw;

    /**
     * 手术术式
     */
    @Excel(name = "手术术式")
    private String jsonSsss;

    /**
     * 手术名称
     */
    @Excel(name = "手术名称")
    private String jsonSsmc;

    /**
     * 手术方位
     */
    @Excel(name = "手术方位")
    private String jsonSsfw;

    /**
     * 手术操作日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "手术操作日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date SSJCZRQ;

    /**
     * 手术顺序
     */
    @Excel(name = "手术顺序")
    private Long ssSx;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private String patientId;

    /**
     * 单次就诊唯一标识号(与b02_1强关联)
     */
    @Excel(name = "单次就诊唯一标识号(与b02_1强关联)")
    private String visitSn;

    /**
     * B04_1_2唯一数据标识YY_ID关联
     */
    @Excel(name = "B04_1_2唯一数据标识YY_ID关联")
    private String fkYyId;

    public void setMdedrecordsSurgeryId(Long mdedrecordsSurgeryId) {
        this.mdedrecordsSurgeryId = mdedrecordsSurgeryId;
    }

    public Long getMdedrecordsSurgeryId() {
        return mdedrecordsSurgeryId;
    }

    public void setJsonSsxz(String jsonSsxz) {
        this.jsonSsxz = jsonSsxz;
    }

    public String getJsonSsxz() {
        return jsonSsxz;
    }

    public void setJsonSsrl(String jsonSsrl) {
        this.jsonSsrl = jsonSsrl;
    }

    public String getJsonSsrl() {
        return jsonSsrl;
    }

    public void setJsonSsbw(String jsonSsbw) {
        this.jsonSsbw = jsonSsbw;
    }

    public String getJsonSsbw() {
        return jsonSsbw;
    }

    public void setJsonSsss(String jsonSsss) {
        this.jsonSsss = jsonSsss;
    }

    public String getJsonSsss() {
        return jsonSsss;
    }

    public void setJsonSsmc(String jsonSsmc) {
        this.jsonSsmc = jsonSsmc;
    }

    public String getJsonSsmc() {
        return jsonSsmc;
    }

    public void setJsonSsfw(String jsonSsfw) {
        this.jsonSsfw = jsonSsfw;
    }

    public String getJsonSsfw() {
        return jsonSsfw;
    }

    public void setSSJCZRQ(Date SSJCZRQ) {
        this.SSJCZRQ = SSJCZRQ;
    }

    public Date getSSJCZRQ() {
        return SSJCZRQ;
    }

    public void setSsSx(Long ssSx) {
        this.ssSx = ssSx;
    }

    public Long getSsSx() {
        return ssSx;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setVisitSn(String visitSn) {
        this.visitSn = visitSn;
    }

    public String getVisitSn() {
        return visitSn;
    }

    public void setFkYyId(String fkYyId) {
        this.fkYyId = fkYyId;
    }

    public String getFkYyId() {
        return fkYyId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsSurgeryId", getMdedrecordsSurgeryId())
                .append("jsonSsxz", getJsonSsxz())
                .append("jsonSsrl", getJsonSsrl())
                .append("jsonSsbw", getJsonSsbw())
                .append("jsonSsss", getJsonSsss())
                .append("jsonSsmc", getJsonSsmc())
                .append("jsonSsfw", getJsonSsfw())
                .append("SSJCZRQ", getSSJCZRQ())
                .append("ssSx", getSsSx())
                .append("statusCd", getStatusCd())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("fkYyId", getFkYyId())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

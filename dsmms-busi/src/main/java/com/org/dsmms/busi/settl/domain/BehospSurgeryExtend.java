package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 住院手术记录扩展信对象 behosp_surgery_extend
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BehospSurgeryExtend extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long behospSurgeryExtendId;

    /**
     * 手术开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "手术开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDatetime;

    /**
     * 手术结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "手术结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date finishDatetime;

    /**
     * 手术性质
     */
    @Excel(name = "手术性质")
    private String jsonSurgeryNameSsxz;

    /**
     * 手术入路
     */
    @Excel(name = "手术入路")
    private String jsonSurgeryNameSsrl;

    /**
     * 手术部位
     */
    @Excel(name = "手术部位")
    private String jsonSurgeryNameSsbw;

    /**
     * 手术术式
     */
    @Excel(name = "手术术式")
    private String jsonSurgeryNameSsss;

    /**
     * 手术名称
     */
    @Excel(name = "手术名称")
    private String jsonSurgeryNameSsmc;

    /**
     * 手术方位
     */
    @Excel(name = "手术方位")
    private String jsonSurgeryNameSsfw;

    /**
     * 记录状态
     */
    @Excel(name = "记录状态")
    private Integer statusCd;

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
     * B08_1唯一数据标识YY_ID关联
     */
    @Excel(name = "B08_1唯一数据标识YY_ID关联")
    private String fkYyId;


    public void setBehospSurgeryExtendId(Long behospSurgeryExtendId) {
        this.behospSurgeryExtendId = behospSurgeryExtendId;
    }

    public Long getBehospSurgeryExtendId() {
        return behospSurgeryExtendId;
    }

    public void setStartDatetime(Date startDatetime) {
        this.startDatetime = startDatetime;
    }

    public Date getStartDatetime() {
        return startDatetime;
    }

    public void setFinishDatetime(Date finishDatetime) {
        this.finishDatetime = finishDatetime;
    }

    public Date getFinishDatetime() {
        return finishDatetime;
    }

    public void setJsonSurgeryNameSsxz(String jsonSurgeryNameSsxz) {
        this.jsonSurgeryNameSsxz = jsonSurgeryNameSsxz;
    }

    public String getJsonSurgeryNameSsxz() {
        return jsonSurgeryNameSsxz;
    }

    public void setJsonSurgeryNameSsrl(String jsonSurgeryNameSsrl) {
        this.jsonSurgeryNameSsrl = jsonSurgeryNameSsrl;
    }

    public String getJsonSurgeryNameSsrl() {
        return jsonSurgeryNameSsrl;
    }

    public void setJsonSurgeryNameSsbw(String jsonSurgeryNameSsbw) {
        this.jsonSurgeryNameSsbw = jsonSurgeryNameSsbw;
    }

    public String getJsonSurgeryNameSsbw() {
        return jsonSurgeryNameSsbw;
    }

    public void setJsonSurgeryNameSsss(String jsonSurgeryNameSsss) {
        this.jsonSurgeryNameSsss = jsonSurgeryNameSsss;
    }

    public String getJsonSurgeryNameSsss() {
        return jsonSurgeryNameSsss;
    }

    public void setJsonSurgeryNameSsmc(String jsonSurgeryNameSsmc) {
        this.jsonSurgeryNameSsmc = jsonSurgeryNameSsmc;
    }

    public String getJsonSurgeryNameSsmc() {
        return jsonSurgeryNameSsmc;
    }

    public void setJsonSurgeryNameSsfw(String jsonSurgeryNameSsfw) {
        this.jsonSurgeryNameSsfw = jsonSurgeryNameSsfw;
    }

    public String getJsonSurgeryNameSsfw() {
        return jsonSurgeryNameSsfw;
    }

    public void setStatusCd(Integer statusCd) {
        this.statusCd = statusCd;
    }

    public Integer getStatusCd() {
        return statusCd;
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
                .append("behospSurgeryExtendId", getBehospSurgeryExtendId())
                .append("startDatetime", getStartDatetime())
                .append("finishDatetime", getFinishDatetime())
                .append("jsonSurgeryNameSsxz", getJsonSurgeryNameSsxz())
                .append("jsonSurgeryNameSsrl", getJsonSurgeryNameSsrl())
                .append("jsonSurgeryNameSsbw", getJsonSurgeryNameSsbw())
                .append("jsonSurgeryNameSsss", getJsonSurgeryNameSsss())
                .append("jsonSurgeryNameSsmc", getJsonSurgeryNameSsmc())
                .append("jsonSurgeryNameSsfw", getJsonSurgeryNameSsfw())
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

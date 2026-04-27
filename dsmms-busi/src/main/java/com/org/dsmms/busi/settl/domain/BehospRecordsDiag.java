package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 入院记录诊断对象 behosp_records_diag
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BehospRecordsDiag extends BaseEntity {

    /**
     * 数据行唯一记录
     */
    private Long behospRecordsDiagId;

    /**
     * 诊断类型
     */
    @Excel(name = "诊断类型")
    private String diagType;

    /**
     * 是否主要诊断
     */
    @Excel(name = "是否主要诊断")
    private String maindiagMark;

    /**
     * 诊断编码
     */
    @Excel(name = "诊断编码")
    private String diagCode;

    /**
     * 诊断名称
     */
    @Excel(name = "诊断名称")
    private String diagName;

    /**
     * 入院记录创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "入院记录创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDatetime;

    /**
     * 诊断名称
     */
    @Excel(name = "诊断名称")
    private String standardDiagName;

    /**
     * 诊断名称
     */
    @Excel(name = "诊断名称")
    private String jsonDiagName;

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
     * B05_1唯一数据标识YY_ID关联
     */
    @Excel(name = "B05_1唯一数据标识YY_ID关联")
    private String fkYyId;


    public void setBehospRecordsDiagId(Long behospRecordsDiagId) {
        this.behospRecordsDiagId = behospRecordsDiagId;
    }

    public Long getBehospRecordsDiagId() {
        return behospRecordsDiagId;
    }

    public void setDiagType(String diagType) {
        this.diagType = diagType;
    }

    public String getDiagType() {
        return diagType;
    }

    public void setMaindiagMark(String maindiagMark) {
        this.maindiagMark = maindiagMark;
    }

    public String getMaindiagMark() {
        return maindiagMark;
    }

    public void setDiagCode(String diagCode) {
        this.diagCode = diagCode;
    }

    public String getDiagCode() {
        return diagCode;
    }

    public void setDiagName(String diagName) {
        this.diagName = diagName;
    }

    public String getDiagName() {
        return diagName;
    }

    public void setRecordDatetime(Date recordDatetime) {
        this.recordDatetime = recordDatetime;
    }

    public Date getRecordDatetime() {
        return recordDatetime;
    }

    public void setStandardDiagName(String standardDiagName) {
        this.standardDiagName = standardDiagName;
    }

    public String getStandardDiagName() {
        return standardDiagName;
    }

    public void setJsonDiagName(String jsonDiagName) {
        this.jsonDiagName = jsonDiagName;
    }

    public String getJsonDiagName() {
        return jsonDiagName;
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
                .append("behospRecordsDiagId", getBehospRecordsDiagId())
                .append("diagType", getDiagType())
                .append("maindiagMark", getMaindiagMark())
                .append("diagCode", getDiagCode())
                .append("diagName", getDiagName())
                .append("statusCd", getStatusCd())
                .append("recordDatetime", getRecordDatetime())
                .append("standardDiagName", getStandardDiagName())
                .append("jsonDiagName", getJsonDiagName())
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

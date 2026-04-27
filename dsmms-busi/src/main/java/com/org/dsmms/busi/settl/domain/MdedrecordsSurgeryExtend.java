package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页对象 mdedrecords_surgery_extend
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsSurgeryExtend extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long mdedrecordsSurgeryExtendId;

    /**
     * 病案类别
     */
    @Excel(name = "病案类别")
    private String BALB;

    /**
     * 手术顺序
     */
    @Excel(name = "手术顺序")
    private Long ssSx;

    /**
     * 手术类型
     */
    @Excel(name = "手术类型")
    private String ssType;

    /**
     * 手术操作编码
     */
    @Excel(name = "手术操作编码")
    private String SSJCZBM;

    /**
     * 手术操作名称
     */
    @Excel(name = "手术操作名称")
    private String SSJCZMC;

    /**
     * 手术操作日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "手术操作日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date SSJCZRQ;

    /**
     * 手术操作级别
     */
    @Excel(name = "手术操作级别")
    private String SHJB;

    /**
     * 主要手术持续时间
     */
    @Excel(name = "主要手术持续时间")
    private String CXSJ;

    /**
     * 手术操作术者
     */
    @Excel(name = "手术操作术者")
    private String SZ;

    /**
     * 手术操作Ⅰ助
     */
    @Excel(name = "手术操作Ⅰ助")
    private String YZ;

    /**
     * 手术操作Ⅱ助
     */
    @Excel(name = "手术操作Ⅱ助")
    private String EZ;

    /**
     * 手术操作切口愈合等级
     */
    @Excel(name = "手术操作切口愈合等级")
    private String QKDJ;

    /**
     * 手术操作切口愈合类别
     */
    @Excel(name = "手术操作切口愈合类别")
    private String QKYLB;

    /**
     * 手术操作麻醉方式
     */
    @Excel(name = "手术操作麻醉方式")
    private String MZFS;

    /**
     * 手术麻醉分级
     */
    @Excel(name = "手术麻醉分级")
    private String MZFJ;

    /**
     * 手术操作麻醉医师
     */
    @Excel(name = "手术操作麻醉医师")
    private String MZYS;

    /**
     * 手术操作名称
     */
    @Excel(name = "手术操作名称")
    private String standardSsjczmc;

    /**
     * 手术操作级别
     */
    @Excel(name = "手术操作级别")
    private String standardShjb;

    /**
     * 手术操作切口愈合等级
     */
    @Excel(name = "手术操作切口愈合等级")
    private String standardQkdj;

    /**
     * 手术操作切口愈合类别
     */
    @Excel(name = "手术操作切口愈合类别")
    private String standardQkylb;

    /**
     * 手术操作麻醉方式
     */
    @Excel(name = "手术操作麻醉方式")
    private String standardMzfs;

    /**
     * 手术操作级别
     */
    @Excel(name = "手术操作级别")
    private String jsonShjb;

    /**
     * 手术操作切口愈合等级
     */
    @Excel(name = "手术操作切口愈合等级")
    private String jsonQkdj;

    /**
     * 手术操作切口愈合类别
     */
    @Excel(name = "手术操作切口愈合类别")
    private String jsonQkylb;

    /**
     * 手术操作麻醉方式
     */
    @Excel(name = "手术操作麻醉方式")
    private String jsonMzfs;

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
     * B04_1唯一数据标识YY_ID关联
     */
    @Excel(name = "B04_1唯一数据标识YY_ID关联")
    private String fkYyId;

    public void setMdedrecordsSurgeryExtendId(Long mdedrecordsSurgeryExtendId) {
        this.mdedrecordsSurgeryExtendId = mdedrecordsSurgeryExtendId;
    }

    public Long getMdedrecordsSurgeryExtendId() {
        return mdedrecordsSurgeryExtendId;
    }

    public void setBALB(String BALB) {
        this.BALB = BALB;
    }

    public String getBALB() {
        return BALB;
    }

    public void setSsSx(Long ssSx) {
        this.ssSx = ssSx;
    }

    public Long getSsSx() {
        return ssSx;
    }

    public void setSsType(String ssType) {
        this.ssType = ssType;
    }

    public String getSsType() {
        return ssType;
    }

    public void setSSJCZBM(String SSJCZBM) {
        this.SSJCZBM = SSJCZBM;
    }

    public String getSSJCZBM() {
        return SSJCZBM;
    }

    public void setSSJCZMC(String SSJCZMC) {
        this.SSJCZMC = SSJCZMC;
    }

    public String getSSJCZMC() {
        return SSJCZMC;
    }

    public void setSSJCZRQ(Date SSJCZRQ) {
        this.SSJCZRQ = SSJCZRQ;
    }

    public Date getSSJCZRQ() {
        return SSJCZRQ;
    }

    public void setSHJB(String SHJB) {
        this.SHJB = SHJB;
    }

    public String getSHJB() {
        return SHJB;
    }

    public void setCXSJ(String CXSJ) {
        this.CXSJ = CXSJ;
    }

    public String getCXSJ() {
        return CXSJ;
    }

    public void setSZ(String SZ) {
        this.SZ = SZ;
    }

    public String getSZ() {
        return SZ;
    }

    public void setYZ(String YZ) {
        this.YZ = YZ;
    }

    public String getYZ() {
        return YZ;
    }

    public void setEZ(String EZ) {
        this.EZ = EZ;
    }

    public String getEZ() {
        return EZ;
    }

    public void setQKDJ(String QKDJ) {
        this.QKDJ = QKDJ;
    }

    public String getQKDJ() {
        return QKDJ;
    }

    public void setQKYLB(String QKYLB) {
        this.QKYLB = QKYLB;
    }

    public String getQKYLB() {
        return QKYLB;
    }

    public void setMZFS(String MZFS) {
        this.MZFS = MZFS;
    }

    public String getMZFS() {
        return MZFS;
    }

    public void setMZFJ(String MZFJ) {
        this.MZFJ = MZFJ;
    }

    public String getMZFJ() {
        return MZFJ;
    }

    public void setMZYS(String MZYS) {
        this.MZYS = MZYS;
    }

    public String getMZYS() {
        return MZYS;
    }

    public void setStandardSsjczmc(String standardSsjczmc) {
        this.standardSsjczmc = standardSsjczmc;
    }

    public String getStandardSsjczmc() {
        return standardSsjczmc;
    }

    public void setStandardShjb(String standardShjb) {
        this.standardShjb = standardShjb;
    }

    public String getStandardShjb() {
        return standardShjb;
    }

    public void setStandardQkdj(String standardQkdj) {
        this.standardQkdj = standardQkdj;
    }

    public String getStandardQkdj() {
        return standardQkdj;
    }

    public void setStandardQkylb(String standardQkylb) {
        this.standardQkylb = standardQkylb;
    }

    public String getStandardQkylb() {
        return standardQkylb;
    }

    public void setStandardMzfs(String standardMzfs) {
        this.standardMzfs = standardMzfs;
    }

    public String getStandardMzfs() {
        return standardMzfs;
    }

    public void setJsonShjb(String jsonShjb) {
        this.jsonShjb = jsonShjb;
    }

    public String getJsonShjb() {
        return jsonShjb;
    }

    public void setJsonQkdj(String jsonQkdj) {
        this.jsonQkdj = jsonQkdj;
    }

    public String getJsonQkdj() {
        return jsonQkdj;
    }

    public void setJsonQkylb(String jsonQkylb) {
        this.jsonQkylb = jsonQkylb;
    }

    public String getJsonQkylb() {
        return jsonQkylb;
    }

    public void setJsonMzfs(String jsonMzfs) {
        this.jsonMzfs = jsonMzfs;
    }

    public String getJsonMzfs() {
        return jsonMzfs;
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
                .append("mdedrecordsSurgeryExtendId", getMdedrecordsSurgeryExtendId())
                .append("BALB", getBALB())
                .append("ssSx", getSsSx())
                .append("ssType", getSsType())
                .append("SSJCZBM", getSSJCZBM())
                .append("SSJCZMC", getSSJCZMC())
                .append("SSJCZRQ", getSSJCZRQ())
                .append("SHJB", getSHJB())
                .append("CXSJ", getCXSJ())
                .append("SZ", getSZ())
                .append("YZ", getYZ())
                .append("EZ", getEZ())
                .append("QKDJ", getQKDJ())
                .append("QKYLB", getQKYLB())
                .append("MZFS", getMZFS())
                .append("MZFJ", getMZFJ())
                .append("MZYS", getMZYS())
                .append("statusCd", getStatusCd())
                .append("standardSsjczmc", getStandardSsjczmc())
                .append("standardShjb", getStandardShjb())
                .append("standardQkdj", getStandardQkdj())
                .append("standardQkylb", getStandardQkylb())
                .append("standardMzfs", getStandardMzfs())
                .append("jsonShjb", getJsonShjb())
                .append("jsonQkdj", getJsonQkdj())
                .append("jsonQkylb", getJsonQkylb())
                .append("jsonMzfs", getJsonMzfs())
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

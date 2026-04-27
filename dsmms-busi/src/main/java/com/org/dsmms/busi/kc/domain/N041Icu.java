package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 出院（在院）患者重症对象 n041_icu
 *
 * @author Captain
 * @date 2023-12-03
 */
public class N041Icu extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long n041IcuId;

    /**
     * 就诊记录号
     */
    private String aaz217;

    /**
     * （重症监护室）病房类型
     */
    @Excel(name = "", readConverterExp = "重=症监护室")
    private String icuWordType;

    /**
     * （重症监护室）名称
     */
    @Excel(name = "", readConverterExp = "重=症监护室")
    private String icuName;

    /**
     * （重症监护室）进入时间
     */
    @Excel(name = "", readConverterExp = "重=症监护室")
    private Date icuJrsj;

    /**
     * （重症监护室）转出时间
     */
    @Excel(name = "", readConverterExp = "重=症监护室")
    private Date icuZcsj;

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 有效状态
     */
    private Long aae100;

    /**
     * $column.columnComment
     */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long nid;

    /**
     * 呼吸机使用天数
     */
    private String hxjsyTs;

    /**
     * 呼吸机使用小时
     */
    private String hxjsyXs;

    /**
     * 编码员
     */
    private String createStaff;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate;

    /**
     * 确认上传标记
     */
    private String isUpload;

    /**
     * 作废标记
     */
    private String isValid;

    /**
     * 作废操作人
     */
    private String operator;

    /**
     * 作废操作时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date operatingDate;

    /**
     * 外部标识字段
     */
    private String yyId;

    /**
     * 记录的修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateDate;

    /**
     * 记录的修改员工
     */
    private String updateStaff;

    public void setN041IcuId(Long n041IcuId) {
        this.n041IcuId = n041IcuId;
    }

    public Long getN041IcuId() {
        return n041IcuId;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setIcuWordType(String icuWordType) {
        this.icuWordType = icuWordType;
    }

    public String getIcuWordType() {
        return icuWordType;
    }

    public void setIcuName(String icuName) {
        this.icuName = icuName;
    }

    public String getIcuName() {
        return icuName;
    }

    public void setIcuJrsj(Date icuJrsj) {
        this.icuJrsj = icuJrsj;
    }

    public Date getIcuJrsj() {
        return icuJrsj;
    }

    public void setIcuZcsj(Date icuZcsj) {
        this.icuZcsj = icuZcsj;
    }

    public Date getIcuZcsj() {
        return icuZcsj;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setAae100(Long aae100) {
        this.aae100 = aae100;
    }

    public Long getAae100() {
        return aae100;
    }

    public void setNid(Long nid) {
        this.nid = nid;
    }

    public Long getNid() {
        return nid;
    }

    public void setHxjsyTs(String hxjsyTs) {
        this.hxjsyTs = hxjsyTs;
    }

    public String getHxjsyTs() {
        return hxjsyTs;
    }

    public void setHxjsyXs(String hxjsyXs) {
        this.hxjsyXs = hxjsyXs;
    }

    public String getHxjsyXs() {
        return hxjsyXs;
    }

    public void setCreateStaff(String createStaff) {
        this.createStaff = createStaff;
    }

    public String getCreateStaff() {
        return createStaff;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setIsUpload(String isUpload) {
        this.isUpload = isUpload;
    }

    public String getIsUpload() {
        return isUpload;
    }

    public void setIsValid(String isValid) {
        this.isValid = isValid;
    }

    public String getIsValid() {
        return isValid;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperatingDate(Date operatingDate) {
        this.operatingDate = operatingDate;
    }

    public Date getOperatingDate() {
        return operatingDate;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateStaff(String updateStaff) {
        this.updateStaff = updateStaff;
    }

    public String getUpdateStaff() {
        return updateStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("n041IcuId", getN041IcuId())
                .append("aaz217", getAaz217())
                .append("icuWordType", getIcuWordType())
                .append("icuName", getIcuName())
                .append("icuJrsj", getIcuJrsj())
                .append("icuZcsj", getIcuZcsj())
                .append("id", getId())
                .append("aae100", getAae100())
                .append("nid", getNid())
                .append("hxjsyTs", getHxjsyTs())
                .append("hxjsyXs", getHxjsyXs())
                .append("createBy", getCreateBy())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("isUpload", getIsUpload())
                .append("isValid", getIsValid())
                .append("operator", getOperator())
                .append("operatingDate", getOperatingDate())
                .append("yyId", getYyId())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 外部系统调用接口日志对象 inter_log
 *
 * @author Captain
 * @date 2023-09-26
 */
public class InterLog extends BaseEntity {

    /**
     * 记录主键
     */
    private Long interLogId;

    /**
     * 外部调用流水
     */
    private String extGroupNbr;

    /**
     * 组织机构名称
     */
    private String orgName;

    /**
     * 组织机构编码
     */
    private String orgCode;

    /**
     * 系统来源
     */
    private String sysSource;

    /**
     * 系统下订单来源
     */
    private String orderSource;

    /**
     * 调用时间
     */
    private Date acceptDate;

    /**
     * 方法编码
     */
    private String interMethodCode;

    /**
     * 方法名称
     */
    private String interMethod;

    /**
     * 请求URL
     */
    private String interUrl;

    /**
     * 主机地址
     */
    private String interIp;

    /**
     * 操作地点
     */
    private String interLocation;

    /**
     * 描述
     */
    private String interDescription;

    /**
     * 入参类型，1000json，2000xml
     */
    private String paramType;

    /**
     * 入参信息
     */
    private String paramContent;

    /**
     * 出参类型
     */
    private String resultType;

    /**
     * 出参信息
     */
    private String resultContent;

    /**
     * 记录状态。ATTR_NBR=SYS-0004
     */
    private String statusCd;

    /**
     * 记录创建的员工
     */
    private String createStaff;

    /**
     * 记录创建的时间
     */
    private Date createDate;

    public void setInterLogId(Long interLogId) {
        this.interLogId = interLogId;
    }

    public Long getInterLogId() {
        return interLogId;
    }

    public void setExtGroupNbr(String extGroupNbr) {
        this.extGroupNbr = extGroupNbr;
    }

    public String getExtGroupNbr() {
        return extGroupNbr;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public String getOrgName() {
        return orgName;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public String getOrgCode() {
        return orgCode;
    }

    public void setSysSource(String sysSource) {
        this.sysSource = sysSource;
    }

    public String getSysSource() {
        return sysSource;
    }

    public void setOrderSource(String orderSource) {
        this.orderSource = orderSource;
    }

    public String getOrderSource() {
        return orderSource;
    }

    public void setAcceptDate(Date acceptDate) {
        this.acceptDate = acceptDate;
    }

    public Date getAcceptDate() {
        return acceptDate;
    }

    public void setInterMethodCode(String interMethodCode) {
        this.interMethodCode = interMethodCode;
    }

    public String getInterMethodCode() {
        return interMethodCode;
    }

    public void setInterMethod(String interMethod) {
        this.interMethod = interMethod;
    }

    public String getInterMethod() {
        return interMethod;
    }

    public void setInterUrl(String interUrl) {
        this.interUrl = interUrl;
    }

    public String getInterUrl() {
        return interUrl;
    }

    public void setInterIp(String interIp) {
        this.interIp = interIp;
    }

    public String getInterIp() {
        return interIp;
    }

    public void setInterLocation(String interLocation) {
        this.interLocation = interLocation;
    }

    public String getInterLocation() {
        return interLocation;
    }

    public void setInterDescription(String interDescription) {
        this.interDescription = interDescription;
    }

    public String getInterDescription() {
        return interDescription;
    }

    public void setParamType(String paramType) {
        this.paramType = paramType;
    }

    public String getParamType() {
        return paramType;
    }

    public void setParamContent(String paramContent) {
        this.paramContent = paramContent;
    }

    public String getParamContent() {
        return paramContent;
    }

    public void setResultType(String resultType) {
        this.resultType = resultType;
    }

    public String getResultType() {
        return resultType;
    }

    public void setResultContent(String resultContent) {
        this.resultContent = resultContent;
    }

    public String getResultContent() {
        return resultContent;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("interLogId", getInterLogId())
                .append("extGroupNbr", getExtGroupNbr())
                .append("orgName", getOrgName())
                .append("orgCode", getOrgCode())
                .append("sysSource", getSysSource())
                .append("orderSource", getOrderSource())
                .append("acceptDate", getAcceptDate())
                .append("interMethodCode", getInterMethodCode())
                .append("interMethod", getInterMethod())
                .append("interUrl", getInterUrl())
                .append("interIp", getInterIp())
                .append("interLocation", getInterLocation())
                .append("interDescription", getInterDescription())
                .append("paramType", getParamType())
                .append("paramContent", getParamContent())
                .append("resultType", getResultType())
                .append("resultContent", getResultContent())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .toString();
    }
}

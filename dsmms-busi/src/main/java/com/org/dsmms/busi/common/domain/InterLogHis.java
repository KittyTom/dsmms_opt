package com.org.dsmms.busi.common.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 外部系统调用接口日志历史对象 inter_log_his
 *
 * @author Captain
 * @date 2023-09-26
 */
public class InterLogHis extends InterLog {

    /**
     * 记录主键
     */
    private Long interLogHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setInterLogHisId(Long interLogHisId) {
        this.interLogHisId = interLogHisId;
    }

    public Long getInterLogHisId() {
        return interLogHisId;
    }

    public void setDumpDate(Date dumpDate) {
        this.dumpDate = dumpDate;
    }

    public Date getDumpDate() {
        return dumpDate;
    }

    public void setDumpStaff(String dumpStaff) {
        this.dumpStaff = dumpStaff;
    }

    public String getDumpStaff() {
        return dumpStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("interLogHisId", getInterLogHisId())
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
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

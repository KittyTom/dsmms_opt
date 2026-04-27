package com.org.dsmms.busi.common.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 异步调度执行业务数据历史对象 sys_job_busi_his
 *
 * @author Captain
 * @date 2023-03-02
 */
public class SysJobBusiHis extends SysJobBusi {
    /**
     * 主键
     */
    private Long sysJobBusiHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setSysJobBusiHisId(Long sysJobBusiHisId) {
        this.sysJobBusiHisId = sysJobBusiHisId;
    }

    public Long getSysJobBusiHisId() {
        return sysJobBusiHisId;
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
                .append("sysJobBusiHisId", getSysJobBusiHisId()).append("sysJobBusiId", getSysJobBusiId())
                .append("busiName", getBusiName()).append("busiType", getBusiType())
                .append("busiCode", getBusiCode()).append("busiStatus", getBusiStatus())
                .append("statusReason", getStatusReason()).append("dataKey", getDataKey())
                .append("dataType", getDataType()).append("statusCd", getStatusCd())
                .append("statusDate", getStatusDate()).append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate()).append("updateStaff", getUpdateStaff())
                .append("updateDate", getUpdateDate()).append("remark", getRemark())
                .append("dumpDate", getDumpDate()).append("dumpStaff", getDumpStaff()).toString();
    }
}

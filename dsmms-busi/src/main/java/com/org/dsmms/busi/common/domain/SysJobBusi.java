package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 异步调度执行业务数据对象 sys_job_busi
 *
 * @author Captain
 * @date 2023-03-02
 */
public class SysJobBusi extends BaseEntity {

    /**
     * 主键
     */
    private Long sysJobBusiId;

    /**
     * 业务名称
     */
    private String busiName;

    /**
     * 业务类型
     */
    private String busiType;

    /**
     * 业务类型
     */
    private String busiCode;

    /**
     * 状态 0 等待执行，1执行中，2执行成功，3执行失败，4作废。
     */
    private String busiStatus;

    /**
     * 执行结果说明、失败原因
     */
    private String statusReason;

    /**
     * 业务数据入参值
     */
    private String dataKey;

    /**
     * 扩展数据类型
     */
    private String dataType;

    public void setSysJobBusiId(Long sysJobBusiId) {
        this.sysJobBusiId = sysJobBusiId;
    }

    public Long getSysJobBusiId() {
        return sysJobBusiId;
    }

    public void setBusiName(String busiName) {
        this.busiName = busiName;
    }

    public String getBusiName() {
        return busiName;
    }

    public void setBusiType(String busiType) {
        this.busiType = busiType;
    }

    public String getBusiType() {
        return busiType;
    }

    public void setBusiCode(String busiCode) {
        this.busiCode = busiCode;
    }

    public String getBusiCode() {
        return busiCode;
    }

    public void setBusiStatus(String busiStatus) {
        this.busiStatus = busiStatus;
    }

    public String getBusiStatus() {
        return busiStatus;
    }

    public void setStatusReason(String statusReason) {
        this.statusReason = statusReason;
    }

    public String getStatusReason() {
        return statusReason;
    }

    public void setDataKey(String dataKey) {
        this.dataKey = dataKey;
    }

    public String getDataKey() {
        return dataKey;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType;
    }

    public String getDataType() {
        return dataType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("sysJobBusiId", getSysJobBusiId()).append("busiName", getBusiName())
                .append("busiType", getBusiType()).append("busiCode", getBusiCode())
                .append("busiStatus", getBusiStatus()).append("statusReason", getStatusReason())
                .append("dataKey", getDataKey()).append("dataType", getDataType())
                .append("statusCd", getStatusCd()).append("statusDate", getStatusDate())
                .append("createStaff", getCreateStaff()).append("createDate", getCreateDate())
                .append("updateStaff", getUpdateStaff()).append("updateDate", getUpdateDate())
                .append("remark", getRemark()).toString();
    }
}

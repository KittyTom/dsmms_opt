package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 外部系统调用接口日志入参出参历史对象 inter_log_data_his
 *
 * @author Captain
 * @date 2023-09-19
 */
public class InterLogDataHis extends BaseEntity {

    /**
     * 记录主键
     */
    private Long interLogHisId;

    /**
     * 记录正表主键
     */
    private Long interLogId;

    /**
     * 入参信息
     */
    private String paramContent;

    /**
     * 出参信息
     */
    private String resultContent;

    public void setInterLogHisId(Long interLogHisId) {
        this.interLogHisId = interLogHisId;
    }

    public Long getInterLogHisId() {
        return interLogHisId;
    }

    public void setInterLogId(Long interLogId) {
        this.interLogId = interLogId;
    }

    public Long getInterLogId() {
        return interLogId;
    }

    public void setParamContent(String paramContent) {
        this.paramContent = paramContent;
    }

    public String getParamContent() {
        return paramContent;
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
                .append("interLogHisId", getInterLogHisId())
                .append("interLogId", getInterLogId())
                .append("paramContent", getParamContent())
                .append("resultContent", getResultContent())
                .toString();
    }
}

package com.org.dsmms.busi.trans.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 导入数据预处理扩展历史对象 trans_data_source_extend_his
 *
 * @author Captain
 * @date 2023-01-01
 */
public class TransDataSourceExtendHis extends TransDataSourceExtend {

    /**
     * 记录主键
     */
    private Long transDataSourceExtendHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;


    public void setTransDataSourceExtendHisId(Long transDataSourceExtendHisId) {
        this.transDataSourceExtendHisId = transDataSourceExtendHisId;
    }

    public Long getTransDataSourceExtendHisId() {
        return transDataSourceExtendHisId;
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
                .append("transDataSourceExtendHisId" , getTransDataSourceExtendHisId())
                .append("transDataSourceExtendId" , getTransDataSourceExtendId())
                .append("transTaskId" , getTransTaskId())
                .append("fileRowId" , getFileRowId())
                .append("dataKeyId" , getDataKeyId())
                .append("dataType" , getDataType())
                .append("COL1" , getCOL1())
                .append("COL2" , getCOL2())
                .append("COL3" , getCOL3())
                .append("COL4" , getCOL4())
                .append("COL5" , getCOL5())
                .append("COL6" , getCOL6())
                .append("COL7" , getCOL7())
                .append("COL8" , getCOL8())
                .append("COL9" , getCOL9())
                .append("COL10" , getCOL10())
                .append("COL11" , getCOL11())
                .append("COL12" , getCOL12())
                .append("COL13" , getCOL13())
                .append("COL14" , getCOL14())
                .append("COL15" , getCOL15())
                .append("COL16" , getCOL16())
                .append("COL17" , getCOL17())
                .append("COL18" , getCOL18())
                .append("COL19" , getCOL19())
                .append("COL20" , getCOL20())
                .append("statusCd" , getStatusCd())
                .append("statusDate" , getStatusDate())
                .append("createStaff" , getCreateStaff())
                .append("createDate" , getCreateDate())
                .append("updateStaff" , getUpdateStaff())
                .append("updateDate" , getUpdateDate())
                .append("dataRemark" , getDataRemark())
                .append("dumpDate" , getDumpDate())
                .append("dumpStaff" , getDumpStaff())
                .toString();
    }
}

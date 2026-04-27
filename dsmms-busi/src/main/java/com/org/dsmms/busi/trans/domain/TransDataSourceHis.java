package com.org.dsmms.busi.trans.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 导入数据预处理主历史对象 trans_data_source_his
 *
 * @author Captain
 * @date 2023-01-01
 */
public class TransDataSourceHis extends TransDataSource {
    /**
     * 记录主键
     */
    private Long transDataSourceHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setTransDataSourceHisId(Long transDataSourceHisId) {
        this.transDataSourceHisId = transDataSourceHisId;
    }

    public Long getTransDataSourceHisId() {
        return transDataSourceHisId;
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
                .append("transDataSourceHisId" , getTransDataSourceHisId())
                .append("transDataSourceId" , getTransDataSourceId())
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
                .append("COL21" , getCOL21())
                .append("COL22" , getCOL22())
                .append("COL23" , getCOL23())
                .append("COL24" , getCOL24())
                .append("COL25" , getCOL25())
                .append("COL26" , getCOL26())
                .append("COL27" , getCOL27())
                .append("COL28" , getCOL28())
                .append("COL29" , getCOL29())
                .append("COL30" , getCOL30())
                .append("COL31" , getCOL31())
                .append("COL32" , getCOL32())
                .append("COL33" , getCOL33())
                .append("COL34" , getCOL34())
                .append("COL35" , getCOL35())
                .append("COL36" , getCOL36())
                .append("COL37" , getCOL37())
                .append("COL38" , getCOL38())
                .append("COL39" , getCOL39())
                .append("COL40" , getCOL40())
                .append("COL41" , getCOL41())
                .append("COL42" , getCOL42())
                .append("COL43" , getCOL43())
                .append("COL44" , getCOL44())
                .append("COL45" , getCOL45())
                .append("COL46" , getCOL46())
                .append("COL47" , getCOL47())
                .append("COL48" , getCOL48())
                .append("COL49" , getCOL49())
                .append("COL50" , getCOL50())
                .append("COL51" , getCOL51())
                .append("COL52" , getCOL52())
                .append("COL53" , getCOL53())
                .append("COL54" , getCOL54())
                .append("COL55" , getCOL55())
                .append("COL56" , getCOL56())
                .append("COL57" , getCOL57())
                .append("COL58" , getCOL58())
                .append("COL59" , getCOL59())
                .append("COL60" , getCOL60())
                .append("COL61" , getCOL61())
                .append("COL62" , getCOL62())
                .append("COL63" , getCOL63())
                .append("COL64" , getCOL64())
                .append("COL65" , getCOL65())
                .append("COL66" , getCOL66())
                .append("COL67" , getCOL67())
                .append("COL68" , getCOL68())
                .append("COL69" , getCOL69())
                .append("COL70" , getCOL70())
                .append("COL71" , getCOL71())
                .append("COL72" , getCOL72())
                .append("COL73" , getCOL73())
                .append("COL74" , getCOL74())
                .append("COL75" , getCOL75())
                .append("COL76" , getCOL76())
                .append("COL77" , getCOL77())
                .append("COL78" , getCOL78())
                .append("COL79" , getCOL79())
                .append("COL80" , getCOL80())
                .append("COL81" , getCOL81())
                .append("COL82" , getCOL82())
                .append("COL83" , getCOL83())
                .append("COL84" , getCOL84())
                .append("COL85" , getCOL85())
                .append("COL86" , getCOL86())
                .append("COL87" , getCOL87())
                .append("COL88" , getCOL88())
                .append("COL89" , getCOL89())
                .append("COL90" , getCOL90())
                .append("COL91" , getCOL91())
                .append("COL92" , getCOL92())
                .append("COL93" , getCOL93())
                .append("COL94" , getCOL94())
                .append("COL95" , getCOL95())
                .append("COL96" , getCOL96())
                .append("COL97" , getCOL97())
                .append("COL98" , getCOL98())
                .append("COL99" , getCOL99())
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

package com.org.dsmms.busi.settl.domain;

import java.util.Date;

/**
 * 病案首页基本信息对象 mdedrecords_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsInfoHis extends MdedrecordsInfo {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long mdedrecordsInfoHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public Long getMdedrecordsInfoHisId() {
        return mdedrecordsInfoHisId;
    }

    public void setMdedrecordsInfoHisId(Long mdedrecordsInfoHisId) {
        this.mdedrecordsInfoHisId = mdedrecordsInfoHisId;
    }

    public Date getDumpDate() {
        return dumpDate;
    }

    public void setDumpDate(Date dumpDate) {
        this.dumpDate = dumpDate;
    }

    public String getDumpStaff() {
        return dumpStaff;
    }

    public void setDumpStaff(String dumpStaff) {
        this.dumpStaff = dumpStaff;
    }
}

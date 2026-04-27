package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 参保人员住院重症信息对象 misl_icu
 *
 * @author Captain
 * @date 2022-11-08
 */
public class MislIcu extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long mislIcuId;

    /**
     * 记录就诊记录号，住院流水号，唯一
     */
    @Excel(name = "记录就诊记录号，住院流水号，唯一")
    private String aaz217;

    /**
     * 记录病房类型
     */
    @Excel(name = "记录病房类型")
    private String bflx;

    /**
     * 记录重症监护进入时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录重症监护进入时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date icuJrsj;

    /**
     * 记录重症监控退出时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录重症监控退出时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date icuZcsj;

    /**
     * 记录重症监护室时间合计(小时+分钟)
     */
    @Excel(name = "记录重症监护室时间合计(小时+分钟)")
    private Long icuHjxs;

    /**
     * 记录顺序号
     */
    @Excel(name = "记录顺序号")
    private Long icuNo;

    /**
     * 记录结算清单中的主键
     */
    @Excel(name = "记录结算清单中的主键")
    private Long mislId;

    /**
     * 记录有效状态,系统内自用接口可以没有
     */
    @Excel(name = "记录有效状态,系统内自用接口可以没有")
    private Long aae100;

    public void setMislIcuId(Long mislIcuId) {
        this.mislIcuId = mislIcuId;
    }

    public Long getMislIcuId() {
        return mislIcuId;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setBflx(String bflx) {
        this.bflx = bflx;
    }

    public String getBflx() {
        return bflx;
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

    public void setIcuHjxs(Long icuHjxs) {
        this.icuHjxs = icuHjxs;
    }

    public Long getIcuHjxs() {
        return icuHjxs;
    }

    public void setIcuNo(Long icuNo) {
        this.icuNo = icuNo;
    }

    public Long getIcuNo() {
        return icuNo;
    }

    public void setMislId(Long mislId) {
        this.mislId = mislId;
    }

    public Long getMislId() {
        return mislId;
    }

    public void setAae100(Long aae100) {
        this.aae100 = aae100;
    }

    public Long getAae100() {
        return aae100;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mislIcuId", getMislIcuId())
                .append("aaz217", getAaz217())
                .append("bflx", getBflx())
                .append("icuJrsj", getIcuJrsj())
                .append("icuZcsj", getIcuZcsj())
                .append("icuHjxs", getIcuHjxs())
                .append("icuNo", getIcuNo())
                .append("mislId", getMislId())
                .append("aae100", getAae100())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}

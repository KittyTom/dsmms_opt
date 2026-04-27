package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 参保人员住院转科信息对象 misl_zkkb
 *
 * @author Captain
 * @date 2022-11-08
 */
public class MislZkkb extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mislZkkbId;

    /**
     * 记录结算清单中的主键
     */
    @Excel(name = "记录结算清单中的主键")
    private Long mislId;

    /**
     * 记录转科科别名称
     */
    @Excel(name = "记录转科科别名称")
    private String zkkbName;

    /**
     * 记录转科科别编码
     */
    @Excel(name = "记录转科科别编码")
    private String zkkbCode;

    /**
     * 记录转入时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录转入时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date intoDate;

    /**
     * 记录转出时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录转出时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date outDate;

    /**
     * 记录有效状态,系统内自用接口可以没有
     */
    @Excel(name = "记录有效状态,系统内自用接口可以没有")
    private Long aae100;

    public void setMislZkkbId(Long mislZkkbId) {
        this.mislZkkbId = mislZkkbId;
    }

    public Long getMislZkkbId() {
        return mislZkkbId;
    }

    public void setMislId(Long mislId) {
        this.mislId = mislId;
    }

    public Long getMislId() {
        return mislId;
    }

    public void setZkkbName(String zkkbName) {
        this.zkkbName = zkkbName;
    }

    public String getZkkbName() {
        return zkkbName;
    }

    public void setZkkbCode(String zkkbCode) {
        this.zkkbCode = zkkbCode;
    }

    public String getZkkbCode() {
        return zkkbCode;
    }

    public void setIntoDate(Date intoDate) {
        this.intoDate = intoDate;
    }

    public Date getIntoDate() {
        return intoDate;
    }

    public void setOutDate(Date outDate) {
        this.outDate = outDate;
    }

    public Date getOutDate() {
        return outDate;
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
                .append("mislZkkbId", getMislZkkbId())
                .append("mislId", getMislId())
                .append("zkkbName", getZkkbName())
                .append("zkkbCode", getZkkbCode())
                .append("intoDate", getIntoDate())
                .append("outDate", getOutDate())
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

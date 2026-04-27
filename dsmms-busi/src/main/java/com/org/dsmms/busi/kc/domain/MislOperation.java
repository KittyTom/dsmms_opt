package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 参保人员住院操作信息对象 misl_operation
 *
 * @author Captain
 * @date 2022-11-08
 */
public class MislOperation extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mislOperationId;

    /**
     * 记录就诊记录号，住院流水号，唯一
     */
    @Excel(name = "记录就诊记录号，住院流水号，唯一")
    private String aaz217;

    /**
     * 记录手术及操编码
     */
    @Excel(name = "记录手术及操编码")
    private String operationCode;

    /**
     * 记录手术及操作名称
     */
    @Excel(name = "记录手术及操作名称")
    private String operationName;

    /**
     * 记录顺序号
     */
    @Excel(name = "记录顺序号")
    private Long operationNo;

    /**
     * 记录手术及操作日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录手术及操作日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationDate;

    /**
     * 记录麻醉方式编码
     */
    @Excel(name = "记录麻醉方式编码")
    private String narcosisKindCode;

    /**
     * 记录术者医师代码
     */
    @Excel(name = "记录术者医师代码")
    private String operationDocCode;

    /**
     * 记录术者医师名称
     */
    @Excel(name = "记录术者医师名称")
    private String operationDocName;

    /**
     * 记录麻醉医师代码
     */
    @Excel(name = "记录麻醉医师代码")
    private String narcosisDocCode;

    /**
     * 记录麻醉医师姓名
     */
    @Excel(name = "记录麻醉医师姓名")
    private String narcosisDocName;

    /**
     * 记录结算清单中的主键
     */
    @Excel(name = "记录结算清单中的主键")
    private Long mislId;

    /**
     * 记录手术类型
     */
    @Excel(name = "记录手术类型")
    private Long operationKind;

    /**
     * 记录麻醉开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录麻醉开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date narcosisStartTime;

    /**
     * 记录麻醉结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录麻醉结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date narcosisEndTime;

    /**
     * 记录手术开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录手术开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationStartTime;

    /**
     * 记录手术结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "记录手术结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date operationEndTime;

    /**
     * 记录有效状态,系统内自用接口可以没有
     */
    @Excel(name = "记录有效状态,系统内自用接口可以没有")
    private Long aae100;

    public void setMislOperationId(Long mislOperationId) {
        this.mislOperationId = mislOperationId;
    }

    public Long getMislOperationId() {
        return mislOperationId;
    }

    public void setAaz217(String aaz217) {
        this.aaz217 = aaz217;
    }

    public String getAaz217() {
        return aaz217;
    }

    public void setOperationCode(String operationCode) {
        this.operationCode = operationCode;
    }

    public String getOperationCode() {
        return operationCode;
    }

    public void setOperationName(String operationName) {
        this.operationName = operationName;
    }

    public String getOperationName() {
        return operationName;
    }

    public void setOperationNo(Long operationNo) {
        this.operationNo = operationNo;
    }

    public Long getOperationNo() {
        return operationNo;
    }

    public void setOperationDate(Date operationDate) {
        this.operationDate = operationDate;
    }

    public Date getOperationDate() {
        return operationDate;
    }

    public void setNarcosisKindCode(String narcosisKindCode) {
        this.narcosisKindCode = narcosisKindCode;
    }

    public String getNarcosisKindCode() {
        return narcosisKindCode;
    }

    public void setOperationDocCode(String operationDocCode) {
        this.operationDocCode = operationDocCode;
    }

    public String getOperationDocCode() {
        return operationDocCode;
    }

    public void setOperationDocName(String operationDocName) {
        this.operationDocName = operationDocName;
    }

    public String getOperationDocName() {
        return operationDocName;
    }

    public void setNarcosisDocCode(String narcosisDocCode) {
        this.narcosisDocCode = narcosisDocCode;
    }

    public String getNarcosisDocCode() {
        return narcosisDocCode;
    }

    public void setNarcosisDocName(String narcosisDocName) {
        this.narcosisDocName = narcosisDocName;
    }

    public String getNarcosisDocName() {
        return narcosisDocName;
    }

    public void setMislId(Long mislId) {
        this.mislId = mislId;
    }

    public Long getMislId() {
        return mislId;
    }

    public void setOperationKind(Long operationKind) {
        this.operationKind = operationKind;
    }

    public Long getOperationKind() {
        return operationKind;
    }

    public void setNarcosisStartTime(Date narcosisStartTime) {
        this.narcosisStartTime = narcosisStartTime;
    }

    public Date getNarcosisStartTime() {
        return narcosisStartTime;
    }

    public void setNarcosisEndTime(Date narcosisEndTime) {
        this.narcosisEndTime = narcosisEndTime;
    }

    public Date getNarcosisEndTime() {
        return narcosisEndTime;
    }

    public void setOperationStartTime(Date operationStartTime) {
        this.operationStartTime = operationStartTime;
    }

    public Date getOperationStartTime() {
        return operationStartTime;
    }

    public void setOperationEndTime(Date operationEndTime) {
        this.operationEndTime = operationEndTime;
    }

    public Date getOperationEndTime() {
        return operationEndTime;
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
                .append("mislOperationId", getMislOperationId())
                .append("aaz217", getAaz217())
                .append("operationCode", getOperationCode())
                .append("operationName", getOperationName())
                .append("operationNo", getOperationNo())
                .append("operationDate", getOperationDate())
                .append("narcosisKindCode", getNarcosisKindCode())
                .append("operationDocCode", getOperationDocCode())
                .append("operationDocName", getOperationDocName())
                .append("narcosisDocCode", getNarcosisDocCode())
                .append("narcosisDocName", getNarcosisDocName())
                .append("mislId", getMislId())
                .append("operationKind", getOperationKind())
                .append("narcosisStartTime", getNarcosisStartTime())
                .append("narcosisEndTime", getNarcosisEndTime())
                .append("operationStartTime", getOperationStartTime())
                .append("operationEndTime", getOperationEndTime())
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

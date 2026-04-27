package com.org.dsmms.busi.kc.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 出院（在院）患者手术对象 n041_operation
 *
 * @author Captain
 * @date 2023-12-03
 */
public class N041Operation extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long n041OperationId;

    /**
     * 就诊记录号
     */
    private String aaz217;

    /**
     * 手术及操作编码
     */
    private String operationCode;

    /**
     * 手术及操作名称
     */
    private String operationName;

    /**
     * 顺序号
     */
    private Long operationNo;

    /**
     * 手术及操作日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date operationDate;

    /**
     * 麻醉方式编码
     */
    private String narcosisKindCode;

    /**
     * 术者医师代码
     */
    private String operationDocCode;

    /**
     * 麻醉医师代码
     */
    private String narcosisDocCode;

    /**
     * 麻醉医师姓名
     */
    private String narcosisDocName;

    /**
     * $column.columnComment
     */
    private Long id;

    /**
     * 术者医师名称
     */
    private String operationDocName;

    /**
     * 有效状态
     */
    private Long aae100;

    /**
     * $column.columnComment
     */
    @Excel(name = "${comment}", readConverterExp = "$column.readConverterExp()")
    private Long nid;

    /**
     * I助
     */
    private String docAssistantOne;

    /**
     * II助
     */
    private String docAssistantTwo;

    /**
     * 切口等级
     */
    private String incisionGrade;

    /**
     * 切口愈合类别
     */
    private String incisionHealType;

    /**
     * 手术级别
     */
    private String operationLevel;

    /**
     * 麻醉开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date narcosisStartTime;

    /**
     * 麻醉结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date narcosisEndTime;

    /**
     * 手术开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date operationStartTime;
    /**
     * 手术结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date operationEndTime;
    /**
     * 编码员
     */
    private String createStaff;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date createDate;

    /**
     * 确认上传标记
     */
    private String isUpload;

    /**
     * 作废标记
     */
    private String isValid;

    /**
     * 作废操作人
     */
    private String operator;

    /**
     * 作废操作时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date operatingDate;

    /**
     * 外部标识字段
     */
    private String yyId;

    /**
     * 记录的修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date updateDate;

    /**
     * 记录的修改员工
     */
    private String updateStaff;

    public void setN041OperationId(Long n041OperationId) {
        this.n041OperationId = n041OperationId;
    }

    public Long getN041OperationId() {
        return n041OperationId;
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

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setOperationDocName(String operationDocName) {
        this.operationDocName = operationDocName;
    }

    public String getOperationDocName() {
        return operationDocName;
    }

    public void setAae100(Long aae100) {
        this.aae100 = aae100;
    }

    public Long getAae100() {
        return aae100;
    }

    public void setNid(Long nid) {
        this.nid = nid;
    }

    public Long getNid() {
        return nid;
    }

    public Date getOperationEndTime() {
        return operationEndTime;
    }

    public void setOperationEndTime(Date operationEndTime) {
        this.operationEndTime = operationEndTime;
    }

    public void setDocAssistantOne(String docAssistantOne) {
        this.docAssistantOne = docAssistantOne;
    }

    public String getDocAssistantOne() {
        return docAssistantOne;
    }

    public void setDocAssistantTwo(String docAssistantTwo) {
        this.docAssistantTwo = docAssistantTwo;
    }

    public String getDocAssistantTwo() {
        return docAssistantTwo;
    }

    public void setIncisionGrade(String incisionGrade) {
        this.incisionGrade = incisionGrade;
    }

    public String getIncisionGrade() {
        return incisionGrade;
    }

    public void setIncisionHealType(String incisionHealType) {
        this.incisionHealType = incisionHealType;
    }

    public String getIncisionHealType() {
        return incisionHealType;
    }

    public void setOperationLevel(String operationLevel) {
        this.operationLevel = operationLevel;
    }

    public String getOperationLevel() {
        return operationLevel;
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

    public void setCreateStaff(String createStaff) {
        this.createStaff = createStaff;
    }

    public String getCreateStaff() {
        return createStaff;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setIsUpload(String isUpload) {
        this.isUpload = isUpload;
    }

    public String getIsUpload() {
        return isUpload;
    }

    public void setIsValid(String isValid) {
        this.isValid = isValid;
    }

    public String getIsValid() {
        return isValid;
    }

    public void setOperator(String operator) {
        this.operator = operator;
    }

    public String getOperator() {
        return operator;
    }

    public void setOperatingDate(Date operatingDate) {
        this.operatingDate = operatingDate;
    }

    public Date getOperatingDate() {
        return operatingDate;
    }

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateStaff(String updateStaff) {
        this.updateStaff = updateStaff;
    }

    public String getUpdateStaff() {
        return updateStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("n041OperationId", getN041OperationId())
                .append("aaz217", getAaz217())
                .append("operationCode", getOperationCode())
                .append("operationName", getOperationName())
                .append("operationNo", getOperationNo())
                .append("operationDate", getOperationDate())
                .append("narcosisKindCode", getNarcosisKindCode())
                .append("operationDocCode", getOperationDocCode())
                .append("narcosisDocCode", getNarcosisDocCode())
                .append("narcosisDocName", getNarcosisDocName())
                .append("id", getId())
                .append("operationDocName", getOperationDocName())
                .append("aae100", getAae100())
                .append("nid", getNid())
                .append("docAssistantOne", getDocAssistantOne())
                .append("docAssistantTwo", getDocAssistantTwo())
                .append("incisionGrade", getIncisionGrade())
                .append("incisionHealType", getIncisionHealType())
                .append("operationLevel", getOperationLevel())
                .append("narcosisStartTime", getNarcosisStartTime())
                .append("narcosisEndTime", getNarcosisEndTime())
                .append("operationStartTime", getOperationStartTime())
                .append("createBy", getCreateBy())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("isUpload", getIsUpload())
                .append("isValid", getIsValid())
                .append("operator", getOperator())
                .append("operatingDate", getOperatingDate())
                .append("yyId", getYyId())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

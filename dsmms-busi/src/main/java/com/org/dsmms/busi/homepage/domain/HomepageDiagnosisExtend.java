package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页诊断信息扩展对象 homepage_diagnosis_extend
 *
 * @author Captain
 * @date 2023-01-05
 */
@ApiModel("病案首页诊断信息扩展对象")
public class HomepageDiagnosisExtend extends BaseEntity {

    /**
     * 记录主键
     */
    private Long homepageDiagnosisExtendId;

    /**
     * 病案首页基本信息表主键
     */
    @ApiModelProperty("病案首页基本信息表主键")
    private String admissionNo;

    /**
     * 排序序号
     */
    @ApiModelProperty("排序序号")
    private Long diagnosisSort;

    /**
     * 其它诊断名称
     */
    @ApiModelProperty("其它诊断名称")
    private String diagnosisName;

    /**
     * 其它诊断编码
     */
    @ApiModelProperty("其它诊断编码")
    private String diagnosisCode;

    /**
     * 诊断类型
     */
    @ApiModelProperty("诊断类型")
    private String diagnosisType;

    /**
     * 诊断类型名称
     */
    @ApiModelProperty("诊断类型名称")
    private String diagnosisTypeName;

    /**
     * 主诊断标志
     */
    @ApiModelProperty("主诊断标志")
    private String maindiagFlag;

    /**
     * 入院病情类型
     */
    @ApiModelProperty("入院病情类型")
    private String admCondType;

    /**
     * 入院病情类型名称
     */
    @ApiModelProperty("入院病情类型名称")
    private String admCondName;

    /**
     * 属于那个方面的诊断门诊住院出院
     */
    @ApiModelProperty("属于那个方面的诊断门诊住院出院")
    private String diagField;

    /**
     * 备份字段
     */
    private String backCode;

    /**
     * 备份字段1
     */
    private String backCodeSt;

    /**
     * 备份字段2
     */
    private String backCodeNd;

    /**
     * 备份字段3
     */
    private String backCodeRd;


    public void setHomepageDiagnosisExtendId(Long homepageDiagnosisExtendId) {
        this.homepageDiagnosisExtendId = homepageDiagnosisExtendId;
    }

    public Long getHomepageDiagnosisExtendId() {
        return homepageDiagnosisExtendId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setDiagnosisSort(Long diagnosisSort) {
        this.diagnosisSort = diagnosisSort;
    }

    public Long getDiagnosisSort() {
        return diagnosisSort;
    }

    public void setDiagnosisName(String diagnosisName) {
        this.diagnosisName = diagnosisName;
    }

    public String getDiagnosisName() {
        return diagnosisName;
    }

    public void setDiagnosisCode(String diagnosisCode) {
        this.diagnosisCode = diagnosisCode;
    }

    public String getDiagnosisCode() {
        return diagnosisCode;
    }

    public void setDiagnosisType(String diagnosisType) {
        this.diagnosisType = diagnosisType;
    }

    public String getDiagnosisType() {
        return diagnosisType;
    }

    public void setDiagnosisTypeName(String diagnosisTypeName) {
        this.diagnosisTypeName = diagnosisTypeName;
    }

    public String getDiagnosisTypeName() {
        return diagnosisTypeName;
    }

    public void setMaindiagFlag(String maindiagFlag) {
        this.maindiagFlag = maindiagFlag;
    }

    public String getMaindiagFlag() {
        return maindiagFlag;
    }

    public void setAdmCondType(String admCondType) {
        this.admCondType = admCondType;
    }

    public String getAdmCondType() {
        return admCondType;
    }

    public void setAdmCondName(String admCondName) {
        this.admCondName = admCondName;
    }

    public String getAdmCondName() {
        return admCondName;
    }

    public void setDiagField(String diagField) {
        this.diagField = diagField;
    }

    public String getDiagField() {
        return diagField;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackCodeSt(String backCodeSt) {
        this.backCodeSt = backCodeSt;
    }

    public String getBackCodeSt() {
        return backCodeSt;
    }

    public void setBackCodeNd(String backCodeNd) {
        this.backCodeNd = backCodeNd;
    }

    public String getBackCodeNd() {
        return backCodeNd;
    }

    public void setBackCodeRd(String backCodeRd) {
        this.backCodeRd = backCodeRd;
    }

    public String getBackCodeRd() {
        return backCodeRd;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("homepageDiagnosisExtendId" , getHomepageDiagnosisExtendId())
                .append("admissionNo" , getAdmissionNo())
                .append("diagnosisSort" , getDiagnosisSort())
                .append("diagnosisName" , getDiagnosisName())
                .append("diagnosisCode" , getDiagnosisCode())
                .append("diagnosisType" , getDiagnosisType())
                .append("diagnosisTypeName" , getDiagnosisTypeName())
                .append("maindiagFlag" , getMaindiagFlag())
                .append("admCondType" , getAdmCondType())
                .append("admCondName" , getAdmCondName())
                .append("diagField" , getDiagField())
                .append("backCode" , getBackCode())
                .append("backCodeSt" , getBackCodeSt())
                .append("backCodeNd" , getBackCodeNd())
                .append("backCodeRd" , getBackCodeRd())
                .append("createDate" , getCreateDate())
                .append("statusDate" , getStatusDate())
                .append("updateDate" , getUpdateDate())
                .append("createStaff" , getCreateStaff())
                .append("updateStaff" , getUpdateStaff())
                .append("remark" , getRemark())
                .toString();
    }
}

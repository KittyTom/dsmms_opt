package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页诊断信息对象 homepage_diagnosis
 *
 * @author Captain
 * @date 2023-03-27
 */
@ApiModel(value = "病案首页诊断信息对象",description = "病案首页诊断信息对象")
public class HomepageDiagnosis extends BaseEntity {

    /**
     * 记录主键
     */
    private Long homepageDiagnosisId;

    /**
     * 病案首页基本信息表主键
     */
    @ApiModelProperty("病案首页基本信息表主键")
    private String admissionNo;

    /**
     * 疾病编码
     */
    @ApiModelProperty("疾病编码")
    private String diseaseCode;

    /**
     * 疾病名称
     */
    @ApiModelProperty("疾病名称")
    private String diseaseName;

    /**
     * 入院病情选项说明
     */
    @ApiModelProperty("入院病情选项说明")
    private String imdeptStateCode;

    /**
     * 入院病情选项说明名称
     */
    @ApiModelProperty("入院病情选项说明名称")
    private String imdeptStateName;

    /**
     * 主诊断标志
     */
    @ApiModelProperty("主诊断标志")
    private String maindiagFlag;

    /**
     * 损伤、中毒外部原因编码
     */
    @ApiModelProperty("损伤、中毒外部原因编码")
    private String damageCode;

    /**
     * 损伤、中毒外部原因名称
     */
    @ApiModelProperty("损伤、中毒外部原因名称")
    private String damageName;

    /**
     * 死亡患者尸检
     */
    @ApiModelProperty("死亡患者尸检")
    private String autopsy;

    /**
     * 病理诊断编码
     */
    @ApiModelProperty("病理诊断编码")
    private String pathologyDiagCode;

    /**
     * 病理诊断名称
     */
    @ApiModelProperty("病理诊断名称")
    private String pathologyDiagName;

    /**
     * 病理号
     */
    @ApiModelProperty("病理号")
    private String pathologyNo;

    /**
     * 标准病理诊断名称
     */
    @ApiModelProperty("标准病理诊断名称")
    private String pathologyDiagStandard;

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

    public void setHomepageDiagnosisId(Long homepageDiagnosisId) {
        this.homepageDiagnosisId = homepageDiagnosisId;
    }

    public Long getHomepageDiagnosisId() {
        return homepageDiagnosisId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setDiseaseCode(String diseaseCode) {
        this.diseaseCode = diseaseCode;
    }

    public String getDiseaseCode() {
        return diseaseCode;
    }

    public void setDiseaseName(String diseaseName) {
        this.diseaseName = diseaseName;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public void setImdeptStateCode(String imdeptStateCode) {
        this.imdeptStateCode = imdeptStateCode;
    }

    public String getImdeptStateCode() {
        return imdeptStateCode;
    }

    public void setImdeptStateName(String imdeptStateName) {
        this.imdeptStateName = imdeptStateName;
    }

    public String getImdeptStateName() {
        return imdeptStateName;
    }

    public void setMaindiagFlag(String maindiagFlag) {
        this.maindiagFlag = maindiagFlag;
    }

    public String getMaindiagFlag() {
        return maindiagFlag;
    }

    public void setDamageCode(String damageCode) {
        this.damageCode = damageCode;
    }

    public String getDamageCode() {
        return damageCode;
    }

    public void setDamageName(String damageName) {
        this.damageName = damageName;
    }

    public String getDamageName() {
        return damageName;
    }

    public void setAutopsy(String autopsy) {
        this.autopsy = autopsy;
    }

    public String getAutopsy() {
        return autopsy;
    }

    public void setPathologyDiagCode(String pathologyDiagCode) {
        this.pathologyDiagCode = pathologyDiagCode;
    }

    public String getPathologyDiagCode() {
        return pathologyDiagCode;
    }

    public void setPathologyDiagName(String pathologyDiagName) {
        this.pathologyDiagName = pathologyDiagName;
    }

    public String getPathologyDiagName() {
        return pathologyDiagName;
    }

    public void setPathologyNo(String pathologyNo) {
        this.pathologyNo = pathologyNo;
    }

    public String getPathologyNo() {
        return pathologyNo;
    }

    public void setPathologyDiagStandard(String pathologyDiagStandard) {
        this.pathologyDiagStandard = pathologyDiagStandard;
    }

    public String getPathologyDiagStandard() {
        return pathologyDiagStandard;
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
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("homepageDiagnosisId", getHomepageDiagnosisId())
                .append("admissionNo", getAdmissionNo()).append("diseaseCode", getDiseaseCode())
                .append("diseaseName", getDiseaseName()).append("imdeptStateCode", getImdeptStateCode())
                .append("imdeptStateName", getImdeptStateName()).append("maindiagFlag", getMaindiagFlag())
                .append("damageCode", getDamageCode()).append("damageName", getDamageName())
                .append("autopsy", getAutopsy()).append("pathologyDiagCode", getPathologyDiagCode())
                .append("pathologyDiagName", getPathologyDiagName()).append("pathologyNo", getPathologyNo()).append("pathologyDiagStandard", getPathologyDiagStandard())
                .append("backCode", getBackCode()).append("backCodeSt", getBackCodeSt())
                .append("backCodeNd", getBackCodeNd()).append("backCodeRd", getBackCodeRd())
                .append("createDate", getCreateDate()).append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate()).append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff()).append("remark", getRemark())
                .toString();
    }
}

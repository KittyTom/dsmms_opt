package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页颅脑损伤患者昏迷时间对象 mdedrecords_brain_injury
 *
 * @author Captain
 * @date 2023-01-05
 */
@ApiModel("病案首页颅脑损伤患者昏迷时间对象")
public class MdedrecordsBrainInjury extends BaseEntity {

    /**
     * 记录主键
     */
    private Long mdedrecordsBrainInjuryId;

    /**
     * 病案首页基本信息表主键
     */
    @ApiModelProperty( "")
    private Long mdedrecordsInfoId;

    /**
     * 清单基本信息表主键
     */
    @ApiModelProperty( "清单基本信息表主键")
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty( "就诊流水号")
    private String admissionNo;

    /**
     * 颅脑损伤患者入院前昏迷时间（天）,C28
     */
    @ApiModelProperty( "颅脑损伤患者入院前昏迷时间（天）,C28")
    private Long brainInjuryBDay;

    /**
     * 颅脑损伤患者入院前昏迷时间(小时),C29
     */
    @ApiModelProperty( "颅脑损伤患者入院前昏迷时间(小时),C29")
    private Long brainInjuryBHour;

    /**
     * 颅脑损伤患者入院前昏迷时间(分钟),C30
     */
    @ApiModelProperty( "颅脑损伤患者入院前昏迷时间(分钟),C30")
    private Long brainInjuryBMin;

    /**
     * 颅脑损伤患者入院后昏迷时间（天）,C31
     */
    @ApiModelProperty( "颅脑损伤患者入院后昏迷时间（天）,C31")
    private Long brainInjuryDDay;

    /**
     * 颅脑损伤患者入院后昏迷时间(小时),C32
     */
    @ApiModelProperty( "颅脑损伤患者入院后昏迷时间(小时),C32")
    private Long brainInjuryDHour;

    /**
     * 颅脑损伤患者入院后昏迷时间(分钟),C33
     */
    @ApiModelProperty( "颅脑损伤患者入院后昏迷时间(分钟),C33")
    private Long brainInjuryDMin;


    public void setMdedrecordsBrainInjuryId(Long mdedrecordsBrainInjuryId) {
        this.mdedrecordsBrainInjuryId = mdedrecordsBrainInjuryId;
    }

    public Long getMdedrecordsBrainInjuryId() {
        return mdedrecordsBrainInjuryId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setMedicalHomePageId(Long medicalHomePageId) {
        this.medicalHomePageId = medicalHomePageId;
    }

    public Long getMedicalHomePageId() {
        return medicalHomePageId;
    }

    public void setAdmissionNo(String admissionNo) {
        this.admissionNo = admissionNo;
    }

    public String getAdmissionNo() {
        return admissionNo;
    }

    public void setBrainInjuryBDay(Long brainInjuryBDay) {
        this.brainInjuryBDay = brainInjuryBDay;
    }

    public Long getBrainInjuryBDay() {
        return brainInjuryBDay;
    }

    public void setBrainInjuryBHour(Long brainInjuryBHour) {
        this.brainInjuryBHour = brainInjuryBHour;
    }

    public Long getBrainInjuryBHour() {
        return brainInjuryBHour;
    }

    public void setBrainInjuryBMin(Long brainInjuryBMin) {
        this.brainInjuryBMin = brainInjuryBMin;
    }

    public Long getBrainInjuryBMin() {
        return brainInjuryBMin;
    }

    public void setBrainInjuryDDay(Long brainInjuryDDay) {
        this.brainInjuryDDay = brainInjuryDDay;
    }

    public Long getBrainInjuryDDay() {
        return brainInjuryDDay;
    }

    public void setBrainInjuryDHour(Long brainInjuryDHour) {
        this.brainInjuryDHour = brainInjuryDHour;
    }

    public Long getBrainInjuryDHour() {
        return brainInjuryDHour;
    }

    public void setBrainInjuryDMin(Long brainInjuryDMin) {
        this.brainInjuryDMin = brainInjuryDMin;
    }

    public Long getBrainInjuryDMin() {
        return brainInjuryDMin;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsBrainInjuryId", getMdedrecordsBrainInjuryId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo())
                .append("brainInjuryBDay", getBrainInjuryBDay())
                .append("brainInjuryBHour", getBrainInjuryBHour())
                .append("brainInjuryBMin", getBrainInjuryBMin())
                .append("brainInjuryDDay", getBrainInjuryDDay())
                .append("brainInjuryDHour", getBrainInjuryDHour())
                .append("brainInjuryDMin", getBrainInjuryDMin())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

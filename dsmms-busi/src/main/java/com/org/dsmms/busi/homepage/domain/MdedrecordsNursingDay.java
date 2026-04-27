package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页护理天数信息对象 mdedrecords_nursing_day
 *
 * @author Captain
 * @date 2023-01-05
 */
@ApiModel("病案首页护理天数信息对象")
public class MdedrecordsNursingDay extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mdedrecordsNursingDayId;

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
     * 特级护理天数,F17
     */
    @ApiModelProperty( "特级护理天数,F17")
    private String gradeSDay;

    /**
     * 一级护理天数,F18
     */
    @ApiModelProperty( "一级护理天数,F18")
    private String gradeADay;

    /**
     * 二级护理天数,F19
     */
    @ApiModelProperty( "二级护理天数,F19")
    private String gradeBDay;

    /**
     * 三级护理天数,F20
     */
    @ApiModelProperty( "三级护理天数,F20")
    private String gradeCDay;

    /**
     * 四级护理天数
     */
    @ApiModelProperty( "四级护理天数")
    private String gradeDDay;

    /**
     * 五级护理天数
     */
    @ApiModelProperty( "五级护理天数")
    private String gradeEDay;

    public void setMdedrecordsNursingDayId(Long mdedrecordsNursingDayId) {
        this.mdedrecordsNursingDayId = mdedrecordsNursingDayId;
    }

    public Long getMdedrecordsNursingDayId() {
        return mdedrecordsNursingDayId;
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

    public void setGradeSDay(String gradeSDay) {
        this.gradeSDay = gradeSDay;
    }

    public String getGradeSDay() {
        return gradeSDay;
    }

    public void setGradeADay(String gradeADay) {
        this.gradeADay = gradeADay;
    }

    public String getGradeADay() {
        return gradeADay;
    }

    public void setGradeBDay(String gradeBDay) {
        this.gradeBDay = gradeBDay;
    }

    public String getGradeBDay() {
        return gradeBDay;
    }

    public void setGradeCDay(String gradeCDay) {
        this.gradeCDay = gradeCDay;
    }

    public String getGradeCDay() {
        return gradeCDay;
    }

    public void setGradeDDay(String gradeDDay) {
        this.gradeDDay = gradeDDay;
    }

    public String getGradeDDay() {
        return gradeDDay;
    }

    public void setGradeEDay(String gradeEDay) {
        this.gradeEDay = gradeEDay;
    }

    public String getGradeEDay() {
        return gradeEDay;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsNursingDayId", getMdedrecordsNursingDayId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo())
                .append("gradeSDay", getGradeSDay())
                .append("gradeADay", getGradeADay())
                .append("gradeBDay", getGradeBDay())
                .append("gradeCDay", getGradeCDay())
                .append("gradeDDay", getGradeDDay())
                .append("gradeEDay", getGradeEDay())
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

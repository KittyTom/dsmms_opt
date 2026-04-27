package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页呼吸机使用时间对象 mdedrecords_vent
 *
 * @author Captain
 * @date 2023-01-05
 */
@ApiModel("病案首页呼吸机使用时间对象")
public class MdedrecordsVent extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mdedrecordsVentId;

    /**
     * 病案首页基本信息表主键
     */
    @ApiModelProperty( "病案首页基本信息表主键")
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
     * 呼吸机使用天数
     */
    @ApiModelProperty( "呼吸机使用天数")
    private Integer ventUsedDays;

    /**
     * 呼吸机使用小时数
     */
    @ApiModelProperty( " 呼吸机使用小时数")
    private Integer ventUsedHCnt;

    /**
     * 呼吸机使用分钟数
     */
    @ApiModelProperty( "呼吸机使用分钟数")
    private Integer ventUsedMCnt;

    /**
     * 呼吸机使用开始时间
     */
    @ApiModelProperty( "呼吸机使用开始时间")
    private Date ventBeginDate;

    /**
     * 呼吸机使用结束时间
     */
    @ApiModelProperty( "呼吸机使用结束时间")
    private Date ventEndDate;

    public void setMdedrecordsVentId(Long mdedrecordsVentId) {
        this.mdedrecordsVentId = mdedrecordsVentId;
    }

    public Long getMdedrecordsVentId() {
        return mdedrecordsVentId;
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

    public void setVentUsedDays(Integer ventUsedDays) {
        this.ventUsedDays = ventUsedDays;
    }

    public Integer getVentUsedDays() {
        return ventUsedDays;
    }

    public void setVentUsedHCnt(Integer ventUsedHCnt) {
        this.ventUsedHCnt = ventUsedHCnt;
    }

    public Integer getVentUsedHCnt() {
        return ventUsedHCnt;
    }

    public void setVentUsedMCnt(Integer ventUsedMCnt) {
        this.ventUsedMCnt = ventUsedMCnt;
    }

    public Integer getVentUsedMCnt() {
        return ventUsedMCnt;
    }

    public void setVentBeginDate(Date ventBeginDate) {
        this.ventBeginDate = ventBeginDate;
    }

    public Date getVentBeginDate() {
        return ventBeginDate;
    }

    public void setVentEndDate(Date ventEndDate) {
        this.ventEndDate = ventEndDate;
    }

    public Date getVentEndDate() {
        return ventEndDate;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE).append("mdedrecordsVentId", getMdedrecordsVentId()).append("mdedrecordsInfoId", getMdedrecordsInfoId()).append("medicalHomePageId", getMedicalHomePageId()).append("admissionNo", getAdmissionNo()).append("ventUsedDays", getVentUsedDays()).append("ventUsedHCnt", getVentUsedHCnt()).append("ventUsedMCnt", getVentUsedMCnt()).append("ventBeginDate", getVentBeginDate()).append("ventEndDate", getVentEndDate()).append("statusCd", getStatusCd()).append("createDate", getCreateDate()).append("statusDate", getStatusDate()).append("updateDate", getUpdateDate()).append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff()).append("remark", getRemark()).toString();
    }
}

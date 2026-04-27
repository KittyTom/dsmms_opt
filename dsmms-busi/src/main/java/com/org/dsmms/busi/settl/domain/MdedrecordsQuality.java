package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页质控信息对象 mdedrecords_quality
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsQuality extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 病案首页质控信息表主键
     */
    private Long mdedrecordsQualityId;

    /**
     * 病案首页基本信息表主键
     */
    @Excel(name = "病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 病案质量
     */
    @Excel(name = "病案质量")
    private String mdedrecordsQualityCode;

    /**
     * 病案质量名称
     */
    @Excel(name = "病案质量名称")
    private String mdedrecordsQualityName;

    /**
     * 质控医师,B31
     */
    @Excel(name = "质控医师,B31")
    private String qualityDoctor;

    /**
     * 质控医师编码,B31
     */
    @Excel(name = "质控医师编码,B31")
    private String qualityDoctorCode;

    /**
     * 质控医师名称
     */
    @Excel(name = "质控医师名称")
    private String qualityDoctorName;

    /**
     * 质控护师部门编码
     */
    @Excel(name = "质控护师部门编码")
    private String qualityDoctorDeptCode;

    /**
     * 质控医师部门ID
     */
    @Excel(name = "质控医师部门ID")
    private String qualityDoctorDeptId;

    /**
     * 质控日期,B33
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "质控日期,B33", width = 30, dateFormat = "yyyy-MM-dd")
    private Date qualityDoctorTime;

    /**
     * 质控护师,B32
     */
    @Excel(name = "质控护师,B32")
    private String qualityNurse;

    /**
     * 质控护师编码
     */
    @Excel(name = "质控护师编码")
    private String qualityNurseCode;

    /**
     * 质控护师名称
     */
    @Excel(name = "质控护师名称")
    private String qualityNurseName;

    /**
     * 质控护师部门编码
     */
    @Excel(name = "质控护师部门编码")
    private String qualityNurseDeptCode;

    /**
     * 质控护师部门ID
     */
    @Excel(name = "质控护师部门ID")
    private String qualityNurseDeptId;

    /**
     * 质控日期2
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "质控日期2", width = 30, dateFormat = "yyyy-MM-dd")
    private Date qualityNurseTime;

    public void setMdedrecordsQualityId(Long mdedrecordsQualityId) {
        this.mdedrecordsQualityId = mdedrecordsQualityId;
    }

    public Long getMdedrecordsQualityId() {
        return mdedrecordsQualityId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setMdedrecordsQualityCode(String mdedrecordsQualityCode) {
        this.mdedrecordsQualityCode = mdedrecordsQualityCode;
    }

    public String getMdedrecordsQualityCode() {
        return mdedrecordsQualityCode;
    }

    public void setMdedrecordsQualityName(String mdedrecordsQualityName) {
        this.mdedrecordsQualityName = mdedrecordsQualityName;
    }

    public String getMdedrecordsQualityName() {
        return mdedrecordsQualityName;
    }

    public void setQualityDoctor(String qualityDoctor) {
        this.qualityDoctor = qualityDoctor;
    }

    public String getQualityDoctor() {
        return qualityDoctor;
    }

    public void setQualityDoctorCode(String qualityDoctorCode) {
        this.qualityDoctorCode = qualityDoctorCode;
    }

    public String getQualityDoctorCode() {
        return qualityDoctorCode;
    }

    public void setQualityDoctorName(String qualityDoctorName) {
        this.qualityDoctorName = qualityDoctorName;
    }

    public String getQualityDoctorName() {
        return qualityDoctorName;
    }

    public void setQualityDoctorDeptCode(String qualityDoctorDeptCode) {
        this.qualityDoctorDeptCode = qualityDoctorDeptCode;
    }

    public String getQualityDoctorDeptCode() {
        return qualityDoctorDeptCode;
    }

    public void setQualityDoctorDeptId(String qualityDoctorDeptId) {
        this.qualityDoctorDeptId = qualityDoctorDeptId;
    }

    public String getQualityDoctorDeptId() {
        return qualityDoctorDeptId;
    }

    public void setQualityDoctorTime(Date qualityDoctorTime) {
        this.qualityDoctorTime = qualityDoctorTime;
    }

    public Date getQualityDoctorTime() {
        return qualityDoctorTime;
    }

    public void setQualityNurse(String qualityNurse) {
        this.qualityNurse = qualityNurse;
    }

    public String getQualityNurse() {
        return qualityNurse;
    }

    public void setQualityNurseCode(String qualityNurseCode) {
        this.qualityNurseCode = qualityNurseCode;
    }

    public String getQualityNurseCode() {
        return qualityNurseCode;
    }

    public void setQualityNurseName(String qualityNurseName) {
        this.qualityNurseName = qualityNurseName;
    }

    public String getQualityNurseName() {
        return qualityNurseName;
    }

    public void setQualityNurseDeptCode(String qualityNurseDeptCode) {
        this.qualityNurseDeptCode = qualityNurseDeptCode;
    }

    public String getQualityNurseDeptCode() {
        return qualityNurseDeptCode;
    }

    public void setQualityNurseDeptId(String qualityNurseDeptId) {
        this.qualityNurseDeptId = qualityNurseDeptId;
    }

    public String getQualityNurseDeptId() {
        return qualityNurseDeptId;
    }

    public void setQualityNurseTime(Date qualityNurseTime) {
        this.qualityNurseTime = qualityNurseTime;
    }

    public Date getQualityNurseTime() {
        return qualityNurseTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsQualityId", getMdedrecordsQualityId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("mdedrecordsQualityCode", getMdedrecordsQualityCode())
                .append("mdedrecordsQualityName", getMdedrecordsQualityName())
                .append("qualityDoctor", getQualityDoctor())
                .append("qualityDoctorCode", getQualityDoctorCode())
                .append("qualityDoctorName", getQualityDoctorName())
                .append("qualityDoctorDeptCode", getQualityDoctorDeptCode())
                .append("qualityDoctorDeptId", getQualityDoctorDeptId())
                .append("qualityDoctorTime", getQualityDoctorTime())
                .append("qualityNurse", getQualityNurse())
                .append("qualityNurseCode", getQualityNurseCode())
                .append("qualityNurseName", getQualityNurseName())
                .append("qualityNurseDeptCode", getQualityNurseDeptCode())
                .append("qualityNurseDeptId", getQualityNurseDeptId())
                .append("qualityNurseTime", getQualityNurseTime())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

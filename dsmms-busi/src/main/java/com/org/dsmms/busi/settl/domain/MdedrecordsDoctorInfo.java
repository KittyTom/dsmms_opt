package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页医生信息对象 mdedrecords_doctor_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsDoctorInfo extends BaseEntity {

    /**
     * 病案首页基本信息表主键
     */
    private Long mdedrecordsDoctorInfoId;

    /**
     * 病案首页基本信息表主键
     */
    @Excel(name = "病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 医师排序
     */
    @Excel(name = "医师排序")
    private Long SORT;

    /**
     * 医师类型，科主任，副主任，主治医师等
     */
    @Excel(name = "医师类型，科主任，副主任，主治医师等")
    private String doctorType;

    /**
     * 医师名称
     */
    @Excel(name = "医师名称")
    private String doctorName;

    /**
     * 医师编码
     */
    @Excel(name = "医师编码")
    private String doctorCode;

    /**
     * 医师员工ID
     */
    @Excel(name = "医师员工ID")
    private String doctorId;

    /**
     * 部门ID
     */
    @Excel(name = "部门ID")
    private String deptId;

    /**
     * 部门编码
     */
    @Excel(name = "部门编码")
    private String deptCode;

    public void setMdedrecordsDoctorInfoId(Long mdedrecordsDoctorInfoId) {
        this.mdedrecordsDoctorInfoId = mdedrecordsDoctorInfoId;
    }

    public Long getMdedrecordsDoctorInfoId() {
        return mdedrecordsDoctorInfoId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setSORT(Long SORT) {
        this.SORT = SORT;
    }

    public Long getSORT() {
        return SORT;
    }

    public void setDoctorType(String doctorType) {
        this.doctorType = doctorType;
    }

    public String getDoctorType() {
        return doctorType;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorCode(String doctorCode) {
        this.doctorCode = doctorCode;
    }

    public String getDoctorCode() {
        return doctorCode;
    }

    public void setDoctorId(String doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorId() {
        return doctorId;
    }

    public void setDeptId(String deptId) {
        this.deptId = deptId;
    }

    public String getDeptId() {
        return deptId;
    }

    public void setDeptCode(String deptCode) {
        this.deptCode = deptCode;
    }

    public String getDeptCode() {
        return deptCode;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsDoctorInfoId", getMdedrecordsDoctorInfoId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("SORT", getSORT())
                .append("doctorType", getDoctorType())
                .append("doctorName", getDoctorName())
                .append("doctorCode", getDoctorCode())
                .append("doctorId", getDoctorId())
                .append("deptId", getDeptId())
                .append("deptCode", getDeptCode())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页病理信息对象 mdedrecords_pathology
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsPathology extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 病案首页病理信息主键
     */
    private Long mdedrecordsPathologyId;

    /**
     * 病案首页基本信息表主键
     */
    @Excel(name = "病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 病理信息排序
     */
    @Excel(name = "病理信息排序")
    private Long SORT;

    /**
     * 病理诊断编码
     */
    @Excel(name = "病理诊断编码")
    private String pathologyDiagCode;

    /**
     * 病理诊断名称
     */
    @Excel(name = "病理诊断名称")
    private String pathologyDiagName;

    /**
     * 病理号
     */
    @Excel(name = "病理号")
    private String pathologyNo;

    /**
     * 标准病理诊断名称
     */
    @Excel(name = "标准病理诊断名称")
    private String pathologyDiagStandard;

    /**
     * 来源医师ID
     */
    @Excel(name = "来源医师ID")
    private String sourceDoctorId;

    /**
     * 来源部门ID
     */
    @Excel(name = "来源部门ID")
    private String sourceDeptId;

    /**
     * 来源部门编码
     */
    @Excel(name = "来源部门编码")
    private String sourceDeptCode;

    /**
     * 外部流水
     */
    @Excel(name = "外部流水")
    private String extPathologyNo;

    /**
     * 外部流水2
     */
    @Excel(name = "外部流水2")
    private String extPathologyNbr;

    public void setMdedrecordsPathologyId(Long mdedrecordsPathologyId) {
        this.mdedrecordsPathologyId = mdedrecordsPathologyId;
    }

    public Long getMdedrecordsPathologyId() {
        return mdedrecordsPathologyId;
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

    public void setSourceDoctorId(String sourceDoctorId) {
        this.sourceDoctorId = sourceDoctorId;
    }

    public String getSourceDoctorId() {
        return sourceDoctorId;
    }

    public void setSourceDeptId(String sourceDeptId) {
        this.sourceDeptId = sourceDeptId;
    }

    public String getSourceDeptId() {
        return sourceDeptId;
    }

    public void setSourceDeptCode(String sourceDeptCode) {
        this.sourceDeptCode = sourceDeptCode;
    }

    public String getSourceDeptCode() {
        return sourceDeptCode;
    }

    public void setExtPathologyNo(String extPathologyNo) {
        this.extPathologyNo = extPathologyNo;
    }

    public String getExtPathologyNo() {
        return extPathologyNo;
    }

    public void setExtPathologyNbr(String extPathologyNbr) {
        this.extPathologyNbr = extPathologyNbr;
    }

    public String getExtPathologyNbr() {
        return extPathologyNbr;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsPathologyId", getMdedrecordsPathologyId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("SORT", getSORT())
                .append("pathologyDiagCode", getPathologyDiagCode())
                .append("pathologyDiagName", getPathologyDiagName())
                .append("pathologyNo", getPathologyNo())
                .append("pathologyDiagStandard", getPathologyDiagStandard())
                .append("sourceDoctorId", getSourceDoctorId())
                .append("sourceDeptId", getSourceDeptId())
                .append("sourceDeptCode", getSourceDeptCode())
                .append("extPathologyNo", getExtPathologyNo())
                .append("extPathologyNbr", getExtPathologyNbr())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

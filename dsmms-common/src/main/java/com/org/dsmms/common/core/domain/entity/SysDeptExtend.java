package com.org.dsmms.common.core.domain.entity;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 部门扩展信息对象 sys_dept_extend
 *
 * @author Captain
 * @date 2022-12-31
 */
public class SysDeptExtend extends BaseEntity {

    /**
     * 部门扩展信息id
     */
    private Long sysDeptExtendId;

    /**
     * 部门id
     */
    private Long deptId;

    /**
     * 等级名称
     */
    private String levelName;

    /**
     * 等级编码
     */
    private String levelCode;

    /**
     * 类型名称
     */
    private String typeName;

    /**
     * 类型编码
     */
    private String typeCode;

    /**
     * 统筹区名称
     */
    private String planRegionName;

    /**
     * 统筹区编码
     */
    private String planRegionCode;

    /**
     * 床位数
     */
    private Integer bedNumber;

    /**
     * 用户数量
     */
    private Integer userNumber;

    /**
     * 员工数
     */
    private Integer staffNumber;

    /**
     * 部门别称
     */
    private String nickName;

    /**
     * 联系人
     */
    private String contactsInfo;

    /**
     * 办公电话
     */
    private String officePhone;

    /**
     * 邮箱
     */
    private String officeEmail;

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

    /**
     * 备份字段
     */
    private String backCond;

    /**
     * 备份字段1
     */
    private String backCondSt;

    /**
     * 备份字段2
     */
    private String backCondNd;

    /**
     * 备份字段3
     */
    private String backCondRd;

    /**
     * 备份时间字段
     */
    private Date backDate;

    /**
     * 备份时间字段1
     */
    private Date backDateSt;

    /**
     * 备份时间字段2
     */
    private Date backDateNd;

    public void setSysDeptExtendId(Long sysDeptExtendId) {
        this.sysDeptExtendId = sysDeptExtendId;
    }

    public Long getSysDeptExtendId() {
        return sysDeptExtendId;
    }

    public Long getDeptId() {
        return deptId;
    }

    public void setDeptId(Long deptId) {
        this.deptId = deptId;
    }

    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }

    public String getLevelName() {
        return levelName;
    }

    public void setLevelCode(String levelCode) {
        this.levelCode = levelCode;
    }

    public String getLevelCode() {
        return levelCode;
    }

    public void setTypeName(String typeName) {
        this.typeName = typeName;
    }

    public String getTypeName() {
        return typeName;
    }

    public void setTypeCode(String typeCode) {
        this.typeCode = typeCode;
    }

    public String getTypeCode() {
        return typeCode;
    }

    public void setPlanRegionName(String planRegionName) {
        this.planRegionName = planRegionName;
    }

    public String getPlanRegionName() {
        return planRegionName;
    }

    public void setPlanRegionCode(String planRegionCode) {
        this.planRegionCode = planRegionCode;
    }

    public String getPlanRegionCode() {
        return planRegionCode;
    }

    public void setBedNumber(Integer bedNumber) {
        this.bedNumber = bedNumber;
    }

    public Integer getBedNumber() {
        return bedNumber;
    }

    public void setUserNumber(Integer userNumber) {
        this.userNumber = userNumber;
    }

    public Integer getUserNumber() {
        return userNumber;
    }

    public void setStaffNumber(Integer staffNumber) {
        this.staffNumber = staffNumber;
    }

    public Integer getStaffNumber() {
        return staffNumber;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getNickName() {
        return nickName;
    }

    public void setContactsInfo(String contactsInfo) {
        this.contactsInfo = contactsInfo;
    }

    public String getContactsInfo() {
        return contactsInfo;
    }

    public void setOfficePhone(String officePhone) {
        this.officePhone = officePhone;
    }

    public String getOfficePhone() {
        return officePhone;
    }

    public void setOfficeEmail(String officeEmail) {
        this.officeEmail = officeEmail;
    }

    public String getOfficeEmail() {
        return officeEmail;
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

    public void setBackCond(String backCond) {
        this.backCond = backCond;
    }

    public String getBackCond() {
        return backCond;
    }

    public void setBackCondSt(String backCondSt) {
        this.backCondSt = backCondSt;
    }

    public String getBackCondSt() {
        return backCondSt;
    }

    public void setBackCondNd(String backCondNd) {
        this.backCondNd = backCondNd;
    }

    public String getBackCondNd() {
        return backCondNd;
    }

    public void setBackCondRd(String backCondRd) {
        this.backCondRd = backCondRd;
    }

    public String getBackCondRd() {
        return backCondRd;
    }

    public void setBackDate(Date backDate) {
        this.backDate = backDate;
    }

    public Date getBackDate() {
        return backDate;
    }

    public void setBackDateSt(Date backDateSt) {
        this.backDateSt = backDateSt;
    }

    public Date getBackDateSt() {
        return backDateSt;
    }

    public void setBackDateNd(Date backDateNd) {
        this.backDateNd = backDateNd;
    }

    public Date getBackDateNd() {
        return backDateNd;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("sysDeptExtendId" , getSysDeptExtendId())
                .append("deptId" , getDeptId())
                .append("levelName" , getLevelName())
                .append("levelCode" , getLevelCode())
                .append("typeName" , getTypeName())
                .append("typeCode" , getTypeCode())
                .append("planRegionName" , getPlanRegionName())
                .append("planRegionCode" , getPlanRegionCode())
                .append("bedNumber" , getBedNumber())
                .append("userNumber" , getUserNumber())
                .append("staffNumber" , getStaffNumber())
                .append("nickName" , getNickName())
                .append("contactsInfo" , getContactsInfo())
                .append("officePhone" , getOfficePhone())
                .append("officeEmail" , getOfficeEmail())
                .append("backCode" , getBackCode())
                .append("backCodeSt" , getBackCodeSt())
                .append("backCodeNd" , getBackCodeNd())
                .append("backCodeRd" , getBackCodeRd())
                .append("backCond" , getBackCond())
                .append("backCondSt" , getBackCondSt())
                .append("backCondNd" , getBackCondNd())
                .append("backCondRd" , getBackCondRd())
                .append("backDate" , getBackDate())
                .append("backDateSt" , getBackDateSt())
                .append("backDateNd" , getBackDateNd())
                .append("statusCd" , getStatusCd())
                .append("createStaff" , getCreateStaff())
                .append("createDate" , getCreateDate())
                .append("updateDate" , getUpdateDate())
                .append("updateStaff" , getUpdateStaff())
                .toString();
    }
}

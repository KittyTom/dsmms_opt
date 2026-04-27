package com.org.dsmms.busi.settl.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 患者基本信息对象 patient_info
 *
 * @author Captain
 * @date 2023-05-05
 */
@ApiModel("患者基本信息对象")
public class PatientInfo extends BaseEntity {

    /**
     * 记录主键
     */
    private Long patientInfoId;

    /**
     * 患者ID(患者唯一)
     */
    @ApiModelProperty(" 患者ID(患者唯一)")
    private String patientId;

    /**
     * 姓名
     */
    @ApiModelProperty("姓名")
    private String name;

    /**
     * 性别
     */
    @ApiModelProperty("性别")
    private String gender;

    /**
     * 出生日期
     */
    @ApiModelProperty("出生日期")
    private Date dateOfBirth;

    /**
     * 年龄
     */
    @ApiModelProperty("年龄")
    private String age;

    /**
     * 职业类别代码
     */
    @ApiModelProperty("职业类别代码")
    private String occupationCode;

    /**
     * 职业类别名称
     */
    @ApiModelProperty("职业类别名称")
    private String occupationName;

    /**
     * 国籍
     */
    @ApiModelProperty("国籍")
    private String nationality;

    /**
     * 民族
     */
    @ApiModelProperty("民族")
    private String ethnicity;

    /**
     * 文化程度
     */
    @ApiModelProperty("文化程度")
    private String education;

    /**
     * 婚姻状况类别
     */
    @ApiModelProperty("婚姻状况类别")
    private String maritalStatus;

    /**
     * 是否新生儿
     */
    @ApiModelProperty("是否新生儿")
    private String newbronMark;

    /**
     * 证件类型
     */
    @ApiModelProperty("证件类型")
    private String certificateType;

    /**
     * 证件号码
     */
    @ApiModelProperty("证件号码")
    private String certificateNo;

    /**
     * 健康卡类型
     */
    @ApiModelProperty("健康卡类型")
    private String healthCardType;

    /**
     * 健康卡号
     */
    @ApiModelProperty("健康卡号")
    private String healthCardNo;

    /**
     * 医保类型
     */
    @ApiModelProperty("医保类型")
    private String insuranceType;

    /**
     * 医保卡号
     */
    @ApiModelProperty("医保卡号")
    private String insuranceNo;

    /**
     * 医保支付方式
     */
    @ApiModelProperty("医保支付方式")
    private String hiPaymtd;

    /**
     * 医保结算等级
     */
    @ApiModelProperty("医保结算等级")
    private String hiSetlLv;

    /**
     * 住院次数
     */
    @ApiModelProperty("住院次数")
    private Long inHospTimes;

    /**
     * 户籍地址-省名称
     */
    @ApiModelProperty("户籍地址-省名称")
    private String residenceProvince;

    /**
     * 户籍地址-市名称
     */
    @ApiModelProperty("户籍地址-市名称")
    private String residenceCity;

    /**
     * 户籍地址-县名称
     */
    @ApiModelProperty("户籍地址-县名称")
    private String residenceCounty;

    /**
     * 户籍地址-邮政编码
     */
    @ApiModelProperty("户籍地址-邮政编码")
    private String residencePostCode;

    /**
     * 现住址
     */
    @ApiModelProperty("现住址")
    private String currentAddress;

    /**
     * 出生地址
     */
    @ApiModelProperty("出生地址")
    private String birthAddr;

    /**
     * 联系电话
     */
    @ApiModelProperty("联系电话")
    private String phoneNo;

    /**
     * 联系电话2
     */
    @ApiModelProperty("联系电话2")
    private String phoneNo2;

    /**
     * 邮箱
     */
    @ApiModelProperty("邮箱")
    private String email;

    /**
     * 微信
     */
    @ApiModelProperty("微信")
    private String weixin;

    /**
     * 邮政编码
     */
    @ApiModelProperty("邮政编码")
    private String postCode;

    /**
     * 紧急联系人1
     */
    @ApiModelProperty("紧急联系人1")
    private String contactPerson1;

    /**
     * 紧急联系人电话1
     */
    @ApiModelProperty("紧急联系人电话1")
    private String contactPhoneNo1;

    /**
     * 联系人1现住址
     */
    @ApiModelProperty("联系人1现住址")
    private String contactCurrentAddress1;

    /**
     * 紧急联系人2
     */
    @ApiModelProperty("紧急联系人2")
    private String contactPerson2;

    /**
     * 紧急联系人电话2
     */
    @ApiModelProperty("紧急联系人电话2")
    private String contactPhoneNo2;

    /**
     * 联系人2现住址
     */
    @ApiModelProperty("联系人2现住址")
    private String contactCurrentAddress2;

    /**
     * ABO血型
     */
    @ApiModelProperty("ABO血型")
    private String aboBloodType;

    /**
     * RH血型
     */
    @ApiModelProperty(" RH血型")
    private String rhBloodType;

    /**
     * 紧急联系人关系1
     */
    @ApiModelProperty("紧急联系人关系1")
    private String contactPersonRel1;

    /**
     * 紧急联系人关系2
     */
    @ApiModelProperty(" 紧急联系人关系2")
    private String contactPersonRel2;

    /**
     * （年龄不足1周岁）年龄
     */
    @ApiModelProperty("（年龄不足1周岁）年龄")
    private String ageDays;

    /**
     * 特殊人员类型
     */
    @ApiModelProperty("特殊人员类型")
    private String spPsnType;

    /**
     * 工作单位名称
     */
    @ApiModelProperty("工作单位名称")
    private String workUnitName;

    /**
     * 工作单位地址
     */
    @ApiModelProperty("工作单位地址")
    private String workUnitAddr;

    /**
     * 工作单位电话
     */
    @ApiModelProperty("工作单位电话")
    private String workUnitPhone;

    /**
     * 邮政编码
     */
    @ApiModelProperty("邮政编码")
    private String workUnitPostCode;

    /**
     * 备份字段
     */
    @ApiModelProperty("备份字段")
    private String backCode;

    /**
     * 备份字段1
     */
    @ApiModelProperty("备份字段1")
    private String backCodeSt;

    /**
     * 备份字段2
     */
    @ApiModelProperty("备份字段2")
    private String backCodeNd;

    /**
     * 数据唯一标识
     */
    @ApiModelProperty("数据唯一标识")
    private String yyId;

    public void setPatientInfoId(Long patientInfoId) {
        this.patientInfoId = patientInfoId;
    }

    public Long getPatientInfoId() {
        return patientInfoId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getGender() {
        return gender;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getAge() {
        return age;
    }

    public void setOccupationCode(String occupationCode) {
        this.occupationCode = occupationCode;
    }

    public String getOccupationCode() {
        return occupationCode;
    }

    public void setOccupationName(String occupationName) {
        this.occupationName = occupationName;
    }

    public String getOccupationName() {
        return occupationName;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
    }

    public String getNationality() {
        return nationality;
    }

    public void setEthnicity(String ethnicity) {
        this.ethnicity = ethnicity;
    }

    public String getEthnicity() {
        return ethnicity;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public String getEducation() {
        return education;
    }

    public void setMaritalStatus(String maritalStatus) {
        this.maritalStatus = maritalStatus;
    }

    public String getMaritalStatus() {
        return maritalStatus;
    }

    public void setNewbronMark(String newbronMark) {
        this.newbronMark = newbronMark;
    }

    public String getNewbronMark() {
        return newbronMark;
    }

    public void setCertificateType(String certificateType) {
        this.certificateType = certificateType;
    }

    public String getCertificateType() {
        return certificateType;
    }

    public void setCertificateNo(String certificateNo) {
        this.certificateNo = certificateNo;
    }

    public String getCertificateNo() {
        return certificateNo;
    }

    public void setHealthCardType(String healthCardType) {
        this.healthCardType = healthCardType;
    }

    public String getHealthCardType() {
        return healthCardType;
    }

    public void setHealthCardNo(String healthCardNo) {
        this.healthCardNo = healthCardNo;
    }

    public String getHealthCardNo() {
        return healthCardNo;
    }

    public void setInsuranceType(String insuranceType) {
        this.insuranceType = insuranceType;
    }

    public String getInsuranceType() {
        return insuranceType;
    }

    public void setInsuranceNo(String insuranceNo) {
        this.insuranceNo = insuranceNo;
    }

    public String getInsuranceNo() {
        return insuranceNo;
    }

    public void setHiPaymtd(String hiPaymtd) {
        this.hiPaymtd = hiPaymtd;
    }

    public String getHiPaymtd() {
        return hiPaymtd;
    }

    public void setHiSetlLv(String hiSetlLv) {
        this.hiSetlLv = hiSetlLv;
    }

    public String getHiSetlLv() {
        return hiSetlLv;
    }

    public void setInHospTimes(Long inHospTimes) {
        this.inHospTimes = inHospTimes;
    }

    public Long getInHospTimes() {
        return inHospTimes;
    }

    public void setResidenceProvince(String residenceProvince) {
        this.residenceProvince = residenceProvince;
    }

    public String getResidenceProvince() {
        return residenceProvince;
    }

    public void setResidenceCity(String residenceCity) {
        this.residenceCity = residenceCity;
    }

    public String getResidenceCity() {
        return residenceCity;
    }

    public void setResidenceCounty(String residenceCounty) {
        this.residenceCounty = residenceCounty;
    }

    public String getResidenceCounty() {
        return residenceCounty;
    }

    public void setResidencePostCode(String residencePostCode) {
        this.residencePostCode = residencePostCode;
    }

    public String getResidencePostCode() {
        return residencePostCode;
    }

    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public String getCurrentAddress() {
        return currentAddress;
    }

    public void setBirthAddr(String birthAddr) {
        this.birthAddr = birthAddr;
    }

    public String getBirthAddr() {
        return birthAddr;
    }

    public void setPhoneNo(String phoneNo) {
        this.phoneNo = phoneNo;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setPhoneNo2(String phoneNo2) {
        this.phoneNo2 = phoneNo2;
    }

    public String getPhoneNo2() {
        return phoneNo2;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setWeixin(String weixin) {
        this.weixin = weixin;
    }

    public String getWeixin() {
        return weixin;
    }

    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }

    public String getPostCode() {
        return postCode;
    }

    public void setContactPerson1(String contactPerson1) {
        this.contactPerson1 = contactPerson1;
    }

    public String getContactPerson1() {
        return contactPerson1;
    }

    public void setContactPhoneNo1(String contactPhoneNo1) {
        this.contactPhoneNo1 = contactPhoneNo1;
    }

    public String getContactPhoneNo1() {
        return contactPhoneNo1;
    }

    public void setContactCurrentAddress1(String contactCurrentAddress1) {
        this.contactCurrentAddress1 = contactCurrentAddress1;
    }

    public String getContactCurrentAddress1() {
        return contactCurrentAddress1;
    }

    public void setContactPerson2(String contactPerson2) {
        this.contactPerson2 = contactPerson2;
    }

    public String getContactPerson2() {
        return contactPerson2;
    }

    public void setContactPhoneNo2(String contactPhoneNo2) {
        this.contactPhoneNo2 = contactPhoneNo2;
    }

    public String getContactPhoneNo2() {
        return contactPhoneNo2;
    }

    public void setContactCurrentAddress2(String contactCurrentAddress2) {
        this.contactCurrentAddress2 = contactCurrentAddress2;
    }

    public String getContactCurrentAddress2() {
        return contactCurrentAddress2;
    }

    public void setAboBloodType(String aboBloodType) {
        this.aboBloodType = aboBloodType;
    }

    public String getAboBloodType() {
        return aboBloodType;
    }

    public void setRhBloodType(String rhBloodType) {
        this.rhBloodType = rhBloodType;
    }

    public String getRhBloodType() {
        return rhBloodType;
    }

    public void setContactPersonRel1(String contactPersonRel1) {
        this.contactPersonRel1 = contactPersonRel1;
    }

    public String getContactPersonRel1() {
        return contactPersonRel1;
    }

    public void setContactPersonRel2(String contactPersonRel2) {
        this.contactPersonRel2 = contactPersonRel2;
    }

    public String getContactPersonRel2() {
        return contactPersonRel2;
    }

    public void setAgeDays(String ageDays) {
        this.ageDays = ageDays;
    }

    public String getAgeDays() {
        return ageDays;
    }

    public void setSpPsnType(String spPsnType) {
        this.spPsnType = spPsnType;
    }

    public String getSpPsnType() {
        return spPsnType;
    }

    public void setWorkUnitName(String workUnitName) {
        this.workUnitName = workUnitName;
    }

    public String getWorkUnitName() {
        return workUnitName;
    }

    public void setWorkUnitAddr(String workUnitAddr) {
        this.workUnitAddr = workUnitAddr;
    }

    public String getWorkUnitAddr() {
        return workUnitAddr;
    }

    public void setWorkUnitPhone(String workUnitPhone) {
        this.workUnitPhone = workUnitPhone;
    }

    public String getWorkUnitPhone() {
        return workUnitPhone;
    }

    public void setWorkUnitPostCode(String workUnitPostCode) {
        this.workUnitPostCode = workUnitPostCode;
    }

    public String getWorkUnitPostCode() {
        return workUnitPostCode;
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

    public void setYyId(String yyId) {
        this.yyId = yyId;
    }

    public String getYyId() {
        return yyId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("patientInfoId", getPatientInfoId()).append("patientId", getPatientId()).append("name", getName())
                .append("gender", getGender()).append("dateOfBirth", getDateOfBirth())
                .append("age", getAge()).append("occupationCode", getOccupationCode())
                .append("occupationName", getOccupationName()).append("nationality", getNationality())
                .append("ethnicity", getEthnicity()).append("education", getEducation())
                .append("maritalStatus", getMaritalStatus()).append("newbronMark", getNewbronMark())
                .append("certificateType", getCertificateType()).append("certificateNo", getCertificateNo()).append("healthCardType", getHealthCardType())
                .append("healthCardNo", getHealthCardNo()).append("insuranceType", getInsuranceType()).append("insuranceNo", getInsuranceNo())
                .append("hiPaymtd", getHiPaymtd()).append("hiSetlLv", getHiSetlLv())
                .append("inHospTimes", getInHospTimes()).append("residenceProvince", getResidenceProvince())
                .append("residenceCity", getResidenceCity()).append("residenceCounty", getResidenceCounty())
                .append("residencePostCode", getResidencePostCode()).append("currentAddress", getCurrentAddress())
                .append("birthAddr", getBirthAddr()).append("phoneNo", getPhoneNo())
                .append("phoneNo2", getPhoneNo2()).append("email", getEmail()).append("weixin", getWeixin())
                .append("postCode", getPostCode()).append("contactPerson1", getContactPerson1())
                .append("contactPhoneNo1", getContactPhoneNo1()).append("contactCurrentAddress1", getContactCurrentAddress1())
                .append("contactPerson2", getContactPerson2()).append("contactPhoneNo2", getContactPhoneNo2())
                .append("contactCurrentAddress2", getContactCurrentAddress2()).append("aboBloodType", getAboBloodType())
                .append("rhBloodType", getRhBloodType()).append("contactPersonRel1", getContactPersonRel1())
                .append("contactPersonRel2", getContactPersonRel2()).append("ageDays", getAgeDays())
                .append("spPsnType", getSpPsnType()).append("workUnitName", getWorkUnitName())
                .append("workUnitAddr", getWorkUnitAddr()).append("workUnitPhone", getWorkUnitPhone())
                .append("workUnitPostCode", getWorkUnitPostCode()).append("backCode", getBackCode())
                .append("backCodeSt", getBackCodeSt()).append("backCodeNd", getBackCodeNd())
                .append("statusCd", getStatusCd()).append("yyId", getYyId())
                .append("updateTime", getUpdateTime()).append("createTime", getCreateTime())
                .append("statusDate", getStatusDate()).append("createStaff", getCreateStaff()).append("updateStaff", getUpdateStaff())
                .toString();
    }
}

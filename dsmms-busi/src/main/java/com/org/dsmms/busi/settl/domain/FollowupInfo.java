package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 随访记录对象 followup_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class FollowupInfo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long followupInfoId;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private String patientId;

    /**
     * 姓名
     */
    @Excel(name = "姓名")
    private String NAME;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String GENDER;

    /**
     * 年龄（岁）
     */
    @Excel(name = "年龄", readConverterExp = "岁=")
    private Long AGE;

    /**
     * 出生日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出生日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date dateOfBirth;

    /**
     * 随访流水号
     */
    @Excel(name = "随访流水号")
    private String followupSn;

    /**
     * 随访方式
     */
    @Excel(name = "随访方式")
    private String followupMethod;

    /**
     * 初治年龄
     */
    @Excel(name = "初治年龄")
    private Long firstTreatAge;

    /**
     * 初治日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "初治日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date firstTreatDatetime;

    /**
     * 随访周期
     */
    @Excel(name = "随访周期")
    private String followupPeriod;

    /**
     * 随访日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "随访日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date followupDatetime;

    /**
     * 随访状态代码
     */
    @Excel(name = "随访状态代码")
    private String followupStatusCode;

    /**
     * 随访状态
     */
    @Excel(name = "随访状态")
    private String followupStatus;

    /**
     * 身体状况
     */
    @Excel(name = "身体状况")
    private String healthStatus;

    /**
     * 死亡日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "死亡日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date deathDatetime;

    /**
     * 死亡原因
     */
    @Excel(name = "死亡原因")
    private String causeOfDeath;

    /**
     * 复发日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "复发日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recurDatetime;

    /**
     * 复发诊断编码
     */
    @Excel(name = "复发诊断编码")
    private String recurDiagCode;

    /**
     * 复发诊断名称
     */
    @Excel(name = "复发诊断名称")
    private String recurDiagName;

    /**
     * 首次复发转移日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "首次复发转移日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date firstRecurMetsDate;

    /**
     * 转移日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "转移日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date metsDatetime;

    /**
     * 转移部位
     */
    @Excel(name = "转移部位")
    private String metsSite;

    /**
     * 转移诊断编码
     */
    @Excel(name = "转移诊断编码")
    private String metsDiagCode;

    /**
     * 转移诊断名称
     */
    @Excel(name = "转移诊断名称")
    private String metsDiagName;

    /**
     * 多原发诊断编码
     */
    @Excel(name = "多原发诊断编码")
    private String mulpriDiagCode;

    /**
     * 多原发诊断名称
     */
    @Excel(name = "多原发诊断名称")
    private String mulpriDiagName;

    /**
     * 随访结论
     */
    @Excel(name = "随访结论")
    private String followupConclusion;

    /**
     * 证件类型
     */
    @Excel(name = "证件类型")
    private String certificateType;

    /**
     * 证件号码
     */
    @Excel(name = "证件号码")
    private String certificateNo;

    /**
     * 现住址
     */
    @Excel(name = "现住址")
    private String currentAddress;

    /**
     * 联系电话
     */
    @Excel(name = "联系电话")
    private String phoneNo;

    /**
     * 联系电话2
     */
    @Excel(name = "联系电话2")
    private String phoneNo2;

    /**
     * 邮箱
     */
    @Excel(name = "邮箱")
    private String EMAIL;

    /**
     * 微信
     */
    @Excel(name = "微信")
    private String WEIXIN;

    /**
     * 紧急联系人1
     */
    @Excel(name = "紧急联系人1")
    private String contactPerson1;

    /**
     * 紧急联系人电话1
     */
    @Excel(name = "紧急联系人电话1")
    private String contactPhoneNo1;

    /**
     * 紧急联系人2
     */
    @Excel(name = "紧急联系人2")
    private String contactPerson2;

    /**
     * 紧急联系人电话2
     */
    @Excel(name = "紧急联系人电话2")
    private String contactPhoneNo2;

    /**
     * 扩展字段1
     */
    @Excel(name = "扩展字段1")
    private String extendData1;

    /**
     * 扩展字段2
     */
    @Excel(name = "扩展字段2")
    private String extendData2;

    /**
     * 不良反应
     */
    @Excel(name = "不良反应")
    private String adverseReaction;

    /**
     * 随访方式
     */
    @Excel(name = "随访方式")
    private String standardFollowupMethod;

    /**
     * 随访状态
     */
    @Excel(name = "随访状态")
    private String standardFollowupStatus;

    /**
     * 复发诊断名称
     */
    @Excel(name = "复发诊断名称")
    private String standardRecurDiagName;

    /**
     * 转移部位
     */
    @Excel(name = "转移部位")
    private String standardMetsSite;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String standardVisitType;

    /**
     * 转移诊断名称
     */
    @Excel(name = "转移诊断名称")
    private String standardMetsDiagName;

    /**
     * 多原发诊断名称
     */
    @Excel(name = "多原发诊断名称")
    private String standardMulpriDiagName;

    /**
     * 证件类型
     */
    @Excel(name = "证件类型")
    private String standardCertificateType;

    /**
     * 现住址
     */
    @Excel(name = "现住址")
    private String standardCurrentAddress;

    /**
     * 不良反应
     */
    @Excel(name = "不良反应")
    private String standardAdverseReaction;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String standardGender;

    /**
     * 随访方式
     */
    @Excel(name = "随访方式")
    private String jsonFollowupMethod;

    /**
     * 随访状态
     */
    @Excel(name = "随访状态")
    private String jsonFollowupStatus;

    /**
     * 复发诊断名称
     */
    @Excel(name = "复发诊断名称")
    private String jsonRecurDiagName;

    /**
     * 转移部位
     */
    @Excel(name = "转移部位")
    private String jsonMetsSite;

    /**
     * 就诊类型
     */
    @Excel(name = "就诊类型")
    private String jsonVisitType;

    /**
     * 转移诊断名称
     */
    @Excel(name = "转移诊断名称")
    private String jsonMetsDiagName;

    /**
     * 多原发诊断名称
     */
    @Excel(name = "多原发诊断名称")
    private String jsonMulpriDiagName;

    /**
     * 证件类型
     */
    @Excel(name = "证件类型")
    private String jsonCertificateType;

    /**
     * 现住址-省
     */
    @Excel(name = "现住址-省")
    private String jsonCurrentAddressProv;

    /**
     * 现住址-市
     */
    @Excel(name = "现住址-市")
    private String jsonCurrentAddressCity;

    /**
     * 现住址-县
     */
    @Excel(name = "现住址-县")
    private String jsonCurrentAddressCountry;

    /**
     * 现住址-详细
     */
    @Excel(name = "现住址-详细")
    private String jsonCurrentAddressDetial;

    /**
     * 不良反应
     */
    @Excel(name = "不良反应")
    private String jsonAdverseReaction;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String jsonGender;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setFollowupInfoId(Long followupInfoId) {
        this.followupInfoId = followupInfoId;
    }

    public Long getFollowupInfoId() {
        return followupInfoId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setNAME(String NAME) {
        this.NAME = NAME;
    }

    public String getNAME() {
        return NAME;
    }

    public void setGENDER(String GENDER) {
        this.GENDER = GENDER;
    }

    public String getGENDER() {
        return GENDER;
    }

    public void setAGE(Long AGE) {
        this.AGE = AGE;
    }

    public Long getAGE() {
        return AGE;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setFollowupSn(String followupSn) {
        this.followupSn = followupSn;
    }

    public String getFollowupSn() {
        return followupSn;
    }

    public void setFollowupMethod(String followupMethod) {
        this.followupMethod = followupMethod;
    }

    public String getFollowupMethod() {
        return followupMethod;
    }

    public void setFirstTreatAge(Long firstTreatAge) {
        this.firstTreatAge = firstTreatAge;
    }

    public Long getFirstTreatAge() {
        return firstTreatAge;
    }

    public void setFirstTreatDatetime(Date firstTreatDatetime) {
        this.firstTreatDatetime = firstTreatDatetime;
    }

    public Date getFirstTreatDatetime() {
        return firstTreatDatetime;
    }

    public void setFollowupPeriod(String followupPeriod) {
        this.followupPeriod = followupPeriod;
    }

    public String getFollowupPeriod() {
        return followupPeriod;
    }

    public void setFollowupDatetime(Date followupDatetime) {
        this.followupDatetime = followupDatetime;
    }

    public Date getFollowupDatetime() {
        return followupDatetime;
    }

    public void setFollowupStatusCode(String followupStatusCode) {
        this.followupStatusCode = followupStatusCode;
    }

    public String getFollowupStatusCode() {
        return followupStatusCode;
    }

    public void setFollowupStatus(String followupStatus) {
        this.followupStatus = followupStatus;
    }

    public String getFollowupStatus() {
        return followupStatus;
    }

    public void setHealthStatus(String healthStatus) {
        this.healthStatus = healthStatus;
    }

    public String getHealthStatus() {
        return healthStatus;
    }

    public void setDeathDatetime(Date deathDatetime) {
        this.deathDatetime = deathDatetime;
    }

    public Date getDeathDatetime() {
        return deathDatetime;
    }

    public void setCauseOfDeath(String causeOfDeath) {
        this.causeOfDeath = causeOfDeath;
    }

    public String getCauseOfDeath() {
        return causeOfDeath;
    }

    public void setRecurDatetime(Date recurDatetime) {
        this.recurDatetime = recurDatetime;
    }

    public Date getRecurDatetime() {
        return recurDatetime;
    }

    public void setRecurDiagCode(String recurDiagCode) {
        this.recurDiagCode = recurDiagCode;
    }

    public String getRecurDiagCode() {
        return recurDiagCode;
    }

    public void setRecurDiagName(String recurDiagName) {
        this.recurDiagName = recurDiagName;
    }

    public String getRecurDiagName() {
        return recurDiagName;
    }

    public void setFirstRecurMetsDate(Date firstRecurMetsDate) {
        this.firstRecurMetsDate = firstRecurMetsDate;
    }

    public Date getFirstRecurMetsDate() {
        return firstRecurMetsDate;
    }

    public void setMetsDatetime(Date metsDatetime) {
        this.metsDatetime = metsDatetime;
    }

    public Date getMetsDatetime() {
        return metsDatetime;
    }

    public void setMetsSite(String metsSite) {
        this.metsSite = metsSite;
    }

    public String getMetsSite() {
        return metsSite;
    }

    public void setMetsDiagCode(String metsDiagCode) {
        this.metsDiagCode = metsDiagCode;
    }

    public String getMetsDiagCode() {
        return metsDiagCode;
    }

    public void setMetsDiagName(String metsDiagName) {
        this.metsDiagName = metsDiagName;
    }

    public String getMetsDiagName() {
        return metsDiagName;
    }

    public void setMulpriDiagCode(String mulpriDiagCode) {
        this.mulpriDiagCode = mulpriDiagCode;
    }

    public String getMulpriDiagCode() {
        return mulpriDiagCode;
    }

    public void setMulpriDiagName(String mulpriDiagName) {
        this.mulpriDiagName = mulpriDiagName;
    }

    public String getMulpriDiagName() {
        return mulpriDiagName;
    }

    public void setFollowupConclusion(String followupConclusion) {
        this.followupConclusion = followupConclusion;
    }

    public String getFollowupConclusion() {
        return followupConclusion;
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

    public void setCurrentAddress(String currentAddress) {
        this.currentAddress = currentAddress;
    }

    public String getCurrentAddress() {
        return currentAddress;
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

    public void setEMAIL(String EMAIL) {
        this.EMAIL = EMAIL;
    }

    public String getEMAIL() {
        return EMAIL;
    }

    public void setWEIXIN(String WEIXIN) {
        this.WEIXIN = WEIXIN;
    }

    public String getWEIXIN() {
        return WEIXIN;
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

    public void setExtendData1(String extendData1) {
        this.extendData1 = extendData1;
    }

    public String getExtendData1() {
        return extendData1;
    }

    public void setExtendData2(String extendData2) {
        this.extendData2 = extendData2;
    }

    public String getExtendData2() {
        return extendData2;
    }

    public void setAdverseReaction(String adverseReaction) {
        this.adverseReaction = adverseReaction;
    }

    public String getAdverseReaction() {
        return adverseReaction;
    }

    public void setStandardFollowupMethod(String standardFollowupMethod) {
        this.standardFollowupMethod = standardFollowupMethod;
    }

    public String getStandardFollowupMethod() {
        return standardFollowupMethod;
    }

    public void setStandardFollowupStatus(String standardFollowupStatus) {
        this.standardFollowupStatus = standardFollowupStatus;
    }

    public String getStandardFollowupStatus() {
        return standardFollowupStatus;
    }

    public void setStandardRecurDiagName(String standardRecurDiagName) {
        this.standardRecurDiagName = standardRecurDiagName;
    }

    public String getStandardRecurDiagName() {
        return standardRecurDiagName;
    }

    public void setStandardMetsSite(String standardMetsSite) {
        this.standardMetsSite = standardMetsSite;
    }

    public String getStandardMetsSite() {
        return standardMetsSite;
    }

    public void setStandardVisitType(String standardVisitType) {
        this.standardVisitType = standardVisitType;
    }

    public String getStandardVisitType() {
        return standardVisitType;
    }

    public void setStandardMetsDiagName(String standardMetsDiagName) {
        this.standardMetsDiagName = standardMetsDiagName;
    }

    public String getStandardMetsDiagName() {
        return standardMetsDiagName;
    }

    public void setStandardMulpriDiagName(String standardMulpriDiagName) {
        this.standardMulpriDiagName = standardMulpriDiagName;
    }

    public String getStandardMulpriDiagName() {
        return standardMulpriDiagName;
    }

    public void setStandardCertificateType(String standardCertificateType) {
        this.standardCertificateType = standardCertificateType;
    }

    public String getStandardCertificateType() {
        return standardCertificateType;
    }

    public void setStandardCurrentAddress(String standardCurrentAddress) {
        this.standardCurrentAddress = standardCurrentAddress;
    }

    public String getStandardCurrentAddress() {
        return standardCurrentAddress;
    }

    public void setStandardAdverseReaction(String standardAdverseReaction) {
        this.standardAdverseReaction = standardAdverseReaction;
    }

    public String getStandardAdverseReaction() {
        return standardAdverseReaction;
    }

    public void setStandardGender(String standardGender) {
        this.standardGender = standardGender;
    }

    public String getStandardGender() {
        return standardGender;
    }

    public void setJsonFollowupMethod(String jsonFollowupMethod) {
        this.jsonFollowupMethod = jsonFollowupMethod;
    }

    public String getJsonFollowupMethod() {
        return jsonFollowupMethod;
    }

    public void setJsonFollowupStatus(String jsonFollowupStatus) {
        this.jsonFollowupStatus = jsonFollowupStatus;
    }

    public String getJsonFollowupStatus() {
        return jsonFollowupStatus;
    }

    public void setJsonRecurDiagName(String jsonRecurDiagName) {
        this.jsonRecurDiagName = jsonRecurDiagName;
    }

    public String getJsonRecurDiagName() {
        return jsonRecurDiagName;
    }

    public void setJsonMetsSite(String jsonMetsSite) {
        this.jsonMetsSite = jsonMetsSite;
    }

    public String getJsonMetsSite() {
        return jsonMetsSite;
    }

    public void setJsonVisitType(String jsonVisitType) {
        this.jsonVisitType = jsonVisitType;
    }

    public String getJsonVisitType() {
        return jsonVisitType;
    }

    public void setJsonMetsDiagName(String jsonMetsDiagName) {
        this.jsonMetsDiagName = jsonMetsDiagName;
    }

    public String getJsonMetsDiagName() {
        return jsonMetsDiagName;
    }

    public void setJsonMulpriDiagName(String jsonMulpriDiagName) {
        this.jsonMulpriDiagName = jsonMulpriDiagName;
    }

    public String getJsonMulpriDiagName() {
        return jsonMulpriDiagName;
    }

    public void setJsonCertificateType(String jsonCertificateType) {
        this.jsonCertificateType = jsonCertificateType;
    }

    public String getJsonCertificateType() {
        return jsonCertificateType;
    }

    public void setJsonCurrentAddressProv(String jsonCurrentAddressProv) {
        this.jsonCurrentAddressProv = jsonCurrentAddressProv;
    }

    public String getJsonCurrentAddressProv() {
        return jsonCurrentAddressProv;
    }

    public void setJsonCurrentAddressCity(String jsonCurrentAddressCity) {
        this.jsonCurrentAddressCity = jsonCurrentAddressCity;
    }

    public String getJsonCurrentAddressCity() {
        return jsonCurrentAddressCity;
    }

    public void setJsonCurrentAddressCountry(String jsonCurrentAddressCountry) {
        this.jsonCurrentAddressCountry = jsonCurrentAddressCountry;
    }

    public String getJsonCurrentAddressCountry() {
        return jsonCurrentAddressCountry;
    }

    public void setJsonCurrentAddressDetial(String jsonCurrentAddressDetial) {
        this.jsonCurrentAddressDetial = jsonCurrentAddressDetial;
    }

    public String getJsonCurrentAddressDetial() {
        return jsonCurrentAddressDetial;
    }

    public void setJsonAdverseReaction(String jsonAdverseReaction) {
        this.jsonAdverseReaction = jsonAdverseReaction;
    }

    public String getJsonAdverseReaction() {
        return jsonAdverseReaction;
    }

    public void setJsonGender(String jsonGender) {
        this.jsonGender = jsonGender;
    }

    public String getJsonGender() {
        return jsonGender;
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
                .append("followupInfoId", getFollowupInfoId())
                .append("patientId", getPatientId())
                .append("NAME", getNAME())
                .append("GENDER", getGENDER())
                .append("AGE", getAGE())
                .append("dateOfBirth", getDateOfBirth())
                .append("followupSn", getFollowupSn())
                .append("followupMethod", getFollowupMethod())
                .append("firstTreatAge", getFirstTreatAge())
                .append("firstTreatDatetime", getFirstTreatDatetime())
                .append("followupPeriod", getFollowupPeriod())
                .append("followupDatetime", getFollowupDatetime())
                .append("followupStatusCode", getFollowupStatusCode())
                .append("followupStatus", getFollowupStatus())
                .append("healthStatus", getHealthStatus())
                .append("deathDatetime", getDeathDatetime())
                .append("causeOfDeath", getCauseOfDeath())
                .append("recurDatetime", getRecurDatetime())
                .append("recurDiagCode", getRecurDiagCode())
                .append("recurDiagName", getRecurDiagName())
                .append("firstRecurMetsDate", getFirstRecurMetsDate())
                .append("metsDatetime", getMetsDatetime())
                .append("metsSite", getMetsSite())
                .append("metsDiagCode", getMetsDiagCode())
                .append("metsDiagName", getMetsDiagName())
                .append("mulpriDiagCode", getMulpriDiagCode())
                .append("mulpriDiagName", getMulpriDiagName())
                .append("followupConclusion", getFollowupConclusion())
                .append("certificateType", getCertificateType())
                .append("certificateNo", getCertificateNo())
                .append("currentAddress", getCurrentAddress())
                .append("phoneNo", getPhoneNo())
                .append("phoneNo2", getPhoneNo2())
                .append("EMAIL", getEMAIL())
                .append("WEIXIN", getWEIXIN())
                .append("contactPerson1", getContactPerson1())
                .append("contactPhoneNo1", getContactPhoneNo1())
                .append("contactPerson2", getContactPerson2())
                .append("contactPhoneNo2", getContactPhoneNo2())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("adverseReaction", getAdverseReaction())
                .append("standardFollowupMethod", getStandardFollowupMethod())
                .append("standardFollowupStatus", getStandardFollowupStatus())
                .append("standardRecurDiagName", getStandardRecurDiagName())
                .append("standardMetsSite", getStandardMetsSite())
                .append("standardVisitType", getStandardVisitType())
                .append("standardMetsDiagName", getStandardMetsDiagName())
                .append("standardMulpriDiagName", getStandardMulpriDiagName())
                .append("standardCertificateType", getStandardCertificateType())
                .append("standardCurrentAddress", getStandardCurrentAddress())
                .append("standardAdverseReaction", getStandardAdverseReaction())
                .append("standardGender", getStandardGender())
                .append("jsonFollowupMethod", getJsonFollowupMethod())
                .append("jsonFollowupStatus", getJsonFollowupStatus())
                .append("jsonRecurDiagName", getJsonRecurDiagName())
                .append("jsonMetsSite", getJsonMetsSite())
                .append("jsonVisitType", getJsonVisitType())
                .append("jsonMetsDiagName", getJsonMetsDiagName())
                .append("jsonMulpriDiagName", getJsonMulpriDiagName())
                .append("jsonCertificateType", getJsonCertificateType())
                .append("jsonCurrentAddressProv", getJsonCurrentAddressProv())
                .append("jsonCurrentAddressCity", getJsonCurrentAddressCity())
                .append("jsonCurrentAddressCountry", getJsonCurrentAddressCountry())
                .append("jsonCurrentAddressDetial", getJsonCurrentAddressDetial())
                .append("jsonAdverseReaction", getJsonAdverseReaction())
                .append("jsonGender", getJsonGender())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

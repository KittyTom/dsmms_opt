package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页病人信息对象 mdedrecords_patient
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsPatient extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long mdedrecordsPatientId;

    /**
     * 病案首页基本信息表主键
     */
    @Excel(name = "病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 记录就诊记录号，住院流水号
     */
    @Excel(name = "记录就诊记录号，住院流水号")
    private String AAZ217;

    /**
     * 住院次数,A49
     */
    @Excel(name = "住院次数,A49")
    private Long inHospTimes;

    /**
     * 健康卡ID,A47
     */
    @Excel(name = "健康卡ID,A47")
    private String healthCardId;

    /**
     * 健康卡号
     */
    @Excel(name = "健康卡号")
    private String healthCardNo;

    /**
     * 医疗付费方式,A46C
     */
    @Excel(name = "医疗付费方式,A46C")
    private String payMode;

    /**
     * 医疗付费方式编码,A46C
     */
    @Excel(name = "医疗付费方式编码,A46C")
    private String payModeCode;

    /**
     * 姓名,A11
     */
    @Excel(name = "姓名,A11")
    private String patientName;

    /**
     * 性别,A12C
     */
    @Excel(name = "性别,A12C")
    private String GENDER;

    /**
     * 出生日期,A13
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出生日期,A13", width = 30, dateFormat = "yyyy-MM-dd")
    private Date BIRTHDAY;

    /**
     * 年龄（岁）,A14
     */
    @Excel(name = "年龄", readConverterExp = "岁=")
    private Long AGE;

    /**
     * 国籍,A15C
     */
    @Excel(name = "国籍,A15C")
    private String NATIONALITY;

    /**
     * 婚姻,A21C
     */
    @Excel(name = "婚姻,A21C")
    private String MARRIAGE;

    /**
     * 职业,A38C
     */
    @Excel(name = "职业,A38C")
    private String OCCUPATION;

    /**
     * 民族,A19C
     */
    @Excel(name = "民族,A19C")
    private String NATION;

    /**
     * 民族编码,A19C
     */
    @Excel(name = "民族编码,A19C")
    private String nationCode;

    /**
     * 证件类别,A20N
     */
    @Excel(name = "证件类别,A20N")
    private String certType;

    /**
     * 证件号码,A20
     */
    @Excel(name = "证件号码,A20")
    private String certNumber;

    /**
     * 出生地址,A22
     */
    @Excel(name = "出生地址,A22")
    private String birthAddr;

    /**
     * 籍贯省（自治区、直辖市）,A23C
     */
    @Excel(name = "籍贯省", readConverterExp = "自=治区、直辖市")
    private String nativeProvince;

    /**
     * 户口地址,A24
     */
    @Excel(name = "户口地址,A24")
    private String residentAddr;

    /**
     * 户口地址邮政编码,A25C
     */
    @Excel(name = "户口地址邮政编码,A25C")
    private String residentPostCode;

    /**
     * 现住址,A26
     */
    @Excel(name = "现住址,A26")
    private String liveAddr;

    /**
     * 现住址电话,A27
     */
    @Excel(name = "现住址电话,A27")
    private String livePhone;

    /**
     * 现住址邮政编码,A28C
     */
    @Excel(name = "现住址邮政编码,A28C")
    private String livePostCode;

    /**
     * 工作单位及地址,A29
     */
    @Excel(name = "工作单位及地址,A29")
    private String workUnitAddr;

    /**
     * 工作单位电话,A30
     */
    @Excel(name = "工作单位电话,A30")
    private String workUnitPhone;

    /**
     * 工作单位邮政编码,A31C
     */
    @Excel(name = "工作单位邮政编码,A31C")
    private String workUnitPostCode;

    /**
     * 联系人姓名,A32
     */
    @Excel(name = "联系人姓名,A32")
    private String contactName;

    /**
     * 联系人关系,A33C
     */
    @Excel(name = "联系人关系,A33C")
    private String contactRel;

    /**
     * 联系人地址,A34
     */
    @Excel(name = "联系人地址,A34")
    private String contactAddr;

    /**
     * 联系人电话
     */
    @Excel(name = "联系人电话")
    private String contactPhone;

    /**
     * 有无药物过敏,C24C
     */
    @Excel(name = "有无药物过敏,C24C")
    private String ALLERGIES;

    /**
     * 过敏药物名称
     */
    @Excel(name = "过敏药物名称")
    private String allergiesMedicine;

    /**
     * 死亡患者尸检,C34C
     */
    @Excel(name = "死亡患者尸检,C34C")
    private String AUTOPSY;

    /**
     * ABO血型,C26C
     */
    @Excel(name = "ABO血型,C26C")
    private String aboBloodType;

    /**
     * ABO血型,C26C
     */
    @Excel(name = "ABO血型,C26C")
    private String aboBloodCode;

    /**
     * RH血型,C27C
     */
    @Excel(name = "RH血型,C27C")
    private String rhBloodType;

    /**
     * RH血型,C27C
     */
    @Excel(name = "RH血型,C27C")
    private String rhBloodCode;

    public void setMdedrecordsPatientId(Long mdedrecordsPatientId) {
        this.mdedrecordsPatientId = mdedrecordsPatientId;
    }

    public Long getMdedrecordsPatientId() {
        return mdedrecordsPatientId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setAAZ217(String AAZ217) {
        this.AAZ217 = AAZ217;
    }

    public String getAAZ217() {
        return AAZ217;
    }

    public void setInHospTimes(Long inHospTimes) {
        this.inHospTimes = inHospTimes;
    }

    public Long getInHospTimes() {
        return inHospTimes;
    }

    public void setHealthCardId(String healthCardId) {
        this.healthCardId = healthCardId;
    }

    public String getHealthCardId() {
        return healthCardId;
    }

    public void setHealthCardNo(String healthCardNo) {
        this.healthCardNo = healthCardNo;
    }

    public String getHealthCardNo() {
        return healthCardNo;
    }

    public void setPayMode(String payMode) {
        this.payMode = payMode;
    }

    public String getPayMode() {
        return payMode;
    }

    public void setPayModeCode(String payModeCode) {
        this.payModeCode = payModeCode;
    }

    public String getPayModeCode() {
        return payModeCode;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setGENDER(String GENDER) {
        this.GENDER = GENDER;
    }

    public String getGENDER() {
        return GENDER;
    }

    public void setBIRTHDAY(Date BIRTHDAY) {
        this.BIRTHDAY = BIRTHDAY;
    }

    public Date getBIRTHDAY() {
        return BIRTHDAY;
    }

    public void setAGE(Long AGE) {
        this.AGE = AGE;
    }

    public Long getAGE() {
        return AGE;
    }

    public void setNATIONALITY(String NATIONALITY) {
        this.NATIONALITY = NATIONALITY;
    }

    public String getNATIONALITY() {
        return NATIONALITY;
    }

    public void setMARRIAGE(String MARRIAGE) {
        this.MARRIAGE = MARRIAGE;
    }

    public String getMARRIAGE() {
        return MARRIAGE;
    }

    public void setOCCUPATION(String OCCUPATION) {
        this.OCCUPATION = OCCUPATION;
    }

    public String getOCCUPATION() {
        return OCCUPATION;
    }

    public void setNATION(String NATION) {
        this.NATION = NATION;
    }

    public String getNATION() {
        return NATION;
    }

    public void setNationCode(String nationCode) {
        this.nationCode = nationCode;
    }

    public String getNationCode() {
        return nationCode;
    }

    public void setCertType(String certType) {
        this.certType = certType;
    }

    public String getCertType() {
        return certType;
    }

    public void setCertNumber(String certNumber) {
        this.certNumber = certNumber;
    }

    public String getCertNumber() {
        return certNumber;
    }

    public void setBirthAddr(String birthAddr) {
        this.birthAddr = birthAddr;
    }

    public String getBirthAddr() {
        return birthAddr;
    }

    public void setNativeProvince(String nativeProvince) {
        this.nativeProvince = nativeProvince;
    }

    public String getNativeProvince() {
        return nativeProvince;
    }

    public void setResidentAddr(String residentAddr) {
        this.residentAddr = residentAddr;
    }

    public String getResidentAddr() {
        return residentAddr;
    }

    public void setResidentPostCode(String residentPostCode) {
        this.residentPostCode = residentPostCode;
    }

    public String getResidentPostCode() {
        return residentPostCode;
    }

    public void setLiveAddr(String liveAddr) {
        this.liveAddr = liveAddr;
    }

    public String getLiveAddr() {
        return liveAddr;
    }

    public void setLivePhone(String livePhone) {
        this.livePhone = livePhone;
    }

    public String getLivePhone() {
        return livePhone;
    }

    public void setLivePostCode(String livePostCode) {
        this.livePostCode = livePostCode;
    }

    public String getLivePostCode() {
        return livePostCode;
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

    public void setContactName(String contactName) {
        this.contactName = contactName;
    }

    public String getContactName() {
        return contactName;
    }

    public void setContactRel(String contactRel) {
        this.contactRel = contactRel;
    }

    public String getContactRel() {
        return contactRel;
    }

    public void setContactAddr(String contactAddr) {
        this.contactAddr = contactAddr;
    }

    public String getContactAddr() {
        return contactAddr;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setALLERGIES(String ALLERGIES) {
        this.ALLERGIES = ALLERGIES;
    }

    public String getALLERGIES() {
        return ALLERGIES;
    }

    public void setAllergiesMedicine(String allergiesMedicine) {
        this.allergiesMedicine = allergiesMedicine;
    }

    public String getAllergiesMedicine() {
        return allergiesMedicine;
    }

    public void setAUTOPSY(String AUTOPSY) {
        this.AUTOPSY = AUTOPSY;
    }

    public String getAUTOPSY() {
        return AUTOPSY;
    }

    public void setAboBloodType(String aboBloodType) {
        this.aboBloodType = aboBloodType;
    }

    public String getAboBloodType() {
        return aboBloodType;
    }

    public void setAboBloodCode(String aboBloodCode) {
        this.aboBloodCode = aboBloodCode;
    }

    public String getAboBloodCode() {
        return aboBloodCode;
    }

    public void setRhBloodType(String rhBloodType) {
        this.rhBloodType = rhBloodType;
    }

    public String getRhBloodType() {
        return rhBloodType;
    }

    public void setRhBloodCode(String rhBloodCode) {
        this.rhBloodCode = rhBloodCode;
    }

    public String getRhBloodCode() {
        return rhBloodCode;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsPatientId", getMdedrecordsPatientId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("AAZ217", getAAZ217())
                .append("inHospTimes", getInHospTimes())
                .append("healthCardId", getHealthCardId())
                .append("healthCardNo", getHealthCardNo())
                .append("payMode", getPayMode())
                .append("payModeCode", getPayModeCode())
                .append("patientName", getPatientName())
                .append("GENDER", getGENDER())
                .append("BIRTHDAY", getBIRTHDAY())
                .append("AGE", getAGE())
                .append("NATIONALITY", getNATIONALITY())
                .append("MARRIAGE", getMARRIAGE())
                .append("OCCUPATION", getOCCUPATION())
                .append("NATION", getNATION())
                .append("nationCode", getNationCode())
                .append("certType", getCertType())
                .append("certNumber", getCertNumber())
                .append("birthAddr", getBirthAddr())
                .append("nativeProvince", getNativeProvince())
                .append("residentAddr", getResidentAddr())
                .append("residentPostCode", getResidentPostCode())
                .append("liveAddr", getLiveAddr())
                .append("livePhone", getLivePhone())
                .append("livePostCode", getLivePostCode())
                .append("workUnitAddr", getWorkUnitAddr())
                .append("workUnitPhone", getWorkUnitPhone())
                .append("workUnitPostCode", getWorkUnitPostCode())
                .append("contactName", getContactName())
                .append("contactRel", getContactRel())
                .append("contactAddr", getContactAddr())
                .append("contactPhone", getContactPhone())
                .append("ALLERGIES", getALLERGIES())
                .append("allergiesMedicine", getAllergiesMedicine())
                .append("AUTOPSY", getAUTOPSY())
                .append("aboBloodType", getAboBloodType())
                .append("aboBloodCode", getAboBloodCode())
                .append("rhBloodType", getRhBloodType())
                .append("rhBloodCode", getRhBloodCode())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}

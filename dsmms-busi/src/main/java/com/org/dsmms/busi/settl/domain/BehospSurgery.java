package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 住院手术记录信息对象 behosp_surgery
 *
 * @author Captain
 * @date 2022-11-06
 */
public class BehospSurgery extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long behospSurgeryId;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private String patientId;

    /**
     * 单次就诊唯一标识号(与b02_1强关联)
     */
    @Excel(name = "单次就诊唯一标识号(与b02_1强关联)")
    private String visitSn;

    /**
     * 病案号
     */
    @Excel(name = "病案号")
    private String medicalRecordNo;

    /**
     * 住院号
     */
    @Excel(name = "住院号")
    private String inpatientNo;

    /**
     * 住院次数
     */
    @Excel(name = "住院次数")
    private String hospitalizationTimes;

    /**
     * 手术记录流水号
     */
    @Excel(name = "手术记录流水号")
    private String recordSn;

    /**
     * 手术记录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "手术记录时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date recordDatetime;

    /**
     * 主刀医生代码
     */
    @Excel(name = "主刀医生代码")
    private String surgeonNo;

    /**
     * 医师职称名称
     */
    @Excel(name = "医师职称名称")
    private String technicalTitle;

    /**
     * 医师职务名称
     */
    @Excel(name = "医师职务名称")
    private String jobTitle;

    /**
     * 手术执行科室编号
     */
    @Excel(name = "手术执行科室编号")
    private String executiveDeptCode;

    /**
     * 手术执行科室名称
     */
    @Excel(name = "手术执行科室名称")
    private String executiveDeptName;

    /**
     * 手术编码
     */
    @Excel(name = "手术编码")
    private String surgeryCode;

    /**
     * 手术名称
     */
    @Excel(name = "手术名称")
    private String surgeryName;

    /**
     * 手术开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "手术开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDatetime;

    /**
     * 手术结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "手术结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date finishDatetime;

    /**
     * 切口类型
     */
    @Excel(name = "切口类型")
    private String incisionType;

    /**
     * 切口类型编码
     */
    @Excel(name = "切口类型编码")
    private String operationIncisionClass;

    /**
     * 手术级别编码
     */
    @Excel(name = "手术级别编码")
    private String operationLevel;

    /**
     * 手术级别
     */
    @Excel(name = "手术级别")
    private String surgeryLevel;

    /**
     * 手术入路
     */
    @Excel(name = "手术入路")
    private String surgicalApproach;

    /**
     * 是否预防性使用抗生素
     */
    @Excel(name = "是否预防性使用抗生素")
    private String preventiveAntibioticMark;

    /**
     * 手术过程描述
     */
    @Excel(name = "手术过程描述")
    private String proceduresDescription;

    /**
     * 麻醉医师代码
     */
    @Excel(name = "麻醉医师代码")
    private String asaSurgeonNo;

    /**
     * 麻醉医师职称名称
     */
    @Excel(name = "麻醉医师职称名称")
    private String asaTechnicalTitle;

    /**
     * 麻醉医师职务名称
     */
    @Excel(name = "麻醉医师职务名称")
    private String asaJobTitle;

    /**
     * 麻醉方式代码
     */
    @Excel(name = "麻醉方式代码")
    private String anesthesiaTypeCode;

    /**
     * 麻醉方式
     */
    @Excel(name = "麻醉方式")
    private String anesthesiaType;

    /**
     * 麻醉评分
     */
    @Excel(name = "麻醉评分")
    private String asaPhysicalStatus;

    /**
     * 麻醉开始时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "麻醉开始时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date anesthesiaStartTime;

    /**
     * 麻醉结束时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "麻醉结束时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date anesthesiaEndTime;

    /**
     * 总入量（ml）
     */
    @Excel(name = "总入量", readConverterExp = "m=l")
    private String intakeVolume;

    /**
     * 总出量（ml）
     */
    @Excel(name = "总出量", readConverterExp = "m=l")
    private String outputVolume;

    /**
     * 输血血型-ABO
     */
    @Excel(name = "输血血型-ABO")
    private String bloodTransAbo;

    /**
     * 输血血型-Rh
     */
    @Excel(name = "输血血型-Rh")
    private String bloodTransRh;

    /**
     * 输血成份类型代码
     */
    @Excel(name = "输血成份类型代码")
    private String bloodTransComponentCode;

    /**
     * 输血成份类型
     */
    @Excel(name = "输血成份类型")
    private String bloodTransComponent;

    /**
     * 输血量（ml）
     */
    @Excel(name = "输血量", readConverterExp = "m=l")
    private String bloodTransVolume;

    /**
     * 出血量（ml）
     */
    @Excel(name = "出血量", readConverterExp = "m=l")
    private String bloodLossVolume;

    /**
     * 尿量（ml）
     */
    @Excel(name = "尿量", readConverterExp = "m=l")
    private String urineVolume;

    /**
     * 手术医师姓名
     */
    @Excel(name = "手术医师姓名")
    private String operationDoctorName;

    /**
     * 手术医师I助编码
     */
    @Excel(name = "手术医师I助编码")
    private String firstOperdoctorcode;

    /**
     * 手术医师I助姓名
     */
    @Excel(name = "手术医师I助姓名")
    private String firstOperdoctorname;

    /**
     * 手术医师II助编码
     */
    @Excel(name = "手术医师II助编码")
    private String secondOperdoctorcode;

    /**
     * 手术医师II助姓名
     */
    @Excel(name = "手术医师II助姓名")
    private String secondOperdoctorname;

    /**
     * 麻醉师姓名
     */
    @Excel(name = "麻醉师姓名")
    private String anesthesiologistName;

    /**
     * 手术并发症编码
     */
    @Excel(name = "手术并发症编码")
    private String complicationCode;

    /**
     * 手术并发症名称
     */
    @Excel(name = "手术并发症名称")
    private String complicationName;

    /**
     * 手术记录医师编码
     */
    @Excel(name = "手术记录医师编码")
    private String recordDoctorCode;

    /**
     * 手术记录医师名字
     */
    @Excel(name = "手术记录医师名字")
    private String recordDoctorName;

    /**
     * 是否有手术并发症(0否，1是)
     */
    @Excel(name = "是否有手术并发症(0否，1是)")
    private String isComplication;

    /**
     * 参考手术切口愈合等级字典
     */
    @Excel(name = "参考手术切口愈合等级字典")
    private String operationHealClass;

    /**
     * 指本条记录的是第几个手术
     */
    @Excel(name = "指本条记录的是第几个手术")
    private String operationNo;

    /**
     * 主次标识，0-非主手术；1-主手术;一次手术记录，有且只有一个主手术
     */
    @Excel(name = "主次标识，0-非主手术；1-主手术;一次手术记录，有且只有一个主手术")
    private String isMajorIden;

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
     * 记录状态
     */
    @Excel(name = "记录状态")
    private Integer statusCd;

    /**
     * 手术执行科室名称
     */
    @Excel(name = "手术执行科室名称")
    private String standardExecutiveDeptName;

    /**
     * 手术名称
     */
    @Excel(name = "手术名称")
    private String standardSurgeryName;

    /**
     * 切口类型
     */
    @Excel(name = "切口类型")
    private String standardIncisionType;

    /**
     * 手术级别
     */
    @Excel(name = "手术级别")
    private String standardSurgeryLevel;

    /**
     * 手术入路
     */
    @Excel(name = "手术入路")
    private String standardSurgicalApproach;

    /**
     * 麻醉方式
     */
    @Excel(name = "麻醉方式")
    private String standardAnesthesiaType;

    /**
     * 麻醉评分
     */
    @Excel(name = "麻醉评分")
    private String standardAsaPhysicalStatus;

    /**
     * 输血血型-ABO
     */
    @Excel(name = "输血血型-ABO")
    private String standardBloodTransAbo;

    /**
     * 输血血型-Rh
     */
    @Excel(name = "输血血型-Rh")
    private String standardBloodTransRh;

    /**
     * 输血成份类型
     */
    @Excel(name = "输血成份类型")
    private String standardBloodTransComponent;

    /**
     * 手术执行科室名称
     */
    @Excel(name = "手术执行科室名称")
    private String jsonExecutiveDeptName;

    /**
     * 切口类型
     */
    @Excel(name = "切口类型")
    private String jsonIncisionType;

    /**
     * 手术级别
     */
    @Excel(name = "手术级别")
    private String jsonSurgeryLevel;

    /**
     * 手术入路
     */
    @Excel(name = "手术入路")
    private String jsonSurgicalApproach;

    /**
     * 麻醉方式
     */
    @Excel(name = "麻醉方式")
    private String jsonAnesthesiaType;

    /**
     * 麻醉评分
     */
    @Excel(name = "麻醉评分")
    private String jsonAsaPhysicalStatus;

    /**
     * 输血血型-ABO
     */
    @Excel(name = "输血血型-ABO")
    private String jsonBloodTransAbo;

    /**
     * 输血血型-Rh
     */
    @Excel(name = "输血血型-Rh")
    private String jsonBloodTransRh;

    /**
     * 输血成份类型
     */
    @Excel(name = "输血成份类型")
    private String jsonBloodTransComponent;

    /**
     * 数据唯一标识
     */
    @Excel(name = "数据唯一标识")
    private String yyId;

    public void setBehospSurgeryId(Long behospSurgeryId) {
        this.behospSurgeryId = behospSurgeryId;
    }

    public Long getBehospSurgeryId() {
        return behospSurgeryId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setVisitSn(String visitSn) {
        this.visitSn = visitSn;
    }

    public String getVisitSn() {
        return visitSn;
    }

    public void setMedicalRecordNo(String medicalRecordNo) {
        this.medicalRecordNo = medicalRecordNo;
    }

    public String getMedicalRecordNo() {
        return medicalRecordNo;
    }

    public void setInpatientNo(String inpatientNo) {
        this.inpatientNo = inpatientNo;
    }

    public String getInpatientNo() {
        return inpatientNo;
    }

    public void setHospitalizationTimes(String hospitalizationTimes) {
        this.hospitalizationTimes = hospitalizationTimes;
    }

    public String getHospitalizationTimes() {
        return hospitalizationTimes;
    }

    public void setRecordSn(String recordSn) {
        this.recordSn = recordSn;
    }

    public String getRecordSn() {
        return recordSn;
    }

    public void setRecordDatetime(Date recordDatetime) {
        this.recordDatetime = recordDatetime;
    }

    public Date getRecordDatetime() {
        return recordDatetime;
    }

    public void setSurgeonNo(String surgeonNo) {
        this.surgeonNo = surgeonNo;
    }

    public String getSurgeonNo() {
        return surgeonNo;
    }

    public void setTechnicalTitle(String technicalTitle) {
        this.technicalTitle = technicalTitle;
    }

    public String getTechnicalTitle() {
        return technicalTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setExecutiveDeptCode(String executiveDeptCode) {
        this.executiveDeptCode = executiveDeptCode;
    }

    public String getExecutiveDeptCode() {
        return executiveDeptCode;
    }

    public void setExecutiveDeptName(String executiveDeptName) {
        this.executiveDeptName = executiveDeptName;
    }

    public String getExecutiveDeptName() {
        return executiveDeptName;
    }

    public void setSurgeryCode(String surgeryCode) {
        this.surgeryCode = surgeryCode;
    }

    public String getSurgeryCode() {
        return surgeryCode;
    }

    public void setSurgeryName(String surgeryName) {
        this.surgeryName = surgeryName;
    }

    public String getSurgeryName() {
        return surgeryName;
    }

    public void setStartDatetime(Date startDatetime) {
        this.startDatetime = startDatetime;
    }

    public Date getStartDatetime() {
        return startDatetime;
    }

    public void setFinishDatetime(Date finishDatetime) {
        this.finishDatetime = finishDatetime;
    }

    public Date getFinishDatetime() {
        return finishDatetime;
    }

    public void setIncisionType(String incisionType) {
        this.incisionType = incisionType;
    }

    public String getIncisionType() {
        return incisionType;
    }

    public void setOperationIncisionClass(String operationIncisionClass) {
        this.operationIncisionClass = operationIncisionClass;
    }

    public String getOperationIncisionClass() {
        return operationIncisionClass;
    }

    public void setOperationLevel(String operationLevel) {
        this.operationLevel = operationLevel;
    }

    public String getOperationLevel() {
        return operationLevel;
    }

    public void setSurgeryLevel(String surgeryLevel) {
        this.surgeryLevel = surgeryLevel;
    }

    public String getSurgeryLevel() {
        return surgeryLevel;
    }

    public void setSurgicalApproach(String surgicalApproach) {
        this.surgicalApproach = surgicalApproach;
    }

    public String getSurgicalApproach() {
        return surgicalApproach;
    }

    public void setPreventiveAntibioticMark(String preventiveAntibioticMark) {
        this.preventiveAntibioticMark = preventiveAntibioticMark;
    }

    public String getPreventiveAntibioticMark() {
        return preventiveAntibioticMark;
    }

    public void setProceduresDescription(String proceduresDescription) {
        this.proceduresDescription = proceduresDescription;
    }

    public String getProceduresDescription() {
        return proceduresDescription;
    }

    public void setAsaSurgeonNo(String asaSurgeonNo) {
        this.asaSurgeonNo = asaSurgeonNo;
    }

    public String getAsaSurgeonNo() {
        return asaSurgeonNo;
    }

    public void setAsaTechnicalTitle(String asaTechnicalTitle) {
        this.asaTechnicalTitle = asaTechnicalTitle;
    }

    public String getAsaTechnicalTitle() {
        return asaTechnicalTitle;
    }

    public void setAsaJobTitle(String asaJobTitle) {
        this.asaJobTitle = asaJobTitle;
    }

    public String getAsaJobTitle() {
        return asaJobTitle;
    }

    public void setAnesthesiaTypeCode(String anesthesiaTypeCode) {
        this.anesthesiaTypeCode = anesthesiaTypeCode;
    }

    public String getAnesthesiaTypeCode() {
        return anesthesiaTypeCode;
    }

    public void setAnesthesiaType(String anesthesiaType) {
        this.anesthesiaType = anesthesiaType;
    }

    public String getAnesthesiaType() {
        return anesthesiaType;
    }

    public void setAsaPhysicalStatus(String asaPhysicalStatus) {
        this.asaPhysicalStatus = asaPhysicalStatus;
    }

    public String getAsaPhysicalStatus() {
        return asaPhysicalStatus;
    }

    public void setAnesthesiaStartTime(Date anesthesiaStartTime) {
        this.anesthesiaStartTime = anesthesiaStartTime;
    }

    public Date getAnesthesiaStartTime() {
        return anesthesiaStartTime;
    }

    public void setAnesthesiaEndTime(Date anesthesiaEndTime) {
        this.anesthesiaEndTime = anesthesiaEndTime;
    }

    public Date getAnesthesiaEndTime() {
        return anesthesiaEndTime;
    }

    public void setIntakeVolume(String intakeVolume) {
        this.intakeVolume = intakeVolume;
    }

    public String getIntakeVolume() {
        return intakeVolume;
    }

    public void setOutputVolume(String outputVolume) {
        this.outputVolume = outputVolume;
    }

    public String getOutputVolume() {
        return outputVolume;
    }

    public void setBloodTransAbo(String bloodTransAbo) {
        this.bloodTransAbo = bloodTransAbo;
    }

    public String getBloodTransAbo() {
        return bloodTransAbo;
    }

    public void setBloodTransRh(String bloodTransRh) {
        this.bloodTransRh = bloodTransRh;
    }

    public String getBloodTransRh() {
        return bloodTransRh;
    }

    public void setBloodTransComponentCode(String bloodTransComponentCode) {
        this.bloodTransComponentCode = bloodTransComponentCode;
    }

    public String getBloodTransComponentCode() {
        return bloodTransComponentCode;
    }

    public void setBloodTransComponent(String bloodTransComponent) {
        this.bloodTransComponent = bloodTransComponent;
    }

    public String getBloodTransComponent() {
        return bloodTransComponent;
    }

    public void setBloodTransVolume(String bloodTransVolume) {
        this.bloodTransVolume = bloodTransVolume;
    }

    public String getBloodTransVolume() {
        return bloodTransVolume;
    }

    public void setBloodLossVolume(String bloodLossVolume) {
        this.bloodLossVolume = bloodLossVolume;
    }

    public String getBloodLossVolume() {
        return bloodLossVolume;
    }

    public void setUrineVolume(String urineVolume) {
        this.urineVolume = urineVolume;
    }

    public String getUrineVolume() {
        return urineVolume;
    }

    public void setOperationDoctorName(String operationDoctorName) {
        this.operationDoctorName = operationDoctorName;
    }

    public String getOperationDoctorName() {
        return operationDoctorName;
    }

    public void setFirstOperdoctorcode(String firstOperdoctorcode) {
        this.firstOperdoctorcode = firstOperdoctorcode;
    }

    public String getFirstOperdoctorcode() {
        return firstOperdoctorcode;
    }

    public void setFirstOperdoctorname(String firstOperdoctorname) {
        this.firstOperdoctorname = firstOperdoctorname;
    }

    public String getFirstOperdoctorname() {
        return firstOperdoctorname;
    }

    public void setSecondOperdoctorcode(String secondOperdoctorcode) {
        this.secondOperdoctorcode = secondOperdoctorcode;
    }

    public String getSecondOperdoctorcode() {
        return secondOperdoctorcode;
    }

    public void setSecondOperdoctorname(String secondOperdoctorname) {
        this.secondOperdoctorname = secondOperdoctorname;
    }

    public String getSecondOperdoctorname() {
        return secondOperdoctorname;
    }

    public void setAnesthesiologistName(String anesthesiologistName) {
        this.anesthesiologistName = anesthesiologistName;
    }

    public String getAnesthesiologistName() {
        return anesthesiologistName;
    }

    public void setComplicationCode(String complicationCode) {
        this.complicationCode = complicationCode;
    }

    public String getComplicationCode() {
        return complicationCode;
    }

    public void setComplicationName(String complicationName) {
        this.complicationName = complicationName;
    }

    public String getComplicationName() {
        return complicationName;
    }

    public void setRecordDoctorCode(String recordDoctorCode) {
        this.recordDoctorCode = recordDoctorCode;
    }

    public String getRecordDoctorCode() {
        return recordDoctorCode;
    }

    public void setRecordDoctorName(String recordDoctorName) {
        this.recordDoctorName = recordDoctorName;
    }

    public String getRecordDoctorName() {
        return recordDoctorName;
    }

    public void setIsComplication(String isComplication) {
        this.isComplication = isComplication;
    }

    public String getIsComplication() {
        return isComplication;
    }

    public void setOperationHealClass(String operationHealClass) {
        this.operationHealClass = operationHealClass;
    }

    public String getOperationHealClass() {
        return operationHealClass;
    }

    public void setOperationNo(String operationNo) {
        this.operationNo = operationNo;
    }

    public String getOperationNo() {
        return operationNo;
    }

    public void setIsMajorIden(String isMajorIden) {
        this.isMajorIden = isMajorIden;
    }

    public String getIsMajorIden() {
        return isMajorIden;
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

    public void setStatusCd(Integer statusCd) {
        this.statusCd = statusCd;
    }

    public Integer getStatusCd() {
        return statusCd;
    }

    public void setStandardExecutiveDeptName(String standardExecutiveDeptName) {
        this.standardExecutiveDeptName = standardExecutiveDeptName;
    }

    public String getStandardExecutiveDeptName() {
        return standardExecutiveDeptName;
    }

    public void setStandardSurgeryName(String standardSurgeryName) {
        this.standardSurgeryName = standardSurgeryName;
    }

    public String getStandardSurgeryName() {
        return standardSurgeryName;
    }

    public void setStandardIncisionType(String standardIncisionType) {
        this.standardIncisionType = standardIncisionType;
    }

    public String getStandardIncisionType() {
        return standardIncisionType;
    }

    public void setStandardSurgeryLevel(String standardSurgeryLevel) {
        this.standardSurgeryLevel = standardSurgeryLevel;
    }

    public String getStandardSurgeryLevel() {
        return standardSurgeryLevel;
    }

    public void setStandardSurgicalApproach(String standardSurgicalApproach) {
        this.standardSurgicalApproach = standardSurgicalApproach;
    }

    public String getStandardSurgicalApproach() {
        return standardSurgicalApproach;
    }

    public void setStandardAnesthesiaType(String standardAnesthesiaType) {
        this.standardAnesthesiaType = standardAnesthesiaType;
    }

    public String getStandardAnesthesiaType() {
        return standardAnesthesiaType;
    }

    public void setStandardAsaPhysicalStatus(String standardAsaPhysicalStatus) {
        this.standardAsaPhysicalStatus = standardAsaPhysicalStatus;
    }

    public String getStandardAsaPhysicalStatus() {
        return standardAsaPhysicalStatus;
    }

    public void setStandardBloodTransAbo(String standardBloodTransAbo) {
        this.standardBloodTransAbo = standardBloodTransAbo;
    }

    public String getStandardBloodTransAbo() {
        return standardBloodTransAbo;
    }

    public void setStandardBloodTransRh(String standardBloodTransRh) {
        this.standardBloodTransRh = standardBloodTransRh;
    }

    public String getStandardBloodTransRh() {
        return standardBloodTransRh;
    }

    public void setStandardBloodTransComponent(String standardBloodTransComponent) {
        this.standardBloodTransComponent = standardBloodTransComponent;
    }

    public String getStandardBloodTransComponent() {
        return standardBloodTransComponent;
    }

    public void setJsonExecutiveDeptName(String jsonExecutiveDeptName) {
        this.jsonExecutiveDeptName = jsonExecutiveDeptName;
    }

    public String getJsonExecutiveDeptName() {
        return jsonExecutiveDeptName;
    }

    public void setJsonIncisionType(String jsonIncisionType) {
        this.jsonIncisionType = jsonIncisionType;
    }

    public String getJsonIncisionType() {
        return jsonIncisionType;
    }

    public void setJsonSurgeryLevel(String jsonSurgeryLevel) {
        this.jsonSurgeryLevel = jsonSurgeryLevel;
    }

    public String getJsonSurgeryLevel() {
        return jsonSurgeryLevel;
    }

    public void setJsonSurgicalApproach(String jsonSurgicalApproach) {
        this.jsonSurgicalApproach = jsonSurgicalApproach;
    }

    public String getJsonSurgicalApproach() {
        return jsonSurgicalApproach;
    }

    public void setJsonAnesthesiaType(String jsonAnesthesiaType) {
        this.jsonAnesthesiaType = jsonAnesthesiaType;
    }

    public String getJsonAnesthesiaType() {
        return jsonAnesthesiaType;
    }

    public void setJsonAsaPhysicalStatus(String jsonAsaPhysicalStatus) {
        this.jsonAsaPhysicalStatus = jsonAsaPhysicalStatus;
    }

    public String getJsonAsaPhysicalStatus() {
        return jsonAsaPhysicalStatus;
    }

    public void setJsonBloodTransAbo(String jsonBloodTransAbo) {
        this.jsonBloodTransAbo = jsonBloodTransAbo;
    }

    public String getJsonBloodTransAbo() {
        return jsonBloodTransAbo;
    }

    public void setJsonBloodTransRh(String jsonBloodTransRh) {
        this.jsonBloodTransRh = jsonBloodTransRh;
    }

    public String getJsonBloodTransRh() {
        return jsonBloodTransRh;
    }

    public void setJsonBloodTransComponent(String jsonBloodTransComponent) {
        this.jsonBloodTransComponent = jsonBloodTransComponent;
    }

    public String getJsonBloodTransComponent() {
        return jsonBloodTransComponent;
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
                .append("behospSurgeryId", getBehospSurgeryId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("medicalRecordNo", getMedicalRecordNo())
                .append("inpatientNo", getInpatientNo())
                .append("hospitalizationTimes", getHospitalizationTimes())
                .append("recordSn", getRecordSn())
                .append("recordDatetime", getRecordDatetime())
                .append("surgeonNo", getSurgeonNo())
                .append("technicalTitle", getTechnicalTitle())
                .append("jobTitle", getJobTitle())
                .append("executiveDeptCode", getExecutiveDeptCode())
                .append("executiveDeptName", getExecutiveDeptName())
                .append("surgeryCode", getSurgeryCode())
                .append("surgeryName", getSurgeryName())
                .append("startDatetime", getStartDatetime())
                .append("finishDatetime", getFinishDatetime())
                .append("incisionType", getIncisionType())
                .append("operationIncisionClass", getOperationIncisionClass())
                .append("operationLevel", getOperationLevel())
                .append("surgeryLevel", getSurgeryLevel())
                .append("surgicalApproach", getSurgicalApproach())
                .append("preventiveAntibioticMark", getPreventiveAntibioticMark())
                .append("proceduresDescription", getProceduresDescription())
                .append("asaSurgeonNo", getAsaSurgeonNo())
                .append("asaTechnicalTitle", getAsaTechnicalTitle())
                .append("asaJobTitle", getAsaJobTitle())
                .append("anesthesiaTypeCode", getAnesthesiaTypeCode())
                .append("anesthesiaType", getAnesthesiaType())
                .append("asaPhysicalStatus", getAsaPhysicalStatus())
                .append("anesthesiaStartTime", getAnesthesiaStartTime())
                .append("anesthesiaEndTime", getAnesthesiaEndTime())
                .append("intakeVolume", getIntakeVolume())
                .append("outputVolume", getOutputVolume())
                .append("bloodTransAbo", getBloodTransAbo())
                .append("bloodTransRh", getBloodTransRh())
                .append("bloodTransComponentCode", getBloodTransComponentCode())
                .append("bloodTransComponent", getBloodTransComponent())
                .append("bloodTransVolume", getBloodTransVolume())
                .append("bloodLossVolume", getBloodLossVolume())
                .append("urineVolume", getUrineVolume())
                .append("operationDoctorName", getOperationDoctorName())
                .append("firstOperdoctorcode", getFirstOperdoctorcode())
                .append("firstOperdoctorname", getFirstOperdoctorname())
                .append("secondOperdoctorcode", getSecondOperdoctorcode())
                .append("secondOperdoctorname", getSecondOperdoctorname())
                .append("anesthesiologistName", getAnesthesiologistName())
                .append("complicationCode", getComplicationCode())
                .append("complicationName", getComplicationName())
                .append("recordDoctorCode", getRecordDoctorCode())
                .append("recordDoctorName", getRecordDoctorName())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("isComplication", getIsComplication())
                .append("operationHealClass", getOperationHealClass())
                .append("operationNo", getOperationNo())
                .append("isMajorIden", getIsMajorIden())
                .append("extendData1", getExtendData1())
                .append("extendData2", getExtendData2())
                .append("statusCd", getStatusCd())
                .append("standardExecutiveDeptName", getStandardExecutiveDeptName())
                .append("standardSurgeryName", getStandardSurgeryName())
                .append("standardIncisionType", getStandardIncisionType())
                .append("standardSurgeryLevel", getStandardSurgeryLevel())
                .append("standardSurgicalApproach", getStandardSurgicalApproach())
                .append("standardAnesthesiaType", getStandardAnesthesiaType())
                .append("standardAsaPhysicalStatus", getStandardAsaPhysicalStatus())
                .append("standardBloodTransAbo", getStandardBloodTransAbo())
                .append("standardBloodTransRh", getStandardBloodTransRh())
                .append("standardBloodTransComponent", getStandardBloodTransComponent())
                .append("jsonExecutiveDeptName", getJsonExecutiveDeptName())
                .append("jsonIncisionType", getJsonIncisionType())
                .append("jsonSurgeryLevel", getJsonSurgeryLevel())
                .append("jsonSurgicalApproach", getJsonSurgicalApproach())
                .append("jsonAnesthesiaType", getJsonAnesthesiaType())
                .append("jsonAsaPhysicalStatus", getJsonAsaPhysicalStatus())
                .append("jsonBloodTransAbo", getJsonBloodTransAbo())
                .append("jsonBloodTransRh", getJsonBloodTransRh())
                .append("jsonBloodTransComponent", getJsonBloodTransComponent())
                .append("yyId", getYyId())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

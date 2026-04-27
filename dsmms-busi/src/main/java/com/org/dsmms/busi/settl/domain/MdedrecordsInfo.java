package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页基本信息对象 mdedrecords_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsInfo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 数据行唯一记录
     */
    private Long mdedrecordsInfoId;

    /**
     * 患者ID
     */
    @Excel(name = "患者ID")
    private String patientId;

    /**
     * 门(急)诊诊断(中医诊断)
     */
    @Excel(name = "门(急)诊诊断(中医诊断)")
    private String jsonMzdZyzd;

    /**
     * 单次就诊唯一标识号(与B02_1强关联且唯一)
     */
    @Excel(name = "单次就诊唯一标识号(与B02_1强关联且唯一)")
    private String visitSn;

    /**
     * 病案类别
     */
    @Excel(name = "病案类别")
    private String BALB;

    /**
     * 组织机构代码,A01
     */
    @Excel(name = "组织机构代码,A01")
    private String medicalOrgCode;

    /**
     * 医疗机构名称,A02
     */
    @Excel(name = "医疗机构名称,A02")
    private String medicalOrgName;

    /**
     * 病案号,A48
     */
    @Excel(name = "病案号,A48")
    private String baNo;

    /**
     * 对应的系统登录用户名
     */
    @Excel(name = "对应的系统登录用户名")
    private String USERNAME;

    /**
     * 入院途径,B11C
     */
    @Excel(name = "入院途径,B11C")
    private String inHospChannel;

    /**
     * 治疗类别
     */
    @Excel(name = "治疗类别")
    private String ZLLB;

    /**
     * 入院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "入院时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date RYSJ;

    /**
     * 时
     */
    @Excel(name = "时")
    private String rysjS;

    /**
     * 入院科别,B13C
     */
    @Excel(name = "入院科别,B13C")
    private String RYKB;

    /**
     * 入院病房,B14
     */
    @Excel(name = "入院病房,B14")
    private String RYHOSPROOM;

    /**
     * 转科科别,B21C
     */
    @Excel(name = "转科科别,B21C")
    private String transferKb;

    /**
     * 出院时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "出院时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date CYSJ;

    /**
     * 时
     */
    @Excel(name = "时")
    private String cysjS;

    /**
     * 出院科别
     */
    @Excel(name = "出院科别")
    private String CYKB;

    /**
     * 出院病房,B17
     */
    @Excel(name = "出院病房,B17")
    private String CYHOSPROOM;

    /**
     * 实际住院（天）,B20
     */
    @Excel(name = "实际住院", readConverterExp = "天=")
    private Long ACTUALZYDAY;

    /**
     * 门(急)诊诊断(中医诊断)
     */
    @Excel(name = "门(急)诊诊断(中医诊断)")
    private String mzdZyzd;

    /**
     * 门(急)诊诊断疾病代码(中医诊断)
     */
    @Excel(name = "门(急)诊诊断疾病代码(中医诊断)")
    private String JBDM;

    /**
     * 门（急）诊诊断编码,C01C
     */
    @Excel(name = "门", readConverterExp = "急=")
    private String treatmentCode;

    /**
     * 门（急）诊诊断名称,C02N
     */
    @Excel(name = "门", readConverterExp = "急=")
    private String treatmentName;

    /**
     * 实施临床路径
     */
    @Excel(name = "实施临床路径")
    private String SSLCLJ;

    /**
     * 使用医疗机构中药制剂
     */
    @Excel(name = "使用医疗机构中药制剂")
    private String ZYYJ;

    /**
     * 使用中医诊疗设备
     */
    @Excel(name = "使用中医诊疗设备")
    private String ZYZLSB;

    /**
     * 使用中医诊疗技术
     */
    @Excel(name = "使用中医诊疗技术")
    private String ZYZLJS;

    /**
     * 辩证施护
     */
    @Excel(name = "辩证施护")
    private String BZSH;

    /**
     * 损伤、中毒外部原因编码,C12C
     */
    @Excel(name = "损伤、中毒外部原因编码,C12C")
    private String damageCode;

    /**
     * 损伤、中毒外部原因名称,C13N
     */
    @Excel(name = "损伤、中毒外部原因名称,C13N")
    private String damageName;

    /**
     * 是否为日间手术,B38
     */
    @Excel(name = "是否为日间手术,B38")
    private String daytimeOperFalg;

    /**
     * 入院时情况,F01
     */
    @Excel(name = "入院时情况,F01")
    private String ryState;

    /**
     * 入院诊断编码,F02C
     */
    @Excel(name = "入院诊断编码,F02C")
    private String ryDiagCode;

    /**
     * 入院诊断名称,F03N
     */
    @Excel(name = "入院诊断名称,F03N")
    private String ryDiagName;

    /**
     * 入院后确诊日期,F04
     */
    @Excel(name = "入院后确诊日期,F04")
    private String ryDiagnosisTime;

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setJsonMzdZyzd(String jsonMzdZyzd) {
        this.jsonMzdZyzd = jsonMzdZyzd;
    }

    public String getJsonMzdZyzd() {
        return jsonMzdZyzd;
    }

    public void setVisitSn(String visitSn) {
        this.visitSn = visitSn;
    }

    public String getVisitSn() {
        return visitSn;
    }

    public void setBALB(String BALB) {
        this.BALB = BALB;
    }

    public String getBALB() {
        return BALB;
    }

    public void setMedicalOrgCode(String medicalOrgCode) {
        this.medicalOrgCode = medicalOrgCode;
    }

    public String getMedicalOrgCode() {
        return medicalOrgCode;
    }

    public void setMedicalOrgName(String medicalOrgName) {
        this.medicalOrgName = medicalOrgName;
    }

    public String getMedicalOrgName() {
        return medicalOrgName;
    }

    public void setBaNo(String baNo) {
        this.baNo = baNo;
    }

    public String getBaNo() {
        return baNo;
    }

    public void setUSERNAME(String USERNAME) {
        this.USERNAME = USERNAME;
    }

    public String getUSERNAME() {
        return USERNAME;
    }

    public void setInHospChannel(String inHospChannel) {
        this.inHospChannel = inHospChannel;
    }

    public String getInHospChannel() {
        return inHospChannel;
    }

    public void setZLLB(String ZLLB) {
        this.ZLLB = ZLLB;
    }

    public String getZLLB() {
        return ZLLB;
    }

    public void setRYSJ(Date RYSJ) {
        this.RYSJ = RYSJ;
    }

    public Date getRYSJ() {
        return RYSJ;
    }

    public void setRysjS(String rysjS) {
        this.rysjS = rysjS;
    }

    public String getRysjS() {
        return rysjS;
    }

    public void setRYKB(String RYKB) {
        this.RYKB = RYKB;
    }

    public String getRYKB() {
        return RYKB;
    }

    public void setRYHOSPROOM(String RYHOSPROOM) {
        this.RYHOSPROOM = RYHOSPROOM;
    }

    public String getRYHOSPROOM() {
        return RYHOSPROOM;
    }

    public void setTransferKb(String transferKb) {
        this.transferKb = transferKb;
    }

    public String getTransferKb() {
        return transferKb;
    }

    public void setCYSJ(Date CYSJ) {
        this.CYSJ = CYSJ;
    }

    public Date getCYSJ() {
        return CYSJ;
    }

    public void setCysjS(String cysjS) {
        this.cysjS = cysjS;
    }

    public String getCysjS() {
        return cysjS;
    }

    public void setCYKB(String CYKB) {
        this.CYKB = CYKB;
    }

    public String getCYKB() {
        return CYKB;
    }

    public void setCYHOSPROOM(String CYHOSPROOM) {
        this.CYHOSPROOM = CYHOSPROOM;
    }

    public String getCYHOSPROOM() {
        return CYHOSPROOM;
    }

    public void setACTUALZYDAY(Long ACTUALZYDAY) {
        this.ACTUALZYDAY = ACTUALZYDAY;
    }

    public Long getACTUALZYDAY() {
        return ACTUALZYDAY;
    }

    public void setMzdZyzd(String mzdZyzd) {
        this.mzdZyzd = mzdZyzd;
    }

    public String getMzdZyzd() {
        return mzdZyzd;
    }

    public void setJBDM(String JBDM) {
        this.JBDM = JBDM;
    }

    public String getJBDM() {
        return JBDM;
    }

    public void setTreatmentCode(String treatmentCode) {
        this.treatmentCode = treatmentCode;
    }

    public String getTreatmentCode() {
        return treatmentCode;
    }

    public void setTreatmentName(String treatmentName) {
        this.treatmentName = treatmentName;
    }

    public String getTreatmentName() {
        return treatmentName;
    }

    public void setSSLCLJ(String SSLCLJ) {
        this.SSLCLJ = SSLCLJ;
    }

    public String getSSLCLJ() {
        return SSLCLJ;
    }

    public void setZYYJ(String ZYYJ) {
        this.ZYYJ = ZYYJ;
    }

    public String getZYYJ() {
        return ZYYJ;
    }

    public void setZYZLSB(String ZYZLSB) {
        this.ZYZLSB = ZYZLSB;
    }

    public String getZYZLSB() {
        return ZYZLSB;
    }

    public void setZYZLJS(String ZYZLJS) {
        this.ZYZLJS = ZYZLJS;
    }

    public String getZYZLJS() {
        return ZYZLJS;
    }

    public void setBZSH(String BZSH) {
        this.BZSH = BZSH;
    }

    public String getBZSH() {
        return BZSH;
    }

    public void setDamageCode(String damageCode) {
        this.damageCode = damageCode;
    }

    public String getDamageCode() {
        return damageCode;
    }

    public void setDamageName(String damageName) {
        this.damageName = damageName;
    }

    public String getDamageName() {
        return damageName;
    }

    public void setDaytimeOperFalg(String daytimeOperFalg) {
        this.daytimeOperFalg = daytimeOperFalg;
    }

    public String getDaytimeOperFalg() {
        return daytimeOperFalg;
    }

    public void setRyState(String ryState) {
        this.ryState = ryState;
    }

    public String getRyState() {
        return ryState;
    }

    public void setRyDiagCode(String ryDiagCode) {
        this.ryDiagCode = ryDiagCode;
    }

    public String getRyDiagCode() {
        return ryDiagCode;
    }

    public void setRyDiagName(String ryDiagName) {
        this.ryDiagName = ryDiagName;
    }

    public String getRyDiagName() {
        return ryDiagName;
    }

    public void setRyDiagnosisTime(String ryDiagnosisTime) {
        this.ryDiagnosisTime = ryDiagnosisTime;
    }

    public String getRyDiagnosisTime() {
        return ryDiagnosisTime;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("patientId", getPatientId())
                .append("jsonMzdZyzd", getJsonMzdZyzd())
                .append("visitSn", getVisitSn())
                .append("BALB", getBALB())
                .append("medicalOrgCode", getMedicalOrgCode())
                .append("medicalOrgName", getMedicalOrgName())
                .append("baNo", getBaNo())
                .append("USERNAME", getUSERNAME())
                .append("inHospChannel", getInHospChannel())
                .append("ZLLB", getZLLB())
                .append("RYSJ", getRYSJ())
                .append("rysjS", getRysjS())
                .append("RYKB", getRYKB())
                .append("RYHOSPROOM", getRYHOSPROOM())
                .append("transferKb", getTransferKb())
                .append("CYSJ", getCYSJ())
                .append("cysjS", getCysjS())
                .append("CYKB", getCYKB())
                .append("CYHOSPROOM", getCYHOSPROOM())
                .append("ACTUALZYDAY", getACTUALZYDAY())
                .append("mzdZyzd", getMzdZyzd())
                .append("JBDM", getJBDM())
                .append("treatmentCode", getTreatmentCode())
                .append("treatmentName", getTreatmentName())
                .append("SSLCLJ", getSSLCLJ())
                .append("ZYYJ", getZYYJ())
                .append("ZYZLSB", getZYZLSB())
                .append("ZYZLJS", getZYZLJS())
                .append("BZSH", getBZSH())
                .append("damageCode", getDamageCode())
                .append("damageName", getDamageName())
                .append("daytimeOperFalg", getDaytimeOperFalg())
                .append("ryState", getRyState())
                .append("ryDiagCode", getRyDiagCode())
                .append("ryDiagName", getRyDiagName())
                .append("ryDiagnosisTime", getRyDiagnosisTime())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

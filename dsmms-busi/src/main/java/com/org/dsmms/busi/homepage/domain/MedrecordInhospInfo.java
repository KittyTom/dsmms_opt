package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 病案首页住院相关信息对象 medrecord_inhosp_info
 *
 * @author Captain
 * @date 2023-05-05
 */
public class MedrecordInhospInfo extends BaseEntity {
    /**
     * 记录主键
     */
    private Long medrecordInhospInfoId;

    /**
     * 病案首页主键
     */
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    private String admissionNo;

    /**
     * 病案号
     */
    private String medicalRecordId;

    /**
     * 患者ID
     */
    private String patientId;

    /**
     * 单次就诊唯一标识号
     */
    private String visitSn;

    /**
     * 对应的系统登录用户名
     */
    private String username;

    /**
     * 入院途径
     */
    private String inHospChannel;

    /**
     * 治疗类别
     */
    private String zllb;

    /**
     * 入院病情
     */
    private String imdeptStateCode;

    /**
     * 入院病情名称
     */
    private String imdeptStateName;

    /**
     * 入院病情名称扩展说明
     */
    private String imdeptStateExt;

    /**
     * 入院时间
     */
    private Date rysj;

    /**
     * 时
     */
    private String rysjS;

    /**
     * 入院科别
     */
    private String rykb;

    /**
     * 入院病房
     */
    private String ryhospRoom;

    /**
     * 入院床位号
     */
    private String inBedNo;

    /**
     * 转科时间
     */
    private Date transferSj;

    /**
     * 转科科别
     */
    private String transferKb;

    /**
     * 转科病房
     */
    private String transferRoom;

    /**
     * 转科床位号
     */
    private String transferBedNo;

    /**
     * 出院时间
     */
    private Date cysj;

    /**
     * 时
     */
    private String cysjS;

    /**
     * 出院科别
     */
    private String cykb;

    /**
     * 出院病房
     */
    private String cyhospRoom;

    /**
     * 出院床位号
     */
    private String outBedNo;

    /**
     * 实际住院（天）,B20
     */
    private Long actualzyday;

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

    public void setMedrecordInhospInfoId(Long medrecordInhospInfoId) {
        this.medrecordInhospInfoId = medrecordInhospInfoId;
    }

    public Long getMedrecordInhospInfoId() {
        return medrecordInhospInfoId;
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

    public void setMedicalRecordId(String medicalRecordId) {
        this.medicalRecordId = medicalRecordId;
    }

    public String getMedicalRecordId() {
        return medicalRecordId;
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

    public void setUsername(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }

    public void setInHospChannel(String inHospChannel) {
        this.inHospChannel = inHospChannel;
    }

    public String getInHospChannel() {
        return inHospChannel;
    }

    public void setZllb(String zllb) {
        this.zllb = zllb;
    }

    public String getZllb() {
        return zllb;
    }

    public void setImdeptStateCode(String imdeptStateCode) {
        this.imdeptStateCode = imdeptStateCode;
    }

    public String getImdeptStateCode() {
        return imdeptStateCode;
    }

    public void setImdeptStateName(String imdeptStateName) {
        this.imdeptStateName = imdeptStateName;
    }

    public String getImdeptStateName() {
        return imdeptStateName;
    }

    public void setImdeptStateExt(String imdeptStateExt) {
        this.imdeptStateExt = imdeptStateExt;
    }

    public String getImdeptStateExt() {
        return imdeptStateExt;
    }

    public void setRysj(Date rysj) {
        this.rysj = rysj;
    }

    public Date getRysj() {
        return rysj;
    }

    public void setRysjS(String rysjS) {
        this.rysjS = rysjS;
    }

    public String getRysjS() {
        return rysjS;
    }

    public void setRykb(String rykb) {
        this.rykb = rykb;
    }

    public String getRykb() {
        return rykb;
    }

    public void setRyhospRoom(String ryhospRoom) {
        this.ryhospRoom = ryhospRoom;
    }

    public String getRyhospRoom() {
        return ryhospRoom;
    }

    public void setInBedNo(String inBedNo) {
        this.inBedNo = inBedNo;
    }

    public String getInBedNo() {
        return inBedNo;
    }

    public void setTransferSj(Date transferSj) {
        this.transferSj = transferSj;
    }

    public Date getTransferSj() {
        return transferSj;
    }

    public void setTransferKb(String transferKb) {
        this.transferKb = transferKb;
    }

    public String getTransferKb() {
        return transferKb;
    }

    public void setTransferRoom(String transferRoom) {
        this.transferRoom = transferRoom;
    }

    public String getTransferRoom() {
        return transferRoom;
    }

    public void setTransferBedNo(String transferBedNo) {
        this.transferBedNo = transferBedNo;
    }

    public String getTransferBedNo() {
        return transferBedNo;
    }

    public void setCysj(Date cysj) {
        this.cysj = cysj;
    }

    public Date getCysj() {
        return cysj;
    }

    public void setCysjS(String cysjS) {
        this.cysjS = cysjS;
    }

    public String getCysjS() {
        return cysjS;
    }

    public void setCykb(String cykb) {
        this.cykb = cykb;
    }

    public String getCykb() {
        return cykb;
    }

    public void setCyhospRoom(String cyhospRoom) {
        this.cyhospRoom = cyhospRoom;
    }

    public String getCyhospRoom() {
        return cyhospRoom;
    }

    public void setOutBedNo(String outBedNo) {
        this.outBedNo = outBedNo;
    }

    public String getOutBedNo() {
        return outBedNo;
    }

    public void setActualzyday(Long actualzyday) {
        this.actualzyday = actualzyday;
    }

    public Long getActualzyday() {
        return actualzyday;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("medrecordInhospInfoId", getMedrecordInhospInfoId())
                .append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo())
                .append("medicalRecordId", getMedicalRecordId())
                .append("patientId", getPatientId())
                .append("visitSn", getVisitSn())
                .append("username", getUsername())
                .append("inHospChannel", getInHospChannel())
                .append("zllb", getZllb())
                .append("imdeptStateCode", getImdeptStateCode())
                .append("imdeptStateName", getImdeptStateName())
                .append("imdeptStateExt", getImdeptStateExt())
                .append("rysj", getRysj())
                .append("rysjS", getRysjS())
                .append("rykb", getRykb())
                .append("ryhospRoom", getRyhospRoom())
                .append("inBedNo", getInBedNo())
                .append("transferSj", getTransferSj())
                .append("transferKb", getTransferKb())
                .append("transferRoom", getTransferRoom())
                .append("transferBedNo", getTransferBedNo())
                .append("cysj", getCysj())
                .append("cysjS", getCysjS())
                .append("cykb", getCykb())
                .append("cyhospRoom", getCyhospRoom())
                .append("outBedNo", getOutBedNo())
                .append("actualzyday", getActualzyday())
                .append("backCode", getBackCode())
                .append("backCodeSt", getBackCodeSt())
                .append("backCodeNd", getBackCodeNd())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

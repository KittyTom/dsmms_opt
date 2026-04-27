package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页血液信息对象 mdedrecords_boold
 *
 * @author Captain
 * @date 2023-01-10
 */
@ApiModel("病案首页血液信息对象 ")
public class MdedrecordsBoold extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mdedrecordsBooldId;

    /**
     * 病案首页基本信息表主键
     */
    @ApiModelProperty("病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 清单基本信息表主键
     */@ApiModelProperty(name = "清单基本信息表主键")
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */@ApiModelProperty(name = "就诊流水号")
    private String admissionNo;

    /**
     * HBSAG,F10
     */@ApiModelProperty(name = "HBSAG,F10")
    private String hbsagName;

    /**
     * HCV-AB,F11
     */@ApiModelProperty(name = "HCV-AB,F11")
    private String hcvName;

    /**
     * HIV-AB,F12
     */@ApiModelProperty(name = "HIV-AB,F12")
    private String hivName;

    /**
     * 输血反应,F21
     */@ApiModelProperty(name = "输血反应,F21")
    private String ptrName;

    /**
     * 输血反应编码,F21
     */@ApiModelProperty(name = "输血反应编码,F21")
    private String ptrCode;

    /**
     * 红细胞,F22
     */@ApiModelProperty(name = "红细胞,F22")
    private String rbc;

    /**
     * 红细胞,F22
     */@ApiModelProperty(name = "红细胞,F22")
    private String rbcName;

    /**
     * 血小板,F23
     */@ApiModelProperty(name = "血小板,F23")
    private String plt;

    /**
     * 血浆,F24
     */@ApiModelProperty(name = "血浆,F24")
    private String plasma;

    /**
     * 全血,F25
     */@ApiModelProperty(name = "全血,F25")
    private String wholeBlood;

    /**
     * 自体血回输,F26
     */@ApiModelProperty( "自体血回输,F26")
    private String autoBloodTrans;

    /**
     * 有创呼吸机使用时间
     */@ApiModelProperty( "有创呼吸机使用时间")
    private String respiratorTime;

    /**
     * 输血品种
     */@ApiModelProperty( "输血品种")
    private String transfuseType;

    /**
     * 输血量
     */@ApiModelProperty( "输血量")
    private String transfuseNumbers;

    /**
     * 输血计量单位
     */@ApiModelProperty( "输血计量单位")
    private String transfuseUnit;

    /**
     * 排序序号
     */@ApiModelProperty( "排序序号")
    private Long transSort;

    public void setMdedrecordsBooldId(Long mdedrecordsBooldId) {
        this.mdedrecordsBooldId = mdedrecordsBooldId;
    }

    public Long getMdedrecordsBooldId() {
        return mdedrecordsBooldId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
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

    public void setHbsagName(String hbsagName) {
        this.hbsagName = hbsagName;
    }

    public String getHbsagName() {
        return hbsagName;
    }

    public void setHcvName(String hcvName) {
        this.hcvName = hcvName;
    }

    public String getHcvName() {
        return hcvName;
    }

    public void setHivName(String hivName) {
        this.hivName = hivName;
    }

    public String getHivName() {
        return hivName;
    }

    public void setPtrName(String ptrName) {
        this.ptrName = ptrName;
    }

    public String getPtrName() {
        return ptrName;
    }

    public void setPtrCode(String ptrCode) {
        this.ptrCode = ptrCode;
    }

    public String getPtrCode() {
        return ptrCode;
    }

    public void setRbc(String rbc) {
        this.rbc = rbc;
    }

    public String getRbc() {
        return rbc;
    }

    public void setRbcName(String rbcName) {
        this.rbcName = rbcName;
    }

    public String getRbcName() {
        return rbcName;
    }

    public void setPlt(String plt) {
        this.plt = plt;
    }

    public String getPlt() {
        return plt;
    }

    public void setPlasma(String plasma) {
        this.plasma = plasma;
    }

    public String getPlasma() {
        return plasma;
    }

    public void setWholeBlood(String wholeBlood) {
        this.wholeBlood = wholeBlood;
    }

    public String getWholeBlood() {
        return wholeBlood;
    }

    public void setAutoBloodTrans(String autoBloodTrans) {
        this.autoBloodTrans = autoBloodTrans;
    }

    public String getAutoBloodTrans() {
        return autoBloodTrans;
    }

    public void setRespiratorTime(String respiratorTime) {
        this.respiratorTime = respiratorTime;
    }

    public String getRespiratorTime() {
        return respiratorTime;
    }

    public void setTransfuseType(String transfuseType) {
        this.transfuseType = transfuseType;
    }

    public String getTransfuseType() {
        return transfuseType;
    }

    public void setTransfuseNumbers(String transfuseNumbers) {
        this.transfuseNumbers = transfuseNumbers;
    }

    public String getTransfuseNumbers() {
        return transfuseNumbers;
    }

    public void setTransfuseUnit(String transfuseUnit) {
        this.transfuseUnit = transfuseUnit;
    }

    public String getTransfuseUnit() {
        return transfuseUnit;
    }

    public void setTransSort(Long transSort) {
        this.transSort = transSort;
    }

    public Long getTransSort() {
        return transSort;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
        .append("mdedrecordsBooldId" , getMdedrecordsBooldId()).append("mdedrecordsInfoId" , getMdedrecordsInfoId())
        .append("medicalHomePageId" , getMedicalHomePageId()).append("admissionNo" , getAdmissionNo())
        .append("hbsagName" , getHbsagName()).append("hcvName" , getHcvName())
        .append("hivName" , getHivName()).append("ptrName" , getPtrName())
        .append("ptrCode" , getPtrCode()).append("rbc" , getRbc())
        .append("rbcName" , getRbcName()).append("plt" , getPlt())
        .append("plasma" , getPlasma()).append("wholeBlood" , getWholeBlood())
        .append("autoBloodTrans" , getAutoBloodTrans()).append("respiratorTime" , getRespiratorTime()).append("transfuseType" , getTransfuseType()).append("transfuseNumbers" , getTransfuseNumbers())
        .append("transfuseUnit" , getTransfuseUnit()).append("transSort" , getTransSort()).append("createDate" , getCreateDate())
        .append("statusDate" , getStatusDate()).append("updateDate" , getUpdateDate())
        .append("createStaff" , getCreateStaff()).append("updateStaff" , getUpdateStaff())
        .append("remark" , getRemark()).toString();
    }
}

package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页离院信息对象 mdedrecords_discharge
 *
 * @author Captain
 * @date 2023-01-05
 */
@ApiModel("病案首页离院信息对象")
public class MdedrecordsDischarge extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mdedrecordsDischargeId;

    /**
     * 病案首页基本信息表主键
     */
    @ApiModelProperty("病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 清单基本信息表主键
     */
    @ApiModelProperty(" 清单基本信息表主键")
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty("就诊流水号")
    private String admissionNo;

    /**
     * 是否有出院31日内再住院计划,B36C
     */
    @ApiModelProperty(" 是否有出院31日内再住院计划,B36C")
    private String dscgDaysRinpFlag;

    /**
     * 出院31天再住院计划目的,B37
     */
    @ApiModelProperty("出院31天再住院计划目的,B37")
    private String rinpPup;

    /**
     * 离院方式,B34C
     */
    @ApiModelProperty("离院方式,B34C")
    private String dscgWay;

    /**
     * 医嘱转社区卫生服务机构/乡镇卫生院，拟接收医疗机构名称
     */
    @ApiModelProperty("医嘱转社区卫生服务机构/乡镇卫生院，拟接收医疗机构名称")
    private String wsyJgmc;

    /**
     * 医嘱转院、转社区卫生服务机构/乡镇卫生院名称,B35
     */
    @ApiModelProperty(" 医嘱转院、转社区卫生服务机构/乡镇卫生院名称,B35")
    private String townsJgmc;

    /**
     * 拟接收机构名称
     */
    @ApiModelProperty("拟接收机构名称")
    private String acpOptinsName;

    /**
     * 拟接收机构代码
     */
    @ApiModelProperty("拟接收机构代码")
    private String acpOptinsCode;

    public void setMdedrecordsDischargeId(Long mdedrecordsDischargeId) {
        this.mdedrecordsDischargeId = mdedrecordsDischargeId;
    }

    public Long getMdedrecordsDischargeId() {
        return mdedrecordsDischargeId;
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

    public void setDscgDaysRinpFlag(String dscgDaysRinpFlag) {
        this.dscgDaysRinpFlag = dscgDaysRinpFlag;
    }

    public String getDscgDaysRinpFlag() {
        return dscgDaysRinpFlag;
    }

    public void setRinpPup(String rinpPup) {
        this.rinpPup = rinpPup;
    }

    public String getRinpPup() {
        return rinpPup;
    }

    public void setDscgWay(String dscgWay) {
        this.dscgWay = dscgWay;
    }

    public String getDscgWay() {
        return dscgWay;
    }

    public void setWsyJgmc(String wsyJgmc) {
        this.wsyJgmc = wsyJgmc;
    }

    public String getWsyJgmc() {
        return wsyJgmc;
    }

    public void setTownsJgmc(String townsJgmc) {
        this.townsJgmc = townsJgmc;
    }

    public String getTownsJgmc() {
        return townsJgmc;
    }

    public void setAcpOptinsName(String acpOptinsName) {
        this.acpOptinsName = acpOptinsName;
    }

    public String getAcpOptinsName() {
        return acpOptinsName;
    }

    public void setAcpOptinsCode(String acpOptinsCode) {
        this.acpOptinsCode = acpOptinsCode;
    }

    public String getAcpOptinsCode() {
        return acpOptinsCode;
    }


    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsDischargeId", getMdedrecordsDischargeId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo())
                .append("dscgDaysRinpFlag", getDscgDaysRinpFlag())
                .append("rinpPup", getRinpPup())
                .append("dscgWay", getDscgWay())
                .append("wsyJgmc", getWsyJgmc())
                .append("townsJgmc", getTownsJgmc())
                .append("acpOptinsName", getAcpOptinsName())
                .append("acpOptinsCode", getAcpOptinsCode())
                .append("statusCd", getStatusCd())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

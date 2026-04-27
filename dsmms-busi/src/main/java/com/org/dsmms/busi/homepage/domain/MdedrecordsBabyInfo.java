package com.org.dsmms.busi.homepage.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 病案首页新生儿信息对象 mdedrecords_baby_info
 *
 * @author Captain
 * @date 2023-01-05
 */
@ApiModel("病案首页新生儿信息对象")
public class MdedrecordsBabyInfo extends BaseEntity {

    /**
     * 记录主键
     */
    private Long mdedrecordsBabyInfoId;

    /**
     * 病案首页基本信息表主键
     */
    @ApiModelProperty( "病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 清单基本信息表主键
     */
    @ApiModelProperty( "清单基本信息表主键")
    private Long medicalHomePageId;

    /**
     * 就诊流水号
     */
    @ApiModelProperty( "就诊流水号")
    private String admissionNo;

    /**
     * 记录就诊记录号，住院流水号
     */
    @ApiModelProperty( "记录就诊记录号，住院流水号")
    private String AAZ217;

    /**
     * 年龄不足1周岁的年龄（天）,A16
     */
    @ApiModelProperty( "年龄不足1周岁的年龄（天）,A16")
    private Long ageDay;

    /**
     * 新生儿入院体重（克）,A17
     */
    @ApiModelProperty( "新生儿入院体重（克）,A17")
    private Long inHospWeight;

    /**
     * 新生儿入院类型
     */
    @ApiModelProperty( "新生儿入院类型")
    private String nwbAdmType;

    /**
     * 新生儿出生体重
     */
    @ApiModelProperty( "新生儿出生体重")
    private Long nwbBirWt;

    /**
     * 新生儿入院体重
     */
    @ApiModelProperty( " 新生儿入院体重")
    private Long nwbAdmWt;

    /**
     * 多新生儿出生体重
     */
    @ApiModelProperty( "多新生儿出生体重")
    private Long mulNwbBirWt;

    /**
     * 多新生儿入院体重
     */
    @ApiModelProperty( "多新生儿入院体重")
    private Long mulNwbAdmWt;

    /**
     * 新生儿出生体重(克),A18X01
     */
    @ApiModelProperty( "新生儿出生体重(克),A18X01")
    private Long babyBirthWeight1;

    /**
     * 新生儿出生体重(克)2,A18X02
     */
    @ApiModelProperty( "新生儿出生体重(克)2,A18X02")
    private Long babyBirthWeight2;

    /**
     * 新生儿出生体重(克)3,A18X03
     */
    @ApiModelProperty( "新生儿出生体重(克)3,A18X03")
    private Long babyBirthWeight3;

    /**
     * 新生儿出生体重(克)4,A18X04
     */
    @ApiModelProperty( "新生儿出生体重(克)4,A18X04")
    private Long babyBirthWeight4;

    /**
     * 新生儿出生体重(克)5,A18X05
     */
    @ApiModelProperty( "新生儿出生体重(克)5,A18X05")
    private Long babyBirthWeight5;

    /**
     * 新生儿出生体重(克)6,A18X06
     */
    @ApiModelProperty( " 新生儿出生体重(克)6,A18X06")
    private Long babyBirthWeight6;

    /**
     * 新生儿出生体重(克)7,A18X07
     */
    @ApiModelProperty( "新生儿出生体重(克)7,A18X07")
    private Long babyBirthWeight7;

    /**
     * 新生儿出生体重(克)8,A18X08
     */
    @ApiModelProperty( "新生儿出生体重(克)8,A18X08")
    private Long babyBirthWeight8;


    public void setMdedrecordsBabyInfoId(Long mdedrecordsBabyInfoId) {
        this.mdedrecordsBabyInfoId = mdedrecordsBabyInfoId;
    }

    public Long getMdedrecordsBabyInfoId() {
        return mdedrecordsBabyInfoId;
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

    public void setAAZ217(String AAZ217) {
        this.AAZ217 = AAZ217;
    }

    public String getAAZ217() {
        return AAZ217;
    }

    public void setAgeDay(Long ageDay) {
        this.ageDay = ageDay;
    }

    public Long getAgeDay() {
        return ageDay;
    }

    public void setInHospWeight(Long inHospWeight) {
        this.inHospWeight = inHospWeight;
    }

    public Long getInHospWeight() {
        return inHospWeight;
    }

    public void setNwbAdmType(String nwbAdmType) {
        this.nwbAdmType = nwbAdmType;
    }

    public String getNwbAdmType() {
        return nwbAdmType;
    }

    public void setNwbBirWt(Long nwbBirWt) {
        this.nwbBirWt = nwbBirWt;
    }

    public Long getNwbBirWt() {
        return nwbBirWt;
    }

    public void setNwbAdmWt(Long nwbAdmWt) {
        this.nwbAdmWt = nwbAdmWt;
    }

    public Long getNwbAdmWt() {
        return nwbAdmWt;
    }

    public void setMulNwbBirWt(Long mulNwbBirWt) {
        this.mulNwbBirWt = mulNwbBirWt;
    }

    public Long getMulNwbBirWt() {
        return mulNwbBirWt;
    }

    public void setMulNwbAdmWt(Long mulNwbAdmWt) {
        this.mulNwbAdmWt = mulNwbAdmWt;
    }

    public Long getMulNwbAdmWt() {
        return mulNwbAdmWt;
    }

    public void setBabyBirthWeight1(Long babyBirthWeight1) {
        this.babyBirthWeight1 = babyBirthWeight1;
    }

    public Long getBabyBirthWeight1() {
        return babyBirthWeight1;
    }

    public void setBabyBirthWeight2(Long babyBirthWeight2) {
        this.babyBirthWeight2 = babyBirthWeight2;
    }

    public Long getBabyBirthWeight2() {
        return babyBirthWeight2;
    }

    public void setBabyBirthWeight3(Long babyBirthWeight3) {
        this.babyBirthWeight3 = babyBirthWeight3;
    }

    public Long getBabyBirthWeight3() {
        return babyBirthWeight3;
    }

    public void setBabyBirthWeight4(Long babyBirthWeight4) {
        this.babyBirthWeight4 = babyBirthWeight4;
    }

    public Long getBabyBirthWeight4() {
        return babyBirthWeight4;
    }

    public void setBabyBirthWeight5(Long babyBirthWeight5) {
        this.babyBirthWeight5 = babyBirthWeight5;
    }

    public Long getBabyBirthWeight5() {
        return babyBirthWeight5;
    }

    public void setBabyBirthWeight6(Long babyBirthWeight6) {
        this.babyBirthWeight6 = babyBirthWeight6;
    }

    public Long getBabyBirthWeight6() {
        return babyBirthWeight6;
    }

    public void setBabyBirthWeight7(Long babyBirthWeight7) {
        this.babyBirthWeight7 = babyBirthWeight7;
    }

    public Long getBabyBirthWeight7() {
        return babyBirthWeight7;
    }

    public void setBabyBirthWeight8(Long babyBirthWeight8) {
        this.babyBirthWeight8 = babyBirthWeight8;
    }

    public Long getBabyBirthWeight8() {
        return babyBirthWeight8;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsBabyInfoId", getMdedrecordsBabyInfoId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("medicalHomePageId", getMedicalHomePageId())
                .append("admissionNo", getAdmissionNo())
                .append("AAZ217", getAAZ217())
                .append("ageDay", getAgeDay())
                .append("inHospWeight", getInHospWeight())
                .append("nwbAdmType", getNwbAdmType())
                .append("nwbBirWt", getNwbBirWt())
                .append("nwbAdmWt", getNwbAdmWt())
                .append("mulNwbBirWt", getMulNwbBirWt())
                .append("mulNwbAdmWt", getMulNwbAdmWt())
                .append("babyBirthWeight1", getBabyBirthWeight1())
                .append("babyBirthWeight2", getBabyBirthWeight2())
                .append("babyBirthWeight3", getBabyBirthWeight3())
                .append("babyBirthWeight4", getBabyBirthWeight4())
                .append("babyBirthWeight5", getBabyBirthWeight5())
                .append("babyBirthWeight6", getBabyBirthWeight6())
                .append("babyBirthWeight7", getBabyBirthWeight7())
                .append("babyBirthWeight8", getBabyBirthWeight8())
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

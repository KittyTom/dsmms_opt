package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import jdk.internal.dynalink.linker.LinkerServices;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

/**
 * 分组类型计算配置对象 grouper_calc_info
 *
 * @author Captain
 * @date 2022-11-23
 */
@ApiModel("分组器类型配置")
public class GrouperCalcInfo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    @ApiModelProperty("分组器类型配置主键")
    private Long grouperCalcInfoId;

    /**
     * 记录主键
     */
    @ApiModelProperty("分组器主键")
    private Long grouperDictId;

    /**
     * 分组器编码
     */
    @ApiModelProperty("分组器编码")
    private String grouperDictCode;

    /**
     * 分组器名称
     */
    @ApiModelProperty("分组器名称")
    private String grouperDictName;

    /**
     * 分组类型
     */
    @ApiModelProperty("分组类型")
    private String grouperTypeCode;

    /**
     * 分组类型名称
     */
    @ApiModelProperty("分组类型名称")
    private String grouperTypeName;

    /**
     * 分组类链接
     */
    @ApiModelProperty("分组器链接")
    private String grouperLink;

    /**
     * 分组类状态
     */
    @ApiModelProperty("分组类状态")
    private String grouperStatus;

    /**
     * 分组编码
     */
    @ApiModelProperty("分组编码")
    private String grouperCatCode;

    /**
     * 分组名称
     */
    @ApiModelProperty("分组编码")
    private String grouperCatName;

    /**
     * 高倍率倍数
     */
    @ApiModelProperty("高倍率倍数")
    private Double highCatMult;

    /**
     * 高倍率倍数关系
     */
    @ApiModelProperty("高倍率倍数关系")
    private String highCatMultRelType;

    /**
     * 低倍率倍数
     */
    @ApiModelProperty("低倍率倍数")
    private Double lowCatMult;

    /**
     * 低倍率倍数关系
     */
    @ApiModelProperty("低倍率倍数关系")
    private String lowCatMultRelType;

    /**
     * 高倍率百分比
     */
    @ApiModelProperty("高倍率百分比")
    private Double highCatPerc;

    /**
     * 高倍率百分比关系
     */
    @ApiModelProperty("高倍率百分比关系")
    private String highCatPercRelType;

    /**
     * 低倍率百分比
     */
    @ApiModelProperty("低倍率百分比")
    private Double lowCatPerc;

    /**
     * 低倍率百分比关系
     */
    @ApiModelProperty("低倍率百分比关系")
    private String lowCatPercRelType;

    /**
     * 超长住院天数
     */
    @ApiModelProperty("超长住院天数")
    private Integer overLengthDay;

    /**
     * 备份字段
     */
    @ApiModelProperty("备份字段")
    private String backCode;

    /**
     * 备份字段
     */
    @ApiModelProperty("备份字段")
    private String backName;

    /**
     * 备份字段
     */
    @ApiModelProperty("备份字段")
    private String backCodeSt;

    /**
     * 备份字段
     */
    @ApiModelProperty("备份字段")
    private String backNameSt;

    /**
     * 备份字段
     */
    @ApiModelProperty("备份字段")
    private String backCodeNd;

    /**
     * 备份字段
     */
    @ApiModelProperty("备份字段")
    private String backNameNd;

    @ApiModelProperty("分组配置详细")
    private List<GrouperCalcRels> grouperCalcRels;

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Long getGrouperCalcInfoId() {
        return grouperCalcInfoId;
    }

    public void setGrouperCalcInfoId(Long grouperCalcInfoId) {
        this.grouperCalcInfoId = grouperCalcInfoId;
    }

    public Long getGrouperDictId() {
        return grouperDictId;
    }

    public void setGrouperDictId(Long grouperDictId) {
        this.grouperDictId = grouperDictId;
    }

    public String getGrouperDictCode() {
        return grouperDictCode;
    }

    public void setGrouperDictCode(String grouperDictCode) {
        this.grouperDictCode = grouperDictCode;
    }

    public String getGrouperDictName() {
        return grouperDictName;
    }

    public void setGrouperDictName(String grouperDictName) {
        this.grouperDictName = grouperDictName;
    }

    public String getGrouperTypeCode() {
        return grouperTypeCode;
    }

    public void setGrouperTypeCode(String grouperTypeCode) {
        this.grouperTypeCode = grouperTypeCode;
    }

    public String getGrouperTypeName() {
        return grouperTypeName;
    }

    public void setGrouperTypeName(String grouperTypeName) {
        this.grouperTypeName = grouperTypeName;
    }

    public String getGrouperLink() {
        return grouperLink;
    }

    public void setGrouperLink(String grouperLink) {
        this.grouperLink = grouperLink;
    }

    public String getGrouperStatus() {
        return grouperStatus;
    }

    public void setGrouperStatus(String grouperStatus) {
        this.grouperStatus = grouperStatus;
    }

    public String getGrouperCatCode() {
        return grouperCatCode;
    }

    public void setGrouperCatCode(String grouperCatCode) {
        this.grouperCatCode = grouperCatCode;
    }

    public String getGrouperCatName() {
        return grouperCatName;
    }

    public void setGrouperCatName(String grouperCatName) {
        this.grouperCatName = grouperCatName;
    }

    public Double getHighCatMult() {
        return highCatMult;
    }

    public void setHighCatMult(Double highCatMult) {
        this.highCatMult = highCatMult;
    }

    public String getHighCatMultRelType() {
        return highCatMultRelType;
    }

    public void setHighCatMultRelType(String highCatMultRelType) {
        this.highCatMultRelType = highCatMultRelType;
    }

    public Double getLowCatMult() {
        return lowCatMult;
    }

    public void setLowCatMult(Double lowCatMult) {
        this.lowCatMult = lowCatMult;
    }

    public String getLowCatMultRelType() {
        return lowCatMultRelType;
    }

    public void setLowCatMultRelType(String lowCatMultRelType) {
        this.lowCatMultRelType = lowCatMultRelType;
    }

    public Double getHighCatPerc() {
        return highCatPerc;
    }

    public void setHighCatPerc(Double highCatPerc) {
        this.highCatPerc = highCatPerc;
    }

    public String getHighCatPercRelType() {
        return highCatPercRelType;
    }

    public void setHighCatPercRelType(String highCatPercRelType) {
        this.highCatPercRelType = highCatPercRelType;
    }

    public Double getLowCatPerc() {
        return lowCatPerc;
    }

    public void setLowCatPerc(Double lowCatPerc) {
        this.lowCatPerc = lowCatPerc;
    }

    public String getLowCatPercRelType() {
        return lowCatPercRelType;
    }

    public void setLowCatPercRelType(String lowCatPercRelType) {
        this.lowCatPercRelType = lowCatPercRelType;
    }

    public Integer getOverLengthDay() {
        return overLengthDay;
    }

    public void setOverLengthDay(Integer overLengthDay) {
        this.overLengthDay = overLengthDay;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }

    public String getBackName() {
        return backName;
    }

    public void setBackName(String backName) {
        this.backName = backName;
    }

    public String getBackCodeSt() {
        return backCodeSt;
    }

    public void setBackCodeSt(String backCodeSt) {
        this.backCodeSt = backCodeSt;
    }

    public String getBackNameSt() {
        return backNameSt;
    }

    public void setBackNameSt(String backNameSt) {
        this.backNameSt = backNameSt;
    }

    public String getBackCodeNd() {
        return backCodeNd;
    }

    public void setBackCodeNd(String backCodeNd) {
        this.backCodeNd = backCodeNd;
    }

    public String getBackNameNd() {
        return backNameNd;
    }

    public void setBackNameNd(String backNameNd) {
        this.backNameNd = backNameNd;
    }

    public List<GrouperCalcRels> getGrouperCalcRels() {
        return grouperCalcRels;
    }

    public void setGrouperCalcRels(List<GrouperCalcRels> grouperCalcRels) {
        this.grouperCalcRels = grouperCalcRels;
    }

    @Override
    public String toString() {
        return "GrouperCalcInfo{" +
                "grouperCalcInfoId=" + grouperCalcInfoId +
                ", grouperDictId=" + grouperDictId +
                ", grouperDictCode='" + grouperDictCode + '\'' +
                ", grouperDictName='" + grouperDictName + '\'' +
                ", grouperTypeCode='" + grouperTypeCode + '\'' +
                ", grouperTypeName='" + grouperTypeName + '\'' +
                ", grouperLink='" + grouperLink + '\'' +
                ", grouperStatus='" + grouperStatus + '\'' +
                ", grouperCatCode='" + grouperCatCode + '\'' +
                ", grouperCatName='" + grouperCatName + '\'' +
                ", highCatMult=" + highCatMult +
                ", highCatMultRelType='" + highCatMultRelType + '\'' +
                ", lowCatMult=" + lowCatMult +
                ", lowCatMultRelType='" + lowCatMultRelType + '\'' +
                ", highCatPerc=" + highCatPerc +
                ", highCatPercRelType='" + highCatPercRelType + '\'' +
                ", lowCatPerc=" + lowCatPerc +
                ", lowCatPercRelType='" + lowCatPercRelType + '\'' +
                ", overLengthDay=" + overLengthDay +
                ", backCode='" + backCode + '\'' +
                ", backName='" + backName + '\'' +
                ", backCodeSt='" + backCodeSt + '\'' +
                ", backNameSt='" + backNameSt + '\'' +
                ", backCodeNd='" + backCodeNd + '\'' +
                ", backNameNd='" + backNameNd + '\'' +
                ", grouperCalcRels=" + grouperCalcRels +
                '}';
    }
}

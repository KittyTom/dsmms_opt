package com.org.dsmms.busi.common.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 分组类型计算配置扩展属性对象 grouper_calc_rels
 *
 * @author Captain
 * @date 2023-08-18
 */
public class GrouperCalcRels extends BaseEntity {
    /**
     * 记录主键
     */
    private Long grouperCalcRelsId;

    /**
     * 记录分组类型计算配置表主键
     */
    private Long grouperCalcInfoId;

    /**
     * 排序
     */
    private Long relSort;

    /**
     * 权重或点数头标准值生效状态
     */
    private String headCatMultState;

    /**
     * 权重或点数头标准值
     */
    private String headCatMult;

    /**
     * 权重或点数头标准值关系
     */
    private String headCatMultRelType;

    /**
     * 权重或点数尾标准值
     */
    private String tailCatMult;

    /**
     * 权重或点数尾标准值关系
     */
    private String tailCatMultRelType;

    /**
     * 住院总费用与支付标准头倍数生效状态
     */
    private String headCatPercState;

    /**
     * 住院总费用与支付标准头倍数
     */
    private String headCatPerc;

    /**
     * 住院总费用与支付标准头倍数关系
     */
    private String headCatPercRelType;

    /**
     * 住院总费用与支付标准尾倍数
     */
    private String tailCatPerc;

    /**
     * 住院总费用与支付标准尾倍数关系
     */
    private String tailCatPercRelType;

    /**
     * 低倍率界值
     */
    private String lowMultValue;

    /**
     * 高倍率界值
     */
    private String highMultValue;

    /**
     * 低倍率界值与总费用关系生效状态
     */
    private String lowMultFeeRelState;

    /**
     * 低倍率界值与总费用关系
     */
    private String lowMultFeeRelType;

    /**
     * 高倍率界值与总费用关系生效状态
     */
    private String highMultFeeRelState;

    /**
     * 高倍率界值与总费用关系
     */
    private String highMultFeeRelType;

    /**
     * 病例的住院总费位于低倍率的百分比
     */
    private String lowFeeRelRate;

    /**
     * 病例的住院总费位于支付标准至高倍率的倍数
     */
    private String highFeeRelRate;

    /**
     * 正常倍率生效类型
     */
    private String middleStatus;

    /**
     * 备份字段
     */
    private String backCode;

    /**
     * 备份字段
     */
    private String backName;

    /**
     * 备份字段
     */
    private String backCodeSt;

    /**
     * 备份字段
     */
    private String backNameSt;

    /**
     * 备份字段
     */
    private String backCodeNd;

    /**
     * 备份字段
     */
    private String backNameNd;

    /**
     * 病种平均住院日生效状态
     */
    private String headDiseaseDayState;

    /**
     * 病种平均住院日头值
     */
    private String headDiseaseDay;

    /**
     * 与病种平均住院日头值关系
     */
    private String headDiseaseDayRelType;

    /**
     * 病种平均住院日尾值
     */
    private String tailDiseaseDay;

    /**
     * 与病种平均住院日头值关系
     */
    private String tailDiseaseDayRelType;

    public void setGrouperCalcRelsId(Long grouperCalcRelsId) {
        this.grouperCalcRelsId = grouperCalcRelsId;
    }

    public Long getGrouperCalcRelsId() {
        return grouperCalcRelsId;
    }

    public void setGrouperCalcInfoId(Long grouperCalcInfoId) {
        this.grouperCalcInfoId = grouperCalcInfoId;
    }

    public Long getGrouperCalcInfoId() {
        return grouperCalcInfoId;
    }

    public void setRelSort(Long relSort) {
        this.relSort = relSort;
    }

    public Long getRelSort() {
        return relSort;
    }

    public void setHeadCatMultState(String headCatMultState) {
        this.headCatMultState = headCatMultState;
    }

    public String getHeadCatMultState() {
        return headCatMultState;
    }

    public void setHeadCatMult(String headCatMult) {
        this.headCatMult = headCatMult;
    }

    public String getHeadCatMult() {
        return headCatMult;
    }

    public void setHeadCatMultRelType(String headCatMultRelType) {
        this.headCatMultRelType = headCatMultRelType;
    }

    public String getHeadCatMultRelType() {
        return headCatMultRelType;
    }

    public void setTailCatMult(String tailCatMult) {
        this.tailCatMult = tailCatMult;
    }

    public String getTailCatMult() {
        return tailCatMult;
    }

    public void setTailCatMultRelType(String tailCatMultRelType) {
        this.tailCatMultRelType = tailCatMultRelType;
    }

    public String getTailCatMultRelType() {
        return tailCatMultRelType;
    }

    public void setHeadCatPercState(String headCatPercState) {
        this.headCatPercState = headCatPercState;
    }

    public String getHeadCatPercState() {
        return headCatPercState;
    }

    public void setHeadCatPerc(String headCatPerc) {
        this.headCatPerc = headCatPerc;
    }

    public String getHeadCatPerc() {
        return headCatPerc;
    }

    public void setHeadCatPercRelType(String headCatPercRelType) {
        this.headCatPercRelType = headCatPercRelType;
    }

    public String getHeadCatPercRelType() {
        return headCatPercRelType;
    }

    public void setTailCatPerc(String tailCatPerc) {
        this.tailCatPerc = tailCatPerc;
    }

    public String getTailCatPerc() {
        return tailCatPerc;
    }

    public void setTailCatPercRelType(String tailCatPercRelType) {
        this.tailCatPercRelType = tailCatPercRelType;
    }

    public String getTailCatPercRelType() {
        return tailCatPercRelType;
    }

    public void setLowMultValue(String lowMultValue) {
        this.lowMultValue = lowMultValue;
    }

    public String getLowMultValue() {
        return lowMultValue;
    }

    public void setHighMultValue(String highMultValue) {
        this.highMultValue = highMultValue;
    }

    public String getHighMultValue() {
        return highMultValue;
    }

    public void setLowMultFeeRelState(String lowMultFeeRelState) {
        this.lowMultFeeRelState = lowMultFeeRelState;
    }

    public String getLowMultFeeRelState() {
        return lowMultFeeRelState;
    }

    public void setLowMultFeeRelType(String lowMultFeeRelType) {
        this.lowMultFeeRelType = lowMultFeeRelType;
    }

    public String getLowMultFeeRelType() {
        return lowMultFeeRelType;
    }

    public void setHighMultFeeRelState(String highMultFeeRelState) {
        this.highMultFeeRelState = highMultFeeRelState;
    }

    public String getHighMultFeeRelState() {
        return highMultFeeRelState;
    }

    public void setHighMultFeeRelType(String highMultFeeRelType) {
        this.highMultFeeRelType = highMultFeeRelType;
    }

    public String getHighMultFeeRelType() {
        return highMultFeeRelType;
    }

    public void setLowFeeRelRate(String lowFeeRelRate) {
        this.lowFeeRelRate = lowFeeRelRate;
    }

    public String getLowFeeRelRate() {
        return lowFeeRelRate;
    }

    public void setHighFeeRelRate(String highFeeRelRate) {
        this.highFeeRelRate = highFeeRelRate;
    }

    public String getHighFeeRelRate() {
        return highFeeRelRate;
    }

    public void setMiddleStatus(String middleStatus) {
        this.middleStatus = middleStatus;
    }

    public String getMiddleStatus() {
        return middleStatus;
    }

    public void setBackCode(String backCode) {
        this.backCode = backCode;
    }

    public String getBackCode() {
        return backCode;
    }

    public void setBackName(String backName) {
        this.backName = backName;
    }

    public String getBackName() {
        return backName;
    }

    public void setBackCodeSt(String backCodeSt) {
        this.backCodeSt = backCodeSt;
    }

    public String getBackCodeSt() {
        return backCodeSt;
    }

    public void setBackNameSt(String backNameSt) {
        this.backNameSt = backNameSt;
    }

    public String getBackNameSt() {
        return backNameSt;
    }

    public void setBackCodeNd(String backCodeNd) {
        this.backCodeNd = backCodeNd;
    }

    public String getBackCodeNd() {
        return backCodeNd;
    }

    public void setBackNameNd(String backNameNd) {
        this.backNameNd = backNameNd;
    }

    public String getBackNameNd() {
        return backNameNd;
    }

    public void setHeadDiseaseDayState(String headDiseaseDayState) {
        this.headDiseaseDayState = headDiseaseDayState;
    }

    public String getHeadDiseaseDayState() {
        return headDiseaseDayState;
    }

    public void setHeadDiseaseDay(String headDiseaseDay) {
        this.headDiseaseDay = headDiseaseDay;
    }

    public String getHeadDiseaseDay() {
        return headDiseaseDay;
    }

    public void setHeadDiseaseDayRelType(String headDiseaseDayRelType) {
        this.headDiseaseDayRelType = headDiseaseDayRelType;
    }

    public String getHeadDiseaseDayRelType() {
        return headDiseaseDayRelType;
    }

    public void setTailDiseaseDay(String tailDiseaseDay) {
        this.tailDiseaseDay = tailDiseaseDay;
    }

    public String getTailDiseaseDay() {
        return tailDiseaseDay;
    }

    public void setTailDiseaseDayRelType(String tailDiseaseDayRelType) {
        this.tailDiseaseDayRelType = tailDiseaseDayRelType;
    }

    public String getTailDiseaseDayRelType() {
        return tailDiseaseDayRelType;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("grouperCalcRelsId", getGrouperCalcRelsId())
                .append("grouperCalcInfoId", getGrouperCalcInfoId())
                .append("relSort", getRelSort())
                .append("headCatMultState", getHeadCatMultState())
                .append("headCatMult", getHeadCatMult())
                .append("headCatMultRelType", getHeadCatMultRelType())
                .append("tailCatMult", getTailCatMult())
                .append("tailCatMultRelType", getTailCatMultRelType())
                .append("headCatPercState", getHeadCatPercState())
                .append("headCatPerc", getHeadCatPerc())
                .append("headCatPercRelType", getHeadCatPercRelType())
                .append("tailCatPerc", getTailCatPerc())
                .append("tailCatPercRelType", getTailCatPercRelType())
                .append("lowMultValue", getLowMultValue())
                .append("highMultValue", getHighMultValue())
                .append("lowMultFeeRelState", getLowMultFeeRelState())
                .append("lowMultFeeRelType", getLowMultFeeRelType())
                .append("highMultFeeRelState", getHighMultFeeRelState())
                .append("highMultFeeRelType", getHighMultFeeRelType())
                .append("lowFeeRelRate", getLowFeeRelRate())
                .append("highFeeRelRate", getHighFeeRelRate())
                .append("middleStatus", getMiddleStatus())
                .append("backCode", getBackCode())
                .append("backName", getBackName())
                .append("backCodeSt", getBackCodeSt())
                .append("backNameSt", getBackNameSt())
                .append("backCodeNd", getBackCodeNd())
                .append("backNameNd", getBackNameNd())
                .append("headDiseaseDayState", getHeadDiseaseDayState())
                .append("headDiseaseDay", getHeadDiseaseDay())
                .append("headDiseaseDayRelType", getHeadDiseaseDayRelType())
                .append("tailDiseaseDay", getTailDiseaseDay())
                .append("tailDiseaseDayRelType", getTailDiseaseDayRelType())
                .append("statusCd", getStatusCd())
                .append("createStaff", getCreateStaff())
                .append("createDate", getCreateDate())
                .append("updateDate", getUpdateDate())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

package com.org.dsmms.busi.settl.domain;



import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页STANDARD信息对象 mdedrecords_standard_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsStandardInfo extends BaseEntity {
    /**
     * 记录主键
     */
    private Long mdedrecordsStandardInfoId;

    /**
     * 病案首页基本信息表主键
     */
    @Excel(name = "病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 医疗付费方式
     */
    @Excel(name = "医疗付费方式")
    private String standardA46c;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String standardA12c;

    /**
     * 国籍
     */
    @Excel(name = "国籍")
    private String standardA15c;

    /**
     * 婚姻
     */
    @Excel(name = "婚姻")
    private String standardA21c;

    /**
     * 职业
     */
    @Excel(name = "职业")
    private String standardA38c;

    /**
     * 民族
     */
    @Excel(name = "民族")
    private String standardA19c;

    /**
     * 证件类别
     */
    @Excel(name = "证件类别")
    private String standardA20n;

    /**
     * 证件号码
     */
    @Excel(name = "证件号码")
    private String standardA20;

    /**
     * 出生地址
     */
    @Excel(name = "出生地址")
    private String standardA22;

    /**
     * 籍贯省（自治区、直辖市）
     */
    @Excel(name = "籍贯省", readConverterExp = "自=治区、直辖市")
    private String standardA23c;

    /**
     * 户口地址
     */
    @Excel(name = "户口地址")
    private String standardA24;

    /**
     * 现住址
     */
    @Excel(name = "现住址")
    private String standardA26;

    /**
     * 工作单位及地址
     */
    @Excel(name = "工作单位及地址")
    private String standardA29;

    /**
     * 联系人关系
     */
    @Excel(name = "联系人关系")
    private String standardA33c;

    /**
     * 联系人地址
     */
    @Excel(name = "联系人地址")
    private String standardA34;

    /**
     * 入院途径
     */
    @Excel(name = "入院途径")
    private String standardB11c;

    /**
     * 入院科别
     */
    @Excel(name = "入院科别")
    private String standardB13c;

    /**
     * 转科科别
     */
    @Excel(name = "转科科别")
    private String standardB21c;

    /**
     * 出院科别
     */
    @Excel(name = "出院科别")
    private String standardCykb;

    /**
     * 门(急)诊诊断(中医诊断)
     */
    @Excel(name = "门(急)诊诊断(中医诊断)")
    private String standardMzdZyzd;

    /**
     * 门（急）诊诊断名称
     */
    @Excel(name = "门", readConverterExp = "急=")
    private String standardC02n;

    /**
     * 过敏药物名称
     */
    @Excel(name = "过敏药物名称")
    private String standardC25;

    /**
     * ABO血型
     */
    @Excel(name = "ABO血型")
    private String standardC26c;

    /**
     * Rh血型
     */
    @Excel(name = "Rh血型")
    private String standardC27c;

    /**
     * 离院方式
     */
    @Excel(name = "离院方式")
    private String standardB34c;

    /**
     * 入院诊断名称
     */
    @Excel(name = "入院诊断名称")
    private String standardF03n;

    public void setMdedrecordsStandardInfoId(Long mdedrecordsStandardInfoId) {
        this.mdedrecordsStandardInfoId = mdedrecordsStandardInfoId;
    }

    public Long getMdedrecordsStandardInfoId() {
        return mdedrecordsStandardInfoId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setStandardA46c(String standardA46c) {
        this.standardA46c = standardA46c;
    }

    public String getStandardA46c() {
        return standardA46c;
    }

    public void setStandardA12c(String standardA12c) {
        this.standardA12c = standardA12c;
    }

    public String getStandardA12c() {
        return standardA12c;
    }

    public void setStandardA15c(String standardA15c) {
        this.standardA15c = standardA15c;
    }

    public String getStandardA15c() {
        return standardA15c;
    }

    public void setStandardA21c(String standardA21c) {
        this.standardA21c = standardA21c;
    }

    public String getStandardA21c() {
        return standardA21c;
    }

    public void setStandardA38c(String standardA38c) {
        this.standardA38c = standardA38c;
    }

    public String getStandardA38c() {
        return standardA38c;
    }

    public void setStandardA19c(String standardA19c) {
        this.standardA19c = standardA19c;
    }

    public String getStandardA19c() {
        return standardA19c;
    }

    public void setStandardA20n(String standardA20n) {
        this.standardA20n = standardA20n;
    }

    public String getStandardA20n() {
        return standardA20n;
    }

    public void setStandardA20(String standardA20) {
        this.standardA20 = standardA20;
    }

    public String getStandardA20() {
        return standardA20;
    }

    public void setStandardA22(String standardA22) {
        this.standardA22 = standardA22;
    }

    public String getStandardA22() {
        return standardA22;
    }

    public void setStandardA23c(String standardA23c) {
        this.standardA23c = standardA23c;
    }

    public String getStandardA23c() {
        return standardA23c;
    }

    public void setStandardA24(String standardA24) {
        this.standardA24 = standardA24;
    }

    public String getStandardA24() {
        return standardA24;
    }

    public void setStandardA26(String standardA26) {
        this.standardA26 = standardA26;
    }

    public String getStandardA26() {
        return standardA26;
    }

    public void setStandardA29(String standardA29) {
        this.standardA29 = standardA29;
    }

    public String getStandardA29() {
        return standardA29;
    }

    public void setStandardA33c(String standardA33c) {
        this.standardA33c = standardA33c;
    }

    public String getStandardA33c() {
        return standardA33c;
    }

    public void setStandardA34(String standardA34) {
        this.standardA34 = standardA34;
    }

    public String getStandardA34() {
        return standardA34;
    }

    public void setStandardB11c(String standardB11c) {
        this.standardB11c = standardB11c;
    }

    public String getStandardB11c() {
        return standardB11c;
    }

    public void setStandardB13c(String standardB13c) {
        this.standardB13c = standardB13c;
    }

    public String getStandardB13c() {
        return standardB13c;
    }

    public void setStandardB21c(String standardB21c) {
        this.standardB21c = standardB21c;
    }

    public String getStandardB21c() {
        return standardB21c;
    }

    public void setStandardCykb(String standardCykb) {
        this.standardCykb = standardCykb;
    }

    public String getStandardCykb() {
        return standardCykb;
    }

    public void setStandardMzdZyzd(String standardMzdZyzd) {
        this.standardMzdZyzd = standardMzdZyzd;
    }

    public String getStandardMzdZyzd() {
        return standardMzdZyzd;
    }

    public void setStandardC02n(String standardC02n) {
        this.standardC02n = standardC02n;
    }

    public String getStandardC02n() {
        return standardC02n;
    }

    public void setStandardC25(String standardC25) {
        this.standardC25 = standardC25;
    }

    public String getStandardC25() {
        return standardC25;
    }

    public void setStandardC26c(String standardC26c) {
        this.standardC26c = standardC26c;
    }

    public String getStandardC26c() {
        return standardC26c;
    }

    public void setStandardC27c(String standardC27c) {
        this.standardC27c = standardC27c;
    }

    public String getStandardC27c() {
        return standardC27c;
    }

    public void setStandardB34c(String standardB34c) {
        this.standardB34c = standardB34c;
    }

    public String getStandardB34c() {
        return standardB34c;
    }

    public void setStandardF03n(String standardF03n) {
        this.standardF03n = standardF03n;
    }

    public String getStandardF03n() {
        return standardF03n;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsStandardInfoId", getMdedrecordsStandardInfoId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("standardA46c", getStandardA46c())
                .append("standardA12c", getStandardA12c())
                .append("standardA15c", getStandardA15c())
                .append("standardA21c", getStandardA21c())
                .append("standardA38c", getStandardA38c())
                .append("standardA19c", getStandardA19c())
                .append("standardA20n", getStandardA20n())
                .append("standardA20", getStandardA20())
                .append("standardA22", getStandardA22())
                .append("standardA23c", getStandardA23c())
                .append("standardA24", getStandardA24())
                .append("standardA26", getStandardA26())
                .append("standardA29", getStandardA29())
                .append("standardA33c", getStandardA33c())
                .append("standardA34", getStandardA34())
                .append("standardB11c", getStandardB11c())
                .append("standardB13c", getStandardB13c())
                .append("standardB21c", getStandardB21c())
                .append("standardCykb", getStandardCykb())
                .append("standardMzdZyzd", getStandardMzdZyzd())
                .append("standardC02n", getStandardC02n())
                .append("standardC25", getStandardC25())
                .append("standardC26c", getStandardC26c())
                .append("standardC27c", getStandardC27c())
                .append("standardB34c", getStandardB34c())
                .append("standardF03n", getStandardF03n())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("remark", getRemark())
                .toString();
    }
}

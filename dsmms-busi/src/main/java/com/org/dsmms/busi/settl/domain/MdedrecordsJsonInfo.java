package com.org.dsmms.busi.settl.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.core.domain.BaseEntity;

/**
 * 病案首页JSON信息对象 mdedrecords_json_info
 *
 * @author Captain
 * @date 2022-11-06
 */
public class MdedrecordsJsonInfo extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 记录主键
     */
    private Long mdedrecordsJsonInfoId;

    /**
     * 病案首页基本信息表主键
     */
    @Excel(name = "病案首页基本信息表主键")
    private Long mdedrecordsInfoId;

    /**
     * 医疗付费方式
     */
    @Excel(name = "医疗付费方式")
    private String jsonA46c;

    /**
     * 性别
     */
    @Excel(name = "性别")
    private String jsonA12c;

    /**
     * 国籍
     */
    @Excel(name = "国籍")
    private String jsonA15c;

    /**
     * 婚姻
     */
    @Excel(name = "婚姻")
    private String jsonA21c;

    /**
     * 职业
     */
    @Excel(name = "职业")
    private String jsonA38c;

    /**
     * 民族
     */
    @Excel(name = "民族")
    private String jsonA19c;

    /**
     * 证件类别
     */
    @Excel(name = "证件类别")
    private String jsonA20n;

    /**
     * 证件号码
     */
    @Excel(name = "证件号码")
    private String jsonA20;

    /**
     * 出生地址-省
     */
    @Excel(name = "出生地址-省")
    private String jsonA22Province;

    /**
     * 出生地址-市
     */
    @Excel(name = "出生地址-市")
    private String jsonA22City;

    /**
     * 出生地址-区县
     */
    @Excel(name = "出生地址-区县")
    private String jsonA22Area;

    /**
     * 出生地址-详细地址
     */
    @Excel(name = "出生地址-详细地址")
    private String jsonA22Detail;

    /**
     * 籍贯-省
     */
    @Excel(name = "籍贯-省")
    private String jsonA23cProvince;

    /**
     * 籍贯-市
     */
    @Excel(name = "籍贯-市")
    private String jsonA23cCity;

    /**
     * 籍贯-区县
     */
    @Excel(name = "籍贯-区县")
    private String jsonA23cArea;

    /**
     * 籍贯-详细地址
     */
    @Excel(name = "籍贯-详细地址")
    private String jsonA23cDetail;

    /**
     * 户口地址-省
     */
    @Excel(name = "户口地址-省")
    private String jsonA24Province;

    /**
     * 户口地址-市
     */
    @Excel(name = "户口地址-市")
    private String jsonA24City;

    /**
     * 户口地址-区县
     */
    @Excel(name = "户口地址-区县")
    private String jsonA24Area;

    /**
     * 户口地址-详细地址
     */
    @Excel(name = "户口地址-详细地址")
    private String jsonA24Detail;

    /**
     * 现住址-省
     */
    @Excel(name = "现住址-省")
    private String jsonA26Province;

    /**
     * 现住址-市
     */
    @Excel(name = "现住址-市")
    private String jsonA26City;

    /**
     * 现住址-区县
     */
    @Excel(name = "现住址-区县")
    private String jsonA26Area;

    /**
     * 现住址-详细地址
     */
    @Excel(name = "现住址-详细地址")
    private String jsonA26Detail;

    /**
     * 工作单位及地址-省
     */
    @Excel(name = "工作单位及地址-省")
    private String jsonA29Province;

    /**
     * 工作单位及地址-市
     */
    @Excel(name = "工作单位及地址-市")
    private String jsonA29City;

    /**
     * 工作单位及地址-区县
     */
    @Excel(name = "工作单位及地址-区县")
    private String jsonA29Area;

    /**
     * 工作单位及地址-详细地址
     */
    @Excel(name = "工作单位及地址-详细地址")
    private String jsonA29Detail;

    /**
     * 联系人关系
     */
    @Excel(name = "联系人关系")
    private String jsonA33c;

    /**
     * 联系人地址-省
     */
    @Excel(name = "联系人地址-省")
    private String jsonA34Province;

    /**
     * 联系人地址-市
     */
    @Excel(name = "联系人地址-市")
    private String jsonA34City;

    /**
     * 联系人地址-区县
     */
    @Excel(name = "联系人地址-区县")
    private String jsonA34Area;

    /**
     * 联系人地址-详细地址
     */
    @Excel(name = "联系人地址-详细地址")
    private String jsonA34Detail;

    /**
     * 入院途径
     */
    @Excel(name = "入院途径")
    private String jsonB11c;

    /**
     * 入院科别
     */
    @Excel(name = "入院科别")
    private String jsonB13c;

    /**
     * 转科科别
     */
    @Excel(name = "转科科别")
    private String jsonB21c;

    /**
     * 出院科别
     */
    @Excel(name = "出院科别")
    private String jsonCykb;

    public void setMdedrecordsJsonInfoId(Long mdedrecordsJsonInfoId) {
        this.mdedrecordsJsonInfoId = mdedrecordsJsonInfoId;
    }

    public Long getMdedrecordsJsonInfoId() {
        return mdedrecordsJsonInfoId;
    }

    public void setMdedrecordsInfoId(Long mdedrecordsInfoId) {
        this.mdedrecordsInfoId = mdedrecordsInfoId;
    }

    public Long getMdedrecordsInfoId() {
        return mdedrecordsInfoId;
    }

    public void setJsonA46c(String jsonA46c) {
        this.jsonA46c = jsonA46c;
    }

    public String getJsonA46c() {
        return jsonA46c;
    }

    public void setJsonA12c(String jsonA12c) {
        this.jsonA12c = jsonA12c;
    }

    public String getJsonA12c() {
        return jsonA12c;
    }

    public void setJsonA15c(String jsonA15c) {
        this.jsonA15c = jsonA15c;
    }

    public String getJsonA15c() {
        return jsonA15c;
    }

    public void setJsonA21c(String jsonA21c) {
        this.jsonA21c = jsonA21c;
    }

    public String getJsonA21c() {
        return jsonA21c;
    }

    public void setJsonA38c(String jsonA38c) {
        this.jsonA38c = jsonA38c;
    }

    public String getJsonA38c() {
        return jsonA38c;
    }

    public void setJsonA19c(String jsonA19c) {
        this.jsonA19c = jsonA19c;
    }

    public String getJsonA19c() {
        return jsonA19c;
    }

    public void setJsonA20n(String jsonA20n) {
        this.jsonA20n = jsonA20n;
    }

    public String getJsonA20n() {
        return jsonA20n;
    }

    public void setJsonA20(String jsonA20) {
        this.jsonA20 = jsonA20;
    }

    public String getJsonA20() {
        return jsonA20;
    }

    public void setJsonA22Province(String jsonA22Province) {
        this.jsonA22Province = jsonA22Province;
    }

    public String getJsonA22Province() {
        return jsonA22Province;
    }

    public void setJsonA22City(String jsonA22City) {
        this.jsonA22City = jsonA22City;
    }

    public String getJsonA22City() {
        return jsonA22City;
    }

    public void setJsonA22Area(String jsonA22Area) {
        this.jsonA22Area = jsonA22Area;
    }

    public String getJsonA22Area() {
        return jsonA22Area;
    }

    public void setJsonA22Detail(String jsonA22Detail) {
        this.jsonA22Detail = jsonA22Detail;
    }

    public String getJsonA22Detail() {
        return jsonA22Detail;
    }

    public void setJsonA23cProvince(String jsonA23cProvince) {
        this.jsonA23cProvince = jsonA23cProvince;
    }

    public String getJsonA23cProvince() {
        return jsonA23cProvince;
    }

    public void setJsonA23cCity(String jsonA23cCity) {
        this.jsonA23cCity = jsonA23cCity;
    }

    public String getJsonA23cCity() {
        return jsonA23cCity;
    }

    public void setJsonA23cArea(String jsonA23cArea) {
        this.jsonA23cArea = jsonA23cArea;
    }

    public String getJsonA23cArea() {
        return jsonA23cArea;
    }

    public void setJsonA23cDetail(String jsonA23cDetail) {
        this.jsonA23cDetail = jsonA23cDetail;
    }

    public String getJsonA23cDetail() {
        return jsonA23cDetail;
    }

    public void setJsonA24Province(String jsonA24Province) {
        this.jsonA24Province = jsonA24Province;
    }

    public String getJsonA24Province() {
        return jsonA24Province;
    }

    public void setJsonA24City(String jsonA24City) {
        this.jsonA24City = jsonA24City;
    }

    public String getJsonA24City() {
        return jsonA24City;
    }

    public void setJsonA24Area(String jsonA24Area) {
        this.jsonA24Area = jsonA24Area;
    }

    public String getJsonA24Area() {
        return jsonA24Area;
    }

    public void setJsonA24Detail(String jsonA24Detail) {
        this.jsonA24Detail = jsonA24Detail;
    }

    public String getJsonA24Detail() {
        return jsonA24Detail;
    }

    public void setJsonA26Province(String jsonA26Province) {
        this.jsonA26Province = jsonA26Province;
    }

    public String getJsonA26Province() {
        return jsonA26Province;
    }

    public void setJsonA26City(String jsonA26City) {
        this.jsonA26City = jsonA26City;
    }

    public String getJsonA26City() {
        return jsonA26City;
    }

    public void setJsonA26Area(String jsonA26Area) {
        this.jsonA26Area = jsonA26Area;
    }

    public String getJsonA26Area() {
        return jsonA26Area;
    }

    public void setJsonA26Detail(String jsonA26Detail) {
        this.jsonA26Detail = jsonA26Detail;
    }

    public String getJsonA26Detail() {
        return jsonA26Detail;
    }

    public void setJsonA29Province(String jsonA29Province) {
        this.jsonA29Province = jsonA29Province;
    }

    public String getJsonA29Province() {
        return jsonA29Province;
    }

    public void setJsonA29City(String jsonA29City) {
        this.jsonA29City = jsonA29City;
    }

    public String getJsonA29City() {
        return jsonA29City;
    }

    public void setJsonA29Area(String jsonA29Area) {
        this.jsonA29Area = jsonA29Area;
    }

    public String getJsonA29Area() {
        return jsonA29Area;
    }

    public void setJsonA29Detail(String jsonA29Detail) {
        this.jsonA29Detail = jsonA29Detail;
    }

    public String getJsonA29Detail() {
        return jsonA29Detail;
    }

    public void setJsonA33c(String jsonA33c) {
        this.jsonA33c = jsonA33c;
    }

    public String getJsonA33c() {
        return jsonA33c;
    }

    public void setJsonA34Province(String jsonA34Province) {
        this.jsonA34Province = jsonA34Province;
    }

    public String getJsonA34Province() {
        return jsonA34Province;
    }

    public void setJsonA34City(String jsonA34City) {
        this.jsonA34City = jsonA34City;
    }

    public String getJsonA34City() {
        return jsonA34City;
    }

    public void setJsonA34Area(String jsonA34Area) {
        this.jsonA34Area = jsonA34Area;
    }

    public String getJsonA34Area() {
        return jsonA34Area;
    }

    public void setJsonA34Detail(String jsonA34Detail) {
        this.jsonA34Detail = jsonA34Detail;
    }

    public String getJsonA34Detail() {
        return jsonA34Detail;
    }

    public void setJsonB11c(String jsonB11c) {
        this.jsonB11c = jsonB11c;
    }

    public String getJsonB11c() {
        return jsonB11c;
    }

    public void setJsonB13c(String jsonB13c) {
        this.jsonB13c = jsonB13c;
    }

    public String getJsonB13c() {
        return jsonB13c;
    }

    public void setJsonB21c(String jsonB21c) {
        this.jsonB21c = jsonB21c;
    }

    public String getJsonB21c() {
        return jsonB21c;
    }

    public void setJsonCykb(String jsonCykb) {
        this.jsonCykb = jsonCykb;
    }

    public String getJsonCykb() {
        return jsonCykb;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("mdedrecordsJsonInfoId", getMdedrecordsJsonInfoId())
                .append("mdedrecordsInfoId", getMdedrecordsInfoId())
                .append("jsonA46c", getJsonA46c())
                .append("jsonA12c", getJsonA12c())
                .append("jsonA15c", getJsonA15c())
                .append("jsonA21c", getJsonA21c())
                .append("jsonA38c", getJsonA38c())
                .append("jsonA19c", getJsonA19c())
                .append("jsonA20n", getJsonA20n())
                .append("jsonA20", getJsonA20())
                .append("jsonA22Province", getJsonA22Province())
                .append("jsonA22City", getJsonA22City())
                .append("jsonA22Area", getJsonA22Area())
                .append("jsonA22Detail", getJsonA22Detail())
                .append("jsonA23cProvince", getJsonA23cProvince())
                .append("jsonA23cCity", getJsonA23cCity())
                .append("jsonA23cArea", getJsonA23cArea())
                .append("jsonA23cDetail", getJsonA23cDetail())
                .append("jsonA24Province", getJsonA24Province())
                .append("jsonA24City", getJsonA24City())
                .append("jsonA24Area", getJsonA24Area())
                .append("jsonA24Detail", getJsonA24Detail())
                .append("jsonA26Province", getJsonA26Province())
                .append("jsonA26City", getJsonA26City())
                .append("jsonA26Area", getJsonA26Area())
                .append("jsonA26Detail", getJsonA26Detail())
                .append("jsonA29Province", getJsonA29Province())
                .append("jsonA29City", getJsonA29City())
                .append("jsonA29Area", getJsonA29Area())
                .append("jsonA29Detail", getJsonA29Detail())
                .append("jsonA33c", getJsonA33c())
                .append("jsonA34Province", getJsonA34Province())
                .append("jsonA34City", getJsonA34City())
                .append("jsonA34Area", getJsonA34Area())
                .append("jsonA34Detail", getJsonA34Detail())
                .append("jsonB11c", getJsonB11c())
                .append("jsonB13c", getJsonB13c())
                .append("jsonB21c", getJsonB21c())
                .append("jsonCykb", getJsonCykb())
                .append("createDate", getCreateDate())
                .append("statusDate", getStatusDate())
                .append("updateDate", getUpdateDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .append("REMARK", getRemark())
                .toString();
    }
}

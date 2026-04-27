package com.org.dsmms.busi.settl.domain;

import com.org.dsmms.common.core.domain.BaseEntity;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 地址信息对象 address_info
 *
 * @author Captain
 * @date 2023-05-14
 */
public class AddressInfo extends BaseEntity {

    /**
     * 记录主键
     */
    private Long addressInfoId;

    /**
     * 记录患者基本信息表主键
     */
    private Long patientInfoId;

    /**
     * 患者ID(患者唯一)
     */
    private String patientId;

    /**
     * 地址类型，attr_nbr=201010150
     */
    private String addressType;

    /**
     * 地址编码，系统内部编码
     */
    private String addressCode;

    /**
     * 地址信息
     */
    private String address;

    /**
     * 地址全文
     */
    private String fullAddress;

    /**
     * 地址简写
     */
    private String abbrAddress;

    /**
     * 国家名称
     */
    private String nationName;

    /**
     * 国家编码
     */
    private String nationCode;

    /**
     * 省名称
     */
    private String provinceName;

    /**
     * 省编码
     */
    private String provinceCode;

    /**
     * 市名称
     */
    private String cityName;

    /**
     * 市编码
     */
    private String cityCode;

    /**
     * 县名称
     */
    private String residenceName;

    /**
     * 县编码
     */
    private String residenceCode;

    /**
     * 乡镇名称
     */
    private String townshipName;

    /**
     * 乡镇编码
     */
    private String townshipCode;

    /**
     * 地址邮政编码
     */
    private String postCode;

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

    public void setAddressInfoId(Long addressInfoId) {
        this.addressInfoId = addressInfoId;
    }

    public Long getAddressInfoId() {
        return addressInfoId;
    }

    public void setPatientInfoId(Long patientInfoId) {
        this.patientInfoId = patientInfoId;
    }

    public Long getPatientInfoId() {
        return patientInfoId;
    }

    public void setPatientId(String patientId) {
        this.patientId = patientId;
    }

    public String getPatientId() {
        return patientId;
    }

    public void setAddressType(String addressType) {
        this.addressType = addressType;
    }

    public String getAddressType() {
        return addressType;
    }

    public void setAddressCode(String addressCode) {
        this.addressCode = addressCode;
    }

    public String getAddressCode() {
        return addressCode;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setFullAddress(String fullAddress) {
        this.fullAddress = fullAddress;
    }

    public String getFullAddress() {
        return fullAddress;
    }

    public void setAbbrAddress(String abbrAddress) {
        this.abbrAddress = abbrAddress;
    }

    public String getAbbrAddress() {
        return abbrAddress;
    }

    public void setNationName(String nationName) {
        this.nationName = nationName;
    }

    public String getNationName() {
        return nationName;
    }

    public void setNationCode(String nationCode) {
        this.nationCode = nationCode;
    }

    public String getNationCode() {
        return nationCode;
    }

    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }

    public String getProvinceName() {
        return provinceName;
    }

    public void setProvinceCode(String provinceCode) {
        this.provinceCode = provinceCode;
    }

    public String getProvinceCode() {
        return provinceCode;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public String getCityName() {
        return cityName;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public String getCityCode() {
        return cityCode;
    }

    public void setResidenceName(String residenceName) {
        this.residenceName = residenceName;
    }

    public String getResidenceName() {
        return residenceName;
    }

    public void setResidenceCode(String residenceCode) {
        this.residenceCode = residenceCode;
    }

    public String getResidenceCode() {
        return residenceCode;
    }

    public void setTownshipName(String townshipName) {
        this.townshipName = townshipName;
    }

    public String getTownshipName() {
        return townshipName;
    }

    public void setTownshipCode(String townshipCode) {
        this.townshipCode = townshipCode;
    }

    public String getTownshipCode() {
        return townshipCode;
    }

    public void setPostCode(String postCode) {
        this.postCode = postCode;
    }

    public String getPostCode() {
        return postCode;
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
                .append("addressInfoId", getAddressInfoId())
                .append("patientInfoId", getPatientInfoId())
                .append("patientId", getPatientId())
                .append("addressType", getAddressType())
                .append("addressCode", getAddressCode())
                .append("address", getAddress())
                .append("fullAddress", getFullAddress())
                .append("abbrAddress", getAbbrAddress())
                .append("nationName", getNationName())
                .append("nationCode", getNationCode())
                .append("provinceName", getProvinceName())
                .append("provinceCode", getProvinceCode())
                .append("cityName", getCityName())
                .append("cityCode", getCityCode())
                .append("residenceName", getResidenceName())
                .append("residenceCode", getResidenceCode())
                .append("townshipName", getTownshipName())
                .append("townshipCode", getTownshipCode())
                .append("postCode", getPostCode())
                .append("backCode", getBackCode())
                .append("backCodeSt", getBackCodeSt())
                .append("backCodeNd", getBackCodeNd())
                .append("statusCd", getStatusCd())
                .append("updateTime", getUpdateTime())
                .append("createTime", getCreateTime())
                .append("statusDate", getStatusDate())
                .append("createStaff", getCreateStaff())
                .append("updateStaff", getUpdateStaff())
                .toString();
    }
}

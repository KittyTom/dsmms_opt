package com.org.dsmms.busi.settl.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 地址信息历史对象 address_info_his
 *
 * @author Captain
 * @date 2023-05-14
 */
public class AddressInfoHis extends AddressInfo {

    /**
     * 记录主键
     */
    private Long addressInfoHisId;

    /**
     * 历史转储时间
     */
    private Date dumpDate;

    /**
     * 历史转储员工
     */
    private String dumpStaff;

    public void setAddressInfoHisId(Long addressInfoHisId) {
        this.addressInfoHisId = addressInfoHisId;
    }

    public Long getAddressInfoHisId() {
        return addressInfoHisId;
    }

    public void setDumpDate(Date dumpDate) {
        this.dumpDate = dumpDate;
    }

    public Date getDumpDate() {
        return dumpDate;
    }

    public void setDumpStaff(String dumpStaff) {
        this.dumpStaff = dumpStaff;
    }

    public String getDumpStaff() {
        return dumpStaff;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
                .append("addressInfoHisId", getAddressInfoHisId())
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
                .append("dumpDate", getDumpDate())
                .append("dumpStaff", getDumpStaff())
                .toString();
    }
}

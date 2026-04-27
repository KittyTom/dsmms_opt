package com.org.dsmms.busi.attr.domain;

import com.org.dsmms.common.core.domain.BaseEntity;

import java.util.List;
import java.util.Objects;

/**
 * 天气对象
 *
 * @author Captain
 * @date 2022-11-07
 */
public class WeatherVo extends BaseEntity {

    private String city;
    private String cityEn;
    private String cityid;
    private String country;
    private String countryEn;
    private List<WeatherItem> data;
    private String nums;
    private String update_time;

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCityEn() {
        return cityEn;
    }

    public void setCityEn(String cityEn) {
        this.cityEn = cityEn;
    }

    public String getCityid() {
        return cityid;
    }

    public void setCityid(String cityid) {
        this.cityid = cityid;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCountryEn() {
        return countryEn;
    }

    public void setCountryEn(String countryEn) {
        this.countryEn = countryEn;
    }

    public List<WeatherItem> getData() {
        return data;
    }

    public void setData(List<WeatherItem> data) {
        this.data = data;
    }

    public String getNums() {
        return nums;
    }

    public void setNums(String nums) {
        this.nums = nums;
    }

    public String getUpdate_time() {
        return update_time;
    }

    public void setUpdate_time(String update_time) {
        this.update_time = update_time;
    }

    @Override
    public String toString() {
        return "WeatherVo{" +
                "city='" + city + '\'' +
                ", cityEn='" + cityEn + '\'' +
                ", cityid='" + cityid + '\'' +
                ", country='" + country + '\'' +
                ", countryEn='" + countryEn + '\'' +
                ", data=" + data +
                ", nums='" + nums + '\'' +
                ", update_time='" + update_time + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WeatherVo)) return false;
        WeatherVo weatherVo = (WeatherVo) o;
        return Objects.equals(city, weatherVo.city) && Objects.equals(cityEn, weatherVo.cityEn) && Objects.equals(cityid, weatherVo.cityid) && Objects.equals(country, weatherVo.country) && Objects.equals(countryEn, weatherVo.countryEn) && Objects.equals(data, weatherVo.data) && Objects.equals(nums, weatherVo.nums) && Objects.equals(update_time, weatherVo.update_time);
    }

    @Override
    public int hashCode() {
        return Objects.hash(city, cityEn, cityid, country, countryEn, data, nums, update_time);
    }
}

package com.org.dsmms.busi.attr.domain;

import com.org.dsmms.common.core.domain.BaseEntity;

import java.util.List;
import java.util.Objects;

/**
 * 天气详细对象
 *
 * @author Captain
 * @date 2022-11-07
 */
public class WeatherItem extends BaseEntity {

    private String air;
    private String air_level;
    private String air_tips;
    private List<String> alarm;
    private String date;
    private String day;
    private String humidity;
    private String moonPhrase;
    private String moonrise;
    private String moonset;
    private String narrative;
    private String phrase;
    private String pressure;
    private String rain;
    private String sunrise;
    private String sunset;
    private String tem;
    private String tem1;
    private String tem2;
    private String uvDescription;
    private String uvIndex;
    private String visibility;
    private String wea;
    private String wea_day;
    private String wea_day_img;
    private String wea_img;
    private String wea_night;
    private String wea_night_img;
    private String week;
    private List<String> win;
    private String win_meter;
    private String win_speed;

    public String getAir() {
        return air;
    }

    public void setAir(String air) {
        this.air = air;
    }

    public String getAir_level() {
        return air_level;
    }

    public void setAir_level(String air_level) {
        this.air_level = air_level;
    }

    public String getAir_tips() {
        return air_tips;
    }

    public void setAir_tips(String air_tips) {
        this.air_tips = air_tips;
    }

    public List<String> getAlarm() {
        return alarm;
    }

    public void setAlarm(List<String> alarm) {
        this.alarm = alarm;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getHumidity() {
        return humidity;
    }

    public void setHumidity(String humidity) {
        this.humidity = humidity;
    }

    public String getMoonPhrase() {
        return moonPhrase;
    }

    public void setMoonPhrase(String moonPhrase) {
        this.moonPhrase = moonPhrase;
    }

    public String getMoonrise() {
        return moonrise;
    }

    public void setMoonrise(String moonrise) {
        this.moonrise = moonrise;
    }

    public String getMoonset() {
        return moonset;
    }

    public void setMoonset(String moonset) {
        this.moonset = moonset;
    }

    public String getNarrative() {
        return narrative;
    }

    public void setNarrative(String narrative) {
        this.narrative = narrative;
    }

    public String getPhrase() {
        return phrase;
    }

    public void setPhrase(String phrase) {
        this.phrase = phrase;
    }

    public String getPressure() {
        return pressure;
    }

    public void setPressure(String pressure) {
        this.pressure = pressure;
    }

    public String getRain() {
        return rain;
    }

    public void setRain(String rain) {
        this.rain = rain;
    }

    public String getSunrise() {
        return sunrise;
    }

    public void setSunrise(String sunrise) {
        this.sunrise = sunrise;
    }

    public String getSunset() {
        return sunset;
    }

    public void setSunset(String sunset) {
        this.sunset = sunset;
    }

    public String getTem() {
        return tem;
    }

    public void setTem(String tem) {
        this.tem = tem;
    }

    public String getTem1() {
        return tem1;
    }

    public void setTem1(String tem1) {
        this.tem1 = tem1;
    }

    public String getTem2() {
        return tem2;
    }

    public void setTem2(String tem2) {
        this.tem2 = tem2;
    }

    public String getUvDescription() {
        return uvDescription;
    }

    public void setUvDescription(String uvDescription) {
        this.uvDescription = uvDescription;
    }

    public String getUvIndex() {
        return uvIndex;
    }

    public void setUvIndex(String uvIndex) {
        this.uvIndex = uvIndex;
    }

    public String getVisibility() {
        return visibility;
    }

    public void setVisibility(String visibility) {
        this.visibility = visibility;
    }

    public String getWea() {
        return wea;
    }

    public void setWea(String wea) {
        this.wea = wea;
    }

    public String getWea_day() {
        return wea_day;
    }

    public void setWea_day(String wea_day) {
        this.wea_day = wea_day;
    }

    public String getWea_day_img() {
        return wea_day_img;
    }

    public void setWea_day_img(String wea_day_img) {
        this.wea_day_img = wea_day_img;
    }

    public String getWea_img() {
        return wea_img;
    }

    public void setWea_img(String wea_img) {
        this.wea_img = wea_img;
    }

    public String getWea_night() {
        return wea_night;
    }

    public void setWea_night(String wea_night) {
        this.wea_night = wea_night;
    }

    public String getWea_night_img() {
        return wea_night_img;
    }

    public void setWea_night_img(String wea_night_img) {
        this.wea_night_img = wea_night_img;
    }

    public String getWeek() {
        return week;
    }

    public void setWeek(String week) {
        this.week = week;
    }

    public List<String> getWin() {
        return win;
    }

    public void setWin(List<String> win) {
        this.win = win;
    }

    public String getWin_meter() {
        return win_meter;
    }

    public void setWin_meter(String win_meter) {
        this.win_meter = win_meter;
    }

    public String getWin_speed() {
        return win_speed;
    }

    public void setWin_speed(String win_speed) {
        this.win_speed = win_speed;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof WeatherItem)) return false;
        WeatherItem that = (WeatherItem) o;
        return Objects.equals(air, that.air) && Objects.equals(air_level, that.air_level) && Objects.equals(air_tips, that.air_tips) && Objects.equals(alarm, that.alarm) && Objects.equals(date, that.date) && Objects.equals(day, that.day) && Objects.equals(humidity, that.humidity) && Objects.equals(moonPhrase, that.moonPhrase) && Objects.equals(moonrise, that.moonrise) && Objects.equals(moonset, that.moonset) && Objects.equals(narrative, that.narrative) && Objects.equals(phrase, that.phrase) && Objects.equals(pressure, that.pressure) && Objects.equals(rain, that.rain) && Objects.equals(sunrise, that.sunrise) && Objects.equals(sunset, that.sunset) && Objects.equals(tem, that.tem) && Objects.equals(tem1, that.tem1) && Objects.equals(tem2, that.tem2) && Objects.equals(uvDescription, that.uvDescription) && Objects.equals(uvIndex, that.uvIndex) && Objects.equals(visibility, that.visibility) && Objects.equals(wea, that.wea) && Objects.equals(wea_day, that.wea_day) && Objects.equals(wea_day_img, that.wea_day_img) && Objects.equals(wea_img, that.wea_img) && Objects.equals(wea_night, that.wea_night) && Objects.equals(wea_night_img, that.wea_night_img) && Objects.equals(week, that.week) && Objects.equals(win, that.win) && Objects.equals(win_meter, that.win_meter) && Objects.equals(win_speed, that.win_speed);
    }

    @Override
    public int hashCode() {
        return Objects.hash(air, air_level, air_tips, alarm, date, day, humidity, moonPhrase, moonrise, moonset, narrative, phrase, pressure, rain, sunrise, sunset, tem, tem1, tem2, uvDescription, uvIndex, visibility, wea, wea_day, wea_day_img, wea_img, wea_night, wea_night_img, week, win, win_meter, win_speed);
    }

    @Override
    public String toString() {
        return "WeatherItem{" +
                "air='" + air + '\'' +
                ", air_level='" + air_level + '\'' +
                ", air_tips='" + air_tips + '\'' +
                ", alarm=" + alarm +
                ", date='" + date + '\'' +
                ", day='" + day + '\'' +
                ", humidity='" + humidity + '\'' +
                ", moonPhrase='" + moonPhrase + '\'' +
                ", moonrise='" + moonrise + '\'' +
                ", moonset='" + moonset + '\'' +
                ", narrative='" + narrative + '\'' +
                ", phrase='" + phrase + '\'' +
                ", pressure='" + pressure + '\'' +
                ", rain='" + rain + '\'' +
                ", sunrise='" + sunrise + '\'' +
                ", sunset='" + sunset + '\'' +
                ", tem='" + tem + '\'' +
                ", tem1='" + tem1 + '\'' +
                ", tem2='" + tem2 + '\'' +
                ", uvDescription='" + uvDescription + '\'' +
                ", uvIndex='" + uvIndex + '\'' +
                ", visibility='" + visibility + '\'' +
                ", wea='" + wea + '\'' +
                ", wea_day='" + wea_day + '\'' +
                ", wea_day_img='" + wea_day_img + '\'' +
                ", wea_img='" + wea_img + '\'' +
                ", wea_night='" + wea_night + '\'' +
                ", wea_night_img='" + wea_night_img + '\'' +
                ", week='" + week + '\'' +
                ", win=" + win +
                ", win_meter='" + win_meter + '\'' +
                ", win_speed='" + win_speed + '\'' +
                '}';
    }
}

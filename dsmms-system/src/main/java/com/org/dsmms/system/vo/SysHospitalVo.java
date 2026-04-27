package com.org.dsmms.system.vo;

import com.org.dsmms.common.core.domain.entity.SysDept;

/**
 * @author 不知名小卒
 * @create 2022-12-29 21:22
 * @Describe
 */
public class SysHospitalVo extends SysDept {
    private String hospitalLevel;
    private String hospitalType;
    private String planASWholeName;

    public String getHospitalLevel() {
        return hospitalLevel;
    }

    public void setHospitalLevel(String hospitalLevel) {
        this.hospitalLevel = hospitalLevel;
    }

    public String getHospitalType() {
        return hospitalType;
    }

    public void setHospitalType(String hospitalType) {
        this.hospitalType = hospitalType;
    }

    public String getPlanASWholeName() {
        return planASWholeName;
    }

    public void setPlanASWholeName(String planASWholeName) {
        this.planASWholeName = planASWholeName;
    }

    @Override
    public String toString() {
        return "SysHospitalVo{" +
                "hospitalLevel='" + hospitalLevel + '\'' +
                ", hospitalType='" + hospitalType + '\'' +
                ", planASWholeName='" + planASWholeName + '\'' +
                '}';
    }
}

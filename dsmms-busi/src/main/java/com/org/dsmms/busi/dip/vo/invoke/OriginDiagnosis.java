package com.org.dsmms.busi.dip.vo.invoke;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-09-18 18:13
 * @Describe
 */
public class OriginDiagnosis {

    private String mainDiagCode;
    private String mainDiagName;
    private List<OriginOtherDiag> otherDiags;
    public void setMainDiagCode(String mainDiagCode) {
        this.mainDiagCode = mainDiagCode;
    }
    public String getMainDiagCode() {
        return mainDiagCode;
    }

    public void setMainDiagName(String mainDiagName) {
        this.mainDiagName = mainDiagName;
    }
    public String getMainDiagName() {
        return mainDiagName;
    }

    public List<OriginOtherDiag> getOtherDiags() {
        return otherDiags;
    }

    public void setOtherDiags(List<OriginOtherDiag> otherDiags) {
        this.otherDiags = otherDiags;
    }
}

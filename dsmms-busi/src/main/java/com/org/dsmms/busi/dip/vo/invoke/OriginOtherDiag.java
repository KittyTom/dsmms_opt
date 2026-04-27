package com.org.dsmms.busi.dip.vo.invoke;

/**
 * @author 不知名小卒
 * @create 2023-09-18 18:17
 * @Describe
 */
public class OriginOtherDiag {

    private String diagCode;
    private String diagName;
    private String sort;
    public void setDiagCode(String diagCode) {
        this.diagCode = diagCode;
    }
    public String getDiagCode() {
        return diagCode;
    }

    public void setDiagName(String diagName) {
        this.diagName = diagName;
    }
    public String getDiagName() {
        return diagName;
    }

    public void setSort(String sort) {
        this.sort = sort;
    }
    public String getSort() {
        return sort;
    }
}

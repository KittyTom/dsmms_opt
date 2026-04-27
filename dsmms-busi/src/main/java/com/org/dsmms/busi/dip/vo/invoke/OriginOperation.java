package com.org.dsmms.busi.dip.vo.invoke;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-09-18 18:14
 * @Describe
 */
public class OriginOperation {

    private String mainOperCode;
    private String mainOperName;
    private List<OriginOtherOper> otherOpers;
    public void setMainOperCode(String mainOperCode) {
        this.mainOperCode = mainOperCode;
    }
    public String getMainOperCode() {
        return mainOperCode;
    }

    public void setMainOperName(String mainOperName) {
        this.mainOperName = mainOperName;
    }
    public String getMainOperName() {
        return mainOperName;
    }

    public List<OriginOtherOper> getOtherOpers() {
        return otherOpers;
    }

    public void setOtherOpers(List<OriginOtherOper> otherOpers) {
        this.otherOpers = otherOpers;
    }
}

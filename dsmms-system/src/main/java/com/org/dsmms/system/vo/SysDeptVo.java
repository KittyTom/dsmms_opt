package com.org.dsmms.system.vo;

import com.org.dsmms.common.core.domain.entity.SysDept;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-29 19:31
 * @Describe
 */

public class SysDeptVo extends SysDept {
    private int userNumber;
    private int bedNumber;
    private List<SysDeptVo> children;

    public int getUserNumber() {
        return userNumber;
    }

    public void setUserNumber(int userNumber) {
        this.userNumber = userNumber;
    }

    public int getBedNumber() {
        return bedNumber;
    }

    public void setBedNumber(int bedNumber) {
        this.bedNumber = bedNumber;
    }

    public List<SysDeptVo> getChildren() {
        return children;
    }

    public void setChildren(List<SysDeptVo> children) {
        this.children = children;
    }

    @Override
    public String toString() {
        return "SysDeptVo{" +
                "userNumber=" + userNumber +
                ", bedNumber=" + bedNumber +
                ", children=" + children +
                '}';
    }
}

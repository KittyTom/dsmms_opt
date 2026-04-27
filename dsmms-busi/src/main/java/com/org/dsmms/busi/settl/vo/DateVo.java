package com.org.dsmms.busi.settl.vo;

import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-01-17 15:28
 * @Describe
 */
@Data
public class DateVo {
    public List<String> month;
    private List<String> year;
    private List<String> day;
    private List<String> quarter;
}

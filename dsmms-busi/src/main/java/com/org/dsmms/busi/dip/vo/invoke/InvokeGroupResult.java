package com.org.dsmms.busi.dip.vo.invoke;

import lombok.Data;

/**
 * @author 不知名小卒
 * @create 2023-09-19 19:42
 * @Describe
 */
@Data
public class InvokeGroupResult {
    //清单结果
    private InvokeSettle settle;
    //首页结果
    private InvokeHomepage homepage;
}

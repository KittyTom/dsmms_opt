package com.org.dsmms.system.dto;

import lombok.Data;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-12-07 10:20
 * @Describe
 */
@Data
public class SSOInfo {

    private String userName;

    private String password;

    private Date time;
}

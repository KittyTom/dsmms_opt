package com.org.dsmms.common.core.domain.entity;

import com.org.dsmms.common.annotation.Excel;
import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-29 19:31
 * @Describe
 */
@Data
public class SysDeptVo extends SysDept {
    private Integer userNumber;
    @Excel(name = "*床位数")
    private Integer bedNumber;
    private String backCode;
    private String backCond;
    private List<SysDeptVo> children;
}

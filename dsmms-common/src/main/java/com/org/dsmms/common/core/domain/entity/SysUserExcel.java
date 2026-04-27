package com.org.dsmms.common.core.domain.entity;

import com.org.dsmms.common.annotation.Excel;
import lombok.Data;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-01-04 17:50
 * @Describe
 */
@Data
public class SysUserExcel {
    @Excel(name = "*用户姓名")
    private String userName;

    @Excel(name = "*院内工号")
    private String jobNumber;

    @Excel(name = "*所属科室")
    private String deptName;

    @Excel(name = "主诊组")
    private String doctorGroupName;

    @Excel(name = "*账号角色")
    private String userRole;

    private Long deptId;

    private Long[] roleIds;
}

package com.org.dsmms.common.core.domain.entity;

import com.org.dsmms.common.annotation.Excel;
import com.org.dsmms.common.annotation.Excels;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-01-18 14:00
 * @Describe 用户对象页面对象
 */
@Data
public class SysUserVo {
    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 部门ID
     */
    private Long deptId;

    /**
     * 部门父ID
     */
    private Long parentId;

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 登录名称
     */
    @Excel(name = "登录名称")
    private String loginName;

    /**
     * 用户名称
     */
    @Excel(name = "用户姓名")
    private String userName;

    /**
     * 用户类型
     */
    private String userType;

    /**
     * 用户邮箱
     */
    @Excel(name = "用户邮箱")
    private String email;

    /**
     * 手机号码
     */
    @Excel(name = "手机号码")
    private String phonenumber;

    /**
     * 用户性别
     */
    @Excel(name = "用户性别", readConverterExp = "0=男,1=女,2=未知")
    private Integer sex;

    /**
     * 用户头像
     */
    private String avatar;

//    /**
//     * 密码
//     */
//    private String password;


    /**
     * 帐号状态（0正常 1停用）
     */
    @Excel(name = "帐号状态", readConverterExp = "0=正常,1=停用")
    private Integer status;

//    /**
//     * 删除标志（0代表存在 2代表删除）
//     */
//    private String delFlag;

    /**
     * 最后登录IP
     */
    private String loginIp;

    /**
     * 最后登录时间
     */
    private Date loginDate;

    /**
     * 密码最后更新时间
     */
    private Date pwdUpdateDate;

    /**
     * 部门对象
     */
    private SysDept dept;

    /**
     * 医院对象
     */
    private SysHospitalVo hospital;

    private List<SysRole> roles;

    /**
     * 角色组
     */
    private Long[] roleIds;

    /**
     * 岗位组
     */
    private Long[] postIds;

    /**
     * 主诊组id
     */
    private String doctorGroupId;

    /**
     * 主诊组编码
     */
    private String doctorGroupCode;

    /**
     * 主诊组名称
     */
    private String doctorGroupName;

    /**
     * 责任医生编码
     */
    private String doctorCode;

    /**
     * 责任医生名称
     */
    private String doctorName;

    /**
     * 院内工号
     */
    private String staffCode;

    /**
     * 院内编码
     */
    private String staffNbr;
    //

}

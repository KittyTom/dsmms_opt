package com.org.dsmms.system.service;

import com.org.dsmms.system.domain.SysUserRole;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-22 19:34
 * @Describe
 */
public interface ISysUserRoleService {
    public List<SysUserRole> selectUserNum();

    Integer selectUserNumByRoleId(Long roleId);

    Long selectRoleIdByUserId(Long userId);
}

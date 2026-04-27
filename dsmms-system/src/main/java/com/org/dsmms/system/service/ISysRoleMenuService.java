package com.org.dsmms.system.service;

import com.org.dsmms.system.domain.SysRoleMenu;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-23 13:29
 * @Describe
 */
public interface ISysRoleMenuService {
    void deleteByRoleId(Long roleId);

    void insertIds(List<SysRoleMenu> ids);
}

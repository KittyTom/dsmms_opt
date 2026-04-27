package com.org.dsmms.system.service.impl;

import com.org.dsmms.system.domain.SysUserRole;
import com.org.dsmms.system.mapper.SysUserRoleMapper;
import com.org.dsmms.system.service.ISysUserRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-22 19:37
 * @Describe
 */
@Service
public class SysUserRoleServiceImpl implements ISysUserRoleService {
    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    @Override
    public List<SysUserRole> selectUserNum() {
        //注意此处userId为用户数量
        List<SysUserRole> sysUserRoles = sysUserRoleMapper.selectUserNum();
        return sysUserRoles;
    }

    @Override
    public Integer selectUserNumByRoleId(Long roleId) {
        return sysUserRoleMapper.selectUserNumByRoleId(roleId);
    }

    @Override
    public Long selectRoleIdByUserId(Long userId) {
        return sysUserRoleMapper.selectRoleIdByUserId(userId);
    }
}

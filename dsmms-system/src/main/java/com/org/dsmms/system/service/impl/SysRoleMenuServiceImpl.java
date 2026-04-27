package com.org.dsmms.system.service.impl;

import com.org.dsmms.system.domain.SysRoleMenu;
import com.org.dsmms.system.mapper.SysRoleMenuMapper;
import com.org.dsmms.system.service.ISysRoleMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-23 13:29
 * @Describe
 */
@Service
public class SysRoleMenuServiceImpl implements ISysRoleMenuService {
    @Autowired
    private SysRoleMenuMapper sysRoleMenuMapper;

    @Override
    public void deleteByRoleId(Long roleId) {
        sysRoleMenuMapper.deleteRoleMenuByRoleId(roleId);
    }

    @Override
    public void insertIds(List<SysRoleMenu> ids) {
        sysRoleMenuMapper.batchRoleMenu(ids);

    }
}

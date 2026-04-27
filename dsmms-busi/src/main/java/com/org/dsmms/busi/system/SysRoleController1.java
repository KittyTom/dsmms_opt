package com.org.dsmms.busi.system;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.utils.MenuHelper;
import com.org.dsmms.common.constant.UserConstants;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.core.domain.entity.SysDeptVo;
import com.org.dsmms.common.core.domain.entity.SysMenu;
import com.org.dsmms.common.core.domain.entity.SysRole;
import com.org.dsmms.common.core.domain.vo.exc.SysMenuExc;
import com.org.dsmms.common.core.domain.vo.exc.SysRoleExc;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.system.domain.SysRoleMenu;
import com.org.dsmms.system.domain.SysUserRole;
import com.org.dsmms.system.service.*;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-22 15:33
 * @Describe
 */
@Api(value = "角色管理接口", tags = {"角色管理接口"})
@RestController
@RequestMapping("/sys/role")
public class SysRoleController1 {
    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysUserRoleService sysUserRoleService;
    @Autowired
    private ISysRoleMenuService sysRoleMenuService;
    @Autowired
    private ISysMenuService sysMenuService;

    @ApiOperation("查询所有角色分页")
    @GetMapping("/listPage")
    public R<PageInfo<SysRoleExc>> listPage(@RequestParam("pageIndex") Integer pageIndex, @RequestParam("pageSize") Integer pageSize) {
        PageHelper.startPage(pageIndex, pageSize);
        List<SysRole> list = roleService.selectRoleList(new SysRole());
        //注意此处UserId为用户数量
        List<SysUserRole> sysUserRoles = sysUserRoleService.selectUserNum();
        for (SysRole sysRole : list) {
            sysRole.setUserNum(0l);
            for (SysUserRole sysUserRole : sysUserRoles) {
                if (sysRole.getRoleId() == sysUserRole.getRoleId()) {
                    sysRole.setUserNum(sysUserRole.getUserId());
                }
            }
        }
        List<SysRoleExc> sysRoleExcs = roleService.exceptRemark(list);
        PageInfo<SysRole> pageInfo1 = new PageInfo<SysRole>(list);
        PageInfo<SysRoleExc> pageInfo = new PageInfo<>(sysRoleExcs);
        pageInfo.setTotal(pageInfo1.getTotal());
        return R.ok(pageInfo);
    }

    @ApiOperation("查询所有角色")
    @GetMapping("/list")
    public R<List<SysRoleExc>> list() {
        List<SysRole> list = roleService.selectRoleList(new SysRole());
        List<SysRoleExc> sysRoleExcs = roleService.exceptRemark(list);
        return R.ok(sysRoleExcs);
    }

    @ApiOperation("添加角色")
    @PostMapping("/add")
    public R<String> addSave(@RequestBody SysRole role) {
        if (UserConstants.ROLE_NAME_NOT_UNIQUE.equals(roleService.checkRoleNameUnique(role))) {
            return R.fail("新增角色'" + role.getRoleName() + "'失败，角色名称已存在");
        }
        roleService.insertRole2(role);
        return R.ok("新建角色成功");
    }

    @ApiOperation("修改角色")
    @PutMapping("/edit")
    public R<String> edit(@RequestBody SysRole role) {
        if (UserConstants.ROLE_NAME_NOT_UNIQUE.equals(roleService.checkRoleNameUnique(role))) {
            return R.fail("修改角色'" + role.getRoleName() + "'失败，角色名称已存在");
        }
        //role.setCreateBy(ShiroUtils.getSysUser().getLoginName());
        roleService.updateRole2(role);
        return R.ok("修改角色成功");
    }

    /**
     * 角色状态修改
     */
    @ApiOperation("修改角色状态")
    @PutMapping("/changeStatus")
    public R<String> changeStatus(@RequestParam("roleId") Long roleId, @RequestParam("status") Integer status) {
        SysRole role = new SysRole();
        role.setRoleId(roleId);
        role.setStatus(status);
        roleService.changeStatus(role);
        return R.ok("修改状态成功");
    }

    @ApiOperation("查看登录用户拥有的菜单权限(树形展示)")
    @GetMapping("/treeMenu")
    public R<List<SysMenuExc>> treeMenu(@RequestParam("userId") String userId) {
        List<SysMenu> sysMenus = sysMenuService.selectMenuAll2(Long.parseLong(userId));
        List<SysMenuExc> sysMenuExcList = sysMenuService.exceptRemark(sysMenus);
        List<SysMenuExc> sysMenus1 = MenuHelper.bulidTree(sysMenuExcList);
        return R.ok(sysMenus1);
    }

    @ApiOperation("查询角色拥有的菜单权限")
    @GetMapping("/roleMenuTreeData")
    public R<List<SysMenuExc>> roleMenuTreeData(@RequestParam(value = "roleId",required = false) Long roleId) {
        List<SysMenu> menus = sysMenuService.roleMenuTreeData2(roleId);
        List<SysMenuExc> sysMenuExcList = sysMenuService.exceptRemark(menus);
        return R.ok(sysMenuExcList);
    }

    @ApiOperation("查询所有的菜单(树形展示)")
    @GetMapping("/selectAllMenu")
    public R<List<SysMenuExc>> selectAllMenu() {
        List<SysMenu> menus = sysMenuService.roleMenuTreeDataAll();
        List<SysMenuExc> sysMenuExcList = sysMenuService.exceptRemark(menus);
        List<SysMenuExc> sysMenus = MenuHelper.bulidTree(sysMenuExcList);
        return R.ok(sysMenus);
    }

    //修改角色菜单权限
    @ApiOperation("修改角色拥有的菜单权限")
    @PutMapping("/changeRoleAuth")
    public R<String> changeRoleAuth(@RequestParam("roleId") Long roleId, @ApiParam("通过,间隔") @RequestParam("authList") String authList) {
        //删除原本的权限
        sysRoleMenuService.deleteByRoleId(roleId);
        //添加最新的权限
        String[] split = authList.split(",");
        List<SysRoleMenu> sysRoleMenus = new ArrayList<>();
        for (String s : split) {
            SysRoleMenu sysRoleMenu = new SysRoleMenu();
            sysRoleMenu.setRoleId(roleId);
            sysRoleMenu.setMenuId(Long.parseLong(s));
            sysRoleMenus.add(sysRoleMenu);
        }
        sysRoleMenuService.insertIds(sysRoleMenus);
        return R.ok("权限修改成功");
    }

    @ApiOperation("通过角色id进行删除")
    @DeleteMapping("/deleteByRoleId")
    public R<String> deleteByRoleId(@RequestParam("roleId") Long roleId) {
        roleService.deleteRole(roleId);
        return R.ok("删除角色成功");
    }
}

package com.org.dsmms.busi.system;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.common.domain.InterLog;
import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.entity.SysUserVo;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.framework.shiro.service.SysRegisterService;
import com.org.dsmms.system.dto.SSOInfo;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.core.domain.entity.SysUser;
import com.org.dsmms.common.core.domain.vo.exc.SysUserExc;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.framework.shiro.service.SysPasswordService;
import com.org.dsmms.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.org.dsmms.common.core.domain.AjaxResult.error;
import static com.org.dsmms.common.utils.ShiroUtils.getLoginName;

/**
 * @author 不知名小卒
 * @create 2023-01-03 20:53
 * @Describe
 */
@Api(value = "用户管理接口", tags = {"用户管理接口"})
@RestController
@RequestMapping("/sys/user")
public class SysUserController1 {

    @Autowired
    private ISysUserService sysUserService;

    @Autowired
    private SysPasswordService passwordService;

    @Autowired
    private SysRegisterService sysRegisterService;


    @ApiOperation("查询用户列表接口")
    @GetMapping("/list")
    public R<PageInfo<SysUserExc>> queryUserPage(@RequestParam(value = "nameOrstaffCode", required = false) String nameOrstaffCode,
                                                 @RequestParam(value = "deptId", required = false) Long deptId,
                                                 @RequestParam(value = "roleId", required = false) Long roleId,
                                                 @RequestParam("pageIndex") int pageIndex,
                                                 @RequestParam("pageSize") int pageSize) {
        PageHelper.startPage(pageIndex, pageSize);
        List<SysUser> sysUsers = sysUserService.selectUserListVo(nameOrstaffCode, deptId, roleId);
        List<SysUserExc> sysUserExcs = sysUserService.exceptRemark(sysUsers);
        PageInfo<SysUser> pageInfo1 = new PageInfo<SysUser>(sysUsers);
        PageInfo<SysUserExc> pageInfo = new PageInfo<SysUserExc>(sysUserExcs);
        pageInfo.setTotal(pageInfo1.getTotal());
        return R.ok(pageInfo);
    }

    @ApiOperation("添加用户接口")
    @PostMapping("/addUser")
    public R<String> addUser(@RequestBody SysUser user) {
        // 新增用户信息
        user.setLoginName(user.getUserName());
        user.setSalt(ShiroUtils.randomSalt());
        user.setPassword(passwordService.encryptPassword(user.getLoginName(), user.getPassword(), user.getSalt()));
        user.setCreateBy(getLoginName());
        sysUserService.insertUserVo(user);
        return R.ok("用户添加成功");
    }




    @ApiOperation("修改用户接口")
    @PutMapping("/updateUser")
    public R<String> updateUser(@RequestBody SysUser user) {
        // 新增用户信息
        user.setLoginName(user.getUserName());
        if (user.getPassword() != null) {
            user.setSalt(ShiroUtils.randomSalt());
            user.setPassword(passwordService.encryptPassword(user.getLoginName(), user.getPassword(), user.getSalt()));
        }
        user.setCreateBy(getLoginName());
        sysUserService.updateUserVo(user);
        return R.ok("修改成功");
    }

    @ApiOperation("删除用户接口")
    @DeleteMapping("/deleteUser")
    public R<String> deleteUser(@RequestParam("userId") Long userId) {
        sysUserService.deleteUserByIdVo(userId);
        return R.ok("删除用户成功");
    }

    @ApiOperation("批量删除用户接口")
    @DeleteMapping("/deleteUsers")
    public R<String> deleteUsers(@RequestParam("userIds") String ids) {
        sysUserService.deleteUserByIdsVo(ids);
        return R.ok("批量删除成功");
    }

    @ApiOperation("修改用户状态接口")
    @PutMapping("/updateUserStatus")
    public R<String> updateUserStatus(@RequestParam("userId") Long userId, @ApiParam("0正常1停用") @RequestParam("status") Integer status) {
        sysUserService.updateUserStatus(userId, status);
        return R.ok("修改用户状态成功");
    }

    @ApiOperation("批量导入用户接口")
    @PostMapping("/excel/upload")
    public R<String> uploadDept(@RequestParam("url") String url) {
        sysUserService.uploadUsers(url);
        return R.ok("用户导入成功");
    }

    @ApiOperation("批量导入用户接口_新")
    @PostMapping("/excel/uploadNew")
    public R<String> uploadDept2(@RequestParam("file") MultipartFile file) {
        sysUserService.uploadUsers2(file);
        return R.ok("用户导入成功");
    }

    @ApiOperation("通过用户ID查询所有信息")
    @PostMapping("/selectSysUserVoById")
    @ResponseBody
    public AjaxResult selectSysUserVoById(@RequestParam("userId") Long userId) {
        Subject subject = SecurityUtils.getSubject();
        try {
            SysUser sysUser = sysUserService.selectUserById(userId);
//            Serializable id = subject.getSession().getId();
            Map<String, Object> result = new HashMap<>();
//            result.put("JSESSIONID", id);
            //处理前端响应逻辑
            SysUserVo sysUserVo = sysUserService.querySysUserVo(sysUser);
            result.put("sysUser", sysUserVo);
            AjaxResult success = AjaxResult.success("登录成功", result);
            return success;
        } catch (AuthenticationException e) {
            String msg = "用户或密码错误";
            if (StringUtils.isNotEmpty(e.getMessage())) {
                msg = e.getMessage();
            }
            return error(msg);
        }
    }
}

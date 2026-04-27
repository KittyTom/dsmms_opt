package com.org.dsmms.framework.shiro.service;

import com.alibaba.fastjson.JSONObject;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.entity.SysUserVo;
import com.org.dsmms.framework.shiro.util.DESEncryptor;
import com.org.dsmms.system.dto.SSOInfo;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.subject.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import com.org.dsmms.common.constant.Constants;
import com.org.dsmms.common.constant.ShiroConstants;
import com.org.dsmms.common.constant.UserConstants;
import com.org.dsmms.common.core.domain.entity.SysUser;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.MessageUtils;
import com.org.dsmms.common.utils.ServletUtils;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.framework.manager.AsyncManager;
import com.org.dsmms.framework.manager.factory.AsyncFactory;
import com.org.dsmms.system.service.ISysUserService;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

import static com.org.dsmms.common.core.domain.AjaxResult.error;
import static com.org.dsmms.common.utils.ShiroUtils.getLoginName;

/**
 * 注册校验方法
 *
 * @author Captain
 */
@Component
public class SysRegisterService {
    @Autowired
    private ISysUserService userService;

    @Autowired
    private SysPasswordService passwordService;


    /**
     * 注册
     */
    public String register(SysUser user) {
        String msg = "", loginName = user.getLoginName(), password = user.getPassword();

        if (ShiroConstants.CAPTCHA_ERROR.equals(ServletUtils.getRequest().getAttribute(ShiroConstants.CURRENT_CAPTCHA))) {
            msg = "验证码错误";
        } else if (StringUtils.isEmpty(loginName)) {
            msg = "用户名不能为空";
        } else if (StringUtils.isEmpty(password)) {
            msg = "用户密码不能为空";
        } else if (password.length() < UserConstants.PASSWORD_MIN_LENGTH
                || password.length() > UserConstants.PASSWORD_MAX_LENGTH) {
            msg = "密码长度必须在5到20个字符之间";
        } else if (loginName.length() < UserConstants.USERNAME_MIN_LENGTH
                || loginName.length() > UserConstants.USERNAME_MAX_LENGTH) {
            msg = "账户长度必须在2到20个字符之间";
        } else if (UserConstants.USER_NAME_NOT_UNIQUE.equals(userService.checkLoginNameUnique(user))) {
            msg = "保存用户'" + loginName + "'失败，注册账号已存在";
        } else {
            user.setPwdUpdateDate(DateUtils.getNowDate());
            user.setUserName(loginName);
            user.setSalt(ShiroUtils.randomSalt());
            user.setPassword(passwordService.encryptPassword(loginName, password, user.getSalt()));
            boolean regFlag = userService.registerUser(user);
            if (!regFlag) {
                msg = "注册失败,请联系系统管理人员";
            } else {
                AsyncManager.me().execute(AsyncFactory.recordLogininfor(loginName, Constants.REGISTER, MessageUtils.message("user.register.success")));
            }
        }
        return msg;
    }

    /**
     * @description:sso用户登录
     * @Param : source
     * @Param : ssoInfo
     * @Date: 2023/12/7 10:49
     * @Return: void
     */
    @Transactional
    public Map<String, Integer> insertSSOUser(String source, String ssoInfoStr) {
        Map<String, Integer> map = new HashMap<>();
        SSOInfo ssoInfo = passwordService.getSSOInfo(source, ssoInfoStr);
        //获取登录用户信息
        SysUser sysUserDb = userService.selectUserByLoginName(ssoInfo.getUserName());
        if (sysUserDb != null) {
            String passwordDb = passwordService.encryptPassword(ssoInfo.getUserName(), ssoInfo.getPassword(), sysUserDb.getSalt());
            if (passwordDb.equals(sysUserDb.getPassword())) {
                map.put("code", 200);
            } else {
                map.put("code", 500);
            }
        } else {
            // 新增用户信息
            SysUser user = new SysUser();
            user.setUserName(ssoInfo.getUserName());
            user.setLoginName(ssoInfo.getUserName());
            user.setSalt(ShiroUtils.randomSalt());
            user.setPassword(passwordService.encryptPassword(ssoInfo.getUserName(), ssoInfo.getPassword(), user.getSalt()));
            user.setCreateBy(ssoInfo.getUserName());
            user.setStaffCode(ssoInfo.getUserName());
            user.setCreateDate(ssoInfo.getTime());
            Integer resultNum = userService.insertUserVo(user);
            if (resultNum != null && resultNum > 0) {
                //设置返回参数
                map.put("code", 200);
                // JSONObject result = this.dealSendDXMsg(executeUrl, map);
            } else {
                map.put("code", 500);
                //JSONObject result = this.dealSendDXMsg(executeUrl, map);
            }
        }
        return map;
    }

}

package com.org.dsmms.web.controller.system;

import com.org.dsmms.common.core.controller.BaseController;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.entity.SysUser;
import com.org.dsmms.common.core.domain.entity.SysUserVo;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ServletUtils;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.framework.shiro.service.SysPasswordService;
import com.org.dsmms.framework.web.service.ConfigService;
import com.org.dsmms.system.dto.SSOInfo;
import com.org.dsmms.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authc.credential.PasswordService;
import org.apache.shiro.subject.Subject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/**
 * 登录验证
 *
 * @author Captain
 */
@Api("登录接口")
@Controller
public class SysLoginController extends BaseController {

    private static final Logger log = LoggerFactory.getLogger(SysLoginController.class);
    @Autowired
    private ISysUserService sysUserService;
    @Autowired
    private SysPasswordService passwordService;
    /**
     * 是否开启记住我功能
     */
    @Value("${shiro.rememberMe.enabled: false}")
    private boolean rememberMe;

    @Autowired
    private ConfigService configService;

    @GetMapping("/login")
    public String login(HttpServletRequest request, HttpServletResponse response, ModelMap mmap) {
        // 如果是Ajax请求，返回Json字符串。
        if (ServletUtils.isAjaxRequest(request)) {
            return ServletUtils.renderString(response, "{\"code\":\"1\",\"msg\":\"未登录或登录超时。请重新登录\"}");
        }
        // 是否开启记住我
        mmap.put("isRemembered", rememberMe);
        // 是否开启用户注册
        mmap.put("isAllowRegister", Convert.toBool(configService.getKey("sys.account.registerUser"), false));
        return "login";
    }

    @ApiOperation("登录接口")
    @PostMapping("/login")
    @ResponseBody
    public AjaxResult ajaxLogin(String username, String password, Boolean rememberMe) {
        UsernamePasswordToken token = new UsernamePasswordToken(username, password, rememberMe);
        Subject subject = SecurityUtils.getSubject();
        try {
            subject.login(token);
            Serializable id = subject.getSession().getId();
            Object principal = subject.getPrincipal();
            Map<String, Object> result = new HashMap<>();
            result.put("JSESSIONID", id);
            //处理前端响应逻辑
            SysUserVo sysUserVo = sysUserService.querySysUserVo(principal);
            if (sysUserVo.getStatus() == 1) {
                throw new AuthenticationException("用户禁止登录");
            }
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


    @GetMapping("/unauth")
    public String unauth() {
        return "error/unauth";
    }

    @ApiOperation("登录接口")
    @PostMapping("/loginInfo")
    @ResponseBody
    public AjaxResult ajaxLoginInfo(@RequestParam("source") String source, @RequestParam("info") String ssoInfoStr) {
        SSOInfo ssoInfo = passwordService.getSSOInfo(source, ssoInfoStr);
        UsernamePasswordToken token = new UsernamePasswordToken(ssoInfo.getUserName(), ssoInfo.getPassword(), rememberMe);
        Subject subject = SecurityUtils.getSubject();
        try {
            subject.login(token);
            Serializable id = subject.getSession().getId();
            Object principal = subject.getPrincipal();
            Map<String, Object> result = new HashMap<>();
            result.put("JSESSIONID", id);
            //处理前端响应逻辑
            SysUserVo sysUserVo = sysUserService.querySysUserVo(principal);
            if (sysUserVo.getStatus() == 1) {
                throw new AuthenticationException("用户禁止登录");
            }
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

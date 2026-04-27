package com.org.dsmms.web.controller.system;

import com.org.dsmms.busi.common.domain.InterLog;
import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.common.utils.ShiroUtils;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import com.org.dsmms.common.core.controller.BaseController;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.entity.SysUser;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.framework.shiro.service.SysRegisterService;
import com.org.dsmms.system.service.ISysConfigService;

import java.util.HashMap;
import java.util.Map;

/**
 * 注册验证
 *
 * @author Captain
 */
@Controller
public class SysRegisterController extends BaseController {
    @Autowired
    private SysRegisterService registerService;

    @Autowired
    private ISysConfigService configService;

    @Autowired
    private IInterLogService interLogService;

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    @ResponseBody
    public AjaxResult ajaxRegister(SysUser user) {
        if (!("true".equals(configService.selectConfigByKey("sys.account.registerUser")))) {
            return error("当前系统没有开启注册功能！");
        }
        String msg = registerService.register(user);
        return StringUtils.isEmpty(msg) ? success() : error(msg);
    }

//    @PostMapping("/sso")
//    @ResponseBody
//    public AjaxResult ssoRegister(SysUser user) {
//        String msg = registerService.register(user);
//        return StringUtils.isEmpty(msg) ? success() : error(msg);
//    }
//    @ApiOperation("SSO校验用户结果")
//    @PostMapping("/sso")
//    @ResponseBody
//    public Map<String, Integer> ssoUser(@RequestParam("source") String source, @RequestParam("info") String ssoInfoStr) {
//        Map<String, Integer> map = new HashMap<>();
//        try {
//            map = registerService.insertSSOUser(source, ssoInfoStr);
//        } catch (Exception e) {
//            map.put("code", 500);
//            e.printStackTrace();
//            throw new RuntimeException("SSO校验用户错误");
//        } finally {
//            InterLog interLog = new InterLog();
//            interLog.setInterIp(ShiroUtils.getIp());
//            interLog.setParamContent(ssoInfoStr);
//            interLog.setResultContent(String.valueOf(map.get("code")));
//            CommonUtils.copyEntity(interLog);
//            interLogService.insertInterLog(interLog);
//        }
//        return map;
//    }
}

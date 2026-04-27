package com.org.dsmms.busi.system.sso;

import com.org.dsmms.busi.common.domain.InterLog;
import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.system.sso.DTO.ssoDXDTO;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.framework.shiro.service.SysRegisterService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2023-12-08 10:38
 * @Describe
 */
@Api(value = "电信对接接口", tags = {"电信对接接口"})
@RestController
@RequestMapping("/DX")
public class DXSSOController {
    @Autowired
    private SysRegisterService registerService;

    @Autowired
    private IInterLogService interLogService;

    @ApiOperation("SSO校验用户结果")
    @PostMapping("/sso")
    @ResponseBody
    public Map<String, Integer> ssoUser(@RequestParam("source") String source, @RequestBody @Validated ssoDXDTO ssoDXDTO) {
        InterLog interLog = new InterLog();
        Map<String, Integer> map = new HashMap<>();
        String ssoInfoStr = ssoDXDTO.getInfo();
        try {
            if (ssoDXDTO != null) {
                map = registerService.insertSSOUser(source, ssoInfoStr);
            }
            interLog.setResultContent(String.valueOf(map.get("code")));
        } catch (Exception e) {
            map.put("code", 500);
            e.printStackTrace();
            interLog.setResultContent(e.getMessage());
            throw new RuntimeException("SSO校验用户错误");
        } finally {
            interLog.setInterIp(ShiroUtils.getIp());
            interLog.setExtGroupNbr(source);
            interLog.setParamContent(ssoInfoStr);

            CommonUtils.copyEntity(interLog);
            interLogService.insertInterLog(interLog);
        }
        return map;
    }
}

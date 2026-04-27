package com.org.dsmms.quartz.controller;

import com.org.dsmms.busi.common.service.ISysJobBusiService;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.quartz.service.ISysJobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;


/**
 * @author 不知名小卒
 * @create 2023-02-20 12:51
 * @Describe
 */
@RestController
@RequestMapping("/querzController")
public class querzController {
    @Value("${dsmms.profile}")
    private String profile;
    @Autowired
    private ISysJobBusiService sysJobBusiService;

    @GetMapping("/querzTask")
    public R<String> querzTest() {
       // sysJobBusiService.saveMultiTaskForDispatch();
        return R.ok("定时任务执行成功");
    }
}

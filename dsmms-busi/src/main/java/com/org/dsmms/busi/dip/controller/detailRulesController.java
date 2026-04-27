package com.org.dsmms.busi.dip.controller;

import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.service.IHomePageDipLotInfoService;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 不知名小卒
 * @create 2022-11-17 16:19
 * @Describe
 */
@Api(value = "规则详情接口", tags = {"规则详情接口"})
@RestController
@RequestMapping("/detailRules")
public class detailRulesController {
    @Autowired
    private IHomePageDipLotInfoService homePageDipLotInfoService;

    @ApiOperation("规则详情查询接口")
    @GetMapping("/query")
    public R<HomePageDipLotInfo> queryByHomePageId(@RequestParam(value = "medicalHomePageId", required = false) String medicalHomePageId,
                                                   @RequestParam(value = "homePageDipLotId", required = false) String homePageDipLotId,
                                                   @RequestParam(value = "admissionNo", required = false) String admissionNo) {
        HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.queryByCondition(medicalHomePageId, homePageDipLotId, admissionNo);
        return R.ok(homePageDipLotInfo);
    }

}

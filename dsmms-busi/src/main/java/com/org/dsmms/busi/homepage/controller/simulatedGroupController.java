package com.org.dsmms.busi.homepage.controller;

import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.dip.service.IHomePageDipLotInfoService;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.vo.HomepageListVo;
import com.org.dsmms.busi.homepage.vo.SimulatedHomepageListVo;
import com.org.dsmms.busi.homepage.vo.SimulatedListVo;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-03-21 14:31
 * @Describe
 */
@Api(value = "模拟入组接口", tags = {"模拟入组接口"})
@RestController
@RequestMapping("/homepage/simulatedGroup")
public class simulatedGroupController {
    @Autowired
    private IHomePageDipLotInfoService homePageDipLotInfoService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    @ApiOperation("查询模拟入组接口")
    @GetMapping("/simulatedList")
    private R<PageInfo<SimulatedListVo>> querySimulatedList(
            @RequestParam("type") @ApiParam("dept、doctor、group") String type,
            @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {

        // List<SimulatedListVo> simulatedListVos = homePageDipLotInfoService.querySimulatedList(type);
        List<SimulatedListVo> simulatedListVos = homePageDipLotInfoService.querySimulatedList3(type);
        PageInfo<SimulatedListVo> simulatedListVoPageInfo = medicalHomePageService.commonDealPage(pageIndex, pageSize, simulatedListVos);
        return R.ok(simulatedListVoPageInfo);
    }

    @ApiOperation("模拟入组分析excel文件导出接口")
    @GetMapping("/excel/simulatedDownloadExcel")
    private AjaxResult simulatedDownloadExcel(
            @RequestParam("type") @ApiParam("dept、doctor、group") String type,
            @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {
        ExcelUtil<SimulatedListVo> util = new ExcelUtil<SimulatedListVo>(SimulatedListVo.class);
        this.dealHiddenColumn(type, util);
        List<SimulatedListVo> simulatedListVos = homePageDipLotInfoService.querySimulatedList2(type);
        PageInfo<SimulatedListVo> simulatedListVoPageInfo = medicalHomePageService.commonDealPage(pageIndex, pageSize, simulatedListVos);
        return util.exportExcel(simulatedListVoPageInfo.getList(), "模拟入组分析");
    }


    @ApiOperation("查询病例列表")
    @GetMapping("/HomepageList")
    private R<PageInfo<SimulatedHomepageListVo>> queryHomepageList(
            @RequestParam(value = "diagType", required = false) String diagType,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "groupCode", required = false) String groupCode,
            @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {
        List<HomepageListVo> homepageCompreVos = medicalHomePageService.queryList2(null, diagType, deptId, doctorCode, null, groupCode, date, "","", null, null);
        List<SimulatedHomepageListVo> results = medicalHomePageService.tranHomeListVoToSimHomListVo(homepageCompreVos);
        PageInfo<SimulatedHomepageListVo> simulatedHomepageListVoPageInfo = medicalHomePageService.commonDealPage(pageIndex, pageSize, results);
        return R.ok(simulatedHomepageListVoPageInfo);
    }

    @ApiOperation("模拟入组分析excel文件导出接口")
    @GetMapping("/excel/homepageDownloadExcel")
    private AjaxResult homepageDownloadExcel(
            @RequestParam(value = "diagType", required = false) String diagType,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "groupCode", required = false) String groupCode,
            @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
            @RequestParam(value = "pageSize", required = false) Integer pageSize
    ) {
        ExcelUtil<SimulatedHomepageListVo> util = new ExcelUtil<SimulatedHomepageListVo>(SimulatedHomepageListVo.class);
        List<HomepageListVo> homepageCompreVos = medicalHomePageService.queryList2(null, diagType, deptId, doctorCode, null, groupCode, date, "","" , null, null);
        List<SimulatedHomepageListVo> results = medicalHomePageService.tranHomeListVoToSimHomListVo(homepageCompreVos);
        PageInfo<SimulatedHomepageListVo> simulatedHomepageListVoPageInfo = medicalHomePageService.commonDealPage(pageIndex, pageSize, results);
        return util.exportExcel(simulatedHomepageListVoPageInfo.getList(), "模拟入组分析_病例列表");
    }

    private void dealHiddenColumn(String type, ExcelUtil<SimulatedListVo> util) {
        if ("dept".equals(type)) {
            util.hideColumn("doctorName", "groupName");
        }
        if ("doctor".equals(type)) {
            util.hideColumn("deptName", "groupName");
        }
        if ("group".equals(type)) {
            util.hideColumn("deptName", "doctorName");
        }
    }
}

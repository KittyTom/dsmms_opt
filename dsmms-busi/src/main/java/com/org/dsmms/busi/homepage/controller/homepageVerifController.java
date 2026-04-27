package com.org.dsmms.busi.homepage.controller;

import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.homepage.service.IVerifBatchDetailService;
import com.org.dsmms.busi.homepage.service.IVerifBatchService;
import com.org.dsmms.busi.homepage.vo.*;
import com.org.dsmms.busi.homepage.vo.audit.problem.VerifAuditMedicalList;
import com.org.dsmms.busi.utils.ExcelUtils;
import com.org.dsmms.busi.utils.PageUtils;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2023-04-03 16:49
 * @Describe
 */
@Api(value = "病案首页管理质控问题分析部分", tags = {"病案首页管理质控问题分析部分"})
@RestController
@RequestMapping("/homepage/verif")
public class homepageVerifController {
    @Autowired
    private IVerifBatchService verifBatchService;
    @Autowired
    private IVerifBatchDetailService verifBatchDetailService;

    @ApiOperation("质控结果分析页面整体查询")
    @GetMapping("/queryAll")
    public R<HomepageVerifVo> queryAll(@RequestParam(value = "deptId", required = false) String deptId,
                                       @RequestParam(value = "date", required = false) String date) {
        HomepageVerifVo verifVos = verifBatchService.selectHomepageVerifVo(deptId, date, "", "");
        return R.ok(verifVos);
    }

    @ApiOperation("质控结果分析页面综合数据查询")
    @GetMapping("/queryCompre")
    public R<HomepageVerifVo> queryHomepageVerif(@RequestParam(value = "deptId", required = false) String deptId,
                                                 @RequestParam(value = "date", required = false) String date) {
        HomepageVerifVo verifVos = verifBatchService.selectHomepageVerif(deptId, date);
        return R.ok(verifVos);
    }

    @ApiOperation("质控结果分析页面问题病案汇总表")
    @GetMapping("/queryHomepageVerifDetailVo")
    public R<PageInfo<HomepageVerifDetailVo>> queryHomepageVerifDetailVo(@RequestParam(value = "deptId", required = false) String deptId,
                                                                         @RequestParam(value = "date", required = false) String date,
                                                                         @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
                                                                         @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        PageInfo<HomepageVerifDetailVo> homepageVerifDetailVos = verifBatchService.selectHomepageVerifDetailVo(deptId, date, pageIndex, pageSize);
        return R.ok(homepageVerifDetailVos);
    }

    @ApiOperation("质控结果分析页面科室分布编码问题列表")
    @GetMapping("/queryHomepageCodeVerifDeptVo")
    public R<PageInfo<HomepageCodeVerifDeptVo>> queryHomepageCodeVerifDeptVo(@RequestParam(value = "deptId", required = false) String deptId,
                                                                             @RequestParam(value = "date", required = false) String date,
                                                                             @ApiParam("unCode、code") @RequestParam(value = "codeType") String codeType,
                                                                             @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
                                                                             @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        PageInfo<HomepageCodeVerifDeptVo> homepageCodeVerifDeptVos = verifBatchService.selectHomepageCodeVerifDeptVo(deptId, date, codeType, pageIndex, pageSize);
        return R.ok(homepageCodeVerifDeptVos);
    }

    @ApiOperation("质控结果分析页面问题列表问题分布分析")
    @GetMapping("/queryHomepageProblemAnalyseVo")
    public R<PageInfo<HomepageProblemAnalyseVo>> queryHomepageProblemAnalyseVo(@RequestParam(value = "deptId", required = false) String deptId,
                                                                               @RequestParam(value = "date", required = false) String date,
                                                                               @ApiParam("unCode、code") @RequestParam(value = "codeType") String codeType,
                                                                               @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
                                                                               @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        // PageInfo<HomepageProblemAnalyseVo> homepageProblemAnalyseVoPageInfos = verifBatchService.selectHomepageProblemAnalyseVo(deptId, date, codeType, pageIndex, pageSize);
        // PageInfo<HomepageProblemAnalyseVo> homepageProblemAnalyseVoPageInfos = verifBatchService.selectHomepageProblemAnalyseVo2(deptId, date, codeType, pageIndex, pageSize);
        PageInfo<HomepageProblemAnalyseVo> homepageProblemAnalyseVoPageInfos = verifBatchService.selectHomepageProblemAnalyseVo3(deptId, date, codeType, pageIndex, pageSize);
        return R.ok(homepageProblemAnalyseVoPageInfos);
    }

    @ApiOperation("质控结果分析下问题列表")
    @GetMapping("/queryHomepageProblemAnalyseRecordVo")
    public R<PageInfo<HomepageProblemAnalyseRecordVo>> queryHomepageProblemAnalyseRecordVo(@RequestParam(value = "pageIndex", required = false) Integer pageIndex,
                                                                                           @RequestParam(value = "pageSize", required = false) Integer pageSize,
                                                                                           @RequestParam("ruleDictNbr") String ruleDictNbr,
                                                                                           @RequestParam(value = "deptId", required = false) String deptId,
                                                                                           @RequestParam(value = "date", required = false) String date,
                                                                                           @ApiParam("unCode、code") @RequestParam(value = "codeType") String codeType) {

        //PageInfo<HomepageProblemAnalyseRecordVo> homepageProblemAnalyseVoPageInfo = verifBatchService.selectHomepageProblemAnalyseRecordVo(ruleDictNbr, pageIndex, pageSize, deptId, date, codeType);
        List<HomepageProblemAnalyseRecordVo> homepageProblemAnalyseVoPageInfo = verifBatchService.selectHomepageProblemAnalyseRecordVo2(ruleDictNbr, pageIndex, pageSize, deptId, date, codeType);
        PageInfo<HomepageProblemAnalyseRecordVo> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, homepageProblemAnalyseVoPageInfo);
        return R.ok(pageInfo);
    }

    @ApiOperation("问题病案汇总表excel文件导出接口")
    @GetMapping("/excel/downloadHomepageVerifDetailVo")
    public AjaxResult downloadHomepageVerifDetailVo(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
            @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        ExcelUtil<HomepageVerifDetailVo> util = new ExcelUtil<HomepageVerifDetailVo>(HomepageVerifDetailVo.class);
        PageInfo<HomepageVerifDetailVo> pageInfo = verifBatchService.selectHomepageVerifDetailVo(deptId, date, pageIndex, pageSize);
        List<HomepageVerifDetailVo> list = pageInfo.getList();
        return util.exportExcel(list, "问题病案汇总表");
    }

    @ApiOperation("科室分布excel文件导出接口")
    @GetMapping("/excel/downloadHomepageCodeVerifDeptVo")
    public AjaxResult downloadHomepageCodeVerifDeptVo(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @ApiParam("unCode、code") @RequestParam(value = "codeType") String codeType,
            @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
            @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        ExcelUtil<HomepageCodeVerifDeptVo> util = new ExcelUtil<HomepageCodeVerifDeptVo>(HomepageCodeVerifDeptVo.class);
        PageInfo<HomepageCodeVerifDeptVo> pageInfo = verifBatchService.selectHomepageCodeVerifDeptVo(deptId, date, codeType, pageIndex, pageSize);
        List<HomepageCodeVerifDeptVo> list = pageInfo.getList();
        String name = "code".equals(codeType) ? "编码问题" : "非编码问题";
        return util.exportExcel(list, name + "科室分布数据");
    }

    @ApiOperation("问题分布分析excel文件导出接口")
    @GetMapping("/excel/downHomepageProblemAnalyseVo")
    public AjaxResult downHomepageProblemAnalyseVo(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @ApiParam("unCode、code") @RequestParam(value = "codeType") String codeType,
            @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
            @RequestParam(value = "pageSize", required = false) Integer pageSize) {
        ExcelUtil<HomepageProblemAnalyseVo> util = new ExcelUtil<HomepageProblemAnalyseVo>(HomepageProblemAnalyseVo.class);
        PageInfo<HomepageProblemAnalyseVo> pageInfo = verifBatchService.selectHomepageProblemAnalyseVo2(deptId, date, codeType, pageIndex, pageSize);
        List<HomepageProblemAnalyseVo> list = pageInfo.getList();
        String name = "code".equals(codeType) ? "编码问题" : "非编码问题";
        return util.exportExcel(list, name + "病案首页列表数据");
    }

    @ApiOperation("质控结果分析下问题列表excel文件导出接口")
    @GetMapping("/excel/downloadExcel")
    public void downHomepageProblemAnalyseRecordVo(@RequestParam(value = "pageIndex", required = false) Integer pageIndex,
                                                   @RequestParam(value = "pageSize", required = false) Integer pageSize,
                                                   @RequestParam("ruleDictNbr") String ruleDictNbr, @RequestParam(value = "deptId", required = false) String deptId,
                                                   @RequestParam(value = "date", required = false) String date,
                                                   @ApiParam("unCode、code") @RequestParam(value = "codeType") String codeType, HttpServletResponse response
    ) {
        ExcelUtil<HomepageProblemAnalyseRecordVo> util = new ExcelUtil<HomepageProblemAnalyseRecordVo>(HomepageProblemAnalyseRecordVo.class);
        List<HomepageProblemAnalyseRecordVo> homepageProblemAnalyseVoPageInfo = verifBatchService.selectHomepageProblemAnalyseRecordVo2(ruleDictNbr, pageIndex, pageSize, deptId, date, codeType);
        PageInfo<HomepageProblemAnalyseRecordVo> list = PageUtils.commonDealPage(pageIndex, pageSize, homepageProblemAnalyseVoPageInfo);
        try {
            util.downExcel(list.getList(), "病案首页列表数据", StringUtils.EMPTY, response.getOutputStream(), new ArrayList<>(), response);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //    @ApiOperation("质控结果分析下问题列表excel文件导出接口")
//    @GetMapping("/excel/test")
//    public void downHomepageProblemAnalyseRecordVo2(@RequestParam(value = "pageIndex", required = false) Integer pageIndex,
//                                                    @RequestParam(value = "pageSize", required = false) Integer pageSize,
//                                                    @RequestParam("ruleDictNbr") String ruleDictNbr,
//                                                    @RequestParam(value = "delete", required = false, defaultValue = "true") Boolean delete,
//                                                    HttpServletResponse response) {
//        ExcelUtil<HomepageProblemAnalyseRecordVo> util = new ExcelUtil<HomepageProblemAnalyseRecordVo>(HomepageProblemAnalyseRecordVo.class);
//        PageInfo<HomepageProblemAnalyseRecordVo> list = verifBatchService.selectHomepageProblemAnalyseRecordVo(ruleDictNbr, pageIndex, pageSize);
//        AjaxResult result = util.exportExcel(list.getList(), "病案首页列表数据");
//        ExcelUtils.downloadExcel(result,response,delete);
//    }
    @ApiOperation("质控用获取病例列表")
    @GetMapping("/queryAllAdmission")
    public R<List<Map<String, String>>> queryAllAdmission(
            @RequestParam("ruleDictNbr") String ruleDictNbr,
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @ApiParam("unCode、code") @RequestParam(value = "codeType") String codeType) {

        List<HomepageProblemAnalyseRecordVo> homepageProblemAnalyseVoPageInfo = verifBatchService.selectHomepageProblemAnalyseRecordVo2(ruleDictNbr, null, null, deptId, date, codeType);
        List<Map<String, String>> result = verifBatchService.selectAllAdmissionNo(homepageProblemAnalyseVoPageInfo);
        return R.ok(result);
    }
}

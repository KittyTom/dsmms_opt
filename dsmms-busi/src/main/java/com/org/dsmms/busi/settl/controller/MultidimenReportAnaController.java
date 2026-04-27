package com.org.dsmms.busi.settl.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.vo.exc.FuncTypeDictExcVo;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.vo.HomepageCompreVo;
import com.org.dsmms.busi.settl.vo.operationAnalysis.EntrySettlementDisVo;
import com.org.dsmms.busi.settl.vo.operationAnalysis.ReportListVo;
import com.org.dsmms.busi.utils.PageUtils;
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
import java.util.*;
import java.util.stream.Collectors;

import static com.org.dsmms.busi.BusiConstants.REPORT_CODE_PARAM_MAP;

/**
 * @author 不知名小卒
 * @create 2023-11-10 16:20
 * @Describe 多维报表分析模块
 */
@Api(value = "多维报表分析模块控制器", tags = {"多维报表分析模块控制器"})
@RestController
@RequestMapping("/MultidimenReportAna")
public class MultidimenReportAnaController {
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    @ApiOperation("查询多维报表分析模块")
    @GetMapping("/queryReportList")
    public R<PageInfo<ReportListVo>> selectReportList(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @RequestParam(value = "key", required = false) String key,
            @ApiParam("desc/asc") @RequestParam(value = "sortType") String sortType,
            @RequestParam(value = "sortKey") String sortKey,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType,
            @RequestParam("pageSize") int pageSize, @RequestParam("pageIndex") int pageIndex) {
        List<ReportListVo> reportListVos = medicalHomePageService.selectReportLists(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateName, dateType, settleType, key, sortType, sortKey);
        PageInfo<ReportListVo> reportListVoPageInfo = PageUtils.commonDealPage(pageIndex, pageSize, reportListVos);
        return R.ok(reportListVoPageInfo);
    }

    @ApiOperation("导出多维报表分析结果")
    @GetMapping("/excel/downloadExcel")
    public void downloadExcel(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @RequestParam(value = "key", required = false) String key,
            @ApiParam("desc/asc") @RequestParam(value = "sortType") String sortType,
            @RequestParam(value = "sortKey") String sortKey,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType,
            @RequestParam("pageSize") int pageSize, @RequestParam("pageIndex") int pageIndex,
            @RequestParam(value = "isAll") boolean isAll,
            HttpServletResponse response) {
        List<ReportListVo> reportListVos = medicalHomePageService.selectReportLists(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateName, dateType, settleType, key, sortType, sortKey);
        ExcelUtil<ReportListVo> util = new ExcelUtil<ReportListVo>(ReportListVo.class);
        List<String> excludeList = new ArrayList<>();
        medicalHomePageService.addExcludeReportList(excludeList,key);
        try {
            if (!isAll) {
                PageInfo<ReportListVo> list = PageUtils.commonDealPage(pageIndex, pageSize, reportListVos);
                util.downExcel(list.getList(), "多维报表分析列表", StringUtils.EMPTY, response.getOutputStream(),excludeList, response);
            } else {
                util.downExcel(reportListVos, "多维报表分析列表", StringUtils.EMPTY, response.getOutputStream(),excludeList, response);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}

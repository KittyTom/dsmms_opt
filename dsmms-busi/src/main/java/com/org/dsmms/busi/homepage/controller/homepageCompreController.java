package com.org.dsmms.busi.homepage.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.vo.HomepageCompreVo;
import com.org.dsmms.busi.homepage.vo.HomepageListVo;
import com.org.dsmms.busi.utils.PageUtils;
import com.org.dsmms.common.core.controller.BaseController;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2022-11-17 10:38
 * @Describe
 */
@Api(value = "病例综合接口", tags = {"病例综合接口"})
@RestController
@RequestMapping("/homepage/Compre")
public class homepageCompreController extends BaseController {
    @Autowired
    IMedicalHomePageService medicalHomePageService;

    @ApiOperation("病案综合信息查询接口")
    @GetMapping("/query")
    public R<PageInfo<HomepageCompreVo>> queryCompre(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "hospitalTime", required = false) Integer hospitalTime,
            @RequestParam(value = "shortAgain", required = false) boolean shortAgain,
            @RequestParam(value = "diagType", required = false) String diagType,
            @RequestParam(value = "pageIndex") int pageIndex,
            @RequestParam(value = "pageSize") int pageSize) {
        // PageHelper.startPage(pageIndex, pageSize);
        //按条件查询medicalHomePage
        // List<HomepageCompreVo> homepageCompreVos = medicalHomePageService.queryAll(deptCode, doctorCode, hospitalTime, shortAgain, diagType);
        List<HomepageCompreVo> homepageCompreVos = medicalHomePageService.queryAll2(deptCode, doctorCode, hospitalTime, shortAgain, diagType);
        //PageInfo<HomepageCompreVo> pageInfo = new PageInfo<HomepageCompreVo>(homepageCompreVos);
        PageInfo<HomepageCompreVo> pageInfo = medicalHomePageService.dealPage(pageIndex, pageSize, homepageCompreVos);
        return R.ok(pageInfo);
    }

    @ApiOperation("excel文件导出接口")
    @GetMapping("/excel/downloadExcel")
    public AjaxResult downloadExcel(@RequestParam(value = "deptCode", required = false) String deptCode,
                                    @RequestParam(value = "doctorCode", required = false) String doctorCode,
                                    @RequestParam(value = "hospitalTime", required = false) Integer hospitalTime,
                                    @RequestParam(value = "shortAgain", required = false) boolean shortAgain,
                                    @RequestParam(value = "diagType", required = false) String diagType,
                                    @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
                                    @RequestParam(value = "pageSize", required = false) Integer pageSize,
                                    @RequestParam(value = "isAll") boolean isAll) {
        ExcelUtil<HomepageCompreVo> util = new ExcelUtil<HomepageCompreVo>(HomepageCompreVo.class);
        if (!isAll) {
            PageHelper.startPage(pageIndex, pageSize);
            List<HomepageCompreVo> homepageCompreVos = medicalHomePageService.queryAll2(deptCode, doctorCode, hospitalTime, shortAgain, diagType);
            PageInfo pageInfo = medicalHomePageService.commonDealPage(pageIndex, pageSize, homepageCompreVos);
            List<HomepageCompreVo> list = pageInfo.getList();
            return util.exportExcel(list, "病例综合数据");
        } else {
            List<HomepageCompreVo> homepageCompreVos = medicalHomePageService.queryAll2(deptCode, doctorCode, hospitalTime, shortAgain, diagType);
            return util.exportExcel(homepageCompreVos, "病例综合数据");
        }
    }

    @ApiOperation("病案综合AdmissionNo查询")
    @GetMapping("/queryAllAdmission")
    public R<List<Map<String, String>>> queryAllAdmission(
            @RequestParam(value = "deptId", required = false) String deptCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "hospitalTime", required = false) Integer hospitalTime,
            @RequestParam(value = "shortAgain", required = false) boolean shortAgain,
            @RequestParam(value = "diagType", required = false) String diagType) {
        //按条件查询medicalHomePage
        List<HomepageCompreVo> homepageCompreVos = medicalHomePageService.queryAll2(deptCode, doctorCode, hospitalTime, shortAgain, diagType);
        List<Map<String, String>> result = medicalHomePageService.selectAllAdmissionNo(homepageCompreVos);
        return R.ok(result);
    }

    @ApiOperation("病案首页列表分页查询")
    @GetMapping("/queryList")
    public R<PageInfo<HomepageListVo>> queryList(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateType", required = false) String dateType,
            @RequestParam(value = "recordIdOrHospitalizedNo", required = false) String recordIdOrHospitalizedNo,
            @RequestParam(value = "staffCode", required = false) String staffCode,
            @ApiParam("质控问题类型,code,unCode,illegal,not") @RequestParam(value = "problemType", required = false) String problemType,
            @RequestParam(value = "diagType", required = false) String diagType,
            @RequestParam(value = "pageIndex") Integer pageIndex,
            @RequestParam(value = "pageSize") Integer pageSize) {
        // List<HomepageListVo> homepageCompreVos = medicalHomePageService.queryList(recordIdOrHospitalizedNo, diagType, deptId, doctorCode, staffCode, "", date);
        List<HomepageListVo> homepageCompreVos = medicalHomePageService.queryList2(recordIdOrHospitalizedNo, diagType, deptId, doctorCode, staffCode, "", date, dateType, problemType, pageIndex, pageSize);
        PageInfo<HomepageListVo> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, homepageCompreVos);
        // PageInfo<HomepageListVo> pageInfo = medicalHomePageService.commonDealPage(pageIndex, pageSize, homepageCompreVos);
        return R.ok(pageInfo);
    }

    @ApiOperation("病案首页列表查询所有的Admission")
    @GetMapping("/queryListAllAdmission")
    public R<List<Map<String, String>>> queryListAllAdmission(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "groupCode", required = false) String groupCode,
            @RequestParam(value = "dateType", required = false) String dateType,
            @RequestParam(value = "recordIdOrHospitalizedNo", required = false) String recordIdOrHospitalizedNo,
            @RequestParam(value = "staffCode", required = false) String staffCode,
            @ApiParam("质控问题类型,code,unCode,illegal,not") @RequestParam(value = "problemType", required = false) String problemType,
            @RequestParam(value = "focusOnTrack", required = false) String diagType) {
        List<Map<String, String>> result = medicalHomePageService.queryListAllAdmission(recordIdOrHospitalizedNo, diagType, problemType, deptId, doctorCode, staffCode, "", date, dateType,groupCode );
        return R.ok(result);
    }

    @ApiOperation("病案首页列表excel文件导出接口")
    @GetMapping("/list/excel/downloadExcel")
    public AjaxResult downloadExcel(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "recordIdOrHospitalizedNo", required = false) String recordIdOrHospitalizedNo,
            @RequestParam(value = "staffCode", required = false) String staffCode,
            @RequestParam(value = "diagType", required = false) String diagType,
            @ApiParam("质控问题类型,code,unCode,illegal,not") @RequestParam(value = "problemType", required = false) String problemType,
            @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
            @RequestParam(value = "pageSize", required = false) Integer pageSize, @RequestParam(value = "isAll") boolean isAll) {
        ExcelUtil<HomepageListVo> util = new ExcelUtil<HomepageListVo>(HomepageListVo.class);
        if (!isAll) {
            List<HomepageListVo> homepageCompreVos = medicalHomePageService.queryList2(recordIdOrHospitalizedNo, diagType, deptId, doctorCode, staffCode, "", date, "", problemType, pageIndex, pageSize);
            PageInfo<HomepageListVo> pageInfo = medicalHomePageService.commonDealPage(pageIndex, pageSize, homepageCompreVos);
            List<HomepageListVo> list = pageInfo.getList();
            return util.exportExcel(list, "病案首页列表数据");
        } else {
            List<HomepageListVo> homepageCompreVos = medicalHomePageService.queryList2(recordIdOrHospitalizedNo, diagType, deptId, doctorCode, staffCode, "", date, "", problemType, null, null);
            return util.exportExcel(homepageCompreVos, "病案首页列表数据");
        }
    }

    @ApiOperation("病案首页批量导入首页")
    @GetMapping("/excel/uploadHomepage")
    public R<String> uploadHomepage(@ApiParam("文件地址") @RequestParam("url") String url) {
        medicalHomePageService.uploadHomepage(url);
        return R.ok("文件导入成功");
    }

}


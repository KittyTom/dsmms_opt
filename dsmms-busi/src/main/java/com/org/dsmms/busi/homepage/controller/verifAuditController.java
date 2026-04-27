package com.org.dsmms.busi.homepage.controller;

import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.service.IVerifAuditBatchDetailService;
import com.org.dsmms.busi.homepage.service.IVerifAuditBatchService;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditFeeDetailVo;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditIllFeeDoctorPicVo;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditIllFeePicVo;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditIllegalNameFeeListVo;
import com.org.dsmms.busi.homepage.vo.audit.problem.*;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.utils.PageUtils;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2023-06-19 10:32
 * @Describe 审核总控制器
 */
@Api(value = "审核部分接口", tags = {"审核部分接口"})
@RestController
@RequestMapping("/verif/audit")
public class verifAuditController {
    @Autowired
    private IVerifAuditBatchService verifAuditBatchService;
    @Autowired
    private IVerifAuditBatchDetailService verifAuditBatchDetailService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    @ApiOperation("审核综合查询接口")
    @GetMapping("/queryCompre")
    public R<VerifAuditCompreVo> queryCompre(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        VerifAuditCompreVo verifAuditCompreVo = verifAuditBatchService.selectVerifAuditBatchCompre(deptId, dates.get(0), dates.get(1), dateType);
        return R.ok(verifAuditCompreVo);
    }

    @ApiOperation("审核违规问题列表查询接口")
    @GetMapping("/queryProblemList")
    public R<PageInfo<VerifAuditProblemListVo>> queryProblemList(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "pageIndex") Integer pageIndex,
            @RequestParam(value = "pageSize") Integer pageSize,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditProblemListVo> verifAuditProblemListVos = verifAuditBatchService.selectVerifProblemList(deptId, dates.get(0), dates.get(1), dateType);
        PageInfo<VerifAuditProblemListVo> pageInfo = new PageInfo<VerifAuditProblemListVo>(verifAuditProblemListVos);
        return R.ok(pageInfo);
    }

    @ApiOperation("违规问题分布分析接口/违规问题情况")
    @GetMapping("/queryProblemDetail")
    public R<VerifAuditProblemDetailVo> queryProblemDetail(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        VerifAuditProblemDetailVo verifAuditProblemDetailVo = verifAuditBatchService.selectAuditProblemDetail(deptId, dates.get(0), dates.get(1), dateType);
        return R.ok(verifAuditProblemDetailVo);
    }

    @ApiOperation("审核违规名称列表查询接口")
    @GetMapping("/queryIllegalList")
    public R<PageInfo<VerifAuditIllegalNameListVo>> queryIllegalList(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "pageIndex") Integer pageIndex,
            @RequestParam(value = "pageSize") Integer pageSize,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
//        PageHelper.startPage(pageIndex, pageSize);
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditIllegalNameListVo> verifAuditProblemListVos = verifAuditBatchService.selectIllegalNameList(deptId, dates.get(0), dates.get(1), dateType);
        PageInfo<VerifAuditIllegalNameListVo> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, verifAuditProblemListVos);
//        PageHelper.clearPage();
        return R.ok(pageInfo);
    }

    @ApiOperation("审核违规病例列表查询接口")
    @GetMapping("/queryAuditMedicalList")
    public R<PageInfo<VerifAuditMedicalList>> queryAuditMedicalList(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "illegalCode", required = false) String illegalCode,
            @RequestParam(value = "pageIndex") Integer pageIndex,
            @RequestParam(value = "pageSize") Integer pageSize,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
//        PageHelper.startPage(pageIndex, pageSize);
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditMedicalList> verifAuditMedicalLists = verifAuditBatchService.selectAuditMedicalList(deptId, dates.get(0), dates.get(1), illegalCode, dateType);
        PageInfo<VerifAuditMedicalList> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, verifAuditMedicalLists);
//        PageHelper.clearPage();
        return R.ok(pageInfo);
    }

    @ApiOperation("审核病案详情基础信息查询")
    @GetMapping("/queryVerifAuditMedicalDetailBasis")
    public R<VerifAuditMedicalDetailBasicsVo> queryVerifAuditMedicalDetailBasis(@RequestParam("medicalHomePageId") String medicalHomePageId, @RequestParam("admissionNo") String admissionNo) {
        VerifAuditMedicalDetailBasicsVo verifAuditMedicalDetailBasicsVo = medicalHomePageService.selectAuditMedicalBasicsByIdAndAdmission(medicalHomePageId, admissionNo);
        return R.ok(verifAuditMedicalDetailBasicsVo);
    }

    @ApiOperation("审核病案详情计算信息查询")
    @GetMapping("/queryVerifAuditMedicalDetailCalculate")
    public R<VerifAuditMedicalDetailCalculateVo> queryHomepageCalculateDetail(@RequestParam("medicalHomePageId") String medicalHomePageId, @RequestParam("admissionNo") String admissionNo) {
        VerifAuditMedicalDetailCalculateVo verifAuditMedicalDetailCalculateVo = verifAuditBatchService.selectAuditHomepageCalculateDetail(medicalHomePageId, admissionNo);
        return R.ok(verifAuditMedicalDetailCalculateVo);
    }

    @ApiOperation("审核用获取所有时间")
    @GetMapping("/queryAllDate")
    public R<DateVo> queryAllDate(@RequestParam(value = "type", required = false) String type, @RequestParam(value = "dateName", required = false) String dateName) {
        DateVo dateVo = verifAuditBatchService.selectAllDate(type, dateName);
        return R.ok(dateVo);
    }

    public static List<String> getDateName(String date, String dateName) {
        List<String> list = new ArrayList<>();
        String billDate = "";
        String dischargeDate = "";
        if ("billDate".equals(dateName)) {
            billDate = date;
        } else {
            dischargeDate = date;
        }
        list.add(billDate);
        list.add(dischargeDate);
        return list;
    }

    @ApiOperation("审核用获取病例列表")
    @GetMapping("/queryAllAdmissionAudit")
    public R<List<Map<String, String>>> queryAllAdmissionAudit(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "illegalCode", required = false) String illegalCode,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditMedicalList> verifAuditMedicalLists = verifAuditBatchService.selectAuditMedicalList(deptId, dates.get(0), dates.get(1), illegalCode, dateType);
        List<Map<String, String>> collect = verifAuditBatchService.queryAllAdmission(verifAuditMedicalLists);
        return R.ok(collect);
    }

    @ApiOperation("审核用违规问题趋势图")
    @GetMapping("/queryIllProblemPic")
    public R<List<VerifAuditIllProblemPicVo>> queryIllProblemPic(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditIllProblemPicVo> verifAuditIllProblemPicVos = verifAuditBatchService.selectIllProblemPic(deptId, dates.get(0), dates.get(1), dateType);
        return R.ok(verifAuditIllProblemPicVos);
    }

    @ApiOperation("审核用违规问题排名图")
    @GetMapping("/queryIllDoctorPic")
    public R<List<VerifAuditIllDoctorPicVo>> queryIllDoctorPic(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditIllDoctorPicVo> verifAuditIllDoctorPicVos = verifAuditBatchService.selectIllDoctorPic(deptId, dates.get(0), dates.get(1), dateType);
        return R.ok(verifAuditIllDoctorPicVos);
    }

    /*以下为费用部分*/
    @ApiOperation("审核违规费用列表查询接口")
    @GetMapping("/queryFeeList")
    public R<PageInfo<VerifAuditFeeListVo>> queryFeeList(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "pageIndex") Integer pageIndex,
            @RequestParam(value = "pageSize") Integer pageSize,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditFeeListVo> verifAuditFeeListVos = verifAuditBatchService.selectVerifFeeList(deptId, dates.get(0), dates.get(1), dateType);
        PageInfo<VerifAuditFeeListVo> pageInfo = new PageInfo<VerifAuditFeeListVo>(verifAuditFeeListVos);
        return R.ok(pageInfo);
    }

    @ApiOperation("违规费用分布分析接口/违规费用情况")
    @GetMapping("/queryFeeDetail")
    public R<VerifAuditFeeDetailVo> queryFeeDetail(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        VerifAuditFeeDetailVo verifAuditFeeDetailVo = verifAuditBatchService.selectAuditFeeDetail(deptId, dates.get(0), dates.get(1), dateType);
        return R.ok(verifAuditFeeDetailVo);
    }

    @ApiOperation("审核用违规费用趋势图")
    @GetMapping("/queryIllFeePic")
    public R<List<VerifAuditIllFeePicVo>> queryIllFeePic(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditIllFeePicVo> verifAuditIllFeePicVos = verifAuditBatchService.selectIllFeePic(deptId, dates.get(0), dates.get(1), dateType);
        return R.ok(verifAuditIllFeePicVos);
    }

    @ApiOperation("审核用违规费用排名图")
    @GetMapping("/queryIllFeeDoctorPic")
    public R<List<VerifAuditIllFeeDoctorPicVo>> queryIllFeeDoctorPic(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditIllFeeDoctorPicVo> verifAuditIllFeeDoctorPicVos = verifAuditBatchService.selectIllFeeDoctorPic(deptId, dates.get(0), dates.get(1), dateType);
        return R.ok(verifAuditIllFeeDoctorPicVos);
    }

    //
    @ApiOperation("审核违规费用名称列表查询接口")
    @GetMapping("/queryIllegalFeeList")
    public R<PageInfo<VerifAuditIllegalNameFeeListVo>> queryIllegalFeeList(
            @RequestParam(value = "deptId", required = false) String deptId,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) String dateName,
            @RequestParam(value = "pageIndex") Integer pageIndex,
            @RequestParam(value = "pageSize") Integer pageSize,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType) {
        List<String> dates = getDateName(date, dateName);
        List<VerifAuditIllegalNameFeeListVo> verifAuditIllegalNameFeeListVos = verifAuditBatchService.selectIllegalFeeNameList(deptId, dates.get(0), dates.get(1), dateType);
        PageInfo<VerifAuditIllegalNameFeeListVo> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, verifAuditIllegalNameFeeListVos);
        return R.ok(pageInfo);
    }
}

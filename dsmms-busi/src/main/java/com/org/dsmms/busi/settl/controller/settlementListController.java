package com.org.dsmms.busi.settl.controller;

import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.homepage.service.*;
import com.org.dsmms.busi.homepage.vo.SettlementListCompreVo;
import com.org.dsmms.busi.homepage.vo.SettlementListDetailVo;
import com.org.dsmms.busi.homepage.vo.exc.SettlementListDetailVoExc;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.settl.domain.DoctorVo;
import com.org.dsmms.busi.settl.domain.StaffVo;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.settl.vo.DoctorGroupVo;
import com.org.dsmms.busi.utils.PageUtils;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2022-12-17 14:01
 * @Describe
 */
@Api(value = "结算清单接口", tags = {"结算清单接口"})
@RestController
@RequestMapping("/settlementList")
public class settlementListController {
    @Autowired
    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    private IListFeeService listFeeService;
    @Autowired
    private IListOperationDetailService listOperationDetailService;
    @Autowired
    private IListOperationService listOperationService;
    @Autowired
    private IHomepageDiagnosisExtendService homepageDiagnosisExtendService;
    @Autowired
    private IHomePageReviewService homePageReviewService;

    @ApiOperation("结算清单综合查询")
    @GetMapping("/list")
    public R<PageInfo<SettlementListCompreVo>> queryAll(@ApiParam("清单号") @RequestParam(value = "admissionNo", required = false) String admissionNo,
                                                        @ApiParam("病案号") @RequestParam(value = "medicalRecordId", required = false) String medicalRecordId,
                                                        @ApiParam("重点追踪") @RequestParam(value = "focusOnTrack", required = false) String focusOnTrack,
                                                        @ApiParam("部门id") @RequestParam(value = "deptId", required = false) String deptId,
                                                        @ApiParam("医生姓名") @RequestParam(value = "doctorName", required = false) String doctorName,
                                                        @ApiParam("医生编码") @RequestParam(value = "doctorCode", required = false) String doctorCode,
                                                        @ApiParam("入组编码") @RequestParam(value = "dipCode", required = false) String dipCode,
                                                        @ApiParam("参保地Id") @RequestParam(value = "areaId", required = false) String areaId,
                                                        @ApiParam("参保地") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
                                                        @ApiParam("质控问题类型,code,unCode,illegal,not") @RequestParam(value = "problemType", required = false) String problemType,
                                                        @ApiParam("统筹基金收入变化，gain，loss,flat") @RequestParam(value = "poolOfIncomeChange", required = false) String poolOfIncomeChange,
                                                        @ApiParam("编码人") @RequestParam(value = "staffCode", required = false) String staffCode,
                                                        @ApiParam("时间") @RequestParam(value = "billDate", required = false) String billDate,
                                                        @RequestParam("pageIndex") Integer pageIndex,
                                                        @RequestParam("pageSize") Integer pageSize

    ) {
        /*SettlementListCompre settlementListCompre = new SettlementListCompre();
        settlementListCompre.setAdmissionNo(admissionNo);
        settlementListCompre.setMedicalRecordId(medicalRecordId);
        settlementListCompre.setFocusOnTrack(focusOnTrack);
        settlementListCompre.setDeptId(deptId);
        settlementListCompre.setDipCode(dipCode);
        settlementListCompre.setDoctorCode(doctorCode);
        settlementListCompre.setDoctorName(doctorName);
        settlementListCompre.setStaffCode(staffCode);
        settlementListCompre.setCreateStaff(staffCode);
        settlementListCompre.setYyId(BusiConstants.SYSTEM_SETTLE);
        settlementListCompre.setBillDate(billDate);
        List<SettlementListCompreVo> settlementListCompreVos = medicalHomePageService.querySettlementListCompre(settlementListCompre);
        */
        List<SettlementListCompreVo> settlementListCompreVos = medicalHomePageService.querySettlementListCompre2(medicalRecordId, admissionNo, focusOnTrack, deptId, dipCode, doctorCode, doctorName, staffCode, billDate, unusualFlag, problemType, poolOfIncomeChange, pageIndex, pageSize);
        PageInfo<SettlementListCompreVo> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, settlementListCompreVos);

        // PageInfo<SettlementListCompreVo> pageInfo = new PageInfo<>(settlementListCompreVos);
        //PageInfo<SettlementListCompreVo> pageInfo = medicalHomePageService.amendPage(pageIndex, pageSize, settlementListCompreVos);
        return R.ok(pageInfo);
    }

    @ApiOperation("查询清单中所有的编码员")
    @GetMapping("/queryCodeStaffs")
    public R<List<StaffVo>> queryAllCodeStaff(@ApiParam("类型识别参数") @RequestParam(value = "type", required = false, defaultValue = "1000") String yyId
    ) {
        List<StaffVo> staffVos = medicalHomePageService.selectCodeStaffs(yyId);
        return R.ok(staffVos);
    }

    @ApiOperation("查询清单中所有的主诊医师")
    @GetMapping("/queryDoctors")
    public R<List<DoctorVo>> queryDoctors(@ApiParam("类型识别参数") @RequestParam(value = "type", required = false, defaultValue = "1000") String yyId
    ) {
        List<DoctorVo> doctors = medicalHomePageService.selectDoctors(yyId);
        return R.ok(doctors);
    }

    @ApiOperation("查询清单中所有的主诊组")
    @GetMapping("/queryGroupDoctors")
    public R<List<DoctorGroupVo>> queryGroupDoctors(@ApiParam("类型识别参数") @RequestParam(value = "type", required = false, defaultValue = "1000") String yyId
    ) {
        List<DoctorGroupVo> doctors = medicalHomePageService.selectDoctorGroups(yyId);
        return R.ok(doctors);
    }

    @ApiOperation("结算清单病例明细接口")
    @GetMapping("/query")
    public R<SettlementListDetailVoExc> query(@RequestParam("medicalHomePageId") String medicalHomePageId, @RequestParam("admissionNo") String admissionNo) {
        SettlementListDetailVo settlementListDetailVo = medicalHomePageService.queryByAdmissionNo(medicalHomePageId, admissionNo);
        SettlementListDetailVoExc settlementListDetailVoExc = medicalHomePageService.exceptRemark(settlementListDetailVo);
        return R.ok(settlementListDetailVoExc);
    }

    @ApiOperation("修改费用信息")
    @PostMapping("/listFee/update")
    public R<String> ListFeeUpdate(@RequestBody SettlementListDetailVo settlementListDetailVo) {
        listFeeService.updateListFeeAndExt(settlementListDetailVo);
        return R.ok("修改费用信息成功");
    }

    @ApiOperation("修改患者基本信息")
    @PostMapping("/patient/update")
    public R<String> patientUpdate(@RequestBody SettlementListDetailVo settlementListDetailVo) {
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        BeanUtils.copyProperties(settlementListDetailVo, medicalHomePage);
        medicalHomePageService.updateMedicalHomePage(medicalHomePage);
        return R.ok("修改患者基本信息成功");
    }

//    @ApiOperation("修改手术信息")
//    @PostMapping("/operation/update")
//    public R<String> operationUpdate(@RequestBody SettlementListDetailVo settlementListDetailVo) {
//        List<ListOperationVo> listOperations = settlementListDetailVo.getListOperations();
//        for (ListOperationVo vo : listOperations) {
//            ListOperation listOperation = new ListOperation();
//            BeanUtils.copyProperties(vo, listOperation);
//            listOperationService.updateListOperation(listOperation);
//            List<ListOperationDetail> listOperationDetails = vo.getListOperationDetails();
//            for (ListOperationDetail operationDetail : listOperationDetails) {
//                listOperationDetailService.updateListOperationDetail(operationDetail);
//            }
//        }
//
//        return R.ok("修改手术信息成功");
//    }

    @ApiOperation("修改其他信息")
    @PostMapping("/other/update")
    public R<String> otherUpdate(@RequestBody SettlementListDetailVo settlementListDetailVo) {
        List<HomePageDiagExtdVo> homePageDiagExtdVos = settlementListDetailVo.getHomePageDiagExtdVos();
        for (HomePageDiagExtdVo vo : homePageDiagExtdVos) {
            HomepageDiagnosisExtend homepageDiagnosisExtend = new HomepageDiagnosisExtend();
            BeanUtils.copyProperties(vo, homepageDiagnosisExtend);
            homepageDiagnosisExtendService.updateHomepageDiagnosisExtend(homepageDiagnosisExtend);
        }
        return R.ok("修改其他信息成功");
    }

    @ApiOperation("修改结算清单状态")
    @PutMapping("/updateSettleStatus")
    public R<String> updateSettleStatus(@RequestParam("admissionId") String admissionId, @RequestParam("status") int status,
                                        @RequestParam("reviewRemark") String reviewRemark) {
        medicalHomePageService.updateMedicalHomePageStatus(admissionId, status, reviewRemark);
        //int statusCd = medicalHomePageService.updateMedicalHomePage(medicalHomePage);
        return R.ok("修改审核状态成功");
    }

    @ApiOperation("结算清单admission查询")
    @GetMapping("/queryAllAdmission")
    public R<List<Map<String, String>>> queryAllAdmission(@ApiParam("清单号") @RequestParam(value = "admissionNo", required = false) String admissionNo,
                                                          @ApiParam("病案号") @RequestParam(value = "medicalRecordId", required = false) String medicalRecordId,
                                                          @ApiParam("重点追踪") @RequestParam(value = "focusOnTrack", required = false) String focusOnTrack,
                                                          @ApiParam("部门id") @RequestParam(value = "deptId", required = false) String deptId,
                                                          @ApiParam("医生姓名") @RequestParam(value = "doctorName", required = false) String doctorName,
                                                          @ApiParam("医生编码") @RequestParam(value = "doctorCode", required = false) String doctorCode,
                                                          @ApiParam("参保地Id") @RequestParam(value = "areaId", required = false) String areaId,
                                                          @ApiParam("参保地") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
                                                          @ApiParam("质控问题类型,code,unCode,illegal,not") @RequestParam(value = "problemType", required = false) String problemType,
                                                          @ApiParam("统筹基金收入变化，gain，loss,flat") @RequestParam(value = "poolOfIncomeChange", required = false) String poolOfIncomeChange,
                                                          @ApiParam("入组编码") @RequestParam(value = "groupCode", required = false) String dipCode,
                                                          @ApiParam("编码人") @RequestParam(value = "staffCode", required = false) String staffCode,
                                                          @ApiParam("时间") @RequestParam(value = "billDate", required = false) String billDate,
                                                          @ApiParam("类型识别参数") @RequestParam(value = "type", required = false, defaultValue = "1000") String yyId
    ) {
//        SettlementListCompre settlementListCompre = new SettlementListCompre();
//        settlementListCompre.setAdmissionNo(admissionNo);
//        settlementListCompre.setMedicalRecordId(medicalRecordId);
//        settlementListCompre.setFocusOnTrack(focusOnTrack);
//        settlementListCompre.setDipCode(dipCode);
//        settlementListCompre.setDeptId(deptId);
//        settlementListCompre.setDoctorCode(doctorCode);
//        settlementListCompre.setDoctorName(doctorName);
//        settlementListCompre.setCreateStaff(staffCode);
//        settlementListCompre.setCreateStaff(staffCode);
//        settlementListCompre.setYyId(yyId);
//        settlementListCompre.setBillDate(billDate);
        //todo 新开发
        // List<SettlementListCompreVo> settlementListCompreVos = medicalHomePageService.querySettlementListCompre2(medicalRecordId, admissionNo, focusOnTrack, deptId, dipCode, doctorCode, doctorName, staffCode, billDate, null, null);
        List<Map<String, String>> collect = medicalHomePageService.queryAllAdmission(medicalRecordId, admissionNo, unusualFlag, problemType, poolOfIncomeChange, focusOnTrack, deptId, dipCode, doctorCode, doctorName, staffCode, billDate, yyId);
        // List<Map<String, String>> collect = new ArrayList<>();
        return R.ok(collect);
    }

    @ApiOperation("结算清单对象修改")
    @PutMapping("/settleList/update")
    public R<String> settleListUpdate(@RequestBody SettlementListDetailVo settlementListDetailVo) {
        medicalHomePageService.updateSettleList(settlementListDetailVo);
        return R.ok("清单修改成功");
    }

    @ApiOperation("结算清单导出接口")
    @GetMapping("/excel/downloadExcel")
    public AjaxResult downloadExcel(@ApiParam("清单号") @RequestParam(value = "admissionNo", required = false) String admissionNo,
                                    @ApiParam("病案号") @RequestParam(value = "medicalRecordId", required = false) String medicalRecordId,
                                    @ApiParam("重点追踪") @RequestParam(value = "focusOnTrack", required = false) String focusOnTrack,
                                    @ApiParam("部门id") @RequestParam(value = "deptId", required = false) String deptId,
                                    @ApiParam("医生姓名") @RequestParam(value = "doctorName", required = false) String doctorName,
                                    @ApiParam("入组编码") @RequestParam(value = "dipCode", required = false) String dipCode,
                                    @ApiParam("编码人") @RequestParam(value = "staffCode", required = false) String staffCode,
                                    @ApiParam("参保地Id") @RequestParam(value = "areaId", required = false) String areaId,
                                    @ApiParam("参保地") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
                                    @ApiParam("质控问题类型,code,unCode,illegal,not") @RequestParam(value = "problemType", required = false) String problemType,
                                    @ApiParam("统筹基金收入变化，gain，loss,flat") @RequestParam(value = "poolOfIncomeChange", required = false) String poolOfIncomeChange,
                                    @ApiParam("时间") @RequestParam(value = "billDate", required = false) String billDate,
                                    @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
                                    @RequestParam(value = "pageSize", required = false) Integer pageSize,
                                    @RequestParam("isAll") boolean isAll) {
//        SettlementListCompre settlementListCompre = new SettlementListCompre();
//        settlementListCompre.setAdmissionNo(admissionNo);
//        settlementListCompre.setMedicalRecordId(medicalRecordId);
//        settlementListCompre.setFocusOnTrack(focusOnTrack);
//        settlementListCompre.setDeptId(deptId);
//        settlementListCompre.setDoctorName(doctorName);
//        settlementListCompre.setStaffCode(staffCode);
//        settlementListCompre.setYyId(BusiConstants.SYSTEM_SETTLE);
//        settlementListCompre.setBillDate(billDate);
        ExcelUtil<SettlementListCompreVo> util = new ExcelUtil<SettlementListCompreVo>(SettlementListCompreVo.class);
        if (!isAll) {
            List<SettlementListCompreVo> settlementListCompreVos = medicalHomePageService.querySettlementListCompre2(medicalRecordId, admissionNo, focusOnTrack, deptId, dipCode, "", doctorName, staffCode, billDate, unusualFlag, problemType, poolOfIncomeChange, pageIndex, pageSize);
            PageInfo<SettlementListCompreVo> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, settlementListCompreVos);
            //   PageInfo<SettlementListCompreVo> pageInfo = new PageInfo<>(settlementListCompreVos);
            List<SettlementListCompreVo> list = pageInfo.getList();
            return util.exportExcel(list, "清单综合数据");
        } else {
            List<SettlementListCompreVo> settlementListCompreVos = medicalHomePageService.querySettlementListCompre2(medicalRecordId, admissionNo, focusOnTrack, deptId, dipCode, "", doctorName, staffCode, billDate, unusualFlag, problemType, poolOfIncomeChange, null, null);
            return util.exportExcel(settlementListCompreVos, "清单综合数据");
        }
    }

    @ApiOperation("查询所有的时间")
    @GetMapping("/queryAllDate")
    public R<DateVo> queryAllDate(@RequestParam(value = "type", required = false) String type,
                                  @RequestParam(value = "medicalType") String medicalType,
                                  @RequestParam(value = "dateType") String dateType) {

        DateVo dateVo = medicalHomePageService.selectAllDate(type, medicalType, dateType);
        return R.ok(dateVo);
    }

    @ApiOperation("修改清单/首页的审阅备注")
    @PutMapping("/updateHomepageReviewRemark")
    public R<String> updateHomepageReviewRemark(@RequestParam("admissionNo") String admissionNo,
                                                @RequestParam("medicalHomePageId") String medicalHomePageId,
                                                @RequestParam("reviewRemark") String reviewRemark) {
        homePageReviewService.updateHomePageReviewRemark(admissionNo, medicalHomePageId, reviewRemark);
        return R.ok("修改审阅备注成功");
    }

    @ApiOperation("查询清单/首页的审阅备注")
    @GetMapping("/selectHomepageReviewRemark")
    public R<HomePageReview> selectHomepageReviewRemark(@RequestParam("admissionNo") String admissionNo,
                                                        @RequestParam("medicalHomePageId") String medicalHomePageId
    ) {
        HomePageReview homePageReview = homePageReviewService.queryHomepageReviewRemark(admissionNo, medicalHomePageId);
        return R.ok(homePageReview);
    }
}

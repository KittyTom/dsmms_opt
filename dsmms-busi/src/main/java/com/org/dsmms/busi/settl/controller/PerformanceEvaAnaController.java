package com.org.dsmms.busi.settl.controller;

import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.settl.vo.operationAnalysis.*;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-11-02 10:11
 * @Describe 绩效评价分析模块控制器
 */
@Api(value = "绩效评价分析模块控制器", tags = {"绩效评价分析模块控制器"})
@RestController
@RequestMapping("/PerformanceEvaAna")
public class PerformanceEvaAnaController {
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    @ApiOperation("查询分组入组分布接口")
    @GetMapping("/queryEntrySettlementDis")
    public R<EntrySettlementDisPerVo> selectEntrySettlementDis(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        EntrySettlementDisPerVo entrySettlementDisPerVo = new EntrySettlementDisPerVo();
        EntrySettlementDisVo entrySettlementDisVo = medicalHomePageService.selectEntrySettlementDis(deptCode, null, doctorCode, null, date, dateName, dateType, settleType, null, null, null, "SOME");
        BeanUtils.copyProperties(entrySettlementDisVo, entrySettlementDisPerVo);
        return R.ok(entrySettlementDisPerVo);
    }

    @ApiOperation("查询分组入组分布接口")
    @GetMapping("/queryGroupEntryDis")
    public R<GroupEntryDisPerVo> selectGroupEntryDisVo(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        GroupEntryDisVo groupEntryDisVo = medicalHomePageService.selectGroupEntryDis(deptCode, null, doctorCode, null, date, dateName, dateType, settleType, null, null, null, "SOME");
        GroupEntryDisPerVo groupEntryDisPerVo = new GroupEntryDisPerVo();
        BeanUtils.copyProperties(groupEntryDisVo, groupEntryDisPerVo);
        return R.ok(groupEntryDisPerVo);
    }

    @ApiOperation("查询时间费用指标")
    @GetMapping("/queryTimeCostIndex")
    public R<List<PerformanceDisVo>> selectTimeCostIndex(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        List<PerformanceDisVo> performanceDisVos = medicalHomePageService.selectPerformanceDis(deptCode, doctorCode, settleType, date, dateType, dateName);
        return R.ok(performanceDisVos);
    }
    @ApiOperation("查询例均费用和病案数量")
    @GetMapping("/queryAveCostAndMedicalNumPic")
    public R<List<AveCostAndVo>> selectAveCostAndMedicalNumPic(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        List<AveCostAndVo> aveCostAndVos = medicalHomePageService.selectAveCostAndMedicalNumPic(deptCode, doctorCode, settleType, date, dateType, dateName);
        return R.ok(aveCostAndVos);
    }

    @ApiOperation("查询例均费用和CMI")
    @GetMapping("/queryAveCostAndCMIPic")
    public R<List<AveCostAndVo>> selectAveCostAndCMIPic(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        List<AveCostAndVo> aveCostAndVos = medicalHomePageService.selectAveCostAndCMIPic(deptCode, doctorCode, settleType, date, dateType, dateName);
        return R.ok(aveCostAndVos);
    }

    @ApiOperation("查询例均费用和平均RW")
    @GetMapping("/queryAveCostAndRwAvPic")
    public R<List<AveCostAndVo>> selectAveCostAndRwAvPic(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        List<AveCostAndVo> aveCostAndVos = medicalHomePageService.selectAveCostAndRwAvPic(deptCode, doctorCode, settleType, date, dateType, dateName);
        return R.ok(aveCostAndVos);
    }
}

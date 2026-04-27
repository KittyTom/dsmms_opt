package com.org.dsmms.busi.settl.controller;

import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.settl.vo.operationAnalysis.*;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2023-11-02 10:10
 * @Describe 入组结算分析模块控制器
 */
@Api(value = "入组结算分析模块控制器", tags = {"入组结算分析模块控制器"})
@RestController
@RequestMapping("/EntrySettAna")
public class EntrySettAnaController {
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    @ApiOperation("查询入组结算分布接口")
    @GetMapping("/queryEntrySettlementDis")
    public R<EntrySettlementDisVo> selectEntrySettlementDis(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        EntrySettlementDisVo entrySettlementDisVo = medicalHomePageService.selectEntrySettlementDis(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateName, dateType, settleType,firstLevelCode,secondLevelCode,thirdLevelCode, "ALL");
        return R.ok(entrySettlementDisVo);
    }

    @ApiOperation("查询分组入组分布接口")
    @GetMapping("/queryGroupEntryDis")
    public R<GroupEntryDisVo> selectGroupEntryDisVo(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        GroupEntryDisVo groupEntryDisVo = medicalHomePageService.selectGroupEntryDis(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateName, dateType, settleType,firstLevelCode,secondLevelCode,thirdLevelCode, "ALL");
        return R.ok(groupEntryDisVo);
    }

    @ApiOperation("查询模拟收入变化图")
    @GetMapping("/queryIncomeChangeSimulation")
    public R<Map<String, BigDecimal>> selectIncomeChangeSimulation(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        Map<String, BigDecimal> resultMap = medicalHomePageService.selectIncomeChangeSimulation(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);
        return R.ok(resultMap);
    }

    @ApiOperation("住院费用构成图")
    @GetMapping("/queryHosCostCompositionDis")
    public R<HosCostCompositionDisVo> selectHosCostCompositionDis(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        HosCostCompositionDisVo hosCostCompositionDisVo = medicalHomePageService.selectHosCostCompositionDis(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);

        return R.ok(hosCostCompositionDisVo);
    }

    @ApiOperation("住院费用趋势图")
    @GetMapping("/queryHosCostCompositionTrend")
    public R<Map<String, HosCostCompositionDisVo>> selectHosCostCompositionTrend(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        Map<String, HosCostCompositionDisVo> resultMap = medicalHomePageService.selectHosCostCompositionTrend(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);
        return R.ok(resultMap);
    }

    @ApiOperation("高、低、正常倍率等病例数分布图")
    @GetMapping("/queryCaseRateGraphDis")
    public R<CaseRateGraphDisVo> selectCaseRateGraphDis(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        CaseRateGraphDisVo caseRateGraphDisVo = medicalHomePageService.selectCaseRateGraphDis(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);
        return R.ok(caseRateGraphDisVo);
    }

    @ApiOperation("高、低、正常倍率等病例数趋势图")
    @GetMapping("/queryCaseRateGraphTrend")
    public R<Map<String, CaseRateGraphDisVo>> selectCaseRateGraphTrend(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType

    ) {
        Map<String, CaseRateGraphDisVo> caseRateGraphDisVos = medicalHomePageService.selectCaseRateGraphTrend(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);
        return R.ok(caseRateGraphDisVos);
    }

    @ApiOperation("药品、耗材费用占比图")
    @GetMapping("/queryMedicalCostPercentage")
    public R<Map<String, MedicalCostVo>> selectMedicalCostPercentage(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        Map<String, MedicalCostVo> map = medicalHomePageService.selectMedicalCostPercentage(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);
        return R.ok(map);
    }

    @ApiOperation("例均住院费用（院内）图")
    @GetMapping("/queryAverageInepticCost")
    public R<Map<String, BigDecimal>> selectAverageInepticCost(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        Map<String, BigDecimal> resultMap = medicalHomePageService.selectAverageInepticCost(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);

        return R.ok(resultMap);
    }

    @ApiOperation("平均住院日（院内）图")
    @GetMapping("/queryAverageInPatientDays")
    public R<Map<String, BigDecimal>> selectAverageInPatientDays(
            @RequestParam(value = "deptCode", required = false) String deptCode,
            @RequestParam(value = "doctorGroupCode", required = false) String doctorGroupCode,
            @RequestParam(value = "doctorCode", required = false) String doctorCode,
            @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
            @RequestParam(value = "firstLevelCode",required = false) String firstLevelCode,
            @RequestParam(value = "secondLevelCode",required = false) String secondLevelCode,
            @RequestParam(value = "thirdLevelCode",required = false) String thirdLevelCode,
            @RequestParam(value = "date", required = false) String date,
            @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
            @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType
    ) {
        Map<String, BigDecimal> resultMap = medicalHomePageService.selectAverageInPatientDays(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);

        return R.ok(resultMap);
    }



}

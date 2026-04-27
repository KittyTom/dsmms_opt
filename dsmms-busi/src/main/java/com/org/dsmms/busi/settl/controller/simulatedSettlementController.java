package com.org.dsmms.busi.settl.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.vo.SimulatedListVo;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.service.IMedicalFeedbackService;
import com.org.dsmms.busi.settl.vo.SimulatedVo;
import com.org.dsmms.busi.utils.DeptHelper;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2022-12-28 16:21
 * @Describe
 */
@Api(value = "模拟结算接口", tags = {"模拟结算接口"})
@RestController
@RequestMapping("/simulatedSettlement")
public class simulatedSettlementController {
    @Autowired
    private IMedicalFeedbackService medicalFeedbackService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    @ApiOperation("查询模拟结算列表")
    @GetMapping("/list")
    public R<PageInfo<SimulatedVo>> querySimulatedSettlementList(@ApiParam("科室、医生、Dip") @RequestParam("type") String type,
                                                                 @ApiParam("时间格式为yyyy-MM或者yyyy") @RequestParam(value = "date", required = false) String dateString,
                                                                 @ApiParam("参保地Id") @RequestParam(value = "areaId", required = false) String areaId,
                                                                 @ApiParam("参保地") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
                                                                 @ApiParam("统筹基金收入变化，gain，loss,flat") @RequestParam(value = "poolOfIncomeChange", required = false) String poolOfIncomeChange,
                                                                 @RequestParam("pageIndex") int pageIndex, @RequestParam("pageSize") int pageSize) {

        List<SimulatedVo> simulatedVos = medicalFeedbackService.getAllOverPlan(dateString, unusualFlag,poolOfIncomeChange,type);
        PageInfo<SimulatedVo> pageInfo = medicalFeedbackService.dealPage(pageIndex, pageSize, simulatedVos);
        return R.ok(pageInfo);
    }

    @ApiOperation("模拟结算信息导出列表")
    @GetMapping("/excel/downloadExcel")
    public AjaxResult downloadExcel(@ApiParam("科室、医生、Dip") @RequestParam("type") String type,
                                    @ApiParam("时间格式为yyyy-MM或者yyyy") @RequestParam(value = "date", required = false) String dateString,
                                    @ApiParam("参保地Id") @RequestParam(value = "areaId", required = false) String areaId,
                                    @ApiParam("参保地") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
                                    @ApiParam("统筹基金收入变化，gain，loss,flat") @RequestParam(value = "poolOfIncomeChange", required = false) String poolOfIncomeChange,
                                    @RequestParam(value = "pageIndex", required = false) Integer pageIndex,
                                    @RequestParam(value = "pageSize", required = false) Integer pageSize,
                                    @RequestParam(value = "isAll") boolean isAll) {
        {
            ExcelUtil<SimulatedVo> util = new ExcelUtil<SimulatedVo>(SimulatedVo.class);
            this.dealHiddenColumn(type,util);
            if (!isAll) {
                // List<MedicalFeedback> medicalFeedbacks = medicalFeedbackService.selectMedicalFeedbackListBeforeDate(dateString);
                PageHelper.startPage(pageIndex, pageSize);
                List<SimulatedVo> simulatedVos = medicalFeedbackService.getAllOverPlan(dateString, unusualFlag,poolOfIncomeChange, type);
                PageInfo<SimulatedVo> pageInfo = new PageInfo<>(simulatedVos);
                List<SimulatedVo> list = pageInfo.getList();
                return util.exportExcel(list, "模拟结算分析数据");
            } else {
                // List<MedicalFeedback> medicalFeedbacks = medicalFeedbackService.selectMedicalFeedbackListBeforeDate(dateString);
                List<SimulatedVo> simulatedVos = medicalFeedbackService.getAllOverPlan(dateString, unusualFlag,poolOfIncomeChange, type);
                return util.exportExcel(simulatedVos, "模拟结算分析数据");
            }
        }
    }

    private void dealHiddenColumn(String type, ExcelUtil<SimulatedVo> util) {
        if ("dept".equals(type)) {
            util.hideColumn("groupCode", "groupName", "doctorName");
        }
        if ("doctor".equals(type)) {
            util.hideColumn("groupCode", "groupName", "departmentName");
        }
        if ("dip".equals(type)) {
            util.hideColumn("departmentName", "doctorName");
        }
    }
}

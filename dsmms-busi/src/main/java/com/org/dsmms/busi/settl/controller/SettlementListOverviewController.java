package com.org.dsmms.busi.settl.controller;

import com.org.dsmms.busi.dip.service.IHomePageDipLotInfoService;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotInfoService;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.service.IVerifBatchService;
import com.org.dsmms.busi.settl.service.IMedicalFeedbackService;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.system.service.ISysDeptService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.ObjectUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author 不知名小卒
 * @create 2023-01-05 12:19
 * @Describe
 */
@Api(value = "结算清单总览接口", tags = {"结算清单总览接口"})
@RestController
@RequestMapping("/SettlementListOverview")
public class SettlementListOverviewController {
    @Autowired
    private IMedicalFeedbackService medicalFeedbackService;
    @Autowired
    private IHomePageDipLotInfoService homePageDipLotInfoService;
    @Autowired
    private IHomePageDrgLotInfoService homePageDrgLotInfoService;
    @Autowired
    private IVerifBatchService verifBatchService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    private ISysDeptService sysDeptService;

    @ApiOperation("结算清单总览接口")
    @GetMapping("/getSettlementOverview")
    public R<SettleMentListOverVo> getSettlementListOverview(@RequestParam(value = "deptId", required = false) Long deptId,
                                                             @ApiParam("参保地Id") @RequestParam(value = "areaId", required = false) String areaId,
                                                             @ApiParam("参保地") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
                                                             @ApiParam("时间格式yyyy-MM或yyyy") @RequestParam(value = "date", required = false) String date) {

        SettleMentListOverVo settleMentListOverVo = new SettleMentListOverVo();
        SysDept sysDept = null;
        if (deptId != null) {
            sysDept = sysDeptService.selectDeptById(deptId);
            if (ObjectUtils.isEmpty(sysDept)) {
                return R.fail("部门编号错误");
            }
        }

        medicalFeedbackService.selectAllOverView(sysDept, settleMentListOverVo,unusualFlag, date);
        return R.ok(settleMentListOverVo);
    }

    @ApiOperation("查询所有的时间")
    @GetMapping("/queryAllDate")
    public R<DateVo> queryAllDate(@RequestParam(value = "type", required = false) String type,
                                  @RequestParam(value = "medicalType", required = false, defaultValue = "1000") String medicalType,
                                  @RequestParam(value = "dateType", required = false, defaultValue = "billDate") String dateType) {

        DateVo dateVo = medicalFeedbackService.selectAllDate(type, medicalType, dateType);
        return R.ok(dateVo);
    }
}

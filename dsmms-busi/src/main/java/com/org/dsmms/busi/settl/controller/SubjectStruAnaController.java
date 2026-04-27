package com.org.dsmms.busi.settl.controller;

import com.org.dsmms.busi.dip.service.IDipCompreDiseaseInfoService;
import com.org.dsmms.busi.dip.service.IDipDiseaseInfoService;
import com.org.dsmms.busi.drg.service.IDrgAdrgDiagService;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.settl.vo.operationAnalysis.DiseaseStructureDisVo;
import com.org.dsmms.busi.settl.vo.operationAnalysis.EntrySettlementDisVo;
import com.org.dsmms.common.core.domain.R;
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
 * @create 2023-11-02 10:11
 * @Describe 学科结构分析模块控制器
 */
@Api(value = "学科结构分析模块控制器", tags = {"学科结构分析模块控制器"})
@RestController
@RequestMapping("/SubjectStruAna")
public class SubjectStruAnaController {
    @Autowired
    private IDipDiseaseInfoService dipDiseaseInfoService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;

    //获取一级目录接口
    @ApiOperation("获取一级目录接口")
    @GetMapping("/queryFirstLevelDirectory")
    public R<List<String>> queryFirstLevelDirectory(@ApiParam("DIP/DRG") @RequestParam("settleType") String settleType) {
        List<String> firstCodes = dipDiseaseInfoService.selectFirstLevelDirectory(settleType);
        return R.ok(firstCodes);
    }

    //获取二级目录接口
    @ApiOperation("获取二级目录接口")
    @GetMapping("/querySecondLevelDirectory")
    public R<List<String>> querySecondLevelDirectory(
            @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType,
            @RequestParam("firstLevelCode") String firstLevelCode) {
        List<String> secondCodes = dipDiseaseInfoService.selectSecondLevelDirectory(settleType, firstLevelCode);
        return R.ok(secondCodes);
    }

    //获取三级目录接口
    @ApiOperation("获取三级目录接口")
    @GetMapping("/queryThirdLevelDirectory")
    public R<List<String>> queryThirdLevelDirectory(@ApiParam("DIP/DRG") @RequestParam("settleType") String settleType,
                                                 @RequestParam("secondLevelCode") String secondLevelCode) {
        List<String> thirdCodes = dipDiseaseInfoService.selectThirdLevelDirectory(settleType, secondLevelCode);
        return R.ok(thirdCodes);
    }

    //获取三级目录接口
    @ApiOperation("获取病种（组）结构分布")
    @GetMapping("/queryDiseaseStructureDistribution")
    public R<List<DiseaseStructureDisVo>> queryDiseaseStructureDistribution(
                                                                         @ApiParam("local/remote") @RequestParam(value = "unusualFlag", required = false) String unusualFlag,
                                                                         @RequestParam(value = "firstLevelCode", required = false) String firstLevelCode,
                                                                         @RequestParam(value = "secondLevelCode", required = false) String secondLevelCode,
                                                                         @RequestParam(value = "thirdLevelCode", required = false) String thirdLevelCode,
                                                                         @RequestParam(value = "date", required = false) String date,
                                                                         @RequestParam(value = "dateName", required = false) @ApiParam("billDate,dischargeDate") String dateName,
                                                                         @RequestParam(value = "dateType", required = false) @ApiParam("day,month,year,quarter") String dateType,
                                                                         @ApiParam("DIP/DRG") @RequestParam("settleType") String settleType) {
        List<DiseaseStructureDisVo> diseaseStructureDisVos = dipDiseaseInfoService.selectDiseaseStructureDistribution(unusualFlag, date, dateType, dateName, settleType,firstLevelCode,secondLevelCode,thirdLevelCode);

        return R.ok(diseaseStructureDisVos);
    }
}

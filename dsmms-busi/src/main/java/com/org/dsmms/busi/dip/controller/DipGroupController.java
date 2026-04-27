package com.org.dsmms.busi.dip.controller;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.dip.domain.DipDiseaseInfo;
import com.org.dsmms.busi.dip.domain.DipSourceData;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.service.*;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.vo.exc.HomepageListDetailBasicsVoExc;
import com.org.dsmms.busi.homepage.vo.exc.SettlementListDetailVoExc;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.common.core.domain.AjaxResult;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.common.utils.StringUtils;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiParam;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author 不知名小卒
 * @create 2022-11-22 16:59
 * @Describe
 */
@Api(value = "dip入组接口", tags = {"dip入组接口"})
@RestController
@RequestMapping("/dipGroup")
public class DipGroupController {
    @Autowired
    private IDipSourceDataService dipSourceDataService;
    @Lazy
    @Autowired
    private IDipDiseaseInfoService dipDiseaseInfoService;
    @Lazy
    @Autowired
    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    private IDipCompreDiseaseInfoService dipCompreDiseaseInfoService;
    @Autowired
    @Lazy
    private IHomePageDipLotInfoService homePageDipLotInfoService;

    @ApiOperation("病历dip分组接口")
    @GetMapping("/intoDipGroup")
    public R<DipDiseaseInfo> IntoDipGroup(@ApiParam("病人清单编号") @RequestParam("serialNo") String serialNo) {
        //定义dip结果信息
        HomePageDipLotInfo homePageDipLotInfo = new HomePageDipLotInfo();
        //从测试数据中获取病人信息
        String patientInformationCode = dipSourceDataService.selectDipSourceDataBySerialNo(serialNo, homePageDipLotInfo);
        DipDiseaseInfo dipDiseaseInfo = dipDiseaseInfoService.selectDipDiseaseInfoByPatientInfo(patientInformationCode);
        return R.ok(dipDiseaseInfo);
    }

    @ApiOperation("通过病例信息计算DIP/DRG分组接口")
    @PutMapping("/DipDrgByMedicalHomePageVo")
    public R<String> DipDrgByMedicalHomePageVo(@RequestBody MedicalHomePageVo medicalHomePageVo) {
        dipDiseaseInfoService.judgeByDrgDip(medicalHomePageVo, BusiConstants.SYSTEM_SETTLE);
        return R.ok("分组成功");
    }

    @ApiOperation("通过病例信息计算DIP/DRG分组接口")
    @PutMapping("/DipDrgByAdmissionAndMedicalHome")
    public R<String> DipDrgByAdmissionAndMedicalHome(@RequestParam("medicalHomePageId") String medicalHomePageId,
                                                     @RequestParam("admissionNo") String admissionNo,
                                                     @ApiParam("类型,值为1000（清单）2000（病案首页）")
                                                     @RequestParam(value = "type", required = false, defaultValue = "1000") String type) {
        MedicalHomePageVo medicalHomePageVo = new MedicalHomePageVo();
        medicalHomePageVo = medicalHomePageService.selectDipDrgPrepare(medicalHomePageId, admissionNo);
        if (type.equals(BusiConstants.SYSTEM_HOMEPAGE)) {
            Map<String, List> map = homePageDipLotInfoService.dealDiagAndOperToYB(medicalHomePageVo.getHomePageDiagExtdVos(), medicalHomePageVo.getListOperations());
            medicalHomePageVo.setHomePageDiagExtdVos(map.get("diag"));
            medicalHomePageVo.setListOperations(map.get("oper"));
        }
        dipDiseaseInfoService.judgeByDrgDip(medicalHomePageVo, Integer.parseInt(type));
        return R.ok("分组成功");
    }

    @ApiOperation("通过serialNo查询结果")
    @GetMapping("/queryBySerialNo")
    public R<HomePageDipLotInfo> queryBySerialNo(@RequestParam("serialNo") String serialNo) {
        HomePageDipLotInfo homePageDipLotInfo = new HomePageDipLotInfo();
        homePageDipLotInfo.setSerialNo(serialNo);
        homePageDipLotInfo = homePageDipLotInfoService.selectHomePageDipLotInfoList(homePageDipLotInfo).get(0);
        return R.ok(homePageDipLotInfo);
    }

    @ApiOperation("通过页面信息实时计算分组结果(结算清单用)")
    @PostMapping("/JudgeBySettlementListDetailVoExc")
    public R<HomePageDipLotInfo> queryBySerialNo(@RequestBody SettlementListDetailVoExc settlementListDetailVoExc) {
        HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.tranSettleMentToMedicalHomePage(settlementListDetailVoExc);
        return R.ok(homePageDipLotInfo);
    }

    @ApiOperation("通过页面信息实时计算分组结果(病案首页用)")
    @PostMapping("/JudgeByHomepageListDetailBasicsVoExc")
    public R<HomePageDipLotInfo> queryBySerialNo(@RequestBody HomepageListDetailBasicsVoExc HomepageListDetailBasicsVoExc) {
        HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.tranHomepageListDetailBasics(HomepageListDetailBasicsVoExc);
        return R.ok(homePageDipLotInfo);
    }

    @ApiOperation("通过定时任务执行dip/drg分组")
    @PostMapping("/judgeGroupByQuartz")
    public R<String> judgeGroupQuartz(@RequestParam("medicalType") String medicalType) {
        String msg = medicalHomePageService.addGroupQuartz(medicalType);
        return R.ok(msg);
    }


}

package com.org.dsmms.busi.homepage.controller;

import com.org.dsmms.busi.homepage.service.IHomepageDiagnosisExtendService;
import com.org.dsmms.busi.homepage.service.IListOperationDetailService;
import com.org.dsmms.busi.homepage.service.IListOperationService;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.vo.HomepageListDetailBasicsVo;
import com.org.dsmms.busi.homepage.vo.HomepageListDetailCalculateVo;
import com.org.dsmms.busi.homepage.vo.exc.HomepageListDetailBasicsVoExc;
import com.org.dsmms.busi.homepage.vo.exc.HomepageListDetailCalculateVoExc;
import com.org.dsmms.busi.homepage.vo.exc.MedicalHomePageVoExc;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @author 不知名小卒
 * @create 2022-11-17 15:20
 * @Describe
 */
@Api(value = "病例明细接口", tags = {"病例明细接口"})
@RestController
@RequestMapping("/homepage/detail")
public class homepagedetailController {
    @Autowired
    IMedicalHomePageService medicalHomePageService;
    @Autowired
    IListOperationService listOperationService;
    @Autowired
    IListOperationDetailService listOperationDetailService;
    @Autowired
    IHomepageDiagnosisExtendService homepageDiagnosisExtendService;

    @ApiOperation("查询病例明细接口")
    @GetMapping("/query")
    public R<MedicalHomePageVoExc> query(@RequestParam("medicalHomePageId") String medicalHomePageId, @RequestParam("admissionNo") String admissionNo) {
        MedicalHomePageVo medicalHomePageVo = medicalHomePageService.queryByHomePageIdANDAdmissionNo(medicalHomePageId, admissionNo);
        MedicalHomePageVoExc medicalHomePageVoExc = medicalHomePageService.exceptRemarkMedicalHomePage(medicalHomePageVo);
        return R.ok(medicalHomePageVoExc);
    }

    @ApiOperation("预分组信息修改接口")
    @PutMapping("/medicalPageVo/update")
    public R<String> medicalPageVoUpdate(@RequestBody MedicalHomePageVo medicalHomePageVo) {
        medicalHomePageService.updateMedicalPageVo(medicalHomePageVo);
        return R.ok("预分组修改信息成功");
    }

    @ApiOperation("病案首页管理病案详情基础信息查询")
    @GetMapping("/queryHomepageBasicsDetail")
    public R<HomepageListDetailBasicsVoExc> queryHomepageBasicsDetail(@RequestParam("medicalHomePageId") String medicalHomePageId, @RequestParam("admissionNo") String admissionNo) {
        HomepageListDetailBasicsVo homepageListDetailBasicsVo = medicalHomePageService.queryHomepageBasicsDetailByHomePageIdANDAdmissionNo(medicalHomePageId, admissionNo);
        HomepageListDetailBasicsVoExc homepageListDetailVoExc = medicalHomePageService.exceptRemarkBasicsHomepageDetailVo(homepageListDetailBasicsVo);
        return R.ok(homepageListDetailVoExc);
    }

    @ApiOperation("病案首页管理病案详情计算信息查询")
    @GetMapping("/queryHomepageCalculateDetail")
    public R<HomepageListDetailCalculateVoExc> queryHomepageCalculateDetail(@RequestParam("medicalHomePageId") String medicalHomePageId, @RequestParam("admissionNo") String admissionNo) {
        HomepageListDetailCalculateVo homepageListDetailCalculateVo = medicalHomePageService.queryHomepageCalculateDetailByHomePageIdANDAdmissionNo(medicalHomePageId, admissionNo);
        HomepageListDetailCalculateVoExc homepageListDetailCalculateVoExc = medicalHomePageService.exceptRemarkCalculateHomepageDetailVo(homepageListDetailCalculateVo);
        return R.ok(homepageListDetailCalculateVoExc);
    }

    @ApiOperation("病案首页管理病案修改接口")
    @PutMapping("/updateHomepageDetail")
    public R<String> updateHomepageDetail(@RequestBody HomepageListDetailBasicsVo homepageListDetailVo) {
        medicalHomePageService.updateHomepageDetail(homepageListDetailVo);
        return R.ok("病案首页修改成功");
    }
}

package com.org.dsmms.busi.settl.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.service.IMedicalFeedbackService;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.settl.vo.MedicalFeedbackVo;
import com.org.dsmms.busi.utils.DateUtils;
import com.org.dsmms.busi.utils.PageUtils;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2023-02-17 17:20
 * @Describe
 */
@Api(value = "医保反馈数据接口", tags = {"医保反馈数据接口"})
@RestController
@RequestMapping("/medicalFeedBack")
public class medicalFeedBackController {
    @Autowired
    private IMedicalFeedbackService medicalFeedbackService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;


    @ApiOperation("查询医保反馈数据接口")
    @GetMapping("/queryAll")
    public R<PageInfo<MedicalFeedbackVo>> queryAll(@RequestParam(value = "date", required = false) String date,
                                                   @RequestParam(value = "isSame", required = false) String isSame,
                                                   @RequestParam(value = "diagTypeSim", required = false) String diagTypeSim,
                                                   @RequestParam(value = "diagType", required = false) String diagType,
                                                   @RequestParam("pageIndex") Integer pageIndex,
                                                   @RequestParam("pageSize") Integer pageSize) {
        MedicalFeedback medicalFeedback = new MedicalFeedback();
        List<String> dateByRange = DateUtils.getDateByRange(date, "");

        // List<MedicalFeedback> medicalFeedbacks = medicalFeedbackService.selectMedicalFeedbackList(medicalFeedback);
        List<MedicalFeedbackVo> medicalFeedbackVos = medicalFeedbackService.selectMedicalFeedbackListVo(dateByRange.get(0), dateByRange.get(1), diagType, diagTypeSim, isSame, pageIndex, pageSize);
        PageInfo<MedicalFeedbackVo> pageInfo = PageUtils.commonDealPage(pageIndex, pageSize, medicalFeedbackVos);
        // List<MedicalFeedbackVo> medicalFeedbackVos = medicalFeedbackService.exceptRemark(medicalFeedbackVos);
        //PageInfo<MedicalFeedback> pageInfo1 = new PageInfo<MedicalFeedback>(medicalFeedbacks);
        // PageInfo<MedicalFeedbackVo> pageInfo = new PageInfo<MedicalFeedbackVo>(medicalFeedbackVos);
        // pageInfo.setTotal(pageInfo1.getTotal());
        // PageHelper.clearPage();
        return R.ok(pageInfo);
    }

    @ApiOperation("医保反馈数据导入接口")
    @PostMapping("/excel/upload")
    public R<String> uploadMedicalFeedback(@RequestParam("url") String url) {
        medicalFeedbackService.uploadMedicalFeedback(url);
        return R.ok("文件导入成功");
    }

    @ApiOperation("医保反馈数据导入接口")
    @PostMapping("/excel/uploadNew")
    public R<String> uploadMedicalFeedback2(@RequestParam("file")MultipartFile file) {
        medicalFeedbackService.uploadMedicalFeedback2(file);
        return R.ok("文件导入成功");
    }
    @ApiOperation("医保反馈数据admission查询")
    @GetMapping("/queryAllAdmission")
    public R<List<Map<String, String>>> queryAllAdmission(@RequestParam(value = "date", required = false) String date
            , @RequestParam(value = "isSame", required = false) String isSame,
                                                          @RequestParam(value = "diagTypeSim", required = false) String diagTypeSim,
                                                          @RequestParam(value = "diagType", required = false) String diagType
    ) {
        MedicalFeedback medicalFeedback = new MedicalFeedback();
        List<String> dateByRange = DateUtils.getDateByRange(date, "");
        if (date != null) {
            if (date.length() == 4)
                medicalFeedback.setBillYearStr(date);
            else {
                medicalFeedback.setBillMouthStr(date);
            }
        }
        List<Map<String, String>> result = new ArrayList<>();
        // List<Map<String, String>> result = medicalFeedbackService.selectAllAdmission(medicalFeedback,isSame,diagType,diagTypeSim, date);
        List<MedicalFeedbackVo> medicalFeedbackVos = medicalFeedbackService.selectMedicalFeedbackListVo(dateByRange.get(0), dateByRange.get(1), diagType, diagTypeSim, isSame, null, null);
        for (MedicalFeedbackVo medicalFeedback1 : medicalFeedbackVos) {
            HashMap<String, String> resultMap = new HashMap<>();
            resultMap.put("medicalHomePageId", medicalFeedback1.getMedicalHomepageId());
            resultMap.put("admissionNo", medicalFeedback1.getAdmissionNo());
            result.add(resultMap);
        }
        return R.ok(result);
    }

}

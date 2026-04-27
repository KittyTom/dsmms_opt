package com.org.dsmms.busi.dip.controller;

import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.dip.service.IDipCompreDiseaseInfoService;
import com.org.dsmms.busi.dip.service.IDipDiseaseInfoService;
import com.org.dsmms.busi.dip.service.IDipSourceDataService;
import com.org.dsmms.busi.dip.service.IHomePageDipLotInfoService;
import com.org.dsmms.busi.dip.vo.invoke.InvokeGroupResult;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.common.core.domain.R;
import com.org.dsmms.framework.web.exception.GroupException;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 不知名小卒
 * @create 2023-09-18 18:04
 * @Describe
 */
@Api(value = "分组接口", tags = {"外部调用分组接口"})
@RestController
@RequestMapping("/invokeGroup")
public class invokeDipGroupController {
    @Autowired
    private IDipSourceDataService dipSourceDataService;
    @Lazy
    @Autowired
    private IDipDiseaseInfoService dipDiseaseInfoService;
    @Lazy
    @Autowired
    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    @Lazy
    private IHomePageDipLotInfoService homePageDipLotInfoService;
    @Autowired
    private IInterLogService interLogService;

    @ApiOperation("分组器对外接口")
    @PostMapping("/getGroup")
    public R<InvokeGroupResult> getGroup(@RequestBody OriginGroupData originGroupData) throws GroupException {
        InvokeGroupResult invokeGroupResult = new InvokeGroupResult();
        try {
            invokeGroupResult = dipDiseaseInfoService.getGroup(originGroupData);
        } catch (Exception e) {
            e.printStackTrace();
            interLogService.dealInterLog(originGroupData, e.getMessage(), 3000);
            throw new GroupException(e.getMessage());
        }

        return R.ok(invokeGroupResult);
    }
}

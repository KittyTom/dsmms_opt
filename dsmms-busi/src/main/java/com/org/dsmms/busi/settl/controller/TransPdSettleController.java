package com.org.dsmms.busi.settl.controller;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.settl.vo.invoke.InvokeBasicInformation;
import com.org.dsmms.busi.settl.vo.invoke.InvokeDiagOperFeeInformation;
import com.org.dsmms.busi.settl.vo.invoke.InvokeOtherInformation;
import com.org.dsmms.common.core.domain.R;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2023-09-25 14:45
 * @Describe
 */
@Api(value = "转化pdSql导入清单数据", tags = {"转化pdSql导入清单数据"})
@RestController
@RequestMapping("/transPd/settle")
public class TransPdSettleController {
    @Autowired
    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    private IInterLogService interLogService;

    @ApiOperation("导入清单基础数据")
    @PostMapping("/transSettleMedical")
    public R<Map<String, String>> transSettleMedical(@RequestBody InvokeBasicInformation invokeBasicInformation) {
        Map<String, String> resultMap = new HashMap<>();
        try {
            String hisFlag = invokeBasicInformation.getHisFlag();
            if (BusiConstants.HIS_FLAG_2000.equalsIgnoreCase(hisFlag)) {
                resultMap = medicalHomePageService.dealSettleMedicalForTrans(invokeBasicInformation);
            } else {
                resultMap = medicalHomePageService.insertSettleMedical(invokeBasicInformation);
            }
        } catch (Exception e) {
            interLogService.dealSettleInterLog(invokeBasicInformation.getMedicalHomePage().getAdmissionNo(), e.getMessage(), 1200);
            e.printStackTrace();
        }
        return R.ok(resultMap);
    }

    @ApiOperation("导入清单手术费用诊断数据")
    @PostMapping("/transSettleDiagOperFee")
    public R<String> transSettleDiagOperFee(@RequestBody InvokeDiagOperFeeInformation invokeDiagOperFeeInformation) {
        try {
            String hisFlag = invokeDiagOperFeeInformation.getHisFlag();
            if (BusiConstants.HIS_FLAG_2000.equalsIgnoreCase(hisFlag)) {
                medicalHomePageService.dealSettleDiagOperFeeForTrans(invokeDiagOperFeeInformation);
            } else {
                medicalHomePageService.insertSettleDiagOperFee(invokeDiagOperFeeInformation);
            }
        } catch (Exception e) {
            interLogService.dealSettleInterLog(invokeDiagOperFeeInformation.getAdmissionNo(), e.getMessage(), 2200);
            e.printStackTrace();
        }
        return R.ok("pd清单诊断手术费用数据转换成功");

    }

    @ApiOperation("导入清单其他数据")
    @PostMapping("/transSettleOther")
    public R<String> transSettleOther(@RequestBody InvokeOtherInformation invokeOtherInformation) {
        try {
            String hisFlag = invokeOtherInformation.getHisFlag();
            if (BusiConstants.HIS_FLAG_2000.equalsIgnoreCase(hisFlag)) {
                medicalHomePageService.dealSettleOtherForTrans(invokeOtherInformation);
            } else {
                medicalHomePageService.insertSettleOther(invokeOtherInformation);
            }
        } catch (Exception e) {
            interLogService.dealSettleInterLog(invokeOtherInformation.getAdmissionNo(), e.getMessage(), 3200);
            e.printStackTrace();
        }
        return R.ok("pd清单其他数据转换成功");
    }
}

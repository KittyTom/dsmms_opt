package com.org.dsmms.busi.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.org.dsmms.busi.common.domain.InterLog;
import com.org.dsmms.busi.common.domain.InterLogData;
import com.org.dsmms.busi.common.service.IInterLogDataService;
import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.settl.vo.invoke.InvokeBasicInformation;
import com.org.dsmms.busi.settl.vo.invoke.InvokeDiagOperFeeInformation;
import com.org.dsmms.busi.settl.vo.invoke.InvokeOtherInformation;
import com.org.dsmms.busi.utils.HttpRequestHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @author 不知名小卒
 * @create 2023-09-21 11:07
 * @Describe
 */
@Component
public class TranSettleInterceptor implements HandlerInterceptor {
    @Autowired
    private IInterLogService interLogService;
    @Autowired
    private IInterLogDataService iInterLogDataService;

    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        JSONObject jsonObject = JSONObject.parseObject(HttpRequestHelper.getBodyString(request));
        this.dealInterLog(jsonObject, request);
        return true;
    }


    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, @Nullable ModelAndView modelAndView) throws Exception {

    }

    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object
            handler, @Nullable Exception ex) throws Exception {

    }

    private void dealInterLog(JSONObject requestJson, HttpServletRequest request) throws IOException {
        InterLog interLog = new InterLog();
        String requestURI = request.getRequestURI();
        String remoteAddr = request.getRemoteAddr();
        String[] split = requestURI.split("/");
        String address = split[split.length - 1];
        String admissionNo = "";
        if ("transSettleMedical".equals(address)) {
            InvokeBasicInformation invokeBasicInformation = JSONObject.toJavaObject(requestJson, InvokeBasicInformation.class);
            admissionNo = invokeBasicInformation.getMedicalHomePage().getAdmissionNo();
            interLog.setStatusCd(1000);
        } else if ("transSettleDiagOperFee".equals(address)) {
            InvokeDiagOperFeeInformation invokeDiagOperFeeInformation = JSONObject.toJavaObject(requestJson, InvokeDiagOperFeeInformation.class);
            admissionNo = invokeDiagOperFeeInformation.getAdmissionNo();
            interLog.setStatusCd(2000);
        } else if ("transSettleOther".equals(address)) {
            InvokeOtherInformation invokeOtherInformation = JSONObject.toJavaObject(requestJson, InvokeOtherInformation.class);
            admissionNo = invokeOtherInformation.getAdmissionNo();
            interLog.setStatusCd(3000);
        }
        interLog.setExtGroupNbr(admissionNo);
        interLog.setInterUrl(requestURI);
        interLog.setInterIp(remoteAddr);
        String contentType = request.getContentType();
        if ("application/json".equals(contentType)) {
            interLog.setParamType("1000");
        } else if ("application/xml".equals(contentType)) {
            interLog.setParamType("2000");
        }
        String paramContent = requestJson.toJSONString();
        interLogService.deleteInterLogStatus(admissionNo, Integer.valueOf(String.valueOf(interLog.getStatusCd()).charAt(0)));
        interLogService.insertInterLog(interLog);
        //todo 三条数据入参的保存
        InterLogData interLogData = new InterLogData();
        interLogData.setInterLogId(interLog.getInterLogId());
        interLogData.setParamContent(paramContent);
        iInterLogDataService.insertInterLogData(interLogData);
    }
}

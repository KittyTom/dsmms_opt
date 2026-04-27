package com.org.dsmms.busi.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.org.dsmms.busi.common.domain.InterLog;
import com.org.dsmms.busi.common.domain.InterLogData;
import com.org.dsmms.busi.common.service.IInterLogDataService;
import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.drg.domain.Data;
import com.org.dsmms.busi.utils.HttpRequestHelper;
import com.org.dsmms.common.json.JSONUtil;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.apache.catalina.connector.CoyoteOutputStream;
import org.apache.catalina.connector.OutputBuffer;
import org.apache.commons.io.IOUtils;
import org.apache.tomcat.util.buf.ByteChunk;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2023-09-21 11:07
 * @Describe
 */
@Component
public class MyInterceptor implements HandlerInterceptor {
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
        OriginGroupData originGroupData = JSONObject.toJavaObject(requestJson, OriginGroupData.class);
        String extGroupNbr = originGroupData.getExtGroupNbr();
        if (extGroupNbr != null) {
            interLog.setExtGroupNbr(String.valueOf(extGroupNbr));
        }
        interLog.setOrgCode(originGroupData.getOrgCode());
        interLog.setOrgName(originGroupData.getOrgName());
        interLog.setSysSource(originGroupData.getSysSource());
        interLog.setOrderSource(originGroupData.getOrderSource());
        interLog.setAcceptDate(DateUtils.parseDate(originGroupData.getAcceptDate()));
        String contentType = request.getContentType();
        if ("application/json".equals(contentType)) {
            interLog.setParamType("1000");
        } else if ("application/xml".equals(contentType)) {
            interLog.setParamType("2000");
        }

        String paramContent = requestJson.toJSONString();
        if (paramContent.length() < 2000) {
            interLog.setParamContent(paramContent);
        }
        interLog.setCreateDate(new Date());
        interLog.setStatusCd(1000);
        interLogService.insertInterLog(interLog);
        if (paramContent.length() > 2000) {
            InterLogData interLogData = new InterLogData();
            interLogData.setInterLogId(interLog.getInterLogId());
            interLogData.setParamContent(paramContent);
            iInterLogDataService.insertInterLogData(interLogData);
        }
    }
}

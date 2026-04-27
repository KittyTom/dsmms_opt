package com.org.dsmms.framework.shiro.web.session;

import com.org.dsmms.common.core.domain.AjaxResp;
import com.org.dsmms.common.json.JSONUtil;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.framework.shiro.util.AuthorizationUtils;
import org.apache.shiro.web.filter.authc.UserFilter;
import org.apache.shiro.web.util.WebUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


/**
 * 继承FormAuthenticationFilter，重写onAccessDenied方法
 */
public class ShiroUserFilter extends UserFilter {
    private static final Logger log = LoggerFactory.getLogger(ShiroUserFilter.class);

    @Override
    protected boolean onAccessDenied(ServletRequest request, ServletResponse response) throws Exception {
        String token = WebUtils.toHttp(request).getHeader(OnlineWebSessionManager.AUTHORIZATION);
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;
        resp.setHeader("Access-Control-Allow-Origin", req.getHeader("Origin"));
        resp.setHeader("Access-Control-Allow-Credentials", "true");
        resp.setContentType("application/json; charset=utf-8");
        resp.setCharacterEncoding("UTF-8");
        if (log.isTraceEnabled()) {
            log.trace("Attempting to access a path which requires authentication.  Forwarding to the Authentication url [{}]", this.getLoginUrl());
        }
        String responseJson;
        if (StringUtils.isEmpty(token)) {
            AjaxResp<Object> ajaxResp = AjaxResp.createError("Please login !!!");
            ajaxResp.setCode(AuthorizationUtils.LOGOUT_CODE);
            responseJson = JSONUtil.toJson(ajaxResp);
        } else {
            AjaxResp<Object> ajaxResp = AjaxResp.createError("token invalid");
            ajaxResp.setCode(AuthorizationUtils.LOGOUT_CODE);
            responseJson = JSONUtil.toJson(ajaxResp);
        }
        resp.getOutputStream().print(responseJson);
        resp.getOutputStream().flush();
        resp.getOutputStream().close();
        return true;
    }

}

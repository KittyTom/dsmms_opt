package com.org.dsmms.framework.shiro.util;

import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.framework.shiro.realm.UserRealm;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.mgt.RealmSecurityManager;
import org.apache.shiro.web.util.WebUtils;

import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户授权信息
 *
 * @author Captain
 */
public class AuthorizationUtils {
    public static final String AUTHORIZATION = "authToken";
    public static final String TOKEN = "token";
    public static final String JSESSIONID = "JSESSIONID";
    public static final String Authorization = "Authorization";
    public static final String sessionid = "sessionid";
    public static final String sessionId = "sessionId";
    public static final String SESSIONID = "SESSIONID";
    public static final int LOGOUT_CODE = 255;

    /**
     * 清理所有用户授权信息缓存
     */
    public static void clearAllCachedAuthorizationInfo() {
        getUserRealm().clearAllCachedAuthorizationInfo();
    }

    /**
     * 获取自定义Realm
     */
    public static UserRealm getUserRealm() {
        RealmSecurityManager rsm = (RealmSecurityManager) SecurityUtils.getSecurityManager();
        return (UserRealm) rsm.getRealms().iterator().next();
    }

    /**
     * 支持多种方式获取登录信息
     *
     * @param request
     * @param response
     * @return
     */
    public static String getToken(ServletRequest request, ServletResponse response) {
        String token = WebUtils.toHttp(request).getHeader(AUTHORIZATION);
        if (StringUtils.isEmpty(token)) {
            token = WebUtils.toHttp(request).getHeader(JSESSIONID);
        }
        if (StringUtils.isEmpty(token)) {
            token = WebUtils.toHttp(request).getHeader(SESSIONID);
        }
        if (StringUtils.isEmpty(token)) {
            token = WebUtils.toHttp(request).getHeader(TOKEN);
        }
        if (StringUtils.isEmpty(token)) {
            String header = WebUtils.toHttp(request).getHeader(Authorization);
            if (StringUtils.isNotEmpty(header)) {
                Map<String, String> haderMap = new HashMap<>();
                String[] split = header.split(";");
                if (split != null && split.length > 0) {
                    for (String s : split) {
                        if (StringUtils.isNotEmpty(s)) {
                            int index = s.indexOf("=");
                            if (index > -1) {
                                haderMap.put(s.substring(0, index).trim(), s.substring(index + 1, s.length()).trim());
                            } else {
                                haderMap.put(s, s);
                            }
                        }
                    }
                }
                token = haderMap.get(JSESSIONID);
                if (StringUtils.isEmpty(token)) {
                    token = haderMap.get(sessionid);
                }
                if (StringUtils.isEmpty(token)) {
                    token = haderMap.get(sessionId);
                }
                if (StringUtils.isEmpty(token)) {
                    token = haderMap.get(SESSIONID);
                }
                if (StringUtils.isEmpty(token)) {
                    token = haderMap.get(TOKEN);
                }
            }
        }
        if (StringUtils.isEmpty(token)) {
            token = getReferencedSessionId(request, response);
        }
        return token;
    }

    private static String getReferencedSessionId(ServletRequest request, ServletResponse response) {
        String id = getUriPathSegmentParamValue(request, AUTHORIZATION);
        if (StringUtils.isEmpty(id)) {
            id = getUriPathSegmentParamValue(request, JSESSIONID);
        }
        if (StringUtils.isEmpty(id)) {
            id = getUriPathSegmentParamValue(request, sessionid);
        }
        if (StringUtils.isEmpty(id)) {
            id = getUriPathSegmentParamValue(request, sessionId);
        }
        if (StringUtils.isEmpty(id)) {
            id = getUriPathSegmentParamValue(request, SESSIONID);
        }
        if (StringUtils.isEmpty(id)) {
            id = getUriPathSegmentParamValue(request, TOKEN);
        }
        if (StringUtils.isEmpty(id) && request instanceof HttpServletRequest) {
            HttpServletRequest httpServletRequest = WebUtils.toHttp(request);
            String queryString = httpServletRequest.getQueryString();
            id = getSessionIdFromReq(AUTHORIZATION, queryString, request);
            if (StringUtils.isEmpty(id)) {
                id = getSessionIdFromReq(JSESSIONID, queryString, request);
            }
            if (StringUtils.isEmpty(id)) {
                id = getSessionIdFromReq(SESSIONID, queryString, request);
            }
            if (StringUtils.isEmpty(id)) {
                id = getSessionIdFromReq(sessionId, queryString, request);
            }
            if (StringUtils.isEmpty(id)) {
                id = getSessionIdFromReq(TOKEN, queryString, request);
            }
        }
        return id;
    }

    private static String getSessionIdFromReq(String name, String queryString, ServletRequest request) {
        String id = null;
        if (queryString != null && queryString.contains(name)) {
            id = request.getParameter(name);
        }
        String lowerCase = name.toLowerCase();
        if (StringUtils.isEmpty(id) && StringUtils.isNotEmpty(queryString) && queryString.contains(lowerCase)) {
            id = request.getParameter(lowerCase);
        }
        return id;
    }

    private static String getUriPathSegmentParamValue(ServletRequest servletRequest, String paramName) {
        if (!(servletRequest instanceof HttpServletRequest)) {
            return null;
        } else {
            HttpServletRequest request = (HttpServletRequest) servletRequest;
            String uri = request.getRequestURI();
            if (uri == null) {
                return null;
            } else {
                int queryStartIndex = uri.indexOf(63);
                if (queryStartIndex >= 0) {
                    uri = uri.substring(0, queryStartIndex);
                }
                int index = uri.indexOf(59);
                if (index < 0) {
                    return null;
                } else {
                    String TOKEN = paramName + "=";
                    uri = uri.substring(index + 1);
                    index = uri.lastIndexOf(TOKEN);
                    if (index < 0) {
                        return null;
                    } else {
                        uri = uri.substring(index + TOKEN.length());
                        index = uri.indexOf(59);
                        if (index >= 0) {
                            uri = uri.substring(0, index);
                        }
                        return uri;
                    }
                }
            }
        }
    }
}

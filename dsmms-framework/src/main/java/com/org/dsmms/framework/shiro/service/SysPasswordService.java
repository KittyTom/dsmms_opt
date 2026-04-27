package com.org.dsmms.framework.shiro.service;

import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.PostConstruct;

import com.alibaba.fastjson.JSONObject;
import com.org.dsmms.framework.shiro.util.DESEncryptor;
import com.org.dsmms.system.dto.SSOInfo;
import org.apache.shiro.cache.Cache;
import org.apache.shiro.cache.CacheManager;
import org.apache.shiro.crypto.hash.Md5Hash;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import com.org.dsmms.common.constant.Constants;
import com.org.dsmms.common.constant.ShiroConstants;
import com.org.dsmms.common.core.domain.entity.SysUser;
import com.org.dsmms.common.exception.user.UserPasswordNotMatchException;
import com.org.dsmms.common.exception.user.UserPasswordRetryLimitExceedException;
import com.org.dsmms.common.utils.MessageUtils;
import com.org.dsmms.framework.manager.AsyncManager;
import com.org.dsmms.framework.manager.factory.AsyncFactory;

/**
 * 登录密码方法
 *
 * @author Captain
 */
@Component
public class SysPasswordService {
    @Autowired
    private CacheManager cacheManager;

    private Cache<String, AtomicInteger> loginRecordCache;

    @Value(value = "${user.password.maxRetryCount}")
    private String maxRetryCount;
    @Value("${sources.DXSource}")
    private String DXSource;
    @Value("${sources.key}")
    private String key;


    @PostConstruct
    public void init() {
        loginRecordCache = cacheManager.getCache(ShiroConstants.LOGINRECORDCACHE);
    }

    public void validate(SysUser user, String password) {
        String loginName = user.getLoginName();

        AtomicInteger retryCount = loginRecordCache.get(loginName);

        if (retryCount == null) {
            retryCount = new AtomicInteger(0);
            loginRecordCache.put(loginName, retryCount);
        }
        if (retryCount.incrementAndGet() > Integer.valueOf(maxRetryCount).intValue()) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(loginName, Constants.LOGIN_FAIL, MessageUtils.message("user.password.retry.limit.exceed", maxRetryCount)));
            throw new UserPasswordRetryLimitExceedException(Integer.valueOf(maxRetryCount).intValue());
        }

        if (!matches(user, password)) {
            AsyncManager.me().execute(AsyncFactory.recordLogininfor(loginName, Constants.LOGIN_FAIL, MessageUtils.message("user.password.retry.limit.count", retryCount)));
            loginRecordCache.put(loginName, retryCount);
            throw new UserPasswordNotMatchException();
        } else {
            clearLoginRecordCache(loginName);
        }
    }

    public boolean matches(SysUser user, String newPassword) {
        return user.getPassword().equals(encryptPassword(user.getLoginName(), newPassword, user.getSalt()));
    }

    public void clearLoginRecordCache(String loginName) {
        loginRecordCache.remove(loginName);
    }

    public String encryptPassword(String loginName, String password, String salt) {
        return new Md5Hash(loginName + password + salt).toHex();
    }

    public SSOInfo getSSOInfo(String source, String ssoInfoStr) {
        SSOInfo ssoInfo = new SSOInfo();
        if (DXSource.equals(source)) {
            //创建用户并存储
            try {
                ssoInfoStr = DESEncryptor.decrypt(ssoInfoStr, key);
            } catch (Exception e) {
                e.printStackTrace();
            }
            ssoInfo = JSONObject.parseObject(ssoInfoStr, SSOInfo.class);

            if (ssoInfo == null) {
                throw new RuntimeException("用户信息无效");
            }
        }
        return ssoInfo;
    }
}

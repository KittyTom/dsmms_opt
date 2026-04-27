package com.org.dsmms.busi.utils;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.common.core.domain.BaseEntity;
import com.org.dsmms.common.utils.ShiroUtils;

import java.util.Date;

/**
 * @author 不知名小卒
 * @create 2023-10-17 11:42
 * @Describe
 */
public class CommonUtils {
    public static void copyEntity(BaseEntity settleCom) {
        Date now = new Date();
        settleCom.setCreateDate(now);
        settleCom.setUpdateDate(now);
        settleCom.setStatusDate(now);
        settleCom.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        settleCom.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
    }

    //替换文件路径
    public static String getLocation() {
        String ip = ShiroUtils.getIp();
        return "http://" + ip + ":8088/profile";
    }
}

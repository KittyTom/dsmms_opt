package com.org.dsmms.busi.service;

import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;

import java.util.Map;

/**
 * 病理首页查询接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface QryMultiHomePageService {

    /**
     * 查询病案首页加结算主单信息
     *
     * @param params 查询参数
     * @return 病案首页加结算主单信息
     */
    public MedicalHomePageVo selectMedicalHomePageByMedicalHomePageId(Map<String, Object> params);
}

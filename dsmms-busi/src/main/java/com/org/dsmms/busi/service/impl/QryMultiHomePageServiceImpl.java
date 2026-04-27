package com.org.dsmms.busi.service.impl;


import com.org.dsmms.busi.homepage.mapper.ListFeeMapper;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.busi.service.QryMultiHomePageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * 收费明细Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service
public class QryMultiHomePageServiceImpl implements QryMultiHomePageService {
    @Autowired
    private ListFeeMapper listFeeMapper;

    public MedicalHomePageVo selectMedicalHomePageByMedicalHomePageId(Map<String, Object> params) {
        /**
         * 开始检测参数是否合法
         * 1、综合查询 主页信息
         * 2、查询结果 补充费用信息
         * 3、查询结果 补充手术信息
         * 4、查询结果 补充手术详细信息
         * 5、查询结果 补充诊断扩展信息
         * 6、返回结果
         */
        return null;
    }
}

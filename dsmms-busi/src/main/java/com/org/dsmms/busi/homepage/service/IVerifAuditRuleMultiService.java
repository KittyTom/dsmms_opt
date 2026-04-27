package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.VerifAuditBatch;
import com.org.dsmms.busi.homepage.domain.VerifAuditBatchDetail;
import com.org.dsmms.busi.homepage.domain.VerifBatch;

import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2023-06-12 10:08
 * @Describe
 */
public interface IVerifAuditRuleMultiService {
    /**
     * 单独事务的保存校验批次信息
     *
     * @param verifAuditBatch
     * @return
     */
    public VerifAuditBatch saveVerifAuditBatchAlong(VerifAuditBatch verifAuditBatch);

    /**
     * 单独事务的保存校验批次信息
     *
     * @param verifAuditBatchDetail
     * @return
     */
    public VerifAuditBatchDetail saveVerifAuditBatchDetailAlong(VerifAuditBatchDetail verifAuditBatchDetail);


    /**
     * 跑审核部分的审核结果
     *
     * @param homePageId
     * @return
     */
    public Map<String, Object> saveVerifAuditBatch(Long homePageId);

    /**
     * Map类型入参的校验规则，支持首页和清单
     *
     * @param paramMap 业务数据
     * @param type     首页和清单类型数据
     * @return
     */
    public VerifAuditBatch saveVerifAuditDataForMap(Map<String, Object> paramMap, Integer type);

    /**
     * @description: 转化病例为审核数据Map
     * @Param : homePageId
     * @Param : type 1000清单 2000首页
     * @Date: 2023/6/12 16:18
     * @Return: Map<String, Object>
     */
    public Map<String, Object> saveTranPojoToVerifAuditMap(Long homePageId, Integer type);

    /**
     * @description:
     * @Param : homePageId
     * @Param : type 1000清单 2000首页
     * @Date: 2023/9/8 15:26
     * @Return: Map<String, Object>
     */
    public Map<String, Object> saveVerifAuditBatchAndDumpOld(Long homePageId, Integer type);

}

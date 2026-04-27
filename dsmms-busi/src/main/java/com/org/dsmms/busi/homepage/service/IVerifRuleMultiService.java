package com.org.dsmms.busi.homepage.service;

import com.org.dsmms.busi.homepage.domain.*;

import java.util.Map;

/**
 * 数据校验规则信息Service接口
 *
 * @author Captain
 * @date 2022-11-17
 */
public interface IVerifRuleMultiService {
    /**
     * 单独事务的保存校验批次信息
     *
     * @param verifBatch
     * @return
     */
    public VerifBatch saveVerifBatchAlong(VerifBatch verifBatch);

    /**
     * 单独事务的保存校验批次详细信息
     *
     * @param detail
     * @return
     */
    public VerifBatchDetail saveVerifBatchDetailAlong(VerifBatchDetail detail);

    /**
     * Map类型入参的校验规则，支持首页和清单
     *
     * @param paramMap 业务数据
     * @param type     首页和清单类型数据
     * @return
     */
    public VerifBatch saveVerifDataForMap(Map<String, Object> paramMap, String type);

    /**
     * Map类型入参的校验规则，支持首页和清单，区分内容在map内部
     *
     * @param paramMap
     * @return
     */
    public VerifBatch saveVerifDataForMap(Map<String, Object> paramMap);

    /**
     * 将病历首页信息转化为质控入参Map
     *
     * @param homePageId
     */
    public Map<String, Object> saveTranPojoToVerifMap(Long homePageId);


    /**
     * 将病历首页信息转化为质控入参Map（病案首页用）
     *
     * @param homePageId
     */
    public Map<String, Object> saveTranPojoToVerifMapHomepageUse(Long homePageId);

    /**
     * 跑质控清单的质控结果
     *
     * @param homePageId
     * @return
     */
    public Map<String, Object> saveVerifBatch(Long homePageId);

    /**
     * 跑质控清单的质控结果 同时删除旧数据
     *
     * @param homePageId
     * @param type
     * @return
     */
    public Map<String, Object> saveVerifBatchAndDumpOld(Long homePageId,Integer type);

    /**
     * 跑质控首页的质控结果 同时删除旧数据
     *
     * @param homePageId
     * @return
     */
    public Map<String, Object> saveVerifBatchAndDumpOldHomepageUse(Long homePageId);

    /**
     * 根据校验结果计算分数
     *
     * @param verifBatchId
     * @return
     */
    public VerifBatch collectScore(Long verifBatchId);


    /**
     * 将病历首页信息转化为质控编码入参Map
     *
     * @return
     */
    public Map<String, Object> saveTranPojoToVerifCodeMap(Long homePageId);

    /**
     * 跑质控编码清单结果
     *
     * @param paramMap
     * @param type
     * @return
     */
    public VerifCodeBatch saveVerifCodeForMap(Map<String, Object> paramMap,Integer type);

    /**
     * 单独跑每条编码规则
     *
     * @param codeBatch
     * @param ruleDict
     * @param paramMap
     * @return
     */
    public VerifCodeBatchDetail saveVerifCodeBatchDetail(VerifCodeBatch codeBatch, VerifCodeRuleDict ruleDict, Map<String, Object> paramMap);

    /**
     * 跑质控编码清单结果综合服务-对外提供接口
     *
     * @param homePageId
     * @param type
     * @return
     */
    public VerifCodeBatch saveVerifCodeBatchMulti(Long homePageId, Integer type);

    /**
     * 跑质控编码清单结果综合服务-对外提供接口-清理旧数据
     *
     * @param homePageId
     * @return
     */
    public VerifCodeBatch saveVerifCodeBatchMultiAndDumpOld(Long homePageId, Integer type);

    /**
     * 生成质控结果后统一计算当前病例存在哪些质控问题
     *
     * @param homePageId
     * @param type
     * @return
     */
    public String saveVerifType(Long homePageId,Integer type);


}

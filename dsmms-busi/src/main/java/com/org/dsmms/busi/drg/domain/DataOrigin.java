package com.org.dsmms.busi.drg.domain;

import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.service.IOperationDictService;
import com.org.dsmms.busi.drg.service.*;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author 不知名小卒
 * @create 2022-12-15 11:33
 * @Describe
 */
@Data
public class DataOrigin {
    public enum sex {男, 女}
    /**
     * MDC XSSFRow数据集合
     */
    private Map<String, List<String[]>> MDC_map = new ConcurrentHashMap<>();

    /**
     * drg规则先期分组数据集合
     */
    private Map<String, List<String[]>> DRG_GZ_xq_map = new ConcurrentHashMap<>();

    /**
     * CC 诊断编码集合
     */
    private Map<String, Boolean> CC_map = new ConcurrentHashMap<>();
    /**
     * MCC 诊断编码集合
     */
    private Map<String, Boolean> MCC_map = new ConcurrentHashMap<>();
    /**
     * 标准手术编码集合
     */
    private Map<String, Boolean> BZSS_map = new ConcurrentHashMap<>();
    /**
     * adrg手术分组
     */
    private Map<String, List<String[]>> ADRG_SS_map = new ConcurrentHashMap<>();
    /**
     * drg规则其他分组
     */
    private Map<String, List<String[]>> DRG_GZ_map = new ConcurrentHashMap<>();
    /**
     * ADRG诊断分组
     */
    private Map<String, List<String[]>> ADRG_ZD_map = new ConcurrentHashMap<>();
    /**
     * 排除诊断数据集合
     */
    private Map<String, String> PCZZ_map = new ConcurrentHashMap<>();

}

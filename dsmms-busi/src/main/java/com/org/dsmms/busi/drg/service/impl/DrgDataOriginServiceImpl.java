package com.org.dsmms.busi.drg.service.impl;

import com.org.dsmms.busi.common.service.IOperationDictService;
import com.org.dsmms.busi.drg.domain.DataOrigin;
import com.org.dsmms.busi.drg.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

/**
 * @author 不知名小卒
 * @create 2022-12-28 13:12
 * @Describe
 */
@Service
public class DrgDataOriginServiceImpl implements IDrgDataOriginService {
    //MDC诊断
    @Autowired
    private IDrgMdcDiagService drgMdcDiagService;
    //ADRG诊断
    @Autowired
    private IDrgAdrgDiagService drgAdrgDiagService;
    //ADRG手术
    @Autowired
    private IDrgAdrgOperService drgAdrgOperService;
    //DRG分组规则
    @Autowired
    private IDrgGroupRuleService drgGroupRuleService;
    //MCC
    @Autowired
    private IDrgMccService drgMccService;
    //
    @Autowired
    private IDrgCcService drgCcService;
    //排除诊断表
    @Autowired
    private IDrgExcludeService drgExcludeService;
    //标准手术集
    @Autowired
    private IOperationDictService operationDictService;

    @Override
    @Async("taskExecutor")
    public void getMdcDiagMap(DataOrigin dataOrigin) {
        System.out.println("mdc开始");
        Map<String, List<String[]>> mdcDiagMap = drgMdcDiagService.getMdcDiagMap();
        dataOrigin.setMDC_map(mdcDiagMap);
        System.out.println("mdc结束");
    }

    @Override
    @Async("taskExecutor")
    public void getAdrgZdMap(DataOrigin dataOrigin) {
        System.out.println("adrg诊断开始");
        Map<String, List<String[]>> adrgZdMap = drgAdrgDiagService.getAdrgZdMap();
        dataOrigin.setADRG_ZD_map(adrgZdMap);
        System.out.println("adrg诊断开始");
    }

    @Override
    @Async("taskExecutor")
    public void getAdrgSsMap(DataOrigin dataOrigin) {
        System.out.println("adrg手术开始");
        Map<String, List<String[]>> adrgSsMap = drgAdrgOperService.getAdrgSsMap();
        dataOrigin.setADRG_SS_map(adrgSsMap);
        System.out.println("adrg手术结束");
    }

    @Override
    @Async("taskExecutor")
    public void getBZMap(DataOrigin dataOrigin) {
        System.out.println("标准手术集开始");
        Map<String, Boolean> bzMap = operationDictService.getBZMap();
        dataOrigin.setBZSS_map(bzMap);
        System.out.println("标准手术集合结束");
    }

    @Override
    @Async("taskExecutor")
    public void getCMap(DataOrigin dataOrigin) {
        Map<String, Boolean> cMap = drgCcService.getCMap();
        dataOrigin.setCC_map(cMap);
    }

    @Override
    @Async("taskExecutor")
    public void getMccMap(DataOrigin dataOrigin) {
        Map<String, Boolean> mccMap = drgMccService.getMccMap();
        dataOrigin.setMCC_map(mccMap);
    }

    @Override
    @Async("taskExecutor")
    public void getOtherMap(DataOrigin dataOrigin) {
        System.out.println("其他任务开始");
        Map<String, List<String[]>> drg_gz_map = drgGroupRuleService.getDRG_GZ_map();
        Map<String, List<String[]>> drgGzXqMap = drgGroupRuleService.getDrgGzXqMap();
        Map<String, String> pczzMap = drgExcludeService.getPczzMap();
        dataOrigin.setDRG_GZ_xq_map(drgGzXqMap);
        dataOrigin.setPCZZ_map(pczzMap);
        dataOrigin.setDRG_GZ_map(drg_gz_map);
        System.out.println("其他任务结束");
    }
}

package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.FuncTypeDict;
import com.org.dsmms.busi.common.domain.FuncTypeDictVo;
import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.domain.SettleRatioDict;
import com.org.dsmms.busi.common.mapper.SettleRatioDictMapper;
import com.org.dsmms.busi.common.service.IFuncTypeDictService;
import com.org.dsmms.busi.common.service.ISettleDictService;
import com.org.dsmms.busi.common.service.ISettleRatioDictService;
import com.org.dsmms.busi.common.vo.exc.SettleRatioDictExc;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import org.apache.poi.ss.formula.functions.Now;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 结算点值费率Service业务层处理
 *
 * @author Captain
 * @date 2022-11-26
 */
@Service
public class SettleRatioDictServiceImpl implements ISettleRatioDictService {
    @Resource
    private SettleRatioDictMapper settleRatioDictMapper;
    @Autowired
    private ISettleDictService settleDictService;
    @Autowired
    private IFuncTypeDictService funcTypeDictService;
    @Value("${dsmms.profileNew}")
    private String profileNew;

    /**
     * 查询结算点值费率
     *
     * @param settleRatioDictId 结算点值费率主键
     * @return 结算点值费率
     */
    @Override

    public SettleRatioDict selectSettleRatioDictBySettleRatioDictId(Long settleRatioDictId) {
        return settleRatioDictMapper.selectSettleRatioDictBySettleRatioDictId(settleRatioDictId);
    }

    /**
     * 查询结算点值费率列表
     *
     * @param settleRatioDict 结算点值费率
     * @return 结算点值费率
     */
    @Override
    public List<SettleRatioDict> selectSettleRatioDictList(SettleRatioDict settleRatioDict) {
        settleRatioDict.setSettleRatioType("2000");
        List<SettleRatioDict> settleRatioDicts = settleRatioDictMapper.selectSettleRatioDictList(settleRatioDict);
        //添加 结算方式 和基金名称
        SettleDict settleDict = new SettleDict();
        FuncTypeDict funcTypeDict = new FuncTypeDict();
        List<SettleDict> allSettleDicts = settleDictService.selectSettleDictList(new SettleDict());
        List<FuncTypeDictVo> allFuncTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());

        for (SettleRatioDict settleRatioDict1 : settleRatioDicts) {
            settleDict = settleDictService.isExist(allSettleDicts, settleRatioDict1.getSettleCode());
            settleRatioDict1.setSettleName(settleDict.getSettleName());
            funcTypeDict = funcTypeDictService.isExist(allFuncTypeDictVos, settleRatioDict1.getFundTypeCode());
            settleRatioDict1.setFunTypeName(funcTypeDict.getFundTypeName());
        }
        return settleRatioDicts;
    }

    /**
     * 新增结算点值费率
     *
     * @param settleRatioDict 结算点值费率
     * @return 结果
     */
    @Override
    @Transactional
    public int insertSettleRatioDict(SettleRatioDict settleRatioDict) {
        List<SettleRatioDict> settleRatioDicts = this.selectSettleRatioDictList(new SettleRatioDict());
        String fundTypeCode = settleRatioDict.getFundTypeCode();
        if (StringUtils.isNotEmpty(fundTypeCode)) {
            String[] funcCodes = fundTypeCode.split(",");
            if (funcCodes.length > 0) {
                for (int i = 0; i < funcCodes.length; i++) {
                    settleRatioDict.setFundTypeCode(funcCodes[i]);
                    this.addSettleRatioDict(settleRatioDict, settleRatioDicts);
                }
            }
        }
        return 1;
    }

    private void addSettleRatioDict(SettleRatioDict settleRatioDict, List<SettleRatioDict> settleRatioDicts) {
        judgeNoSame(settleRatioDicts, settleRatioDict);
        SettleDict settleDict = new SettleDict();
        settleDict.setSettleCode(settleRatioDict.getSettleCode());
        settleDict = settleDictService.selectSettleDictList(settleDict).get(0);
        settleRatioDict.setSettleName(settleDict.getSettleName());
        settleRatioDict.setSettleDictId(settleDict.getSettleDictId());
        FuncTypeDict funcTypeDict = funcTypeDictService.selectFuncTypeDictByFuncTypeCode(settleRatioDict.getFundTypeCode());
        settleRatioDict.setFunTypeName(funcTypeDict.getFundTypeName());
        settleRatioDict.setFuncTypeDictId(funcTypeDict.getFuncTypeDictId());
        settleRatioDict.setUpdateDate(new Date());
        settleRatioDictMapper.insertSettleRatioDict(settleRatioDict);
    }

    private void deleteSameFundAndSettle(SettleRatioDict settleRatioDict) {
        SettleRatioDict settleRatioDict1 = new SettleRatioDict();
        settleRatioDict1.setFundTypeCode(settleRatioDict.getFundTypeCode());
        settleRatioDict1.setFundTypeCode(settleRatioDict.getFundTypeCode());
        settleRatioDictMapper.deleteSettleRatioBySameFundAndSettle(settleRatioDict1);
    }


    private void judgeNoSame(List<SettleRatioDict> settleRatioDicts, SettleRatioDict settleRatioDict) {
        for (SettleRatioDict settleRatioDictDb : settleRatioDicts) {
            if ("2000".equals(settleRatioDict.getSettleRatioType())) {
                Long settleRatioDictId = settleRatioDict.getSettleRatioDictId();
                Long settleRatioDictIdDb = settleRatioDictDb.getSettleRatioDictId();
                boolean zFlag = settleRatioDictIdDb.equals(settleRatioDictId);
                boolean a = settleRatioDict.getSettleCode().equals(settleRatioDictDb.getSettleCode());
                boolean b = settleRatioDict.getFundTypeCode().equals(settleRatioDictDb.getFundTypeCode());
                boolean c = settleRatioDict.getSettleRatioYear().equals(settleRatioDictDb.getSettleRatioYear());
                boolean d = settleRatioDict.getSettleRatioMonth().equals(settleRatioDictDb.getSettleRatioMonth());
                // boolean e = !settleRatioDictDb.getSettleDictId().equals(settleRatioDict.getSettleDictId());
                if ((!zFlag) && a && b && c && d && settleRatioDict.getSettleRatioType().equals(settleRatioDictDb.getSettleRatioType())) {
                    throw new RuntimeException("[" + settleRatioDict.getSettleCode() + "][" + settleRatioDict.getFunTypeName() + "]" + settleRatioDict.getSettleRatioYear() + "/" + settleRatioDict.getSettleRatioMonth() + "按月份点值费率设置重复,禁止添加");
                }
            } else if ("1000".equals(settleRatioDict.getSettleRatioType())) {
                Long settleRatioDictId = settleRatioDict.getSettleRatioDictId();
                Long settleRatioDictIdDb = settleRatioDictDb.getSettleRatioDictId();
                boolean zFlag = settleRatioDictIdDb.equals(settleRatioDictId);
                boolean a = settleRatioDict.getSettleCode().equals(settleRatioDictDb.getSettleCode());
                boolean b = settleRatioDict.getFundTypeCode().equals(settleRatioDictDb.getFundTypeCode());
                //boolean c = !settleRatioDictDb.getSettleDictId().equals(settleRatioDict.getSettleDictId());
                if ((!zFlag) && a && b && settleRatioDict.getSettleRatioType().equals(settleRatioDictDb.getSettleRatioType())) {
                    throw new RuntimeException("[" + settleRatioDict.getSettleCode() + "][" + settleRatioDict.getFunTypeName() + "]" + "预估点值费率设置重复,禁止添加");
                }
            }
        }
    }

    /**
     * 修改结算点值费率
     *
     * @param settleRatioDict 结算点值费率
     * @return 结果
     */
    @Override
    @Transactional
    public int updateSettleRatioDict(SettleRatioDict settleRatioDict) {
        List<SettleRatioDict> settleRatioDicts = this.selectSettleRatioDictList(new SettleRatioDict());
        SettleDict settleDict = new SettleDict();
        settleDict.setSettleCode(settleRatioDict.getSettleCode());
        settleDict = settleDictService.selectSettleDictList(settleDict).get(0);
        settleRatioDict.setSettleName(settleDict.getSettleName());
        settleRatioDict.setSettleDictId(settleDict.getSettleDictId());
        FuncTypeDict funcTypeDict = new FuncTypeDict();
        funcTypeDict.setFundTypeCode(settleRatioDict.getFundTypeCode());
        FuncTypeDictVo funcTypeDictVo = funcTypeDictService.selectFuncTypeDictList(funcTypeDict).get(0);
        settleRatioDict.setFunTypeName(funcTypeDictVo.getFundTypeName());
        settleRatioDict.setFuncTypeDictId(funcTypeDictVo.getFuncTypeDictId());
        judgeNoSame(settleRatioDicts, settleRatioDict);
        settleRatioDict.setUpdateDate(new Date());
        return settleRatioDictMapper.updateSettleRatioDict(settleRatioDict);
    }

    /**
     * 批量删除结算点值费率
     *
     * @param settleRatioDictIds 需要删除的结算点值费率主键
     * @return 结果
     */
    @Override
    public int deleteSettleRatioDictBySettleRatioDictIds(String settleRatioDictIds) {
        return settleRatioDictMapper.deleteSettleRatioDictBySettleRatioDictIds(Convert.toStrArray(settleRatioDictIds));
    }

    /**
     * 删除结算点值费率信息
     *
     * @param settleRatioDictId 结算点值费率主键
     * @return 结果
     */
    @Override
    public int deleteSettleRatioDictBySettleRatioDictId(Long settleRatioDictId) {
        return settleRatioDictMapper.deleteSettleRatioDictBySettleRatioDictId(settleRatioDictId);
    }

    @Override
    public int insertSettleRatioDicts(List<SettleRatioDict> settleRatioDicts) {
        return settleRatioDictMapper.insertSettleRatioDicts(settleRatioDicts);
    }

    @Override
    @Transactional
    public int readExcel(String url, String profile) {
        String urlNew = url.replace(profileNew, profile);
        List<SettleRatioDict> settleRatioDicts = new ArrayList<>();
        InputStream is = null;
        try {
            is = new FileInputStream(new File(urlNew));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        ExcelUtil<SettleRatioDict> util = new ExcelUtil<SettleRatioDict>(SettleRatioDict.class);
        try {
            settleRatioDicts = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
                FileUtils.deleteFile(urlNew);
            }
        }

        for (SettleRatioDict settleRatioDict : settleRatioDicts) {
            if (StringUtils.isEmpty(settleRatioDict.getFunTypeName())) {
                throw new RuntimeException("基金类型为空");
            }
            if (StringUtils.isEmpty(settleRatioDict.getSettleRatioYear())) {
                throw new RuntimeException("年度为空");
            }
            if (StringUtils.isEmpty(settleRatioDict.getSettleName())) {
                throw new RuntimeException("结算方式（根据当地结算方式选择）为空");
            }
            if (StringUtils.isEmpty(settleRatioDict.getSettleRatioMonth())) {
                throw new RuntimeException("月份为空");
            }
            if (StringUtils.isEmpty(String.valueOf(settleRatioDict.getSettleRatio()))) {
                throw new RuntimeException("医保反馈点值（费率）为空或者不为数字类型");
            }
        }
        List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());
        List<SettleDict> settleDicts = settleDictService.selectSettleDictList(new SettleDict());
        List<SettleRatioDict> settleRatioDictsDB = settleRatioDictMapper.selectSettleRatioDictList(new SettleRatioDict());
        for (SettleRatioDict settleRatioDict : settleRatioDicts) {
            for (FuncTypeDict funcTypeDict : funcTypeDictVos) {
                if (settleRatioDict.getFunTypeName().equals(funcTypeDict.getFundTypeName())) {
                    settleRatioDict.setFuncTypeDictId(funcTypeDict.getFuncTypeDictId());
                    settleRatioDict.setFundTypeCode(funcTypeDict.getFundTypeCode());
                    break;
                }
            }
            for (SettleDict settleDict : settleDicts) {
                if (settleDict.getSettleName().equals(settleRatioDict.getSettleName())) {
                    settleRatioDict.setSettleDictId(settleDict.getSettleDictId());
                    settleRatioDict.setSettleCode(settleDict.getSettleCode());
                    break;
                }
            }
            if (StringUtils.isEmpty(settleRatioDict.getSettleCode())) {
                throw new RuntimeException(settleRatioDict.getSettleName() + "结算方式未找到");
            }
            if (StringUtils.isEmpty(settleRatioDict.getFundTypeCode())) {
                throw new RuntimeException(settleRatioDict.getFunTypeName() + "基金未找到");
            }
            settleRatioDict.setSettleRatioType("2000");
            //判断传过来内部的有无重复
            List<SettleRatioDict> sameList = new ArrayList(settleRatioDicts);
            sameList.remove(settleRatioDict);
            judgeNoSame(sameList, settleRatioDict);
            //判断数据库内部有无重复
            judgeNoSame(settleRatioDictsDB, settleRatioDict);
            settleRatioDict.setUpdateDate(new Date());

        }
        insertSettleRatioDicts(settleRatioDicts);
        return 0;

    }

    /**
     * 查询当前点值费率配置
     * 当前点值费率 包含两种，
     * 1、预估点值 所有时间均使用该值。
     * 2、按月份点值，按照当前时间查询。
     * 3、同一个基金类型 和 结算方式 只有一种点值费率。
     *
     * @param paramMap
     * @return
     */
    @Override
    public List<SettleRatioDict> getCurrentSettleRatioDict(Map<String, Object> paramMap) {
        List<SettleRatioDict> results = new ArrayList<>();
        Date nowDate = DateUtils.getNowDate();
        Integer yyyy = DateUtils.getYYYY(nowDate);
        Integer mm = DateUtils.getMM(nowDate);
        Long settleDictId = null;
        if (paramMap.containsKey("settleDictId")) {
            settleDictId = Long.valueOf(String.valueOf(paramMap.get("settleDictId")));
        }
        Long funcTypeDictId = null;
        if (paramMap.containsKey("funcTypeDictId")) {
            funcTypeDictId = Long.valueOf(String.valueOf(paramMap.get("funcTypeDictId")));
        }
        String fundTypeCode = null;
        if (paramMap.containsKey("fundTypeCode")) {
            fundTypeCode = String.valueOf(paramMap.get("fundTypeCode"));
        }
        String settleCode = null;
        if (paramMap.containsKey("settleCode")) {
            settleCode = String.valueOf(paramMap.get("settleCode"));
        }

        // 查询按月份点值
        SettleRatioDict qryDict = new SettleRatioDict();
        qryDict.setSettleRatioYear(yyyy.toString());
        qryDict.setSettleRatioMonth(mm.toString());
        qryDict.setSettleRatioType(BusiConstants.SETTLE_RATIO_TYPE_MONTH);
        if (settleDictId != null) {
            qryDict.setSettleDictId(settleDictId);
        }
        if (funcTypeDictId != null) {
            qryDict.setFuncTypeDictId(funcTypeDictId);
        }
        if (fundTypeCode != null) {
            qryDict.setFundTypeCode(fundTypeCode);
        }
        if (settleCode != null) {
            qryDict.setSettleCode(settleCode);
        }
        List<SettleRatioDict> ratioDicts = settleRatioDictMapper.selectSettleRatioDictList(qryDict);
        if (!ListUtil.isListEmpty(ratioDicts)) {
            for (SettleRatioDict dict : ratioDicts) {
                this.expandSettleRatioDict(dict);
                results.add(dict);
            }
        }
        // 查询预估点值
        SettleRatioDict qryPredictDict = new SettleRatioDict();
        qryPredictDict.setSettleRatioType(BusiConstants.SETTLE_RATIO_TYPE_PREDICT);
        if (settleDictId != null) {
            qryPredictDict.setSettleDictId(settleDictId);
        }
        if (funcTypeDictId != null) {
            qryPredictDict.setFuncTypeDictId(funcTypeDictId);
        }
        if (fundTypeCode != null) {
            qryPredictDict.setFundTypeCode(fundTypeCode);
        }
        if (settleCode != null) {
            qryPredictDict.setSettleCode(settleCode);
        }
        List<SettleRatioDict> ratioPredictDicts = settleRatioDictMapper.selectSettleRatioDictList(qryPredictDict);
        if (!ListUtil.isListEmpty(ratioPredictDicts)) {
            for (SettleRatioDict dict : ratioPredictDicts) {
                this.expandSettleRatioDict(dict);
                results.add(dict);
            }
        }
        return results;
    }

    @Override
    public List<SettleRatioDictExc> expectRemark(List<SettleRatioDict> settleRatioDicts) {
        List<SettleRatioDictExc> settleRatioDictExcs = new ArrayList<>();
        if (settleRatioDicts.size() > 0) {
            for (SettleRatioDict settleRatioDict : settleRatioDicts) {
                SettleRatioDictExc settleRatioDictExc = new SettleRatioDictExc();
                BeanUtils.copyProperties(settleRatioDict, settleRatioDictExc);
                settleRatioDictExcs.add(settleRatioDictExc);
            }
        }
        return settleRatioDictExcs;
    }

    @Override
    public List<String> selectAllYear() {
        return settleRatioDictMapper.selectAllYear();
    }

    @Override
    public SettleRatioDict querySettleRatioByFuncType(FuncTypeDict funcTypeDict) {
        Map<String, Object> settleRatioMap = new HashMap<>();
        settleRatioMap.put("fundTypeCode", funcTypeDict.getFundTypeCode());
        settleRatioMap.put("settleCode", funcTypeDict.getSettleCode());
        List<SettleRatioDict> currentSettleRatioDict = getCurrentSettleRatioDict(settleRatioMap);
        if (currentSettleRatioDict.size() == 0) {
            throw new RuntimeException(funcTypeDict.getFundTypeName() + funcTypeDict.getSettleName() + "点值费率未找到");
        }
        return currentSettleRatioDict.get(0);
    }

    @Override
    public void readExcel2(MultipartFile file) {

        List<SettleRatioDict> settleRatioDicts = new ArrayList<>();
        InputStream is = null;
        try {
            is = file.getInputStream();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ExcelUtil<SettleRatioDict> util = new ExcelUtil<SettleRatioDict>(SettleRatioDict.class);
        try {
            settleRatioDicts = util.importExcel(is);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (is != null)
                    is.close();
            } catch (IOException e) {
                e.printStackTrace();
            } finally {
            }
        }

        for (SettleRatioDict settleRatioDict : settleRatioDicts) {
            if (StringUtils.isEmpty(settleRatioDict.getFunTypeName())) {
                throw new RuntimeException("基金类型为空");
            }
            if (StringUtils.isEmpty(settleRatioDict.getSettleRatioYear())) {
                throw new RuntimeException("年度为空");
            }
            if (StringUtils.isEmpty(settleRatioDict.getSettleName())) {
                throw new RuntimeException("结算方式（根据当地结算方式选择）为空");
            }
            if (StringUtils.isEmpty(settleRatioDict.getSettleRatioMonth())) {
                throw new RuntimeException("月份为空");
            }
            if (StringUtils.isEmpty(String.valueOf(settleRatioDict.getSettleRatio()))) {
                throw new RuntimeException("医保反馈点值（费率）为空或者不为数字类型");
            }
        }
        List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());
        List<SettleDict> settleDicts = settleDictService.selectSettleDictList(new SettleDict());
        List<SettleRatioDict> settleRatioDictsDB = settleRatioDictMapper.selectSettleRatioDictList(new SettleRatioDict());
        for (SettleRatioDict settleRatioDict : settleRatioDicts) {
            for (FuncTypeDict funcTypeDict : funcTypeDictVos) {
                if (settleRatioDict.getFunTypeName().equals(funcTypeDict.getFundTypeName())) {
                    settleRatioDict.setFuncTypeDictId(funcTypeDict.getFuncTypeDictId());
                    settleRatioDict.setFundTypeCode(funcTypeDict.getFundTypeCode());
                    break;
                }
            }
            for (SettleDict settleDict : settleDicts) {
                if (settleDict.getSettleName().equals(settleRatioDict.getSettleName())) {
                    settleRatioDict.setSettleDictId(settleDict.getSettleDictId());
                    settleRatioDict.setSettleCode(settleDict.getSettleCode());
                    break;
                }
            }
            if (StringUtils.isEmpty(settleRatioDict.getSettleCode())) {
                throw new RuntimeException(settleRatioDict.getSettleName() + "结算方式未找到");
            }
            if (StringUtils.isEmpty(settleRatioDict.getFundTypeCode())) {
                throw new RuntimeException(settleRatioDict.getFunTypeName() + "基金未找到");
            }
            settleRatioDict.setSettleRatioType("2000");
            //判断传过来内部的有无重复
            List<SettleRatioDict> sameList = new ArrayList(settleRatioDicts);
            sameList.remove(settleRatioDict);
            judgeNoSame(sameList, settleRatioDict);
            //判断数据库内部有无重复
            judgeNoSame(settleRatioDictsDB, settleRatioDict);
            settleRatioDict.setUpdateDate(new Date());

        }
        insertSettleRatioDicts(settleRatioDicts);
    }

    /**
     * 补充内容
     *
     * @param dict
     */
    private void expandSettleRatioDict(SettleRatioDict dict) {
        Long settleDictId = dict.getSettleDictId();
        SettleDict settleDict = settleDictService.selectSettleDictBySettleDictId(settleDictId);
        if (StringUtils.isNotNull(settleDict)) {
            dict.setSettleCode(settleDict.getSettleCode());
            dict.setSettleName(settleDict.getSettleName());
        }
        Long funcTypeDictId = dict.getFuncTypeDictId();
        FuncTypeDict funcTypeDict = funcTypeDictService.selectFuncTypeDictByFuncTypeDictId(funcTypeDictId);
        if (StringUtils.isNotNull(funcTypeDict)) {
            dict.setFundTypeCode(funcTypeDict.getFundTypeCode());
            dict.setFunTypeName(funcTypeDict.getFundTypeName());
        }
    }
}

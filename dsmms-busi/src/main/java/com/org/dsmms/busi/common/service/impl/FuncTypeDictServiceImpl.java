package com.org.dsmms.busi.common.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.attr.service.IAttrValueService;
import com.org.dsmms.busi.common.domain.*;
import com.org.dsmms.busi.common.mapper.FuncTypeDictMapper;
import com.org.dsmms.busi.common.service.IFuncTypeDictService;
import com.org.dsmms.busi.common.service.IFundInsuranceRelService;
import com.org.dsmms.busi.common.service.IInsuranceTypeDictService;
import com.org.dsmms.busi.common.service.ISettleDictService;
import com.org.dsmms.busi.common.vo.exc.FuncTypeDictExcVo;
import com.org.dsmms.busi.common.vo.exc.InsuranceTypeDictExc;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.PinYinUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 基金类型Service业务层处理
 *
 * @author Captain
 * @date 2022-11-20
 */
@Service
public class FuncTypeDictServiceImpl implements IFuncTypeDictService {
    @Resource
    private FuncTypeDictMapper funcTypeDictMapper;
    @Autowired
    private IFundInsuranceRelService fundInsuranceRelService;
    @Autowired
    private IInsuranceTypeDictService insuranceTypeDictService;
    @Autowired
    private ISettleDictService settleDictService;
    @Autowired
    private IAttrValueService attrValueService;

    /**
     * 查询基金类型
     *
     * @param funcTypeDictId 基金类型主键
     * @return 基金类型
     */
    @Override
    public FuncTypeDict selectFuncTypeDictByFuncTypeDictId(Long funcTypeDictId) {
        return funcTypeDictMapper.selectFuncTypeDictByFuncTypeDictId(funcTypeDictId);
    }

    /**
     * 查询基金类型列表
     *
     * @param funcTypeDict 基金类型
     * @return 基金类型
     */
    @Override
    public List<FuncTypeDictVo> selectFuncTypeDictList(FuncTypeDict funcTypeDict) {
        return funcTypeDictMapper.selectFuncTypeDictList(funcTypeDict);
    }

    /**
     * 新增基金类型
     *
     * @param funcTypeDictExcVo 基金类型
     * @return 结果
     */
    @Override
    @Transactional
    public int insertFuncTypeDict(FuncTypeDictExcVo funcTypeDictExcVo) {
        FuncTypeDict funcTypeDict = new FuncTypeDict();
        //获取结算方式
        List<SettleDict> allSettleDicts = settleDictService.selectSettleDictList(new SettleDict());
        SettleDict settleDict = settleDictService.isExist(allSettleDicts, funcTypeDictExcVo.getSettleCode());
        if (settleDict == null) {
            throw new RuntimeException(funcTypeDict.getSettleCode() + "结算方式未找到");
        }
        funcTypeDict.setSettleName(settleDict.getSettleName());
        this.judgeSameFuncType(funcTypeDict);
        BeanUtils.copyProperties(funcTypeDictExcVo, funcTypeDict);
        //添加创建时间用于排序
        funcTypeDict.setCreateDate(new Date());
        this.addLocalMedicalName(funcTypeDict);

        funcTypeDictMapper.insertFuncTypeDict(funcTypeDict);
        //获取险种
        List<InsuranceTypeDict> allInsuranceTypeDicts = insuranceTypeDictService.selectInsuranceTypeDictList(new InsuranceTypeDict());
        //添加最新的
        List<Long> insuranceTypeCodes = funcTypeDictExcVo.getInsuranceTypeCodes().stream().distinct().collect(Collectors.toList());
        List<FundInsuranceRel> fundInsuranceRels = new ArrayList<>();
        if (insuranceTypeCodes.size() > 0) {
            for (int i = 0; i < insuranceTypeCodes.size(); i++) {
                FundInsuranceRel fundInsuranceRel = new FundInsuranceRel();
                InsuranceTypeDict insuranceTypeDict = insuranceTypeDictService.isExists(allInsuranceTypeDicts, insuranceTypeCodes.get(i));
                fundInsuranceRel.setFuncTypeDictId(funcTypeDict.getFuncTypeDictId());
                if (ObjectUtils.isEmpty(insuranceTypeDict)) {
                    throw new RuntimeException(insuranceTypeCodes.get(i) + "险种/付费方式未找到");
                }
                fundInsuranceRel.setInsuranceTypeDictId(insuranceTypeDict.getInsuranceTypeDictId());
                fundInsuranceRels.add(fundInsuranceRel);
            }
            fundInsuranceRelService.insertFundInsuranceRels(fundInsuranceRels);
        }
        return 0;
    }

    /*判断基金是否重复*/
    private void judgeSameFuncType(FuncTypeDict funcTypeDict) {
        List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictMapper.selectFuncTypeDictList(new FuncTypeDict());
        if (!ListUtil.isListEmpty(funcTypeDictVos)) {
            String insuredCd = funcTypeDict.getInsuredCd();
            String insurName = StringUtils.join(funcTypeDict.getInsuredPrName(), funcTypeDict.getInsuredCityName(), funcTypeDict.getInsuredCountyName());
            String opaName = StringUtils.join(funcTypeDict.getOpaPrName(), funcTypeDict.getOpaCityName(), funcTypeDict.getOpaCountyName(), funcTypeDict.getOpaTownName());
            String settleCode = funcTypeDict.getSettleCode();
            for (FuncTypeDict func : funcTypeDictVos) {
                //基金编码
                String fundTypeCodeDb = func.getFundTypeCode();
                String fundTypeCode = funcTypeDict.getFundTypeCode();
                Boolean fundFlag = fundTypeCodeDb.equals(fundTypeCode);
                //统筹区
                String opaNameDb = StringUtils.join(func.getOpaPrName(), func.getOpaCityName(), func.getOpaCountyName(), func.getOpaTownName());
                Boolean opaFlag = this.dealSameOpaInsur(opaNameDb, opaName);
                //参保地
                String insurNameDb = StringUtils.join(func.getInsuredPrName(), func.getInsuredCityName(), func.getInsuredCountyName());
                Boolean insurFlag = this.dealSameOpaInsur(insurNameDb, insurName);
                //结算方式
                String settleCodeDb = func.getSettleCode();
                Boolean settleFlag = settleCodeDb.equals(settleCode);
                //参保地状态
                String insuredCdDb = func.getInsuredCd();
                Boolean insuredFlag = insuredCdDb.equals(insuredCd);
                Long funcTypeDictId = funcTypeDict.getFuncTypeDictId();
                Long funcTypeDictIdDb = func.getFuncTypeDictId();
                Boolean funcTypeFlag = funcTypeDictIdDb.equals(funcTypeDictId);
                if (insuredFlag && opaFlag && insurFlag && settleFlag && funcTypeFlag && funcTypeFlag) {
                    throw new RuntimeException("[" + funcTypeDict.getInsuredCdName() + "]" + "[" + opaName + "]" + "[" + insurName + "]" + "[" + funcTypeDict.getSettleName() + "]" + "重复，请勿重复配置");
                }
            }
        }
        //添加编码
        this.addPlanningArea(funcTypeDict);
    }

    /*添加统筹区、参保地编码*/
    private void addPlanningArea(FuncTypeDict funcTypeDict) {
        String insuredCountyName = funcTypeDict.getInsuredCountyName();
        if (StringUtils.isNotEmpty(insuredCountyName)) {
            String insuredCountyCode = attrValueService.selectInsurAndOprCode(insuredCountyName);
            if (StringUtils.isNotEmpty(insuredCountyCode)) {
                funcTypeDict.setInsuredCountyCode(insuredCountyCode);
            }
        }
        String opaCountyName = funcTypeDict.getOpaCountyName();
        if (StringUtils.isNotEmpty(opaCountyName)) {
            String oprCode = attrValueService.selectInsurAndOprCode(opaCountyName);
            if (StringUtils.isNotEmpty(oprCode)) {
                funcTypeDict.setOpaCountyCode(oprCode);
            }
        }
    }

    /*判断是否相同*/
    private Boolean dealSameOpaInsur(String opaNameDb, String opaName) {
        Boolean opaFlag = true;
        if (StringUtils.isNotEmpty(opaNameDb)) {
            if (StringUtils.isNotEmpty(opaName)) {
                opaFlag = opaNameDb.equals(opaName);
            } else {
                opaFlag = false;
            }
        }
        return opaFlag;
    }

    /*添加本地医保和异地医保*/
    private void addLocalMedicalName(FuncTypeDict funcTypeDict) {
        if ("local".equals(funcTypeDict.getInsuredCd())) {
            funcTypeDict.setInsuredCdName("本地参保地");

        } else if ("remote".equals(funcTypeDict.getInsuredCd())) {
            funcTypeDict.setInsuredCdName("异地参保地");
        } else if ("empty".equals(funcTypeDict.getInsuredCd())) {
            funcTypeDict.setInsuredCdName("无");
        }
    }

    /**
     * 修改基金类型
     *
     * @param funcTypeDictExcVo 基金类型
     * @return 结果
     */
    @Override
    @Transactional
    public int updateFuncTypeDict(FuncTypeDictExcVo funcTypeDictExcVo) {
        FuncTypeDict funcTypeDict = new FuncTypeDict();
        BeanUtils.copyProperties(funcTypeDictExcVo, funcTypeDict);
        this.addLocalMedicalName(funcTypeDict);
        this.judgeSameFuncType(funcTypeDict);
        funcTypeDictMapper.updateFuncTypeDict(funcTypeDict);
        //删除原有的
        fundInsuranceRelService.deleteFundInsuranceRelByFuncTypeDIctId(funcTypeDictExcVo.getFuncTypeDictId());
        //获取险种
        List<InsuranceTypeDict> allInsuranceTypeDicts = insuranceTypeDictService.selectInsuranceTypeDictList(new InsuranceTypeDict());
        //添加最新的
        List<Long> insuranceTypeCodes = funcTypeDictExcVo.getInsuranceTypeCodes().stream().distinct().collect(Collectors.toList());
        List<FundInsuranceRel> fundInsuranceRels = new ArrayList<>();
        if (insuranceTypeCodes.size() > 0) {
            for (int i = 0; i < insuranceTypeCodes.size(); i++) {
                FundInsuranceRel fundInsuranceRel = new FundInsuranceRel();
                InsuranceTypeDict insuranceTypeDict = insuranceTypeDictService.isExists(allInsuranceTypeDicts, insuranceTypeCodes.get(i));
                fundInsuranceRel.setFuncTypeDictId(funcTypeDictExcVo.getFuncTypeDictId());
                fundInsuranceRel.setInsuranceTypeDictId(insuranceTypeDict.getInsuranceTypeDictId());
                fundInsuranceRels.add(fundInsuranceRel);
            }
            fundInsuranceRelService.insertFundInsuranceRels(fundInsuranceRels);
        }
        return 0;
    }

    /**
     * 批量删除基金类型
     *
     * @param funcTypeDictIds 需要删除的基金类型主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteFuncTypeDictByFuncTypeDictIds(String funcTypeDictIds) {
        String[] funcTypeDictIds1 = Convert.toStrArray(funcTypeDictIds);
        //通过funcTypeDictIds删除
        fundInsuranceRelService.deleteFundInsuranceRelByFuncTypeDIctIds(funcTypeDictIds1);
        funcTypeDictMapper.deleteFuncTypeDictByFuncTypeDictIds(Convert.toStrArray(funcTypeDictIds));
        return 0;
    }

    /**
     * 删除基金类型信息
     *
     * @param funcTypeDictId 基金类型主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteFuncTypeDictByFuncTypeDictId(Long funcTypeDictId) {
        //通过funcTypeDictId删除
        fundInsuranceRelService.deleteFundInsuranceRelByFuncTypeDIctId(funcTypeDictId);
        funcTypeDictMapper.deleteFuncTypeDictByFuncTypeDictId(funcTypeDictId);
        //todo  删除对应点值费率
        return 0;
    }

    @Override
    public FuncTypeDict getFundTypeCode(String fundTypeName) {
        String firstSpell = PinYinUtil.getFirstSpell(fundTypeName).toUpperCase();
        FuncTypeDict result = new FuncTypeDict();
        FuncTypeDict qryFunc = new FuncTypeDict();
        qryFunc.setFundTypeCode(firstSpell);
        qryFunc.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<FuncTypeDictVo> funcTypeDicts = funcTypeDictMapper.selectFuncTypeDictList(qryFunc);
        if (ListUtil.isListEmpty(funcTypeDicts)) {
            result.setFundTypeCode(firstSpell);
            result.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            result.setFundTypeName(fundTypeName);
            return result;
        } else {
            Integer index = funcTypeDicts.size() + 1;
            firstSpell = firstSpell + index;
            qryFunc.setFundTypeCode(firstSpell);
            funcTypeDicts = funcTypeDictMapper.selectFuncTypeDictList(qryFunc);
            if (ListUtil.isListEmpty(funcTypeDicts)) {
                result.setFundTypeCode(firstSpell);
                result.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                result.setFundTypeName(fundTypeName);
                return result;
            } else {
                index = index + 1;
                firstSpell = PinYinUtil.getFirstSpell(fundTypeName).toUpperCase() + index;
                result.setFundTypeCode(firstSpell);
                result.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                result.setFundTypeName(fundTypeName);
                return result;
            }
        }
    }

    @Override
    public List<FuncTypeDictExcVo> exceptRemark(List<FuncTypeDictVo> funcTypeDictVos) {
        List<FuncTypeDictExcVo> funcTypeDictExcVos = new ArrayList<>();
        if (funcTypeDictVos.size() > 0) {
            for (FuncTypeDictVo funcTypeDictVo : funcTypeDictVos) {
                FuncTypeDictExcVo funcTypeDictExcVo = new FuncTypeDictExcVo();
                List<InsuranceTypeDictExc> insuranceTypeDictExcs = new ArrayList<>();
                if (funcTypeDictVo.getInsuranceTypeDicts() != null && funcTypeDictVo.getInsuranceTypeDicts().size() > 0) {
                    for (InsuranceTypeDict insuranceTypeDict : funcTypeDictVo.getInsuranceTypeDicts()) {
                        InsuranceTypeDictExc insuranceTypeDictExc = new InsuranceTypeDictExc();
                        BeanUtils.copyProperties(insuranceTypeDict, insuranceTypeDictExc);
                        insuranceTypeDictExcs.add(insuranceTypeDictExc);
                        funcTypeDictExcVo.setInsuranceTypeDicts(insuranceTypeDictExcs);
                    }
                }
                BeanUtils.copyProperties(funcTypeDictVo, funcTypeDictExcVo);
                funcTypeDictExcVos.add(funcTypeDictExcVo);
            }
        }
        return funcTypeDictExcVos;
    }

    @Override
    public void updateFuncTypeStatus(Long funcTypeId, Integer status) {
        FuncTypeDict funcTypeDict = new FuncTypeDict();
        funcTypeDict.setFuncTypeDictId(funcTypeId);
        funcTypeDict.setFundTypeStatus(status);
        // funcTypeDict.setFundTypeStatus(status);
        funcTypeDictMapper.updateFuncTypeDictStatus(funcTypeDict);
    }

    @Override
    public FuncTypeDict isExist(List<FuncTypeDictVo> allFuncTypeDictVos, String fundTypeCode) {

        for (FuncTypeDictVo funcTypeDictVo : allFuncTypeDictVos) {
            if (fundTypeCode.equals(funcTypeDictVo.getFundTypeCode())) {
                return funcTypeDictVo;
            }
        }
        return null;
    }

    @Override
    public List<Map<String, String>> tranSettleRatioNeed(List<FuncTypeDictVo> funcTypeDictVos) {
        ArrayList<Map<String, String>> result = new ArrayList<>();
        for (FuncTypeDict funcTypeDict : funcTypeDictVos) {
            Map<String, String> map = new HashMap();
            map.put("fundTypeCode", funcTypeDict.getFundTypeCode());
            map.put("fundTypeName", funcTypeDict.getFundTypeName());
            result.add(map);
        }
        return result;
    }

    @Override
    public FuncTypeDict selectFuncTypeDictByFuncTypeCode(String fundTypeCode) {
        return funcTypeDictMapper.selectFuncTypeDictByFuncTypeCode(fundTypeCode);
    }

    @Override
    public FuncTypeDictVo selectFuncTypeDictById(Long funcTypeDictId) {
        FuncTypeDictVo funcTypeDictVo = funcTypeDictMapper.selectFuncTypeDictById(funcTypeDictId);
        return funcTypeDictVo;
    }

    @Override
    public List<FuncTypeDictVo> selectFuncTypeDictListVos(List<FuncTypeDictVo> funcTypeDictVos1) {
        return funcTypeDictVos1;
    }
}

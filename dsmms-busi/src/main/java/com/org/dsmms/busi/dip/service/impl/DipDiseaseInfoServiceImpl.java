package com.org.dsmms.busi.dip.service.impl;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

import com.alibaba.druid.sql.visitor.functions.Char;
import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.*;
import com.org.dsmms.busi.common.service.*;
import com.org.dsmms.busi.dip.domain.DipDisease;
import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.service.IDipCompreDiseaseInfoService;
import com.org.dsmms.busi.dip.service.IHomePageDipLotHisService;
import com.org.dsmms.busi.dip.service.IHomePageDipLotInfoService;
import com.org.dsmms.busi.dip.vo.invoke.*;
import com.org.dsmms.busi.drg.controller.DrgController;
import com.org.dsmms.busi.drg.domain.Data;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotHis;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.drg.mapper.DrgAdrgMapper;
import com.org.dsmms.busi.drg.service.IDrgAdrgDiagService;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotHisService;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotInfoService;
import com.org.dsmms.busi.homepage.domain.ListFee;
import com.org.dsmms.busi.homepage.domain.ListFees;
import com.org.dsmms.busi.homepage.domain.MdedrecordsBabyInfo;
import com.org.dsmms.busi.homepage.mapper.MedicalHomePageMapper;
import com.org.dsmms.busi.homepage.service.IListFeeService;
import com.org.dsmms.busi.homepage.service.IListFeesService;
import com.org.dsmms.busi.homepage.service.IMdedrecordsBabyInfoService;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.po.EntrySettlementDisPo;
import com.org.dsmms.busi.settl.po.GroupEntryDisPo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.busi.settl.vo.operationAnalysis.DiseaseStructureDisVo;
import com.org.dsmms.busi.settl.vo.operationAnalysis.EntrySettlementDisVo;
import com.org.dsmms.busi.utils.NumberUtils;
import com.org.dsmms.common.json.JSONUtil;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.apache.commons.jexl3.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.dip.mapper.DipDiseaseInfoMapper;
import com.org.dsmms.busi.dip.domain.DipDiseaseInfo;
import com.org.dsmms.busi.dip.service.IDipDiseaseInfoService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineManager;
import javax.script.ScriptException;

/**
 * DIP病种配置信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-11
 */
@Service
public class DipDiseaseInfoServiceImpl implements IDipDiseaseInfoService {
    @Autowired
    private IInterLogService interLogService;
    @Resource
    private DipDiseaseInfoMapper dipDiseaseInfoMapper;
    @Autowired
    private DrgAdrgMapper drgAdrgMapper;
    @Autowired
    private IDipDiseaseInfoService dipDiseaseInfoService;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    private MedicalHomePageMapper medicalHomePageMapper;
    @Autowired
    private IDipCompreDiseaseInfoService dipCompreDiseaseInfoService;
    @Autowired
    private IHomePageDipLotInfoService homePageDipLotInfoService;
    @Autowired
    private IHomePageDrgLotInfoService homePageDrgLotInfoService;
    @Autowired
    private IInsuranceTypeDictService insuranceTypeDictService;
    @Autowired
    private IMdedrecordsBabyInfoService mdedrecordsBabyInfoService;
    @Autowired
    private ILocalDiseaseDictService localDiseaseDictService;
    @Autowired
    private ISettleRatioDictService settleRatioDictService;
    @Autowired
    private ISettleDictService settleDictService;
    @Autowired
    private IFuncTypeDictService funcTypeDictService;
    @Autowired
    private IGrouperCalcInfoService grouperCalcInfoService;
    @Autowired
    private IGrouperDictService grouperDictService;
    @Autowired
    private IGrouperCalcRelsService grouperCalcRelsService;
    @Autowired
    private IListFeeService listFeeService;
    @Autowired
    private IRegionDiseaseRelService regionDiseaseRelService;
    @Autowired
    private DrgController drgController;
    @Autowired
    private IHomePageDipLotHisService homePageDipLotHisService;
    @Autowired
    private IHomePageDrgLotHisService homePageDrgLotHisService;
    @Autowired
    private IGroupActualDiseaseService groupActualDiseaseService;
    @Autowired
    private IListFeesService listFeesService;
    //实际病历中间数据集合
    List<String> patientPossibility = new ArrayList<>();
    //实际病历最终数据集合
    List<DipDisease> patientAllPossibilities = new ArrayList<>();
    //DIP最终数据集合已定义
    List<DipDisease> dipDiseaseList = null;
    //定义中间集合
    List<List<String>> dipSplitList = null;

    /**
     * 查询DIP病种配置信息
     *
     * @param dipDiseaseInfoId DIP病种配置信息主键
     * @return DIP病种配置信息
     */
    @Override
    public DipDiseaseInfo selectDipDiseaseInfoByDipDiseaseInfoId(Long dipDiseaseInfoId) {
        return dipDiseaseInfoMapper.selectDipDiseaseInfoByDipDiseaseInfoId(dipDiseaseInfoId);
    }

    /**
     * 查询DIP病种配置信息列表
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return DIP病种配置信息
     */
    @Override
    public List<DipDiseaseInfo> selectDipDiseaseInfoList(DipDiseaseInfo dipDiseaseInfo) {
        return dipDiseaseInfoMapper.selectDipDiseaseInfoList(dipDiseaseInfo);
    }

    /**
     * 新增DIP病种配置信息
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return 结果
     */
    @Override
    public int insertDipDiseaseInfo(DipDiseaseInfo dipDiseaseInfo) {
        return dipDiseaseInfoMapper.insertDipDiseaseInfo(dipDiseaseInfo);
    }

    /**
     * 修改DIP病种配置信息
     *
     * @param dipDiseaseInfo DIP病种配置信息
     * @return 结果
     */
    @Override
    public int updateDipDiseaseInfo(DipDiseaseInfo dipDiseaseInfo) {
        return dipDiseaseInfoMapper.updateDipDiseaseInfo(dipDiseaseInfo);
    }

    /**
     * 批量删除DIP病种配置信息
     *
     * @param dipDiseaseInfoIds 需要删除的DIP病种配置信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseInfoByDipDiseaseInfoIds(String dipDiseaseInfoIds) {
        return dipDiseaseInfoMapper.deleteDipDiseaseInfoByDipDiseaseInfoIds(Convert.toStrArray(dipDiseaseInfoIds));
    }

    /**
     * 删除DIP病种配置信息信息
     *
     * @param dipDiseaseInfoId DIP病种配置信息主键
     * @return 结果
     */
    @Override
    public int deleteDipDiseaseInfoByDipDiseaseInfoId(Long dipDiseaseInfoId) {
        return dipDiseaseInfoMapper.deleteDipDiseaseInfoByDipDiseaseInfoId(dipDiseaseInfoId);
    }

    @Override
    public DipDiseaseInfo judgeByPatientCode(String patientInformationCode) {
        //源数据集合
        List<String> patientInfoCodes = Arrays.asList(patientInformationCode.split("[+]"));
        //初始化数据集
        patientPossibility = new ArrayList<>();
        patientAllPossibilities = new ArrayList<>();
        if (patientInfoCodes.size() > 1) {
            DipDisease dipDisease = new DipDisease();
            //计算集合的子集
            dfs(1, patientInfoCodes);
            for (int i = 0; i < patientAllPossibilities.size(); i++) {
                //添加诊断编码
                patientAllPossibilities.get(i).setDipDiseaseCode(patientInfoCodes.get(0));
                //如果手术编码不为空，取出排列组合中的空值
                if (patientAllPossibilities.get(i).getOperations().size() == 0) {
                    patientAllPossibilities.remove(i);
                }
            }
        } else {
            //如果为手术编码为空，直接添加空
            List<String> emptyList = new ArrayList<>();
            emptyList.add("");
            patientAllPossibilities.add(new DipDisease(patientInfoCodes.get(0), emptyList));
        }

        //通过诊断编码获取DIP病种库数据
        List<DipDiseaseInfo> dipDiseaseInfos = dipDiseaseInfoMapper.selectDipDiseaseInfoByDiagCode(patientInfoCodes.get(0));
        //dip最终数据集合
        dipDiseaseList = new ArrayList<>();
        //计算DIP最终数据集合
        for (DipDiseaseInfo dipDiseaseInfo : dipDiseaseInfos) {
            //dip中间集合
            dipSplitList = new ArrayList<List<String>>();
            String operCode = dipDiseaseInfo.getOperCode();
            //通过+,/分割
            if (operCode.contains("+")) {
                List<String> operations = Arrays.asList(operCode.split("[+]"));
                if (operCode.contains("/")) {
                    //包含+号和/号
                    int length = 1;
                    for (String s : operations) {
                        List<String> strings = Arrays.asList(s.split("[/]"));
                        dipSplitList.add(strings);
                        length = length * strings.size();
                    }
                    //递归插入数据
//                    allPossible(1, 0, length, 0);
                    //计算最终集合
                    allPossible2(dipSplitList, String.valueOf(dipDiseaseInfo.getDipDiseaseInfoId()));
                } else {
                    //只包含+号
                    dipDiseaseList.add(new DipDisease(String.valueOf(dipDiseaseInfo.getDipDiseaseInfoId()), operations));
                }
            } else if (operCode.contains("/")) {
                //只包含/号
                List<String> strings = Arrays.asList(operCode.split("[/]"));
                for (String s : strings) {
                    List<String> s1 = new ArrayList<>();
                    s1.add(s);
                    dipDiseaseList.add(new DipDisease(String.valueOf(dipDiseaseInfo.getDipDiseaseInfoId()), s1));
                }
            } else {
                //什么都不包含
                List<String> s1 = new ArrayList<>();
                s1.add(operCode);
                dipDiseaseList.add(new DipDisease(String.valueOf(dipDiseaseInfo.getDipDiseaseInfoId()), s1));
            }
        }
//已知病人数据集合为patientAllPossibilities，包含诊断编码和对应的所有可能手术操作信息
//已知dip病种看集合为dipDiseaseList，包含dip病种编号和对应的所有手术入组别
        //对应数据结果集合定义
        List<DipDisease> dipResult = new ArrayList<>();
        for (DipDisease dip : dipDiseaseList) {
            List<String> operations = dip.getOperations();
            for (DipDisease patient : patientAllPossibilities) {
                //针对空集合进行处理
                if (StringUtils.isEmpty(patient.getOperations().get(0)) && StringUtils.isEmpty(operations.get(0))) {
                    dipResult.add(dip);
                }
                //去除空集合匹配成功
                else if (!patient.getOperations().get(0).equals("")) {
                    if (patient.getOperations().containsAll(operations)) {
                        dipResult.add(dip);
                    }
                } else {
                    //不做处理
                }
            }
        }
        //如果为空，核心病种匹配失败，返回空
        if (dipResult.size() == 0) {
            return null;
        } else if (dipResult.size() == 1) {
            //匹配到一个值
            return dipDiseaseInfoMapper.selectDipDiseaseInfoByDipDiseaseInfoId(Long.parseLong(dipResult.get(0).getDipDiseaseCode()));
        } else {
            //匹配到多个值
            int maxSize = 0;
            List<String> ids = new ArrayList<>();
            for (DipDisease d : dipResult) {
                //计算他们的最大值
                if (d.getOperations().size() > maxSize)
                    maxSize = d.getOperations().size();
            }
            //记录达到最长的数据值
            for (DipDisease d : dipResult) {
                if (d.getOperations().size() == maxSize) {
                    ids.add(d.getDipDiseaseCode());
                }
            }
            //通过ids找到对应的DipDiseaseInfo
            List<DipDiseaseInfo> dipDiseaseInfoByIds = ids.stream().map((id) -> {
                return dipDiseaseInfoMapper.selectDipDiseaseInfoByDipDiseaseInfoId(Long.parseLong(id));
            }).collect(Collectors.toList());
            //通过校正分值进行比较,(如果匹配手术操作最长的就一个，循环一次退出即可)
            DipDiseaseInfo dipDiseaseInfo = new DipDiseaseInfo();
            double maxScore = 0;
            for (DipDiseaseInfo d : dipDiseaseInfoByIds) {
                if (d.getCorrected_score() > maxScore) {
                    maxScore = d.getCorrected_score();
                    dipDiseaseInfo = d;
                }
            }
            return dipDiseaseInfo;
        }
    }

    //通过清单详情计算分组结果
    @Transactional
    @Override
    public void judgeByDrgDip(MedicalHomePageVo medicalHomePageVo, Integer type) {
        //删除系统中原有的计算结果
        this.deleteDRGAndDipResult(medicalHomePageVo);
        //获取医保类型
        InsuranceTypeDict insuranceTypeDict = insuranceTypeDictService.selectInsuranceTypeByName(medicalHomePageVo.getPatientInfo().getInsuranceType());
        //获取到主诊断编码/名称、其他诊断编码集合,主手术编码/名称、其他手术编码集合
        Map<String, Object> diagAndOpers = this.selectDiagAndOper(medicalHomePageVo);
        //通过险种名称获取对应基金类型()
        //FuncTypeDict funcTypeDict = insuranceTypeDictService.selectInsuranceTypeName(insuranceTypeDict.getInsuranceTypeName());
        //todo 23日优化基金的查询
        FuncTypeDict funcTypeDict = insuranceTypeDictService.selectFuncByInsurAndUns(insuranceTypeDict, medicalHomePageVo);
        //定义两个结果
        HomePageDipLotInfo homePageDipLotInfo = new HomePageDipLotInfo();
        HomePageDrgLotInfo homePageDrgLotInfo = new HomePageDrgLotInfo();
        //添加DIP/DRG基本信息
        // this.addDIPDRGMsg(homePageDipLotInfo, homePageDrgLotInfo, medicalHomePageVo, diagAndOpers, funcTypeDict, insuranceTypeDict, null);

        if (funcTypeDict.getSettleCode().equals(BusiConstants.SETTLE_CODE_DIPS)) {
            //调用dip分组器进行计算
            //截取主诊编码诊断亚目
            String mainDiagCodeSub = (String.valueOf(diagAndOpers.get("mainDiagCode")).contains(".") ? String.valueOf(diagAndOpers.get("mainDiagCode")).substring(0, 5) : String.valueOf(diagAndOpers.get("mainDiagCode")).substring(0, 4));
            //合并关键信息
            String patientInformationCode = mainDiagCodeSub;
            for (ListOperationVoExc1 listOperationVoExc1 : medicalHomePageVo.getListOperations()) {
                patientInformationCode = patientInformationCode + "+" + listOperationVoExc1.getOperationCode();
            }
            //进行核心病种的判断
            DipDiseaseInfo dipDiseaseInfo = this.judgeByPatientCode(patientInformationCode);
            if (dipDiseaseInfo != null) {//如果核心病种存在
//                BeanUtils.copyProperties(dipDiseaseInfo, homePageDipLotInfo);
//                //剔除diagTypeName影响
//                homePageDipLotInfo.setDiagTypeName(null);
                homePageDipLotInfo.setDipDiseCode(dipDiseaseInfo.getDipDiseCode());
                homePageDipLotInfo.setDipDiseName(dipDiseaseInfo.getDipDiseName());

                homePageDipLotInfo.setLevelRw(new BigDecimal(dipDiseaseInfo.getCorrected_score()));
                //设置核心病种
                homePageDipLotInfo.setBasicFlag(0);
            } else {
                //综合病种存在进入综合
                dipDiseaseInfo = dipCompreDiseaseInfoService.judegeByPatientCode(patientInformationCode);
                if (dipDiseaseInfo != null) {
                    // BeanUtils.copyProperties(dipDiseaseInfo, homePageDipLotInfo);
                    // homePageDipLotInfo.setDiagTypeName(null);
                    homePageDipLotInfo.setDipDiseCode(dipDiseaseInfo.getDipDiseCode());
                    homePageDipLotInfo.setDipDiseName(dipDiseaseInfo.getDipDiseName());
                    homePageDipLotInfo.setLevelRw(new BigDecimal(dipDiseaseInfo.getCorrected_score()));
                    homePageDipLotInfo.setBasicFlag(1);
                } else {
                    homePageDipLotInfo.setDipDiseCode(BusiConstants.SETTLE_TYPE_GROUP_EMPTY);
                    homePageDipLotInfo.setDipDiseName(BusiConstants.SETTLE_TYPE_GROUP_EMPTY_NAME);
                }
            }
        } else {
            //使用DRG分组器
            PatientInfo patientInfo = medicalHomePageVo.getPatientInfo();
            Long medicalHomePageId = medicalHomePageVo.getMedicalHomePageId();
            // 添加新生儿体重信息
            MdedrecordsBabyInfo mdedrecordsBabyInfo = new MdedrecordsBabyInfo();
            mdedrecordsBabyInfo.setMedicalHomePageId(medicalHomePageId);
            mdedrecordsBabyInfo = mdedrecordsBabyInfoService.selectMdedrecordsBabyInfoList(mdedrecordsBabyInfo).get(0);
            //处理新生儿体重信息
            Long nwbAdmWt = mdedrecordsBabyInfo.getNwbAdmWt();
            Integer nwbAdmWtInt = 0;
            if (nwbAdmWt != null) {
                nwbAdmWtInt = nwbAdmWt.intValue();
            }
            String gender = patientInfo.getGender();
            int sex = 1;
            if (gender.equals("女")) {
                sex = 2;
            } else if (gender.equals("未知")) {
                throw new RuntimeException("未知性别，不可使用DRG分组器");
            }
            //ageDays默认为0
            String ageDays = patientInfo.getAgeDays();
            if (ageDays == null) {
                ageDays = "0";
            }
            String age = patientInfo.getAge();
            if (age == null) {
                age = "0";
            }
            //todo 写死了歧义开启
            //新版调用
            Data data = drgController.intoDrgGroup(String.valueOf(diagAndOpers.get("mainDiagCode")), (List<String>) (diagAndOpers.get("otherDiagCodes")), String.valueOf(diagAndOpers.get("mainOperationCode")), (List<String>) (diagAndOpers.get("otherOperationCodes")), sex, nwbAdmWtInt, Integer.parseInt(age), Integer.parseInt(ageDays), BusiConstants.GROUP_DRG_QY_SWITCH);
            //老版本调用
            // Data data = drgController.intoDrgGroupOld(String.valueOf(diagAndOpers.get("mainDiagCode")), (List<String>) (diagAndOpers.get("otherDiagCodes")), String.valueOf(diagAndOpers.get("mainOperationCode")), (List<String>) (diagAndOpers.get("otherOperationCodes")), sex, nwbAdmWtInt, Integer.parseInt(age), Integer.parseInt(ageDays), true);
            //替换成临汾版本
            String regionCode = regionDiseaseRelService.selectregionCodeBySysCode(data.drg_group);
            homePageDrgLotInfo.setDrgDiseCode(String.valueOf(regionCode));
        }

        //通过基金类型中的结算方式code获取到对应的分组类型配置
        List<GrouperCalcInfo> grouperCalcInfos = grouperCalcInfoService.selectGroupBySettleCode(funcTypeDict.getSettleCode());
        //根据基金类型和结算方式获取点值费率
        SettleRatioDict settleRatioDict = settleRatioDictService.querySettleRatioByFuncType(funcTypeDict);
        //获取到费用,使用新费用模型
        ListFees totalAmount = listFeesService.getTotalAmount(medicalHomePageVo.getAdmissionNo());

        // ListFee totalAmount = listFeeService.selectListFeeByItemId(medicalHomePageVo.getAdmissionNo(), "FJ01");
        this.addDIPDRGMsg(homePageDipLotInfo, homePageDrgLotInfo, medicalHomePageVo, diagAndOpers, funcTypeDict, insuranceTypeDict, null);
        //todo 判断分类类型
        if (StringUtils.isNotEmpty(homePageDipLotInfo.getDipDiseCode())) {
            //获取到住院总费用
            homePageDipLotInfo.setTotalAmount(totalAmount.getCosts());
            //DIP分值法
            LocalDiseaseDict localDiseaseDict = localDiseaseDictService.selectLocalDiseaseDictByDataType(homePageDipLotInfo.getDipDiseCode(), funcTypeDict.getSettleName(), "100");
            if (localDiseaseDict != null) {
                //添加localDisease对应信息
                this.addDIPDRGMsg(homePageDipLotInfo, null, null, null, null, null, localDiseaseDict);
                //dip分值法计算类型信息
                //判断分组
                if (homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                    homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                } else {
                    //获取到支付标准
                    BigDecimal payLevel = homePageDipLotInfo.getPayLevel();
                    //判断超长住院
                    if (medicalHomePageVo.getHospitalTime() != null) {
                        if (medicalHomePageVo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                            homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                            homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                        }
                    }
                    //Boolean lowFlag = isDIPDRGCountLow(totalAmount.getCosts(), payLevel, grouperCalcInfos);
                    BigDecimal hospitalTime = null;
                    BigDecimal avgDay = null;
                    if (medicalHomePageVo.getHospitalTime() != null) {
                        hospitalTime = new BigDecimal(medicalHomePageVo.getHospitalTime());
                    }
                    if (localDiseaseDict.getHospDayAv() != null) {
                        avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                    }
                    Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getCalcWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                    if (lowFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                    }
                    Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, homePageDipLotInfo.getBottomRateLevel(), homePageDipLotInfo.getTopRateLevel(), grouperCalcInfos);
                    if (normalFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                    }
                    //DIP分值法判断高倍率信息
                    //Boolean highFlag = isDIPHigh(payLevel, totalAmount.getCosts(), grouperCalcInfos);
                    Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getCalcWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                    if (highFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                    }
                    //判断按实际项目支付
                    Boolean actualFlag = isActualFlag(homePageDipLotInfo.getSettCode(), homePageDipLotInfo.getDipDiseCode());
                    if (actualFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                    }
                    //空组判断
                    if (StringUtils.isEmpty(homePageDipLotInfo.getDiagType())) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                    }
                }
                if (!homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    //获取结算信息
                    SettleDict settleDict = settleDictService.selectSettleDictBySettleCodeAndSettleType(homePageDipLotInfo.getSettCode(), homePageDipLotInfo.getDiagType());
                    //计算rw结果
                    //BigDecimal rwResult = calculateRwResult(rwList, localDiseaseDict.getCalcWeight(), medicalHomePageVo.getTotalAmount(), homePageDipLotInfo.getPayLevel());
                    HashMap<String, String> param = new HashMap<>();
                    param.put("payLevel", String.valueOf(homePageDipLotInfo.getPayLevel()));
                    param.put("differCoefficient", String.valueOf(localDiseaseDict.getDiffRatio()));
                    param.put("settleRatio", String.valueOf(settleRatioDict.getSettleRatio()));
                    param.put("itemAllFee", String.valueOf(totalAmount.getCosts()));
                    param.put("DIPDiseaseScore", String.valueOf(homePageDipLotInfo.getLevelRw()));
                    param.put("isDefault", "N");
                    param.put("settleTypeCode", String.valueOf(homePageDipLotInfo.getDiagType()));
                    param.put("settleCode", String.valueOf(settleDict.getSettleCode()));
                    BigDecimal rwResult = settleDictService.getSettleScore(param);
                    //添加结算rw
                    homePageDipLotInfo.setSettleRw(rwResult);
                    param.put("DIPSettleScore", String.valueOf(rwResult));
                    BigDecimal stResult = settleDictService.getSettleFee(param);
                    homePageDipLotInfo.setSettleLevel(stResult);
                }
            }
            //补偿00入组代码
            if (homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                homePageDipLotInfo.setDipDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
            }
            //添加记录时间
            homePageDipLotInfo.setCreateDate(new Date());
            homePageDipLotInfo.setUpdateDate(new Date());
            //添加统筹基金信息(只有清单会使用到统筹部分)
            if (type.equals(BusiConstants.SYSTEM_SETTLE)) {
                homePageDipLotInfoService.addIncomes(homePageDipLotInfo);
            }
            homePageDipLotInfoService.insertHomePageDipLotInfo(homePageDipLotInfo);
        } else if (StringUtils.isNotEmpty(homePageDrgLotInfo.getDrgDiseCode())) {
            homePageDrgLotInfo.setTotalAmount(totalAmount.getCosts());
            LocalDiseaseDict localDiseaseDict = localDiseaseDictService.selectLocalDiseaseDictByDataType(homePageDrgLotInfo.getDrgDiseCode(), funcTypeDict.getSettleName(), "1000");
            //添加localDisease对应信息
            this.addDIPDRGMsg(null, homePageDrgLotInfo, null, null, null, null, localDiseaseDict);
            if (localDiseaseDict != null) {
                if (funcTypeDict.getSettleCode().equals(BusiConstants.SETTLE_CODE_DRGW)) {
                    //DRG权重法计算类型信息
                    if (homePageDrgLotInfo.getDrgDiseCode().substring(homePageDrgLotInfo.getDrgDiseCode().length() - 2).equalsIgnoreCase(BusiConstants.SETTLE_TYPE_CODE_QY)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_QY);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_QY_NAME);
                    } else if (homePageDrgLotInfo.getDrgDiseCode().equalsIgnoreCase(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                    } else {
                        //获取到支付标准
                        BigDecimal payLevel = homePageDrgLotInfo.getPayLevel();
                        //判断超长住院
                        if (medicalHomePageVo.getHospitalTime() != null) {
                            if (medicalHomePageVo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                            }
                        }
                        BigDecimal hospitalTime = null;
                        BigDecimal avgDay = null;
                        if (medicalHomePageVo.getHospitalTime() != null) {
                            hospitalTime = new BigDecimal(medicalHomePageVo.getHospitalTime());
                        }
                        if (localDiseaseDict.getHospDayAv() != null) {
                            avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                        }
                        //使用权重
                        // Boolean lowFlag = isDRGWeightLow(localDiseaseDict.getDzWeight(), totalAmount.getCosts(), payLevel, grouperCalcInfos);
                        Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                        if (lowFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                        }
                        Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, homePageDrgLotInfo.getBottomRateLevel(), homePageDrgLotInfo.getTopRateLevel(), grouperCalcInfos);
                        if (normalFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                        }
                        //DRG权重法判断高倍率信息
                        Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                        //Boolean highFlag = isDRGHigh(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), grouperCalcInfos);
                        if (highFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                        }
                        //判断按实际项目支付
                        Boolean actualFlag = isActualFlag(homePageDrgLotInfo.getSettCode(), homePageDrgLotInfo.getDrgDiseCode());
                        if (actualFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                        }
                        //空组判断
                        if (StringUtils.isEmpty(homePageDrgLotInfo.getDiagType())) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                        }
                    }
                } else {
                    //DRG点数法计算类型信息
                    if (homePageDrgLotInfo.getDrgDiseCode().substring(homePageDrgLotInfo.getDrgDiseCode().length() - 2).equalsIgnoreCase(BusiConstants.SETTLE_TYPE_CODE_QY)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_QY);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_QY_NAME);
                    } else if (homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                    } else {
                        BigDecimal hospitalTime = null;
                        BigDecimal avgDay = null;
                        if (medicalHomePageVo.getHospitalTime() != null) {
                            hospitalTime = new BigDecimal(medicalHomePageVo.getHospitalTime());
                        }
                        if (localDiseaseDict.getHospDayAv() != null) {
                            avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                        }

                        //获取到支付标准
                        BigDecimal payLevel = homePageDrgLotInfo.getPayLevel();
                        //判断超长住院
                        if (medicalHomePageVo.getHospitalTime() != null) {
                            if (medicalHomePageVo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                            }
                        }
                        //Boolean lowFlag = isDIPDRGCountLow(totalAmount.getCosts(), payLevel, grouperCalcInfos);
                        Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                        if (lowFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                        }
                        Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, homePageDrgLotInfo.getBottomRateLevel(), homePageDrgLotInfo.getTopRateLevel(), grouperCalcInfos);
                        if (normalFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                        }
                        //DIP分值法判断高倍率信息
                        //Boolean highFlag = isDRGHigh(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), grouperCalcInfos);
                        Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                        if (highFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                        }
                        //判断按实际项目支付
                        Boolean actualFlag = isActualFlag(homePageDrgLotInfo.getSettCode(), homePageDrgLotInfo.getDrgDiseCode());
                        if (actualFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                        }
                        //空组判断
                        if (StringUtils.isEmpty(homePageDrgLotInfo.getDiagType())) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                        }
                    }
                }
                if (!homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    //获取结算信息
                    SettleDict settleDict = settleDictService.selectSettleDictBySettleCodeAndSettleType(homePageDrgLotInfo.getSettCode(), homePageDrgLotInfo.getDiagType());
                    //计算rw结果
                    HashMap<String, String> param = new HashMap<>();
                    param.put("payLevel", String.valueOf(homePageDrgLotInfo.getPayLevel()));
                    param.put("differCoefficient", String.valueOf(localDiseaseDict.getDiffRatio()));
                    param.put("settleRatio", String.valueOf(settleRatioDict.getSettleRatio()));
                    param.put("itemAllFee", String.valueOf(totalAmount.getCosts()));
                    param.put("isDefault", "N");
                    param.put("settleTypeCode", String.valueOf(homePageDrgLotInfo.getDiagType()));
                    param.put("settleCode", String.valueOf(settleDict.getSettleCode()));

                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGW_NAME)) {
                        param.put("DRGDiseaseWeight", String.valueOf(localDiseaseDict.getDzWeight()));
                    }
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGC_NAME)) {
                        param.put("DRGDiseaseScore", String.valueOf(localDiseaseDict.getBasisPoint()));
                    }
                    BigDecimal rwResult = settleDictService.getSettleScore(param);
                    //添加标准rw
                    homePageDrgLotInfo.setSettleRw(rwResult);
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGW_NAME)) {
                        param.put("DRGSettleWeight", String.valueOf(rwResult));
                    }
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGC_NAME)) {
                        param.put("DRGSettleScore", String.valueOf(rwResult));
                    }
                    BigDecimal stResult = settleDictService.getSettleFee(param);
                    homePageDrgLotInfo.setSettleLevel(stResult);
                }
            }
            //补偿00入组代码
            if (homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                homePageDrgLotInfo.setDrgDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
            }
            //添加Drg结果信息
            homePageDrgLotInfo.setCreateDate(new Date());
            homePageDrgLotInfo.setUpdateDate(new Date());
            //添加Income信息（只有清单部分会使用到统筹部分）
            if (type.equals(BusiConstants.SYSTEM_SETTLE)) {
                homePageDrgLotInfoService.addIncomes(homePageDrgLotInfo);
            }
            homePageDrgLotInfoService.insertHomePageDrgLotInfo(homePageDrgLotInfo);
        }
    }

    /*判断该病例分组类型是否为根据实际项目支付*/
    private Boolean isActualFlag(String settleCode, String groupCode) {
        GroupActualDisease queryGroupActual = new GroupActualDisease();
        queryGroupActual.setSettleCode(settleCode);
        queryGroupActual.setGroupDiseCode(groupCode);
        List<GroupActualDisease> groupActualDiseases = groupActualDiseaseService.selectGroupActualDiseaseList(queryGroupActual);
        if (!ListUtil.isListEmpty(groupActualDiseases)) {
            return true;
        }
        return false;
    }

    private void addDIPDRGMsg(HomePageDipLotInfo homePageDipLotInfo, HomePageDrgLotInfo
            homePageDrgLotInfo, MedicalHomePageVo medicalHomePageVo, Map<String, Object> diagAndOpers, FuncTypeDict
                                      funcTypeDict, InsuranceTypeDict insuranceTypeDict, LocalDiseaseDict localDiseaseDict) {
        if (medicalHomePageVo != null) {
            homePageDipLotInfo.setMedicalHomePageId(medicalHomePageVo.getMedicalHomePageId());
            homePageDipLotInfo.setAdmissionNo(medicalHomePageVo.getAdmissionNo());
            homePageDipLotInfo.setMedicalRecordId(medicalHomePageVo.getMedicalRecordId());
            homePageDipLotInfo.setHospitalizedNo(medicalHomePageVo.getHospitalizedNo());
            homePageDipLotInfo.setHospitalId(medicalHomePageVo.getHospitalId());
            homePageDipLotInfo.setHospitalName(medicalHomePageVo.getHospitalName());
            homePageDipLotInfo.setPatientId(medicalHomePageVo.getPatientId());
            homePageDipLotInfo.setPatientIdno(medicalHomePageVo.getPatientIdno());
            homePageDipLotInfo.setPatientName(medicalHomePageVo.getPatientName());
            homePageDipLotInfo.setPatientGender(medicalHomePageVo.getPatientGender());
            homePageDipLotInfo.setInBedNo(medicalHomePageVo.getInBedNo());
            homePageDipLotInfo.setOutBedNo(medicalHomePageVo.getOutBedNo());
            homePageDipLotInfo.setImdeptCode(medicalHomePageVo.getImdeptCode());
            homePageDipLotInfo.setTransferdeptCode(medicalHomePageVo.getTransferdeptCode());
            homePageDipLotInfo.setDeptCode(medicalHomePageVo.getDeptCode());
            homePageDipLotInfo.setDoctorCode(medicalHomePageVo.getDoctorCode());
            homePageDipLotInfo.setDoctorGroupCode(medicalHomePageVo.getDoctorGroupCode());
            homePageDipLotInfo.setDoctorGroupName(medicalHomePageVo.getDoctorGroupName());
            if (homePageDipLotInfo != null) {
                if (StringUtils.isEmpty(homePageDipLotInfo.getDipDiseCode())) {
                    homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_EMPTY);
                    homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_EMPTY_NAME);
                }
            } else if (homePageDrgLotInfo != null) {
                if (StringUtils.isEmpty(homePageDrgLotInfo.getDrgDiseCode())) {
                    homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_EMPTY);
                    homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_EMPTY_NAME);
                }

            }
        }
        //添加诊断信息、操作信息
        if (diagAndOpers != null) {
            homePageDipLotInfo.setDiagCode(String.valueOf(diagAndOpers.get("mainDiagCode")));
            homePageDipLotInfo.setDiagName(String.valueOf(diagAndOpers.get("mainDiagName")));
            homePageDipLotInfo.setOperCode((String.valueOf(diagAndOpers.get("mainOperationCode"))));
            homePageDipLotInfo.setOperName((String.valueOf(diagAndOpers.get("mainOperationName"))));
        }
        //设置结算方式 基金等
        if (funcTypeDict != null) {
            homePageDipLotInfo.setSettCode(funcTypeDict.getSettleCode());
            homePageDipLotInfo.setSettName(funcTypeDict.getSettleName());
        }
        if (insuranceTypeDict != null) {
            //homePageDipLotInfo.setInsuranceTypeCode(insuranceTypeDict.getInsuranceTypeCode());
            //homePageDipLotInfo.setInsuranceTypeName(insuranceTypeDict.getInsuranceTypeName());
            homePageDipLotInfo.setPayMethodCode(insuranceTypeDict.getInsuranceTypeCode());
            homePageDipLotInfo.setPayMethodName(insuranceTypeDict.getInsuranceTypeName());
        }
        if ((localDiseaseDict != null) && (homePageDipLotInfo != null)) {
            homePageDipLotInfo.setDipDiseName(localDiseaseDict.getDipDiseName());
            homePageDipLotInfo.setLevelRw(localDiseaseDict.getCalcWeight());
            homePageDipLotInfo.setRiskLevel(localDiseaseDict.getRiskLevel());
            homePageDipLotInfo.setPayLevel(localDiseaseDict.getPayLevel());
            homePageDipLotInfo.setDiffRatio(localDiseaseDict.getDiffRatio());
            homePageDipLotInfo.setTopRateLevel(localDiseaseDict.getTopRateLevel());
            homePageDipLotInfo.setBottomRateLevel(localDiseaseDict.getBottomRateLevel());
            homePageDipLotInfo.setHospDayAv(localDiseaseDict.getHospDayAv());
            homePageDipLotInfo.setRiskLevel(localDiseaseDict.getRiskLevel());
            homePageDipLotInfo.setRiskLevelName(localDiseaseDict.getRiskLevelName());
            homePageDipLotInfo.setDataVersion(localDiseaseDict.getDataVersion());
        }
        if ((localDiseaseDict != null) && (homePageDrgLotInfo != null)) {
            if (BusiConstants.SETTLE_CODE_DRGW_NAME.equals(localDiseaseDict.getDataType())) {
                homePageDrgLotInfo.setLevelRw(localDiseaseDict.getDzWeight());

            } else if (BusiConstants.SETTLE_CODE_DRGC_NAME.equals(localDiseaseDict.getDataType())) {
                //DRG点数法
                homePageDrgLotInfo.setLevelRw(localDiseaseDict.getBasisPoint());
            }
            homePageDrgLotInfo.setDrgDiseName(localDiseaseDict.getDipDiseName());
            homePageDrgLotInfo.setRiskLevel(localDiseaseDict.getRiskLevel());
            homePageDrgLotInfo.setDiffRatio(localDiseaseDict.getDiffRatio());
            homePageDrgLotInfo.setPayLevel(localDiseaseDict.getPayLevel());
            homePageDrgLotInfo.setTopRateLevel(localDiseaseDict.getTopRateLevel());
            homePageDrgLotInfo.setBottomRateLevel(localDiseaseDict.getBottomRateLevel());
            homePageDrgLotInfo.setHospDayAv(localDiseaseDict.getHospDayAv());
            homePageDrgLotInfo.setRiskLevel(localDiseaseDict.getRiskLevel());
            homePageDrgLotInfo.setRiskLevelName(localDiseaseDict.getRiskLevelName());
            homePageDrgLotInfo.setDataVersion(localDiseaseDict.getDataVersion());
        }
        //todo 基层病种未设置,基层病种被使用为核心病种判断
        if ((homePageDipLotInfo != null) && (homePageDrgLotInfo != null)) {
            BeanUtils.copyProperties(homePageDipLotInfo, homePageDrgLotInfo);
        }
    }

    private Map<String, Object> selectDiagAndOper(MedicalHomePageVo medicalHomePageVo) {
        //定义结果集
        Map<String, Object> result = new HashMap<>();
        result.put("mainDiagCode", "");
        result.put("mainDiagName", "");
        result.put("otherDiagCodes", new ArrayList<>());
        result.put("mainOperationCode", "");
        result.put("mainOperationName", "");
        result.put("otherOperationCodes", new ArrayList<>());
        //获取诊断信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = medicalHomePageVo.getHomePageDiagExtdVos();
        for (HomePageDiagExtdVo homePageDiagExtdVo : homePageDiagExtdVos) {
            if (homePageDiagExtdVo.getMaindiagFlag() != null && homePageDiagExtdVo.getMaindiagFlag().equals("1")) {
                result.put("mainDiagCode", homePageDiagExtdVo.getDiagnosisCode());
                result.put("mainDiagName", homePageDiagExtdVo.getDiagnosisName());
            }
        }
        //获取其他诊断编码
        List<String> otherDiagCodes = medicalHomePageVo.getHomePageDiagExtdVos().stream().skip(3).map(HomePageDiagExtdVo::getDiagnosisCode).collect(Collectors.toList());
        result.put("otherDiagCodes", otherDiagCodes);

        if (medicalHomePageVo.getListOperations().size() > 0) {
            List<ListOperationVoExc1> otherOperation = new ArrayList<>();
            for (ListOperationVoExc1 listOperationVoExc1 : medicalHomePageVo.getListOperations()) {
                //获取主要手术信息代码
                if ("1".equals(listOperationVoExc1.getIsMajorIden())) {
                    result.put("mainOperationCode", listOperationVoExc1.getOperationCode());
                    //获取主要手术名称
                    result.put("mainOperationName", listOperationVoExc1.getOperationName());
                }
                //获取其他手术信息
                if ("0".equals(listOperationVoExc1.getIsMajorIden())) {
                    otherOperation.add(listOperationVoExc1);
                }

            }
            if (ListUtil.isListEmpty(otherOperation)) {
                List<String> otherOperationCodes = otherOperation.stream().map(ListOperationVoExc1::getOperationCode).collect(Collectors.toList());
                result.put("otherOperationCodes", otherOperationCodes);
            }
        }
        //对结果进行判断
        if (ObjectUtils.isEmpty(result.get("mainDiagCode"))) {
            throw new RuntimeException("主要诊断编码不可为空");
        }
        return result;
    }


    private void deleteDRGAndDipResult(MedicalHomePageVo medicalHomePageVo) {
        //记录保存历史结果
        String admissionNo = medicalHomePageVo.getAdmissionNo();
        if (StringUtils.isNotEmpty(admissionNo)) {
            HomePageDipLotInfo queryDiplotInfo = new HomePageDipLotInfo();
            queryDiplotInfo.setAdmissionNo(admissionNo);
            List<HomePageDipLotInfo> homePageDipLotInfos = homePageDipLotInfoService.selectHomePageDipLotInfoList(queryDiplotInfo);
            if (!ListUtil.isListEmpty(homePageDipLotInfos)) {
                HomePageDipLotHis homePageDipLotHis = new HomePageDipLotHis();
                HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfos.get(0);
                BeanUtils.copyProperties(homePageDipLotInfo, homePageDipLotHis);
                homePageDipLotHis.setDumpDate(new Date());
                homePageDipLotHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                homePageDipLotHisService.insertHomePageDipLotHis(homePageDipLotHis);
                homePageDipLotInfoService.deleteHomePageDipLotInfoByAdmission(admissionNo);
            }
            HomePageDrgLotInfo queryDrglotInfo = new HomePageDrgLotInfo();
            queryDrglotInfo.setAdmissionNo(admissionNo);
            List<HomePageDrgLotInfo> homePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(queryDrglotInfo);
            if (!ListUtil.isListEmpty(homePageDrgLotInfos)) {
                HomePageDrgLotHis homePageDrgLotHis = new HomePageDrgLotHis();
                HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfos.get(0);
                BeanUtils.copyProperties(homePageDrgLotInfo, homePageDrgLotHis);
                homePageDrgLotHis.setDumpDate(new Date());
                homePageDrgLotHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                homePageDrgLotHisService.insertHomePageDrgLotHis(homePageDrgLotHis);
                homePageDrgLotInfoService.deleteHomePageDrgLotInfoByAdmission(admissionNo);
            }
        }
    }

    private BigDecimal calculateSettltResult(List<String> stList, BigDecimal rwResult, Double calcWeight, String
            settleRatio, BigDecimal totalAmount, BigDecimal payLevel) {
        BigDecimal stResult = new BigDecimal(0);
        ScriptEngineManager manager = new ScriptEngineManager();
        ScriptEngine engine = manager.getEngineByName("JavaScript");
        for (String s : stList) {
            if (s.equals("DIP病种分值")) {
                s = String.valueOf(calcWeight);
            }
            if (s.equals("项目总费用")) {
                s = String.valueOf(totalAmount);
            }
            if (s.equals("病种支付标准")) {
                s = String.valueOf(payLevel);
            }
            if (s.equals("DIP结算分值")) {
                s = String.valueOf(rwResult);
            }
            if (s.equals("点值（费率）")) {
                s = String.valueOf(settleRatio);
            }
        }
        String stString = StringUtils.join(stList);
        String stStringExc = stString.replace(",", "");
        BigDecimal stResultStr = null;
        try {
            stResultStr = (BigDecimal) engine.eval(stStringExc);
        } catch (ScriptException e) {
            e.printStackTrace();
        }
        stResult = stResultStr;
        return stResult;
    }

    private BigDecimal calculateRwResult(List<String> rwList, Double calcWeight, BigDecimal
            totalAmount, BigDecimal payLevel) {
        BigDecimal rwResult = new BigDecimal(0);
        ScriptEngineManager manager = new ScriptEngineManager();
        ScriptEngine engine = manager.getEngineByName("JavaScript");
        // System.out.println(engine.eval(str))
        for (String s : rwList) {
            if (s.equals("DIP病种分值")) {
                s = String.valueOf(calcWeight);
            }
            if (s.equals("项目总费用")) {
                s = String.valueOf(totalAmount);
            }
            if (s.equals("病种支付标准")) {
                s = String.valueOf(payLevel);
            }
        }
        String rwString = StringUtils.join(rwList);
        String rwStringExc = rwString.replace(",", "");
        BigDecimal rwResultStr = null;
        try {
            rwResultStr = (BigDecimal) engine.eval(rwStringExc);
        } catch (ScriptException e) {
            e.printStackTrace();
        }
        rwResult = rwResultStr;
        return rwResult;
    }


    private Boolean isDRGHigh(BigDecimal DZWeight, BigDecimal payLevel, BigDecimal
            totalAmount, List<GrouperCalcInfo> grouperCalcInfos) {
        for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
            if (BusiConstants.SETTLE_TYPE_CODE_H.equals(grouperCalcInfo.getGrouperDictCode())) {
                GrouperCalcRels grouperCalcRels = new GrouperCalcRels();
                grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                List<GrouperCalcRels> grouperCalcRelss = grouperCalcRelsService.selectGrouperCalcRelsList(grouperCalcRels);
                for (GrouperCalcRels grouperCalcRels1 : grouperCalcRelss) {
                    if (grouperCalcRels1.getRelSort() == 1 || grouperCalcRels1.getRelSort() == grouperCalcRelss.size()) {
                        Boolean hBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getHeadCatMult()), grouperCalcRels1.getHeadCatMultRelType());
                        Boolean pBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                        if (hBoolean && pBoolean) {
                            return true;
                        }
                    } else {
                        Boolean hBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getHeadCatMult()), grouperCalcRels1.getHeadCatMultRelType());
                        Boolean tBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getTailCatMult()), grouperCalcRels1.getTailCatMultRelType());
                        Boolean pBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                        if (hBoolean && tBoolean && pBoolean) {
                            return true;
                        }
                    }
                }

            }
        }
        return false;
    }

    private Boolean isDRGWeightLow(BigDecimal DZWeight, BigDecimal totalAmount, BigDecimal
            payLevel, List<GrouperCalcInfo> grouperCalcInfos) {
        for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
            if (BusiConstants.SETTLE_TYPE_CODE_L.equals(grouperCalcInfo.getGrouperDictCode())) {
                GrouperCalcRels grouperCalcRels = new GrouperCalcRels();
                grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                List<GrouperCalcRels> grouperCalcRelss = grouperCalcRelsService.selectGrouperCalcRelsList(grouperCalcRels);
                for (GrouperCalcRels grouperCalcRels1 : grouperCalcRelss) {
                    if (grouperCalcRels1.getStatusCd() == 1) {
                        Boolean aBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getHeadCatMult()), grouperCalcRels1.getHeadCatMultRelType());
                        Boolean bBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                        if (aBoolean && bBoolean) {
                            return true;
                        }
                    }
                }
            }

        }
        return false;
    }


    //判断DIP分值法和DRG点数法的低倍率
    private Boolean isDIPDRGCountLow(BigDecimal totalAmount, BigDecimal
            payLevel, List<GrouperCalcInfo> grouperCalcInfos) {
        for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
            if (BusiConstants.SETTLE_TYPE_CODE_L.equals(grouperCalcInfo.getGrouperDictCode())) {
                GrouperCalcRels grouperCalcRels = new GrouperCalcRels();
                grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                List<GrouperCalcRels> grouperCalcRelss = grouperCalcRelsService.selectGrouperCalcRelsList(grouperCalcRels);
                for (GrouperCalcRels grouperCalcRels1 : grouperCalcRelss) {
                    Boolean aBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                    if (aBoolean) {
                        return true;
                    }
                }
            }

        }
        return false;
    }

    //判断是否为正常倍率
    private Boolean isNormal(BigDecimal totalAmount, BigDecimal payLevel, BigDecimal bottomRateLevel, BigDecimal
            topRateLevel, List<GrouperCalcInfo> grouperCalcInfos) {
        for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
            if (BusiConstants.SETTLE_TYPE_CODE_M.equals(grouperCalcInfo.getGrouperDictCode())) {
                GrouperCalcRels grouperCalcRels = new GrouperCalcRels();
                grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                List<GrouperCalcRels> grouperCalcRelss = grouperCalcRelsService.selectGrouperCalcRelsList(grouperCalcRels);
                for (GrouperCalcRels grouperCalcRels1 : grouperCalcRelss) {
                    if ("1".equals(grouperCalcRels1.getMiddleStatus())) {
                        //判断正常倍率两种是哪种
                        if (grouperCalcRels1.getLowFeeRelRate() == null) {
                            Boolean low = judgeRelation(totalAmount, bottomRateLevel, grouperCalcRels1.getLowMultFeeRelType());
                            Boolean high = judgeRelation(totalAmount, topRateLevel, grouperCalcRels1.getHighMultFeeRelType());
                            if (low && high) {
                                return true;
                            } else {
                                return false;
                            }
                        } else {
                            Double lowFeeRelRate = 0.0;
                            if (StringUtils.isNotEmpty(grouperCalcRels1.getLowFeeRelRate())) {
                                lowFeeRelRate = Double.parseDouble(grouperCalcRels1.getLowFeeRelRate());
                            }
                            Boolean low = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(lowFeeRelRate / 100)), "大于等于");
                            Boolean high = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHighFeeRelRate())), "小于等于");
                            if (low && high) {
                                return true;
                            } else {
                                return false;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    //判断DIP是否为高倍率
    private Boolean isDIPHigh(BigDecimal payLevel, BigDecimal
            totalAmount, List<GrouperCalcInfo> grouperCalcInfos) {
        for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
            if (BusiConstants.SETTLE_TYPE_CODE_H.equals(grouperCalcInfo.getGrouperDictCode())) {
                GrouperCalcRels grouperCalcRels = new GrouperCalcRels();
                grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                List<GrouperCalcRels> grouperCalcRelss = grouperCalcRelsService.selectGrouperCalcRelsList(grouperCalcRels);
                for (GrouperCalcRels grouperCalcRels1 : grouperCalcRelss) {
                    Boolean aBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                    if (aBoolean) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    //判断三种类型的高倍率和低倍率,type标明是
    private Boolean isDIPDRGHighLowNew(BigDecimal DZWeight, BigDecimal payLevel, BigDecimal totalAmount, BigDecimal hospitalDay, BigDecimal avgDays, List<GrouperCalcInfo> grouperCalcInfos, String type) {
        // 初始化Jexl构造器
        JexlBuilder jexlBuilder = new JexlBuilder();
        // 创建Jexl表达式引擎
        JexlEngine jexlEngine = jexlBuilder.create();
        for (GrouperCalcInfo grouperCalcInfo : grouperCalcInfos) {
            if ("high".equals(type)) {
                if (BusiConstants.SETTLE_TYPE_CODE_H.equals(grouperCalcInfo.getGrouperDictCode())) {
                    GrouperCalcRels grouperCalcRels = new GrouperCalcRels();
                    grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                    List<GrouperCalcRels> grouperCalcRelss = grouperCalcRelsService.selectGrouperCalcRelsList(grouperCalcRels);
                    for (GrouperCalcRels grouperCalcRels1 : grouperCalcRelss) {
                        //判断该条是否运用
                        if (grouperCalcRels1.getStatusCd() != 0) {
                            if (grouperCalcRels1.getRelSort() == 1 || grouperCalcRels1.getRelSort() == grouperCalcRelss.size()) {
                                //基准点数/权重/分值
                                Boolean hBoolean = false;
                                Boolean ABoolean = false;
                                Boolean pBoolean = false;
                                if (DZWeight != null) {
                                    hBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getHeadCatMult()), grouperCalcRels1.getHeadCatMultRelType());
                                }
                                //平均住院日
                                if (hospitalDay != null && avgDays != null) {
                                    ABoolean = judgeRelation(hospitalDay, avgDays.multiply(new BigDecimal(grouperCalcRels1.getHeadDiseaseDay())).multiply(new BigDecimal(grouperCalcRels1.getHeadDiseaseDay())), grouperCalcRels1.getHeadDiseaseDayRelType());
                                }
                                //住院总费用
                                if (totalAmount != null && payLevel != null) {
                                    pBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                                }
                                Map<String, String> map = new HashMap<>();
                                map.put("h" + hBoolean, grouperCalcRels1.getHeadCatMultState());
                                map.put("A" + ABoolean, grouperCalcRels1.getHeadDiseaseDayState());
                                map.put("p" + pBoolean, grouperCalcRels1.getHeadCatPercState());
                                String expression = this.dealRelation(map);
                                return this.getGroupRel(jexlEngine, expression);
                            }
                        } else {
                            Boolean hBoolean = false;
                            Boolean ABoolean = false;
                            Boolean pBoolean = false;
                            Boolean tBoolean = false;
                            //基准点数/权重/分值(头部)
                            if (DZWeight != null) {
                                hBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getHeadCatMult()), grouperCalcRels1.getHeadCatMultRelType());
                            }
                            //基准点数/权重/分值(尾部)
                            if (DZWeight != null) {
                                tBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getTailCatMult()), grouperCalcRels1.getTailCatMultRelType());
                            }
                            //平均住院日
                            if (hospitalDay != null && avgDays != null) {
                                ABoolean = judgeRelation(hospitalDay, avgDays.multiply(new BigDecimal(grouperCalcRels1.getHeadDiseaseDay())), grouperCalcRels1.getHeadDiseaseDayRelType());
                            }
                            //住院总费用
                            if (totalAmount != null && payLevel != null) {
                                pBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                            }

                            Map<String, String> map = new HashMap<>();
                            map.put("h" + hBoolean, grouperCalcRels1.getHeadCatMultState());
                            map.put("t" + tBoolean, grouperCalcRels1.getHeadCatMultState());
                            map.put("A" + ABoolean, grouperCalcRels1.getHeadDiseaseDayState());
                            map.put("p" + pBoolean, grouperCalcRels1.getHeadCatPercState());
                            String expression = this.dealRelation(map);
                            return this.getGroupRel(jexlEngine, expression);
                        }
                    }
                }
            } else if ("low".equals(type)) {
                if (BusiConstants.SETTLE_TYPE_CODE_L.equals(grouperCalcInfo.getGrouperDictCode())) {
                    GrouperCalcRels grouperCalcRels = new GrouperCalcRels();
                    grouperCalcRels.setGrouperCalcInfoId(grouperCalcInfo.getGrouperCalcInfoId());
                    List<GrouperCalcRels> grouperCalcRelss = grouperCalcRelsService.selectGrouperCalcRelsList(grouperCalcRels);
                    for (GrouperCalcRels grouperCalcRels1 : grouperCalcRelss) {
                        //判断该条是否运用
                        if (grouperCalcRels1.getStatusCd() != 0) {
                            if (grouperCalcRels1.getRelSort() == 1 || grouperCalcRels1.getRelSort() == grouperCalcRelss.size()) {
                                Boolean hBoolean = false;
                                Boolean ABoolean = false;
                                Boolean pBoolean = false;
                                //基准点数/权重/分值(头部)
                                if (DZWeight != null) {
                                    hBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getHeadCatMult()), grouperCalcRels1.getHeadCatMultRelType());
                                }
                                //平均住院日
                                if (hospitalDay != null && avgDays != null) {
                                    ABoolean = judgeRelation(hospitalDay, avgDays.multiply(new BigDecimal(grouperCalcRels1.getHeadDiseaseDay())).multiply(new BigDecimal(grouperCalcRels1.getHeadDiseaseDay())), grouperCalcRels1.getHeadDiseaseDayRelType());
                                }
                                //住院总费用
                                if (totalAmount != null && payLevel != null) {
                                    pBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                                }
                                Map<String, String> map = new HashMap<>();
                                map.put("h" + hBoolean, grouperCalcRels1.getHeadCatMultState());
                                map.put("A" + ABoolean, grouperCalcRels1.getHeadDiseaseDayState());
                                map.put("p" + pBoolean, grouperCalcRels1.getHeadCatPercState());
                                String expression = this.dealRelation(map);
                                return this.getGroupRel(jexlEngine, expression);
                            } else {
                                Boolean hBoolean = false;
                                Boolean ABoolean = false;
                                Boolean pBoolean = false;
                                Boolean tBoolean = false;
                                //基准点数/权重/分值(头部)
                                if (DZWeight != null) {
                                    hBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getHeadCatMult()), grouperCalcRels1.getHeadCatMultRelType());
                                }
                                //基准点数/权重/分值(尾部)
                                if (DZWeight != null) {
                                    tBoolean = judgeRelation(DZWeight, new BigDecimal(grouperCalcRels1.getTailCatMult()), grouperCalcRels1.getTailCatMultRelType());
                                }
                                //平均住院日
                                if (hospitalDay != null && avgDays != null) {
                                    ABoolean = judgeRelation(hospitalDay, avgDays.multiply(new BigDecimal(grouperCalcRels1.getHeadDiseaseDay())), grouperCalcRels1.getHeadDiseaseDayRelType());
                                }
                                //住院总费用
                                if (totalAmount != null && payLevel != null) {
                                    pBoolean = judgeRelation(totalAmount, payLevel.multiply(new BigDecimal(grouperCalcRels1.getHeadCatPerc())), grouperCalcRels1.getHeadCatPercRelType());
                                }

                                Map<String, String> map = new HashMap<>();
                                map.put("h" + hBoolean, grouperCalcRels1.getHeadCatMultState());
                                map.put("t" + tBoolean, grouperCalcRels1.getHeadCatMultState());
                                map.put("A" + ABoolean, grouperCalcRels1.getHeadDiseaseDayState());
                                map.put("p" + pBoolean, grouperCalcRels1.getHeadCatPercState());
                                String expression = this.dealRelation(map);
                                return this.getGroupRel(jexlEngine, expression);
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    private Boolean getGroupRel(JexlEngine jexlEngine, String expression) {
        JexlScript jexlScript = jexlEngine.createScript(expression);
        // 创建Jexl表达式变量上下文
        JexlContext jexlContext = new MapContext();
        Object execute = jexlScript.execute(jexlContext);
        String s = String.valueOf(execute);
        return s.equals("true");
    }

    /*替换关系例如0变无""*/
    private String dealRelation(Map<String, String> relations) {
        StringBuilder expression = new StringBuilder();
        for (Map.Entry<String, String> map : relations.entrySet()) {
            String value = map.getValue();
            if ("0".equals(value)) {
                expression.append("&&true");
            } else if ("1".equals(value)) {
                expression.append("&&").append(map.getKey().substring(1));
            } else if ("2".equals(value)) {
                expression.append("||").append(map.getKey().substring(1));
            }
        }
        String substring = expression.substring(2);
        return String.valueOf(substring);
    }

    @Override
    public DipDiseaseInfo selectDipDiseaseInfoByPatientInfo(String patientInformationCode) {
        DipDiseaseInfo dipDiseaseInfo = new DipDiseaseInfo();
        //通过病人信息,进行基本校验
        if (StringUtils.isEmpty(patientInformationCode)) {
            dipDiseaseInfo.setDipDiseName("人员不存在");
            return dipDiseaseInfo;
        } else if (patientInformationCode.equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
            dipDiseaseInfo.setDipDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
        } else {
            //添加诊断和操作编码
            //判断病人核心病种类型
            dipDiseaseInfo = dipDiseaseInfoService.judgeByPatientCode(patientInformationCode);
            if (dipDiseaseInfo != null) {//如果核心病种存在
            } else {
                //综合病种存在进入综合
                dipDiseaseInfo = dipCompreDiseaseInfoService.judegeByPatientCode(patientInformationCode);
                if (dipDiseaseInfo != null) {
                } else {
                    dipDiseaseInfo = new DipDiseaseInfo();
                    dipDiseaseInfo.setDipDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                }
            }
        }
        return dipDiseaseInfo;
    }

    @Override
    public HomePageDipLotInfo judgeByDrgDipRealTime(MedicalHomePageVo medicalHomePageVo, Integer type) {
        //获取医保类型
        InsuranceTypeDict insuranceTypeDict = insuranceTypeDictService.selectInsuranceTypeByName(medicalHomePageVo.getPatientInfo().getInsuranceType());
        if (insuranceTypeDict == null) {
            throw new RuntimeException(medicalHomePageVo.getPatientInfo().getInsuranceType() + "不存在");
        }
        //获取到主诊断编码/名称、其他诊断编码集合,主手术编码/名称、其他手术编码集合
        Map<String, Object> diagAndOpers = this.selectDiagAndOper(medicalHomePageVo);
//        //通过险种名称获取对应基金类型
//        FuncTypeDict funcTypeDict = insuranceTypeDictService.selectInsuranceTypeName(insuranceTypeDict.getInsuranceTypeName());
        //todo 23日优化基金的查询
        FuncTypeDict funcTypeDict = insuranceTypeDictService.selectFuncByInsurAndUns(insuranceTypeDict, medicalHomePageVo);
        //定义两个结果
        HomePageDipLotInfo homePageDipLotInfo = new HomePageDipLotInfo();
        HomePageDrgLotInfo homePageDrgLotInfo = new HomePageDrgLotInfo();
        //添加DIP/DRG基本信息
        this.addDIPDRGMsg(homePageDipLotInfo, homePageDrgLotInfo, medicalHomePageVo, diagAndOpers, funcTypeDict, insuranceTypeDict, null);

        if (funcTypeDict.getSettleCode().equals(BusiConstants.SETTLE_CODE_DIPS)) {
            //调用dip分组器进行计算
            //截取主诊编码诊断亚目
            String mainDiagCodeSub = (String.valueOf(diagAndOpers.get("mainDiagCode")).contains(".") ? String.valueOf(diagAndOpers.get("mainDiagCode")).substring(0, 5) : String.valueOf(diagAndOpers.get("mainDiagCode")).substring(0, 4));
            //合并关键信息
            String patientInformationCode = mainDiagCodeSub;
            for (ListOperationVoExc1 listOperationVoExc1 : medicalHomePageVo.getListOperations()) {
                patientInformationCode = patientInformationCode + "+" + listOperationVoExc1.getOperationCode();
            }
            //进行核心病种的判断
            DipDiseaseInfo dipDiseaseInfo = this.judgeByPatientCode(patientInformationCode);
            if (dipDiseaseInfo != null) {//如果核心病种存在
                BeanUtils.copyProperties(dipDiseaseInfo, homePageDipLotInfo);
                //剔除diagTypeName影响
                homePageDipLotInfo.setDiagTypeName(null);
                homePageDipLotInfo.setLevelRw(new BigDecimal(dipDiseaseInfo.getCorrected_score()));
                //设置核心病种
                homePageDipLotInfo.setBasicFlag(0);
            } else {
                //综合病种存在进入综合
                dipDiseaseInfo = dipCompreDiseaseInfoService.judegeByPatientCode(patientInformationCode);
                if (dipDiseaseInfo != null) {
                    BeanUtils.copyProperties(dipDiseaseInfo, homePageDipLotInfo);
                    homePageDipLotInfo.setLevelRw(new BigDecimal(dipDiseaseInfo.getCorrected_score()));
                    homePageDipLotInfo.setDiagTypeName(null);
                    homePageDipLotInfo.setBasicFlag(1);
                } else {
                    homePageDipLotInfo.setDipDiseCode(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                    homePageDipLotInfo.setDipDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                }
            }
        } else {
            //使用DRG分组器
            PatientInfo patientInfo = medicalHomePageVo.getPatientInfo();
            Long medicalHomePageId = medicalHomePageVo.getMedicalHomePageId();
            //todo 未找到新生儿体重信息，先使用库中信息
            MdedrecordsBabyInfo mdedrecordsBabyInfo = new MdedrecordsBabyInfo();
            mdedrecordsBabyInfo.setMedicalHomePageId(medicalHomePageId);
            mdedrecordsBabyInfo = mdedrecordsBabyInfoService.selectMdedrecordsBabyInfoList(mdedrecordsBabyInfo).get(0);
            //处理新生儿体重信息
            Long nwbAdmWt = mdedrecordsBabyInfo.getNwbAdmWt();
            Integer nwbAdmWtInt = 0;
            if (nwbAdmWt != null) {
                nwbAdmWtInt = nwbAdmWt.intValue();
            }
            String gender = patientInfo.getGender();
            int sex = 1;
            if (gender.equals("女")) {
                sex = 2;
            } else if (gender.equals("未知")) {
                throw new RuntimeException("未知性别，不可使用DRG分组器");
            }
            //ageDays默认为0
            String ageDays = patientInfo.getAgeDays();
            if (ageDays == null) {
                ageDays = "0";
            }
            String age = patientInfo.getAge();
            if (age == null) {
                age = "0";
            }
            //todo 写死了歧义开启
            Data data = drgController.intoDrgGroup(String.valueOf(diagAndOpers.get("mainDiagCode")), (List<String>) (diagAndOpers.get("otherDiagCodes")), String.valueOf(diagAndOpers.get("mainOperationCode")), (List<String>) (diagAndOpers.get("otherOperationCodes")), sex, nwbAdmWtInt, Integer.parseInt(age), Integer.parseInt(ageDays), true);
            //替换成临汾版本
            String regionCode = regionDiseaseRelService.selectregionCodeBySysCode(data.drg_group);
            homePageDrgLotInfo.setDrgDiseCode(String.valueOf(regionCode));
        }
        //通过基金类型中的结算方式code获取到对应的分组类型配置
        List<GrouperCalcInfo> grouperCalcInfos = grouperCalcInfoService.selectGroupBySettleCode(funcTypeDict.getSettleCode());
        //根据基金类型和结算方式获取点值费率
        SettleRatioDict settleRatioDict = settleRatioDictService.querySettleRatioByFuncType(funcTypeDict);
        //获取到费用
        //ListFee totalAmount = listFeeService.selectListFeeByItemId(medicalHomePageVo.getAdmissionNo(), "FJ01");
        ListFees totalAmount = listFeesService.getTotalAmount(medicalHomePageVo.getAdmissionNo());
        this.addDIPDRGMsg(homePageDipLotInfo, homePageDrgLotInfo, medicalHomePageVo, diagAndOpers, funcTypeDict, insuranceTypeDict, null);
        //todo 判断分类类型
        if (StringUtils.isNotEmpty(homePageDipLotInfo.getDipDiseCode())) {
            //获取到住院总费用
            homePageDipLotInfo.setTotalAmount(totalAmount.getCosts());
            //DIP分值法
            LocalDiseaseDict localDiseaseDict = localDiseaseDictService.selectLocalDiseaseDictByDataType(homePageDipLotInfo.getDipDiseCode(), funcTypeDict.getSettleName(), "100");
            if (localDiseaseDict != null) {
                //添加localDisease对应信息
                this.addDIPDRGMsg(homePageDipLotInfo, null, null, null, null, null, localDiseaseDict);
                //dip分值法计算类型信息
                //判断分组
                if (homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                    homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                } else {
                    BigDecimal hospitalTime = null;
                    BigDecimal avgDay = null;
                    if (medicalHomePageVo.getHospitalTime() != null) {
                        hospitalTime = new BigDecimal(medicalHomePageVo.getHospitalTime());
                    }
                    if (localDiseaseDict.getHospDayAv() != null) {
                        avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                    }
                    //获取到支付标准
                    BigDecimal payLevel = homePageDipLotInfo.getPayLevel();
                    //判断超长住院
                    if (medicalHomePageVo.getHospitalTime() != null) {
                        if (medicalHomePageVo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                            homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                            homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                        }
                    }
                    Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getCalcWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                    // Boolean lowFlag = isDIPDRGCountLow(totalAmount.getCosts(), payLevel, grouperCalcInfos);
                    if (lowFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                    }
                    Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, homePageDipLotInfo.getBottomRateLevel(), homePageDipLotInfo.getTopRateLevel(), grouperCalcInfos);
                    if (normalFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                    }
                    //DIP分值法判断高倍率信息
                    // Boolean highFlag = isDIPHigh(payLevel, totalAmount.getCosts(), grouperCalcInfos);
                    Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getCalcWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                    if (highFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                    }
                    //判断按实际项目支付
                    Boolean actualFlag = isActualFlag(homePageDipLotInfo.getSettCode(), homePageDipLotInfo.getDipDiseCode());
                    if (actualFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                    }
                    //空组判断
                    if (StringUtils.isEmpty(homePageDipLotInfo.getDiagType())) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                    }
                }
                if (!homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    //获取结算信息
                    SettleDict settleDict = settleDictService.selectSettleDictBySettleCodeAndSettleType(homePageDipLotInfo.getSettCode(), homePageDipLotInfo.getDiagType());
                    //计算rw结果
                    //BigDecimal rwResult = calculateRwResult(rwList, localDiseaseDict.getCalcWeight(), medicalHomePageVo.getTotalAmount(), homePageDipLotInfo.getPayLevel());
                    HashMap<String, String> param = new HashMap<>();
                    param.put("payLevel", String.valueOf(homePageDipLotInfo.getPayLevel()));
                    param.put("differCoefficient", String.valueOf(localDiseaseDict.getDiffRatio()));
                    param.put("settleRatio", String.valueOf(settleRatioDict.getSettleRatio()));
                    param.put("itemAllFee", String.valueOf(totalAmount.getCosts()));
                    param.put("DIPDiseaseScore", String.valueOf(homePageDipLotInfo.getLevelRw()));
                    param.put("isDefault", "N");
                    param.put("settleTypeCode", String.valueOf(homePageDipLotInfo.getDiagType()));
                    param.put("settleCode", String.valueOf(settleDict.getSettleCode()));
                    BigDecimal rwResult = settleDictService.getSettleScore(param);
                    //添加结算rw
                    homePageDipLotInfo.setSettleRw(rwResult);
                    param.put("DIPSettleScore", String.valueOf(rwResult));
                    BigDecimal stResult = settleDictService.getSettleFee(param);
                    homePageDipLotInfo.setSettleLevel(stResult);
                }
            }
            //补偿00入组代码
            if (homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                homePageDipLotInfo.setDipDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
            }
            //添加记录时间
            homePageDipLotInfo.setCreateDate(new Date());
            homePageDipLotInfo.setUpdateDate(new Date());
            //添加统筹基金信息
            if (type.equals(BusiConstants.SYSTEM_SETTLE)) {
                homePageDipLotInfoService.addIncomes(homePageDipLotInfo);
            }
            return homePageDipLotInfo;
        } else if (StringUtils.isNotEmpty(homePageDrgLotInfo.getDrgDiseCode())) {
            homePageDrgLotInfo.setTotalAmount(totalAmount.getCosts());
            LocalDiseaseDict localDiseaseDict = localDiseaseDictService.selectLocalDiseaseDictByDataType(homePageDrgLotInfo.getDrgDiseCode(), funcTypeDict.getSettleName(), "1000");
            //添加localDisease对应信息
            this.addDIPDRGMsg(null, homePageDrgLotInfo, null, null, null, null, localDiseaseDict);
            if (localDiseaseDict != null) {
                if (funcTypeDict.getSettleCode().equals(BusiConstants.SETTLE_CODE_DRGW)) {
                    //DRG权重法计算类型信息
                    if (homePageDrgLotInfo.getDrgDiseCode().substring(homePageDrgLotInfo.getDrgDiseCode().length() - 2).equalsIgnoreCase(BusiConstants.SETTLE_TYPE_CODE_QY)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_QY);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_QY_NAME);
                    } else if (homePageDrgLotInfo.getDrgDiseCode().equalsIgnoreCase(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                    } else {
                        BigDecimal hospitalTime = null;
                        BigDecimal avgDay = null;
                        if (medicalHomePageVo.getHospitalTime() != null) {
                            hospitalTime = new BigDecimal(medicalHomePageVo.getHospitalTime());
                        }
                        if (localDiseaseDict.getHospDayAv() != null) {
                            avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                        }
                        //获取到支付标准
                        BigDecimal payLevel = homePageDrgLotInfo.getPayLevel();

                        //判断超长住院
                        if (medicalHomePageVo.getHospitalTime() != null) {
                            if (medicalHomePageVo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                            }
                        }
                        //打开使用权重
                        //Boolean lowFlag = isDRGWeightLow(localDiseaseDict.getDzWeight(), totalAmount.getCosts(), payLevel, grouperCalcInfos);
                        Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                        if (lowFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                        }
                        Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, homePageDrgLotInfo.getBottomRateLevel(), homePageDrgLotInfo.getTopRateLevel(), grouperCalcInfos);
                        if (normalFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                        }
                        //DRG权重法判断高倍率信息
                        Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                        //  Boolean highFlag = isDRGHigh(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), grouperCalcInfos);
                        if (highFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                        }
                        //判断按实际项目支付
                        Boolean actualFlag = isActualFlag(homePageDipLotInfo.getSettCode(), homePageDipLotInfo.getDipDiseCode());
                        if (actualFlag) {
                            homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                            homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                        }
                        //空组判断
                        if (StringUtils.isEmpty(homePageDipLotInfo.getDiagType())) {
                            homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                            homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                        }
                    }
                } else {
                    //DRG点数法计算类型信息
                    if (homePageDrgLotInfo.getDrgDiseCode().substring(homePageDrgLotInfo.getDrgDiseCode().length() - 2).equalsIgnoreCase(BusiConstants.SETTLE_TYPE_CODE_QY)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_QY);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_QY_NAME);
                    } else if (homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                    } else {
                        BigDecimal hospitalTime = null;
                        BigDecimal avgDay = null;
                        if (medicalHomePageVo.getHospitalTime() != null) {
                            hospitalTime = new BigDecimal(medicalHomePageVo.getHospitalTime());
                        }
                        if (localDiseaseDict.getHospDayAv() != null) {
                            avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                        }
                        //获取到支付标准
                        BigDecimal payLevel = homePageDrgLotInfo.getPayLevel();
                        //判断超长住院
                        if (medicalHomePageVo.getHospitalTime() != null) {
                            if (medicalHomePageVo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                            }
                        }
                        //  Boolean lowFlag = isDIPDRGCountLow(totalAmount.getCosts(), payLevel, grouperCalcInfos);
                        Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                        if (lowFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                        }
                        Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, homePageDrgLotInfo.getBottomRateLevel(), homePageDrgLotInfo.getTopRateLevel(), grouperCalcInfos);
                        if (normalFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                        }
                        //DIP分值法判断高倍率信息
                        //  Boolean highFlag = isDRGHigh(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), grouperCalcInfos);
                        Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                        if (highFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                        }
                        //判断按实际项目支付
                        Boolean actualFlag = isActualFlag(homePageDipLotInfo.getSettCode(), homePageDipLotInfo.getDipDiseCode());
                        if (actualFlag) {
                            homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                            homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                        }
                        //空组判断
                        if (StringUtils.isEmpty(homePageDipLotInfo.getDiagType())) {
                            homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                            homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                        }
                    }
                }
                if (!homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    //获取结算信息
                    SettleDict settleDict = settleDictService.selectSettleDictBySettleCodeAndSettleType(homePageDrgLotInfo.getSettCode(), homePageDrgLotInfo.getDiagType());
                    //计算rw结果
                    HashMap<String, String> param = new HashMap<>();
                    param.put("payLevel", String.valueOf(homePageDrgLotInfo.getPayLevel()));
                    param.put("differCoefficient", String.valueOf(localDiseaseDict.getDiffRatio()));
                    param.put("settleRatio", String.valueOf(settleRatioDict.getSettleRatio()));
                    param.put("itemAllFee", String.valueOf(totalAmount.getCosts()));
                    param.put("isDefault", "N");
                    param.put("settleTypeCode", String.valueOf(homePageDrgLotInfo.getDiagType()));
                    param.put("settleCode", String.valueOf(settleDict.getSettleCode()));

                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGW_NAME)) {
                        param.put("DRGDiseaseWeight", String.valueOf(localDiseaseDict.getDzWeight()));
                    }
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGC_NAME)) {
                        param.put("DRGDiseaseScore", String.valueOf(localDiseaseDict.getBasisPoint()));
                    }
                    BigDecimal rwResult = settleDictService.getSettleScore(param);
                    //添加标准rw
                    homePageDrgLotInfo.setSettleRw(rwResult);
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGW_NAME)) {
                        param.put("DRGSettleWeight", String.valueOf(rwResult));
                    }
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGC_NAME)) {
                        param.put("DRGSettleScore", String.valueOf(rwResult));
                    }
                    BigDecimal stResult = settleDictService.getSettleFee(param);
                    homePageDrgLotInfo.setSettleLevel(stResult);
                }
            }
            //补偿00入组代码
            if (homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                homePageDrgLotInfo.setDrgDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
            }
            //添加Drg结果信息
            homePageDrgLotInfo.setCreateDate(new Date());
            homePageDrgLotInfo.setUpdateDate(new Date());
            //添加Income信息
            if (type.equals(BusiConstants.SYSTEM_SETTLE)) {
                homePageDrgLotInfoService.addIncomes(homePageDrgLotInfo);
            }
            HomePageDipLotInfo homePageDipLotInfo1 = new HomePageDipLotInfo();
            BeanUtils.copyProperties(homePageDrgLotInfo, homePageDipLotInfo1);
            homePageDipLotInfo1.setDipDiseCode(homePageDrgLotInfo.getDrgDiseCode());
            homePageDipLotInfo1.setDipDiseName(homePageDrgLotInfo.getDrgDiseName());
            return homePageDipLotInfo1;
        } else {
            return null;
        }
    }

    @Override
    @Transactional
    public void intoDrgDipBymedicalHomePageIdAndAsmission(String dataKey) {
        String[] split = dataKey.split(",");
        MedicalHomePageVo medicalHomePageVo = new MedicalHomePageVo();
        try {
            //获取准备数据
            medicalHomePageVo = medicalHomePageService.selectDipDrgPrepare(split[0], split[1]);
            this.judgeByDrgDip(medicalHomePageVo, Integer.parseInt(split[3]));
        } catch (Exception e) {
            e.printStackTrace();
            HomePageDipLotHis homePageDipLotHis = new HomePageDipLotHis();
            homePageDipLotHis.setAdmissionNo(medicalHomePageVo.getAdmissionNo());
            homePageDipLotHis.setPatientName(medicalHomePageVo.getPatientName());
            homePageDipLotHis.setMedicalHomePageId(medicalHomePageVo.getMedicalHomePageId());
            homePageDipLotHis.setDipDiseName(e.getMessage());
            homePageDipLotHis.setStatusCd(Integer.valueOf(BusiConstants.GROUP_TYPE_ERROR_CODE));
            homePageDipLotHisService.insertHomePageDipLotHis(homePageDipLotHis);
        }
    }

    @Override
    @Transactional
    public InvokeGroupResult getGroup(OriginGroupData originGroupData) {
        //todo 记录流水
        InvokeGroupResult result = new InvokeGroupResult();
        result = dipDiseaseInfoService.judgeByDrgDipForInvoke(originGroupData);
        String msg = "";
        try {
            msg = JSONUtil.toJson(result);
        } catch (IOException e) {
            e.printStackTrace();
        }
        interLogService.dealInterLog(originGroupData, msg, 2000);
        return result;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public InvokeGroupResult judgeByDrgDipForInvoke(OriginGroupData originGroupData) {
        InvokeGroupResult invokeGroupResult = new InvokeGroupResult();
        OriginPatientInfo patientInfo = originGroupData.getPatientInfo();
        Integer medicalType = originGroupData.getMedicalType();
        if (!(BusiConstants.SYSTEM_HOMEPAGE.equals(medicalType) || BusiConstants.SYSTEM_SETTLE.equals(medicalType))) {
            throw new RuntimeException("请正确选择病例类型,1000清单;2000首页");
        }
        if (ObjectUtils.isEmpty(patientInfo)) {
            throw new RuntimeException("请传递病例基础信息");
        }
        // 记录新结果
        this.addGroupResult(invokeGroupResult);
        //获取医保类型
        String insuranceTypeCode = patientInfo.getInsuranceTypeCode();
        if (ObjectUtils.isEmpty(insuranceTypeCode)) {
            throw new RuntimeException("病例医保类型为空,请检查");
        }
        InsuranceTypeDict insuranceTypeDict = insuranceTypeDictService.selectInsuranceTypeByName(insuranceTypeCode);

        //获取到主诊断编码/名称、其他诊断编码集合,主手术编码/名称、其他手术编码集合
        Map<String, Object> diagAndOpers = this.selectDiagAndOperInvokeUse(originGroupData);
        //优化后基金的查询
        FuncTypeDict funcTypeDict = insuranceTypeDictService.selectFuncByInsurAndUnsInvokeUse(insuranceTypeDict, originGroupData);
        //定义两个结果
        HomePageDipLotInfo homePageDipLotInfo = new HomePageDipLotInfo();
        HomePageDrgLotInfo homePageDrgLotInfo = new HomePageDrgLotInfo();
        //添加DIP/DRG基本信息

        //获取到费用
        ListFee totalAmount = new ListFee();
        Long totalAmountLong = originGroupData.getListFee().getTotalAmount();
        if (totalAmountLong == null) {
            throw new RuntimeException("病例总费用不可为空");
        }
        //  this.addDIPDRGMsgInvokeUse(homePageDipLotInfo, homePageDrgLotInfo, originGroupData, diagAndOpers, funcTypeDict, insuranceTypeDict, null, invokeGroupResult);

        if (funcTypeDict.getSettleCode().equals(BusiConstants.SETTLE_CODE_DIPS)) {
            //调用dip分组器进行计算
            //截取主诊编码诊断亚目
            String mainDiagCodeSub = (String.valueOf(diagAndOpers.get("mainDiagCode")).contains(".") ? String.valueOf(diagAndOpers.get("mainDiagCode")).substring(0, 5) : String.valueOf(diagAndOpers.get("mainDiagCode")).substring(0, 4));
            //合并关键信息
            String patientInformationCode = mainDiagCodeSub;
            //合并主要手术和其他手术
            List<OriginOtherOper> allOpers = this.concatMainOperAndOther(originGroupData.getOperation());
            for (OriginOtherOper originOtherOper : allOpers) {
                patientInformationCode = patientInformationCode + "+" + originOtherOper.getOperCode();
            }
            //进行核心病种的判断
            DipDiseaseInfo dipDiseaseInfo = this.judgeByPatientCode(patientInformationCode);
            if (dipDiseaseInfo != null) {//如果核心病种存在
//                BeanUtils.copyProperties(dipDiseaseInfo, homePageDipLotInfo);
//                //剔除diagTypeName影响
//                homePageDipLotInfo.setDiagTypeName(null);
                homePageDipLotInfo.setDipDiseCode(dipDiseaseInfo.getDipDiseCode());
                homePageDipLotInfo.setDipDiseName(dipDiseaseInfo.getDipDiseName());

                homePageDipLotInfo.setLevelRw(new BigDecimal(dipDiseaseInfo.getCorrected_score()));
                //设置核心病种
                homePageDipLotInfo.setBasicFlag(0);
            } else {
                //综合病种存在进入综合
                dipDiseaseInfo = dipCompreDiseaseInfoService.judegeByPatientCode(patientInformationCode);
                if (dipDiseaseInfo != null) {
                    // BeanUtils.copyProperties(dipDiseaseInfo, homePageDipLotInfo);
                    // homePageDipLotInfo.setDiagTypeName(null);
                    homePageDipLotInfo.setDipDiseCode(dipDiseaseInfo.getDipDiseCode());
                    homePageDipLotInfo.setDipDiseName(dipDiseaseInfo.getDipDiseName());
                    homePageDipLotInfo.setLevelRw(new BigDecimal(dipDiseaseInfo.getCorrected_score()));

                    homePageDipLotInfo.setBasicFlag(1);
                } else {
                    homePageDipLotInfo.setDipDiseCode("");
                    homePageDipLotInfo.setDipDiseName("");
                }
            }
        } else {
            //使用DRG分组器
            //处理新生儿体重信息
            Integer nwbAdmWt = patientInfo.getNewbornWeight();
            Integer nwbAdmWtInt = 0;
            if (nwbAdmWt != null) {
                nwbAdmWtInt = nwbAdmWt.intValue();
            }
            String gender = patientInfo.getPatientGender();
            if (StringUtils.isEmpty(gender)) {
                throw new RuntimeException("性别不可为空,请检查");
            } else if (!(("0".equals(gender)) || ("1".equals(gender)) || ("2".equals(gender)) || ("9".equals(gender)))) {
                throw new RuntimeException("性别不在值域范围,请检查");
            } else if ("0".equals(gender) || "9".equals(gender)) {
                throw new RuntimeException("未知性别，不可使用DRG分组器");
            }
            //ageDays默认为0
            Integer ageDays = patientInfo.getAgeDays();
            if (ageDays == null) {
                ageDays = 0;
            }
            Integer age = patientInfo.getAge();
            if (age == null) {
                throw new RuntimeException("年龄不可为空,请检查");
            }
            //配置文件修改开启
            //新版调用
            Data data = drgController.intoDrgGroup(String.valueOf(diagAndOpers.get("mainDiagCode")), (List<String>) (diagAndOpers.get("otherDiagCodes")), String.valueOf(diagAndOpers.get("mainOperationCode")), (List<String>) (diagAndOpers.get("otherOperationCodes")), Integer.parseInt(gender), nwbAdmWtInt, age, ageDays, BusiConstants.GROUP_DRG_QY_SWITCH);
            //老版本调用
            // Data data = drgController.intoDrgGroupOld(String.valueOf(diagAndOpers.get("mainDiagCode")), (List<String>) (diagAndOpers.get("otherDiagCodes")), String.valueOf(diagAndOpers.get("mainOperationCode")), (List<String>) (diagAndOpers.get("otherOperationCodes")), sex, nwbAdmWtInt, Integer.parseInt(age), Integer.parseInt(ageDays), true);
            //替换成临汾版本
            String regionCode = regionDiseaseRelService.selectregionCodeBySysCode(data.drg_group);
            homePageDrgLotInfo.setDrgDiseCode(String.valueOf(regionCode));
        }
        //通过基金类型中的结算方式code获取到对应的分组类型配置
        List<GrouperCalcInfo> grouperCalcInfos = grouperCalcInfoService.selectGroupBySettleCode(funcTypeDict.getSettleCode());
        //根据基金类型和结算方式获取点值费率
        SettleRatioDict settleRatioDict = settleRatioDictService.querySettleRatioByFuncType(funcTypeDict);

        totalAmount.setCosts(dealLongToDec(totalAmountLong, 100));

        this.addDIPDRGMsgInvokeUse(homePageDipLotInfo, homePageDrgLotInfo, originGroupData, diagAndOpers, funcTypeDict, insuranceTypeDict, null, invokeGroupResult);
        //todo 判断分类类型
        if (StringUtils.isNotEmpty(homePageDipLotInfo.getDipDiseCode())) {
            //获取到住院总费用
            homePageDipLotInfo.setTotalAmount(totalAmount.getCosts());
            //DIP分值法
            LocalDiseaseDict localDiseaseDict = localDiseaseDictService.selectLocalDiseaseDictByDataType(homePageDipLotInfo.getDipDiseCode(), funcTypeDict.getSettleName(), "100");

            if (localDiseaseDict != null) {
                //添加localDisease对应信息
                this.addDIPDRGMsgInvokeUse(homePageDipLotInfo, null, originGroupData, null, null, null, localDiseaseDict, invokeGroupResult);
                //dip分值法计算类型信息
                //判断分组
                if (homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                    homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                } else {
                    //获取到支付标准
                    BigDecimal payLevel = localDiseaseDict.getPayLevel();
                    //判断超长住院
                    if (patientInfo.getHospitalTime() != null) {
                        if (patientInfo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                            homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                            homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                        }
                    }
                    //Boolean lowFlag = isDIPDRGCountLow(totalAmount.getCosts(), payLevel, grouperCalcInfos);
                    BigDecimal hospitalTime = null;
                    BigDecimal avgDay = null;
                    if (patientInfo.getHospitalTime() != null) {
                        hospitalTime = new BigDecimal(patientInfo.getHospitalTime());
                    }
                    if (localDiseaseDict.getHospDayAv() != null) {
                        avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                    }
                    Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getCalcWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                    if (lowFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                    }
                    Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, localDiseaseDict.getBottomRateLevel(), localDiseaseDict.getTopRateLevel(), grouperCalcInfos);
                    if (normalFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                    }
                    //DIP分值法判断高倍率信息
                    //Boolean highFlag = isDIPHigh(payLevel, totalAmount.getCosts(), grouperCalcInfos);
                    Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getCalcWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                    if (highFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                    }
                    //判断按实际项目支付
                    Boolean actualFlag = isActualFlag(homePageDipLotInfo.getSettCode(), homePageDipLotInfo.getDipDiseCode());
                    if (actualFlag) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                    }
                    //空组判断
                    if (StringUtils.isEmpty(homePageDipLotInfo.getDiagType())) {
                        homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                        homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                    }
                }
                if (!homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    //获取结算信息
                    this.addDIPDRGMsgInvokeUse(homePageDipLotInfo, null, originGroupData, null, null, null, localDiseaseDict, invokeGroupResult);

                    SettleDict settleDict = settleDictService.selectSettleDictBySettleCodeAndSettleType(funcTypeDict.getSettleCode(), homePageDipLotInfo.getDiagType());
                    //计算rw结果
                    //BigDecimal rwResult = calculateRwResult(rwList, localDiseaseDict.getCalcWeight(), medicalHomePageVo.getTotalAmount(), homePageDipLotInfo.getPayLevel());
                    HashMap<String, String> param = new HashMap<>();
                    param.put("payLevel", String.valueOf(localDiseaseDict.getPayLevel()));
                    param.put("differCoefficient", String.valueOf(localDiseaseDict.getDiffRatio()));
                    param.put("settleRatio", String.valueOf(settleRatioDict.getSettleRatio()));
                    param.put("itemAllFee", String.valueOf(totalAmount.getCosts()));
                    param.put("DIPDiseaseScore", String.valueOf(localDiseaseDict.getCalcWeight()));
                    param.put("isDefault", "N");
                    param.put("settleTypeCode", String.valueOf(homePageDipLotInfo.getDiagType()));
                    param.put("settleCode", String.valueOf(settleDict.getSettleCode()));
                    BigDecimal rwResult = settleDictService.getSettleScore(param);
                    //添加结算rw
                    homePageDipLotInfo.setSettleRw(rwResult);
                    param.put("DIPSettleScore", String.valueOf(rwResult));
                    BigDecimal stResult = settleDictService.getSettleFee(param);
                    homePageDipLotInfo.setSettleLevel(stResult);
                }
            }
            //补偿00入组代码
            if (homePageDipLotInfo.getDipDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                homePageDipLotInfo.setDipDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                homePageDipLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                homePageDipLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
            }
            //添加记录时间
            homePageDipLotInfo.setCreateDate(new Date());
            homePageDipLotInfo.setUpdateDate(new Date());
            //添加统筹基金信息(只有清单会使用到统筹部分)
            if (originGroupData.getMedicalType().equals(BusiConstants.SYSTEM_SETTLE)) {
                homePageDipLotInfoService.addIncomesInvokeUse(homePageDipLotInfo, originGroupData);
            }
            this.addDIPDRGMsgInvokeUse(homePageDipLotInfo, null, originGroupData, null, null, null, localDiseaseDict, invokeGroupResult);
            return invokeGroupResult;
        } else if (StringUtils.isNotEmpty(homePageDrgLotInfo.getDrgDiseCode())) {
            homePageDrgLotInfo.setTotalAmount(totalAmount.getCosts());
            LocalDiseaseDict localDiseaseDict = localDiseaseDictService.selectLocalDiseaseDictByDataType(homePageDrgLotInfo.getDrgDiseCode(), funcTypeDict.getSettleName(), "1000");
            //添加localDisease对应信息
            this.addDIPDRGMsgInvokeUse(null, homePageDrgLotInfo, originGroupData, null, null, null, localDiseaseDict, invokeGroupResult);

            if (localDiseaseDict != null) {
                if (funcTypeDict.getSettleCode().equals(BusiConstants.SETTLE_CODE_DRGW)) {
                    //DRG权重法计算类型信息
                    if (homePageDrgLotInfo.getDrgDiseCode().substring(homePageDrgLotInfo.getDrgDiseCode().length() - 2).equalsIgnoreCase(BusiConstants.SETTLE_TYPE_CODE_QY)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_QY);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_QY_NAME);
                    } else if (homePageDrgLotInfo.getDrgDiseCode().equalsIgnoreCase(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                    } else {
                        //获取到支付标准
                        BigDecimal payLevel = homePageDrgLotInfo.getPayLevel();
                        //判断超长住院
                        if (patientInfo.getHospitalTime() != null) {
                            if (patientInfo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                            }
                        }
                        BigDecimal hospitalTime = null;
                        BigDecimal avgDay = null;
                        if (patientInfo.getHospitalTime() != null) {
                            hospitalTime = new BigDecimal(patientInfo.getHospitalTime());
                        }
                        if (localDiseaseDict.getHospDayAv() != null) {
                            avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                        }
                        //使用权重
                        // Boolean lowFlag = isDRGWeightLow(localDiseaseDict.getDzWeight(), totalAmount.getCosts(), payLevel, grouperCalcInfos);
                        Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                        if (lowFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                        }
                        Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, localDiseaseDict.getBottomRateLevel(), localDiseaseDict.getTopRateLevel(), grouperCalcInfos);
                        if (normalFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                        }
                        //DRG权重法判断高倍率信息
                        Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                        //Boolean highFlag = isDRGHigh(localDiseaseDict.getDzWeight(), payLevel, totalAmount.getCosts(), grouperCalcInfos);
                        if (highFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                        }
                        //判断按实际项目支付
                        Boolean actualFlag = isActualFlag(homePageDrgLotInfo.getSettCode(), homePageDrgLotInfo.getDrgDiseCode());
                        if (actualFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                        }
                        //空组判断
                        if (StringUtils.isEmpty(homePageDrgLotInfo.getDiagType())) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                        }
                    }
                } else {
                    //DRG点数法计算类型信息
                    if (homePageDrgLotInfo.getDrgDiseCode().substring(homePageDrgLotInfo.getDrgDiseCode().length() - 2).equalsIgnoreCase(BusiConstants.SETTLE_TYPE_CODE_QY)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_QY);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_QY_NAME);
                    } else if (homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                        homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                        homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                    } else {
                        BigDecimal hospitalTime = null;
                        BigDecimal avgDay = null;
                        if (patientInfo.getHospitalTime() != null) {
                            hospitalTime = new BigDecimal(patientInfo.getHospitalTime());
                        }
                        if (localDiseaseDict.getHospDayAv() != null) {
                            avgDay = new BigDecimal(String.valueOf(localDiseaseDict.getHospDayAv()));
                        }

                        //获取到支付标准
                        BigDecimal payLevel = homePageDrgLotInfo.getPayLevel();
                        //判断超长住院
                        if (patientInfo.getHospitalTime() != null) {
                            if (patientInfo.getHospitalTime() > grouperCalcInfos.get(0).getOverLengthDay()) {
                                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_LONG);
                                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_LONG_NAME);
                            }
                        }
                        //Boolean lowFlag = isDIPDRGCountLow(totalAmount.getCosts(), payLevel, grouperCalcInfos);
                        Boolean lowFlag = isDIPDRGHighLowNew(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "low");
                        if (lowFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_L);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_L_NAME);
                        }
                        Boolean normalFlag = isNormal(totalAmount.getCosts(), payLevel, localDiseaseDict.getBottomRateLevel(), localDiseaseDict.getTopRateLevel(), grouperCalcInfos);
                        if (normalFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_M);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_M_NAME);
                        }
                        //DIP分值法判断高倍率信息
                        //Boolean highFlag = isDRGHigh(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), grouperCalcInfos);
                        Boolean highFlag = isDIPDRGHighLowNew(localDiseaseDict.getBasisPoint(), payLevel, totalAmount.getCosts(), hospitalTime, avgDay, grouperCalcInfos, "high");
                        if (highFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_CODE_H);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_CODE_H_NAME);
                        }
                        //判断按实际项目支付
                        Boolean actualFlag = isActualFlag(homePageDrgLotInfo.getSettCode(), homePageDrgLotInfo.getDrgDiseCode());
                        if (actualFlag) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY_NAME);
                        }
                        //空组判断
                        if (StringUtils.isEmpty(homePageDrgLotInfo.getDiagType())) {
                            homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NOTHING);
                            homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NOTHING_NAME);
                        }
                    }
                }
                if (!homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                    //获取结算信息
                    this.addDIPDRGMsgInvokeUse(homePageDipLotInfo, null, originGroupData, null, null, null, localDiseaseDict, invokeGroupResult);

                    SettleDict settleDict = settleDictService.selectSettleDictBySettleCodeAndSettleType(funcTypeDict.getSettleCode(), homePageDrgLotInfo.getDiagType());
                    //计算rw结果
                    HashMap<String, String> param = new HashMap<>();
                    param.put("payLevel", String.valueOf(localDiseaseDict.getPayLevel()));
                    param.put("differCoefficient", String.valueOf(localDiseaseDict.getDiffRatio()));
                    param.put("settleRatio", String.valueOf(settleRatioDict.getSettleRatio()));
                    param.put("itemAllFee", String.valueOf(totalAmount.getCosts()));
                    param.put("isDefault", "N");
                    param.put("settleTypeCode", String.valueOf(homePageDrgLotInfo.getDiagType()));
                    param.put("settleCode", String.valueOf(settleDict.getSettleCode()));

                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGW_NAME)) {
                        param.put("DRGDiseaseWeight", String.valueOf(localDiseaseDict.getDzWeight()));
                    }
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGC_NAME)) {
                        param.put("DRGDiseaseScore", String.valueOf(localDiseaseDict.getBasisPoint()));
                    }
                    BigDecimal rwResult = settleDictService.getSettleScore(param);
                    //添加标准rw
                    homePageDrgLotInfo.setSettleRw(rwResult);
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGW_NAME)) {
                        param.put("DRGSettleWeight", String.valueOf(rwResult));
                    }
                    if (localDiseaseDict.getDataType().equals(BusiConstants.SETTLE_CODE_DRGC_NAME)) {
                        param.put("DRGSettleScore", String.valueOf(rwResult));
                    }
                    BigDecimal stResult = settleDictService.getSettleFee(param);
                    homePageDrgLotInfo.setSettleLevel(stResult);
                }
            }
            //补偿00入组代码
            if (homePageDrgLotInfo.getDrgDiseCode().equals(BusiConstants.SETTLE_TYPE_GROUP_NULL)) {
                homePageDrgLotInfo.setDrgDiseName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
                homePageDrgLotInfo.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_NULL);
                homePageDrgLotInfo.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_NULL_NAME);
            }
            //添加Drg结果信息
            homePageDrgLotInfo.setCreateDate(new Date());
            homePageDrgLotInfo.setUpdateDate(new Date());
            //添加Income信息（只有清单部分会使用到统筹部分）
            if (originGroupData.getMedicalType().equals(BusiConstants.SYSTEM_SETTLE)) {
                homePageDrgLotInfoService.addIncomesInvokeUse(homePageDrgLotInfo, originGroupData);
            }
            this.addDIPDRGMsgInvokeUse(null, homePageDrgLotInfo, originGroupData, null, null, null, localDiseaseDict, invokeGroupResult);
        }
        return invokeGroupResult;
    }

    @Override
    public List<String> selectFirstLevelDirectory(String settleType) {
        List<String> list = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            list = dipDiseaseInfoMapper.selectFirstLevelDirectory();
        } else if ("DRG".equals(settleType)) {
            list = drgAdrgMapper.selectFirstLevelDirectory();
        }
        return list;
    }

    @Override
    public List<String> selectSecondLevelDirectory(String settleType, String firstLevelCode) {
        List<String> list = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            list = dipDiseaseInfoMapper.selectSecondLevelDirectory(firstLevelCode);
        } else if ("DRG".equals(settleType)) {
            firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            list = drgAdrgMapper.selectSecondLevelDirectory(firstLevelCode);
        }
        return list;
    }

    @Override
    public List<String> selectThirdLevelDirectory(String settleType, String secondLevelCode) {
        List<String> list = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            list = dipDiseaseInfoMapper.selectThirdLevelDirectory(secondLevelCode);
        } else if ("DRG".equals(settleType)) {
            list = drgAdrgMapper.selectThirdLevelDirectory(secondLevelCode);
        }
        return list;
    }

    @Override
    public List<DiseaseStructureDisVo> selectDiseaseStructureDistribution(String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        List<DiseaseStructureDisVo> list = new ArrayList<>();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        List<String> codes = new ArrayList<>();
        Map<String, Integer> map = new HashMap<>();
        Integer medicalNum = 0;
        List<GroupEntryDisPo> groupEntryDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            groupEntryDisPos = medicalHomePageMapper.selectGroupEntryDisDip("", "", "", unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
            medicalNum = groupEntryDisPos.size();
            codes = dipDiseaseInfoMapper.selectSecondLevelDirectory("");
            for (String code : codes) {
                DiseaseStructureDisVo diseaseStructureDisVo = new DiseaseStructureDisVo();
                diseaseStructureDisVo.setFirstLevelCode(code);
                diseaseStructureDisVo.setFirstLevelNo(code.substring(code.length() - 1));
                list.add(diseaseStructureDisVo);
            }
            for (GroupEntryDisPo groupEntry : groupEntryDisPos) {
                String groupDiseCode = groupEntry.getGroupDiseCode();
                if (groupDiseCode != null) {
                    String code = groupDiseCode.split("\\.")[0];
                    map.merge(code, 1, Integer::sum);
                }
            }
            for (DiseaseStructureDisVo diseaseStructure : list) {
                String firstCode = diseaseStructure.getFirstLevelCode();
                Integer num = map.get(firstCode);
                if (num!=null&&medicalNum != 0) {
                    diseaseStructure.setDiseaseCoverage(NumberUtils.getFormatDouble((double) num / medicalNum));
                }
            }
        } else if ("DRG".equals(settleType)) {

            if (StringUtils.isNotEmpty(firstLevelCode)) {
                firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            }
            groupEntryDisPos = medicalHomePageMapper.selectGroupEntryDisDrg("", "", "", unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
            medicalNum = groupEntryDisPos.size();
            codes = drgAdrgMapper.selectFirstLevelDirectory();
            for (String code : codes) {
                DiseaseStructureDisVo diseaseStructureDisVo = new DiseaseStructureDisVo();
                diseaseStructureDisVo.setMDCCode(code);
                diseaseStructureDisVo.setMDCName(code);
                list.add(diseaseStructureDisVo);
            }
            for (GroupEntryDisPo groupEntry : groupEntryDisPos) {
                String groupDiseCode = groupEntry.getGroupDiseCode();
                if (groupDiseCode != null) {
                    char code = groupDiseCode.charAt(0);
                    map.merge("MDC" + code, 1, Integer::sum);
                }
            }
            for (DiseaseStructureDisVo diseaseStructure : list) {
                String firstCode = diseaseStructure.getMDCCode();
                Integer num = map.get(firstCode);
                if (num!=null&&medicalNum != 0) {
                    diseaseStructure.setDiseaseCoverage(NumberUtils.getFormatDouble((double) num / medicalNum));
                }
            }

        } else {
            throw new RuntimeException("结算方式类型错误");
        }

        return list;
    }

    /*合并主要手术和其他手术*/
    private List<OriginOtherOper> concatMainOperAndOther(OriginOperation originOperation) {
        List<OriginOtherOper> opers = new ArrayList<>();
        OriginOtherOper originOtherOper = new OriginOtherOper();
        if (StringUtils.isNotEmpty(originOperation.getMainOperCode())) {
            originOtherOper.setOperCode(originOperation.getMainOperCode());
            originOtherOper.setOperName(originOperation.getMainOperName());
            opers.add(originOtherOper);
            if (originOperation.getOtherOpers() != null) {
                opers.addAll(originOperation.getOtherOpers());
            }
        }
        return opers;
    }

    /*添加基础信息外部调用*/
    private void addDIPDRGMsgInvokeUse(HomePageDipLotInfo homePageDipLotInfo, HomePageDrgLotInfo homePageDrgLotInfo, OriginGroupData originGroupData, Map<String, Object> diagAndOpers, FuncTypeDict funcTypeDict, InsuranceTypeDict insuranceTypeDict, LocalDiseaseDict localDiseaseDict, InvokeGroupResult invokeGroupResult) {
        Integer medicalType = originGroupData.getMedicalType();
        if (BusiConstants.SYSTEM_HOMEPAGE.equals(medicalType)) {
            OriginPatientInfo patientInfo = originGroupData.getPatientInfo();
            InvokeHomepage invokeHomepage = new InvokeHomepage();
            if (invokeGroupResult.getHomepage() != null) {
                invokeHomepage = invokeGroupResult.getHomepage();
            }
            invokeHomepage.setTotalAmount(originGroupData.getListFee().getTotalAmount());
            invokeHomepage.setAdmissionNo(patientInfo.getAdmissionNo());
            invokeHomepage.setMedicalRecordId(patientInfo.getMedicalRecordId());
            invokeHomepage.setHospitalizedNo(patientInfo.getHospitalizedNo());
            invokeHomepage.setHospitalTime(patientInfo.getHospitalTime());
            invokeHomepage.setHospitalId(patientInfo.getHospitalId());
            if (homePageDipLotInfo != null) {
                invokeHomepage.setBasicFlag(homePageDipLotInfo.getBasicFlag());
                //暂时替换
                invokeHomepage.setCoreFlag(homePageDipLotInfo.getBasicFlag());
            }
            //invokeHomepage.setCoreFlag(Integer.valueOf(homePageDipLotInfo.getCoreFlag()));
            invokeHomepage.setHospitalName(patientInfo.getHospitalName());
            invokeHomepage.setTotalAmount(originGroupData.getListFee().getTotalAmount());
            invokeHomepage.setPatientId(patientInfo.getPatientId());
            invokeHomepage.setPatientIdno(patientInfo.getPatientIdno());
            invokeHomepage.setPatientName(patientInfo.getPatientName());
            invokeHomepage.setPatientGender(patientInfo.getPatientGender());
            invokeHomepage.setInBedNo(patientInfo.getInBedNo());
            invokeHomepage.setDataVersion(originGroupData.getDataVersion());
            invokeHomepage.setOutBedNo(patientInfo.getOutBedNo());
            invokeHomepage.setImdeptCode(patientInfo.getImdeptCode());
            invokeHomepage.setTransferdeptCode(patientInfo.getTransferdeptCode());
            invokeHomepage.setDeptCode(patientInfo.getDeptCode());
            invokeHomepage.setDoctorCode(patientInfo.getDoctorCode());
            invokeHomepage.setImdeptName(patientInfo.getImdeptName());
            invokeHomepage.setDeptName(patientInfo.getDeptName());
            invokeHomepage.setTransferdeptName(patientInfo.getTransferdeptName());
            invokeHomepage.setDoctorName(patientInfo.getDoctorName());
            invokeHomepage.setDoctorGroupCode(patientInfo.getDoctorGroupCode());
            invokeHomepage.setDoctorGroupName(patientInfo.getDoctorGroupName());
            if (homePageDipLotInfo != null) {
                invokeHomepage.setSettleRw(dealBigToLong(homePageDipLotInfo.getSettleRw(), 100));
                invokeHomepage.setSettleLevel(dealBigToLong(homePageDipLotInfo.getSettleLevel(), 100));
                invokeHomepage.setGroupDiseCode(homePageDipLotInfo.getDipDiseCode());
                invokeHomepage.setGroupDiseName(homePageDipLotInfo.getDipDiseName());
                invokeHomepage.setDiagType(homePageDipLotInfo.getDiagType());
                invokeHomepage.setDiagTypeName(homePageDipLotInfo.getDiagTypeName());
                if (StringUtils.isEmpty(homePageDipLotInfo.getDipDiseCode())) {
                    invokeHomepage.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_EMPTY);
                    invokeHomepage.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_EMPTY_NAME);
                }
            } else if (homePageDrgLotInfo != null) {
                invokeHomepage.setSettleRw(dealBigToLong(homePageDrgLotInfo.getSettleRw(), 100));
                invokeHomepage.setSettleLevel(dealBigToLong(homePageDrgLotInfo.getSettleLevel(), 100));
                invokeHomepage.setGroupDiseCode(homePageDrgLotInfo.getDrgDiseCode());
                invokeHomepage.setGroupDiseName(homePageDrgLotInfo.getDrgDiseName());
                invokeHomepage.setDiagType(homePageDrgLotInfo.getDiagType());
                invokeHomepage.setDiagTypeName(homePageDrgLotInfo.getDiagTypeName());
                if (StringUtils.isEmpty(homePageDrgLotInfo.getDrgDiseCode())) {
                    invokeHomepage.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_EMPTY);
                    invokeHomepage.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_EMPTY_NAME);
                }

            }
            invokeGroupResult.setHomepage(invokeHomepage);
        } else if (BusiConstants.SYSTEM_SETTLE.equals(medicalType)) {
            OriginPatientInfo patientInfo = originGroupData.getPatientInfo();
            InvokeSettle invokeSettle = new InvokeSettle();
            if (invokeGroupResult.getSettle() != null) {
                invokeSettle = invokeGroupResult.getSettle();
            }
            invokeSettle.setAdmissionNo(patientInfo.getAdmissionNo());
            invokeSettle.setMedicalRecordId(patientInfo.getMedicalRecordId());
            invokeSettle.setHospitalizedNo(patientInfo.getHospitalizedNo());
            invokeSettle.setHospitalId(patientInfo.getHospitalId());
            invokeSettle.setHospitalName(patientInfo.getHospitalName());
            invokeSettle.setHospitalTime(patientInfo.getHospitalTime());
            invokeSettle.setPatientId(patientInfo.getPatientId());
            if (homePageDipLotInfo != null) {
                invokeSettle.setBasicFlag(homePageDipLotInfo.getBasicFlag());
                //暂时替换
                invokeSettle.setCoreFlag(homePageDipLotInfo.getBasicFlag());
            }
            // invokeSettle.setCoreFlag(Integer.valueOf(homePageDipLotInfo.getCoreFlag()));
            invokeSettle.setPatientIdno(patientInfo.getPatientIdno());
            invokeSettle.setPatientName(patientInfo.getPatientName());
            invokeSettle.setTotalAmount(originGroupData.getListFee().getTotalAmount());
            invokeSettle.setPatientGender(patientInfo.getPatientGender());
            invokeSettle.setInBedNo(patientInfo.getInBedNo());
            invokeSettle.setOutBedNo(patientInfo.getOutBedNo());
            invokeSettle.setImdeptCode(patientInfo.getImdeptCode());
            invokeSettle.setTransferdeptCode(patientInfo.getTransferdeptCode());
            invokeSettle.setDataVersion(originGroupData.getDataVersion());
            invokeSettle.setDeptCode(patientInfo.getDeptCode());
            invokeSettle.setDoctorCode(patientInfo.getDoctorCode());
            invokeSettle.setImdeptName(patientInfo.getImdeptName());
            invokeSettle.setDeptName(patientInfo.getDeptName());
            invokeSettle.setTransferdeptName(patientInfo.getTransferdeptName());
            invokeSettle.setDoctorName(patientInfo.getDoctorName());
            invokeSettle.setDoctorGroupCode(patientInfo.getDoctorGroupCode());
            invokeSettle.setDoctorGroupName(patientInfo.getDoctorGroupName());
            if (homePageDipLotInfo != null) {
                invokeSettle.setSettleRw(dealBigToLong(homePageDipLotInfo.getSettleRw(), 100));
                invokeSettle.setSettleLevel(dealBigToLong(homePageDipLotInfo.getSettleLevel(), 100));
                invokeSettle.setGroupDiseCode(homePageDipLotInfo.getDipDiseCode());
                invokeSettle.setGroupDiseName(homePageDipLotInfo.getDipDiseName());
                invokeSettle.setDiagType(homePageDipLotInfo.getDiagType());
                invokeSettle.setDiagTypeName(homePageDipLotInfo.getDiagTypeName());
                if (StringUtils.isEmpty(homePageDipLotInfo.getDipDiseCode())) {
                    invokeSettle.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_EMPTY);
                    invokeSettle.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_EMPTY_NAME);
                }
                if (homePageDipLotInfo.getOldPoolOfIncome() != null) {
                    invokeSettle.setOldPoolOfIncome(dealBigToLong(homePageDipLotInfo.getOldPoolOfIncome(), 100));
                    invokeSettle.setPoolOfIncomeChange(dealBigToLong(homePageDipLotInfo.getPoolOfIncomeChange(), 100));
                    invokeSettle.setGroupPoolOfIncome(dealBigToLong(homePageDipLotInfo.getGroupPoolOfIncome(), 100));
                }
            } else if (homePageDrgLotInfo != null) {
                invokeSettle.setSettleRw(dealBigToLong(homePageDrgLotInfo.getSettleRw(), 100));
                invokeSettle.setSettleLevel(dealBigToLong(homePageDrgLotInfo.getSettleLevel(), 100));
                invokeSettle.setDiagType(homePageDrgLotInfo.getDiagType());
                invokeSettle.setDiagTypeName(homePageDrgLotInfo.getDiagTypeName());
                if (StringUtils.isEmpty(homePageDrgLotInfo.getDrgDiseCode())) {
                    invokeSettle.setDiagType(BusiConstants.SETTLE_TYPE_GROUP_EMPTY);
                    invokeSettle.setDiagTypeName(BusiConstants.SETTLE_TYPE_GROUP_EMPTY_NAME);
                }
                invokeSettle.setGroupDiseCode(homePageDrgLotInfo.getDrgDiseCode());
                invokeSettle.setGroupDiseName(homePageDrgLotInfo.getDrgDiseName());
                if (homePageDrgLotInfo.getOldPoolOfIncome() != null) {
                    invokeSettle.setOldPoolOfIncome(dealBigToLong(homePageDrgLotInfo.getOldPoolOfIncome(), 100));
                    invokeSettle.setPoolOfIncomeChange(dealBigToLong(homePageDrgLotInfo.getPoolOfIncomeChange(), 100));
                    invokeSettle.setGroupPoolOfIncome(dealBigToLong(homePageDrgLotInfo.getGroupPoolOfIncome(), 100));
                }
            }
            invokeGroupResult.setSettle(invokeSettle);
        }
        //添加诊断信息、操作信息
        if (diagAndOpers != null) {
            if (BusiConstants.SYSTEM_HOMEPAGE.equals(medicalType)) {
                InvokeHomepage homepage = invokeGroupResult.getHomepage();
                homepage.setMainDiagCode(String.valueOf(diagAndOpers.get("mainDiagCode")));
                homepage.setMainDiagName(String.valueOf(diagAndOpers.get("mainDiagName")));
                homepage.setMainOperCode((String.valueOf(diagAndOpers.get("mainOperationCode"))));
                homepage.setMainOperName((String.valueOf(diagAndOpers.get("mainOperationName"))));
                invokeGroupResult.setHomepage(homepage);
            } else if (BusiConstants.SYSTEM_SETTLE.equals(medicalType)) {
                InvokeSettle settle = invokeGroupResult.getSettle();
                settle.setMainDiagCode(String.valueOf(diagAndOpers.get("mainDiagCode")));
                settle.setMainDiagName(String.valueOf(diagAndOpers.get("mainDiagName")));
                settle.setMainOperCode((String.valueOf(diagAndOpers.get("mainOperationCode"))));
                settle.setMainOperName((String.valueOf(diagAndOpers.get("mainOperationName"))));
                invokeGroupResult.setSettle(settle);
            }
        }


        //设置结算方式 基金等
        if (funcTypeDict != null) {
            if (BusiConstants.SYSTEM_HOMEPAGE.equals(medicalType)) {
                InvokeHomepage homepage = invokeGroupResult.getHomepage();
                homepage.setSettCode(funcTypeDict.getSettleCode());
                homepage.setSettName(funcTypeDict.getSettleName());
                invokeGroupResult.setHomepage(homepage);
            } else if (BusiConstants.SYSTEM_SETTLE.equals(medicalType)) {
                InvokeSettle settle = invokeGroupResult.getSettle();
                settle.setSettCode(funcTypeDict.getSettleCode());
                settle.setSettName(funcTypeDict.getSettleName());
                invokeGroupResult.setSettle(settle);
            }
        }
        if (insuranceTypeDict != null) {
            if (BusiConstants.SYSTEM_HOMEPAGE.equals(medicalType)) {
                InvokeHomepage homepage = invokeGroupResult.getHomepage();
                homepage.setInsuranceTypeCode(insuranceTypeDict.getInsuranceTypeCode());
                homepage.setInsuranceTypeName(insuranceTypeDict.getInsuranceTypeName());
                invokeGroupResult.setHomepage(homepage);
            } else if (BusiConstants.SYSTEM_SETTLE.equals(medicalType)) {
                InvokeSettle settle = invokeGroupResult.getSettle();
                settle.setInsuranceTypeCode(insuranceTypeDict.getInsuranceTypeCode());
                settle.setInsuranceTypeName(insuranceTypeDict.getInsuranceTypeName());
                invokeGroupResult.setSettle(settle);
            }
        }
        if (!(ObjectUtils.isEmpty(localDiseaseDict))) {
            if (BusiConstants.SYSTEM_HOMEPAGE.equals(medicalType)) {
                InvokeHomepage homepage = invokeGroupResult.getHomepage();
                homepage.setGroupDiseCode((localDiseaseDict.getDipDiseCode()));
                homepage.setGroupDiseName((localDiseaseDict.getDipDiseName()));
                if (BusiConstants.SETTLE_CODE_DRGW_NAME.equals(localDiseaseDict.getDataType())) {
                    homepage.setLevelRw(dealBigToLong(localDiseaseDict.getDzWeight(), 100));

                } else if (BusiConstants.SETTLE_CODE_DRGC_NAME.equals(localDiseaseDict.getDataType())) {
                    //DRG点数法
                    homepage.setLevelRw(dealBigToLong(localDiseaseDict.getBasisPoint(), 100));
                } else if (BusiConstants.SETTLE_CODE_DIPS_NAME.equals(localDiseaseDict.getDataType())) {
                    homepage.setLevelRw(dealBigToLong(localDiseaseDict.getCalcWeight(), 100));
                }
                homepage.setRiskLevel(localDiseaseDict.getRiskLevel());
                homepage.setPayLevel(dealBigToLong(localDiseaseDict.getPayLevel(), 100));
                homepage.setDiffRatio(localDiseaseDict.getDiffRatio());
                homepage.setTopRateLevel(dealBigToLong(localDiseaseDict.getTopRateLevel(), 100));
                homepage.setBottomRateLevel(dealBigToLong(localDiseaseDict.getBottomRateLevel(), 100));
                homepage.setHospDayAv(dealBigToLong(localDiseaseDict.getHospDayAv(), 100));
                homepage.setRiskLevel(localDiseaseDict.getRiskLevel());
                homepage.setRiskLevelName(localDiseaseDict.getRiskLevelName());
                homepage.setDataVersion(localDiseaseDict.getDataVersion());
                //处理费用比
                BigDecimal payLevel = localDiseaseDict.getPayLevel();
                BigDecimal totalAmount = dealLongToDec(originGroupData.getListFee().getTotalAmount(), 100);
                if (payLevel != null) {
                    Long costLong = dealBigToLong(totalAmount.divide(payLevel, BigDecimal.ROUND_HALF_UP, 2), 100);
                    homepage.setCostRatio(costLong);
                }
                //处理收入变化
                homepage.setIncomeChange(dealBigToLong(totalAmount.subtract(payLevel), 100));
                invokeGroupResult.setHomepage(homepage);
            } else if (BusiConstants.SYSTEM_SETTLE.equals(medicalType)) {
                InvokeSettle settle = invokeGroupResult.getSettle();
                settle.setGroupDiseCode(localDiseaseDict.getDipDiseCode());
                settle.setGroupDiseName((localDiseaseDict.getDipDiseName()));
                if (BusiConstants.SETTLE_CODE_DRGW_NAME.equals(localDiseaseDict.getDataType())) {
                    settle.setLevelRw(dealBigToLong(localDiseaseDict.getDzWeight(), 100));

                } else if (BusiConstants.SETTLE_CODE_DRGC_NAME.equals(localDiseaseDict.getDataType())) {
                    //DRG点数法
                    settle.setLevelRw(dealBigToLong(localDiseaseDict.getBasisPoint(), 100));
                } else if (BusiConstants.SETTLE_CODE_DIPS_NAME.equals(localDiseaseDict.getDataType())) {
                    settle.setLevelRw(dealBigToLong(localDiseaseDict.getCalcWeight(), 100));
                }
                settle.setRiskLevel(localDiseaseDict.getRiskLevel());
                settle.setPayLevel(dealBigToLong(localDiseaseDict.getPayLevel(), 100));
                settle.setDiffRatio(localDiseaseDict.getDiffRatio());
                settle.setTopRateLevel(dealBigToLong(localDiseaseDict.getTopRateLevel(), 100));
                settle.setBottomRateLevel(dealBigToLong(localDiseaseDict.getBottomRateLevel(), 100));
                settle.setHospDayAv(dealBigToLong(localDiseaseDict.getHospDayAv(), 100));
                settle.setRiskLevel(localDiseaseDict.getRiskLevel());
                settle.setRiskLevelName(localDiseaseDict.getRiskLevelName());
                settle.setDataVersion(localDiseaseDict.getDataVersion());
                //处理费用比
                BigDecimal payLevel = localDiseaseDict.getPayLevel();
                BigDecimal totalAmount = dealLongToDec(originGroupData.getListFee().getTotalAmount(), 100);
                if (payLevel != null) {
                    Long costLong = dealBigToLong(totalAmount.divide(payLevel, BigDecimal.ROUND_HALF_UP, 2), 100);
                    settle.setCostRatio(costLong);
                }
                invokeGroupResult.setSettle(settle);
            }
        }
    }

    /*处理bigDecimalToLong*/
    private Long dealBigToLong(BigDecimal number, Integer multiple) {
        if (number != null) {
            Long result = null;
            result = number.multiply(new BigDecimal(multiple)).longValue();
            return result;
        }
        return null;
    }

    /*处理bigDecimalToLong*/
    private BigDecimal dealLongToDec(Long number, Integer multiple) {
        if (number != null) {
            BigDecimal result = new BigDecimal(number / multiple);
            return result;
        }
        return null;
    }

    /*外部用获取手术诊断编码*/
    private Map<String, Object> selectDiagAndOperInvokeUse(OriginGroupData originGroupData) {
        //获取源数据
        OriginDiagnosis diagnosis = originGroupData.getDiagnosis();
        if (ObjectUtils.isEmpty(diagnosis)) {
            throw new RuntimeException("诊断信息不可为空");
        }
        OriginOperation operation = originGroupData.getOperation();
        if (ObjectUtils.isEmpty(operation)) {
            throw new RuntimeException("手术信息不可为空");
        }
        //定义结果集
        Map<String, Object> result = new HashMap<>();
        if (StringUtils.isNotEmpty(diagnosis.getMainDiagCode())) {
            result.put("mainDiagCode", diagnosis.getMainDiagCode());
            result.put("mainDiagName", diagnosis.getMainDiagName());
        } else {
            throw new RuntimeException("主要诊断编码不可为空");
        }
        result.put("otherDiagCodes", new ArrayList<>());
        if (StringUtils.isNotEmpty(operation.getMainOperCode())) {
            result.put("mainOperationCode", operation.getMainOperCode());
            result.put("mainOperationName", operation.getMainOperName());
        } else {
            result.put("mainOperationCode", "");
            result.put("mainOperationName", "");
        }
        result.put("otherOperationCodes", new ArrayList<>());
        //获取诊断信息

        //获取其他诊断编码
        if (!ListUtil.isListEmpty(diagnosis.getOtherDiags())) {
            List<String> otherDiagCodes = diagnosis.getOtherDiags().stream().map(OriginOtherDiag::getDiagCode).collect(Collectors.toList());
            result.put("otherDiagCodes", otherDiagCodes);
        }
        //获取其他手术编码
        if (!ListUtil.isListEmpty(operation.getOtherOpers())) {
            List<String> otherOperationCodes = operation.getOtherOpers().stream().map(OriginOtherOper::getOperCode).collect(Collectors.toList());
            result.put("otherOperationCodes", otherOperationCodes);
        }
        //校验手术特殊传参
        if (StringUtils.isEmpty(operation.getMainOperCode()) && (!ListUtil.isListEmpty(operation.getOtherOpers()))) {
            throw new RuntimeException("存在其他手术,主手术不可为空");
        }
        return result;
    }

    /*记录外部调用分组结果*/
    private void addGroupResult(InvokeGroupResult invokeGroupResult) {
        //todo 记录外部分组结果
    }


    //计算子集的递归算法
    public void dfs(int cur, List<String> patientInfoCodes) {
        if (cur == patientInfoCodes.size()) {
            patientAllPossibilities.add(new DipDisease(new ArrayList<String>(patientPossibility)));
            return;
        }
        patientPossibility.add(patientInfoCodes.get(cur));
        dfs(cur + 1, patientInfoCodes);
        patientPossibility.remove(patientPossibility.size() - 1);
        dfs(cur + 1, patientInfoCodes);
    }


    private void allPossible2(List<List<String>> dipSplitList, String dipInfoId) {
        Integer[] length = new Integer[]{0, 0, 0, 0, 0};
        //获取有几组数据
        for (Integer i = 0; i < dipSplitList.size(); i++) {
            length[i] = dipSplitList.get(i).size();
        }
        for (int a = 0; a <= length[0]; a++) {
            for (int b = 0; b <= length[1]; b++) {
                for (int c = 0; c <= length[2]; c++) {
                    for (int d = 0; d <= length[3]; d++) {
                        for (int e = 0; e <= length[4]; e++) {
                            List<String> operations = new ArrayList<>();
                            if (length[0] > 0 && a != length[0])
                                operations.add(dipSplitList.get(0).get(a));
                            if (length[1] > 0 && b != length[1])
                                operations.add(dipSplitList.get(1).get(b));
                            if (length[2] > 0 && c != length[2])
                                operations.add(dipSplitList.get(2).get(c));
                            if (length[3] > 0 && d != length[3])
                                operations.add(dipSplitList.get(3).get(d));
                            if (length[4] > 0 && e != length[4])
                                operations.add(dipSplitList.get(4).get(e));
                            if (operations.size() == dipSplitList.size())
                                dipDiseaseList.add(new DipDisease(dipInfoId, operations));
                        }
                    }
                }
            }
        }

    }

    private Boolean judgeRelation(BigDecimal num1, BigDecimal num2, String relation) {
        int flag = num1.compareTo(num2);
        switch (relation) {
            case "小于":
                return flag < 0;
            case "小于等于":
                return flag <= 0;
            case "大于":
                return flag > 0;
            case "大于等于":
                return flag >= 0;
            default:
                return flag == 0;
        }
    }
}

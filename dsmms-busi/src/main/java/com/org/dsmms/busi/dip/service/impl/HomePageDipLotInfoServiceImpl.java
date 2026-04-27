package com.org.dsmms.busi.dip.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.common.domain.DiagnosisDict;
import com.org.dsmms.busi.common.domain.OperationDict;
import com.org.dsmms.busi.common.domain.SysJobBusi;
import com.org.dsmms.busi.common.service.IDiagnosisDictRelService;
import com.org.dsmms.busi.common.service.IOperationDictRelService;
import com.org.dsmms.busi.common.service.ISysJobBusiService;
import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.mapper.HomePageDipLotInfoMapper;
import com.org.dsmms.busi.dip.service.IDipDiseaseInfoService;
import com.org.dsmms.busi.dip.service.IHomePageDipLotInfoService;
import com.org.dsmms.busi.dip.vo.invoke.OriginGroupData;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotHis;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotInfoService;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.QueryMedical;
import com.org.dsmms.busi.homepage.po.SimulatedPo;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.service.IQueryMedicalService;
import com.org.dsmms.busi.homepage.vo.SimulatedListVo;
import com.org.dsmms.busi.homepage.vo.exc.HomePageDiagExtdVoExc;
import com.org.dsmms.busi.homepage.vo.exc.HomepageListDetailBasicsVoExc;
import com.org.dsmms.busi.homepage.vo.exc.SettlementListDetailVoExc;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.service.IMedicalFeedbackService;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.busi.utils.NumberUtils;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.system.service.ISysDeptService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;

/**
 * 病历DIP分组结果Service业务层处理
 *
 * @author Captain
 * @date 2022-11-13
 */
@Service
public class HomePageDipLotInfoServiceImpl implements IHomePageDipLotInfoService {
    @Resource
    private HomePageDipLotInfoMapper homePageDipLotInfoMapper;
    @Autowired
    @Lazy
    private IHomePageDrgLotInfoService homePageDrgLotInfoService;
    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    @Lazy
    private IDipDiseaseInfoService dipDiseaseInfoService;
    @Autowired
    @Lazy
    private IMedicalFeedbackService medicalFeedbackService;
    @Autowired
    @Lazy
    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    @Lazy
    private ISysJobBusiService sysJobBusiService;
    @Autowired
    private IDiagnosisDictRelService diagnosisDictRelService;
    @Autowired
    private IOperationDictRelService operationDictRelService;
    @Autowired
    private IQueryMedicalService queryMedicalService;

    /**
     * 查询病历DIP分组结果
     *
     * @param homePageDipLotId 病历DIP分组结果主键
     * @return 病历DIP分组结果
     */
    @Override
    public HomePageDipLotInfo selectHomePageDipLotInfoByHomePageDipLotId(Long homePageDipLotId) {
        return homePageDipLotInfoMapper.selectHomePageDipLotInfoByHomePageDipLotId(homePageDipLotId);
    }

    /**
     * 查询病历DIP分组结果列表
     *
     * @param homePageDipLotInfo 病历DIP分组结果
     * @return 病历DIP分组结果
     */
    @Override
    public List<HomePageDipLotInfo> selectHomePageDipLotInfoList(HomePageDipLotInfo homePageDipLotInfo) {
        return homePageDipLotInfoMapper.selectHomePageDipLotInfoList(homePageDipLotInfo);
    }

    /**
     * 新增病历DIP分组结果
     *
     * @param homePageDipLotInfo 病历DIP分组结果
     * @return 结果
     */
    @Override
    public int insertHomePageDipLotInfo(HomePageDipLotInfo homePageDipLotInfo) {
        QueryMedical updateQueryMedical = new QueryMedical();
        updateQueryMedical.setAdmissionNo(homePageDipLotInfo.getAdmissionNo());
        updateQueryMedical.setGroupDiseCode(homePageDipLotInfo.getDipDiseCode());
        updateQueryMedical.setDiagType(homePageDipLotInfo.getDiagType());
        updateQueryMedical.setPoolOfIncomeChange(homePageDipLotInfo.getPoolOfIncomeChange());
        queryMedicalService.updateQueryMedicalByAdmissionNo(updateQueryMedical);
        return homePageDipLotInfoMapper.insertHomePageDipLotInfo(homePageDipLotInfo);

    }

    /**
     * 修改病历DIP分组结果
     *
     * @param homePageDipLotInfo 病历DIP分组结果
     * @return 结果
     */
    @Override
    public int updateHomePageDipLotInfo(HomePageDipLotInfo homePageDipLotInfo) {
        return homePageDipLotInfoMapper.updateHomePageDipLotInfo(homePageDipLotInfo);
    }

    /**
     * 批量删除病历DIP分组结果
     *
     * @param homePageDipLotIds 需要删除的病历DIP分组结果主键
     * @return 结果
     */
    @Override
    public int deleteHomePageDipLotInfoByHomePageDipLotIds(String homePageDipLotIds) {
        return homePageDipLotInfoMapper.deleteHomePageDipLotInfoByHomePageDipLotIds(Convert.toStrArray(homePageDipLotIds));
    }

    /**
     * 删除病历DIP分组结果信息
     *
     * @param homePageDipLotId 病历DIP分组结果主键
     * @return 结果
     */
    @Override
    public int deleteHomePageDipLotInfoByHomePageDipLotId(Long homePageDipLotId) {
        return homePageDipLotInfoMapper.deleteHomePageDipLotInfoByHomePageDipLotId(homePageDipLotId);
    }

    @Override
    public HomePageDipLotInfo queryByCondition(String medicalHomePageId, String homePageDipLotId, String admissionNo) {
        //如果homePageDipLotId（该表主键不为空）,使用主键查询
        if (!StringUtils.isEmpty(homePageDipLotId)) {
            HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoMapper.selectHomePageDipLotInfoByHomePageDipLotId(Long.parseLong(homePageDipLotId));
            return homePageDipLotInfo;
        } else {
            //如果为空,使用medicalHomePageId和admissionNo
            HomePageDipLotInfo homePageDipLotInfo = new HomePageDipLotInfo();
            if (!StringUtils.isEmpty(admissionNo)) {
                homePageDipLotInfo.setAdmissionNo(admissionNo);
            } else if (!StringUtils.isEmpty(medicalHomePageId)) {
                homePageDipLotInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
            } else if (StringUtils.isEmpty(admissionNo) && StringUtils.isEmpty(medicalHomePageId)) {
                throw new RuntimeException("无效传参,请检查");
            }
            //调用自动生成的方法进行查询
            List<HomePageDipLotInfo> homePageDipLotInfos = homePageDipLotInfoMapper.selectHomePageDipLotInfoList(homePageDipLotInfo);
            //结果唯一就返回
            if (homePageDipLotInfos.size() != 0)
                return homePageDipLotInfos.get(0);
            else return null;

        }

    }

    @Override
    public void selectOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String time) {
        HomePageDipLotInfo homePageDipLotInfo = new HomePageDipLotInfo();
        if (sysDept != null) {
            homePageDipLotInfo.setDeptCode(sysDept.getDeptCode());
        }
        if (StringUtils.isNotEmpty(time)) {
            if (time.length() == 7) {
                homePageDipLotInfo.setDateMouthStr(time);
            } else {
                homePageDipLotInfo.setDateYearStr(time);
            }
        }
        List<HomePageDipLotInfo> homePageDipLotInfos = this.selectHomePageDipLotInfoList(homePageDipLotInfo);
        settleMentListOverVo.setAllNumber((double) homePageDipLotInfos.size());
        //定义存储数据
        int HighFeeNumber = 0;
        int normalFeeNumber = 0;
        int problemFeeNumber = 0;
        for (HomePageDipLotInfo homePage : homePageDipLotInfos) {
            String diagType = homePage.getDiagType();
            if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                HighFeeNumber++;
            } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                normalFeeNumber++;
            } else if (BusiConstants.SETTLE_TYPE_GROUP_NULL.equals(homePage.getDipDiseCode())) {
                problemFeeNumber++;
            }
        }
        settleMentListOverVo.setHighCaseNumber((double) HighFeeNumber);
        settleMentListOverVo.setNormalCaseNumber((double) normalFeeNumber);
        settleMentListOverVo.setProblemNumber(problemFeeNumber);
    }

    @Override
    public HomePageDipLotInfo copyDRG(HomePageDrgLotInfo homePageDrgLotInfo) {
        HomePageDipLotInfo homePageDipLotInfo = new HomePageDipLotInfo();
        BeanUtils.copyProperties(homePageDrgLotInfo, homePageDipLotInfo);
        homePageDipLotInfo.setDipDiseCode(homePageDrgLotInfo.getDrgDiseCode());
        homePageDipLotInfo.setDipDiseName(homePageDrgLotInfo.getDrgDiseName());
        homePageDipLotInfo.setHomePageDipLotInfoId(homePageDrgLotInfo.getHomePageDrgLotInfoId());
        return homePageDipLotInfo;
    }

    @Override
    public HomePageDipLotInfo isExist(List<HomePageDipLotInfo> allHomePageDipLotInfos, String admissionNo) {
        for (HomePageDipLotInfo homePageDipLotInfo : allHomePageDipLotInfos) {
            if (homePageDipLotInfo.getAdmissionNo().equals(admissionNo))
                return homePageDipLotInfo;
        }
        return null;
    }

    @Override
    public HomePageDipLotInfo tranSettleMentToMedicalHomePage(SettlementListDetailVoExc settlementListDetailVoExc) {
        //针对传入数据进行质控
        this.checkIntoGroup(settlementListDetailVoExc);
        MedicalHomePageVo medicalHomePageVo = new MedicalHomePageVo();
        BeanUtils.copyProperties(settlementListDetailVoExc, medicalHomePageVo);
        //手术信息
        if (settlementListDetailVoExc.getListOperations() != null) {
            medicalHomePageVo.setListOperations(settlementListDetailVoExc.getListOperations());
        }
        // 病案首页诊断扩展信息
        List<HomePageDiagExtdVo> homepageDiagnosisExtendVos = new ArrayList<>();
        if (settlementListDetailVoExc.getHomePageDiagExtdVos() != null && settlementListDetailVoExc.getHomePageDiagExtdVos().size() > 0) {
            for (HomePageDiagExtdVoExc homePageDiagExtdVoExc : settlementListDetailVoExc.getHomePageDiagExtdVos()) {
                HomePageDiagExtdVo homePageDiagExtdVo = new HomePageDiagExtdVo();
                BeanUtils.copyProperties(homePageDiagExtdVoExc, homePageDiagExtdVo);
                homepageDiagnosisExtendVos.add(homePageDiagExtdVo);
            }
        }
        medicalHomePageVo.setHomePageDiagExtdVos(homepageDiagnosisExtendVos);
        //记录患者基本信息
        PatientInfo patientInfo = new PatientInfo();
        if (!ObjectUtils.isEmpty(settlementListDetailVoExc.getPatientInfo())) {
            BeanUtils.copyProperties(settlementListDetailVoExc.getPatientInfo(), patientInfo);
        }
        medicalHomePageVo.setPatientInfo(patientInfo);

        //dipDiseaseInfoService.judgeByDrgDip(medicalHomePageVo);
        HomePageDipLotInfo homePageDipLotInfo = dipDiseaseInfoService.judgeByDrgDipRealTime(medicalHomePageVo, BusiConstants.SYSTEM_SETTLE);
        //计算费用比
        BigDecimal feeRatio = this.calculateFeeRatio(homePageDipLotInfo);
        homePageDipLotInfo.setFeeRatio(Double.parseDouble(String.valueOf(feeRatio)));
//        //计算实际住院日
        int actualDay = medicalHomePageService.calculateActualDay(medicalHomePageVo);
        homePageDipLotInfo.setActualDay(actualDay);
        return homePageDipLotInfo;
    }

    private void checkIntoGroup(SettlementListDetailVoExc settlementListDetailVoExc) {
        if (settlementListDetailVoExc.getHomePageDiagExtdVos().size() == 0) {
            throw new RuntimeException("诊断列表不能为空,请检查");
        }
    }

    @Override
    public void deleteHomePageDipLotInfoByAdmission(String admissionNo) {
        homePageDipLotInfoMapper.deleteHomePageDipLotInfoByAdmission(admissionNo);
    }

    @Override
    public void addIncomes(HomePageDipLotInfo homePageDipLotInfo) {
        //添加Income 信息
        List<BigDecimal> incomes = medicalFeedbackService.calculateIncome(homePageDipLotInfo.getSettleLevel(), homePageDipLotInfo.getTotalAmount(), homePageDipLotInfo.getAdmissionNo());
        homePageDipLotInfo.setOldPoolOfIncome(incomes.get(0));
        homePageDipLotInfo.setGroupPoolOfIncome(incomes.get(1));
        homePageDipLotInfo.setPoolOfIncomeChange(incomes.get(2));
    }

    @Override
    @Async("taskExecutor")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void dealDipDrgResult(String medicalHomePageId, String admissionNo, Integer medicalType) {
        MedicalHomePageVo medicalHomePageVo = new MedicalHomePageVo();
        medicalHomePageVo = medicalHomePageService.selectDipDrgPrepare(medicalHomePageId, admissionNo);
        Map<String, List> map = this.dealDiagAndOperToYB(medicalHomePageVo.getHomePageDiagExtdVos(), medicalHomePageVo.getListOperations());
        medicalHomePageVo.setHomePageDiagExtdVos(map.get("diag"));
        medicalHomePageVo.setListOperations(map.get("oper"));
        dipDiseaseInfoService.judgeByDrgDip(medicalHomePageVo, medicalType);
    }

    @Override
    public BigDecimal calculateFeeRatio(HomePageDipLotInfo homePageDipLotInfo) {
        //计算费用比
        BigDecimal result = new BigDecimal(0);
        BigDecimal payLevel = new BigDecimal(1);
        if (!ObjectUtils.isEmpty(homePageDipLotInfo)) {
            if (homePageDipLotInfo.getPayLevel() != null) {
                payLevel = homePageDipLotInfo.getPayLevel();
            }
            result = homePageDipLotInfo.getTotalAmount().divide(payLevel, 4, BigDecimal.ROUND_DOWN);
        }
        return result;
    }

    @Override
    public void insertDipDrgSysBusiJob() {
        List<MedicalHomePage> medicalHomePages = medicalHomePageService.selectMedicalHomePageList(new MedicalHomePage());
        for (MedicalHomePage medicalHomePage : medicalHomePages) {
            SysJobBusi sysJobBusi = new SysJobBusi();
            sysJobBusi.setDataKey(medicalHomePage.getMedicalHomePageId() + "," + medicalHomePage.getAdmissionNo());
            sysJobBusi.setBusiStatus("0");
            sysJobBusi.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
            sysJobBusiService.insertSysJobBusi(sysJobBusi);
        }
    }

    @Override
    public HomePageDipLotHis copyDRGHis(HomePageDrgLotHis homePageDrgLotHis) {
        HomePageDipLotHis homePageDipLotHis = new HomePageDipLotHis();
        BeanUtils.copyProperties(homePageDrgLotHis, homePageDipLotHis);
        homePageDipLotHis.setDipDiseCode(homePageDrgLotHis.getDrgDiseCode());
        homePageDipLotHis.setDipDiseName(homePageDrgLotHis.getDrgDiseName());
        homePageDipLotHis.setHomePageDipLotInfoId(homePageDrgLotHis.getHomePageDrgLotInfoId());
        return homePageDipLotHis;
    }

    @Override
    public List<SimulatedListVo> querySimulatedList(String type) {
        //按月获取同比未打开
//        String dateMouth = medicalFeedbackService.setDateCurrentMouth("");
//        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageListByMouth(dateMouth);
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageList(medicalHomePage);
        //统计总量和处理dip/drg不同
        List<Map<String, String>> dataOrigin = this.dealDipDrgFormat(type, homePages);
        //处理得到分组数据
        Map<String, SimulatedListVo> simulatedListVoMap = dealMedicalRecord(type, dataOrigin);
        //获取到总量信息
        Map<String, String> map = dataOrigin.get(dataOrigin.size() - 1);
        //处理占比信息
        BigDecimal highNumber = new BigDecimal(map.get("highNumber"));
        BigDecimal lowNumber = new BigDecimal(map.get("lowNumber"));
        BigDecimal normalNumber = new BigDecimal(map.get("normalNumber"));
        BigDecimal problemNumber = new BigDecimal(map.get("problemNumber"));
        for (Map.Entry<String, SimulatedListVo> entry : simulatedListVoMap.entrySet()) {
            SimulatedListVo simulatedListVo = entry.getValue();
            //获取同组所有数量
//            int medicalRecordNumber = simulatedListVo.getHighCaseNumber() + simulatedListVo.getLowCaseNumber() + simulatedListVo.getNormalCaseNumber() + simulatedListVo.getProblemNumber();
//            simulatedListVo.setMedicalRecordNumber(medicalRecordNumber);
            int medicalRecordNumber = simulatedListVo.getMedicalRecordNumber();
            //添加占比
            if (medicalRecordNumber != 0) {
                simulatedListVo.setHighCaseNumberProportion(new BigDecimal(simulatedListVo.getHighCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setLowCaseNumberProportion(new BigDecimal(simulatedListVo.getLowCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setNormalCaseNumberProportion(new BigDecimal(simulatedListVo.getNormalCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setProblemNumberProportion(new BigDecimal(simulatedListVo.getProblemNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            simulatedListVoMap.put(entry.getKey(), simulatedListVo);
        }
//        //处理同比信息
//        //1.获取到去年数据
//        String lastDate = medicalFeedbackService.calculateLastDate(dateMouth);
//        List<MedicalHomePage> lastHomepages = medicalHomePageService.selectMedicalHomePageListByMouth(dateMouth);
//        //统计总量和处理dip/drg不同
//        List<Map<String, String>> lastDataOrigin = this.dealDipDrgFormat(type, lastHomepages);
//        //处理得到分组数据
//        Map<String, SimulatedListVo> lastSimulatedListVoMap = dealMedicalRecord(type, lastDataOrigin);
//        List<SimulatedListVo> lastSimulatedListVos = (List<SimulatedListVo>) lastSimulatedListVoMap.values();
//        //2.计算同比
//        for (Map.Entry<String, SimulatedListVo> entry : simulatedListVoMap.entrySet()) {
//            SimulatedListVo lastSimulatedListVo = lastSimulatedListVoMap.get(entry.getKey());
//            if (lastSimulatedListVo != null) {
//                SimulatedListVo value = entry.getValue();
//                value.setHighCaseNumberIncomeOnYear(new BigDecimal(value.getHighCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getHighCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setLowCaseNumberIncomeOnYear(new BigDecimal(value.getLowCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getLowCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setNormalCaseNumberIncomeOnYear(new BigDecimal(value.getNormalCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getNormalCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setProblemNumberIncomeOnYear(new BigDecimal(value.getProblemNumber()).divide(new BigDecimal(lastSimulatedListVo.getProblemNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                simulatedListVoMap.put(entry.getKey(), value);
//            }
//        }
        //计算分组
        List<SimulatedListVo> result = new ArrayList<>(simulatedListVoMap.values());
        return result;
    }

    @Override
    public Map<String, List> dealDiagAndOperToYB(List<HomePageDiagExtdVo> homePageDiagExtdVos, List<ListOperationVoExc1> listOperations) {
        Map<String, List> map = new HashMap<>();
        //病案首页部分处理诊断编码
        String diagCodes = homePageDiagExtdVos.stream().map(model -> {
            return model.getDiagnosisCode() + ",";
        }).toString();
        List<DiagnosisDict> diagnosisDicts = diagnosisDictRelService.queryByCodeAndName(diagCodes, "YB");
        for (int i = 0; i < diagnosisDicts.size(); i++) {
            homePageDiagExtdVos.get(i).setDiagnosisCode(diagnosisDicts.get(i).getDiagCode());
            homePageDiagExtdVos.get(i).setDiagnosisName(diagnosisDicts.get(i).getDiagName());
        }
        map.put("diag", homePageDiagExtdVos);
        //病案首页部分处理手术编码
        String operCodes = listOperations.stream().map(model -> {
            return model.getOperationCode() + ",";
        }).toString();
        List<OperationDict> operationDicts = operationDictRelService.queryByCodeAndName(operCodes, "YB");
        for (int i = 0; i < operationDicts.size(); i++) {
            listOperations.get(i).setOperationCode(listOperations.get(i).getOperationCode());
            listOperations.get(i).setOperationName(listOperations.get(i).getOperationName());
        }
        map.put("oper", listOperations);
        return map;
    }

    @Override
    public HomePageDipLotInfo tranHomepageListDetailBasics(HomepageListDetailBasicsVoExc homepageListDetailBasicsVoExc) {
        //针对传入数据进行质控
        if (homepageListDetailBasicsVoExc.getHomePageDiagExtdVos().size() == 0) {
            throw new RuntimeException("诊断列表不能为空,请检查");
        }
        MedicalHomePageVo medicalHomePageVo = new MedicalHomePageVo();
        BeanUtils.copyProperties(homepageListDetailBasicsVoExc, medicalHomePageVo);
        //手术信息
        if (homepageListDetailBasicsVoExc.getListOperations() != null) {
            medicalHomePageVo.setListOperations(homepageListDetailBasicsVoExc.getListOperations());
        }
        // 病案首页诊断扩展信息
        List<HomePageDiagExtdVo> homepageDiagnosisExtendVos = new ArrayList<>();
        if (homepageListDetailBasicsVoExc.getHomePageDiagExtdVos() != null && homepageListDetailBasicsVoExc.getHomePageDiagExtdVos().size() > 0) {
            for (HomePageDiagExtdVoExc homePageDiagExtdVoExc : homepageListDetailBasicsVoExc.getHomePageDiagExtdVos()) {
                HomePageDiagExtdVo homePageDiagExtdVo = new HomePageDiagExtdVo();
                BeanUtils.copyProperties(homePageDiagExtdVoExc, homePageDiagExtdVo);
                homepageDiagnosisExtendVos.add(homePageDiagExtdVo);
            }
        }
        medicalHomePageVo.setHomePageDiagExtdVos(homepageDiagnosisExtendVos);
        //记录患者基本信息
        PatientInfo patientInfo = new PatientInfo();
        if (!ObjectUtils.isEmpty(homepageListDetailBasicsVoExc.getPatientInfo())) {
            BeanUtils.copyProperties(homepageListDetailBasicsVoExc.getPatientInfo(), patientInfo);
        }
        medicalHomePageVo.setPatientInfo(patientInfo);

        //dipDiseaseInfoService.judgeByDrgDip(medicalHomePageVo);
        HomePageDipLotInfo homePageDipLotInfo = dipDiseaseInfoService.judgeByDrgDipRealTime(medicalHomePageVo, BusiConstants.SYSTEM_HOMEPAGE);
        //计算费用比
        BigDecimal feeRatio = this.calculateFeeRatio(homePageDipLotInfo);
        homePageDipLotInfo.setFeeRatio(Double.parseDouble(String.valueOf(feeRatio)));
//        //计算实际住院日
        int actualDay = medicalHomePageService.calculateActualDay(medicalHomePageVo);
        homePageDipLotInfo.setActualDay(actualDay);
        return homePageDipLotInfo;
    }

    @Override
    public List<SimulatedListVo> querySimulatedList2(String type) {
        //按月获取同比未打开
//        String dateMouth = medicalFeedbackService.setDateCurrentMouth("");
//        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageListByMouth(dateMouth);
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageDRGDIPList(medicalHomePage);
        //统计总量和处理dip/drg不同
        List<Map<String, String>> dataOrigin = this.dealDipDrgFormat(type, homePages);
        //处理得到分组数据
        Map<String, SimulatedListVo> simulatedListVoMap = dealMedicalRecord(type, dataOrigin);
        //获取到总量信息
        Map<String, String> map = dataOrigin.get(dataOrigin.size() - 1);
        //处理占比信息
        BigDecimal highNumber = new BigDecimal(map.get("highNumber"));
        BigDecimal lowNumber = new BigDecimal(map.get("lowNumber"));
        BigDecimal normalNumber = new BigDecimal(map.get("normalNumber"));
        BigDecimal problemNumber = new BigDecimal(map.get("problemNumber"));
        for (Map.Entry<String, SimulatedListVo> entry : simulatedListVoMap.entrySet()) {
            SimulatedListVo simulatedListVo = entry.getValue();
            //获取同组所有数量
//            int medicalRecordNumber = simulatedListVo.getHighCaseNumber() + simulatedListVo.getLowCaseNumber() + simulatedListVo.getNormalCaseNumber() + simulatedListVo.getProblemNumber();
//            simulatedListVo.setMedicalRecordNumber(medicalRecordNumber);
            int medicalRecordNumber = simulatedListVo.getMedicalRecordNumber();
            //添加占比
            if (medicalRecordNumber != 0) {
                simulatedListVo.setHighCaseNumberProportion(new BigDecimal(simulatedListVo.getHighCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setLowCaseNumberProportion(new BigDecimal(simulatedListVo.getLowCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setNormalCaseNumberProportion(new BigDecimal(simulatedListVo.getNormalCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setProblemNumberProportion(new BigDecimal(simulatedListVo.getProblemNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            simulatedListVoMap.put(entry.getKey(), simulatedListVo);
        }
//        //处理同比信息
//        //1.获取到去年数据
//        String lastDate = medicalFeedbackService.calculateLastDate(dateMouth);
//        List<MedicalHomePage> lastHomepages = medicalHomePageService.selectMedicalHomePageListByMouth(dateMouth);
//        //统计总量和处理dip/drg不同
//        List<Map<String, String>> lastDataOrigin = this.dealDipDrgFormat(type, lastHomepages);
//        //处理得到分组数据
//        Map<String, SimulatedListVo> lastSimulatedListVoMap = dealMedicalRecord(type, lastDataOrigin);
//        List<SimulatedListVo> lastSimulatedListVos = (List<SimulatedListVo>) lastSimulatedListVoMap.values();
//        //2.计算同比
//        for (Map.Entry<String, SimulatedListVo> entry : simulatedListVoMap.entrySet()) {
//            SimulatedListVo lastSimulatedListVo = lastSimulatedListVoMap.get(entry.getKey());
//            if (lastSimulatedListVo != null) {
//                SimulatedListVo value = entry.getValue();
//                value.setHighCaseNumberIncomeOnYear(new BigDecimal(value.getHighCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getHighCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setLowCaseNumberIncomeOnYear(new BigDecimal(value.getLowCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getLowCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setNormalCaseNumberIncomeOnYear(new BigDecimal(value.getNormalCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getNormalCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setProblemNumberIncomeOnYear(new BigDecimal(value.getProblemNumber()).divide(new BigDecimal(lastSimulatedListVo.getProblemNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                simulatedListVoMap.put(entry.getKey(), value);
//            }
//        }
        //计算分组
        List<SimulatedListVo> result = new ArrayList<>(simulatedListVoMap.values());
        return result;
    }

    @Override
    public List<SimulatedListVo> querySimulatedList3(String type) {
        //按月获取同比未打开
//        String dateMouth = medicalFeedbackService.setDateCurrentMouth("");
//        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageListByMouth(dateMouth);
        List<SimulatedPo> simulatedPos = homePageDipLotInfoMapper.selectSimulatePo();
        //统计总量和处理dip/drg不同
        //List<Map<String, String>> dataOrigin = this.dealDipDrgFormat(type, homePages);
        List<Map<String, String>> dataOrigin = this.dealDipDrgFormat2(type, simulatedPos);
        //处理得到分组数据
        Map<String, SimulatedListVo> simulatedListVoMap = dealMedicalRecord(type, dataOrigin);
        //获取到总量信息
        Map<String, String> map = dataOrigin.get(dataOrigin.size() - 1);
        //处理占比信息
        BigDecimal highNumber = new BigDecimal(map.get("highNumber"));
        BigDecimal lowNumber = new BigDecimal(map.get("lowNumber"));
        BigDecimal normalNumber = new BigDecimal(map.get("normalNumber"));
        BigDecimal problemNumber = new BigDecimal(map.get("problemNumber"));
        for (Map.Entry<String, SimulatedListVo> entry : simulatedListVoMap.entrySet()) {
            SimulatedListVo simulatedListVo = entry.getValue();
            //获取同组所有数量
//            int medicalRecordNumber = simulatedListVo.getHighCaseNumber() + simulatedListVo.getLowCaseNumber() + simulatedListVo.getNormalCaseNumber() + simulatedListVo.getProblemNumber();
//            simulatedListVo.setMedicalRecordNumber(medicalRecordNumber);
            int medicalRecordNumber = simulatedListVo.getMedicalRecordNumber();
            //添加占比
            if (medicalRecordNumber != 0) {
                simulatedListVo.setHighCaseNumberProportion(new BigDecimal(simulatedListVo.getHighCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setLowCaseNumberProportion(new BigDecimal(simulatedListVo.getLowCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setNormalCaseNumberProportion(new BigDecimal(simulatedListVo.getNormalCaseNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            if (medicalRecordNumber != 0) {
                simulatedListVo.setProblemNumberProportion(new BigDecimal(simulatedListVo.getProblemNumber()).divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_HALF_UP));
            }
            simulatedListVoMap.put(entry.getKey(), simulatedListVo);
        }
//        //处理同比信息
//        //1.获取到去年数据
//        String lastDate = medicalFeedbackService.calculateLastDate(dateMouth);
//        List<MedicalHomePage> lastHomepages = medicalHomePageService.selectMedicalHomePageListByMouth(dateMouth);
//        //统计总量和处理dip/drg不同
//        List<Map<String, String>> lastDataOrigin = this.dealDipDrgFormat(type, lastHomepages);
//        //处理得到分组数据
//        Map<String, SimulatedListVo> lastSimulatedListVoMap = dealMedicalRecord(type, lastDataOrigin);
//        List<SimulatedListVo> lastSimulatedListVos = (List<SimulatedListVo>) lastSimulatedListVoMap.values();
//        //2.计算同比
//        for (Map.Entry<String, SimulatedListVo> entry : simulatedListVoMap.entrySet()) {
//            SimulatedListVo lastSimulatedListVo = lastSimulatedListVoMap.get(entry.getKey());
//            if (lastSimulatedListVo != null) {
//                SimulatedListVo value = entry.getValue();
//                value.setHighCaseNumberIncomeOnYear(new BigDecimal(value.getHighCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getHighCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setLowCaseNumberIncomeOnYear(new BigDecimal(value.getLowCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getLowCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setNormalCaseNumberIncomeOnYear(new BigDecimal(value.getNormalCaseNumber()).divide(new BigDecimal(lastSimulatedListVo.getNormalCaseNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                value.setProblemNumberIncomeOnYear(new BigDecimal(value.getProblemNumber()).divide(new BigDecimal(lastSimulatedListVo.getProblemNumber()), 4, BigDecimal.ROUND_HALF_UP));
//                simulatedListVoMap.put(entry.getKey(), value);
//            }
//        }
        //计算分组
        List<SimulatedListVo> result = new ArrayList<>(simulatedListVoMap.values());
        return result;
    }

    /*统计DIP/DRG结果*/
    private List<Map<String, String>> dealDipDrgFormat2(String type, List<SimulatedPo> simulatedPos) {
        List<Map<String, String>> result = new ArrayList<>();
        //处理总数
        HashMap<String, String> totalMap = new HashMap<>();
        totalMap.put("allMedicalRecordNumber", String.valueOf(simulatedPos.size()));
        totalMap.put("normalNumber", "0");
        totalMap.put("highNumber", "0");
        totalMap.put("lowNumber", "0");
        totalMap.put("problemNumber", "0");
        if (simulatedPos.size() > 0) {
            for (SimulatedPo simulatedPo : simulatedPos) {
                HashMap<String, String> map = new HashMap<>();
                if (simulatedPo.getDipDiseCode() != null) {
                    map.put("diagType", simulatedPo.getDiagTypeDIP());
                    this.statisticsDiagType(totalMap, simulatedPo.getDiagTypeDIP());
                    if ("dept".equals(type)) {
                        map.put("deptCode", simulatedPo.getDeptCode());
                        map.put("deptName", simulatedPo.getDeptName());
                    } else if ("doctor".equals(type)) {
                        map.put("doctorCode", simulatedPo.getDoctorCode());
                        map.put("doctorName", simulatedPo.getDoctorName());
                    } else if ("group".equals(type)) {
                        map.put("groupCode", simulatedPo.getDipDiseCode());
                        map.put("groupName", simulatedPo.getDipDiseName());
                    } else {

                    }
                } else if (simulatedPo.getDrgDiseCode() != null) {
                    map.put("diagType", simulatedPo.getDiagTypeDRG());
                    this.statisticsDiagType(totalMap, simulatedPo.getDiagTypeDRG());
                    if ("dept".equals(type)) {
                        map.put("deptCode", simulatedPo.getDeptCode());
                        map.put("deptName", simulatedPo.getDeptName());
                    } else if ("doctor".equals(type)) {
                        map.put("doctorCode", simulatedPo.getDoctorCode());
                        map.put("doctorName", simulatedPo.getDoctorName());
                    } else if ("group".equals(type)) {
                        map.put("groupCode", simulatedPo.getDrgDiseCode());
                        map.put("groupName", simulatedPo.getDrgDiseName());
                    } else {

                    }
                } else {
                    map.put("result", "dip/drg结果不存在");
                }
                result.add(map);
            }
        }
        result.add(totalMap);
        return result;
    }

    @Override
    public void selectOverView2(List<HomePageDipLotInfo> homePageDipLotInfos, SettleMentListOverVo settleMentListOverVo) {
        if (!ListUtil.isListEmpty(homePageDipLotInfos)) {
            settleMentListOverVo.setAllNumber((double) homePageDipLotInfos.size());
            //定义存储数据
            int HighFeeNumber = 0;
            int normalFeeNumber = 0;
            int problemFeeNumber = 0;
            for (HomePageDipLotInfo homePage : homePageDipLotInfos) {
                String diagType = homePage.getDiagType();
                if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                    HighFeeNumber++;
                } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                    normalFeeNumber++;
                } else if (BusiConstants.SETTLE_TYPE_GROUP_EMPTY.equals(homePage.getDiagType())) {
                    problemFeeNumber++;
                }
            }
            settleMentListOverVo.setHighCaseNumber((double) HighFeeNumber);
            settleMentListOverVo.setNormalCaseNumber((double) normalFeeNumber);
            settleMentListOverVo.setProblemNumber(problemFeeNumber);
        }
    }

    @Override
    public void addIncomesInvokeUse(HomePageDipLotInfo homePageDipLotInfo, OriginGroupData originGroupData) {
        //添加Income 信息
        Long fundedIncomeAmountLong = originGroupData.getListFee().getFundedIncomeAmount();
        BigDecimal fundedIncomeAmount = NumberUtils.dealLongToDec(fundedIncomeAmountLong, 100);
        if (fundedIncomeAmount == null) {
            throw new RuntimeException("统筹费用不可为空");
        }
        List<BigDecimal> incomes = medicalFeedbackService.calculateIncomeInvokeUse(homePageDipLotInfo.getSettleLevel(), homePageDipLotInfo.getTotalAmount(), fundedIncomeAmount);
        homePageDipLotInfo.setOldPoolOfIncome(incomes.get(0));
        homePageDipLotInfo.setGroupPoolOfIncome(incomes.get(1));
        homePageDipLotInfo.setPoolOfIncomeChange(incomes.get(2));
    }

    //统计总量和处理dip/drg不同
    private List<Map<String, String>> dealDipDrgFormat(String type, List<MedicalHomePage> homePages) {
        //获取所有dip和drg结果
//        List<HomePageDipLotInfo> allHomePageDipLotInfos = homePageDipLotInfoMapper.selectHomePageDipLotInfoList(new HomePageDipLotInfo());
//        List<HomePageDrgLotInfo> allHomePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(new HomePageDrgLotInfo());
        List<Map<String, String>> result = new ArrayList<>();
        //处理总数
        HashMap<String, String> totalMap = new HashMap<>();
        totalMap.put("allMedicalRecordNumber", String.valueOf(homePages.size()));
        totalMap.put("normalNumber", "0");
        totalMap.put("highNumber", "0");
        totalMap.put("lowNumber", "0");
        totalMap.put("problemNumber", "0");
        if (homePages.size() > 0) {
            for (MedicalHomePage medicalHomePage : homePages) {
                HashMap<String, String> map = new HashMap<>();
                HomePageDipLotInfo dip = medicalHomePage.getHomePageDipLotInfoSQL();
                HomePageDrgLotInfo drg = medicalHomePage.getHomePageDrgLotInfoSQL();
                if (dip != null) {
                    map.put("diagType", dip.getDiagType());
                    this.statisticsDiagType(totalMap, dip.getDiagType());
                    if ("dept".equals(type)) {
                        map.put("deptCode", medicalHomePage.getDeptCode());
                        map.put("deptName", medicalHomePage.getDeptName());
                    } else if ("doctor".equals(type)) {
                        map.put("doctorCode", medicalHomePage.getDoctorCode());
                        map.put("doctorName", medicalHomePage.getDoctorName());
                    } else if ("group".equals(type)) {
                        map.put("groupCode", dip.getDipDiseCode());
                        map.put("groupName", dip.getDipDiseName());
                    } else {

                    }
                } else if (drg != null) {
                    map.put("diagType", drg.getDiagType());
                    this.statisticsDiagType(totalMap, drg.getDiagType());
                    if ("dept".equals(type)) {
                        map.put("deptCode", medicalHomePage.getDeptCode());
                        map.put("deptName", medicalHomePage.getDeptName());
                    } else if ("doctor".equals(type)) {
                        map.put("doctorCode", medicalHomePage.getDoctorCode());
                        map.put("doctorName", medicalHomePage.getDoctorName());
                    } else if ("group".equals(type)) {
                        map.put("groupCode", drg.getDrgDiseCode());
                        map.put("groupName", drg.getDrgDiseName());
                    } else {

                    }
                } else {
                    map.put("result", "dip/drg结果不存在");
                }
                result.add(map);
            }
        }
        result.add(totalMap);
        return result;
    }

    //统计总量
    private void statisticsDiagType(HashMap<String, String> totalMap, String diagType) {
        if (StringUtils.isNotEmpty(diagType)) {
            if (diagType.equals(BusiConstants.SETTLE_TYPE_CODE_H)) {
                String highNumber = totalMap.get("highNumber");
                totalMap.put("highNumber", String.valueOf(Integer.parseInt(highNumber) + 1));
            } else if (diagType.equals(BusiConstants.SETTLE_TYPE_CODE_M)) {
                String normalNumber = totalMap.get("normalNumber");
                totalMap.put("normalNumber", String.valueOf(Integer.parseInt(normalNumber) + 1));
            } else if (diagType.equals(BusiConstants.SETTLE_TYPE_CODE_L)) {
                String lowNumber = totalMap.get("lowNumber");
                totalMap.put("lowNumber", String.valueOf(Integer.parseInt(lowNumber) + 1));
            } else if (diagType.equals(BusiConstants.SETTLE_TYPE_GROUP_EMPTY)) {
                String problemNumber = totalMap.get("problemNumber");
                totalMap.put("problemNumber", String.valueOf(Integer.parseInt(problemNumber) + 1));
            }
        }
    }

    //处理病案数、正常、费用高、费用低、未入组
    private Map<String, SimulatedListVo> dealMedicalRecord(String type, List<Map<String, String>> dataOrigin) {
        Map<String, SimulatedListVo> result = new LinkedHashMap<>();
        List<SysDept> sysDepts = sysDeptService.selectDeptList(new SysDept());
        for (int i = 0; i < dataOrigin.size(); i++) {
            Map<String, String> map = dataOrigin.get(i);
            if (i < dataOrigin.size() - 1) {
                String diagType = map.get("diagType");
                if (ObjectUtils.isEmpty(result.get(map.get(type + "Code")))) {
                    //添加基础分类
                    SimulatedListVo simulatedListVo = new SimulatedListVo();
                    simulatedListVo.setGroupCode(map.get("groupCode"));
                    simulatedListVo.setGroupName(map.get("groupName"));
                    simulatedListVo.setDoctorCode(map.get("doctorCode"));
                    simulatedListVo.setDoctorName(map.get("doctorName"));
                    if ("dept".equals(type)) {
                        if (StringUtils.isEmpty(map.get("deptName"))) {
                            map.put("deptName", "未知科室名称");
                            throw new RuntimeException(map.get("deptCode") + "未识别部门名称");
                        }
                        simulatedListVo.setDeptName(map.get("deptName"));
                        simulatedListVo.setDeptCode(map.get("deptCode"));

                        SysDept sysDept = sysDeptService.isExist(sysDepts, map.get("deptName"));
                        if (sysDept != null) {
                            simulatedListVo.setDeptId(sysDept.getDeptId());
                        }
                        //else throw new RuntimeException(map.get("deptName") + "不存在");
                    }
                    //添加初始值
                    simulatedListVo.setHighCaseNumber(0);
                    simulatedListVo.setNormalCaseNumber(0);
                    simulatedListVo.setLowCaseNumber(0);
                    simulatedListVo.setProblemNumber(0);
                    if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                        simulatedListVo.setHighCaseNumber(1);
                    } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                        simulatedListVo.setNormalCaseNumber(1);
                    } else if (BusiConstants.SETTLE_TYPE_CODE_L.equals(diagType)) {
                        simulatedListVo.setLowCaseNumber(1);
                    } else if (BusiConstants.SETTLE_TYPE_GROUP_EMPTY.equals(diagType)) {
                        simulatedListVo.setProblemNumber(1);
                    }
                    simulatedListVo.setMedicalRecordNumber(1);
                    result.put(map.get(type + "Code"), simulatedListVo);
                } else {
                    SimulatedListVo simulatedListVo = result.get(map.get(type + "Code"));
                    if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                        simulatedListVo.setHighCaseNumber(simulatedListVo.getHighCaseNumber() + 1);
                    } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                        simulatedListVo.setNormalCaseNumber(simulatedListVo.getNormalCaseNumber() + 1);
                    } else if (BusiConstants.SETTLE_TYPE_CODE_L.equals(diagType)) {
                        simulatedListVo.setLowCaseNumber(simulatedListVo.getLowCaseNumber() + 1);
                    } else if (BusiConstants.SETTLE_TYPE_GROUP_EMPTY.equals(diagType)) {
                        simulatedListVo.setProblemNumber(simulatedListVo.getProblemNumber() + 1);
                    }
                    simulatedListVo.setMedicalRecordNumber(simulatedListVo.getMedicalRecordNumber() + 1);
                }
            }
        }
        return result;
    }

}

package com.org.dsmms.busi.settl.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.service.IHomePageDipLotInfoService;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotInfoService;
import com.org.dsmms.busi.homepage.domain.ListFee;
import com.org.dsmms.busi.homepage.domain.ListFees;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.service.IListFeeService;
import com.org.dsmms.busi.homepage.service.IListFeesService;
import com.org.dsmms.busi.homepage.service.IMedicalHomePageService;
import com.org.dsmms.busi.homepage.service.IVerifBatchService;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.mapper.MedicalFeedbackMapper;
import com.org.dsmms.busi.settl.service.IMedicalFeedbackService;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.settl.vo.MedicalFeedbackVo;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.busi.settl.vo.SimulatedVo;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.busi.utils.DateUtils;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import com.org.dsmms.system.service.ISysDeptService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 医保反馈数据信息Service业务层处理
 *
 * @author Captain
 * @date 2022-12-25
 */
@Service
public class MedicalFeedbackServiceImpl implements IMedicalFeedbackService {
    @Autowired
    private MedicalFeedbackMapper medicalFeedbackMapper;
    @Autowired
    private IMedicalHomePageService medicalHomePageService;
    @Lazy
    @Autowired
    private IHomePageDipLotInfoService homePageDipLotInfoService;
    @Autowired
    private IHomePageDrgLotInfoService homePageDrgLotInfoService;
    @Autowired
    private IVerifBatchService verifBatchService;
    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    private IListFeeService listFeeService;
    @Autowired
    private IListFeesService listFeesService;
    @Value("${dsmms.profile}")
    private String profile;
    @Value("${dsmms.profileNew}")
    private String profileNew;

    /**
     * 查询医保反馈数据信息
     *
     * @param medicalFeedbackId 医保反馈数据信息主键
     * @return 医保反馈数据信息
     */
    @Override
    public MedicalFeedback selectMedicalFeedbackByMedicalFeedbackId(Long medicalFeedbackId) {
        return medicalFeedbackMapper.selectMedicalFeedbackByMedicalFeedbackId(medicalFeedbackId);
    }

    /**
     * 查询医保反馈数据信息列表
     *
     * @param medicalFeedback 医保反馈数据信息
     * @return 医保反馈数据信息
     */
    @Override
    public List<MedicalFeedback> selectMedicalFeedbackList(MedicalFeedback medicalFeedback) {
        //List<MedicalFeedback> medicalFeedbacks = medicalFeedbackMapper.selectMedicalFeedbackListAndHomePageId("", "");
        return medicalFeedbackMapper.selectMedicalFeedbackList(medicalFeedback);
//        MedicalHomePage queryMedicalHomePage = new MedicalHomePage();
//        queryMedicalHomePage.setYyId(BusiConstants.SYSTEM_SETTLE);
//        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageList(queryMedicalHomePage);
//        List<MedicalFeedback> medicalFeedbacks = medicalFeedbackMapper.selectMedicalFeedbackList(medicalFeedback);
//        for (MedicalFeedback medicalFeedback1 : medicalFeedbacks) {
//            for (MedicalHomePage medicalHomePage : homePages) {
//                if (medicalFeedback1.getAdmissionNo().equals(medicalHomePage.getAdmissionNo())) {
//                    medicalFeedback1.setMedicalHomepageId(String.valueOf(medicalHomePage.getMedicalHomePageId()));
//                    medicalFeedback1.setDischargeDate(medicalHomePage.getDischargeDate());
//                }
//            }
//        }
//        return medicalFeedbacks;
    }

    /**
     * 新增医保反馈数据信息
     *
     * @param medicalFeedback 医保反馈数据信息
     * @return 结果
     */
    @Override
    public int insertMedicalFeedback(MedicalFeedback medicalFeedback) {
        return medicalFeedbackMapper.insertMedicalFeedback(medicalFeedback);
    }

    /**
     * 修改医保反馈数据信息
     *
     * @param medicalFeedback 医保反馈数据信息
     * @return 结果
     */
    @Override
    public int updateMedicalFeedback(MedicalFeedback medicalFeedback) {
        return medicalFeedbackMapper.updateMedicalFeedback(medicalFeedback);
    }

    /**
     * 批量删除医保反馈数据信息
     *
     * @param medicalFeedbackIds 需要删除的医保反馈数据信息主键
     * @return 结果
     */
    @Override
    public int deleteMedicalFeedbackByMedicalFeedbackIds(String medicalFeedbackIds) {
        return medicalFeedbackMapper.deleteMedicalFeedbackByMedicalFeedbackIds(Convert.toStrArray(medicalFeedbackIds));
    }

    /**
     * 删除医保反馈数据信息信息
     *
     * @param medicalFeedbackId 医保反馈数据信息主键
     * @return 结果
     */
    @Override
    public int deleteMedicalFeedbackByMedicalFeedbackId(Long medicalFeedbackId) {
        return medicalFeedbackMapper.deleteMedicalFeedbackByMedicalFeedbackId(medicalFeedbackId);
    }

    @Override
    public List<MedicalFeedback> selectMedicalFeedbackListBeforeDate(String date) {
        if (date != null) {
            if (date.length() == 4) {
                return medicalFeedbackMapper.selectMedicalFeedbackListDateYear(date);
            } else return medicalFeedbackMapper.selectMedicalFeedbackListDateMouth(date);
        } else return medicalFeedbackMapper.selectMedicalFeedbackList(new MedicalFeedback());

    }

    @Override
    public List<SimulatedVo> getOverPlan(String dateString, String type) {
        MedicalFeedback medicalFeedback1 = new MedicalFeedback();
        MedicalHomePage medicalHomePage1 = new MedicalHomePage();
        if (StringUtils.isNotEmpty(dateString)) {
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = null;
            if (dateString.length() == 7) {
                simpleDateFormat = new SimpleDateFormat("yyyy-MM");
                medicalFeedback1.setBillMouthStr(dateString);
                medicalHomePage1.setBillMouthStr(dateString);
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyy");
                medicalFeedback1.setBillYearStr(dateString);
                medicalHomePage1.setBillYearStr(dateString);
            }
            try {
                date = simpleDateFormat.parse(dateString);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        //获取到总单信息
        medicalHomePage1.setStatusCd(BusiConstants.SYSTEM_SETTLE);
        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageList(medicalHomePage1);
        //获取dip或者DRG信息
        List<HomePageDipLotInfo> allHomePageDipLotInfos = homePageDipLotInfoService.selectHomePageDipLotInfoList(new HomePageDipLotInfo());
        List<HomePageDrgLotInfo> allHomePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(new HomePageDrgLotInfo());
        //获取科室数据
        List<SysDept> allSysDepts = sysDeptService.selectDeptList(new SysDept());
        //定义数据
        //dip统筹基金收入
        BigDecimal dipPoolOfIncome = new BigDecimal(0);
        //统筹基金收入变化
        BigDecimal poolOfIncomeChange = new BigDecimal(0);
        //原统筹支付费用
        BigDecimal oldPoolOfIncome = new BigDecimal(0);
        //总费用
        BigDecimal totalAmount = new BigDecimal(0);

        for (MedicalHomePage medicalHomePage : homePages) {
            //获取分组结果信息
            HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, medicalHomePage.getAdmissionNo());
            //DIP不存在替换为DRG
            if (homePageDipLotInfo == null) {
                HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, medicalHomePage.getAdmissionNo());
                if (homePageDrgLotInfo != null) {
                    HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                    homePageDipLotInfo = homePageDipLotInfo1;
                }
            }
            if (homePageDipLotInfo != null) {
                //原dip统筹基金插入
                oldPoolOfIncome = oldPoolOfIncome.add(homePageDipLotInfo.getOldPoolOfIncome());
                //统筹基金收入插入
                BigDecimal dipPoolOfIncomeNew = homePageDipLotInfo.getGroupPoolOfIncome();

                if (dipPoolOfIncomeNew.compareTo(new BigDecimal(0)) < 0) {
                    dipPoolOfIncomeNew = new BigDecimal(0);
                }
                dipPoolOfIncome = dipPoolOfIncome.add(dipPoolOfIncomeNew);
                //总费用插入
                totalAmount = totalAmount.add(homePageDipLotInfo.getTotalAmount());
            }
        }
        //统筹基金收入变化插入
        poolOfIncomeChange = dipPoolOfIncome.subtract(oldPoolOfIncome);
//        if (poolOfIncomeChange.compareTo(new BigDecimal(0)) < 0) {
//            poolOfIncomeChange = poolOfIncomeChange.negate();
//        }
        //定义结果数据集合
        Map<String, SimulatedVo> simulatedVos = new LinkedHashMap<>();
        //装配科室数据
        if (type.equals("dept")) {
            SimulatedVo simulatedVo = new SimulatedVo();
            simulatedVo.setDepartmentName("全部科室");
            simulatedVo.setTotalAmount(totalAmount);
            simulatedVo.setDipPoolOfIncome(dipPoolOfIncome);
            simulatedVo.setPoolOfIncomeChange(poolOfIncomeChange);
            simulatedVo.setOldPoolOfIncome(oldPoolOfIncome);
            simulatedVos.put("全部科室", simulatedVo);

            for (MedicalHomePage medicalHomePage : homePages) {
                //获取分组结果信息
                HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, medicalHomePage.getAdmissionNo());
                //DIP不存在替换为DRG
                if (homePageDipLotInfo == null) {
                    HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, medicalHomePage.getAdmissionNo());
                    if (homePageDrgLotInfo != null) {
                        HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                        homePageDipLotInfo = homePageDipLotInfo1;
                    }
                }
                if (homePageDipLotInfo != null) {
                    if (simulatedVos.containsKey(medicalHomePage.getDeptName())) {
                        SimulatedVo simulatedVo1 = simulatedVos.get(medicalHomePage.getDeptName());
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome().add(simulatedVo1.getOldPoolOfIncome()));
                        simulatedVo1.setTotalAmount(simulatedVo1.getTotalAmount().add(homePageDipLotInfo.getTotalAmount()));
                        simulatedVo1.setDipPoolOfIncome(simulatedVo1.getDipPoolOfIncome().add(homePageDipLotInfo.getGroupPoolOfIncome()));
                    } else {
                        SimulatedVo simulatedVo1 = new SimulatedVo();
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome());
                        simulatedVo1.setTotalAmount(homePageDipLotInfo.getTotalAmount());
                        simulatedVo1.setDepartmentName(medicalHomePage.getDeptName());
                        SysDept sysDept = sysDeptService.isExist(allSysDepts, medicalHomePage.getDeptName());
                        if (sysDept != null)
                            simulatedVo1.setDeptId(String.valueOf(sysDept.getDeptId()));
                        simulatedVo1.setDipPoolOfIncome(homePageDipLotInfo.getGroupPoolOfIncome());
                        simulatedVos.put(medicalHomePage.getDeptName(), simulatedVo1);
                    }

                }
            }
            return this.dealSimulatedVos(totalAmount, poolOfIncomeChange, dipPoolOfIncome, oldPoolOfIncome, simulatedVos);
        } else if (type.equals("dip")) {
            SimulatedVo simulatedVo = new SimulatedVo();
            simulatedVo.setTotalAmount(totalAmount);
            simulatedVo.setDipPoolOfIncome(dipPoolOfIncome);
            simulatedVo.setPoolOfIncomeChange(poolOfIncomeChange);
            simulatedVo.setOldPoolOfIncome(oldPoolOfIncome);
            simulatedVo.setGroupCode("全部病种");
            simulatedVo.setGroupName("全部病种");
            simulatedVos.put("全部病种", simulatedVo);
            for (MedicalHomePage medicalHomePage : homePages) {
                //获取分组结果信息
                HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, medicalHomePage.getAdmissionNo());
                //DIP不存在替换为DRG
                if (homePageDipLotInfo == null) {
                    HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, medicalHomePage.getAdmissionNo());
                    if (homePageDrgLotInfo != null) {
                        HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                        homePageDipLotInfo = homePageDipLotInfo1;
                    }
                }
                if (homePageDipLotInfo != null) {
                    if (simulatedVos.containsKey(homePageDipLotInfo.getDipDiseCode())) {
                        SimulatedVo simulatedVo1 = simulatedVos.get(homePageDipLotInfo.getDipDiseCode());
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome().add(simulatedVo1.getOldPoolOfIncome()));
                        simulatedVo1.setTotalAmount(simulatedVo1.getTotalAmount().add(homePageDipLotInfo.getTotalAmount()));
                        simulatedVo1.setDipPoolOfIncome(simulatedVo1.getDipPoolOfIncome().add(homePageDipLotInfo.getGroupPoolOfIncome()));
                    } else {
                        SimulatedVo simulatedVo1 = new SimulatedVo();
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome());
                        simulatedVo1.setTotalAmount(homePageDipLotInfo.getTotalAmount());
                        simulatedVo1.setGroupCode(homePageDipLotInfo.getDipDiseCode());
                        simulatedVo1.setGroupName(homePageDipLotInfo.getDipDiseName());
                        simulatedVo1.setDipPoolOfIncome(homePageDipLotInfo.getGroupPoolOfIncome());
                        simulatedVos.put(homePageDipLotInfo.getDipDiseCode(), simulatedVo1);
                    }

                }

            }

            return this.dealSimulatedVos(totalAmount, poolOfIncomeChange, dipPoolOfIncome, oldPoolOfIncome, simulatedVos);
        } else if ("doctor".equals(type)) {
            //处理医生分类
            //载入基本数据
            SimulatedVo simulatedVo = new SimulatedVo();
            simulatedVo.setTotalAmount(totalAmount);
            simulatedVo.setDipPoolOfIncome(dipPoolOfIncome);
            simulatedVo.setPoolOfIncomeChange(poolOfIncomeChange);
            simulatedVo.setOldPoolOfIncome(oldPoolOfIncome);
            simulatedVo.setDoctorName("全部医生");
            simulatedVos.put("全部医生", simulatedVo);
            for (MedicalHomePage medicalHomePage : homePages) {
                //获取分组结果信息
                HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, medicalHomePage.getAdmissionNo());
                //DIP不存在替换为DRG
                if (homePageDipLotInfo == null) {
                    HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, medicalHomePage.getAdmissionNo());
                    if (homePageDrgLotInfo != null) {
                        HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                        homePageDipLotInfo = homePageDipLotInfo1;
                    }
                }
                if (homePageDipLotInfo != null) {
                    if (simulatedVos.containsKey(medicalHomePage.getDoctorName())) {
                        SimulatedVo simulatedVo1 = simulatedVos.get(medicalHomePage.getDoctorName());
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome().add(simulatedVo1.getOldPoolOfIncome()));
                        simulatedVo1.setTotalAmount(simulatedVo1.getTotalAmount().add(homePageDipLotInfo.getTotalAmount()));
                        simulatedVo1.setDipPoolOfIncome(simulatedVo1.getDipPoolOfIncome().add(homePageDipLotInfo.getGroupPoolOfIncome()));
                    } else {
                        SimulatedVo simulatedVo1 = new SimulatedVo();
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome());
                        simulatedVo1.setTotalAmount(homePageDipLotInfo.getTotalAmount());
                        simulatedVo1.setDoctorName(medicalHomePage.getDoctorName());
                        simulatedVo1.setDoctorCode(medicalHomePage.getDoctorCode());
                        simulatedVo1.setDipPoolOfIncome(homePageDipLotInfo.getGroupPoolOfIncome());
                        simulatedVos.put(medicalHomePage.getDoctorName(), simulatedVo1);
                    }

                }

            }
            return this.dealSimulatedVos(totalAmount, poolOfIncomeChange, dipPoolOfIncome, oldPoolOfIncome, simulatedVos);
        } else {
            throw new RuntimeException(type + "类型位置,使用dip、doctor、dept");
        }

    }

    private ArrayList<SimulatedVo> dealSimulatedVos(BigDecimal totalAmount, BigDecimal poolOfIncomeChange, BigDecimal dipPoolOfIncome, BigDecimal oldPoolOfIncome, Map<String, SimulatedVo> simulatedVos) {
        for (SimulatedVo s : simulatedVos.values()) {
            //写入各部分统筹收入变化
            if (s.getPoolOfIncomeChange() == null) {
                s.setPoolOfIncomeChange(s.getDipPoolOfIncome().subtract(s.getOldPoolOfIncome()));
            }
            //写入各部分占比
            if (totalAmount.compareTo(new BigDecimal(0)) != 0) {
                s.setAmountProportion(s.getTotalAmount().divide(totalAmount, 4, BigDecimal.ROUND_UP));
            }
            if (dipPoolOfIncome.compareTo(new BigDecimal(0)) != 0) {
                s.setDipPoolOfIncomeProportion(s.getDipPoolOfIncome().divide(dipPoolOfIncome, 4, BigDecimal.ROUND_UP));
            }
            if (oldPoolOfIncome.compareTo(new BigDecimal(0)) != 0) {
                s.setOldPoolOfIncomeProportion(s.getOldPoolOfIncome().divide(oldPoolOfIncome, 4, BigDecimal.ROUND_UP));
            }
            if (poolOfIncomeChange.compareTo(new BigDecimal(0)) == 0) {
                s.setPoolOfIncomeChangeProportion(new BigDecimal(0));
            } else {
                if (poolOfIncomeChange.compareTo(new BigDecimal(0)) != 0) {
                    BigDecimal changeProportion = s.getPoolOfIncomeChange().divide(poolOfIncomeChange, 4, BigDecimal.ROUND_UP);
                    //    if (s.getPoolOfIncomeChange().compareTo(new BigDecimal(0)) < 0 && poolOfIncomeChange.compareTo(new BigDecimal(0)) < 0) {
                    s.setPoolOfIncomeChangeProportion(changeProportion.negate());
//                    } else {
//                        s.setPoolOfIncomeChangeProportion(changeProportion);
//                    }
                }
            }
            //写入各部分同比
        }
        ArrayList<SimulatedVo> results = new ArrayList<>(simulatedVos.values());
        return results;
    }

    public void selectOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String time) {
        MedicalFeedback medicalFeedback1 = new MedicalFeedback();
        MedicalHomePage medicalHomePage1 = new MedicalHomePage();
        if (sysDept != null) {
            medicalFeedback1.setDeptCode(sysDept.getDeptCode());
            //暂时设置为科室名称
            //medicalHomePage.setDeptCode(sysDept.getDeptCode());
            medicalHomePage1.setDeptName(sysDept.getDeptName());
        }
        if (StringUtils.isNotEmpty(time)) {
            if (time.length() == 7) {
                medicalHomePage1.setBillMouthStr(time);
            } else {
                medicalHomePage1.setBillYearStr(time);
            }
        }
        //定义数据
        //dip统筹基金收入
        BigDecimal dipPoolOfIncome = new BigDecimal(0);
        //统筹基金收入变化
        BigDecimal poolOfIncomeChange = new BigDecimal(0);
        //原统筹支付费用
        BigDecimal oldPoolOfIncome = new BigDecimal(0);
        //总费用
        BigDecimal totalAmount = new BigDecimal(0);
        //定义亏损费用
        BigDecimal lostHost = new BigDecimal(0);
        //亏损病例数
        int lostNumber = 0;
        //亏损科室数
        int lostDeptNumber = 0;
        //亏损科室数量
        Map<String, BigDecimal> sysDeptIncomes = new HashMap<>();

        //获取到总单信息
        //获取当前医保结算信息
        medicalHomePage1.setStatusCd(BusiConstants.SYSTEM_SETTLE);
        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageList(medicalHomePage1);
        //获取dip或者DRG信息
        List<HomePageDipLotInfo> allHomePageDipLotInfos = homePageDipLotInfoService.selectHomePageDipLotInfoList(new HomePageDipLotInfo());
        List<HomePageDrgLotInfo> allHomePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(new HomePageDrgLotInfo());
        for (MedicalHomePage medicalHomePage : homePages) {
            //获取分组结果信息
            HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, medicalHomePage.getAdmissionNo());
            //DIP不存在替换为DRG
            if (homePageDipLotInfo == null) {
                HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, medicalHomePage.getAdmissionNo());
                if (homePageDrgLotInfo != null) {
                    HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                    homePageDipLotInfo = homePageDipLotInfo1;
                }
            }
            if (homePageDipLotInfo != null) {
                //原dip统筹基金插入
                oldPoolOfIncome = oldPoolOfIncome.add(homePageDipLotInfo.getOldPoolOfIncome());
                //统筹基金收入插入
                dipPoolOfIncome = dipPoolOfIncome.add(homePageDipLotInfo.getGroupPoolOfIncome());
                //当前病例统筹变化
                BigDecimal change = homePageDipLotInfo.getPoolOfIncomeChange();
                //总费用插入
                totalAmount = totalAmount.add(homePageDipLotInfo.getTotalAmount());
                if (change.compareTo(new BigDecimal(0)) < 0) {
                    //如果统筹支付变化为负，记录病例
                    lostHost = lostHost.add(change);
                    lostNumber++;
                }
                //记录科室对应的金额变化
                this.recordSysdeptIncomes(homePageDipLotInfo.getDeptCode(), homePageDipLotInfo.getPoolOfIncomeChange(), sysDeptIncomes);
            }
        }
        //计算亏损科室数
        for (BigDecimal income : sysDeptIncomes.values()) {
            if (income.compareTo(new BigDecimal(0)) < 0) {
                lostDeptNumber++;
            }
        }

        //统筹基金收入变化插入
        poolOfIncomeChange = dipPoolOfIncome.subtract(oldPoolOfIncome);
        settleMentListOverVo.setOldPoolOfIncome(oldPoolOfIncome.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setDipPoolOfIncome(dipPoolOfIncome.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setTotalAmount(totalAmount.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setPoolOfIncomeChange(poolOfIncomeChange.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setLossCost(lostHost);
        settleMentListOverVo.setLostNumber((double) lostNumber);
        settleMentListOverVo.setLostDeptNumber(lostDeptNumber);
    }

    private void recordSysdeptIncomes(String deptCode, BigDecimal
            poolOfIncomeChange, Map<String, BigDecimal> sysDeptIncomes) {
        BigDecimal oldResult = new BigDecimal(0);
        if (sysDeptIncomes.containsKey(deptCode)) {
            oldResult = sysDeptIncomes.get(deptCode);
        }
        BigDecimal result = oldResult.add(poolOfIncomeChange);
        sysDeptIncomes.put(deptCode, result);
    }


    private MedicalFeedback isExist(List<MedicalFeedback> allMedicalFeedbacks, String admissionNo) {
        for (MedicalFeedback medicalFeedback : allMedicalFeedbacks) {
            if (medicalFeedback.getAdmissionNo().equals(admissionNo))
                return medicalFeedback;
        }
        return null;
    }

    @Override
    public DateVo selectAllDate(String type, String medicalType, String dateType) {
        List<Date> dates = new ArrayList<>();
        if ("3000".equals(medicalType)) {
            medicalType = "1000";
            if ("dischargeDate".equals(dateType)) {
                dates = medicalHomePageService.selectAllDischargeDate(medicalType);
            } else {
                dates = medicalFeedbackMapper.selectAllBIllDate();
            }

        } else {
            if ("dischargeDate".equals(dateType)) {
                dates = medicalHomePageService.selectAllDischargeDate(medicalType);
            } else {
                dates = medicalHomePageService.selectAllBillDate(medicalType);
            }
        }
        DateVo dateVo = new DateVo();
        if (!ListUtil.isListEmpty(dates)) {
            //进行判断
            if (StringUtils.isEmpty(type)) {
                DateUtils.getDateVo("month", dates, dateVo);
                DateUtils.getDateVo("year", dates, dateVo);
            } else {
                DateUtils.getDateVo(type, dates, dateVo);
            }
        }
        return dateVo;
    }

    @Override
    public List<MedicalFeedbackVo> exceptRemark(List<MedicalFeedback> medicalFeedbacks) {
        List<HomePageDipLotInfo> allHomePageDipLotInfos = homePageDipLotInfoService.selectHomePageDipLotInfoList(new HomePageDipLotInfo());
        List<HomePageDrgLotInfo> allHomePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(new HomePageDrgLotInfo());
        List<MedicalFeedbackVo> medicalFeedbackVos = medicalFeedbacks.stream().map((model) -> {
            MedicalFeedbackVo medicalFeedbackVo = new MedicalFeedbackVo();
            BeanUtils.copyProperties(model, medicalFeedbackVo);
            HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, model.getAdmissionNo());
            if (homePageDipLotInfo1 != null) {
                medicalFeedbackVo.setSimulateGroupCode(homePageDipLotInfo1.getDipDiseCode());
                medicalFeedbackVo.setSimulateGroupName(homePageDipLotInfo1.getDipDiseName());
                medicalFeedbackVo.setSimulateScore(homePageDipLotInfo1.getSettleRw());
                medicalFeedbackVo.setSimulateAmount(homePageDipLotInfo1.getSettleLevel());
                medicalFeedbackVo.setSimulateOriginalPlanPayAmount(homePageDipLotInfo1.getOldPoolOfIncome());
                //总费用差异

            }
            HomePageDrgLotInfo homePageDrgLotInfo1 = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, model.getAdmissionNo());
            if (homePageDrgLotInfo1 != null) {
                medicalFeedbackVo.setSimulateGroupCode(homePageDrgLotInfo1.getDrgDiseCode());
                medicalFeedbackVo.setSimulateGroupName(homePageDrgLotInfo1.getDrgDiseName());
                medicalFeedbackVo.setSimulateScore(homePageDrgLotInfo1.getSettleRw());
                medicalFeedbackVo.setSimulateAmount(homePageDrgLotInfo1.getSettleLevel());
                medicalFeedbackVo.setSimulateOriginalPlanPayAmount(homePageDrgLotInfo1.getOldPoolOfIncome());
                medicalFeedbackVo.setTotalDifference(medicalFeedbackVo.getMedicalPlanTotalAmount().subtract(homePageDrgLotInfo1.getTotalAmount()));
                //统筹支付差异
                medicalFeedbackVo.setMedicalPlanDifference(medicalFeedbackVo.getOriginalPlanPayAmount().subtract(homePageDrgLotInfo1.getOldPoolOfIncome()));

            }
            return medicalFeedbackVo;
        }).collect(Collectors.toList());
        return medicalFeedbackVos;
    }

    @Override
    @Transactional
    public void uploadMedicalFeedback(String url) {
        if (ShiroUtils.getIp() != null) {
            profileNew = CommonUtils.getLocation();
        }
        String urlNew = url.replace(profileNew, profile);
        List<MedicalFeedback> medicalFeedbacks = new ArrayList<>();
        InputStream is = null;
        try {
            is = new FileInputStream(new File(urlNew));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        ExcelUtil<MedicalFeedback> util = new ExcelUtil<MedicalFeedback>(MedicalFeedback.class);
        try {
            medicalFeedbacks = util.importExcel(is);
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
        for (MedicalFeedback medicalFeedback : medicalFeedbacks) {
            judgeNotNull(medicalFeedback);
        }
        //执行批量导入
        if (medicalFeedbacks.size() > 0) {
            for (int i = 0; i < medicalFeedbacks.size(); i++) {
                medicalFeedbackMapper.insertMedicalFeedback(medicalFeedbacks.get(i));
            }
        }

    }

    @Override
    public List<BigDecimal> calculateIncome(BigDecimal settleLevel, BigDecimal totalAmount, String AdmissionNo) {
//        ListFee listFee1 = new ListFee();
//        listFee1.setAdmissionNo(AdmissionNo);
//        List<ListFee> listFees = listFeeService.selectListFeeList(listFee1);
//        ListFee oldFee = new ListFee();
//        for (ListFee listFee : listFees) {
//            if ("FJ04".equals(listFee.getItemId())) {
//                oldFee = listFee;
//            }
//        }
        ListFees oldFee = new ListFees();
        oldFee = listFeesService.selectListFeesByItemType(AdmissionNo, "30010001");

        BigDecimal oldPoolOfIncome = new BigDecimal(0);
        BigDecimal dipPoolOfIncome = new BigDecimal(0);
        BigDecimal poolOfIncomeChange = new BigDecimal(0);
        List<BigDecimal> incomeResult = new ArrayList<>();
        if (!ObjectUtils.isEmpty(settleLevel)) {
            //原dip统筹基金插入
            oldPoolOfIncome = oldPoolOfIncome.add(oldFee.getCosts());
            //统筹基金收入插入
            dipPoolOfIncome = dipPoolOfIncome.add(settleLevel.subtract(totalAmount.subtract(oldFee.getCosts())));
            if (dipPoolOfIncome.compareTo(new BigDecimal(0)) < 0) {
                dipPoolOfIncome = new BigDecimal(0);
            }
            //统筹基金变化
            poolOfIncomeChange = dipPoolOfIncome.subtract(oldFee.getCosts());
        }//原dip统筹基金
        incomeResult.add(oldPoolOfIncome);
        //统筹基金收入插入
        incomeResult.add(dipPoolOfIncome);
        //统筹基金变化
        incomeResult.add(poolOfIncomeChange);
        return incomeResult;
    }

    @Override
    public List<Map<String, String>> selectAllAdmission(MedicalFeedback medicalFeedback, String isSame, String diagType, String diagTypeSim, String date) {
        // List<MedicalFeedback> medicalFeedbacks = selectMedicalFeedbackList(medicalFeedback);
        List<MedicalFeedback> medicalFeedbacks = this.selectMedicalFeedbackList2(medicalFeedback, diagType, diagTypeSim, date);
        List<Map<String, String>> result = new ArrayList<>();
        //去除medicalHomePageId和AdmissionNo
        for (MedicalFeedback medicalFeedback1 : medicalFeedbacks) {
            HashMap<String, String> resultMap = new HashMap<>();
            resultMap.put("medicalHomePageId", medicalFeedback1.getMedicalHomepageId());
            resultMap.put("admissionNo", medicalFeedback1.getAdmissionNo());
            result.add(resultMap);
        }
        return result;
    }

    /**
     * @description: 查询医保反馈列表，带时间
     * @Param : medicalFeedback
     * @Param : date
     * @Date: 2023/7/10 9:15
     * @Return: List<MedicalFeedback>
     */
    private List<MedicalFeedback> selectMedicalFeedbackList2(MedicalFeedback medicalFeedback, String diagType, String diagTypeSim, String date) {
        List<String> dateByRange = DateUtils.getDateByRange(date, "");
        List<MedicalFeedback> medicalFeedbacks = medicalFeedbackMapper.selectMedicalFeedbackListAndHomePageId(diagType, diagTypeSim, dateByRange.get(0), dateByRange.get(1));
        return medicalFeedbacks;
    }

    @Override
    public List<BigDecimal> calculateIncome1(BigDecimal oldFee, BigDecimal
            personFee, BigDecimal payLevel) {
        BigDecimal oldPoolOfIncome = new BigDecimal(0);
        BigDecimal dipPoolOfIncome = new BigDecimal(0);
        BigDecimal poolOfIncomeChange = new BigDecimal(0);
        List<BigDecimal> incomeResult = new ArrayList<>();
        if (!ObjectUtils.isEmpty(payLevel)) {
            //原dip统筹基金插入
            oldPoolOfIncome = oldPoolOfIncome.add(oldFee);
            //统筹基金收入插入
            dipPoolOfIncome = dipPoolOfIncome.add(payLevel.subtract(personFee));
            //统筹基金变化
            poolOfIncomeChange = dipPoolOfIncome.subtract(oldFee);
        }//原dip统筹基金
        incomeResult.add(oldPoolOfIncome);
        //统筹基金收入插入
        incomeResult.add(dipPoolOfIncome);
        //统筹基金变化
        incomeResult.add(poolOfIncomeChange);
        return incomeResult;
    }

    @Override
    public PageInfo<SimulatedVo> dealPage(int pageIndex, int pageSize, List<SimulatedVo> simulatedVos) {
        int total = simulatedVos.size();
        List<SimulatedVo> collect = simulatedVos.stream()
                .skip((long) (pageIndex - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
        //计算总页数
        int pageSum = total % pageSize == 0 ? total / pageSize : total / pageSize + 1;
        PageHelper.startPage(pageIndex, pageSize);
        PageInfo<SimulatedVo> pageInfo = new PageInfo<>(collect);
        //总记录数
        pageInfo.setTotal(total);
        //总页数
        pageInfo.setPages(pageSum);
        return pageInfo;
    }

    @Override
    @Transactional
    public void selectAllOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String unusualFlag, String date) {
//        //添加默认为本月分
//        String newDate = this.setDateCurrentMouth(date);
//        if (StringUtils.isEmpty(date)) {
//            date = newDate;
//        }
        //计算本期数据
        //添加医保基金统筹变化及亏损分布统计
        // this.selectOverView(sysDept, settleMentListOverVo, date);
        List<MedicalHomePage> homePages = this.selectOverView2(sysDept, settleMentListOverVo, unusualFlag, date);
        //添加入组结果统计的dip部分
        List<HomePageDipLotInfo> homePageDipLotInfos = homePages.stream().map(MedicalHomePage::getHomePageDipLotInfoSQL).filter(Objects::nonNull).collect(Collectors.toList());
        homePageDipLotInfoService.selectOverView2(homePageDipLotInfos, settleMentListOverVo);
        //添加入组结果统计的DRG部分
        List<HomePageDrgLotInfo> homePageDrgLotInfos = homePages.stream().map(MedicalHomePage::getHomePageDrgLotInfoSQL).filter(Objects::nonNull).collect(Collectors.toList());
        homePageDrgLotInfoService.selectOverView2(homePageDrgLotInfos, settleMentListOverVo);
        //添加质控部分
        //verifBatchService.selectOverView(sysDept, settleMentListOverVo, date);
        verifBatchService.selectOverView2(sysDept, settleMentListOverVo, unusualFlag, date);
        //计算同期数据
        //计算同期时间
        String lastDate = this.calculateLastDate(date);
        SettleMentListOverVo lastSettleMentListOverVo = new SettleMentListOverVo();
        //添加医保基金统筹变化及亏损分布统计
        // this.selectOverView(sysDept, lastSettleMentListOverVo, lastDate);
        List<MedicalHomePage> lastHomePages = this.selectOverView2(sysDept, lastSettleMentListOverVo, unusualFlag, lastDate);
        //添加入组结果统计的dip部分
        List<HomePageDipLotInfo> lastHomePageDipLotInfos = lastHomePages.stream().map(MedicalHomePage::getHomePageDipLotInfoSQL).filter(Objects::isNull).collect(Collectors.toList());
        homePageDipLotInfoService.selectOverView2(lastHomePageDipLotInfos, lastSettleMentListOverVo);
        //添加入组结果统计的DRG部分
        List<HomePageDrgLotInfo> lastHomePageDrgLotInfos = lastHomePages.stream().map(MedicalHomePage::getHomePageDrgLotInfoSQL).filter(Objects::isNull).collect(Collectors.toList());
        homePageDrgLotInfoService.selectOverView2(lastHomePageDrgLotInfos, lastSettleMentListOverVo);
        //添加质控部分
        verifBatchService.selectOverView2(sysDept, lastSettleMentListOverVo, unusualFlag, lastDate);
        //添加同期数据
        this.addLastOnYear(settleMentListOverVo, lastSettleMentListOverVo);
    }

    /*优化后统计*/
    private List<MedicalHomePage> selectOverView2(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String unusualFlag, String time) {
        MedicalFeedback medicalFeedback1 = new MedicalFeedback();
        MedicalHomePage medicalHomePage1 = new MedicalHomePage();
        if (sysDept != null) {
            medicalFeedback1.setDeptCode(sysDept.getDeptCode());
            //暂时设置为科室名称
            //medicalHomePage.setDeptCode(sysDept.getDeptCode());
            medicalHomePage1.setDeptName(sysDept.getDeptName());
        }
        if (StringUtils.isNotEmpty(time)) {
            if (time.length() == 7) {
                medicalHomePage1.setBillMouthStr(time);
            } else {
                medicalHomePage1.setBillYearStr(time);
            }
        }
        //定义数据
        //dip统筹基金收入
        BigDecimal dipPoolOfIncome = new BigDecimal(0);
        //统筹基金收入变化
        BigDecimal poolOfIncomeChange = new BigDecimal(0);
        //原统筹支付费用
        BigDecimal oldPoolOfIncome = new BigDecimal(0);
        //总费用
        BigDecimal totalAmount = new BigDecimal(0);
        //定义亏损费用
        BigDecimal lostHost = new BigDecimal(0);
        //亏损病例数
        int lostNumber = 0;
        //亏损科室数
        int lostDeptNumber = 0;
        //亏损科室数量
        Map<String, BigDecimal> sysDeptIncomes = new HashMap<>();

        //获取到总单信息
        //获取当前医保结算信息
        medicalHomePage1.setStatusCd(BusiConstants.SYSTEM_SETTLE);
        //计算本地医保/异地医保对应的编码
        if (StringUtils.isNotEmpty(unusualFlag)) {
            medicalHomePageService.dealIsLocalMedical(medicalHomePage1, unusualFlag);
            medicalHomePageService.dealVerifTypeCode(medicalHomePage1, "");
        }
        medicalHomePage1.setChange(null);
        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageDRGDIPList(medicalHomePage1);
        //获取dip或者DRG信息
        for (MedicalHomePage medicalHomePage : homePages) {
            //获取分组结果信息
            HomePageDipLotInfo homePageDipLotInfo = medicalHomePage.getHomePageDipLotInfoSQL();
            //DIP不存在替换为DRG
            if (homePageDipLotInfo == null) {
                HomePageDrgLotInfo homePageDrgLotInfo = medicalHomePage.getHomePageDrgLotInfoSQL();
                if (homePageDrgLotInfo != null) {
                    HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                    homePageDipLotInfo = homePageDipLotInfo1;
                }
            }
            if (homePageDipLotInfo != null) {
                //原dip统筹基金插入
                oldPoolOfIncome = oldPoolOfIncome.add(homePageDipLotInfo.getOldPoolOfIncome());
                //统筹基金收入插入
                dipPoolOfIncome = dipPoolOfIncome.add(homePageDipLotInfo.getGroupPoolOfIncome());
                //当前病例统筹变化
                BigDecimal change = homePageDipLotInfo.getPoolOfIncomeChange();
                //总费用插入
                totalAmount = totalAmount.add(homePageDipLotInfo.getTotalAmount());
                if (change.compareTo(new BigDecimal(0)) < 0) {
                    //如果统筹支付变化为负，记录病例
                    lostHost = lostHost.add(change);
                    lostNumber++;
                }
                //记录科室对应的金额变化
                this.recordSysdeptIncomes(homePageDipLotInfo.getDeptCode(), homePageDipLotInfo.getPoolOfIncomeChange(), sysDeptIncomes);
            }
        }
        //计算亏损科室数
        for (BigDecimal income : sysDeptIncomes.values()) {
            if (income.compareTo(new BigDecimal(0)) < 0) {
                lostDeptNumber++;
            }
        }

        //统筹基金收入变化插入
        poolOfIncomeChange = dipPoolOfIncome.subtract(oldPoolOfIncome);
        settleMentListOverVo.setOldPoolOfIncome(oldPoolOfIncome.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setDipPoolOfIncome(dipPoolOfIncome.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setTotalAmount(totalAmount.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setPoolOfIncomeChange(poolOfIncomeChange.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setLossCost(lostHost.divide(new BigDecimal(10000), 3, RoundingMode.HALF_UP));
        settleMentListOverVo.setLostNumber((double) lostNumber);
        settleMentListOverVo.setLostDeptNumber(lostDeptNumber);
        return homePages;
    }

    /*计算本地医保/异地医保对应的编码*/
    private void dealIsLocalMedical(MedicalHomePage medicalHomePage1, String unusualFlag) {
        if (StringUtils.isNotEmpty(unusualFlag)) {
            if ("local".equals(unusualFlag)) {
                medicalHomePage1.setIsLocalMedical("1000");
            } else if ("remote".equals(unusualFlag)) {
                medicalHomePage1.setIsLocalMedical("2000");
            }
        } else {
            medicalHomePage1.setIsLocalMedical("3000");
        }
    }

    @Override
    public String setDateCurrentMouth(String date) {
        if (StringUtils.isEmpty(date)) {
            Date now = new Date();
            SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyy-MM");
            return simpleDateFormat1.format(now);
        } else {
            return date;
        }
    }

    @Override
    public List<MedicalFeedbackVo> selectMedicalFeedbackListVo(String date, String dateNew, String diagType, String diagTypeSim, String isSame, Integer pageIndex, Integer pageSize) {
        // PageHelper.startPage(pageIndex, pageSize);
        List<MedicalFeedbackVo> medicalFeedbackVoDips = medicalFeedbackMapper.selectMedicalFeedbackListVoDip(date, dateNew, diagType, diagTypeSim);
        //PageHelper.clearPage();
        //PageHelper.startPage(pageIndex, pageSize);
        List<MedicalFeedbackVo> medicalFeedbackVoDrgs = medicalFeedbackMapper.selectMedicalFeedbackListVoDrg(date, dateNew, diagType, diagTypeSim);
        //PageHelper.clearPage();
        List<MedicalFeedbackVo> resultList = this.removeMedicalFeedback(medicalFeedbackVoDips, medicalFeedbackVoDrgs);
        for (MedicalFeedbackVo medicalFeedbackVo : resultList) {
            medicalFeedbackVo.setTotalDifference(medicalFeedbackVo.getMedicalPlanTotalAmount().subtract(medicalFeedbackVo.getSimulateMedicalPlanTotalAmount()));
            //统筹支付差异
            medicalFeedbackVo.setMedicalPlanDifference(medicalFeedbackVo.getOriginalPlanPayAmount().subtract(medicalFeedbackVo.getSimulateOriginalPlanPayAmount()));
            //判断分组一致性
            String medicalPlanGroupCode = medicalFeedbackVo.getMedicalPlanGroupCode();
            String simulateGroupCode = medicalFeedbackVo.getSimulateGroupCode();
            if (StringUtils.isNotEmpty(medicalPlanGroupCode) && StringUtils.isNotEmpty(simulateGroupCode)) {
                if (medicalPlanGroupCode.equals(simulateGroupCode)) {
                    medicalFeedbackVo.setIsSame("1000");
                } else {
                    medicalFeedbackVo.setIsSame("2000");
                }
            } else {
                medicalFeedbackVo.setIsSame("2000");
            }
        }
        resultList = this.dealFeedSame(resultList, isSame);
        return resultList;
    }

    @Override
    public List<BigDecimal> calculateIncomeInvokeUse(BigDecimal settleLevel, BigDecimal totalAmount, BigDecimal fundedIncomeAmount) {
        ListFee oldFee = new ListFee();
        oldFee.setCosts(fundedIncomeAmount);
        BigDecimal oldPoolOfIncome = new BigDecimal(0);
        BigDecimal dipPoolOfIncome = new BigDecimal(0);
        BigDecimal poolOfIncomeChange = new BigDecimal(0);
        List<BigDecimal> incomeResult = new ArrayList<>();
        if (!ObjectUtils.isEmpty(settleLevel)) {
            //原dip统筹基金插入
            oldPoolOfIncome = oldPoolOfIncome.add(oldFee.getCosts());
            //统筹基金收入插入
            dipPoolOfIncome = dipPoolOfIncome.add(settleLevel.subtract(totalAmount.subtract(oldFee.getCosts())));
            if (dipPoolOfIncome.compareTo(new BigDecimal(0)) < 0) {
                dipPoolOfIncome = new BigDecimal(0);
            }
            //统筹基金变化
            poolOfIncomeChange = dipPoolOfIncome.subtract(oldFee.getCosts());
        }//原dip统筹基金
        incomeResult.add(oldPoolOfIncome);
        //统筹基金收入插入
        incomeResult.add(dipPoolOfIncome);
        //统筹基金变化
        incomeResult.add(poolOfIncomeChange);
        return incomeResult;
    }

    @Override
    public void uploadMedicalFeedback2(MultipartFile file) {
        List<MedicalFeedback> medicalFeedbacks = new ArrayList<>();
        InputStream is = null;
        try {
            is = file.getInputStream();
        } catch (Exception e) {
            e.printStackTrace();
        }
        ExcelUtil<MedicalFeedback> util = new ExcelUtil<MedicalFeedback>(MedicalFeedback.class);
        try {
            medicalFeedbacks = util.importExcel(is);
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
        for (MedicalFeedback medicalFeedback : medicalFeedbacks) {
            judgeNotNull(medicalFeedback);
        }
        //执行批量导入
        if (medicalFeedbacks.size() > 0) {
            for (int i = 0; i < medicalFeedbacks.size(); i++) {
                medicalFeedbackMapper.insertMedicalFeedback(medicalFeedbacks.get(i));
            }
        }

    }

    /*判断医保导入数据的分组结果一致性*/
    private List<MedicalFeedbackVo> dealFeedSame(List<MedicalFeedbackVo> medicalFeedbackVos, String isSame) {
        if (StringUtils.isNotEmpty(isSame)) {
            List<MedicalFeedbackVo> feedList = new ArrayList<>();
            Iterator<MedicalFeedbackVo> iterator = medicalFeedbackVos.iterator();
            while (iterator.hasNext()) {
                MedicalFeedbackVo medicalFeedbackVo = iterator.next();
                String medicalPlanGroupCode = medicalFeedbackVo.getMedicalPlanGroupCode();
                String simulateGroupCode = medicalFeedbackVo.getSimulateGroupCode();
                if (StringUtils.isNotEmpty(medicalPlanGroupCode) && StringUtils.isNotEmpty(simulateGroupCode)) {
                    boolean sameFlag = medicalPlanGroupCode.equals(simulateGroupCode);
                    if (sameFlag && BusiConstants.MEDICALFEEDBACK_SAME.equals(isSame)) {
                        feedList.add(medicalFeedbackVo);
                    } else if ((!sameFlag) && BusiConstants.MEDICALFEEDBACK_NOTSAME.equals(isSame)) {
                        feedList.add(medicalFeedbackVo);
                    }
                }
            }
            return feedList;
        }
        return medicalFeedbackVos;
    }


    /*去除不合理的结果*/
    private List<MedicalFeedbackVo> removeMedicalFeedback(List<MedicalFeedbackVo> medicalFeedbackVoDips, List<MedicalFeedbackVo> medicalFeedbackVoDrgs) {
        Map<String, MedicalFeedbackVo> compreVoMap = new HashMap<>();
        for (MedicalFeedbackVo compreVoDrg : medicalFeedbackVoDrgs) {
            if (compreVoDrg.getMedicalPlanGroupCode() != null) {
                compreVoMap.put(compreVoDrg.getAdmissionNo(), compreVoDrg);
            }
        }
        for (MedicalFeedbackVo compreVoDip : medicalFeedbackVoDips) {
            if (compreVoDip.getMedicalPlanGroupCode() != null) {
                compreVoMap.put(compreVoDip.getAdmissionNo(), compreVoDip);
            }
        }
        List<MedicalFeedbackVo> medicalFeedbackVos = new ArrayList<>(compreVoMap.values());
        medicalFeedbackVos = medicalFeedbackVos.stream().sorted((x1, x2) -> {
            return (int) (x1.getMedicalFeedbackId() - x2.getMedicalFeedbackId());
        }).collect(Collectors.toList());
        return medicalFeedbackVos;
    }

    @Override
    public List<SimulatedVo> getAllOverPlan(String dateString, String unusualFlag, String poolOfIncomeChange, String type) {
        //如果没有设置时间，默认最新月
//        String newDate = this.setDateCurrentMouth(dateString);
//        if (StringUtils.isEmpty(dateString)) {
//            dateString = newDate;
//        }
        // List<SimulatedVo> simulatedVos = this.getOverPlan(dateString, type);
        List<SimulatedVo> simulatedVos = this.getOverPlan2(dateString, unusualFlag, poolOfIncomeChange, type);
        String lastDate = this.calculateLastDate(dateString);
        List<SimulatedVo> OldSimulatedVos = this.getOverPlan2(lastDate, unusualFlag, poolOfIncomeChange, type);
        this.addSimulatedLastOnYear(simulatedVos, OldSimulatedVos, type);
        return simulatedVos;
    }

    /*获取模拟入组分析优化接口*/
    private List<SimulatedVo> getOverPlan2(String dateString, String unusualFlag, String poolOfIncomeChange1, String type) {
        MedicalFeedback medicalFeedback1 = new MedicalFeedback();
        MedicalHomePage medicalHomePage1 = new MedicalHomePage();
        if (StringUtils.isNotEmpty(dateString)) {
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = null;
            if (dateString.length() == 7) {
                simpleDateFormat = new SimpleDateFormat("yyyy-MM");
                medicalFeedback1.setBillMouthStr(dateString);
                medicalHomePage1.setBillMouthStr(dateString);
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyy");
                medicalFeedback1.setBillYearStr(dateString);
                medicalHomePage1.setBillYearStr(dateString);
            }
            try {
                date = simpleDateFormat.parse(dateString);
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }
        //获取到总单信息
        medicalHomePage1.setStatusCd(BusiConstants.SYSTEM_SETTLE);
        if (StringUtils.isNotEmpty(unusualFlag)) {
            this.dealIsLocalMedical(medicalHomePage1, unusualFlag);
            //medicalHomePageService.dealVerifTypeCode(medicalHomePage1, "");
        }
        //List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageList(medicalHomePage1);
        medicalHomePage1.setChange(poolOfIncomeChange1);
        List<MedicalHomePage> homePages = medicalHomePageService.selectMedicalHomePageDRGDIPList(medicalHomePage1);
        //获取dip或者DRG信息
//        List<HomePageDipLotInfo> allHomePageDipLotInfos = homePageDipLotInfoService.selectHomePageDipLotInfoList(new HomePageDipLotInfo());
//        List<HomePageDrgLotInfo> allHomePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(new HomePageDrgLotInfo());
//        //获取科室数据
        List<SysDept> allSysDepts = sysDeptService.selectDeptList(new SysDept());
        //定义数据
        //dip统筹基金收入
        BigDecimal dipPoolOfIncome = new BigDecimal(0);
        //统筹基金收入变化
        BigDecimal poolOfIncomeChange = new BigDecimal(0);
        //原统筹支付费用
        BigDecimal oldPoolOfIncome = new BigDecimal(0);
        //总费用
        BigDecimal totalAmount = new BigDecimal(0);

        for (MedicalHomePage medicalHomePage : homePages) {
            //获取分组结果信息
            HomePageDipLotInfo homePageDipLotInfo = medicalHomePage.getHomePageDipLotInfoSQL();
            //DIP不存在替换为DRG
            if (homePageDipLotInfo == null) {
                HomePageDrgLotInfo homePageDrgLotInfo = medicalHomePage.getHomePageDrgLotInfoSQL();
                if (homePageDrgLotInfo != null) {
                    HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                    homePageDipLotInfo = homePageDipLotInfo1;
                }
            }
            if (homePageDipLotInfo != null) {
                //原dip统筹基金插入
                oldPoolOfIncome = oldPoolOfIncome.add(homePageDipLotInfo.getOldPoolOfIncome());
                //统筹基金收入插入
                BigDecimal dipPoolOfIncomeNew = homePageDipLotInfo.getGroupPoolOfIncome();

                if (dipPoolOfIncomeNew.compareTo(new BigDecimal(0)) < 0) {
                    dipPoolOfIncomeNew = new BigDecimal(0);
                }
                dipPoolOfIncome = dipPoolOfIncome.add(dipPoolOfIncomeNew);
                //总费用插入
                totalAmount = totalAmount.add(homePageDipLotInfo.getTotalAmount());
            }
        }
        //统筹基金收入变化插入
        poolOfIncomeChange = dipPoolOfIncome.subtract(oldPoolOfIncome);
//        if (poolOfIncomeChange.compareTo(new BigDecimal(0)) < 0) {
//            poolOfIncomeChange = poolOfIncomeChange.negate();
//        }
        //定义结果数据集合
        Map<String, SimulatedVo> simulatedVos = new LinkedHashMap<>();
        //装配科室数据
        if (type.equals("dept")) {
            SimulatedVo simulatedVo = new SimulatedVo();
            simulatedVo.setDepartmentName("全部科室");
            simulatedVo.setTotalAmount(totalAmount);
            simulatedVo.setDipPoolOfIncome(dipPoolOfIncome);
            simulatedVo.setPoolOfIncomeChange(poolOfIncomeChange);
            simulatedVo.setOldPoolOfIncome(oldPoolOfIncome);
            simulatedVos.put("全部科室", simulatedVo);

            for (MedicalHomePage medicalHomePage : homePages) {
                //获取分组结果信息
                HomePageDipLotInfo homePageDipLotInfo = medicalHomePage.getHomePageDipLotInfoSQL();
                //DIP不存在替换为DRG
                if (homePageDipLotInfo == null) {
                    HomePageDrgLotInfo homePageDrgLotInfo = medicalHomePage.getHomePageDrgLotInfoSQL();
                    ;
                    if (homePageDrgLotInfo != null) {
                        HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                        homePageDipLotInfo = homePageDipLotInfo1;
                    }
                }
                if (homePageDipLotInfo != null) {
                    if (simulatedVos.containsKey(medicalHomePage.getDeptName())) {
                        SimulatedVo simulatedVo1 = simulatedVos.get(medicalHomePage.getDeptName());
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome().add(simulatedVo1.getOldPoolOfIncome()));
                        simulatedVo1.setTotalAmount(simulatedVo1.getTotalAmount().add(homePageDipLotInfo.getTotalAmount()));
                        simulatedVo1.setDipPoolOfIncome(simulatedVo1.getDipPoolOfIncome().add(homePageDipLotInfo.getGroupPoolOfIncome()));
                    } else {
                        SimulatedVo simulatedVo1 = new SimulatedVo();
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome());
                        simulatedVo1.setTotalAmount(homePageDipLotInfo.getTotalAmount());
                        simulatedVo1.setDepartmentName(medicalHomePage.getDeptName());
                        SysDept sysDept = sysDeptService.isExist(allSysDepts, medicalHomePage.getDeptName());
                        if (sysDept != null) {
                            simulatedVo1.setDeptId(String.valueOf(sysDept.getDeptId()));
                        }
                        simulatedVo1.setDipPoolOfIncome(homePageDipLotInfo.getGroupPoolOfIncome());
                        simulatedVos.put(medicalHomePage.getDeptName(), simulatedVo1);
                    }

                }
            }
            return this.dealSimulatedVos(totalAmount, poolOfIncomeChange, dipPoolOfIncome, oldPoolOfIncome, simulatedVos);
        } else if (type.equals("dip")) {
            SimulatedVo simulatedVo = new SimulatedVo();
            simulatedVo.setTotalAmount(totalAmount);
            simulatedVo.setDipPoolOfIncome(dipPoolOfIncome);
            simulatedVo.setPoolOfIncomeChange(poolOfIncomeChange);
            simulatedVo.setOldPoolOfIncome(oldPoolOfIncome);
            simulatedVo.setGroupCode("全部病种");
            simulatedVo.setGroupName("全部病种");
            simulatedVos.put("全部病种", simulatedVo);
            for (MedicalHomePage medicalHomePage : homePages) {
                //获取分组结果信息
                HomePageDipLotInfo homePageDipLotInfo = medicalHomePage.getHomePageDipLotInfoSQL();
                //DIP不存在替换为DRG
                if (homePageDipLotInfo == null) {
                    HomePageDrgLotInfo homePageDrgLotInfo = medicalHomePage.getHomePageDrgLotInfoSQL();
                    if (homePageDrgLotInfo != null) {
                        HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                        homePageDipLotInfo = homePageDipLotInfo1;
                    }
                }
                if (homePageDipLotInfo != null) {
                    if (simulatedVos.containsKey(homePageDipLotInfo.getDipDiseCode())) {
                        SimulatedVo simulatedVo1 = simulatedVos.get(homePageDipLotInfo.getDipDiseCode());
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome().add(simulatedVo1.getOldPoolOfIncome()));
                        simulatedVo1.setTotalAmount(simulatedVo1.getTotalAmount().add(homePageDipLotInfo.getTotalAmount()));
                        simulatedVo1.setDipPoolOfIncome(simulatedVo1.getDipPoolOfIncome().add(homePageDipLotInfo.getGroupPoolOfIncome()));
                    } else {
                        SimulatedVo simulatedVo1 = new SimulatedVo();
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome());
                        simulatedVo1.setTotalAmount(homePageDipLotInfo.getTotalAmount());
                        simulatedVo1.setGroupCode(homePageDipLotInfo.getDipDiseCode());
                        simulatedVo1.setGroupName(homePageDipLotInfo.getDipDiseName());
                        simulatedVo1.setDipPoolOfIncome(homePageDipLotInfo.getGroupPoolOfIncome());
                        simulatedVos.put(homePageDipLotInfo.getDipDiseCode(), simulatedVo1);
                    }

                }

            }

            return this.dealSimulatedVos(totalAmount, poolOfIncomeChange, dipPoolOfIncome, oldPoolOfIncome, simulatedVos);
        } else if ("doctor".equals(type)) {
            //处理医生分类
            //载入基本数据
            SimulatedVo simulatedVo = new SimulatedVo();
            simulatedVo.setTotalAmount(totalAmount);
            simulatedVo.setDipPoolOfIncome(dipPoolOfIncome);
            simulatedVo.setPoolOfIncomeChange(poolOfIncomeChange);
            simulatedVo.setOldPoolOfIncome(oldPoolOfIncome);
            simulatedVo.setDoctorName("全部医生");
            simulatedVos.put("全部医生", simulatedVo);
            for (MedicalHomePage medicalHomePage : homePages) {
                //获取分组结果信息
                HomePageDipLotInfo homePageDipLotInfo = medicalHomePage.getHomePageDipLotInfoSQL();
                //DIP不存在替换为DRG
                if (homePageDipLotInfo == null) {
                    HomePageDrgLotInfo homePageDrgLotInfo = medicalHomePage.getHomePageDrgLotInfoSQL();
                    if (homePageDrgLotInfo != null) {
                        HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                        homePageDipLotInfo = homePageDipLotInfo1;
                    }
                }
                if (homePageDipLotInfo != null) {
                    if (simulatedVos.containsKey(medicalHomePage.getDoctorName())) {
                        SimulatedVo simulatedVo1 = simulatedVos.get(medicalHomePage.getDoctorName());
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome().add(simulatedVo1.getOldPoolOfIncome()));
                        simulatedVo1.setTotalAmount(simulatedVo1.getTotalAmount().add(homePageDipLotInfo.getTotalAmount()));
                        simulatedVo1.setDipPoolOfIncome(simulatedVo1.getDipPoolOfIncome().add(homePageDipLotInfo.getGroupPoolOfIncome()));
                    } else {
                        SimulatedVo simulatedVo1 = new SimulatedVo();
                        simulatedVo1.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome());
                        simulatedVo1.setTotalAmount(homePageDipLotInfo.getTotalAmount());
                        simulatedVo1.setDoctorName(medicalHomePage.getDoctorName());
                        simulatedVo1.setDoctorCode(medicalHomePage.getDoctorCode());
                        simulatedVo1.setDipPoolOfIncome(homePageDipLotInfo.getGroupPoolOfIncome());
                        simulatedVos.put(medicalHomePage.getDoctorName(), simulatedVo1);
                    }

                }

            }
            return this.dealSimulatedVos(totalAmount, poolOfIncomeChange, dipPoolOfIncome, oldPoolOfIncome, simulatedVos);
        } else {
            throw new RuntimeException(type + "类型位置,使用dip、doctor、dept");
        }
    }


    private void addSimulatedLastOnYear(List<SimulatedVo> simulatedVos, List<SimulatedVo> oldSimulatedVos, String type) {
        for (SimulatedVo simulatedVo : simulatedVos) {
            for (SimulatedVo oldSimulateVo : oldSimulatedVos) {
                if ("dept".equals(type)) {
                    if (simulatedVo.getDepartmentName().equals(oldSimulateVo.getDepartmentName())) {
                        if (oldSimulateVo.getTotalAmount().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setAmountOnYear(simulatedVo.getTotalAmount().divide(oldSimulateVo.getTotalAmount(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getDipPoolOfIncome().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setDipPoolOfIncomeOnYear(simulatedVo.getDipPoolOfIncome().divide(oldSimulateVo.getDipPoolOfIncome(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getOldPoolOfIncome().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setOldPoolOfIncomeOnYear(simulatedVo.getOldPoolOfIncome().divide(oldSimulateVo.getOldPoolOfIncome(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getPoolOfIncomeChange().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setPoolOfIncomeChangeOnYear(simulatedVo.getPoolOfIncomeChange().divide(oldSimulateVo.getPoolOfIncomeChange(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                    }
                } else if ("dip".equals(type)) {
                    if (simulatedVo.getGroupName().equals(oldSimulateVo.getGroupName())) {
                        if (oldSimulateVo.getTotalAmount().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setAmountOnYear(simulatedVo.getTotalAmount().divide(oldSimulateVo.getTotalAmount(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getDipPoolOfIncome().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setDipPoolOfIncomeOnYear(simulatedVo.getDipPoolOfIncome().divide(oldSimulateVo.getDipPoolOfIncome(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getOldPoolOfIncome().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setOldPoolOfIncomeOnYear(simulatedVo.getOldPoolOfIncome().divide(oldSimulateVo.getOldPoolOfIncome(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getPoolOfIncomeChange().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setPoolOfIncomeChangeOnYear(simulatedVo.getPoolOfIncomeChange().divide(oldSimulateVo.getPoolOfIncomeChange(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                    }
                } else if ("doctor".equals(type)) {
                    if (simulatedVo.getDoctorName().equals(oldSimulateVo.getDoctorName())) {
                        if (oldSimulateVo.getTotalAmount().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setAmountOnYear(simulatedVo.getTotalAmount().divide(oldSimulateVo.getTotalAmount(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getDipPoolOfIncome().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setDipPoolOfIncomeOnYear(simulatedVo.getDipPoolOfIncome().divide(oldSimulateVo.getDipPoolOfIncome(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getOldPoolOfIncome().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setOldPoolOfIncomeOnYear(simulatedVo.getOldPoolOfIncome().divide(oldSimulateVo.getOldPoolOfIncome(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                        if (oldSimulateVo.getPoolOfIncomeChange().compareTo(new BigDecimal(0)) != 0) {
                            simulatedVo.setPoolOfIncomeChangeOnYear(simulatedVo.getPoolOfIncomeChange().divide(oldSimulateVo.getPoolOfIncomeChange(), 4, BigDecimal.ROUND_HALF_UP));
                        }
                    }

                } else {

                }
            }
        }
    }

    private void addLastOnYear(SettleMentListOverVo settleMentListOverVo, SettleMentListOverVo
            lastSettleMentListOverVo) {
        //添加总费用同比
        if (lastSettleMentListOverVo.getTotalAmount().compareTo(new BigDecimal(0)) != 0) {
            settleMentListOverVo.setAmountOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getTotalAmount().divide(lastSettleMentListOverVo.getTotalAmount()))));
        }
        //dip统筹基金同比
        if (lastSettleMentListOverVo.getDipPoolOfIncome().compareTo(new BigDecimal(0)) != 0) {
            settleMentListOverVo.setDipPoolOfIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getDipPoolOfIncome().divide(lastSettleMentListOverVo.getDipPoolOfIncome()))));
        }
        //统筹基金收入变化同比
        if (lastSettleMentListOverVo.getPoolOfIncomeChange().compareTo(new BigDecimal(0)) != 0) {
            settleMentListOverVo.setPoolOfIncomeChangeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getPoolOfIncomeChange().divide(lastSettleMentListOverVo.getPoolOfIncomeChange()))));
        }
        //原统筹支付同比
        if (lastSettleMentListOverVo.getOldPoolOfIncome().compareTo(new BigDecimal(0)) != 0) {
            settleMentListOverVo.setOldPoolOfIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getOldPoolOfIncome().divide(lastSettleMentListOverVo.getOldPoolOfIncome()))));
        }
        //亏损费用同比
        if (lastSettleMentListOverVo.getLossCost().compareTo(new BigDecimal(0)) != 0) {
            settleMentListOverVo.setLossCostIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getLossCost().divide(lastSettleMentListOverVo.getLossCost()))));
        }
        //亏损数同比
        if (lastSettleMentListOverVo.getLostNumber() != null && lastSettleMentListOverVo.getLostNumber() != 0) {
            settleMentListOverVo.setLostNumberIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getLostNumber() / lastSettleMentListOverVo.getLostNumber())));
        }
        //亏损科室同比
        if (lastSettleMentListOverVo.getLostDeptNumber() != 0) {
            settleMentListOverVo.setLostDeptNumberIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getLostDeptNumber() / lastSettleMentListOverVo.getLostDeptNumber())));
        }
        //费用正常同比
        if (lastSettleMentListOverVo.getNormalCaseNumber() != null && lastSettleMentListOverVo.getNormalCaseNumber() != 0) {
            settleMentListOverVo.setNormalCaseNumberIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getNormalCaseNumber() / lastSettleMentListOverVo.getNormalCaseNumber())));
        }
        //费用高同比
        if (lastSettleMentListOverVo.getHighCaseNumber() != null && lastSettleMentListOverVo.getHighCaseNumber() != 0) {
            settleMentListOverVo.setHighCaseNumberIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getHighCaseNumber() / lastSettleMentListOverVo.getHighCaseNumber())));
        }
        //未入组同比
        if (lastSettleMentListOverVo.getProblemNumber() != 0) {
            settleMentListOverVo.setProblemNumberIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getProblemNumber() / lastSettleMentListOverVo.getProblemNumber())));
        }

        //质控清单总数同比
        if (lastSettleMentListOverVo.getVerifTotalNumber() != null && lastSettleMentListOverVo.getVerifTotalNumber() != 0) {
            settleMentListOverVo.setVerifTotalNumberIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getVerifTotalNumber() / lastSettleMentListOverVo.getVerifTotalNumber())));
        }

        //质控有问题数量同比
        if (lastSettleMentListOverVo.getVerifProblemNumber() != null && lastSettleMentListOverVo.getVerifProblemNumber() != 0) {
            settleMentListOverVo.setVerifProblemNumberIncomeOnYear(Double.valueOf(String.valueOf(settleMentListOverVo.getVerifProblemNumber() / lastSettleMentListOverVo.getVerifProblemNumber())));
        }
    }

    public String calculateLastDate(String date) {
        Date date1 = new Date();
        SimpleDateFormat simpleDateFormat = null;
        if (StringUtils.isNotEmpty(date)) {
            if (date.length() == 7) {
                simpleDateFormat = new SimpleDateFormat("yyyy-MM");
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyy");
            }
            try {
                date1 = simpleDateFormat.parse(date);
            } catch (ParseException e) {
                e.printStackTrace();
            }

            Calendar c = Calendar.getInstance();
            //过去一年
            c.setTime(date1);
            c.add(Calendar.YEAR, -1);
            Date y = c.getTime();
            return simpleDateFormat.format(y);
        } else {
            Date now = new Date();
            SimpleDateFormat simpleDateFormat1 = new SimpleDateFormat("yyyy-MM");
            Calendar c = Calendar.getInstance();
            //过去一年
            c.setTime(now);
            c.add(Calendar.YEAR, -1);
            Date lastYear = c.getTime();
            return simpleDateFormat1.format(lastYear);
        }
    }

    private void judgeNotNull(MedicalFeedback medicalFeedback) {
        if (StringUtils.isEmpty(medicalFeedback.getBillNo())) {
            throw new RuntimeException("结算流水号为空");
        }

        if (StringUtils.isEmpty(String.valueOf(medicalFeedback.getBillDate()))) {
            throw new RuntimeException("结算日期为空或格式错误（yyyy-MM-dd）");
        }
//        if (StringUtils.isEmpty(String.valueOf(medicalFeedback.getDischargeDate()))) {
//            throw new RuntimeException("出院时间为空或格式错误（yyyy-MM-dd）");
//        }
        if (StringUtils.isEmpty(medicalFeedback.getMedicalRecordId())) {
            throw new RuntimeException("病案号为空");
        }
        if (StringUtils.isEmpty(medicalFeedback.getPatientName())) {
            throw new RuntimeException("姓名为空");
        }
        //todo 出院科室处理
        if (StringUtils.isEmpty(medicalFeedback.getDeptName())) {
            throw new RuntimeException("出院科室为空");
        }
        //todo 医保类型处理
        if (StringUtils.isEmpty(medicalFeedback.getInsuranceTypeName())) {
            throw new RuntimeException("医保类型为空");
        }
        if (StringUtils.isEmpty(medicalFeedback.getMedicalPlanGroupCode())) {
            throw new RuntimeException("医保统筹入组编码为空");
        }
        if (StringUtils.isEmpty(medicalFeedback.getMedicalPlanGroupName())) {
            throw new RuntimeException("医保统筹入组名称为空");
        }
        if (StringUtils.isEmpty(medicalFeedback.getMedicalPlanSettRw())) {
            throw new RuntimeException("医保统筹结算RW为空");
        }
        if (StringUtils.isEmpty(String.valueOf(medicalFeedback.getMedicalPlanLevelAmount()))) {
            throw new RuntimeException("医保统筹支付标准为空或不为数字类型");
        }
        System.out.println(String.valueOf(medicalFeedback.getMedicalPlanShouldAmount()));
        if (StringUtils.isEmpty(String.valueOf(medicalFeedback.getMedicalPlanShouldAmount()))) {
            throw new RuntimeException("医保统筹应付金额（元）为空或不为数字类型");
        }
    }
}

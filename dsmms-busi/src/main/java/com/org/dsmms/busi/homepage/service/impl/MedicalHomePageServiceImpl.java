package com.org.dsmms.busi.homepage.service.impl;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.attr.domain.AttrValue;
import com.org.dsmms.busi.attr.service.IAttrValueService;
import com.org.dsmms.busi.common.domain.InsuranceTypeDict;
import com.org.dsmms.busi.common.domain.SettleDict;
import com.org.dsmms.busi.common.domain.SysJobBusi;
import com.org.dsmms.busi.common.mapper.LocalDiseaseDictMapper;
import com.org.dsmms.busi.common.mapper.SettleRatioDictMapper;
import com.org.dsmms.busi.common.mapper.SysJobBusiMapper;
import com.org.dsmms.busi.common.service.IInsuranceTypeDictService;
import com.org.dsmms.busi.common.service.IInterLogService;
import com.org.dsmms.busi.common.service.ISettleDictService;
import com.org.dsmms.busi.common.service.ISysJobBusiService;
import com.org.dsmms.busi.common.vo.exc.SettleDictExc;
import com.org.dsmms.busi.dip.domain.HomePageDipLotHis;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.dip.mapper.HomePageDipLotInfoMapper;
import com.org.dsmms.busi.dip.service.IHomePageDipLotHisService;
import com.org.dsmms.busi.dip.service.IHomePageDipLotInfoService;
import com.org.dsmms.busi.dip.vo.HomePageDipLotHisExc;
import com.org.dsmms.busi.dip.vo.HomePageDipLotInfoExc;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotHis;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotHisService;
import com.org.dsmms.busi.drg.service.IHomePageDrgLotInfoService;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.homepage.mapper.HomePageReviewMapper;
import com.org.dsmms.busi.homepage.mapper.MedicalHomePageHisMapper;
import com.org.dsmms.busi.homepage.mapper.MedicalHomePageMapper;
import com.org.dsmms.busi.homepage.mapper.VerifAuditBatchMapper;
import com.org.dsmms.busi.homepage.service.*;
import com.org.dsmms.busi.homepage.vo.*;
import com.org.dsmms.busi.homepage.vo.audit.problem.VerifAuditMedicalDetailBasicsVo;
import com.org.dsmms.busi.homepage.vo.exc.*;
import com.org.dsmms.busi.homepage.vo.req.SettlementListCompre;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.ListFeeVo;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.busi.settl.domain.*;
import com.org.dsmms.busi.settl.mapper.MedicalFeedbackMapper;
import com.org.dsmms.busi.settl.po.*;
import com.org.dsmms.busi.settl.service.*;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.settl.vo.DoctorGroupVo;
import com.org.dsmms.busi.settl.vo.PayByFoundVo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.busi.settl.vo.exc.MedicalFeedbackExc;
import com.org.dsmms.busi.settl.vo.exc.PatientInfoExc;
import com.org.dsmms.busi.settl.vo.exc.VisitInfoExc;
import com.org.dsmms.busi.settl.vo.invoke.InvokeBasicInformation;
import com.org.dsmms.busi.settl.vo.invoke.InvokeDiagOperFeeInformation;
import com.org.dsmms.busi.settl.vo.invoke.InvokeOtherInformation;
import com.org.dsmms.busi.settl.vo.operationAnalysis.*;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.busi.utils.EntityUtils;
import com.org.dsmms.busi.utils.NumberUtils;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.core.domain.entity.SysRole;
import com.org.dsmms.common.core.domain.entity.SysUser;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.ShiroUtils;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.common.utils.file.FileUtils;
import com.org.dsmms.common.utils.poi.ExcelUtil;
import com.org.dsmms.system.service.ISysDeptService;
import com.org.dsmms.system.service.ISysUserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;
import java.io.*;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

import static com.org.dsmms.busi.BusiConstants.REPORT_CODE_PARAM_MAP;


/**
 * 病案首页加结算主单信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-06
 */
@Service

public class MedicalHomePageServiceImpl implements IMedicalHomePageService {
    @Value("${dsmms.profile}")
    private String profile;
    @Value("${dsmms.profileNew}")
    private String profileNew;
    @Autowired
    private IPatientInfoService patientInfoService;
    @Resource
    private MedicalHomePageMapper medicalHomePageMapper;
    @Resource
    private HomePageDipLotInfoMapper homePageDipLotInfoMapper;
    @Autowired
    private IHomepageDiagnosisExtendService homepageDiagnosisExtendService;
    @Autowired
    IListOperationService listOperationService;
    @Autowired
    IListOperationDetailService listOperationDetailService;
    @Autowired
    private IInsuranceTypeDictService insuranceTypeDictService;
    @Autowired
    ISysUserService sysUserService;
    @Autowired
    @Lazy
    private IHomePageDipLotInfoService homePageDipLotInfoService;
    @Autowired
    @Lazy
    private IHomePageDrgLotInfoService homePageDrgLotInfoService;
    @Autowired
    private IListFeeService listFeeService;
    @Autowired
    private IListFeeExtService listFeeExtService;
    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    @Lazy
    private IVerifBatchService verifBatchService;
    @Autowired
    private IVerifBatchDetailService verifBatchDetailService;
    @Autowired
    private IMdedrecordsBabyInfoService mdedrecordsBabyInfoService;
    @Autowired
    private IMdedrecordsBrainInjuryService mdedrecordsBrainInjuryService;
    @Autowired
    private IMdedrecordsNursingDayService mdedrecordsNursingDayService;
    @Autowired
    private IMdedrecordsDischargeService mdedrecordsDischargeService;
    @Autowired
    private IMdedrecordsVentService mdedrecordsVentService;
    @Autowired
    private IMdedrecordsIcuService mdedrecordsIcuService;
    @Autowired
    private IMdedrecordsBooldService mdedrecordsBooldService;
    @Autowired
    @Lazy
    private IMedicalFeedbackService medicalFeedbackService;
    @Autowired
    private IAttrValueService attrValueService;
    @Autowired
    private ISettleDictService settleDictService;
    @Autowired
    private IHomepageDiagnosisService homepageDiagnosisService;
    @Autowired
    private IVerifRuleMultiService verifRuleMultiService;
    @Autowired
    private IMedrecordQualityService medrecordQualityService;
    @Autowired
    private IMedrecordDoctorInfoService medrecordDoctorInfoService;
    @Autowired
    private IHomePageDipLotHisService homePageDipLotHisService;
    @Autowired
    private IHomePageDrgLotHisService homePageDrgLotHisService;
    @Autowired
    private IVerifCodeBatchService verifCodeBatchService;
    @Autowired
    private IVerifCodeBatchDetailService verifCodeBatchDetailService;
    @Autowired
    private IMedrecordInhospInfoService medrecordInhospInfoService;
    @Autowired
    private VerifAuditBatchMapper verifAuditBatchMapper;
    @Autowired
    private IVerifAuditBatchDetailService verifAuditBatchDetailService;
    @Autowired
    private IHomePageReviewService homePageReviewService;
    @Autowired
    private IHomePageReviewHisService reviewHisService;
    @Autowired
    private MedicalFeedbackMapper medicalFeedbackMapper;
    @Autowired
    private LocalDiseaseDictMapper localDiseaseDictMapper;
    @Autowired
    private SettleRatioDictMapper settleRatioDictMapper;
    @Autowired
    private SysJobBusiMapper sysJobBusiMapper;
    @Autowired
    private ISysJobBusiService sysJobBusiService;
    @Autowired
    private HomePageReviewMapper homePageReviewMapper;
    @Autowired
    private IInterLogService interLogService;
    @Autowired
    private IListFeesService listFeesService;
    @Autowired
    private IHomepageDiagnosisesService homepageDiagnosisesService;
    @Autowired
    private IQueryMedicalService queryMedicalService;
    @Resource
    private MedicalHomePageHisMapper homePageHisMapper;
    @Autowired
    private IPatientInfoHisService patientHisService;
    @Autowired
    private IQueryMedicalHisService qryMedHisService;
    @Autowired
    private IHomepageDiagnosisExtendHisService diagnosisExtendHisService;
    @Autowired
    private IHomepageDiagnosisesHisService diagnosisesHisService;
    @Autowired
    private IListOperationHisService listOperationHisService;
    @Autowired
    private IListOperationDetailHisService listOperationDetailHisService;
    @Autowired
    private IListFeesHisService listFeesHisService;
    @Autowired
    private IListFeeHisService listFeeHisService;
    @Autowired
    private IListFeeExtHisService listFeeExtHisService;
    @Autowired
    private IMdedrecordsInfoService mdedrecordsInfoSer;
    @Autowired
    private IMdedrecordsInfoHisService mdedrecordsInfoHisSer;
    /**
     * 查询病案首页加结算主单信息
     *
     * @param medicalHomePageId 病案首页加结算主单信息主键
     * @return 病案首页加结算主单信息
     */
    @Override
    public MedicalHomePage selectMedicalHomePageByMedicalHomePageId(Long medicalHomePageId) {
        return medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(medicalHomePageId);
    }

    /**
     * 查询病案首页加结算主单信息列表
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 病案首页加结算主单信息
     */
    @Override
    public List<MedicalHomePage> selectMedicalHomePageList(MedicalHomePage medicalHomePage) {
        return medicalHomePageMapper.selectMedicalHomePageList(medicalHomePage);
    }

    /**
     * 新增病案首页加结算主单信息
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 结果
     */
    @Override
    public int insertMedicalHomePage(MedicalHomePage medicalHomePage) {
        return medicalHomePageMapper.insertMedicalHomePage(medicalHomePage);
    }

    /**
     * 修改病案首页加结算主单信息
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 结果
     */
    @Override
    public int updateMedicalHomePage(MedicalHomePage medicalHomePage) {

        return medicalHomePageMapper.updateMedicalHomePage(medicalHomePage);
    }

    /**
     * 批量删除病案首页加结算主单信息
     *
     * @param medicalHomePageIds 需要删除的病案首页加结算主单信息主键
     * @return 结果
     */
    @Override
    public int deleteMedicalHomePageByMedicalHomePageIds(String medicalHomePageIds) {
        return medicalHomePageMapper.deleteMedicalHomePageByMedicalHomePageIds(Convert.toStrArray(medicalHomePageIds));
    }

    /**
     * 删除病案首页加结算主单信息信息
     *
     * @param medicalHomePageId 病案首页加结算主单信息主键
     * @return 结果
     */
    @Override
    public int deleteMedicalHomePageByMedicalHomePageId(Long medicalHomePageId) {
        return medicalHomePageMapper.deleteMedicalHomePageByMedicalHomePageId(medicalHomePageId);
    }

    @Override
    public List<HomepageCompreVo> queryAll(String imdeptCode, String doctorCode, Integer hospitalTime, Boolean ShortAgain, String diagType) {
        //查询展示vo的medicalHomePage表种信息（主诊医师待确认）（已确认为当前系统上线人员）
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        //权限配置
        SysUser sysUser = ShiroUtils.getSysUser();
        List<SysRole> roles = sysUser.getRoles();
        if (BusiConstants.SYSTEM_ROLES_YS.equals(roles.get(0).getRoleKey())) {
            medicalHomePage.setDoctorName(sysUser.getUserName());
        }
        //查询部门信息
        if (StringUtils.isNotEmpty(imdeptCode)) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(imdeptCode));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                medicalHomePage.setDeptName(sysDept.getDeptName());
            }
        }
        medicalHomePage.setDoctorCode(doctorCode);
        medicalHomePage.setHospitalTime(hospitalTime);
        medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        List<MedicalHomePage> medicalHomePages = medicalHomePageMapper.selectMedicalHomePageList(medicalHomePage);
        List<HomePageDipLotInfo> allHomePageDipLotInfos = homePageDipLotInfoService.selectHomePageDipLotInfoList(new HomePageDipLotInfo());
        List<HomePageDrgLotInfo> allHomePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(new HomePageDrgLotInfo());
        ListFee listFee = new ListFee();
        listFee.setItemId("69");
        List<ListFee> allTotalAmount = listFeeService.selectListFeeList(listFee);
        //拼装vo
        List<HomepageCompreVo> homepageCompreVos = medicalHomePages.stream().map((homePage) -> {
            HomepageCompreVo homepageCompreVo = new HomepageCompreVo();
            //添加总费用
            for (ListFee fee : allTotalAmount) {
                if (fee.getAdmissionNo().equals(homePage.getAdmissionNo())) {
                    homePage.setTotalAmount(fee.getCosts());
                }
            }
            //medicalhomepage信息处理到vo种
            BeanUtils.copyProperties(homePage, homepageCompreVo);

            //设置主治医生
            homepageCompreVo.setAttending(homePage.getDoctorName());
            //设置修改时间
            homepageCompreVo.setUpdateDate(homePage.getCreateDate());
            //查询homePageDIpInfo信息
            HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, homePage.getAdmissionNo());

            HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, homePage.getAdmissionNo());
            if (homePageDipLotInfo == null) {
                if (homePageDrgLotInfo != null) {
                    HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                    //替换DRG为DIP信息
                    homePageDipLotInfo = homePageDipLotInfo1;
                }
            }

            //添加DIPLotInfo信息
            // 此处的入组编码和入组名称待确定（已确认）
//            BeanUtils.copyProperties(homePageDipLotInfo, homepageCompreVo);
            if (homePageDipLotInfo != null) {
                homepageCompreVo.setDipDiseCode(homePageDipLotInfo.getDipDiseCode());
                homepageCompreVo.setDipDiseName(homePageDipLotInfo.getDipDiseName());
                homepageCompreVo.setDiagType(homePageDipLotInfo.getDiagType());
                homepageCompreVo.setHospDayAv(homePageDipLotInfo.getHospDayAv());
                //添加实际住院日
                homepageCompreVo.setHospitalTime(homePage.getHospitalTime());
                //判断diagType,过滤非diagType信息
                if (!StringUtils.isEmpty(diagType)) {
                    if (!diagType.equals(homePageDipLotInfo.getDiagType())) {
                        return null;
                    }
                }
            }

            if (ObjectUtils.isEmpty(diagType) && ObjectUtils.isEmpty(homePageDipLotInfo)) {
                return homepageCompreVo;
            }
            // 拦截除15天内再入院病例的其他病例(已完成)
            //判断是否15天内再住院病例(已完成)
            if (ShortAgain) {
                List<MedicalHomePage> homePageAsSameHospitalNo = medicalHomePages.stream().filter((m) -> {
                    return m.getHospitalizedNo().equals(homePage.getHospitalizedNo());
                }).sorted((x1, x2) -> {
                    //根据距今天日期进行排序
                    long day1 = x1.getDischargeDate().getTime() / (1000 * 60 * 60 * 24) + 1;
                    long day2 = x2.getDischargeDate().getTime() / (1000 * 60 * 60 * 24) + 1;
                    return (int) (-(day1 - day2));
                }).collect(Collectors.toList());
                //计算相差天数
                if (homePageAsSameHospitalNo.size() > 1) {
                    Date admissionDate = homePageAsSameHospitalNo.get(0).getAdmissionDate();
                    Date dischargeDate = homePageAsSameHospitalNo.get(1).getDischargeDate();
                    long time = dischargeDate.getTime();
                    long time1 = admissionDate.getTime();
                    int day = (int) ((time - time1) / (1000 * 60 * 60 * 24)) + 1;
                    if (day > 15) {
                        return null;
                    }
                } else {
                    return null;
                }
            }
            //计算费用比
            BigDecimal payLevel = new BigDecimal(1);
            if (!ObjectUtils.isEmpty(homePageDipLotInfo)) {
                if (homePageDipLotInfo.getPayLevel() != null) {
                    payLevel = homePageDipLotInfo.getPayLevel();
                }
            }
            BigDecimal result = homePage.getTotalAmount().divide(payLevel, 4, BigDecimal.ROUND_DOWN);
            homepageCompreVo.setCostRatio(result);
            //计算实际住院日
            Date dischargeDate = homePage.getDischargeDate();
            long dischargeTime = dischargeDate.getTime();
            Date admissionDate = homePage.getAdmissionDate();
            long admissionDateTime = admissionDate.getTime();
            int day = (int) ((dischargeTime - admissionDateTime) / (1000 * 60 * 60 * 24)) + 1;
            //todo 设置实际住院时间
            // homepageCompreVo.setActualTime(String.valueOf(day));
            return homepageCompreVo;
        }).filter(Objects::nonNull).collect(Collectors.toList());
        dealListDesensit(homepageCompreVos);
        return homepageCompreVos;
    }

    @Override
    public MedicalHomePageVo queryByHomePageIdANDAdmissionNo(String medicalHomePageId, String admissionNo) {
        MedicalHomePageVo medicalHomePageVo = new MedicalHomePageVo();
        //查询MedicalHomePage
        MedicalHomePage medicalHomePage = medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        //拷贝medicalhomepage信息
        BeanUtils.copyProperties(medicalHomePage, medicalHomePageVo);
        //查询HomepageDiagnosisExtendVO信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = homepageDiagnosisesService.getHomePageDiagExtdVo(admissionNo);
        homePageDiagExtdVos.removeIf(next -> BusiConstants.DIAGNOSIS_TYPE_A10000.equals(next.getDiagnosisType()) || BusiConstants.DIAGNOSIS_TYPE_A11000.equals(next.getDiagnosisType()));
        medicalHomePageVo.setHomePageDiagExtdVos(homePageDiagExtdVos);
        //查询ListOperationVO信息
        List<ListOperation> listOperations = listOperationService.selectListOperationByHomePageIdANDAdmissionNo(admissionNo);
        List<ListOperationVoExc1> ListOperationVoExc1s = listOperations.stream().map((model) -> {
            ListOperationVoExc1 listOperationVoExc1 = new ListOperationVoExc1();
            BeanUtils.copyProperties(model, listOperationVoExc1);
            ListOperationDetail listOperationDetail = new ListOperationDetail();
            listOperationDetail.setListOperationId(model.getListOperationId());
            List<ListOperationDetail> listOperationDetails = listOperationDetailService.selectListOperationDetailList(listOperationDetail);
            if (listOperationDetails.size() > 0) {
                BeanUtils.copyProperties(listOperationDetails.get(0), listOperationVoExc1);
            }
            // 此处写ListOperationVo和domain不同的信息
            return listOperationVoExc1;
        }).collect(Collectors.toList());
        medicalHomePageVo.setListOperations(ListOperationVoExc1s);
        //添加dip信息
        HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoMapper.selectByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        medicalHomePageVo.setHomePageDipLotInfo(homePageDipLotInfo);
        //添加DRG信息
        HomePageDrgLotInfo homePageDrgLotInfo = new HomePageDrgLotInfo();
        homePageDrgLotInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<HomePageDrgLotInfo> homePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(homePageDrgLotInfo);
        //复制DRG信息到DIP中
        if (homePageDipLotInfo == null) {
            if (homePageDrgLotInfos.size() > 0) {
                HomePageDrgLotInfo homePageDrgLotInfo1 = homePageDrgLotInfos.get(0);
                homePageDipLotInfo = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo1);
                medicalHomePageVo.setHomePageDipLotInfo(homePageDipLotInfo);
            }
        }
        //添加总金额
        BigDecimal totalAmount = listFeesService.getTotalAmount(medicalHomePage.getAdmissionNo()).getCosts();
        medicalHomePageVo.setTotalAmount(totalAmount);
        // 添加患者基本信息
        PatientInfo patientInfo = new PatientInfo();
        patientInfo.setPatientId(medicalHomePage.getPatientId());
        List<PatientInfo> patientInfos = patientInfoService.selectPatientInfoList(patientInfo);
        if (patientInfos.size() > 0)
            medicalHomePageVo.setPatientInfo(patientInfos.get(0));
        //添加呼吸机
        MdedrecordsVent mdedrecordsVent = new MdedrecordsVent();
        mdedrecordsVent.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsVent> mdedrecordsVents = mdedrecordsVentService.selectMdedrecordsVentList(mdedrecordsVent);
        if (mdedrecordsVents.size() > 0)
            medicalHomePageVo.setMdedrecordsVent(mdedrecordsVents.get(0));
        //添加新生儿对象
        MdedrecordsBabyInfo mdedrecordsBabyInfo = new MdedrecordsBabyInfo();
        mdedrecordsBabyInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBabyInfo> mdedrecordsBabyInfos = mdedrecordsBabyInfoService.selectMdedrecordsBabyInfoList(mdedrecordsBabyInfo);
        if (mdedrecordsBabyInfos.size() > 0) {
            medicalHomePageVo.setMdedrecordsBabyInfo(mdedrecordsBabyInfos.get(0));
        }

        //计算费用比
        BigDecimal payLevel = new BigDecimal(1);
        if (!ObjectUtils.isEmpty(homePageDipLotInfo)) {
            if (homePageDipLotInfo.getPayLevel() != null) {
                payLevel = homePageDipLotInfo.getPayLevel();
            }
        }
        //计算实际住院日
        int actualDay = this.calculateActualDay(medicalHomePage);
        medicalHomePageVo.setActualDay(actualDay);
        BigDecimal result = totalAmount.divide(payLevel, 4, BigDecimal.ROUND_HALF_UP);
        medicalHomePageVo.setFeeRatio(result);
        //去除敏感信息
        dealDesensiteInformation(medicalHomePageVo, medicalHomePageVo.getPatientInfo(), null, medicalHomePageVo.getHomePageDiagExtdVos(), medicalHomePageVo.getListOperations());
        return medicalHomePageVo;
    }

    @Override
    public List<SettlementListCompreVo> querySettlementListCompre(SettlementListCompre settlementListCompre) {
        //导入基本信息
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        medicalHomePage.setAdmissionNo(settlementListCompre.getAdmissionNo());
        medicalHomePage.setMedicalRecordId(settlementListCompre.getMedicalRecordId());
        medicalHomePage.setYyId(settlementListCompre.getYyId());
        //查询部门信息
        if (StringUtils.isNotEmpty(settlementListCompre.getDeptId())) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(settlementListCompre.getDeptId()));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                medicalHomePage.setDeptName(sysDept.getDeptName());
            }
        }
        medicalHomePage.setDoctorCode(settlementListCompre.getDoctorCode());
        medicalHomePage.setDoctorName(settlementListCompre.getDoctorName());
        medicalHomePage.setCreateBy(settlementListCompre.getStaffCode());
        //时间转换设置
        if (StringUtils.isNotEmpty(settlementListCompre.getBillDate())) {
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = null;
            if (settlementListCompre.getBillDate().length() == 7) {
                medicalHomePage.setBillMouthStr(settlementListCompre.getBillDate());
                simpleDateFormat = new SimpleDateFormat("yyyy-MM");
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyy");
                medicalHomePage.setBillYearStr(settlementListCompre.getBillDate());
            }
            try {
                date = simpleDateFormat.parse(settlementListCompre.getBillDate());
            } catch (ParseException e) {
                e.printStackTrace();
            }
            // medicalHomePage.setBillDate(date);
        }
        // List<MedicalHomePage> homePages = this.selectMedicalHomePageList(medicalHomePage);
        List<MedicalHomePage> homePages = medicalHomePageMapper.selectMedicalHomePageListCompreUse(medicalHomePage);
        //进行重点追踪的去除
        String focusOnTrack = settlementListCompre.getFocusOnTrack();
        String dipCode = settlementListCompre.getDipCode();
        //查询所有的homePages
        List<HomePageDipLotInfo> allHomePageDipLotInfos = homePageDipLotInfoService.selectHomePageDipLotInfoList(new HomePageDipLotInfo());
        List<HomePageDrgLotInfo> allHomePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(new HomePageDrgLotInfo());
        List<SettlementListCompreVo> settlementListCompreVos = homePages.stream().map((homePage) -> {
            HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, homePage.getAdmissionNo());
            //替换为DRG
            if (homePageDipLotInfo == null) {
                HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, homePage.getAdmissionNo());
                if (homePageDrgLotInfo != null) {
                    HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                    homePageDipLotInfo = homePageDipLotInfo1;
                }
            }
            SettlementListCompreVo settlementListCompreVo = new SettlementListCompreVo();
            BeanUtils.copyProperties(homePage, settlementListCompreVo);
            if (!ObjectUtils.isEmpty(homePageDipLotInfo)) {
                if (StringUtils.isNotEmpty(focusOnTrack) && (!focusOnTrack.equals(homePageDipLotInfo.getDiagType()))) {
                    return null;
                } else if (StringUtils.isNotEmpty(dipCode) && (!dipCode.equals(homePageDipLotInfo.getDipDiseCode()))) {
                    return null;
                } else {
                    //支付标准为空指定
                    if (homePageDipLotInfo.getPayLevel() == null) {
                        homePageDipLotInfo.setPayLevel(new BigDecimal(1));
                    }
                    settlementListCompreVo.setDipCode(homePageDipLotInfo.getDipDiseCode());
                    settlementListCompreVo.setDipName(homePageDipLotInfo.getDipDiseName());
                    settlementListCompreVo.setFocusOnTrack(homePageDipLotInfo.getDiagTypeName());
                    settlementListCompreVo.setTotalAmount(homePageDipLotInfo.getTotalAmount());
                    settlementListCompreVo.setDipPoolOfIncome(homePageDipLotInfo.getGroupPoolOfIncome());
                    settlementListCompreVo.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome());
                    settlementListCompreVo.setPoolOfIncomeChange(homePageDipLotInfo.getPoolOfIncomeChange());
                    settlementListCompreVo.setMainOperName(homePageDipLotInfo.getOperName());
                    settlementListCompreVo.setMainDiagName(homePageDipLotInfo.getDiagName());

                    return settlementListCompreVo;
                }
            } else if ((StringUtils.isNotEmpty(focusOnTrack) && !ObjectUtils.isEmpty(homePageDipLotInfo)) || (StringUtils.isNotEmpty(dipCode) && !ObjectUtils.isEmpty(homePageDipLotInfo))) {
                return null;
            } else {
                return settlementListCompreVo;
            }
        }).filter(Objects::nonNull).collect(Collectors.toList());
        dealListDesensit(settlementListCompreVos);
        return settlementListCompreVos;
    }

    @Override
    public SettlementListDetailVo queryByAdmissionNo(String medicalHomePageId, String admissionNo) {
        SettlementListDetailVo settlementListDetailVo = new SettlementListDetailVo();

        //查询MedicalHomePage
        MedicalHomePage medicalHomePage = medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        medicalHomePage = this.dealTranConstantsData(medicalHomePage);
        //拷贝medicalhomepage信息
        BeanUtils.copyProperties(medicalHomePage, settlementListDetailVo);
        //查询HomepageDiagnosisExtendVO信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = homepageDiagnosisesService.getHomePageDiagExtdVo(admissionNo);
        //查询审核结果
        HomePageReview queryReview = new HomePageReview();
        queryReview.setAdmissionNo(admissionNo);
        List<HomePageReview> homePageReviews = homePageReviewService.selectHomePageReviewList(queryReview);
        if (!ListUtil.isListEmpty(homePageReviews)) {
            settlementListDetailVo.setHomepageReview(Integer.valueOf(homePageReviews.get(0).getReviewStatus()));
        }
        //转移中医西医信息位置
        List<HomePageDiagExtdVo> newHomePageDiagExtdVos = homepageDiagnosisExtendService.dealOutPatient(homePageDiagExtdVos, settlementListDetailVo);
        settlementListDetailVo.setHomePageDiagExtdVos(newHomePageDiagExtdVos);

        //查询ListOperationVO信息
        List<ListOperation> listOperations = listOperationService.selectListOperationByHomePageIdANDAdmissionNo(admissionNo);
        List<ListOperationVoExc1> ListOperationVoExc1s = listOperations.stream().map((model) -> {
            ListOperationVoExc1 listOperationVoExc1 = new ListOperationVoExc1();
            BeanUtils.copyProperties(model, listOperationVoExc1);
            ListOperationDetail listOperationDetail = new ListOperationDetail();
            listOperationDetail.setListOperationId(model.getListOperationId());
            List<ListOperationDetail> listOperationDetails = listOperationDetailService.selectListOperationDetailList(listOperationDetail);
            if (listOperationDetails.size() > 0) {
                BeanUtils.copyProperties(listOperationDetails.get(0), listOperationVoExc1);
            }
            //麻醉方式替换
            this.dealTranConstantsDataListOperation(listOperationVoExc1);
            // 此处写ListOperationVo和domain不同的信息
            return listOperationVoExc1;
        }).collect(Collectors.toList());
        settlementListDetailVo.setListOperations(ListOperationVoExc1s);

        //添加dip信息
        HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoMapper.selectByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        settlementListDetailVo.setHomePageDipLotInfo(homePageDipLotInfo);
        //添加DRG信息
        HomePageDrgLotInfo homePageDrgLotInfo = new HomePageDrgLotInfo();
        homePageDrgLotInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<HomePageDrgLotInfo> homePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(homePageDrgLotInfo);
        //复制DRG信息到DIP中
        if (homePageDipLotInfo == null) {
            if (homePageDrgLotInfos.size() > 0) {
                HomePageDrgLotInfo homePageDrgLotInfo1 = homePageDrgLotInfos.get(0);
                homePageDipLotInfo = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo1);
                settlementListDetailVo.setHomePageDipLotInfo(homePageDipLotInfo);
            }
        }
        //添加listFee信息
        List<ListFeeVo> listFeeVos = listFeesService.getListFeeVo(medicalHomePage.getAdmissionNo());
        //处理ListFees信息
        List<PayByFoundVo> payByFoundVos = listFeeService.dealListFeeToPayByFoundVo(listFeeVos);
        settlementListDetailVo.setPayByFoundVos(payByFoundVos);
        settlementListDetailVo.setListFees(listFeeVos);
        //todo 添加质控信息
        VerifBatch verifBatch = new VerifBatch();
        verifBatch.setObjOtherId(admissionNo);
        List<VerifBatch> verifBatches = verifBatchService.selectVerifBatchList(verifBatch);
        if (verifBatches.size() > 0) {
            settlementListDetailVo.setVerifBatch(verifBatches.get(0));
            VerifBatchDetail verifBatchDetail = new VerifBatchDetail();
            verifBatchDetail.setVerifBatchId(verifBatches.get(0).getVerifBatchId());
            List<VerifBatchDetail> verifBatchDetails = verifBatchDetailService.selectVerifBatchDetailList(verifBatchDetail);
            settlementListDetailVo.setVerifBatchDetails(verifBatchDetails);
        }

        if (!ObjectUtils.isEmpty(homePageDipLotInfo)) {
            //添加Income 信息
            settlementListDetailVo.setTotalAmount(homePageDipLotInfo.getTotalAmount());
            settlementListDetailVo.setOldPoolOfIncome(homePageDipLotInfo.getOldPoolOfIncome());
            settlementListDetailVo.setDipPoolOfIncome(homePageDipLotInfo.getGroupPoolOfIncome());
            settlementListDetailVo.setPoolOfIncomeChange(homePageDipLotInfo.getPoolOfIncomeChange());
            //添加结算方式对象
            SettleDict settleDict = new SettleDict();
            settleDict.setSettleCode(homePageDipLotInfo.getSettCode());
            settleDict.setSettleTypeCode(homePageDipLotInfo.getDiagType());
            List<SettleDict> settleDicts = settleDictService.selectSettleDictList(settleDict);
            if (settleDicts.size() > 0) {
                settlementListDetailVo.setSettleDict(settleDicts.get(0));
            }
        }
        //todo 添加患者基本信息
        PatientInfo patientInfo = new PatientInfo();
        patientInfo.setPatientId(medicalHomePage.getPatientId());
        List<PatientInfo> patientInfos = patientInfoService.selectPatientInfoList(patientInfo);
        this.dealTranConstantsDataPatientInfo(patientInfos.get(0));
        if (patientInfos.size() > 0)
            settlementListDetailVo.setPatientInfo(patientInfos.get(0));
        //添加新生儿对象
        MdedrecordsBabyInfo mdedrecordsBabyInfo = new MdedrecordsBabyInfo();
        mdedrecordsBabyInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBabyInfo> mdedrecordsBabyInfos = mdedrecordsBabyInfoService.selectMdedrecordsBabyInfoList(mdedrecordsBabyInfo);
        if (mdedrecordsBabyInfos.size() > 0)
            settlementListDetailVo.setMdedrecordsBabyInfo(mdedrecordsBabyInfos.get(0));
        //添加昏迷时间表
        MdedrecordsBrainInjury mdedrecordsBrainInjury = new MdedrecordsBrainInjury();
        mdedrecordsBrainInjury.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBrainInjury> mdedrecordsBrainInjuries = mdedrecordsBrainInjuryService.selectMdedrecordsBrainInjuryList(mdedrecordsBrainInjury);
        if (mdedrecordsBrainInjuries.size() > 0)
            settlementListDetailVo.setMdedrecordsBrainInjury(mdedrecordsBrainInjuries.get(0));
        //添加护理天数
        MdedrecordsNursingDay mdedrecordsNursingDay = new MdedrecordsNursingDay();
        mdedrecordsNursingDay.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsNursingDay> mdedrecordsNursingDays = mdedrecordsNursingDayService.selectMdedrecordsNursingDayList(mdedrecordsNursingDay);
        if (mdedrecordsNursingDays.size() > 0)
            settlementListDetailVo.setMdedrecordsNursingDay(mdedrecordsNursingDays.get(0));
        //添加离院天数
        MdedrecordsDischarge mdedrecordsDischarge = new MdedrecordsDischarge();
        mdedrecordsDischarge.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsDischarge> mdedrecordsDischarges = mdedrecordsDischargeService.selectMdedrecordsDischargeList(mdedrecordsDischarge);
        if (mdedrecordsDischarges.size() > 0)
            settlementListDetailVo.setMdedrecordsDischarge(mdedrecordsDischarges.get(0));
        //添加呼吸机
        MdedrecordsVent mdedrecordsVent = new MdedrecordsVent();
        mdedrecordsVent.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsVent> mdedrecordsVents = mdedrecordsVentService.selectMdedrecordsVentList(mdedrecordsVent);
        if (mdedrecordsVents.size() > 0)
            settlementListDetailVo.setMdedrecordsVent(mdedrecordsVents.get(0));
        //添加ICU
        MdedrecordsIcu mdedrecordsIcu = new MdedrecordsIcu();
        mdedrecordsIcu.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsIcu> mdedrecordsIcus = mdedrecordsIcuService.selectMdedrecordsIcuList(mdedrecordsIcu);
        settlementListDetailVo.setMdedrecordsIcus(mdedrecordsIcus);
        //添加血液对象
        MdedrecordsBoold mdedrecordsBoold = new MdedrecordsBoold();
        mdedrecordsBoold.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBoold> mdedrecordsBoolds = mdedrecordsBooldService.selectMdedrecordsBooldList(mdedrecordsBoold);
        if (mdedrecordsBoolds.size() > 0) {
            settlementListDetailVo.setMdedrecordsBoold(mdedrecordsBoolds.get(0));
        }
        //添加审核结果计算信息
        VerifAuditBatch queryAudit = new VerifAuditBatch();
        queryAudit.setObjOtherId(admissionNo);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchList(queryAudit);
        if (!ListUtil.isListEmpty(verifAuditBatches)) {
            settlementListDetailVo.setVerifAuditBatch(verifAuditBatches.get(0));
        }
        VerifAuditBatchDetail queryAuditDetail = new VerifAuditBatchDetail();
        queryAuditDetail.setObjOtherId(admissionNo);
        List<VerifAuditBatchDetail> verifAuditBatchDetails = verifAuditBatchDetailService.selectVerifAuditBatchDetailList(queryAuditDetail);
        if (!ListUtil.isListEmpty(verifAuditBatchDetails)) {
            settlementListDetailVo.setVerifAuditBatchDetails(verifAuditBatchDetails);
        }
        //添加医保反馈对象
        MedicalFeedback medicalFeedback = new MedicalFeedback();
        medicalFeedback.setAdmissionNo(admissionNo);
        List<MedicalFeedback> medicalFeedbacks = medicalFeedbackService.selectMedicalFeedbackList(medicalFeedback);
        if (medicalFeedbacks.size() > 0) {
            //添加医保反馈对象的inCome信息
            MedicalFeedback medicalFeedback1 = medicalFeedbacks.get(0);
            if (medicalFeedback1.getMedicalFeedbackId() != null) {
                List<BigDecimal> feedBackIncomes = medicalFeedbackService.calculateIncome(medicalFeedback1.getMedicalPlanShouldAmount(), medicalFeedback1.getMedicalPlanTotalAmount(), admissionNo);
                medicalFeedback1.setOriginalPlanPayAmount(feedBackIncomes.get(0));
                medicalFeedback1.setDipPlanAsWholeAmount(feedBackIncomes.get(1));
                medicalFeedback1.setPoolOfIncomeChange(feedBackIncomes.get(2));
                //计算医保反馈对象费用比
                BigDecimal payLevel = medicalFeedback1.getMedicalPlanLevelAmount();
                BigDecimal totalAmountFeedBack = medicalFeedback1.getMedicalPlanTotalAmount();
                BigDecimal result = totalAmountFeedBack.divide(payLevel, 4, BigDecimal.ROUND_DOWN);
                medicalFeedback1.setFeeRatio(Double.parseDouble(result.toString()));
            }
            settlementListDetailVo.setMedicalFeedback(medicalFeedback1);
        }
        //计算费用比
        BigDecimal FeeRatio = homePageDipLotInfoService.calculateFeeRatio(homePageDipLotInfo);
        settlementListDetailVo.setFeeRatio(Double.parseDouble(FeeRatio.toString()));
        //计算实际住院日
        int actualDay = this.calculateActualDay(medicalHomePage);
        settlementListDetailVo.setActualDay(actualDay);
        //处理脱敏
        dealDesensiteInformation(settlementListDetailVo, settlementListDetailVo.getPatientInfo(), null, settlementListDetailVo.getHomePageDiagExtdVos(), settlementListDetailVo.getListOperations());
        return settlementListDetailVo;
    }


    private void dealTranConstantsDataListOperation(ListOperationVoExc1 listOperationVoExc1) {
        List<AttrValue> attrValues = attrValueService.selectAttrValuesByAttrId(201010110l);
        String valueName = attrValueService.findAttrValueName(attrValues, listOperationVoExc1.getAnaesthesiaType());
        listOperationVoExc1.setAnaesthesiaType(valueName);
    }

    private void dealTranConstantsDataPatientInfo(PatientInfo patientInfo) {
        //医保类型
        InsuranceTypeDict insuranceTypeDict = new InsuranceTypeDict();
        if (patientInfo.getInsuranceType() != null) {
            insuranceTypeDict.setInsuranceTypeCode(patientInfo.getInsuranceType());
            List<InsuranceTypeDict> insuranceTypeDicts = insuranceTypeDictService.selectInsuranceTypeDictList(insuranceTypeDict);
            patientInfo.setInsuranceType(insuranceTypeDicts.get(0).getInsuranceTypeCode());
        }
        //添加患者证件类别
        List<AttrValue> idType = attrValueService.selectAttrValuesByAttrId(20220124l);
        patientInfo.setCertificateType(attrValueService.findAttrValueName(idType, "0" + patientInfo.getCertificateType()));
        //添加关系
        List<AttrValue> relation = attrValueService.selectAttrValuesByAttrId(20220117l);
        patientInfo.setContactPersonRel1(attrValueService.findAttrValueName(relation, patientInfo.getContactPersonRel1()));
        //医保结算等级
        List<AttrValue> healInsurSettleLevel = attrValueService.selectAttrValuesByAttrId(20220122l);
        patientInfo.setHiSetlLv(attrValueService.findAttrValueName(healInsurSettleLevel, patientInfo.getHiSetlLv()));
//        //医保支付方式
//        List<AttrValue> healPayMethod = attrValueService.selectAttrValuesByAttrId(20220116l);
//        patientInfo.setHiPaymtd(attrValueService.findAttrValueName(healPayMethod, patientInfo.getHiPaymtd()));
//        //国籍
        List<AttrValue> nationalities = attrValueService.selectAttrValuesByAttrId(20220123l);
        patientInfo.setNationality(attrValueService.findAttrValueName(nationalities, patientInfo.getNationality()));
        //联系人关系
        List<AttrValue> relations = attrValueService.selectAttrValuesByAttrId(201010113l);
        patientInfo.setContactPersonRel1(attrValueService.findAttrValueName(relations, patientInfo.getContactPersonRel1()));
        //民族
//        List<AttrValue> ethnicities = attrValueService.selectAttrValuesByAttrId(20220118l);
//        char[] chars = patientInfo.getEthnicity().toCharArray();
//        String ethnicity = patientInfo.getEthnicity();
//        String ethnicityNew = '0' == chars[0] ? ethnicity.substring(1) : ethnicity;
//        patientInfo.setEthnicity(attrValueService.findAttrValueName(ethnicities, ethnicityNew));
    }

    private MedicalHomePage dealTranConstantsData(MedicalHomePage medicalHomePage) {
        //todo  medicalHomePage中的数字转化为值
        //离院方式
//        List<AttrValue> leaveHospitalType = attrValueService.selectAttrValuesByAttrId(2022018l);
//        medicalHomePage.setLeaveHospitalType(attrValueService.findAttrValueName(leaveHospitalType, medicalHomePage.getLeaveHospitalType()));
        //治疗类别
        List<AttrValue> trtTypes = attrValueService.selectAttrValuesByAttrId(201010105l);
        medicalHomePage.setTrtType(attrValueService.findAttrValueName(trtTypes, medicalHomePage.getTrtType()));
        //住院医疗类型
        List<AttrValue> iptMedTypes = attrValueService.selectAttrValuesByAttrId(201010131l);
        medicalHomePage.setIptMedType(attrValueService.findAttrValueName(iptMedTypes, medicalHomePage.getIptMedType()));
        return medicalHomePage;

    }

    @Override
    public List<StaffVo> selectCodeStaffs(String yyId) {
        return medicalHomePageMapper.selectCodeStaffs(yyId);
    }

    @Override
    public List<DoctorVo> selectDoctors(String yyId) {
        return medicalHomePageMapper.selectDoctors(yyId);
    }

    @Override
    @Transactional
    public void updateMedicalHomePageStatus(String admissionId, int status, String reviewRemark) {
//        // 质控控制位置未开启
//        VerifBatch verifBatch = new VerifBatch();
//        verifBatch.setObjId(admissionId);
//        List<VerifBatch> verifBatches = verifBatchService.selectVerifBatchList(verifBatch);
//        if (verifBatches != null) {
//            verifBatch = verifBatches.get(0);
//            if (2000 == verifBatch.getStatusCd()) {
//                throw new RuntimeException("清单质控未通过");
//
//            }
//        } else {
//            throw new RuntimeException("清单未进行质控");
//        }
        //修改结算清单状态 status版本【已废弃】
        // medicalHomePageMapper.updateMedicalHomePageStatus(admissionId, status);
        //新版审阅状态
        HomePageReview queryhomePageReview = new HomePageReview();
        queryhomePageReview.setAdmissionNo(admissionId);
        List<HomePageReview> homePageReviews = homePageReviewService.selectHomePageReviewList(queryhomePageReview);
        if (!ListUtil.isListEmpty(homePageReviews)) {
            for (HomePageReview homePageReview : homePageReviews) {
                HomePageReviewHis reviewHis = new HomePageReviewHis();
                BeanUtils.copyProperties(homePageReview, reviewHis);
                reviewHis.setDumpDate(new Date());
                reviewHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                int i = reviewHisService.insertHomePageReviewHis(reviewHis);
                if (i > 0) {
                    homePageReviewService.deleteHomePageReviewByHomePageReviewId(homePageReview.getHomePageReviewId());
                }
            }
        }
        HomePageReview homePageReview = new HomePageReview();
        homePageReview.setAdmissionNo(admissionId);
        //修改审阅备注
        homePageReview.setReviewReason(reviewRemark);
        homePageReview.setReviewStatus(String.valueOf(status));
        homePageReview.setCreateDate(new Date());
        homePageReview.setFlowApplyStaff(BusiConstants.COMMON_STAFF_ID);
        homePageReviewService.insertHomePageReview(homePageReview);
    }

    @Transactional
    @Override
    public void updateSettleList(SettlementListDetailVo settlementListDetailVo) {
        //创建主单
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        BeanUtils.copyProperties(settlementListDetailVo, medicalHomePage);
        this.checkMedicalHomePage(medicalHomePage);

//        //修改费用信息
//        List<ListFeeVo> listFees = settlementListDetailVo.getListFees();
//        //1.删除原有信息
//        if (listFees != null) {
//            listFeeService.deleteListFeeByAdmission(medicalHomePage.getAdmissionNo());
//            listFeeExtService.deleteListFeeExtByAdmission(medicalHomePage.getAdmissionNo());
//            // 2.添加最新信息
//            for (ListFee listFee : listFees) {
//                listFeeService.insertListFee(listFee);
//                if (listFee.getListFeeExt() != null)
//                    listFeeExtService.insertListFeeExt(listFee.getListFeeExt());
//            }
//        }
        //修改手术信息
        List<ListOperationVoExc1> listOperations = settlementListDetailVo.getListOperations();
        if (listOperations != null) {
            //1.删除原有手术信息
            listOperationService.deleteListOperationByAdmissionNo(medicalHomePage.getAdmissionNo());
            listOperationDetailService.deleteListOperationDetailByAdmissionNo(medicalHomePage.getAdmissionNo());
            //2.添加对应手术信息
            int operSort = 0;
            this.dealMainOperCount(listOperations);
            for (ListOperationVoExc1 listOperationVoExc1 : listOperations) {
                ListOperation listOperation = new ListOperation();
                listOperationVoExc1.setListOperationId(null);
                BeanUtils.copyProperties(listOperationVoExc1, listOperation);
                //校验手术信息
                //去除自动添加的id
                operSort++;
                //校验手术明细信息
                listOperation.setAdmissionNo(settlementListDetailVo.getAdmissionNo());
                listOperationService.checklistOperation(listOperation);
                listOperationService.insertListOperation(listOperation);
                ListOperationDetail listOperationDetail = new ListOperationDetail();
                BeanUtils.copyProperties(listOperationVoExc1, listOperationDetail);
                listOperationDetail.setListOperationId(listOperation.getListOperationId());
                //校验手术明细信息
                listOperationDetail.setListOperationId(listOperation.getListOperationId());
                listOperationDetail.setAdmissionNo(settlementListDetailVo.getAdmissionNo());
                listOperationDetail.setOperationNo(String.valueOf(operSort));
                listOperationDetailService.checkListOperationDetail(listOperationDetail);
                listOperationDetailService.insertListOperationDetail(listOperationDetail);

            }
        }
        //修改病案扩展信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = settlementListDetailVo.getHomePageDiagExtdVos();
        this.saveOutPatient(homePageDiagExtdVos, settlementListDetailVo);
        homepageDiagnosisesService.updateHomepageDiagnosisesVo(homePageDiagExtdVos, medicalHomePage);

        //修改主单
        int i = medicalHomePageMapper.updateMedicalHomePage(medicalHomePage);
        //修改基本信息
        PatientInfo patientInfo = settlementListDetailVo.getPatientInfo();
        if (patientInfo != null) {
            patientInfoService.checkPathentInfo(patientInfo);
            MedicalHomePage medicalHomePagePageUse = medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(medicalHomePage.getMedicalHomePageId());
            patientInfo.setPatientId(medicalHomePagePageUse.getPatientId());
            patientInfoService.updatePatientInfoByPatientId(patientInfo);
        }
//        //修改icu对象
//        List<MdedrecordsIcu> mdedrecordsIcus = settlementListDetailVo.getMdedrecordsIcus();
//        if (mdedrecordsIcus != null) {
//            //删除原有icu对象
//            mdedrecordsIcuService.deleteMdedrecordsIcuByMedicalHomePageId(medicalHomePage.getMedicalHomePageId());
//            //添加最新icu对象
//            for (MdedrecordsIcu mdedrecordsIcu : mdedrecordsIcus) {
//                mdedrecordsIcuService.insertMdedrecordsIcu(mdedrecordsIcu);
//            }
//        }
//        //修改新生儿信息
//        MdedrecordsBabyInfo mdedrecordsBabyInfo = settlementListDetailVo.getMdedrecordsBabyInfo();
//        if (mdedrecordsBabyInfo != null)
//            mdedrecordsBabyInfoService.updateMdedrecordsBabyInfo(mdedrecordsBabyInfo);
//        //修改颅脑昏迷
//        MdedrecordsBrainInjury mdedrecordsBrainInjury = settlementListDetailVo.getMdedrecordsBrainInjury();
//        if (mdedrecordsBrainInjury != null)
//            mdedrecordsBrainInjuryService.updateMdedrecordsBrainInjury(mdedrecordsBrainInjury);
//        //修改护理天数
//        MdedrecordsNursingDay mdedrecordsNursingDay = settlementListDetailVo.getMdedrecordsNursingDay();
//        if (mdedrecordsNursingDay != null)
//            mdedrecordsNursingDayService.updateMdedrecordsNursingDay(mdedrecordsNursingDay);
//
//        //修改离院信息
//        MdedrecordsDischarge mdedrecordsDischarge = settlementListDetailVo.getMdedrecordsDischarge();
//        if (mdedrecordsDischarge != null)
//            mdedrecordsDischargeService.updateMdedrecordsDischarge(mdedrecordsDischarge);
//        //修改呼吸机使用
//        MdedrecordsVent mdedrecordsVent = settlementListDetailVo.getMdedrecordsVent();
//        if (mdedrecordsVent != null)
//            mdedrecordsVentService.updateMdedrecordsVent(mdedrecordsVent);
//
//        //修改血液对象
//        MdedrecordsBoold mdedrecordsBoold = settlementListDetailVo.getMdedrecordsBoold();
//        if (mdedrecordsBoold != null)
//            mdedrecordsBooldService.updateMdedrecordsBoold(mdedrecordsBoold);

        //进行质控判断
        verifBatchService.dealVerifBatch(medicalHomePage);
        //进入入组计算
        homePageDipLotInfoService.dealDipDrgResult(String.valueOf(settlementListDetailVo.getMedicalHomePageId()), settlementListDetailVo.getAdmissionNo(), BusiConstants.SYSTEM_SETTLE);

    }

    /*单独处理保存门诊信息*/
    private void saveOutPatient(List<HomePageDiagExtdVo> homePageDiagExtdVos, SettlementListDetailVo settlementListDetailVo) {
        //查询门诊信息
        Map<String, HomepageDiagnosisExtend> map = this.queryOutPatient(settlementListDetailVo.getAdmissionNo());
        //西医(不存在添加，存在修改)
        HomepageDiagnosisExtend diagExtXY = map.get(BusiConstants.DIAGNOSIS_TYPE_A10000);
        if (ObjectUtils.isEmpty(diagExtXY)) {
            String diagnosisCodeXY = settlementListDetailVo.getDiagnosisCodeXY();
            String diagnosisNameXY = settlementListDetailVo.getDiagnosisNameXY();
            this.addOutPatientSingle(diagnosisCodeXY, diagnosisNameXY, homePageDiagExtdVos);
        } else {
            diagExtXY.setDiagnosisCode(settlementListDetailVo.getDiagnosisCodeXY());
            diagExtXY.setDiagnosisName(settlementListDetailVo.getDiagnosisNameXY());
            homepageDiagnosisExtendService.updateHomepageDiagnosisExtend(diagExtXY);
        }
        //中医
        HomepageDiagnosisExtend diagExtZY = map.get(BusiConstants.DIAGNOSIS_TYPE_A11000);
        if (ObjectUtils.isEmpty(diagExtZY)) {
            String diagnosisCodeZY = settlementListDetailVo.getDiagnosisCodeZY();
            String diagnosisNameZY = settlementListDetailVo.getDiagnosisNameZY();
            this.addOutPatientSingle(diagnosisCodeZY, diagnosisNameZY, homePageDiagExtdVos);
        } else {
            diagExtZY.setDiagnosisCode(settlementListDetailVo.getDiagnosisCodeZY());
            diagExtZY.setDiagnosisName(settlementListDetailVo.getDiagnosisNameZY());
            homepageDiagnosisExtendService.updateHomepageDiagnosisExtend(diagExtZY);
        }
    }

    /*查询门诊中西医信息*/
    private Map<String, HomepageDiagnosisExtend> queryOutPatient(String admissionNo) {
        Map<String, HomepageDiagnosisExtend> map = new HashMap<>();
        HomepageDiagnosisExtend queryDiagExt = new HomepageDiagnosisExtend();
        queryDiagExt.setAdmissionNo(admissionNo);
        List<HomepageDiagnosisExtend> homepageDiagnosisExtends = homepageDiagnosisExtendService.selectHomepageDiagnosisExtendList(queryDiagExt);
        if (!ListUtil.isListEmpty(homepageDiagnosisExtends)) {
            for (HomepageDiagnosisExtend HomepageDiagnosisExtend : homepageDiagnosisExtends) {
                if (BusiConstants.DIAGNOSIS_TYPE_A10000.equals(HomepageDiagnosisExtend.getDiagnosisType())) {
                    map.put(BusiConstants.DIAGNOSIS_TYPE_A10000, HomepageDiagnosisExtend);
                } else if (BusiConstants.DIAGNOSIS_TYPE_A11000.equals(HomepageDiagnosisExtend.getDiagnosisType())) {
                    map.put(BusiConstants.DIAGNOSIS_TYPE_A11000, HomepageDiagnosisExtend);
                }
            }

        }
        return map;
    }

    /*保存单条门诊信息,type为add添加、update修改*/
    private void addOutPatientSingle(String code, String name, List<HomePageDiagExtdVo> homePageDiagExtdVos) {
        if (StringUtils.isNotEmpty(code) || StringUtils.isNotEmpty(name)) {
            HomePageDiagExtdVo homeDiagExtd = new HomePageDiagExtdVo();
            homeDiagExtd.setDiagnosisName(name);
            homeDiagExtd.setDiagnosisCode(code);
            Date now = new Date();
            homeDiagExtd.setCreateDate(now);
            homeDiagExtd.setUpdateDate(now);
            homeDiagExtd.setStatusDate(now);
            homeDiagExtd.setDiagField(BusiConstants.DIAG_FIELD_1000);
            homeDiagExtd.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            homeDiagExtd.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            homeDiagExtd.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            homePageDiagExtdVos.add(homeDiagExtd);

        }
    }

    private void checkMedicalHomePage(MedicalHomePage medicalHomePage) {
        //todo  medicalHomePage中的数字转化为值
        //离院方式
        List<AttrValue> leaveHospitalType = attrValueService.selectAttrValuesByAttrId(2022018l);
        medicalHomePage.setLeaveHospitalType(attrValueService.findAttrValue(leaveHospitalType, medicalHomePage.getLeaveHospitalType()));
        //治疗类别
        List<AttrValue> trtTypes = attrValueService.selectAttrValuesByAttrId(201010105l);
        medicalHomePage.setTrtType(attrValueService.findAttrValue(trtTypes, medicalHomePage.getTrtType()));
        //住院医疗类型
        List<AttrValue> iptMedTypes = attrValueService.selectAttrValuesByAttrId(201010131l);
        medicalHomePage.setIptMedType(attrValueService.findAttrValue(iptMedTypes, medicalHomePage.getIptMedType()));
    }

    public int calculateActualDay(MedicalHomePage medicalHomePage) {
        //计算实际住院日
        Date dischargeDate = medicalHomePage.getDischargeDate();
        if (dischargeDate == null) {
            return 0;
        }
        long dischargeTime = dischargeDate.getTime();
        Date admissionDate = medicalHomePage.getAdmissionDate();
        if (admissionDate == null) {
            return 0;
        }
        long admissionDateTime = admissionDate.getTime();
        int day = (int) ((dischargeTime - admissionDateTime) / (1000 * 60 * 60 * 24));
        if (day == 0) {
            day = 1;
        }
        return day;
    }

    @Override
    @Transactional
    public void updateMedicalPageVo(MedicalHomePageVo medicalHomePageVo) {
        //修改主单
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        BeanUtils.copyProperties(medicalHomePageVo, medicalHomePage);

        //修改手术信息
        List<ListOperationVoExc1> listOperations = medicalHomePageVo.getListOperations();
        if (listOperations != null) {
            //1.删除原有手术信息
            listOperationService.deleteListOperationByAdmissionNo(medicalHomePage.getAdmissionNo());
            listOperationDetailService.deleteListOperationDetailByAdmissionNo(medicalHomePage.getAdmissionNo());
            //2.添加对应手术信息
            int operSort = 0;
            this.dealMainOperCount(listOperations);
            for (ListOperationVoExc1 listOperationVoExc1 : listOperations) {
                operSort++;
                //去除自动添加的id
                listOperationVoExc1.setListOperationId(null);
                ListOperation listOperation = new ListOperation();
                BeanUtils.copyProperties(listOperationVoExc1, listOperation);
                //校验手术信息
                listOperationService.checklistOperation(listOperation);
                listOperation.setAdmissionNo(medicalHomePageVo.getAdmissionNo());
                listOperationService.insertListOperation(listOperation);
                ListOperationDetail listOperationDetail = new ListOperationDetail();
                BeanUtils.copyProperties(listOperationVoExc1, listOperationDetail);
                //校验手术明细信息

                listOperationDetailService.checkListOperationDetail(listOperationDetail);
                listOperationDetail.setAdmissionNo(medicalHomePageVo.getAdmissionNo());
                listOperationDetail.setOperationNo(String.valueOf(operSort));
                listOperationDetail.setListOperationId(listOperation.getListOperationId());
                listOperationDetail.setOperField("2000");
                listOperationDetailService.insertListOperationDetail(listOperationDetail);
            }
        }

        //修改病案扩展信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = medicalHomePageVo.getHomePageDiagExtdVos();
        this.dealMainDiagCount(homePageDiagExtdVos, medicalHomePage);
        homepageDiagnosisesService.updateHomepageDiagnosisesVo(homePageDiagExtdVos, medicalHomePage);

        int i = medicalHomePageMapper.updateMedicalHomePage(medicalHomePage);
        //修改新生儿信息
        MdedrecordsBabyInfo mdedrecordsBabyInfo = medicalHomePageVo.getMdedrecordsBabyInfo();
        if (mdedrecordsBabyInfo != null) {
            mdedrecordsBabyInfo.setAdmissionNo(medicalHomePageVo.getAdmissionNo());
            // mdedrecordsBabyInfoService.updateMdedrecordsBabyInfo(mdedrecordsBabyInfo);
            mdedrecordsBabyInfoService.updateMdedrecordsBabyInfoByAdmission(mdedrecordsBabyInfo);
        }
        //修改基本信息
        PatientInfo patientInfo = medicalHomePageVo.getPatientInfo();
        if (patientInfo != null) {
            patientInfoService.checkPathentInfo(patientInfo);
            patientInfoService.updatePatientInfo(patientInfo);
        }
//        //修改呼吸机使用
//        MdedrecordsVent mdedrecordsVent = medicalHomePageVo.getMdedrecordsVent();
//        if (mdedrecordsVent != null)
//            mdedrecordsVentService.updateMdedrecordsVent(mdedrecordsVent);
        //进入入组计算
        homePageDipLotInfoService.dealDipDrgResult(String.valueOf(medicalHomePageVo.getMedicalHomePageId()), medicalHomePageVo.getAdmissionNo(), BusiConstants.SYSTEM_HOMEPAGE);
    }

    /*判断主要手术的数量*/
    private void dealMainOperCount(List<ListOperationVoExc1> opers) {
        if (StringUtils.isNotEmpty(opers)) {
            int mainOperCount = 0;
            for (ListOperationVoExc1 oper : opers) {
                if ("1".equals(oper.getIsMajorIden())) {
                    mainOperCount++;
                }
            }
            if (mainOperCount > 1) {
                throw new RuntimeException("主要手术不可存在多个，请检查");
            }
        }
    }

    /*判断主要诊断数量*/
    public void dealMainDiagCount(List<HomePageDiagExtdVo> diags, MedicalHomePage medicalHomePage) {
        if (StringUtils.isNotEmpty(diags)) {
            int mainDiagCount = 0;
            for (HomePageDiagExtdVo diag : diags) {
                if ("1".equals(diag.getMaindiagFlag())) {
                    medicalHomePage.setDischargeDiseaseId(diag.getDiagnosisCode());
                    medicalHomePage.setDischargeDiseaseName(diag.getDiagnosisName());
                    mainDiagCount++;
                }
            }
            if (mainDiagCount > 1) {
                throw new RuntimeException("主要诊断不可存在多个，请检查");
            }
        }
    }

    @Override
    public PageInfo<SettlementListCompreVo> amendPage(Integer pageIndex, Integer
            pageSize, List<SettlementListCompreVo> settlementListCompreVos) {
        int total = settlementListCompreVos.size();
        List<SettlementListCompreVo> collect = settlementListCompreVos.stream()
                .skip((long) (pageIndex - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
        //计算总页数
        int pageSum = total % pageSize == 0 ? total / pageSize : total / pageSize + 1;
        PageHelper.startPage(pageIndex, pageSize);
        PageInfo<SettlementListCompreVo> pageInfo = new PageInfo<>(collect);
        //总记录数
        pageInfo.setTotal(total);
        //总页数
        pageInfo.setPages(pageSum);
        return pageInfo;
    }

    @Override
    public SettlementListDetailVoExc exceptRemark(SettlementListDetailVo settlementListDetailVo) {
        SettlementListDetailVoExc settlementListDetailVoExc = new SettlementListDetailVoExc();
        BeanUtils.copyProperties(settlementListDetailVo, settlementListDetailVoExc);
        //收费信息
        List<ListFeeVoExc> listFeeVoExcs = new ArrayList<>();
        if (settlementListDetailVo.getListFees().size() > 0) {
            for (ListFeeVo listFeeVo : settlementListDetailVo.getListFees()) {
                ListFeeVoExc listFeeVoExc = new ListFeeVoExc();
                BeanUtils.copyProperties(listFeeVo, listFeeVoExc);
//                ListFeeExt listFeeExt = listFeeVo.getListFeeExt();
//                ListFeeExtExc listFeeExtExc = new ListFeeExtExc();
//                if (listFeeExt != null) {
//                    BeanUtils.copyProperties(listFeeExt, listFeeExtExc);
//                }
//                listFeeVoExc.setListFeeExt(listFeeExtExc);
                listFeeVoExcs.add(listFeeVoExc);
            }
        }
        settlementListDetailVoExc.setListFees(listFeeVoExcs);
        //基金信息

        //手术列表
        List<ListOperationVoExc1> listOperations = settlementListDetailVo.getListOperations();
        if (listOperations != null) {
            settlementListDetailVo.setListOperations(listOperations);
        }
//        //dip结果
//        HomePageDipLotInfoExc homePageDipLotInfoExc = new HomePageDipLotInfoExc();
//        if (!ObjectUtils.isEmpty(settlementListDetailVo.getHomePageDipLotInfo())) {
//            BeanUtils.copyProperties(settlementListDetailVo.getHomePageDipLotInfo(), homePageDipLotInfoExc);
//        }
        settlementListDetailVoExc.setHomePageDipLotInfo(settlementListDetailVo.getHomePageDipLotInfo());
        //DRG结果
//        HomePageDrgLotInfoExc homePageDrgLotInfoExc = new HomePageDrgLotInfoExc();
//        if (!ObjectUtils.isEmpty(settlementListDetailVo.getHomePageDrgLotInfo())) {
//            BeanUtils.copyProperties(settlementListDetailVo.getHomePageDrgLotInfo(), homePageDrgLotInfoExc);
//        }
//        settlementListDetailVoExc.setHomePageDrgLotInfo(homePageDrgLotInfoExc);
        //质控结果
        VerifBatchExc verifBatchExc = new VerifBatchExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getVerifBatch())) {
            BeanUtils.copyProperties(settlementListDetailVo.getVerifBatch(), verifBatchExc);
        }
        settlementListDetailVoExc.setVerifBatch(verifBatchExc);
        //质控详细结果
        List<VerifBatchDetailExc> verifBatchDetailExcs = new ArrayList<>();
        if (settlementListDetailVo.getVerifBatchDetails() != null && settlementListDetailVo.getVerifBatchDetails().size() > 0) {
            for (VerifBatchDetail verifBatchDetail : settlementListDetailVo.getVerifBatchDetails()) {
                VerifBatchDetailExc verifBatchDetailExc = new VerifBatchDetailExc();
                BeanUtils.copyProperties(verifBatchDetail, verifBatchDetailExc);
                verifBatchDetailExcs.add(verifBatchDetailExc);
            }
        }
        settlementListDetailVoExc.setVerifBatchDetails(verifBatchDetailExcs);
        // 病案首页诊断扩展信息
        List<HomePageDiagExtdVoExc> homepageDiagnosisExtendVoExcs = new ArrayList<>();
        if (settlementListDetailVo.getHomePageDiagExtdVos() != null && settlementListDetailVo.getHomePageDiagExtdVos().size() > 0) {
            for (HomePageDiagExtdVo homePageDiagExtdVo : settlementListDetailVo.getHomePageDiagExtdVos()) {
                HomePageDiagExtdVoExc homePageDiagExtdVoExc = new HomePageDiagExtdVoExc();
                BeanUtils.copyProperties(homePageDiagExtdVo, homePageDiagExtdVoExc);
                homepageDiagnosisExtendVoExcs.add(homePageDiagExtdVoExc);
            }
        }
        settlementListDetailVoExc.setHomePageDiagExtdVos(homepageDiagnosisExtendVoExcs);
        //记录患者基本信息
        PatientInfoExc patientInfoExc = new PatientInfoExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getPatientInfo())) {
            BeanUtils.copyProperties(settlementListDetailVo.getPatientInfo(), patientInfoExc);
        }
        settlementListDetailVoExc.setPatientInfo(patientInfoExc);
        //结算方式信息
        SettleDictExc settleDictExc = new SettleDictExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getSettleDict())) {
            BeanUtils.copyProperties(settlementListDetailVo.getSettleDict(), settleDictExc);
        }
        settlementListDetailVoExc.setSettleDict(settleDictExc);
        //记录就诊信息
        VisitInfoExc visitInfoExc = new VisitInfoExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getVisitInfo())) {
            BeanUtils.copyProperties(settlementListDetailVo.getVisitInfo(), visitInfoExc);
        }
        settlementListDetailVoExc.setVisitInfo(visitInfoExc);
        //iCU对象
        List<MdedrecordsIcuExc> mdedrecordsIcuExcs = new ArrayList<>();
        if (settlementListDetailVo.getMdedrecordsIcus() != null && settlementListDetailVo.getMdedrecordsIcus().size() > 0) {
            for (MdedrecordsIcu mdedrecordsIcu : settlementListDetailVo.getMdedrecordsIcus()) {
                MdedrecordsIcuExc mdedrecordsIcuExc = new MdedrecordsIcuExc();
                BeanUtils.copyProperties(mdedrecordsIcu, mdedrecordsIcuExc);
                mdedrecordsIcuExcs.add(mdedrecordsIcuExc);
            }
        }
        settlementListDetailVoExc.setMdedrecordsIcus(mdedrecordsIcuExcs);
        //病案首页新生儿信息
        MdedrecordsBabyInfoExc mdedrecordsBabyInfoExc = new MdedrecordsBabyInfoExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getMdedrecordsBabyInfo())) {
            BeanUtils.copyProperties(settlementListDetailVo.getMdedrecordsBabyInfo(), mdedrecordsBabyInfoExc);
        }
        settlementListDetailVoExc.setMdedrecordsBabyInfo(mdedrecordsBabyInfoExc);
        //病案首页颅脑昏迷时间表
        MdedrecordsBrainInjuryExc mdedrecordsBrainInjuryExc = new MdedrecordsBrainInjuryExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getMdedrecordsBrainInjury())) {
            BeanUtils.copyProperties(settlementListDetailVo.getMdedrecordsBrainInjury(), mdedrecordsBrainInjuryExc);
        }
        settlementListDetailVoExc.setMdedrecordsBrainInjury(mdedrecordsBrainInjuryExc);
        //护理天数
        MdedrecordsNursingDayExc mdedrecordsNursingDayExc = new MdedrecordsNursingDayExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getMdedrecordsNursingDay())) {
            BeanUtils.copyProperties(settlementListDetailVo.getMdedrecordsNursingDay(), mdedrecordsNursingDayExc);
        }
        settlementListDetailVoExc.setMdedrecordsNursingDay(mdedrecordsNursingDayExc);
        //离院信息
        MdedrecordsDischargeExc mdedrecordsDischargeExc = new MdedrecordsDischargeExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getMdedrecordsDischarge())) {
            BeanUtils.copyProperties(settlementListDetailVo.getMdedrecordsDischarge(), mdedrecordsDischargeExc);
        }
        settlementListDetailVoExc.setMdedrecordsDischarge(mdedrecordsDischargeExc);
        //呼吸机使用
        MdedrecordsVentExc mdedrecordsVentExc = new MdedrecordsVentExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getMdedrecordsVent())) {
            BeanUtils.copyProperties(settlementListDetailVo.getMdedrecordsVent(), mdedrecordsVentExc);
        }
        settlementListDetailVoExc.setMdedrecordsVent(mdedrecordsVentExc);
        //医保反馈数据
        MedicalFeedbackExc medicalFeedbackExc = new MedicalFeedbackExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getMedicalFeedback())) {
            BeanUtils.copyProperties(settlementListDetailVo.getMedicalFeedback(), medicalFeedbackExc);
        }
        settlementListDetailVoExc.setMedicalFeedback(medicalFeedbackExc);
        //血液对象
        MdedrecordsBooldExc mdedrecordsBooldExc = new MdedrecordsBooldExc();
        if (!ObjectUtils.isEmpty(settlementListDetailVo.getMdedrecordsBoold())) {
            BeanUtils.copyProperties(settlementListDetailVo.getMdedrecordsBoold(), mdedrecordsBooldExc);
        }
        //医保审核数据
        //  VerifAuditBatch verifAuditBatch = new VerifAuditBatch();
        settlementListDetailVoExc.setVerifAuditBatch(settlementListDetailVo.getVerifAuditBatch());
        //医保详细审核
//        if (!ObjectUtils.isEmpty(settlementListDetailVo.getMdedrecordsBoold())) {
//            BeanUtils.copyProperties(settlementListDetailVo.getMdedrecordsBoold(), mdedrecordsBooldExc);
//        }
        settlementListDetailVoExc.setVerifAuditBatchDetails(settlementListDetailVo.getVerifAuditBatchDetails());
        return settlementListDetailVoExc;
    }

    @Override
    public MedicalHomePageVoExc exceptRemarkMedicalHomePage(MedicalHomePageVo medicalHomePageVo) {

        MedicalHomePageVoExc medicalHomePageVoExc = new MedicalHomePageVoExc();
        BeanUtils.copyProperties(medicalHomePageVo, medicalHomePageVoExc);

        //手术列表
        List<ListOperationVoExc1> listOperations = medicalHomePageVo.getListOperations();
        if (listOperations != null) {
            medicalHomePageVoExc.setListOperations(listOperations);
        }
        //dip结果
        HomePageDipLotInfoExc homePageDipLotInfoExc = new HomePageDipLotInfoExc();
        if (!ObjectUtils.isEmpty(medicalHomePageVo.getHomePageDipLotInfo())) {
            BeanUtils.copyProperties(medicalHomePageVo.getHomePageDipLotInfo(), homePageDipLotInfoExc);
        }
        medicalHomePageVoExc.setHomePageDipLotInfo(homePageDipLotInfoExc);
        // 病案首页诊断扩展信息
        List<HomePageDiagExtdVoExc> homepageDiagnosisExtendVoExcs = new ArrayList<>();
        if (medicalHomePageVo.getHomePageDiagExtdVos().size() > 0) {
            for (HomePageDiagExtdVo homePageDiagExtdVo : medicalHomePageVo.getHomePageDiagExtdVos()) {
                HomePageDiagExtdVoExc homePageDiagExtdVoExc = new HomePageDiagExtdVoExc();
                BeanUtils.copyProperties(homePageDiagExtdVo, homePageDiagExtdVoExc);
                homepageDiagnosisExtendVoExcs.add(homePageDiagExtdVoExc);
            }
        }
        medicalHomePageVoExc.setHomePageDiagExtdVos(homepageDiagnosisExtendVoExcs);
        //记录患者基本信息
        PatientInfoExc patientInfoExc = new PatientInfoExc();
        if (!ObjectUtils.isEmpty(medicalHomePageVo.getPatientInfo())) {
            BeanUtils.copyProperties(medicalHomePageVo.getPatientInfo(), patientInfoExc);
        }
        medicalHomePageVoExc.setPatientInfo(patientInfoExc);
        //记录就诊信息
        VisitInfoExc visitInfoExc = new VisitInfoExc();
        if (!ObjectUtils.isEmpty(medicalHomePageVo.getVisitInfo())) {
            BeanUtils.copyProperties(medicalHomePageVo.getVisitInfo(), visitInfoExc);
        }
        //结算方式信息
        SettleDictExc settleDictExc = new SettleDictExc();
        if (!ObjectUtils.isEmpty(medicalHomePageVo.getSettleDict())) {
            BeanUtils.copyProperties(medicalHomePageVo.getSettleDict(), settleDictExc);
        }
        medicalHomePageVoExc.setSettleDict(settleDictExc);
        medicalHomePageVoExc.setVisitInfo(visitInfoExc);
        //呼吸机使用
        MdedrecordsVentExc mdedrecordsVentExc = new MdedrecordsVentExc();
        if (!ObjectUtils.isEmpty(medicalHomePageVo.getMdedrecordsVent())) {
            BeanUtils.copyProperties(medicalHomePageVo.getMdedrecordsVent(), mdedrecordsVentExc);
        }
        //病案首页新生儿信息
        MdedrecordsBabyInfoExc mdedrecordsBabyInfoExc = new MdedrecordsBabyInfoExc();
        if (!ObjectUtils.isEmpty(medicalHomePageVo.getMdedrecordsBabyInfo())) {
            BeanUtils.copyProperties(medicalHomePageVo.getMdedrecordsBabyInfo(), mdedrecordsBabyInfoExc);
        }
        medicalHomePageVoExc.setMdedrecordsBabyInfo(mdedrecordsBabyInfoExc);
        medicalHomePageVoExc.setMdedrecordsVent(mdedrecordsVentExc);
        return medicalHomePageVoExc;
    }

    @Override
    public PageInfo<HomepageCompreVo> dealPage(int pageIndex, int pageSize, List<
            HomepageCompreVo> homepageCompreVos) {
        int total = homepageCompreVos.size();
        List<HomepageCompreVo> collect = homepageCompreVos.stream()
                .skip((long) (pageIndex - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
        //计算总页数
        int pageSum = total % pageSize == 0 ? total / pageSize : total / pageSize + 1;
        PageHelper.startPage(pageIndex, pageSize);
        PageInfo<HomepageCompreVo> pageInfo = new PageInfo<>(collect);
        //总记录数
        pageInfo.setTotal(total);
        //总页数
        pageInfo.setPages(pageSum);
        return pageInfo;
    }

    @Override
    public <T> PageInfo<T> commonDealPage(int pageIndex, int pageSize, List<T> lists) {
        if (pageIndex == -1) {
            pageIndex = 1;
            pageSize = lists.size();
        }
        int total = lists.size();
        List<T> collect = lists.stream()
                .skip((long) (pageIndex - 1) * pageSize)
                .limit(pageSize)
                .collect(Collectors.toList());
        //计算总页数
        int pageSum = total % pageSize == 0 ? total / pageSize : total / pageSize + 1;
        PageHelper.startPage(pageIndex, pageSize);
        PageInfo<T> pageInfo = new PageInfo<T>(collect);
        //总记录数
        pageInfo.setTotal(total);
        //总页数
        pageInfo.setPages(pageSum);
        return pageInfo;
    }

    @Override
    public String selectMedicalHomePageIdByMedicalRecordId(String medicalRecordId) {
        return medicalHomePageMapper.selectMedicalHomePageIdBymedicalRecordId(medicalRecordId);
    }

    @Override
    public MedicalFeedback isExist(List<MedicalFeedback> allMedicalFeedback, String admissionNo) {
        for (MedicalFeedback medicalFeedback : allMedicalFeedback) {
            if (medicalFeedback.getAdmissionNo().equals(admissionNo)
            ) {
                return medicalFeedback;
            }
        }
        return null;
    }

    @Override
    public List<Map<String, String>> queryAllAdmission(String medicalRecordId, String admissionNo, String unusualFlag, String problemType, String poolOfIncomeChange, String focusOnTrack, String deptId, String dipCode, String doctorCode, String doctorName, String staffCode, String billDate, String yyId) {
        List<SettlementListCompreVo> settlementListCompreVos = new ArrayList<>();
        String deptName = "";
        //查询部门信息
        if (StringUtils.isNotEmpty(deptId)) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(deptId));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                deptName = sysDept.getDeptName();
            }
        }
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(billDate, "");
        MedicalHomePage verifMedical = new MedicalHomePage();
        if (StringUtils.isNotEmpty(problemType) || StringUtils.isNotEmpty(unusualFlag)) {
            this.dealVerifTypeCode(verifMedical, problemType);
            this.dealIsLocalMedical(verifMedical, unusualFlag);
        }
        List<Map<String, String>> result = medicalHomePageMapper.selectAllAdmission(medicalRecordId, admissionNo, verifMedical.getVerifProblemTypeCodes(), verifMedical.getIsLocalMedical(), poolOfIncomeChange, focusOnTrack, "", deptName, dipCode, doctorCode, doctorName, staffCode, dateByRange.get(0), dateByRange.get(1));
//
//        //去除medicalHomePageId和AdmissionNo
//        for (SettlementListCompreVo settlementListCompreVo : settlementListCompreVos) {
//            HashMap<String, String> resultMap = new HashMap<>();
//            resultMap.put("medicalHomePageId", String.valueOf(settlementListCompreVo.getMedicalHomePageId()));
//            resultMap.put("admissionNo", settlementListCompreVo.getAdmissionNo());
//            result.add(resultMap);
//        }
//        List<Map<String, String>> result = new ArrayList<>();
        return result;
    }

    @Override
    public List<Map<String, String>> selectAllAdmissionNo(List<HomepageCompreVo> homepageCompreVos) {
        List<Map<String, String>> result = new ArrayList<>();
        //去除medicalHomePageId和AdmissionNo
        for (HomepageCompreVo homepageCompreVo : homepageCompreVos) {
            HashMap<String, String> resultMap = new HashMap<>();
            resultMap.put("medicalHomePageId", String.valueOf(homepageCompreVo.getMedicalHomePageId()));
            resultMap.put("admissionNo", homepageCompreVo.getAdmissionNo());
            result.add(resultMap);
        }
        return result;
    }

    @Override
    public MedicalHomePageVo selectDipDrgPrepare(String medicalHomePageId, String admissionNo) {
        MedicalHomePageVo medicalHomePageVo = new MedicalHomePageVo();
        //查询MedicalHomePage
        MedicalHomePage medicalHomePage = medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        //拷贝medicalhomepage信息
        BeanUtils.copyProperties(medicalHomePage, medicalHomePageVo);
        //查询HomepageDiagnosisExtendVO信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = homepageDiagnosisesService.getHomePageDiagExtdVo(admissionNo);
        medicalHomePageVo.setHomePageDiagExtdVos(homePageDiagExtdVos);

        //查询ListOperationVO信息
        List<ListOperation> listOperations = listOperationService.selectListOperationByHomePageIdANDAdmissionNo(admissionNo);
        List<ListOperationVoExc1> ListOperationVoExc1s = listOperations.stream().map((model) -> {
            ListOperationVoExc1 listOperationVoExc1 = new ListOperationVoExc1();
            BeanUtils.copyProperties(model, listOperationVoExc1);
            ListOperationDetail listOperationDetail = new ListOperationDetail();
            listOperationDetail.setListOperationId(model.getListOperationId());
            List<ListOperationDetail> listOperationDetails = listOperationDetailService.selectListOperationDetailList(listOperationDetail);
            if (listOperationDetails.size() > 0) {
                BeanUtils.copyProperties(listOperationDetails.get(0), listOperationVoExc1);
            }
            // 此处写ListOperationVo和domain不同的信息
            return listOperationVoExc1;
        }).collect(Collectors.toList());
        medicalHomePageVo.setListOperations(ListOperationVoExc1s);
        //添加总金额
        BigDecimal totalAmount = listFeesService.getTotalAmount(medicalHomePage.getAdmissionNo()).getCosts();
        if (totalAmount.compareTo(new BigDecimal(-1)) != 0)
            medicalHomePage.setTotalAmount(totalAmount);
        // 添加患者基本信息
        PatientInfo patientInfo = new PatientInfo();
        patientInfo.setPatientId(medicalHomePage.getPatientId());
        List<PatientInfo> patientInfos = patientInfoService.selectPatientInfoList(patientInfo);
        if (patientInfos.size() > 0) {
            medicalHomePageVo.setPatientInfo(patientInfos.get(0));
            dealTranConstantsDataPatientInfo(patientInfos.get(0));
        }
        return medicalHomePageVo;
    }

    @Override
    public MedicalHomePage screenMedicalHomePage(String dateString, String deptCode, String deptName) {
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        if (StringUtils.isNotEmpty(deptCode)) {
            //暂时设置为科室名称
            //medicalHomePage.setDeptCode(sysDept.getDeptCode());
            medicalHomePage.setDeptName(deptName);
        }
        if (StringUtils.isNotEmpty(dateString)) {
            if (dateString.length() == 7) {
                medicalHomePage.setBillMouthStr(dateString);
            } else {
                medicalHomePage.setBillYearStr(dateString);
            }
        }
        return medicalHomePage;
    }

    //清单首页部分综合查询
    @Override
    public List<HomepageListVo> queryList(String recordIdOrHospitalizedNo, String diagType, String deptId, String
            doctorCode, String staffCode, String groupCode, String date) {
        //导入基本信息
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        medicalHomePage.setMedicalRecordId(recordIdOrHospitalizedNo);
        medicalHomePage.setHospitalizedNo(recordIdOrHospitalizedNo);
        //查询部门信息
        if (StringUtils.isNotEmpty(deptId)) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(deptId));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                medicalHomePage.setDeptName(sysDept.getDeptName());
            }
        }
        medicalHomePage.setDoctorCode(doctorCode);
        medicalHomePage.setCreateBy(staffCode);
        //时间转换设置
        if (StringUtils.isNotEmpty(date)) {
            if (date.length() == 7) {
                medicalHomePage.setBillMouthStr(date);
            } else {
                medicalHomePage.setBillYearStr(date);
            }
        }
        medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        List<MedicalHomePage> homePages = medicalHomePageMapper.selectMedicalHomePageListCompreUse(medicalHomePage);
        //进行重点追踪的去除
        String focusOnTrack = diagType;
        //未开启通过 分组结果筛选
        String dipCode = groupCode;
        //查询所有的homePages
        List<HomePageDipLotInfo> allHomePageDipLotInfos = homePageDipLotInfoService.selectHomePageDipLotInfoList(new HomePageDipLotInfo());
        List<HomePageDrgLotInfo> allHomePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(new HomePageDrgLotInfo());
        //查询清单所有的verifBatchId
        List<VerifBatch> verifBatches = verifBatchService.selectVerifBatchList(new VerifBatch());
        List<HomepageListVo> homepageListVos = homePages.stream().map((homePage) -> {
            HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoService.isExist(allHomePageDipLotInfos, homePage.getAdmissionNo());
            //替换为DRG
            if (homePageDipLotInfo == null) {
                HomePageDrgLotInfo homePageDrgLotInfo = homePageDrgLotInfoService.isExist(allHomePageDrgLotInfos, homePage.getAdmissionNo());
                if (homePageDrgLotInfo != null) {
                    HomePageDipLotInfo homePageDipLotInfo1 = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo);
                    homePageDipLotInfo = homePageDipLotInfo1;
                }
            }
            HomepageListVo homepageListVo = new HomepageListVo();
            BeanUtils.copyProperties(homePage, homepageListVo);
            //补充homePage和homepageListVo不同名称的部分
            VerifBatch verifBatch = verifBatchService.isEmpty(homePage.getAdmissionNo(), verifBatches);
            homepageListVo.setStaffName(homePage.getCreateStaff());
            homepageListVo.setStaffCode(homePage.getCreateBy());
            if (!ObjectUtils.isEmpty(homePageDipLotInfo)) {
                if (StringUtils.isNotEmpty(focusOnTrack) && (!focusOnTrack.equals(homePageDipLotInfo.getDiagType()))) {
                    return null;
                } else if (StringUtils.isNotEmpty(dipCode) && (!dipCode.equals(homePageDipLotInfo.getDipDiseCode()))) {
                    return null;
                } else {
                    //设置分数为0
                    BigDecimal score = new BigDecimal(0);
                    if (verifBatch != null && verifBatch.getVerifBatchId() != null) {
                        score = verifBatch.getVerifBatchScore();
                    }
                    homepageListVo.setScore(score);
                    homepageListVo.setGroupDiseCode(homePageDipLotInfo.getDipDiseCode());
                    homepageListVo.setGroupDiseName(homePageDipLotInfo.getDipDiseName());
                    homepageListVo.setDiagType(homePageDipLotInfo.getDiagTypeName());
                    homepageListVo.setTotalAmount(homePageDipLotInfo.getTotalAmount());
                    homepageListVo.setPayLevel(homePageDipLotInfo.getPayLevel());
                    homepageListVo.setMainOperCode(homePageDipLotInfo.getOperCode());
                    homepageListVo.setMainOperName(homePageDipLotInfo.getOperName());
                    homepageListVo.setMainDiagCode(homePageDipLotInfo.getDiagCode());
                    homepageListVo.setMainDiagName(homePageDipLotInfo.getDiagName());
                    return homepageListVo;
                }
            } else if ((StringUtils.isNotEmpty(focusOnTrack) && !ObjectUtils.isEmpty(homePageDipLotInfo)) || (StringUtils.isNotEmpty(dipCode) && !ObjectUtils.isEmpty(homePageDipLotInfo))) {
                return null;
            } else {
                return homepageListVo;
            }
        }).filter(Objects::nonNull).collect(Collectors.toList());
        //处理脱敏
        dealListDesensit(homepageListVos);
        return homepageListVos;
    }

    @Override
    public void uploadHomepage(String url) {
        if (ShiroUtils.getIp() != null) {
            profileNew = CommonUtils.getLocation();
        }
        String urlNew = url.replace(profileNew, profile);
        List<HomepageListVo> HomepageListVos = new ArrayList<>();
        InputStream is = null;
        try {
            is = new FileInputStream(new File(urlNew));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        ExcelUtil<HomepageListVo> util = new ExcelUtil<HomepageListVo>(HomepageListVo.class);
        try {
            HomepageListVos = util.importExcel(is);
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

//        for (LocalDiseaseDict localDiseaseDict : LocalDiseaseDicts) {
//            //添加类型数据
//            localDiseaseDict.setDataType(localDiseaseDict.getSettleName());
//            //添加基金和结算方式code
//            insertLocalDiseaseDictSettleCode(localDiseaseDict);
//            //添加基金代码
//            List<FuncTypeDictVo> funcTypeDictVos = funcTypeDictService.selectFuncTypeDictList(new FuncTypeDict());
//            for (FuncTypeDictVo funcTypeDictVo : funcTypeDictVos) {
//                if (funcTypeDictVo.getFundTypeName().equals(localDiseaseDict.getPayMethodName())) {
//                    localDiseaseDict.setPayMethodCode(funcTypeDictVo.getFundTypeCode());
//                }
//            }
//            localDiseaseDict.setStatusCd(1000);
//            //添加数据版本
//        }
//
//        //todo 导入校验打开
//        //judgeByNull(LocalDiseaseDicts);
//        //执行批量导入
//        if (LocalDiseaseDicts.size() > 0) {
//            insertLocalDiseaseDicts(LocalDiseaseDicts);
//        }
    }

    @Override
    public HomepageListDetailBasicsVo queryHomepageBasicsDetailByHomePageIdANDAdmissionNo(String medicalHomePageId, String admissionNo) {
        HomepageListDetailBasicsVo homepageListDetailVo = new HomepageListDetailBasicsVo();

        //查询MedicalHomePage
        MedicalHomePage medicalHomePage = medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        medicalHomePage = this.dealTranConstantsData(medicalHomePage);
        //拷贝medicalhomepage信息
        BeanUtils.copyProperties(medicalHomePage, homepageListDetailVo);
        //查询HomepageDiagnosisExtendVO信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = homepageDiagnosisesService.getHomePageDiagExtdVo(admissionNo);
        //查询审核结果
        HomePageReview queryReview = new HomePageReview();
        queryReview.setAdmissionNo(admissionNo);
        List<HomePageReview> homePageReviews = homePageReviewService.selectHomePageReviewList(queryReview);
        if (!ListUtil.isListEmpty(homePageReviews)) {
            homepageListDetailVo.setHomepageReview(Integer.valueOf(homePageReviews.get(0).getReviewStatus()));
        }
        //转化门诊诊断位置
        Iterator<HomePageDiagExtdVo> it = homePageDiagExtdVos.iterator();
        while (it.hasNext()) {
            HomePageDiagExtdVo homePageDiagExtdVo = it.next();
            if ("A10000".equals(homePageDiagExtdVo.getDiagnosisType())) {
                homepageListDetailVo.setDiagnosisCode(homePageDiagExtdVo.getDiagnosisCode());
                homepageListDetailVo.setDiagnosisName(homePageDiagExtdVo.getDiagnosisName());
                it.remove();
            }
        }
        homepageListDetailVo.setHomePageDiagExtdVos(homePageDiagExtdVos);

        //查询ListOperationVO信息
        List<ListOperation> listOperations = listOperationService.selectListOperationByHomePageIdANDAdmissionNo(admissionNo);
        List<ListOperationVoExc1> ListOperationVoExc1s = listOperations.stream().map((model) -> {
            ListOperationVoExc1 listOperationVoExc1 = new ListOperationVoExc1();
            BeanUtils.copyProperties(model, listOperationVoExc1);
            ListOperationDetail listOperationDetail = new ListOperationDetail();
            listOperationDetail.setListOperationId(model.getListOperationId());
            List<ListOperationDetail> listOperationDetails = listOperationDetailService.selectListOperationDetailList(listOperationDetail);
            if (listOperationDetails.size() > 0) {
                BeanUtils.copyProperties(listOperationDetails.get(0), listOperationVoExc1);
            }
            //麻醉方式替换
            this.dealTranConstantsDataListOperation(listOperationVoExc1);
            // 此处写ListOperationVo和domain不同的信息
            return listOperationVoExc1;
        }).collect(Collectors.toList());
        homepageListDetailVo.setListOperations(ListOperationVoExc1s);

        //费用新模型处理ListFeeVo
        List<ListFeeVo> listFeeVos = listFeesService.getListFeeVo(admissionNo);
        //首页部分不需要处理   处理ListFees信息
        /*List<PayByFoundVo> payByFoundVos = listFeeService.dealListFeeToPayByFoundVo(listFeeVos);
        homepageListDetailVo.setPayByFoundVos(payByFoundVos);*/
        homepageListDetailVo.setListFees(listFeeVos);
        //todo 添加患者基本信息
        PatientInfo patientInfo = new PatientInfo();
        patientInfo.setPatientId(medicalHomePage.getPatientId());
        List<PatientInfo> patientInfos = patientInfoService.selectPatientInfoList(patientInfo);
        this.dealTranConstantsDataPatientInfo(patientInfos.get(0));
        if (patientInfos.size() > 0)
            homepageListDetailVo.setPatientInfo(patientInfos.get(0));
        //添加病案首页诊断信息对象
        HomepageDiagnosis homepageDiagnosis = new HomepageDiagnosis();
        homepageDiagnosis.setAdmissionNo(admissionNo);
        List<HomepageDiagnosis> homepageDiagnoses = homepageDiagnosisService.selectHomepageDiagnosisList(homepageDiagnosis);
        if (homepageDiagnoses.size() > 0) {
            homepageListDetailVo.setHomepageDiagnosis(homepageDiagnoses.get(0));
        }
        //添加质控信息部分
        MedrecordQuality medrecordQuality = new MedrecordQuality();
        medrecordQuality.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MedrecordQuality> medrecordQualities = medrecordQualityService.selectMedrecordQualityList(medrecordQuality);
        if (medrecordQualities.size() > 0)
            homepageListDetailVo.setMedrecordQuality(medrecordQualities.get(0));
        //添加住院信息
        MedrecordInhospInfo medrecordInhospInfo = new MedrecordInhospInfo();
        medrecordInhospInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MedrecordInhospInfo> medrecordInhospInfos = medrecordInhospInfoService.selectMedrecordInhospInfoList(medrecordInhospInfo);
        if (medrecordInhospInfos.size() > 0)
            homepageListDetailVo.setMedrecordInhospInfo(medrecordInhospInfos.get(0));

        //添加医生信息
        MedrecordDoctorInfo medrecordDoctorInfo = new MedrecordDoctorInfo();
        medrecordDoctorInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MedrecordDoctorInfo> medrecordDoctorInfos = medrecordDoctorInfoService.selectMedrecordDoctorInfoList(medrecordDoctorInfo);
        if (medrecordDoctorInfos.size() > 0)
            homepageListDetailVo.setMedrecordDoctorInfo(medrecordDoctorInfos);
        //添加新生儿对象
        MdedrecordsBabyInfo mdedrecordsBabyInfo = new MdedrecordsBabyInfo();
        mdedrecordsBabyInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBabyInfo> mdedrecordsBabyInfos = mdedrecordsBabyInfoService.selectMdedrecordsBabyInfoList(mdedrecordsBabyInfo);
        if (mdedrecordsBabyInfos.size() > 0)
            homepageListDetailVo.setMdedrecordsBabyInfo(mdedrecordsBabyInfos.get(0));
        //添加昏迷时间表
        MdedrecordsBrainInjury mdedrecordsBrainInjury = new MdedrecordsBrainInjury();
        mdedrecordsBrainInjury.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBrainInjury> mdedrecordsBrainInjuries = mdedrecordsBrainInjuryService.selectMdedrecordsBrainInjuryList(mdedrecordsBrainInjury);
        if (mdedrecordsBrainInjuries.size() > 0)
            homepageListDetailVo.setMdedrecordsBrainInjury(mdedrecordsBrainInjuries.get(0));
        //添加护理天数
        MdedrecordsNursingDay mdedrecordsNursingDay = new MdedrecordsNursingDay();
        mdedrecordsNursingDay.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsNursingDay> mdedrecordsNursingDays = mdedrecordsNursingDayService.selectMdedrecordsNursingDayList(mdedrecordsNursingDay);
        if (mdedrecordsNursingDays.size() > 0)
            homepageListDetailVo.setMdedrecordsNursingDay(mdedrecordsNursingDays.get(0));
        //添加离院天数
        MdedrecordsDischarge mdedrecordsDischarge = new MdedrecordsDischarge();
        mdedrecordsDischarge.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsDischarge> mdedrecordsDischarges = mdedrecordsDischargeService.selectMdedrecordsDischargeList(mdedrecordsDischarge);
        if (mdedrecordsDischarges.size() > 0)
            homepageListDetailVo.setMdedrecordsDischarge(mdedrecordsDischarges.get(0));
        //添加呼吸机
        MdedrecordsVent mdedrecordsVent = new MdedrecordsVent();
        mdedrecordsVent.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsVent> mdedrecordsVents = mdedrecordsVentService.selectMdedrecordsVentList(mdedrecordsVent);
        if (mdedrecordsVents.size() > 0)
            homepageListDetailVo.setMdedrecordsVent(mdedrecordsVents.get(0));
        //添加ICU
        MdedrecordsIcu mdedrecordsIcu = new MdedrecordsIcu();
        mdedrecordsIcu.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsIcu> mdedrecordsIcus = mdedrecordsIcuService.selectMdedrecordsIcuList(mdedrecordsIcu);
        homepageListDetailVo.setMdedrecordsIcus(mdedrecordsIcus);
        //添加血液对象
        MdedrecordsBoold mdedrecordsBoold = new MdedrecordsBoold();
        mdedrecordsBoold.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBoold> mdedrecordsBoolds = mdedrecordsBooldService.selectMdedrecordsBooldList(mdedrecordsBoold);
        if (mdedrecordsBoolds.size() > 0) {
            homepageListDetailVo.setMdedrecordsBoold(mdedrecordsBoolds.get(0));
        }
        //数据脱敏
        dealDesensiteInformation(homepageListDetailVo, homepageListDetailVo.getPatientInfo(), homepageListDetailVo.getMedrecordDoctorInfo(), homepageListDetailVo.getHomePageDiagExtdVos(), homepageListDetailVo.getListOperations());
        return homepageListDetailVo;
    }

    public <T> void dealDesensiteInformation(T t, PatientInfo
            patientInfo, List<MedrecordDoctorInfo> medrecordDoctorInfos, List<HomePageDiagExtdVo> homepageDiagnosisExtends, List<ListOperationVoExc1> listOperationVoExc1s) {
        this.dealPatientInfoDesensit(patientInfo);
        if (t instanceof HomepageListDetailBasicsVo) {
            //病案首页
            HomepageListDetailBasicsVo homepageListDetailBasicsVo = (HomepageListDetailBasicsVo) t;
            //姓名
            homepageListDetailBasicsVo.setPatientName(dealDesensiteNameUse(homepageListDetailBasicsVo.getPatientName()));
            //主治医生
            homepageListDetailBasicsVo.setDoctorName(dealDesensiteNameUse(homepageListDetailBasicsVo.getDoctorName()));
            //责任护士
            homepageListDetailBasicsVo.setRespNursName(dealDesensiteNameUse(homepageListDetailBasicsVo.getRespNursName()));
            MedrecordQuality medrecordQuality = homepageListDetailBasicsVo.getMedrecordQuality();
            //质控医生
            medrecordQuality.setQualDoctorName(dealDesensiteNameUse(medrecordQuality.getQualDoctorName()));
            //质控护士
            medrecordQuality.setQualNurseName(dealDesensiteNameUse(medrecordQuality.getQualNurseName()));
            this.dealMedrecordDoctorInfoDesensite(medrecordDoctorInfos);
            //this.dealDiagDesensite(homepageDiagnosisExtends);
            this.dealOperDesensite(listOperationVoExc1s);
        } else if (t instanceof SettlementListDetailVo) {
            //结算清单
            SettlementListDetailVo settlementListDetailVo = (SettlementListDetailVo) t;
            //姓名
            settlementListDetailVo.setPatientName(dealDesensiteNameUse(settlementListDetailVo.getPatientName()));
            //主治医生
            settlementListDetailVo.setDoctorName(dealDesensiteNameUse(settlementListDetailVo.getDoctorName()));
            //责任护士
            settlementListDetailVo.setRespNursName(dealDesensiteNameUse(settlementListDetailVo.getRespNursName()));
        } else if (t instanceof MedicalHomePageVo) {
            //预分组
            MedicalHomePageVo medicalHomePageVo = (MedicalHomePageVo) t;
            //姓名
            medicalHomePageVo.setPatientName(dealDesensiteNameUse(medicalHomePageVo.getPatientName()));
        } else {

        }
    }

    private void dealDiagDesensite(List<HomePageDiagExtdVo> homepageDiagnosisExtends) {
        if ((!ObjectUtils.isEmpty(homepageDiagnosisExtends)) && (!ListUtil.isListEmpty(homepageDiagnosisExtends))) {
            for (HomePageDiagExtdVo homePageDiagExtdVo : homepageDiagnosisExtends) {
            }
        }
    }

    private void dealOperDesensite(List<ListOperationVoExc1> listOperationVoExc1s) {
        if ((!ObjectUtils.isEmpty(listOperationVoExc1s)) && (!ListUtil.isListEmpty(listOperationVoExc1s))) {
            for (ListOperationVoExc1 listOperationVoExc1 : listOperationVoExc1s) {
                listOperationVoExc1.setOperationDoctorName(this.dealDesensiteNameUse(listOperationVoExc1.getOperationDoctorName()));
                listOperationVoExc1.setAnesthesiologistName(this.dealDesensiteNameUse(listOperationVoExc1.getAnesthesiologistName()));
                listOperationVoExc1.setFirstOperdoctorname(this.dealDesensiteNameUse(listOperationVoExc1.getFirstOperdoctorname()));
                listOperationVoExc1.setSecondOperdoctorname(this.dealDesensiteNameUse(listOperationVoExc1.getSecondOperdoctorname()));
            }
        }
    }

    //
    private String dealDesensiteNameUse(String name) {
        if (StringUtils.isNotEmpty(name)) {
            return name.substring(0, 1) + GenerateXSign("name", name.length());
        }
        return name;
    }

    private void dealMedrecordDoctorInfoDesensite(List<MedrecordDoctorInfo> medrecordDoctorInfos) {
        if ((!ObjectUtils.isEmpty(medrecordDoctorInfos)) && (!ListUtil.isListEmpty(medrecordDoctorInfos))) {
            for (MedrecordDoctorInfo medrecordDoctorInfo : medrecordDoctorInfos) {
                medrecordDoctorInfo.setDoctorName(dealDesensiteNameUse(medrecordDoctorInfo.getDoctorName()));
            }
        }
    }

    private void dealPatientInfoDesensit(PatientInfo patientInfo) {
        if (!ObjectUtils.isEmpty(patientInfo)) {
            //姓名
            String name = patientInfo.getName();
            if (StringUtils.isNotEmpty(name)) {
                patientInfo.setName(name.substring(0, 1) + GenerateXSign("name", name.length()));
            }
            //出生地
            String birthAddr = patientInfo.getBirthAddr();
            if (StringUtils.isNotEmpty(birthAddr)) {
                patientInfo.setBirthAddr(birthAddr.substring(0, 3) + GenerateXSign("addr", birthAddr.length()));
            }
            //户籍（省地址）
            String residenceProvince = patientInfo.getResidenceProvince();
            if (StringUtils.isNotEmpty(residenceProvince)) {
                patientInfo.setResidenceCity("XX市");
                patientInfo.setResidenceCounty("XX县");
            }
            //现住址
            String currentAddress = patientInfo.getCurrentAddress();
            if (StringUtils.isNotEmpty(currentAddress)) {
                String[] str = currentAddress.split("省");
                patientInfo.setCurrentAddress(str[0] + "XXXXXXXXXX");
            }
            //户口地址
//            String currentAddress = patientInfo.getCurrentAddress();
//            if (StringUtils.isNotEmpty(currentAddress)) {
//                String[] str = currentAddress.split("省");
//                patientInfo.setCurrentAddress(str[0] + "XXXXXXXXXX");
//            }
            //工作单位名称
            String workUnitName = patientInfo.getWorkUnitName();
            if (StringUtils.isNotEmpty(workUnitName)) {
                patientInfo.setWorkUnitName(workUnitName.substring(0, 3) + GenerateXSign("addr", workUnitName.length()));
            }
            //工作单位地址
            String workUnitAddr = patientInfo.getWorkUnitAddr();
            if (StringUtils.isNotEmpty(workUnitAddr)) {
                patientInfo.setWorkUnitAddr(workUnitAddr.substring(0, 3) + GenerateXSign("addr", workUnitAddr.length()));
            }
            //联系电话
            String PhoneNo = patientInfo.getPhoneNo();
            if (StringUtils.isNotEmpty(PhoneNo)) {
                patientInfo.setPhoneNo(PhoneNo.substring(0, 6) + GenerateXSign("phone", PhoneNo.length()) + PhoneNo.substring(PhoneNo.length() - 4));
            }
            //单位电话
            String workUnitPhone = patientInfo.getWorkUnitPhone();
            if (StringUtils.isNotEmpty(workUnitPhone)) {
                patientInfo.setWorkUnitPhone(workUnitPhone.substring(0, 6) + GenerateXSign("phone", workUnitPhone.length()) + workUnitPhone.substring(workUnitPhone.length() - 4));
            }
            //联系人姓名
            String contactPerson1 = patientInfo.getContactPerson1();
            if (StringUtils.isNotEmpty(contactPerson1)) {
                patientInfo.setContactPerson1(contactPerson1.substring(0, 1) + GenerateXSign("name", contactPerson1.length()));
            }
            //联系人1现住址
            String contactCurrentAddress1 = patientInfo.getContactCurrentAddress1();
            if (StringUtils.isNotEmpty(contactCurrentAddress1)) {
                String[] str = contactCurrentAddress1.split("省");
                patientInfo.setContactCurrentAddress1(str[0] + "XXXXXXXXXX");
            }
            //紧急联系人电话1
            String contactPhoneNo1 = patientInfo.getContactPhoneNo1();
            if (StringUtils.isNotEmpty(contactPhoneNo1)) {
                patientInfo.setContactPhoneNo1(contactPhoneNo1.substring(0, 6) + GenerateXSign("phone", contactPhoneNo1.length()) + contactPhoneNo1.substring(contactPhoneNo1.length() - 4));

            }
        }
    }

    //处理列表脱敏问题
    public <T> void dealListDesensit(List<T> t) {
        if ((!ListUtil.isListEmpty(t))) {
            if (t.get(0) instanceof HomepageCompreVo) {
                List<HomepageCompreVo> homepageCompreVos = (List<HomepageCompreVo>) t;
                for (HomepageCompreVo homepageCompreVo : homepageCompreVos) {
                    String name = homepageCompreVo.getPatientName();
                    if (StringUtils.isNotEmpty(name)) {
                        homepageCompreVo.setPatientName(name.substring(0, 1) + GenerateXSign("name", name.length()));
                    }
                    if (StringUtils.isNotEmpty(homepageCompreVo.getAttending())) {
                        homepageCompreVo.setAttending(homepageCompreVo.getAttending().substring(0, 1) + GenerateXSign("name", homepageCompreVo.getAttending().length()));
                    }
                }
            } else if (t.get(0) instanceof SettlementListCompreVo) {
                List<SettlementListCompreVo> settlementListCompreVos = (List<SettlementListCompreVo>) t;
                for (SettlementListCompreVo settlementListCompreVo : settlementListCompreVos) {
                    String name = settlementListCompreVo.getPatientName();
                    if (StringUtils.isNotEmpty(name)) {
                        settlementListCompreVo.setPatientName(name.substring(0, 1) + GenerateXSign("name", name.length()));
                    }
                    //主诊医师
                    String doctorName = settlementListCompreVo.getDoctorName();
                    if (StringUtils.isNotEmpty(doctorName)) {
                        settlementListCompreVo.setDoctorName(doctorName.substring(0, 1) + GenerateXSign("name", doctorName.length()));
                    }
                    //编码员
                    String createStaff = settlementListCompreVo.getCreateStaff();
                    if (StringUtils.isNotEmpty(createStaff)) {
                        settlementListCompreVo.setCreateStaff(createStaff.substring(0, 1) + GenerateXSign("name", createStaff.length()));
                    }

                }
            } else if (t.get(0) instanceof HomepageListVo) {
                List<HomepageListVo> homepageListVos = (List<HomepageListVo>) t;
                for (HomepageListVo homepageListVo : homepageListVos) {
                    String name = homepageListVo.getPatientName();
                    if (StringUtils.isNotEmpty(name)) {
                        homepageListVo.setPatientName(name.substring(0, 1) + GenerateXSign("name", name.length()));
                    }
                    //主诊医师
                    String doctorName = homepageListVo.getDoctorName();
                    if (StringUtils.isNotEmpty(doctorName)) {
                        homepageListVo.setDoctorName(doctorName.substring(0, 1) + GenerateXSign("name", doctorName.length()));
                    }
                    //编码员
                    String createStaff = homepageListVo.getStaffName();
                    if (StringUtils.isNotEmpty(name)) {
                        homepageListVo.setStaffName(createStaff.substring(0, 1) + GenerateXSign("name", createStaff.length()));
                    }
                }
            } else {

            }
        }

    }

    @Override
    public VerifAuditMedicalDetailBasicsVo selectAuditMedicalBasicsByIdAndAdmission(String medicalHomePageId, String admissionNo) {
        VerifAuditMedicalDetailBasicsVo verifAuditMedicalDetailBasicsVo = new VerifAuditMedicalDetailBasicsVo();
        //查询MedicalHomePage
        MedicalHomePage medicalHomePage = medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        medicalHomePage = this.dealTranConstantsData(medicalHomePage);
        //拷贝medicalhomepage信息
        BeanUtils.copyProperties(medicalHomePage, verifAuditMedicalDetailBasicsVo);
        //查询HomepageDiagnosisExtendVO信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = homepageDiagnosisesService.getHomePageDiagExtdVo(admissionNo);
        //转移中医西医信息位置
        List<HomePageDiagExtdVo> newHomePageDiagExtdVos = homepageDiagnosisExtendService.dealOutPatientAuditUse(homePageDiagExtdVos, verifAuditMedicalDetailBasicsVo);
        verifAuditMedicalDetailBasicsVo.setHomePageDiagExtdVos(newHomePageDiagExtdVos);

        //查询ListOperationVO信息
        List<ListOperation> listOperations = listOperationService.selectListOperationByHomePageIdANDAdmissionNo(admissionNo);
        List<ListOperationVoExc1> ListOperationVoExc1s = listOperations.stream().map((model) -> {
            ListOperationVoExc1 listOperationVoExc1 = new ListOperationVoExc1();
            BeanUtils.copyProperties(model, listOperationVoExc1);
            ListOperationDetail listOperationDetail = new ListOperationDetail();
            listOperationDetail.setListOperationId(model.getListOperationId());
            List<ListOperationDetail> listOperationDetails = listOperationDetailService.selectListOperationDetailList(listOperationDetail);
            if (listOperationDetails.size() > 0) {
                BeanUtils.copyProperties(listOperationDetails.get(0), listOperationVoExc1);
            }
            //麻醉方式替换
            this.dealTranConstantsDataListOperation(listOperationVoExc1);
            // 此处写ListOperationVo和domain不同的信息
            return listOperationVoExc1;
        }).collect(Collectors.toList());
        verifAuditMedicalDetailBasicsVo.setListOperations(ListOperationVoExc1s);

        //费用新模型处理ListFeeVo
        List<ListFeeVo> listFeeVos = listFeesService.getListFeeVo(admissionNo);
        //处理ListFees信息
        List<PayByFoundVo> payByFoundVos = listFeeService.dealListFeeToPayByFoundVo(listFeeVos);
        verifAuditMedicalDetailBasicsVo.setPayByFoundVos(payByFoundVos);
        verifAuditMedicalDetailBasicsVo.setListFees(listFeeVos);
        //todo 添加患者基本信息
        PatientInfo patientInfo = new PatientInfo();
        patientInfo.setPatientId(medicalHomePage.getPatientId());
        List<PatientInfo> patientInfos = patientInfoService.selectPatientInfoList(patientInfo);
        this.dealTranConstantsDataPatientInfo(patientInfos.get(0));
        if (patientInfos.size() > 0)
            verifAuditMedicalDetailBasicsVo.setPatientInfo(patientInfos.get(0));
        //添加新生儿对象
        MdedrecordsBabyInfo mdedrecordsBabyInfo = new MdedrecordsBabyInfo();
        mdedrecordsBabyInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBabyInfo> mdedrecordsBabyInfos = mdedrecordsBabyInfoService.selectMdedrecordsBabyInfoList(mdedrecordsBabyInfo);
        if (mdedrecordsBabyInfos.size() > 0)
            verifAuditMedicalDetailBasicsVo.setMdedrecordsBabyInfo(mdedrecordsBabyInfos.get(0));
        //添加昏迷时间表
        MdedrecordsBrainInjury mdedrecordsBrainInjury = new MdedrecordsBrainInjury();
        mdedrecordsBrainInjury.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBrainInjury> mdedrecordsBrainInjuries = mdedrecordsBrainInjuryService.selectMdedrecordsBrainInjuryList(mdedrecordsBrainInjury);
        if (mdedrecordsBrainInjuries.size() > 0)
            verifAuditMedicalDetailBasicsVo.setMdedrecordsBrainInjury(mdedrecordsBrainInjuries.get(0));
        //添加护理天数
        MdedrecordsNursingDay mdedrecordsNursingDay = new MdedrecordsNursingDay();
        mdedrecordsNursingDay.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsNursingDay> mdedrecordsNursingDays = mdedrecordsNursingDayService.selectMdedrecordsNursingDayList(mdedrecordsNursingDay);
        if (mdedrecordsNursingDays.size() > 0)
            verifAuditMedicalDetailBasicsVo.setMdedrecordsNursingDay(mdedrecordsNursingDays.get(0));
        //添加离院天数
        MdedrecordsDischarge mdedrecordsDischarge = new MdedrecordsDischarge();
        mdedrecordsDischarge.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsDischarge> mdedrecordsDischarges = mdedrecordsDischargeService.selectMdedrecordsDischargeList(mdedrecordsDischarge);
        if (mdedrecordsDischarges.size() > 0)
            verifAuditMedicalDetailBasicsVo.setMdedrecordsDischarge(mdedrecordsDischarges.get(0));
        //添加呼吸机
        MdedrecordsVent mdedrecordsVent = new MdedrecordsVent();
        mdedrecordsVent.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsVent> mdedrecordsVents = mdedrecordsVentService.selectMdedrecordsVentList(mdedrecordsVent);
        if (mdedrecordsVents.size() > 0)
            verifAuditMedicalDetailBasicsVo.setMdedrecordsVent(mdedrecordsVents.get(0));
        //添加ICU
        MdedrecordsIcu mdedrecordsIcu = new MdedrecordsIcu();
        mdedrecordsIcu.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsIcu> mdedrecordsIcus = mdedrecordsIcuService.selectMdedrecordsIcuList(mdedrecordsIcu);
        verifAuditMedicalDetailBasicsVo.setMdedrecordsIcus(mdedrecordsIcus);
        //添加血液对象
        MdedrecordsBoold mdedrecordsBoold = new MdedrecordsBoold();
        mdedrecordsBoold.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<MdedrecordsBoold> mdedrecordsBoolds = mdedrecordsBooldService.selectMdedrecordsBooldList(mdedrecordsBoold);
        if (mdedrecordsBoolds.size() > 0) {
            verifAuditMedicalDetailBasicsVo.setMdedrecordsBoold(mdedrecordsBoolds.get(0));
        }
        //添加医保反馈对象
        MedicalFeedback medicalFeedback = new MedicalFeedback();
        medicalFeedback.setAdmissionNo(admissionNo);
        List<MedicalFeedback> medicalFeedbacks = medicalFeedbackService.selectMedicalFeedbackList(medicalFeedback);
        if (medicalFeedbacks.size() > 0) {
            //添加医保反馈对象的inCome信息
            MedicalFeedback medicalFeedback1 = medicalFeedbacks.get(0);
            List<BigDecimal> feedBackIncomes = medicalFeedbackService.calculateIncome(medicalFeedback1.getMedicalPlanShouldAmount(), medicalFeedback1.getMedicalPlanTotalAmount(), admissionNo);
            medicalFeedback1.setOriginalPlanPayAmount(feedBackIncomes.get(0));
            medicalFeedback1.setDipPlanAsWholeAmount(feedBackIncomes.get(1));
            medicalFeedback1.setPoolOfIncomeChange(feedBackIncomes.get(2));
            //计算医保反馈对象费用比
            BigDecimal payLevel = medicalFeedback1.getMedicalPlanLevelAmount();
            BigDecimal totalAmountFeedBack = medicalFeedback1.getMedicalPlanTotalAmount();
            BigDecimal result = totalAmountFeedBack.divide(payLevel, 4, BigDecimal.ROUND_DOWN);
            medicalFeedback1.setFeeRatio(Double.parseDouble(result.toString()));
            verifAuditMedicalDetailBasicsVo.setMedicalFeedback(medicalFeedback1);
        }
        //处理脱敏
        dealDesensiteInformation(verifAuditMedicalDetailBasicsVo, verifAuditMedicalDetailBasicsVo.getPatientInfo(), null, verifAuditMedicalDetailBasicsVo.getHomePageDiagExtdVos(), verifAuditMedicalDetailBasicsVo.getListOperations());
        return verifAuditMedicalDetailBasicsVo;
    }

    @Override
    public List<Date> selectAllBillDate(String medicalType) {
        return medicalHomePageMapper.selectAllBillDate(medicalType);
    }

    @Override
    public List<Date> selectAllDischargeDate(String medicalType) {
        return medicalHomePageMapper.selectAllDischargeDate(medicalType);
    }

    @Override
    public List<HomepageCompreVo> queryAll2(String deptCode, String doctorCode, Integer hospitalTime, boolean shortAgain, String diagType) {
        //权限配置
        List<HomepageCompreVo> compreVos = new ArrayList<>();
        String doctorName = "";
        String deptName = "";
        SysUser sysUser = ShiroUtils.getSysUser();
        List<SysRole> roles = sysUser.getRoles();
        if (roles != null && roles.size() > 0) {
            if (BusiConstants.SYSTEM_ROLES_YS.equals(roles.get(0).getRoleKey())) {
                //todo 暂时关闭谁登录就是谁
                //  doctorName = sysUser.getUserName();
            }
        }
        //查询部门信息
        if (StringUtils.isNotEmpty(deptCode)) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(deptCode));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                deptName = sysDept.getDeptName();
                deptCode = "";
            }
        }
        List<HomepageCompreVo> compreVoDips = medicalHomePageMapper.selectHomapageCompreVoDip(deptCode, deptName, doctorCode, doctorName, hospitalTime, diagType);
        List<HomepageCompreVo> compreVoDrgs = medicalHomePageMapper.selectHomapageCompreVoDrg(deptCode, deptName, doctorCode, doctorName, hospitalTime, diagType);
        compreVos = this.removeHomepageCompre(compreVoDips, compreVoDrgs);
        if (shortAgain) {
            compreVos = compreVos.stream().filter(compreVo -> {
                return compreVo.getDipDiseCode() != null;
            }).collect(Collectors.toList());
            Map<String, List<HomepageCompreVo>> duplicateCompreMaps = this.findDuplicates(compreVos);
            for (Map.Entry<String, List<HomepageCompreVo>> map : duplicateCompreMaps.entrySet()) {
                List<HomepageCompreVo> value = map.getValue();
                Boolean fifthFlag = false;
                if (value.size() > 1) {
                    //检验时间
                    fifthFlag = this.judgeTimeInFifthDay(value);
                    //如果不在15日内删除
                }
                if (!fifthFlag) {
                    compreVos.removeAll(value);
                }
            }
        }
        for (HomepageCompreVo homepageCompreVo : compreVos) {
            //计算费用比
            BigDecimal payLevel = new BigDecimal(1);
            if (homepageCompreVo.getAvgAmount() != null) {
                payLevel = homepageCompreVo.getAvgAmount();
            }
            if (homepageCompreVo.getTotalAmount() != null) {
                BigDecimal result = homepageCompreVo.getTotalAmount().divide(payLevel, 4, BigDecimal.ROUND_DOWN);
                homepageCompreVo.setCostRatio(result);
            }
            //计算实际住院日
            int day = DateUtils.differentDaysByMillisecondAbs(homepageCompreVo.getAdmissionDate(), homepageCompreVo.getDischargeDate()) + 1;
            homepageCompreVo.setHospitalTime(day);

        }
        //去除住院天数大于...
        if (hospitalTime != null) {
            Iterator<HomepageCompreVo> iterator = compreVos.iterator();
            while (iterator.hasNext()) {
                HomepageCompreVo next = iterator.next();
                if (next.getHospitalTime() - hospitalTime < 0) {
                    iterator.remove();
                }
            }
        }
        dealListDesensit(compreVos);
        return compreVos;
    }

    /*判断时间是否相聚15日内*/
    private Boolean judgeTimeInFifthDay(List<HomepageCompreVo> homepageCompreVos) {
        for (HomepageCompreVo homepageCompreVo1 : homepageCompreVos) {
            for (HomepageCompreVo homepageCompreVo2 : homepageCompreVos) {
                Date dischargeDate = homepageCompreVo1.getDischargeDate();
                Date admissionDate = homepageCompreVo2.getAdmissionDate();
                if (dischargeDate != null && admissionDate != null) {
                    int day = DateUtils.differentDaysByMillisecondAbs(dischargeDate, admissionDate);
                    if (day < 15) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /*获取有多次入院的病例*/
    private Map<String, List<HomepageCompreVo>> findDuplicates(List<HomepageCompreVo> compreList) {
        Map<String, List<HomepageCompreVo>> frequencyMap = new HashMap<>();

        for (HomepageCompreVo element : compreList) {
            List<HomepageCompreVo> homepageCompreVos = frequencyMap.get(element.getAdmissionNo());
            if (homepageCompreVos == null || homepageCompreVos.size() == 0) {
                List<HomepageCompreVo> homepageCompreVoNew = new ArrayList<>();
                homepageCompreVoNew.add(element);
                frequencyMap.put(element.getAdmissionNo(), homepageCompreVoNew);
            } else {
                homepageCompreVos.add(element);
            }
        }
        return frequencyMap;
    }

    @Override
    public List<HomepageListVo> queryList2(String recordIdOrHospitalizedNo, String diagType, String deptId, String doctorCode, String staffCode, String groupCode, String date, String dateType, String problemType, Integer pageIndex, Integer pageSize) {
        String deptName = "";
        if (StringUtils.isNotEmpty(deptId)) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(deptId));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                deptName = sysDept.getDeptName();
            }
        }
        List<HomepageListVo> homepageListVos = new ArrayList<>();
        MedicalHomePage verifMedical = new MedicalHomePage();
        // this.dealIsLocalMedical(verifMedical,"");
        if (StringUtils.isNotEmpty(problemType)) {
            this.dealVerifTypeCode(verifMedical, problemType);
        }
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
//        if (pageIndex != null) {
//            PageHelper.startPage(pageIndex, pageSize);
//        }
        List<HomepageListVo> homepageListVosDIP = medicalHomePageMapper.queryHomepageListDIP(recordIdOrHospitalizedNo, diagType, "", deptName, doctorCode, "", staffCode, groupCode, verifMedical.getIsLocalMedical(), verifMedical.getVerifProblemTypeCodes(), dateByRange.get(0), dateByRange.get(1));
//        if (pageIndex != null) {
//            PageHelper.startPage(pageIndex, pageSize);
//        }
        List<HomepageListVo> homepageListVosDRG = medicalHomePageMapper.queryHomepageListDRG(recordIdOrHospitalizedNo, diagType, "", deptName, doctorCode, "", staffCode, groupCode, verifMedical.getIsLocalMedical(), verifMedical.getVerifProblemTypeCodes(), dateByRange.get(0), dateByRange.get(1));
        PageHelper.clearPage();
        homepageListVos = this.removeHomepageListVo(homepageListVosDIP, homepageListVosDRG);
        //添加质控类型数据
        for (HomepageListVo homepageListVo : homepageListVos) {
            List<MedicalHomePageAttr> medicalHomePageAttrs = homepageListVo.getMedicalHomePageAttrs();
            if (StringUtils.isNotEmpty(medicalHomePageAttrs)) {
                for (MedicalHomePageAttr medicalHomePageAttr : medicalHomePageAttrs) {
                    if (20230822856l == medicalHomePageAttr.getAttrId()) {
                        homepageListVo.setProblemType(medicalHomePageAttr.getAttrValue());
                        break;
                    }
                }
            }
        }
        //处理脱敏
        dealListDesensit(homepageListVos);
        return homepageListVos;
    }

    @Override
    public List<SettlementListCompreVo> querySettlementListCompre2(String medicalRecordId, String admissionNo, String focusOnTrack, String deptId, String dipCode, String doctorCode, String doctorName, String staffCode, String billDate, String unusualFlag, String problemType, String poolOfIncomeChange, Integer pageIndex, Integer pageSize) {
        List<SettlementListCompreVo> settlementListCompreVos = new ArrayList<>();
        String deptName = "";
        //查询部门信息
        if (StringUtils.isNotEmpty(deptId)) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(deptId));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                deptName = sysDept.getDeptName();
            }
        }
        MedicalHomePage verifMedical = new MedicalHomePage();
        if (StringUtils.isNotEmpty(problemType) || StringUtils.isNotEmpty(unusualFlag)) {
            this.dealVerifTypeCode(verifMedical, problemType);
            this.dealIsLocalMedical(verifMedical, unusualFlag);
        }
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(billDate, "");
//        if (pageIndex != null) {
//            PageHelper.startPage(pageIndex, pageSize);
//        }
        List<SettlementListCompreVo> settlementListCompreVosDip = medicalHomePageMapper.selectSettlementListCompreDip(medicalRecordId, admissionNo, focusOnTrack, "", deptName, dipCode, doctorCode, doctorName, staffCode, verifMedical.getIsLocalMedical(), verifMedical.getVerifProblemTypeCodes(), poolOfIncomeChange, dateByRange.get(0), dateByRange.get(1));
//        if (pageIndex != null) {
//            PageHelper.startPage(pageIndex, pageSize);
//        }
        List<SettlementListCompreVo> settlementListCompreVosDrg = medicalHomePageMapper.selectSettlementListCompreDrg(medicalRecordId, admissionNo, focusOnTrack, "", deptName, dipCode, doctorCode, doctorName, staffCode, verifMedical.getIsLocalMedical(), verifMedical.getVerifProblemTypeCodes(), poolOfIncomeChange, dateByRange.get(0), dateByRange.get(1));
//        if (pageIndex != null) {
//            PageHelper.clearPage();
//        }
        settlementListCompreVos = this.removeSettlementList(settlementListCompreVosDip, settlementListCompreVosDrg);
        //添加质控类型数据
        for (SettlementListCompreVo settlementListCompreVo : settlementListCompreVos) {
            List<MedicalHomePageAttr> medicalHomePageAttrs = settlementListCompreVo.getMedicalHomePageAttrs();
            if (StringUtils.isNotEmpty(medicalHomePageAttrs)) {
                for (MedicalHomePageAttr medicalHomePageAttr : medicalHomePageAttrs) {
                    if (20230822856l == medicalHomePageAttr.getAttrId()) {
                        settlementListCompreVo.setProblemType(medicalHomePageAttr.getAttrValue());
                        break;
                    }
                }
            }
        }
        //数据脱敏
        dealListDesensit(settlementListCompreVos);
        return settlementListCompreVos;
    }

    @Override
    public Integer selectMedicalHomePageCount(Integer type) {
        return medicalHomePageMapper.selectMedicalHomePageCount(type);
    }

    @Override
    public List<Map<String, String>> queryListAllAdmission(String recordIdOrHospitalizedNo, String diagType, String problemType, String deptId, String doctorCode, String staffCode, String staffName, String date, String dateType, String groupCode) {
        String deptName = "";
        if (StringUtils.isNotEmpty(deptId)) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(deptId));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                deptName = sysDept.getDeptName();
            }
        }
        List<HomepageListVo> homepageListVos = new ArrayList<>();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        MedicalHomePage queryMedical = new MedicalHomePage();
        if (StringUtils.isNotEmpty(problemType)) {
            this.dealVerifTypeCode(queryMedical, problemType);
        }
        List<Map<String, String>> result = medicalHomePageMapper.queryListAllAdmission(recordIdOrHospitalizedNo, diagType, queryMedical.getVerifProblemTypeCodes(), "", deptName, doctorCode, "", staffCode, groupCode, dateByRange.get(0), dateByRange.get(1));

        return result;
    }

    @Override
    public DateVo selectAllDate(String type, String medicalType, String dateType) {
        /*type day,month
        medicalType 1000/2000
        dataType dischargeDate billDate date*/
        DateVo dateVo = new DateVo();
        List<Date> dates = new ArrayList<>();
        if ("4000".equals(medicalType)) {
            //医保审核
            if ("dischargeDate".equals(dateType)) {
                dates = verifAuditBatchMapper.selectDischargeDate();
            } else {
                dates = verifAuditBatchMapper.selectBillDate();
            }
        } else if ("5000".equals(medicalType)) {
            //当地分组字典
            if ("date".equals(dateType)) {
                List<String> years = localDiseaseDictMapper.selectAllDate();
                dateVo.setYear(years);
                return dateVo;
            }

        } else if ("6000".equals(medicalType)) {
            //点值费率
            if ("date".equals(dateType)) {
                List<String> years = settleRatioDictMapper.selectAllYear();
                dateVo.setYear(years);
                return dateVo;
            }
        } else if ("3000".equals(medicalType)) {
            //医保反馈数据
            medicalType = "1000";
            if ("dischargeDate".equals(dateType)) {
                dates = this.selectAllDischargeDate(medicalType);
            } else {
                dates = medicalFeedbackMapper.selectAllBIllDate();
            }
        } else if ("1000".equals(medicalType) || "2000".equals(medicalType)) {
            //清单和首页
            if ("dischargeDate".equals(dateType)) {
                dates = this.selectAllDischargeDate(medicalType);
            } else {
                dates = this.selectAllBillDate(medicalType);
            }
        } else {
            return new DateVo();
        }

        if (!ListUtil.isListEmpty(dates)) {
            //进行判断
            if (StringUtils.isEmpty(type)) {
                com.org.dsmms.busi.utils.DateUtils.getDateVo("month", dates, dateVo);
                com.org.dsmms.busi.utils.DateUtils.getDateVo("year", dates, dateVo);
            } else {
                String[] splits = type.split(",");
                if (splits.length > 0) {
                    for (int i = 0; i < splits.length; i++) {
                        com.org.dsmms.busi.utils.DateUtils.getDateVo(splits[i], dates, dateVo);
                    }
                }
            }
        }
        if (dateVo.getQuarter() != null) {
            dateVo.setQuarter(dateVo.getQuarter().stream().distinct().collect(Collectors.toList()));
        }
        return dateVo;
    }

    @Override
    @Async("taskExecutor")
    @Transactional(propagation = Propagation.REQUIRES_NEW, rollbackFor = RuntimeException.class)
    public String addGroupQuartz(String medicalType) {
        if (StringUtils.isNotEmpty(medicalType)) {
            List<MedicalHomePage> homePages = new ArrayList<>();
            MedicalHomePage queryMedical = new MedicalHomePage();
            String[] types = medicalType.split(",");
            for (int i = 0; i < types.length; i++) {
                queryMedical.setStatusCd(Integer.parseInt(types[i]));
                homePages.addAll(medicalHomePageMapper.selectMedicalHomePageList(queryMedical));
            }
            sysJobBusiMapper.deleteSysJobBusiByBusiCode(BusiConstants.BUSI_CODE_GROUP_DIP);
            if (!ListUtil.isListEmpty(homePages)) {
                //todo 暂时关闭
                for (MedicalHomePage medicalHomePage : homePages) {
                    SysJobBusi sysJobBusi = new SysJobBusi();
                    sysJobBusi.setBusiStatus("0");
                    sysJobBusi.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
                    sysJobBusi.setBusiCode(BusiConstants.BUSI_CODE_GROUP_DIP);
                    String dateKey = medicalHomePage.getAdmissionNo() + "," + medicalHomePage.getMedicalHomePageId() + "," + medicalType;
                    sysJobBusi.setDataKey(dateKey);
                    sysJobBusiMapper.insertSysJobBusi(sysJobBusi);
                }
            }
            if (String.valueOf(BusiConstants.SYSTEM_SETTLE).equals(medicalType))
                return "已添加结算清单部分至定时任务";
            else if (String.valueOf(BusiConstants.SYSTEM_HOMEPAGE).equals(medicalType)) {
                return "已添加病案首页部分至定时任务";
            } else {
                return "已添加全部病例部分至定时任务";
            }
        }
        return "未识别范围";
    }

    @Override
    public List<MedicalHomePage> selectMedicalHomePageDRGDIPList(MedicalHomePage medicalHomePage) {
        return medicalHomePageMapper.selectMedicalHomePageDRGDIPList(medicalHomePage);
    }

    @Override
    public List<MedicalHomePage> selectMedicalHomePageVerifCodeVerifList(MedicalHomePage medicalHomePage) {
        return medicalHomePageMapper.selectMedicalHomePageVerifCodeVerifList(medicalHomePage);
    }

    @Override
    public void dealVerifTypeCode(MedicalHomePage medicalHomePage1, String verifType) {
        if (StringUtils.isNotEmpty(verifType)) {
            if ("code".equals(verifType)) {
                medicalHomePage1.setVerifProblemTypeCodes(new String[]{
                        "1000", "4000", "5000", "7000"
                });
            } else if ("unCode".equals(verifType)) {
                medicalHomePage1.setVerifProblemTypeCodes(new String[]{
                        "2000", "4000", "6000", "7000"
                });
            } else if ("illegal".equals(verifType)) {
                medicalHomePage1.setVerifProblemTypeCodes(new String[]{
                        "3000", "5000", "6000", "7000"
                });
            } else if ("not".equals(verifType)) {
                medicalHomePage1.setVerifProblemTypeCodes(new String[]{
                        "0000", null
                });
            } else {
                medicalHomePage1.setVerifProblemTypeCodes(new String[]{
                        "1000", "2000", "3000", "4000", "5000", "6000", "7000", "0000"
                });
            }
        } else {
            medicalHomePage1.setVerifProblemTypeCodes(new String[]{
//                    "1000", "2000", "3000", "4000", "5000", "6000", "7000", "0000"
                    "9999"
            });
        }
    }

    @Override
    public void dealIsLocalMedical(MedicalHomePage medicalHomePage1, String unusualFlag) {
        if (StringUtils.isNotEmpty(unusualFlag)) {
            if ("local".equals(unusualFlag)) {
                medicalHomePage1.setIsLocalMedical("1000");
            } else if ("remote".equals(unusualFlag)) {
                medicalHomePage1.setIsLocalMedical("2000");
            } else {
//                medicalHomePage1.setIsLocalMedical("3000");
            }
        } else {
//            medicalHomePage1.setIsLocalMedical("3000");
            medicalHomePage1.setIsLocalMedical("3000");
        }
    }

    private String dealIsLocalMedical(String unusualFlag) {
        if (StringUtils.isNotEmpty(unusualFlag)) {
            if ("local".equals(unusualFlag)) {
                return "1000";
            } else if ("remote".equals(unusualFlag)) {
                return "2000";
            } else {
//                medicalHomePage1.setIsLocalMedical("3000");
            }
        } else {
//            medicalHomePage1.setIsLocalMedical("3000");
            return "";
        }
        return "";
    }

    @Override
    @Transactional
    public Map<String, String> insertSettleMedical(InvokeBasicInformation invokeBasicInformation) {
        //删除基础数据
        this.deleteSettleMedical(invokeBasicInformation);
        MedicalHomePage medicalHomePage = invokeBasicInformation.getMedicalHomePage();
        if (medicalHomePage != null) {
            medicalHomePage.setMedicalHomePageId(null);
            medicalHomePageMapper.insertMedicalHomePage(medicalHomePage);
            queryMedicalService.addQueryMedical(medicalHomePage);
        } else {
            throw new RuntimeException("主单信息不可为空");
        }
        PatientInfo patientInfo = invokeBasicInformation.getPatientInfo();
        if (patientInfo != null) {
            patientInfo.setPatientInfoId(null);
            patientInfo.setStatusCd(1000);
            patientInfoService.insertPatientInfo(patientInfo);
        }
        //记录报文数量
        Map<String, String> resultMap = new HashMap<>();
        resultMap.put("medicalHomepageId", String.valueOf(medicalHomePage.getMedicalHomePageId()));
        resultMap.put("admissionNo", medicalHomePage.getAdmissionNo());
        resultMap.put("patientInfoId", String.valueOf(patientInfo.getPatientInfoId()));
        resultMap.put("medicalRecordId", medicalHomePage.getMedicalRecordId());
        interLogService.dealSettleInterLog(medicalHomePage.getAdmissionNo(), resultMap.toString(), 1100);
        return resultMap;
    }

    //删除基础数据并同步日志记录
    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = RuntimeException.class)
    public void deleteSettleMedical(InvokeBasicInformation invokeBasicInformation) {
        String admissionNo = invokeBasicInformation.getMedicalHomePage().getAdmissionNo();
        medicalHomePageMapper.deleteMedicalHomePageByAdmission(admissionNo);
        String patientId = invokeBasicInformation.getPatientInfo().getPatientId();
        if (StringUtils.isNotEmpty(patientId)) {
            patientInfoService.deletePatientInfoByPatientId(patientId);
        } else {
            throw new RuntimeException("patient_id为空");
        }
    }

    @Override
    @Transactional
    public void insertSettleDiagOperFee(InvokeDiagOperFeeInformation invokeDiagOperFeeInformation) {
        //删除原有诊断/手术、费用信息
        this.deleteSettleDiagOperFee(invokeDiagOperFeeInformation);
        List<HomepageDiagnosisExtend> homepageDiagnosis = invokeDiagOperFeeInformation.getHomepageDiagnosis();
        if (!ListUtil.isListEmpty(homepageDiagnosis)) {
            for (HomepageDiagnosisExtend homepageDiagnosisExtend : homepageDiagnosis) {
                homepageDiagnosisExtend.setHomepageDiagnosisExtendId(null);
                HomepageDiagnosises homepageDiagnosises = new HomepageDiagnosises();
                BeanUtils.copyProperties(homepageDiagnosisExtend, homepageDiagnosises);
                homepageDiagnosisesService.insertHomepageDiagnosises(homepageDiagnosises);
            }
        }
        List<ListOperation> listOperations = invokeDiagOperFeeInformation.getListOperation();
        if (!ListUtil.isListEmpty(listOperations)) {
            for (ListOperation listOperation : listOperations) {
                listOperation.setListOperationId(null);
                listOperationService.insertListOperation(listOperation);
                List<ListOperationDetail> operationDetails = listOperation.getOperationDetails();
                if (!ListUtil.isListEmpty(operationDetails)) {
                    ListOperationDetail listOperationDetail = operationDetails.get(0);
                    listOperationDetail.setListOperationId(listOperation.getListOperationId());
                    listOperationDetail.setListOperationDetailId(null);
                    listOperationDetailService.insertListOperationDetail(listOperationDetail);
                }
            }
        }
        List<com.org.dsmms.busi.settl.vo.invoke.ListFeeVo> listFeeVos = invokeDiagOperFeeInformation.getListFee();
        if (!ListUtil.isListEmpty(listFeeVos)) {
            for (com.org.dsmms.busi.settl.vo.invoke.ListFeeVo listFeeVo : listFeeVos) {
                ListFees listFees = new ListFees();
                BeanUtils.copyProperties(listFeeVo, listFees);
                listFees.setListFeeId(null);
                listFeesService.insertListFees(listFees);
//                ListFee listFee = new ListFee();
//                BeanUtils.copyProperties(listFeeVo, listFee);
//                listFee.setListFeeId(null);
//                listFeeService.insertListFee(listFee);
//                ListFeeExt listFeeExt = new ListFeeExt();
//                listFee.setListFeeId(listFeeExt.getListFeeId());
//                BeanUtils.copyProperties(listFeeVo, listFeeExt);
//                listFeeExtService.insertListFeeExt(listFeeExt);
            }
        }
        interLogService.dealSettleInterLog(invokeDiagOperFeeInformation.getAdmissionNo(), "病例诊断手术费用数据转化成功", 2100);
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = RuntimeException.class)
    public void deleteSettleDiagOperFee(InvokeDiagOperFeeInformation invokeDiagOperFeeInformation) {
        String admissionNo = invokeDiagOperFeeInformation.getAdmissionNo();
        homepageDiagnosisExtendService.deleteHomepageDiagnosisExtendByAdmission(admissionNo);
        homepageDiagnosisesService.deleteHomepageDiagnosisByAdmissionNo(admissionNo);
        listOperationService.deleteListOperationByAdmissionNo(admissionNo);
        listOperationDetailService.deleteListOperationDetailByAdmissionNo(admissionNo);
        listFeesService.deleteListFeesByAdmissionNo(admissionNo);
        listFeeService.deleteListFeeByAdmission(admissionNo);
        listFeeExtService.deleteListFeeExtByAdmission(admissionNo);
    }

    @Override
    @Transactional
    public void insertSettleOther(InvokeOtherInformation invokeOtherInformation) {
        this.deleteSettleOther(invokeOtherInformation);
        Long medicalHomepageId = invokeOtherInformation.getMedicalHomepageId();
        //新生儿信息
        MdedrecordsBabyInfo mdedrecordsBabyInfo = invokeOtherInformation.getMdedrecordsBabyInfo();
        if (mdedrecordsBabyInfo != null) {
            mdedrecordsBabyInfo.setMdedrecordsBabyInfoId(null);
            mdedrecordsBabyInfo.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsBabyInfoService.insertMdedrecordsBabyInfo(mdedrecordsBabyInfo);
        }
        //ICU重症信息
        List<MdedrecordsIcu> mdedrecordsIcus = invokeOtherInformation.getMdedrecordsIcu();
        if (!ListUtil.isListEmpty(mdedrecordsIcus)) {
            for (MdedrecordsIcu mdedrecordsIcu : mdedrecordsIcus) {
                mdedrecordsIcu.setMdedrecordsIcuId(null);
                mdedrecordsIcu.setMedicalHomePageId(medicalHomepageId);
                mdedrecordsIcuService.insertMdedrecordsIcu(mdedrecordsIcu);
            }
        }
        //血液信息
        MdedrecordsBoold mdedrecordsBoold = invokeOtherInformation.getMdedrecordsBoold();
        if (mdedrecordsBoold != null) {
            mdedrecordsBoold.setMdedrecordsBooldId(null);
            mdedrecordsBoold.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsBooldService.insertMdedrecordsBoold(mdedrecordsBoold);
        }
        //病案首页颅脑损伤患者昏迷时间对象
        MdedrecordsBrainInjury mdedrecordsBrainInjury = invokeOtherInformation.getMdedrecordsBrainInjury();
        if (mdedrecordsBrainInjury != null) {
            mdedrecordsBrainInjury.setMdedrecordsBrainInjuryId(null);
            mdedrecordsBrainInjury.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsBrainInjuryService.insertMdedrecordsBrainInjury(mdedrecordsBrainInjury);
        }
        //离院信息
        MdedrecordsDischarge mdedrecordsDischarge = invokeOtherInformation.getMdedrecordsDischarge();
        if (mdedrecordsDischarge != null) {
            mdedrecordsDischarge.setMdedrecordsDischargeId(null);
            mdedrecordsDischarge.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsDischargeService.insertMdedrecordsDischarge(mdedrecordsDischarge);
        }
        //病案首页护理天数信息对象
        MdedrecordsNursingDay mdedrecordsNursingDay = invokeOtherInformation.getMdedrecordsNursingDay();
        if (mdedrecordsNursingDay != null) {
            mdedrecordsNursingDay.setMdedrecordsNursingDayId(null);
            mdedrecordsNursingDay.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsNursingDayService.insertMdedrecordsNursingDay(mdedrecordsNursingDay);
        }
        //病案首页呼吸机使用时间对象
        MdedrecordsVent mdedrecordsVent = invokeOtherInformation.getMdedrecordsVent();
        if (mdedrecordsVent != null) {
            mdedrecordsVent.setMdedrecordsVentId(null);
            mdedrecordsVent.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsVentService.insertMdedrecordsVent(mdedrecordsVent);
        }
        //病案首页住院相关信息对象
        MedrecordInhospInfo medrecordInhospInfo = invokeOtherInformation.getMedrecordInhospInfo();
        if (medrecordInhospInfo != null) {
            medrecordInhospInfo.setMedrecordInhospInfoId(null);
            medrecordInhospInfo.setMedicalHomePageId(medicalHomepageId);
            medrecordInhospInfoService.insertMedrecordInhospInfo(medrecordInhospInfo);
        }
        //病案首页医生信息对象
        List<MedrecordDoctorInfo> medrecordDoctorInfos = invokeOtherInformation.getMedrecordDoctorInfo();
        if (!ListUtil.isListEmpty(medrecordDoctorInfos)) {
            for (MedrecordDoctorInfo medrecordDoctorInfo : medrecordDoctorInfos) {
                medrecordDoctorInfo.setMedrecordDoctorInfoId(null);
                medrecordDoctorInfo.setMedicalHomePageId(medicalHomepageId);
                medrecordDoctorInfoService.insertMedrecordDoctorInfo(medrecordDoctorInfo);
            }
        }
        //病案首页质控信息对象
        MedrecordQuality medrecordQuality = invokeOtherInformation.getMedrecordQuality();
        if (medrecordQuality != null) {
            medrecordQuality.setMedrecordQualityId(null);
            medrecordQuality.setMedicalHomePageId(medicalHomepageId);
            medrecordQualityService.insertMedrecordQuality(medrecordQuality);
        }
        interLogService.dealSettleInterLog(invokeOtherInformation.getAdmissionNo(), "病例其他数据转化成功", 3100);
    }

    @Override
    public EntrySettlementDisVo selectEntrySettlementDis(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateName, String dateType, String settleType, String
                                                                 firstLevelCode, String secondLevelCode, String thirdLevelCode, String rangeType) {
        if (StringUtils.isEmpty(date)) {
            List<String> defaultDate = com.org.dsmms.busi.utils.DateUtils.getDefaultDate();
            date = defaultDate.get(0);
            dateType = defaultDate.get(1);
        }
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        EntrySettlementDisVo entrySettlementDisNowVo = this.getEntrySettlementDisVoByDate(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateName, dateType, settleType, firstLevelCode, secondLevelCode, thirdLevelCode, rangeType);
        //上一周期时间
        String lastMonthStr = com.org.dsmms.busi.utils.DateUtils.getLastDateStr(date, dateType, dateType);
        EntrySettlementDisVo entrySettlementDisLastDateVo = this.getEntrySettlementDisVoByDate(deptCode, doctorGroupCode, doctorCode, unusualFlag, lastMonthStr, dateName, dateType, settleType, firstLevelCode, secondLevelCode, thirdLevelCode, rangeType);

        //上一年时间
        String lastYearStr = com.org.dsmms.busi.utils.DateUtils.getLastDateStr(date, dateType, "year");
        EntrySettlementDisVo entrySettlementDisLaseYearVo = this.getEntrySettlementDisVoByDate(deptCode, doctorGroupCode, doctorCode, unusualFlag, lastYearStr, dateName, dateType, settleType, firstLevelCode, secondLevelCode, thirdLevelCode, rangeType);

        //处理占比、同比
        entrySettlementDisNowVo = this.dealEntrySettlementDisMoMYOY(entrySettlementDisNowVo, entrySettlementDisLastDateVo, entrySettlementDisLaseYearVo, rangeType);

        return entrySettlementDisNowVo;
    }

    /*封装调用获取对应数据*/
    private EntrySettlementDisVo getEntrySettlementDisVoByDate(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateName, String dateType, String settleType, String
                                                                       firstLevelCode, String secondLevelCode, String thirdLevelCode, String rangeType) {
        EntrySettlementDisVo entrySettlementDisVo = new EntrySettlementDisVo();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        unusualFlag = this.dealIsLocalMedical(unusualFlag);
        List<EntrySettlementDisPo> entrySettlementDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDip(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            if (StringUtils.isNotEmpty(firstLevelCode)) {
                firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            }
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDrg(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        //住院总费用
        BigDecimal totalAmount = new BigDecimal(0);
        //模拟收入变化总费用
        BigDecimal totalAmountSimChange = new BigDecimal(0);
        //模拟统筹基金收入总费用（万元)
        BigDecimal totalAmountSim = new BigDecimal(0);
        //按项目支付部分总费用（万元)
        BigDecimal totalAmountActual = new BigDecimal(0);
        //平均住院日（院内）
        BigDecimal hospAvDay = new BigDecimal(0);
        //例均住院费用（院内）
        BigDecimal hosExpensesAv = new BigDecimal(0);
        //模拟亏损部分病例总数
        Integer lossMedicalNumber = 0;
        //入组总数
        Integer intoGroupNumber = 0;
        //模拟亏损部分总费用（万元）
        BigDecimal lossMedicalAmount = new BigDecimal(0);
        for (EntrySettlementDisPo entrySettle : entrySettlementDisPos) {
            //计算入组数
            if (entrySettle.getGroupDiseCode() != null) {
                intoGroupNumber++;
            }
            BigDecimal totalAmountDb = entrySettle.getTotalAmount();
            if (totalAmountDb != null) {
                totalAmount = totalAmount.add(entrySettle.getTotalAmount());
            }
            BigDecimal poolOfIncomeChange = entrySettle.getPoolOfIncomeChange();
            if (poolOfIncomeChange != null) {
                totalAmountSimChange = totalAmountSimChange.add(entrySettle.getPoolOfIncomeChange());
            }
            if (entrySettle.getHospitalTime() != null) {
                hospAvDay = hospAvDay.add(entrySettle.getHospitalTime());
            }
            if (rangeType.equals("SOME")) {
                continue;
            }
            if (entrySettle.getGroupPoolOfIncome() != null) {
                totalAmountSim = totalAmountSim.add(entrySettle.getGroupPoolOfIncome());
            }
            if (BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY.equals(entrySettle.getDiagType()) && totalAmountDb != null) {
                totalAmountActual = totalAmountActual.add(totalAmountDb);
            }

            if (poolOfIncomeChange != null && poolOfIncomeChange.compareTo(new BigDecimal(0)) < 0) {
                lossMedicalNumber++;
                lossMedicalAmount = lossMedicalAmount.add(poolOfIncomeChange);
            }
        }
        //处理平均住院日
        if (entrySettlementDisPos.size() > 0 && intoGroupNumber != 0) {
            Integer medicalHomeNumber = entrySettlementDisPos.size();
            hospAvDay = hospAvDay.divide(new BigDecimal(intoGroupNumber), BigDecimal.ROUND_HALF_UP, 4);
            //处理例均住院费用
            hosExpensesAv = totalAmount.divide(new BigDecimal(intoGroupNumber), BigDecimal.ROUND_HALF_UP, 4);
        }
        entrySettlementDisVo.setTotalAmount(totalAmount);
        entrySettlementDisVo.setPoolOfIncomeChange(totalAmountSimChange);
        entrySettlementDisVo.setDipPlanAsWholeAmount(totalAmountSim);
        entrySettlementDisVo.setHosExpensesAv(hosExpensesAv);
        entrySettlementDisVo.setHospDayAv(hospAvDay);
        entrySettlementDisVo.setLossMedicalAmount(lossMedicalAmount);
        entrySettlementDisVo.setLossMedicalNumber(lossMedicalNumber);
        entrySettlementDisVo.setGroupActualAmount(totalAmountActual);

        return entrySettlementDisVo;
    }

    /*处理入组结算分析同比,环比*/
    private EntrySettlementDisVo dealEntrySettlementDisMoMYOY(EntrySettlementDisVo
                                                                      entrySettlementDisNowVo, EntrySettlementDisVo entrySettlementDisLastDateVo, EntrySettlementDisVo
                                                                      entrySettlementDisLaseYearVo, String rangeType) {
        //住院总费用
        BigDecimal totalAmount = entrySettlementDisLastDateVo.getTotalAmount();
        if (totalAmount != null && totalAmount.compareTo(new BigDecimal(0)) != 0) {
            entrySettlementDisNowVo.setTotalAmountMoMPercentage(entrySettlementDisNowVo.getTotalAmount().divide(totalAmount, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
        }
        BigDecimal totalAmountYear = entrySettlementDisLaseYearVo.getTotalAmount();
        if (totalAmountYear != null && totalAmountYear.compareTo(new BigDecimal(0)) != 0) {
            entrySettlementDisNowVo.setTotalAmountYoYPercentage(entrySettlementDisNowVo.getTotalAmount().divide(totalAmountYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
        }
        entrySettlementDisNowVo.setTotalAmount(entrySettlementDisNowVo.getTotalAmount().divide(new BigDecimal(10000), BigDecimal.ROUND_HALF_UP, 4));
        //模拟收入变化总费用（万元）
        BigDecimal poolOfIncomeChange = entrySettlementDisLastDateVo.getPoolOfIncomeChange();
        if (poolOfIncomeChange != null && poolOfIncomeChange.compareTo(new BigDecimal(0)) != 0) {
            entrySettlementDisNowVo.setPoolOfIncomeChangeMoMPercentage(entrySettlementDisNowVo.getPoolOfIncomeChange().divide(poolOfIncomeChange, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
        }
        BigDecimal poolOfIncomeChangeYear = entrySettlementDisLaseYearVo.getPoolOfIncomeChange();
        if (poolOfIncomeChangeYear != null && poolOfIncomeChangeYear.compareTo(new BigDecimal(0)) != 0) {
            entrySettlementDisNowVo.setPoolOfIncomeChangeYoYPercentage(entrySettlementDisNowVo.getPoolOfIncomeChange().divide(poolOfIncomeChangeYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
        }
        entrySettlementDisNowVo.setPoolOfIncomeChange(entrySettlementDisNowVo.getPoolOfIncomeChange().divide(new BigDecimal(10000), BigDecimal.ROUND_HALF_UP, 4));

        //平均住院日（院内）
        BigDecimal hospDayAv = entrySettlementDisLastDateVo.getHospDayAv();
        if (hospDayAv != null && hospDayAv.compareTo(new BigDecimal(0)) != 0) {
            entrySettlementDisNowVo.setHospDayAvMoMPercentage(entrySettlementDisNowVo.getHospDayAv().divide(hospDayAv, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
        }
        BigDecimal hospDayAvYear = entrySettlementDisLaseYearVo.getHospDayAv();
        if (hospDayAvYear != null && hospDayAvYear.compareTo(new BigDecimal(0)) != 0) {
            entrySettlementDisNowVo.setHospDayAvYoYPercentage(entrySettlementDisNowVo.getHospDayAv().divide(hospDayAvYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
        }
        //例均住院费用（院内）
        BigDecimal hosExpensesAv = entrySettlementDisLastDateVo.getHosExpensesAv();
        if (hosExpensesAv != null && hosExpensesAv.compareTo(new BigDecimal(0)) != 0) {
            entrySettlementDisNowVo.setHosExpensesAvMoMPercentage(entrySettlementDisNowVo.getHosExpensesAv().divide(hosExpensesAv, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
        }
        BigDecimal hosExpensesAvYear = entrySettlementDisLaseYearVo.getHosExpensesAv();
        if (hosExpensesAvYear != null && hosExpensesAvYear.compareTo(new BigDecimal(0)) != 0) {
            entrySettlementDisNowVo.setHosExpensesAvYoYPercentage(entrySettlementDisNowVo.getHosExpensesAv().divide(hosExpensesAv, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
        }
        if ("ALL".equals(rangeType)) {
            //模拟统筹基金收入总费用（万元
            BigDecimal groupPlanAsWholeAmount = entrySettlementDisLastDateVo.getDipPlanAsWholeAmount();
            if (groupPlanAsWholeAmount != null && groupPlanAsWholeAmount.compareTo(new BigDecimal(0)) != 0) {
                entrySettlementDisNowVo.setDipPlanAsWholeAmountMoMPercentage(entrySettlementDisNowVo.getDipPlanAsWholeAmount().divide(groupPlanAsWholeAmount, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
            }
            BigDecimal groupPlanAsWholeAmountYear = entrySettlementDisLaseYearVo.getDipPlanAsWholeAmount();
            if (groupPlanAsWholeAmountYear != null && groupPlanAsWholeAmountYear.compareTo(new BigDecimal(0)) != 0) {
                entrySettlementDisNowVo.setDipPlanAsWholeAmountYoYPercentage(entrySettlementDisNowVo.getDipPlanAsWholeAmount().divide(groupPlanAsWholeAmountYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
            }
            entrySettlementDisNowVo.setDipPlanAsWholeAmount(entrySettlementDisNowVo.getDipPlanAsWholeAmount().divide(new BigDecimal(10000), BigDecimal.ROUND_HALF_UP, 4));
            //按项目支付部分总费用（万元
            BigDecimal actualAmount = entrySettlementDisLastDateVo.getGroupActualAmount();
            if (actualAmount != null && actualAmount.compareTo(new BigDecimal(0)) != 0) {
                entrySettlementDisNowVo.setGroupActualMoMPercentage(entrySettlementDisNowVo.getGroupActualAmount().divide(actualAmount, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
            }
            BigDecimal actualAmountYear = entrySettlementDisLaseYearVo.getGroupActualAmount();
            if (actualAmountYear != null && actualAmountYear.compareTo(new BigDecimal(0)) != 0) {
                entrySettlementDisNowVo.setGroupActualYoYPercentage(entrySettlementDisNowVo.getGroupActualAmount().divide(actualAmountYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
            }
            entrySettlementDisNowVo.setGroupActualAmount(entrySettlementDisNowVo.getGroupActualAmount().divide(new BigDecimal(10000), BigDecimal.ROUND_HALF_UP, 4));
            //模拟亏损部分病例总数
            Integer lossMedicalNumber = entrySettlementDisLastDateVo.getLossMedicalNumber();
            if (lossMedicalNumber != null && lossMedicalNumber != 0) {
                entrySettlementDisLastDateVo.setLossMedicalNumMoMPercentage(NumberUtils.getFormatDouble(entrySettlementDisNowVo.getLossMedicalNumber() / (double) lossMedicalNumber));
            }
            Integer lossMedicalNumberYear = entrySettlementDisLaseYearVo.getLossMedicalNumber();
            if (lossMedicalNumberYear != null && lossMedicalNumberYear != 0) {
                entrySettlementDisNowVo.setLossMedicalNumYoYPercentage(NumberUtils.getFormatDouble(entrySettlementDisNowVo.getLossMedicalNumber() / (double) lossMedicalNumberYear));
            }
            // 模拟亏损部分总费用（万元）
            BigDecimal lossMedicalAmount = entrySettlementDisLastDateVo.getLossMedicalAmount();
            if (lossMedicalAmount != null && lossMedicalAmount.compareTo(new BigDecimal(0)) != 0) {
                entrySettlementDisNowVo.setLossMedicalAmMoMPercentage(entrySettlementDisNowVo.getLossMedicalAmount().divide(lossMedicalAmount, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
            }
            BigDecimal lossMedicalAmountYear = entrySettlementDisLaseYearVo.getLossMedicalAmount();
            if (lossMedicalAmountYear != null && lossMedicalAmountYear.compareTo(new BigDecimal(0)) != 0) {
                entrySettlementDisNowVo.setLossMedicalAmYoYPercentage(entrySettlementDisNowVo.getLossMedicalAmount().divide(lossMedicalAmountYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
            }
            entrySettlementDisNowVo.setLossMedicalAmount(entrySettlementDisNowVo.getLossMedicalAmount().divide(new BigDecimal(10000), BigDecimal.ROUND_HALF_UP, 4));

        }

        return entrySettlementDisNowVo;
    }

    @Override
    public GroupEntryDisVo selectGroupEntryDis(String deptCode, String doctorGroupCode, String doctorCode, String
            unusualFlag, String date, String dateName, String dateType, String settleType, String firstLevelCode, String
                                                       secondLevelCode, String thirdLevelCode, String rangeType) {
        //处理默认时间
        if (StringUtils.isEmpty(date)) {
            List<String> defaultDate = com.org.dsmms.busi.utils.DateUtils.getDefaultDate();
            date = defaultDate.get(0);
            dateType = defaultDate.get(1);
        }
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        //获取本期数据
        unusualFlag = this.dealIsLocalMedical(unusualFlag);
        GroupEntryDisVo groupEntryDisNowVo = this.getGroupEntryDisVoByDate(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateName, dateType, settleType, firstLevelCode, secondLevelCode, thirdLevelCode, rangeType);
        //获取上期数据
        String lastDateStr = com.org.dsmms.busi.utils.DateUtils.getLastDateStr(date, dateType, dateType);
        GroupEntryDisVo groupEntryDisLastDateVo = this.getGroupEntryDisVoByDate(deptCode, doctorGroupCode, doctorCode, unusualFlag, lastDateStr, dateName, dateType, settleType, firstLevelCode, secondLevelCode, thirdLevelCode, rangeType);
        //获取去年同期数据
        String lastYearStr = com.org.dsmms.busi.utils.DateUtils.getLastDateStr(date, dateType, "year");
        GroupEntryDisVo groupEntryDisLastYearVo = this.getGroupEntryDisVoByDate(deptCode, doctorGroupCode, doctorCode, unusualFlag, lastYearStr, dateName, dateType, settleType, firstLevelCode, secondLevelCode, thirdLevelCode, rangeType);
        this.dealGroupEntryDisVoMoMYoY(groupEntryDisNowVo, groupEntryDisLastDateVo, groupEntryDisLastYearVo, rangeType);
        return groupEntryDisNowVo;
    }

    @Override
    public Map<String, BigDecimal> selectIncomeChangeSimulation(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String
                                                                        firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        Map<String, BigDecimal> map = new HashMap<>();
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        unusualFlag = this.dealIsLocalMedical(unusualFlag);
        List<EntrySettlementDisPo> entrySettlementDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDip(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            if (StringUtils.isNotEmpty(firstLevelCode)) {
                firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            }
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDrg(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        String nextDateType = com.org.dsmms.busi.utils.DateUtils.getNextDateType(dateType);
        for (EntrySettlementDisPo entrySettle : entrySettlementDisPos) {
            Date dischargeDate = entrySettle.getDischargeDate();
            BigDecimal poolOfIncomeChange = entrySettle.getPoolOfIncomeChange();
            if (poolOfIncomeChange != null) {
                if (dischargeDate != null) {
                    String dateStr = com.org.dsmms.busi.utils.DateUtils.getDateVo(nextDateType, entrySettle.getDischargeDate());
                    BigDecimal sum = map.get(dateStr);
                    if (sum == null) {
                        map.put(dateStr, poolOfIncomeChange);
                    } else {
                        map.put(dateStr, sum.add(poolOfIncomeChange));
                    }
                } else {
                    if (map.get("未知时间") == null) {
                        map.put("未知时间", poolOfIncomeChange);
                    } else {
                        map.put("未知时间", map.get("未知时间").add(poolOfIncomeChange));
                    }
                }
            }
        }
        return map;
    }

    @Override
    public Map<String, BigDecimal> selectAverageInepticCost(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String
                                                                    firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        unusualFlag = this.dealIsLocalMedical(unusualFlag);
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        Map<String, BigDecimal> map = new HashMap<>();
        Map<String, BigDecimal> resultMap = new HashMap<>();
        Map<String, Integer> mapNum = new HashMap<>();
        List<EntrySettlementDisPo> entrySettlementDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDip(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            if (StringUtils.isNotEmpty(firstLevelCode)) {
                firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            }
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDrg(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        String nextDateType = com.org.dsmms.busi.utils.DateUtils.getNextDateType(dateType);
        for (EntrySettlementDisPo entrySettle : entrySettlementDisPos) {
            Date dischargeDate = entrySettle.getDischargeDate();
            BigDecimal totalAmount = entrySettle.getTotalAmount();
            if (totalAmount != null) {
                if (dischargeDate != null) {
                    String dateStr = com.org.dsmms.busi.utils.DateUtils.getDateVo(nextDateType, entrySettle.getDischargeDate());
                    BigDecimal sum = map.get(dateStr);
                    if (sum == null) {
                        map.put(dateStr, totalAmount);
                        if (entrySettle.getGroupDiseCode() != null) {
                            mapNum.put(dateStr, 1);
                        } else {
                            mapNum.put(dateStr, 0);
                        }
                    } else {
                        map.put(dateStr, sum.add(totalAmount));
                        if (entrySettle.getGroupDiseCode() != null) {
                            mapNum.put(dateStr, mapNum.get(dateStr) + 1);
                        }
                    }
                } else {
                    if (map.get("未知时间") == null) {
                        map.put("未知时间", totalAmount);
                        if (entrySettle.getGroupDiseCode() != null) {
                            mapNum.put("未知时间", 1);
                        } else {
                            mapNum.put("未知时间", 0);
                        }
                    } else {
                        map.put("未知时间", map.get("未知时间").add(totalAmount));
                        if (entrySettle.getGroupDiseCode() != null) {
                            mapNum.put("未知时间", mapNum.get("未知时间") + 1);
                        }
                    }
                }
            }
        }
        //计算例均

        for (Map.Entry<String, BigDecimal> entry : map.entrySet()) {
            String key = entry.getKey();
            BigDecimal value = entry.getValue();
            Integer num = mapNum.get(key);
            resultMap.put(key, value.divide(new BigDecimal(num), BigDecimal.ROUND_HALF_UP, 4));
        }
        return resultMap;
    }

    @Override
    public Map<String, BigDecimal> selectAverageInPatientDays(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String
                                                                      firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        Map<String, BigDecimal> map = new HashMap<>();
        Map<String, BigDecimal> resultMap = new HashMap<>();
        Map<String, Integer> mapNum = new HashMap<>();
        unusualFlag = this.dealIsLocalMedical(unusualFlag);
        List<EntrySettlementDisPo> entrySettlementDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDip(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            if (StringUtils.isNotEmpty(firstLevelCode)) {
                firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            }
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDrg(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        String nextDateType = com.org.dsmms.busi.utils.DateUtils.getNextDateType(dateType);
        for (EntrySettlementDisPo entrySettle : entrySettlementDisPos) {
            Date dischargeDate = entrySettle.getDischargeDate();
            BigDecimal hospDayAv = entrySettle.getHospitalTime();
            if (hospDayAv != null) {
                if (dischargeDate != null) {
                    String dateStr = com.org.dsmms.busi.utils.DateUtils.getDateVo(nextDateType, entrySettle.getDischargeDate());
                    BigDecimal sum = map.get(dateStr);
                    if (sum == null) {
                        map.put(dateStr, hospDayAv);
                        if (entrySettle.getGroupDiseCode() != null) {
                            mapNum.put(dateStr, 1);
                        } else {
                            mapNum.put(dateStr, 0);
                        }
                    } else {
                        map.put(dateStr, sum.add(hospDayAv));
                        if (entrySettle.getGroupDiseCode() != null) {
                            mapNum.put(dateStr, mapNum.get(dateStr) + 1);
                        }
                    }
                } else {
                    if (map.get("未知时间") == null) {
                        map.put("未知时间", hospDayAv);
                        if (entrySettle.getGroupDiseCode() != null) {
                            mapNum.put("未知时间", 1);
                        } else {
                            mapNum.put("未知时间", 0);
                        }
                    } else {
                        map.put("未知时间", map.get("未知时间").add(hospDayAv));
                        if (entrySettle.getGroupDiseCode() != null) {
                            mapNum.put("未知时间", mapNum.get("未知时间") + 1);
                        }
                    }
                }
            }
        }
        //计算例均
        for (Map.Entry<String, BigDecimal> entry : map.entrySet()) {
            String key = entry.getKey();
            BigDecimal value = entry.getValue();
            Integer num = mapNum.get(key);
            resultMap.put(key, value.divide(new BigDecimal(num), BigDecimal.ROUND_HALF_UP, 4));
        }
        return resultMap;
    }

    @Override
    public CaseRateGraphDisVo selectCaseRateGraphDis(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String
                                                             firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        CaseRateGraphDisVo caseRateGraphDisVo = new CaseRateGraphDisVo();
        unusualFlag = this.dealIsLocalMedical(unusualFlag);
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        Map<String, BigDecimal> map = new HashMap<>();
        List<EntrySettlementDisPo> entrySettlementDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDip(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            if (StringUtils.isNotEmpty(firstLevelCode)) {
                firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            }
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDrg(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        Integer highCase = 0;
        Integer normalCase = 0;
        Integer lowCase = 0;
        for (EntrySettlementDisPo entrySettle : entrySettlementDisPos) {
            String diagType = entrySettle.getDiagType();
            if (StringUtils.isNotEmpty(diagType)) {
                if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                    highCase++;
                } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                    normalCase++;
                } else if (BusiConstants.SETTLE_TYPE_CODE_L.equals(diagType)) {
                    lowCase++;
                }
            }
        }
        int medicalNumber = entrySettlementDisPos.size();
        if (medicalNumber > 0) {
            caseRateGraphDisVo.setHighCaseNumber(highCase);
            caseRateGraphDisVo.setHighCaseProportion(NumberUtils.getFormatDouble(Double.valueOf(highCase) / medicalNumber));
            caseRateGraphDisVo.setNormalCaseNumber(normalCase);
            caseRateGraphDisVo.setNormalCaseProportion(NumberUtils.getFormatDouble(Double.valueOf(normalCase) / medicalNumber));
            caseRateGraphDisVo.setLowCaseNumber(lowCase);
            caseRateGraphDisVo.setLowCaseProportion(NumberUtils.getFormatDouble(Double.valueOf(lowCase) / medicalNumber));
        }
        return caseRateGraphDisVo;
    }

    @Override
    public Map<String, CaseRateGraphDisVo> selectCaseRateGraphTrend(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String
                                                                            firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        CaseRateGraphDisVo caseRateGraphDisVo = new CaseRateGraphDisVo();
        unusualFlag = this.dealIsLocalMedical(unusualFlag);
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        Map<String, CaseRateGraphDisVo> resultMap = new HashMap<>();
        List<EntrySettlementDisPo> entrySettlementDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDip(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            if (StringUtils.isNotEmpty(firstLevelCode)) {
                firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            }
            entrySettlementDisPos = medicalHomePageMapper.selectEntrySettlementDisByDrg(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        String nextDateType = com.org.dsmms.busi.utils.DateUtils.getNextDateType(dateType);
        for (EntrySettlementDisPo entrySettle : entrySettlementDisPos) {
            Date dischargeDate = entrySettle.getDischargeDate();
            String diagType = entrySettle.getDiagType();
            if (StringUtils.isNotEmpty(diagType)) {
                if (dischargeDate != null) {
                    String dateStr = com.org.dsmms.busi.utils.DateUtils.getDateVo(nextDateType, entrySettle.getDischargeDate());
                    if (resultMap.get(dateStr) != null) {
                        CaseRateGraphDisVo caseRateGraphDisVoNew = resultMap.get(dateStr);
                        if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                            caseRateGraphDisVoNew.setHighCaseNumber(caseRateGraphDisVoNew.getHighCaseNumber() + 1);
                        } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                            caseRateGraphDisVoNew.setNormalCaseNumber(caseRateGraphDisVoNew.getNormalCaseNumber() + 1);
                        } else if (BusiConstants.SETTLE_TYPE_CODE_L.equals(diagType)) {
                            caseRateGraphDisVo.setLowCaseNumber(caseRateGraphDisVoNew.getLowCaseNumber() + 1);
                        }
                    } else {
                        CaseRateGraphDisVo caseRateGraphDisVoNew = new CaseRateGraphDisVo();
                        caseRateGraphDisVoNew.setLowCaseNumber(0);
                        caseRateGraphDisVoNew.setHighCaseNumber(0);
                        caseRateGraphDisVoNew.setNormalCaseNumber(0);
                        if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                            caseRateGraphDisVoNew.setHighCaseNumber(1);
                        } else if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                            caseRateGraphDisVoNew.setNormalCaseNumber(1);
                        } else if (BusiConstants.SETTLE_TYPE_CODE_L.equals(diagType)) {
                            caseRateGraphDisVoNew.setLowCaseNumber(1);
                        }
                        resultMap.put(dateStr, caseRateGraphDisVoNew);
                    }

                }
            }
        }
        return resultMap;
    }

    @Override
    public Map<String, MedicalCostVo> selectMedicalCostPercentage(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String
                                                                          firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        Map<String, MedicalCostVo> map = new HashMap<>();
        MedicalCostVo medicalCostVo = new MedicalCostVo();
        medicalCostVo.setDateStr("2023");
        medicalCostVo.setMedicalCostProportion(11.22);
        medicalCostVo.setMedicalCostProportion(11.22);
        map.put("2023", medicalCostVo);
        return map;
    }

    @Override
    public HosCostCompositionDisVo selectHosCostCompositionDis(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String
                                                                       firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        HosCostCompositionDisVo hosCostCompositionDisVo = new HosCostCompositionDisVo();
        hosCostCompositionDisVo.setConsumablesCost(new BigDecimal(10000));
        hosCostCompositionDisVo.setDrugCost(new BigDecimal(10000));
        hosCostCompositionDisVo.setDiagnosisCost(new BigDecimal(10000));
        hosCostCompositionDisVo.setConsumablesCostProportion(10.00);
        hosCostCompositionDisVo.setDiagnosisCostProportion(10.00);
        hosCostCompositionDisVo.setDrugCostProportion(10.00);
        return hosCostCompositionDisVo;
    }

    @Override
    public Map<String, HosCostCompositionDisVo> selectHosCostCompositionTrend(String deptCode, String
            doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String
                                                                                      settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode) {
        Map<String, HosCostCompositionDisVo> resultMap = new HashMap<>();
        HosCostCompositionDisVo hosCostCompositionDisVo = new HosCostCompositionDisVo();
        hosCostCompositionDisVo.setConsumablesCost(new BigDecimal(10000));
        hosCostCompositionDisVo.setDrugCost(new BigDecimal(10000));
        hosCostCompositionDisVo.setDiagnosisCost(new BigDecimal(10000));
        resultMap.put("2023", hosCostCompositionDisVo);
        return resultMap;
    }

    @Override
    public List<PerformanceDisVo> selectPerformanceDis(String deptCode, String doctorCode, String
            settleType, String date, String dateType, String dateName) {
        List<PerformanceDisVo> performanceDisVos = new ArrayList<>();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        Integer medicalHomeNum = 0;
        List<PerformanceDisPo> performanceDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            performanceDisPos = medicalHomePageMapper.selectPerformanceDisDip(deptCode, doctorCode, dateByRange.get(0), dateByRange.get(1));
            //获取DIP总数
            medicalHomeNum = medicalHomePageMapper.selectHomePageDipCount(dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            performanceDisPos = medicalHomePageMapper.selectPerformanceDisDrg(deptCode, doctorCode, dateByRange.get(0), dateByRange.get(1));
            //获取DRG总数
            medicalHomeNum = medicalHomePageMapper.selectHomePageDrgCount(dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        BigDecimal totalAmountAll = new BigDecimal(0);
        BigDecimal hosDayAvAll = new BigDecimal(0);
        BigDecimal payLevelAll = new BigDecimal(0);
        if (!ListUtil.isListEmpty(performanceDisPos)) {

            Map<String, BigDecimal> feeMap = new HashMap<>();
            Map<String, BigDecimal> timeMap = new HashMap<>();
            Map<String, BigDecimal> payMap = new HashMap<>();
            Map<String, Integer> inGroupNum = new HashMap<>();
            for (PerformanceDisPo perfor : performanceDisPos) {
//                if (perfor.getGroupDiseCode() != null) {
//                    medicalHomeNum++;
//                }
                String deptCodeDb = perfor.getDeptCode();
                BigDecimal hospitalTime = perfor.getHospitalTime();
                BigDecimal payLevel = perfor.getPayLevel();
                BigDecimal totalAmount = perfor.getTotalAmount();
                if (StringUtils.isNotEmpty(deptCodeDb)) {
                    if (inGroupNum.get(deptCodeDb) != null) {
                        inGroupNum.put(deptCodeDb, inGroupNum.get(deptCodeDb) + 1);
                        if (feeMap.get(deptCodeDb) != null && !ObjectUtils.isEmpty(totalAmount)) {
                            feeMap.put(deptCodeDb, feeMap.get(deptCodeDb).add(totalAmount));
                            totalAmountAll = totalAmountAll.add(totalAmount);
                        }
                        if (timeMap.get(deptCodeDb) != null && !ObjectUtils.isEmpty(hospitalTime)) {
                            timeMap.put(deptCodeDb, timeMap.get(deptCodeDb).add(hospitalTime));
                            hosDayAvAll = hosDayAvAll.add(hospitalTime);
                        }
                        if (payMap.get(deptCodeDb) != null && !ObjectUtils.isEmpty(payLevel)) {
                            payMap.put(deptCodeDb, payMap.get(deptCodeDb).add(payLevel));
                            payLevelAll = payLevelAll.add(payLevel);
                        }
                    } else {
                        PerformanceDisVo performanceDisVo = new PerformanceDisVo();
                        performanceDisVo.setDeptCode(deptCodeDb);
                        performanceDisVo.setDeptName(perfor.getDeptName());
                        performanceDisVos.add(performanceDisVo);
                        inGroupNum.put(deptCodeDb, 1);
                        if (!ObjectUtils.isEmpty(totalAmount)) {
                            feeMap.put(deptCodeDb, totalAmount);
                        }
                        if (!ObjectUtils.isEmpty(hospitalTime)) {
                            timeMap.put(deptCodeDb, hospitalTime);
                        }
                        if (!ObjectUtils.isEmpty(payLevel)) {
                            payMap.put(deptCodeDb, payLevel);
                        }
                    }

                }
            }
            //处理合计
            Boolean feeFlag = false;
            Boolean timeFlag = false;
            BigDecimal feeCostIndexAll = this.countFeeCostIndex(totalAmountAll, payLevelAll, medicalHomeNum, medicalHomeNum);
            if (feeCostIndexAll != null && feeCostIndexAll.compareTo(new BigDecimal(0)) != 0) {
                feeFlag = true;
            }
            BigDecimal timeCostIndexAll = this.countTimeCostIndex(hosDayAvAll, medicalHomeNum, medicalHomeNum);
            if (timeCostIndexAll != null && timeCostIndexAll.compareTo(new BigDecimal(0)) != 0) {
                timeFlag = true;
            }
            for (PerformanceDisVo perfor : performanceDisVos) {
                String deptCodeDb = perfor.getDeptCode();
                Integer num = inGroupNum.get(deptCodeDb);
                perfor.setInGroupNum(num);
                //计算费用比
                BigDecimal totalAmount = feeMap.get(deptCodeDb);
                BigDecimal payLevel = payMap.get(deptCodeDb);
                BigDecimal feeCostIndex = this.countFeeCostIndex(totalAmount, payLevel, medicalHomeNum, num);
                if (feeFlag && feeCostIndex != null) {
                    perfor.setFeeCostComWithAve(NumberUtils.getFormatDouble(feeCostIndex.divide(feeCostIndexAll, 4, BigDecimal.ROUND_HALF_UP).doubleValue()));
                }
                perfor.setFeeCostIndex(feeCostIndex);
                BigDecimal hosDayAv = timeMap.get(deptCodeDb);
                BigDecimal timeCostIndex = this.countTimeCostIndex(hosDayAv, num, medicalHomeNum);
                if (timeFlag && timeCostIndex != null) {
                    perfor.setTimeCostComWithAve(NumberUtils.getFormatDouble(timeCostIndex.divide(timeCostIndexAll, 4, BigDecimal.ROUND_HALF_UP).doubleValue()));
                }
                perfor.setTimeCostIndex(timeCostIndex);
            }
        }
        return performanceDisVos;
    }

    /*处理时间消耗指数*/
    private BigDecimal countTimeCostIndex(BigDecimal hosDayAv, Integer num, Integer medicalHomeNum) {
        if (hosDayAv != null && num != null) {
            if (hosDayAv.compareTo(new BigDecimal(0)) != 0) {
                BigDecimal timeCostIndex = hosDayAv.multiply(new BigDecimal(num)).divide(new BigDecimal(num)).divide(new BigDecimal(medicalHomeNum), BigDecimal.ROUND_HALF_UP, 4);
                return timeCostIndex;
            }
        }
        return null;
    }


    /*处理费用消耗指数*/
    private BigDecimal countFeeCostIndex(BigDecimal totalAmount, BigDecimal payLevel, int medicalHomeNum, Integer num) {
        if (payLevel != null && totalAmount != null) {
            if (payLevel.compareTo(new BigDecimal(0)) != 0) {
                BigDecimal feeCostIndex = totalAmount.divide(payLevel, BigDecimal.ROUND_HALF_UP).multiply(new BigDecimal(num));
                feeCostIndex = feeCostIndex.divide(new BigDecimal(medicalHomeNum), BigDecimal.ROUND_HALF_UP, 4);
                return feeCostIndex;
            }
        }
        return null;
    }

    @Override
    public List<DoctorGroupVo> selectDoctorGroups(String yyId) {
        List<DoctorGroupVo> doctorGroupVos = new ArrayList<>();
        doctorGroupVos = medicalHomePageMapper.selectDoctorGroups(yyId);
        if (doctorGroupVos.size() > 0) {
            DoctorGroupVo doctorGroupVo = doctorGroupVos.get(0);
            if (doctorGroupVo == null) {
                doctorGroupVos.remove(0);
            }
        }
        return doctorGroupVos;
    }

    @Override
    public List<ReportListVo> selectReportLists(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateName, String dateType, String settleType, String key, String sortType, String sortKey) {
        //添加默认时间
        if (StringUtils.isEmpty(date)) {
            List<String> defaultDate = com.org.dsmms.busi.utils.DateUtils.getDefaultDate();
            date = defaultDate.get(0);
            dateType = defaultDate.get(1);
        }
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        List<ReportListVo> reportListVos = new ArrayList<>();
        Map<String, List<String>> needListMap = this.dealReportSplitToList(key);
        List<String> yoyNeedList = needListMap.get("YOY");
        List<String> momNeedList = needListMap.get("MOM");
        List<String> needList = needListMap.get("MYSELF");
        String[] diagTypes = new String[]{};
        if (StringUtils.isNotEmpty(key)) {
            // diagTypes = key.split(",");
            diagTypes = new String[0];
        }
        Map<String, ReportListVo> reportListVosNow = this.getEntryReportLists(deptCode, doctorGroupCode, doctorCode, unusualFlag, date, dateName, dateType, settleType, needList, needListMap, diagTypes);
        Map<String, ReportListVo> reportListVosLastYear = new HashMap<>();
        Map<String, ReportListVo> reportListVosLastMonth = new HashMap<>();

        //上一周期时间
        if (momNeedList.size() > 0) {
            String lastMonthStr = com.org.dsmms.busi.utils.DateUtils.getLastDateStr(date, dateType, dateType);
            reportListVosLastMonth = this.getEntryReportLists(deptCode, doctorGroupCode, doctorCode, unusualFlag, lastMonthStr, dateName, dateType, settleType, momNeedList, needListMap, diagTypes);
        }
        if (yoyNeedList.size() > 0) {
            //上一年时间
            String lastYearStr = com.org.dsmms.busi.utils.DateUtils.getLastDateStr(date, dateType, "year");
            reportListVosLastYear = this.getEntryReportLists(deptCode, doctorGroupCode, doctorCode, unusualFlag, lastYearStr, dateName, dateType, settleType, yoyNeedList, needListMap, diagTypes);
        }
        //处理占比、同比
        reportListVos = this.dealReportListMoMYOYProportion(reportListVosNow, reportListVosLastMonth, reportListVosLastYear);
        this.dealReportSort(reportListVos, sortKey, sortType);
        this.dealRepostEmpty(reportListVos, needListMap);
        //如果为单独科室筛选，去除全部科室统计
        if (StringUtils.isNotEmpty(deptCode)) {
            reportListVos = reportListVos.stream().filter(reportListVo -> {
                boolean allFlag = "all".equals(reportListVo.getDeptCode());
                return !allFlag;
            }).collect(Collectors.toList());
        }
        return reportListVos;
    }

    /*处理空返回结果*/
    private void dealRepostEmpty(List<ReportListVo> reportListVos, Map<String, List<String>> needListMap) {
        List<String> strings = needListMap.get("MYSELF");
        for (Map.Entry<String, List<String>> map : needListMap.entrySet()) {
            List<String> value = map.getValue();
            this.dealRepostEmptySingle(reportListVos, value);
        }
    }

    /*处理空返回结果,单一*/
    private void dealRepostEmptySingle(List<ReportListVo> reportListVos, List<String> strings) {

    }


    /*处理展示排序*/
    private void dealReportSort(List<ReportListVo> reportListVos, String sortKey, String sortType) {
        String sortKeyName = this.getReportKeyName(sortKey);
        if (StringUtils.isNotEmpty(sortKeyName)) {
            if ("desc".equals(sortType)) {
                EntityUtils.sortByField(reportListVos, sortKeyName, false);
            } else {
                EntityUtils.sortByField(reportListVos, sortKeyName);
            }
        }
    }

    /**
     * @description:获取排序字段名称
     * @Param : sortKey
     * @Date: 2023/11/27 15:49
     * @Return: String
     */
    private String getReportKeyName(String sortKey) {
        if (sortKey.length() < 5) {
            return "";
        }
        String repostCode = sortKey.substring(0, 3);
        String repostCodeSuffix = sortKey.substring(3, 5);
        String resultStr = "";
        switch (repostCode) {
            case BusiConstants.REPORT_CODE_100:
                resultStr = "highCaseNum";
                break;
            case BusiConstants.REPORT_CODE_101:
                resultStr = "normalCaseNum";
                break;
            case BusiConstants.REPORT_CODE_102:
                resultStr = "lowCaseNum";
                break;
            case BusiConstants.REPORT_CODE_103:
                resultStr = "longCaseNum";
                break;
            case BusiConstants.REPORT_CODE_104:
                resultStr = "qyCaseNum";
                break;
            case BusiConstants.REPORT_CODE_105:
                resultStr = "_00CaseNum";
                break;
            case BusiConstants.REPORT_CODE_106:
                resultStr = "emptyNum";
                break;
            case BusiConstants.REPORT_CODE_107:
                resultStr = "innovateCaseNum";
                break;
            case BusiConstants.REPORT_CODE_108:
                resultStr = "actualCaseNum";
                break;
            case BusiConstants.REPORT_CODE_109:
                resultStr = "problemCaseNum";
                break;
            case BusiConstants.REPORT_CODE_201:
                resultStr = "levelRw";
                break;
            case BusiConstants.REPORT_CODE_202:
                resultStr = "settleRw";
                break;
            case BusiConstants.REPORT_CODE_203:
                resultStr = "payLevel";
                break;
            case BusiConstants.REPORT_CODE_204:
                resultStr = "settleLevel";
                break;
            case BusiConstants.REPORT_CODE_301:
                resultStr = "totalAmount";
                break;
            case BusiConstants.REPORT_CODE_302:
                resultStr = "hosExpensesAv";
                break;
            case BusiConstants.REPORT_CODE_303:
                resultStr = "oldPoolOfIncome";
                break;
            case BusiConstants.REPORT_CODE_304:
                resultStr = "groupPlanAsWholeAmount";
                break;
            case BusiConstants.REPORT_CODE_305:
                resultStr = "poolOfIncomeChange";
                break;
            case BusiConstants.REPORT_CODE_306:
                resultStr = "poolOfIncomeChangeAv";
                break;
            case BusiConstants.REPORT_CODE_401:
                resultStr = "hospActDayAv";
                break;
            case BusiConstants.REPORT_CODE_402:
                resultStr = "hospDayAv";
                break;
            case BusiConstants.REPORT_CODE_403:
                resultStr = "levelRwTotal";
                break;
            case BusiConstants.REPORT_CODE_404:
                resultStr = "settleRwTotal";
                break;
            case BusiConstants.REPORT_CODE_405:
                resultStr = "CMIIndex";
                break;
            case BusiConstants.REPORT_CODE_406:
                resultStr = "feeCostIndex";
                break;
            case BusiConstants.REPORT_CODE_407:
                resultStr = "timeCostIndex";
                break;
            case BusiConstants.REPORT_CODE_501:
                resultStr = "disChargeNum";
                break;
            case BusiConstants.REPORT_CODE_502:
                resultStr = "medicalNum";
                break;
            case BusiConstants.REPORT_CODE_503:
                resultStr = "inGroupNum";
                break;
            case BusiConstants.REPORT_CODE_504:
                resultStr = "notIntoGroupNum";
                break;
            case BusiConstants.REPORT_CODE_505:
                resultStr = "enrollmentRate";
                break;
            case BusiConstants.REPORT_CODE_506:
                resultStr = "emptyCaseNum";
                break;
            case BusiConstants.REPORT_CODE_507:
                resultStr = "diseaseNum";
                break;
            case BusiConstants.REPORT_CODE_508:
                resultStr = "lowCaseGroupDeathRate";
                break;
            case BusiConstants.REPORT_CODE_509:
                resultStr = "excludeNum";
                break;
        }
        if ("01".equals(repostCodeSuffix)) {
        } else if ("03".equals(repostCodeSuffix)) {
            resultStr = resultStr + "Proportion";
        } else if ("05".equals(repostCodeSuffix)) {
            resultStr = resultStr + "YoYPercentage";
        } else if ("09".equals(repostCodeSuffix)) {
            resultStr = resultStr + "MoMPercentage";
        } else {

        }
        return resultStr;
    }


    @Override
    public List<AveCostAndVo> selectAveCostAndMedicalNumPic(String deptCode, String doctorCode, String settleType, String date, String dateType, String dateName) {
        List<AveCostAndVo> aveCostAndVos = new ArrayList<>();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        List<AveCostAndPo> aveCostAndPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            aveCostAndPos = medicalHomePageMapper.selectAveCostAndVoDip(deptCode, doctorCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            aveCostAndPos = medicalHomePageMapper.selectAveCostAndVoDrg(deptCode, doctorCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        //定义总数
        AveCostAndVo aveCostAndVoAll = new AveCostAndVo();
        aveCostAndVoAll.setDeptCode("allDept");
        aveCostAndVoAll.setDeptName("全部科室");
        int inGroupNumAll = 0;
        BigDecimal poolOfIncomeChangeAll = new BigDecimal(0);
        aveCostAndVos.add(aveCostAndVoAll);
        if (!ListUtil.isListEmpty(aveCostAndPos)) {
            Map<String, BigDecimal> feeMap = new HashMap<>();
            Map<String, Integer> inGroupNum = new HashMap<>();
            for (AveCostAndPo costAndPo : aveCostAndPos) {
                String deptCodeDb = costAndPo.getDeptCode();
                BigDecimal poolOfIncomeChange = costAndPo.getPoolOfIncomeChange();
                if (StringUtils.isNotEmpty(deptCodeDb)) {
                    if (inGroupNum.get(deptCodeDb) != null) {
                        inGroupNum.put(deptCodeDb, inGroupNum.get(deptCodeDb) + 1);
                        inGroupNumAll++;
                        if (feeMap.get(deptCodeDb) != null && !ObjectUtils.isEmpty(poolOfIncomeChange)) {
                            feeMap.put(deptCodeDb, feeMap.get(deptCodeDb).add(poolOfIncomeChange));
                            poolOfIncomeChangeAll = poolOfIncomeChangeAll.add(poolOfIncomeChange);
                        }
                    } else {
                        AveCostAndVo aveCostAndVo = new AveCostAndVo();
                        aveCostAndVo.setDeptCode(deptCodeDb);
                        aveCostAndVo.setDeptName(costAndPo.getDeptName());
                        aveCostAndVos.add(aveCostAndVo);
                        inGroupNum.put(deptCodeDb, 1);
                        inGroupNumAll++;
                        if (!ObjectUtils.isEmpty(poolOfIncomeChange)) {
                            feeMap.put(deptCodeDb, poolOfIncomeChange);
                            poolOfIncomeChangeAll = poolOfIncomeChangeAll.add(poolOfIncomeChange);
                        }
                    }

                }
                feeMap.put("allDept", poolOfIncomeChangeAll);
                inGroupNum.put("allDept", inGroupNumAll);
            }
            Boolean poolOfIncomeChangeFlag = false;
            if (poolOfIncomeChangeAll.compareTo(new BigDecimal(0)) != 0) {
                poolOfIncomeChangeFlag = true;
            }
            Boolean inGroupNumFlag = false;
            if (inGroupNumAll != 0) {
                inGroupNumFlag = true;
            }
            //处理合计
            for (AveCostAndVo aveCostAndVo : aveCostAndVos) {
                String deptCodeDb = aveCostAndVo.getDeptCode();
                Integer num = inGroupNum.get(deptCodeDb);
                aveCostAndVo.setMedicalHomeNumber(num);
                //计算例均费用
                BigDecimal poolOfIncomeChange = feeMap.get(deptCodeDb);
                if (poolOfIncomeChangeFlag) {
                    aveCostAndVo.setHosExpenseComWithAve(poolOfIncomeChange.divide(poolOfIncomeChangeAll, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }
                if (num != 0) {
                    aveCostAndVo.setHosExpensesAv(poolOfIncomeChange.divide(new BigDecimal(num), 4, BigDecimal.ROUND_HALF_UP));
                }
                if (inGroupNumFlag) {
                    aveCostAndVo.setMedicalHomeNumberComWithAve(NumberUtils.getFormatDouble((double) num / inGroupNumAll));
                }
            }
        }
        return aveCostAndVos;
    }

    @Override
    public List<AveCostAndVo> selectAveCostAndCMIPic(String deptCode, String doctorCode, String settleType, String date, String dateType, String dateName) {
        List<AveCostAndVo> aveCostAndVos = new ArrayList<>();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        List<AveCostAndPo> aveCostAndPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            aveCostAndPos = medicalHomePageMapper.selectAveCostAndVoDip(deptCode, doctorCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            aveCostAndPos = medicalHomePageMapper.selectAveCostAndVoDrg(deptCode, doctorCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        //定义总数
        AveCostAndVo aveCostAndVoAll = new AveCostAndVo();
        aveCostAndVoAll.setDeptCode("allDept");
        aveCostAndVoAll.setDeptName("全部科室");
        int inGroupNumAll = 0;
        int disChargeNumAll = 0;
        BigDecimal settleRwAll = new BigDecimal(0);
        BigDecimal poolOfIncomeChangeAll = new BigDecimal(0);
        aveCostAndVos.add(aveCostAndVoAll);
        if (!ListUtil.isListEmpty(aveCostAndPos)) {
            Map<String, BigDecimal> feeMap = new HashMap<>();
            Map<String, Integer> inGroupNumMap = new HashMap<>();
            Map<String, Integer> dischargeNumMap = new HashMap<>();
            Map<String, BigDecimal> settleRwMap = new HashMap<>();
            for (AveCostAndPo costAndPo : aveCostAndPos) {
                String deptCodeDb = costAndPo.getDeptCode();
                BigDecimal poolOfIncomeChange = costAndPo.getPoolOfIncomeChange();
                BigDecimal settleRw = costAndPo.getSettleRw();
                if (StringUtils.isNotEmpty(deptCodeDb)) {
                    if (inGroupNumMap.get(deptCodeDb) != null) {
                        inGroupNumMap.put(deptCodeDb, inGroupNumMap.get(deptCodeDb) + 1);
                        if ("1".equals(costAndPo.getIsDischarge())) {
                            dischargeNumMap.put(deptCodeDb, dischargeNumMap.get(deptCodeDb) + 1);
                            disChargeNumAll++;
                        }
                        inGroupNumAll++;

                    } else {
                        inGroupNumMap.put(deptCodeDb, 1);
                        if ("1".equals(costAndPo.getIsDischarge())) {
                            dischargeNumMap.put(deptCodeDb, 1);
                            disChargeNumAll++;
                        }
                        inGroupNumAll++;
                        AveCostAndVo aveCostAndVo = new AveCostAndVo();
                        aveCostAndVo.setDeptCode(deptCodeDb);
                        aveCostAndVo.setDeptName(costAndPo.getDeptName());
                        aveCostAndVos.add(aveCostAndVo);
                    }

                    if (settleRw != null) {
                        if (settleRwMap.get(deptCodeDb) != null) {
                            settleRwMap.put(deptCodeDb, settleRwMap.get(deptCodeDb).add(settleRw));
                            settleRwAll = settleRwAll.add(settleRw);
                        } else {
                            settleRwMap.put(deptCodeDb, settleRw);
                            settleRwAll = settleRwAll.add(settleRw);
                        }
                    }
                    if (feeMap.get(deptCodeDb) != null && !ObjectUtils.isEmpty(poolOfIncomeChange)) {
                        feeMap.put(deptCodeDb, feeMap.get(deptCodeDb).add(poolOfIncomeChange));
                        poolOfIncomeChangeAll = poolOfIncomeChangeAll.add(poolOfIncomeChange);
                        inGroupNumMap.put(deptCodeDb, 1);
                        inGroupNumAll++;
                    } else {
                        if (!ObjectUtils.isEmpty(poolOfIncomeChange)) {
                            feeMap.put(deptCodeDb, poolOfIncomeChange);
                            poolOfIncomeChangeAll = poolOfIncomeChangeAll.add(poolOfIncomeChange);
                        }
                    }
                }
                feeMap.put("allDept", poolOfIncomeChangeAll);
                settleRwMap.put("allDept", settleRwAll);
                inGroupNumMap.put("allDept", inGroupNumAll);
                dischargeNumMap.put("allDept", disChargeNumAll);
            }
            Boolean poolOfIncomeChangeFlag = false;
            if (poolOfIncomeChangeAll.compareTo(new BigDecimal(0)) != 0) {
                poolOfIncomeChangeFlag = true;
            }
            Boolean CMIFlag = false;
            BigDecimal CMIIndexAll = this.countCMI(disChargeNumAll, settleRwAll, settleType);
            if (inGroupNumAll != 0 && disChargeNumAll != 0 && CMIIndexAll.compareTo(new BigDecimal(0)) != 0) {
                CMIFlag = true;
            }
            //处理合计
            for (AveCostAndVo aveCostAndVo : aveCostAndVos) {
                String deptCodeDb = aveCostAndVo.getDeptCode();
                BigDecimal settleRwDept = settleRwMap.get(deptCodeDb);
                Integer num = inGroupNumMap.get(deptCodeDb);
                Integer dischargeNum = dischargeNumMap.get("allDept");
                //计算例均费用
                BigDecimal poolOfIncomeChange = feeMap.get(deptCodeDb);
                if (num != 0 && poolOfIncomeChange != null) {
                    aveCostAndVo.setHosExpensesAv(poolOfIncomeChange.divide(new BigDecimal(num), 4, BigDecimal.ROUND_HALF_UP));
                }
                if (poolOfIncomeChangeFlag) {
                    aveCostAndVo.setHosExpenseComWithAve(poolOfIncomeChange.divide(poolOfIncomeChangeAll, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }
                //计算CMI
                if (dischargeNum != null && dischargeNum != 0 && settleRwDept != null) {
                    BigDecimal CMIIndex = new BigDecimal(0);
                    CMIIndex = this.countCMI(dischargeNum, settleRwDept, settleType);
                    aveCostAndVo.setCMIIndex(CMIIndex);
                    if (CMIFlag) {
                        aveCostAndVo.setCMIComWithAve(CMIIndex.divide(CMIIndexAll, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                    }
                }
            }
        }
        return aveCostAndVos;
    }

    @Override
    public List<AveCostAndVo> selectAveCostAndRwAvPic(String deptCode, String doctorCode, String settleType, String date, String dateType, String dateName) {
        List<AveCostAndVo> aveCostAndVos = new ArrayList<>();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        deptCode = sysDeptService.selectDeptCodeById(deptCode);
        List<AveCostAndPo> aveCostAndPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            aveCostAndPos = medicalHomePageMapper.selectAveCostAndVoDip(deptCode, doctorCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            aveCostAndPos = medicalHomePageMapper.selectAveCostAndVoDrg(deptCode, doctorCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        //定义总数
        AveCostAndVo aveCostAndVoAll = new AveCostAndVo();
        aveCostAndVoAll.setDeptCode("allDept");
        aveCostAndVoAll.setDeptName("全部科室");
        int inGroupNumAll = 0;

        BigDecimal LevelRwAll = new BigDecimal(0);
        BigDecimal poolOfIncomeChangeAll = new BigDecimal(0);
        aveCostAndVos.add(aveCostAndVoAll);
        if (!ListUtil.isListEmpty(aveCostAndPos)) {
            Map<String, BigDecimal> feeMap = new HashMap<>();
            Map<String, Integer> inGroupNum = new HashMap<>();
            Map<String, BigDecimal> levelRwMap = new HashMap<>();
            for (AveCostAndPo costAndPo : aveCostAndPos) {
                String deptCodeDb = costAndPo.getDeptCode();
                BigDecimal poolOfIncomeChange = costAndPo.getPoolOfIncomeChange();
                BigDecimal levelRw = costAndPo.getLevelRw();
                if (StringUtils.isNotEmpty(deptCodeDb)) {
                    if (inGroupNum.get(deptCodeDb) != null) {
                        inGroupNum.put(deptCodeDb, inGroupNum.get(deptCodeDb) + 1);
                        inGroupNumAll++;
                    } else {
                        inGroupNum.put(deptCodeDb, 1);
                        inGroupNumAll++;
                        AveCostAndVo aveCostAndVo = new AveCostAndVo();
                        aveCostAndVo.setDeptCode(deptCodeDb);
                        aveCostAndVo.setDeptName(costAndPo.getDeptName());
                        aveCostAndVos.add(aveCostAndVo);
                    }
                    if (levelRw != null) {
                        if (levelRwMap.get(deptCodeDb) != null) {
                            levelRwMap.put(deptCodeDb, levelRwMap.get(deptCodeDb).add(levelRw));
                            LevelRwAll = LevelRwAll.add(levelRw);
                        } else {
                            levelRwMap.put(deptCodeDb, levelRw);
                            LevelRwAll = LevelRwAll.add(levelRw);
                        }
                    }
                    if (feeMap.get(deptCodeDb) != null && !ObjectUtils.isEmpty(poolOfIncomeChange)) {
                        feeMap.put(deptCodeDb, feeMap.get(deptCodeDb).add(poolOfIncomeChange));
                        poolOfIncomeChangeAll = poolOfIncomeChangeAll.add(poolOfIncomeChange);
                    } else {
                        if (!ObjectUtils.isEmpty(poolOfIncomeChange)) {
                            feeMap.put(deptCodeDb, poolOfIncomeChange);
                            poolOfIncomeChangeAll = poolOfIncomeChangeAll.add(poolOfIncomeChange);
                        }
                    }
                }
                feeMap.put("allDept", poolOfIncomeChangeAll);
                levelRwMap.put("allDept", LevelRwAll);
                inGroupNum.put("allDept", inGroupNumAll);
            }

            Boolean poolOfIncomeChangeFlag = false;
            if (poolOfIncomeChangeAll.compareTo(new BigDecimal(0)) != 0) {
                poolOfIncomeChangeFlag = true;
            }
            BigDecimal rwAvAll = new BigDecimal(1);
            if (inGroupNumAll != 0) {
                rwAvAll = LevelRwAll.divide(new BigDecimal(inGroupNumAll), 4, BigDecimal.ROUND_HALF_UP);
            }

            //处理合计
            for (AveCostAndVo aveCostAndVo : aveCostAndVos) {
                String deptCodeDb = aveCostAndVo.getDeptCode();
                BigDecimal levelRwDept = levelRwMap.get(deptCodeDb);
                Integer num = inGroupNum.get(deptCodeDb);
                //计算例均费用
                BigDecimal poolOfIncomeChange = feeMap.get(deptCodeDb);
                if (poolOfIncomeChangeFlag) {
                    aveCostAndVo.setHosExpenseComWithAve(poolOfIncomeChange.divide(poolOfIncomeChangeAll, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }
                if (num != 0) {
                    if (poolOfIncomeChange != null) {
                        aveCostAndVo.setHosExpensesAv(poolOfIncomeChange.divide(new BigDecimal(num), 4, BigDecimal.ROUND_HALF_UP));
                    }
                    if (levelRwDept != null) {
                        aveCostAndVo.setRwAvIndex(levelRwDept.divide(new BigDecimal(num), 4, BigDecimal.ROUND_HALF_UP));
                    }
                    if (aveCostAndVo.getRwAvIndex() != null) {
                        aveCostAndVo.setRwAvComWithAve(aveCostAndVo.getRwAvIndex().divide(rwAvAll, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                    }
                }
            }
        }
        return aveCostAndVos;
    }

    @Override
    public void addExcludeReportList(List<String> excludeList, String key) {
        /*添加导出时需要删除的字段*/
        List<String> allCode = new ArrayList<>(REPORT_CODE_PARAM_MAP.values());
        List<String> allCodes = new ArrayList<>();
        String resultStr = "";
        for (String code : allCode) {
            //添加全部字段
            allCodes.add(code);
            resultStr = code + "Proportion";
            allCodes.add(resultStr);
            resultStr = code + "YoYPercentage";
            allCodes.add(resultStr);
            resultStr = code + "MoMPercentage";
            allCodes.add(resultStr);
        }
        List<String> findList = dealReportParamToList(key);
        allCodes.removeAll(findList);
        excludeList.addAll(allCodes);
    }

    private List<String> dealReportParamToList(String key) {
        List<String> strs = new ArrayList<>();
        this.addSplitToList(strs, key);
        //分类 占比、同比、环比
        List<String> resultList = new ArrayList<>();
        Iterator<String> iterator = strs.iterator();
        while (iterator.hasNext()) {
            String s = iterator.next();
            String reportType = s.substring(s.length() - 1);
            String reportCode = s.substring(0, 3);
            //处理进入对应集合
            if (BusiConstants.REPORT_CODE_TYPE_MOM_PRE.equals(reportType)) {
                resultList.add(BusiConstants.REPORT_CODE_PARAM_MAP.get(reportCode) + "Proportion");
            } else if (BusiConstants.REPORT_CODE_TYPE_YOY_PRE.equals(reportType)) {
                resultList.add(BusiConstants.REPORT_CODE_PARAM_MAP.get(reportCode) + "YoYPercentage");
            } else if (BusiConstants.REPORT_CODE_TYPE_PROPORTION.equals(reportType)) {
                resultList.add(BusiConstants.REPORT_CODE_PARAM_MAP.get(reportCode) + "MoMPercentage");
            } else if (BusiConstants.REPORT_CODE_TYPE_MYSELF.equals(reportType)) {
                resultList.add(BusiConstants.REPORT_CODE_PARAM_MAP.get(reportCode) + "");
            }
        }
        return resultList;
    }

    /*处理绩效模块、占比、环比、同比*/
    private List<ReportListVo> dealReportListMoMYOYProportion(Map<String, ReportListVo> reportListVosNowMap, Map<String, ReportListVo> reportListVosLastDateMap, Map<String, ReportListVo> reportListVosLastYearMap) {
        ReportListVo reportListVoALL = reportListVosNowMap.get("all");

        for (ReportListVo reportListVo : reportListVosNowMap.values()) {
            ReportListVo reportListVoLastDate = reportListVosLastDateMap.get(reportListVo.getDeptCode());
            ReportListVo reportListVoLastYear = reportListVosLastYearMap.get(reportListVo.getDeptCode());
            if (reportListVoALL != null) {
                //标准RW
                BigDecimal settleRwAll = reportListVoALL.getSettleRw();
                if (settleRwAll.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLevelRwProportion(reportListVo.getLevelRw().divide(settleRwAll, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //结算RW
                BigDecimal settleRwALL = reportListVoALL.getSettleRw();
                if (settleRwALL != null && settleRwALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleRwProportion(reportListVo.getSettleRw().divide(settleRwALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //支付标注
                BigDecimal payLevelALL = reportListVoALL.getPayLevel();
                if (payLevelALL != null && payLevelALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setPayLevelProportion(reportListVo.getPayLevel().divide(payLevelALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //结算标准
                BigDecimal settleLevelALL = reportListVoALL.getSettleLevel();
                if (settleLevelALL != null && settleLevelALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleLevelProportion(reportListVo.getSettleLevel().divide(settleLevelALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //住院总费用
                BigDecimal totalAmount = reportListVoALL.getTotalAmount();
                if (totalAmount != null && totalAmount.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setTotalAmountProportion(reportListVo.getTotalAmount().divide(totalAmount, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均住院费用
                BigDecimal hosExpensesAv = reportListVoALL.getHosExpensesAv();
                if (hosExpensesAv != null && hosExpensesAv.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHosExpensesAvProportion(reportListVo.getHosExpensesAv().divide(hosExpensesAv, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                // 原统筹支付总费用
                BigDecimal oldPoolOfIncomeALL = reportListVoALL.getOldPoolOfIncome();
                if (oldPoolOfIncomeALL != null && oldPoolOfIncomeALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setOldPoolOfIncomeProportion(reportListVo.getOldPoolOfIncome().divide(oldPoolOfIncomeALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //模拟统筹基金收入
                BigDecimal groupPlanAsWholeAmountALL = reportListVoALL.getGroupPlanAsWholeAmount();
                if (groupPlanAsWholeAmountALL != null && groupPlanAsWholeAmountALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setGroupPlanAsWholeAmountProportion(reportListVo.getGroupPlanAsWholeAmount().divide(groupPlanAsWholeAmountALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //模拟统筹基金收入变化
                BigDecimal poolOfIncomeChange = reportListVoALL.getPoolOfIncomeChange();
                if (poolOfIncomeChange != null && poolOfIncomeChange.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setPoolOfIncomeChangeProportion(reportListVo.getPoolOfIncomeChange().divide(poolOfIncomeChange, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均模拟统筹基金收入变化
                BigDecimal poolOfIncomeChangeAvALL = reportListVoALL.getPoolOfIncomeChangeAv();
                if (poolOfIncomeChangeAvALL != null && poolOfIncomeChangeAvALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setPoolOfIncomeChangeAvProportion(reportListVo.getPoolOfIncomeChangeAv().divide(poolOfIncomeChangeAvALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均实际住院日 (院内)
                BigDecimal hospActDayAv = reportListVoALL.getHospActDayAv();
                if (hospActDayAv != null && hospActDayAv.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHospActDayAvProportion(reportListVo.getHospDayAvSum().divide(hospActDayAv, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均平均住院日 (标准）
                BigDecimal hospDayAv = reportListVoALL.getHospDayAv();
                if (hospDayAv != null && hospDayAv.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHospDayAvProportion(reportListVo.getHospDayAv().divide(hospDayAv, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //总标准RW
                BigDecimal levelRwTotalALL = reportListVoALL.getLevelRwTotal();
                if (levelRwTotalALL != null && levelRwTotalALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLevelRwTotalProportion(reportListVo.getLevelRwTotal().divide(levelRwTotalALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //总结算RW
                BigDecimal settleRwTotalALL = reportListVoALL.getSettleRwTotal();
                if (settleRwTotalALL != null && settleRwTotalALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleRwTotalProportion(reportListVo.getSettleRwTotal().divide(settleRwTotalALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //CMI
                BigDecimal cmiIndexALL = reportListVoALL.getCMIIndex();
                if (cmiIndexALL != null && cmiIndexALL.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setCMIIndexProportion(reportListVo.getCMIIndex().divide(cmiIndexALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //费用消耗指数
                BigDecimal feeCostIndexALL = reportListVoALL.getFeeCostIndex();
                if (feeCostIndexALL != null && feeCostIndexALL.compareTo(new BigDecimal(0)) != 0) {
                    if (reportListVo.getFeeCostIndex() != null) {
                        reportListVo.setFeeCostIndexProportion(reportListVo.getFeeCostIndex().divide(feeCostIndexALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                    }

                }
                //时间消耗指数
                BigDecimal timeCostIndexALL = reportListVoALL.getTimeCostIndex();
                if (timeCostIndexALL != null && timeCostIndexALL.compareTo(new BigDecimal(0)) != 0) {
                    if (reportListVo.getTimeCostIndex() != null) {
                        reportListVo.setTimeCostIndexProportion(reportListVo.getTimeCostIndex().divide(timeCostIndexALL, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                    }
                }
                if (reportListVoALL.getInGroupNum() != 0) {
                    //费用极高
                    Integer highCaseNum = reportListVoALL.getHighCaseNum();
                    if (highCaseNum != 0) {
                        reportListVo.setHighCaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getHighCaseNum() / highCaseNum));
                    }
                    //费用正常
                    Integer normalCaseNum = reportListVoALL.getNormalCaseNum();
                    if (normalCaseNum != 0) {
                        reportListVo.setNormalCaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getNormalCaseNum() / normalCaseNum));
                    }
                    //费用极低
                    Integer lowCaseNum = reportListVoALL.getLowCaseNum();
                    if (lowCaseNum != 0) {
                        reportListVo.setLowCaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getLowCaseNum() / lowCaseNum));
                    }
                    //超长住院
                    Integer longCaseNum = reportListVoALL.getLongCaseNum();
                    if (longCaseNum != 0) {
                        reportListVo.setLongCaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getLongCaseNum() / longCaseNum));
                    }
                    //QY组
                    Integer qyCaseNum = reportListVoALL.getQyCaseNum();
                    if (qyCaseNum != 0) {
                        reportListVo.setQyCaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getQyCaseNum()) / qyCaseNum);
                    }
                    //00组
                    Integer _00caseNum = reportListVoALL.get_00CaseNum();
                    if (_00caseNum != 0) {
                        reportListVo.set_00CaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.get_00CaseNum() / _00caseNum));
                    }
                    //无分组结果
                    Integer emptyNum = reportListVoALL.getEmptyNum();
                    if (emptyNum != 0) {
                        reportListVo.setEmptyNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getEmptyNum() / emptyNum));
                    }
                    //新技术
                    Integer innovateCaseNum = reportListVoALL.getInnovateCaseNum();
                    if (innovateCaseNum != 0) {
                        reportListVo.setInnovateCaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getInnovateCaseNum() / innovateCaseNum));
                    }
                    //按项目据实支付
                    Integer actualCaseNum = reportListVoALL.getActualCaseNum();
                    if (actualCaseNum != 0) {
                        reportListVo.setActualCaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getActualCaseNum() / actualCaseNum));
                    }
                    //未知结果
                    Integer problemCaseNum = reportListVoALL.getProblemCaseNum();
                    if (problemCaseNum != 0) {
                        reportListVo.setProblemCaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getProblemCaseNum() / problemCaseNum));
                    }
                }
                //出院病例数
                Integer disChargeNum = reportListVoALL.getDisChargeNum();
                if (disChargeNum != 0) {
                    reportListVo.setDisChargeNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getDisChargeNum() / disChargeNum));
                }
                //医保病例总数
                Integer medicalNum = reportListVoALL.getMedicalNum();
                if (medicalNum != 0) {
                    reportListVo.setMedicalNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getMedicalNum() / medicalNum));
                }
                //入组病例数
                Integer inGroupNum = reportListVoALL.getInGroupNum();
                if (inGroupNum != 0) {
                    reportListVo.setInGroupNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getInGroupNum() / inGroupNum));
                }
                //未入组病例数
                Integer notIntoGroupNum = reportListVoALL.getNotIntoGroupNum();
                if (notIntoGroupNum != 0) {
                    reportListVo.setNotIntoGroupNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getNotIntoGroupNum() / notIntoGroupNum));
                }
                //无分组结果病例数
                Integer emptyNum = reportListVoALL.getEmptyNum();
                if (emptyNum != 0) {
                    reportListVo.setEmptyNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getEmptyNum() / emptyNum));
                }
                //排除组病例数
                Integer excludeNum = reportListVoALL.getExcludeNum();
                if (excludeNum != 0) {
                    reportListVo.setExcludeNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getExcludeNum() / excludeNum));
                }
                //入组率
                BigDecimal enrollmentRate = reportListVoALL.getEnrollmentRate();
                if (enrollmentRate != null && enrollmentRate.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setEnrollmentRateProportion(reportListVo.getEnrollmentRate().divide(enrollmentRate, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }
                //病种（组）数
                Integer diseaseNum = reportListVoALL.getDiseaseNum();
                if (diseaseNum != 0) {
                    reportListVo.setDiseaseNumProportion(NumberUtils.getFormatDouble((double) reportListVo.getDiseaseNum() / diseaseNum));
                }
                //低风险组死亡率
                BigDecimal lowCaseGroupDeathRate = reportListVoALL.getLowCaseGroupDeathRate();
                if (lowCaseGroupDeathRate != null && lowCaseGroupDeathRate.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLowCaseNumProportion(reportListVo.getLowCaseGroupDeathRate().divide(lowCaseGroupDeathRate, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }

            }
            if (reportListVoLastDate != null) {
                //标准RW
                BigDecimal levelRwLast = reportListVoLastDate.getLevelRw();
                if (levelRwLast != null && levelRwLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLevelRwMoMPercentage(reportListVo.getLevelRw().divide(levelRwLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //结算RW
                BigDecimal settleRwLast = reportListVoLastDate.getSettleRw();
                if (settleRwLast != null && settleRwLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleRwMoMPercentage(reportListVo.getSettleRw().divide(settleRwLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //支付标注
                BigDecimal payLevelLast = reportListVoLastDate.getPayLevel();
                if (payLevelLast != null && payLevelLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setPayLevelMoMPercentage(reportListVo.getPayLevel().divide(payLevelLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //结算标准
                BigDecimal settleLevelLast = reportListVoLastDate.getSettleLevel();
                if (settleLevelLast != null && settleLevelLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleLevelMoMPercentage(reportListVo.getSettleLevel().divide(settleLevelLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //住院总费用
                BigDecimal totalAmount = reportListVoLastDate.getTotalAmount();
                if (totalAmount != null && totalAmount.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setTotalAmountMoMPercentage(reportListVo.getTotalAmount().divide(totalAmount, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均住院费用
                BigDecimal hosExpensesAv = reportListVoLastDate.getHosExpensesAv();
                if (hosExpensesAv != null && hosExpensesAv.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHosExpensesAvMoMPercentage(reportListVo.getHosExpensesAv().divide(hosExpensesAv, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                // 原统筹支付总费用
                BigDecimal oldPoolOfIncomeLast = reportListVoLastDate.getOldPoolOfIncome();
                if (oldPoolOfIncomeLast != null && oldPoolOfIncomeLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setOldPoolOfIncomeMoMPercentage(reportListVo.getOldPoolOfIncome().divide(oldPoolOfIncomeLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //模拟统筹基金收入
                BigDecimal groupPlanAsWholeAmountLast = reportListVoLastDate.getGroupPlanAsWholeAmount();
                if (groupPlanAsWholeAmountLast != null && groupPlanAsWholeAmountLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setGroupPlanAsWholeAmountMoMPercentage(reportListVo.getGroupPlanAsWholeAmount().divide(groupPlanAsWholeAmountLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //模拟统筹基金收入变化
                BigDecimal poolOfIncomeChange = reportListVoLastDate.getPoolOfIncomeChange();
                if (poolOfIncomeChange != null && poolOfIncomeChange.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setPoolOfIncomeChangeMoMPercentage(reportListVo.getPoolOfIncomeChange().divide(poolOfIncomeChange, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均模拟统筹基金收入变化
                BigDecimal poolOfIncomeChangeAvLast = reportListVoLastDate.getPoolOfIncomeChangeAv();
                if (poolOfIncomeChangeAvLast != null && poolOfIncomeChangeAvLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setPoolOfIncomeChangeAvMoMPercentage(reportListVo.getPoolOfIncomeChange().divide(poolOfIncomeChangeAvLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均实际住院日 (院内)
                BigDecimal hospActDayAvLast = reportListVoLastDate.getHospActDayAv();
                if (hospActDayAvLast != null && hospActDayAvLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHospActDayAvMoMPercentage(reportListVo.getHospActDayAv().divide(hospActDayAvLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均平均住院日 (标准）
                BigDecimal hospDayAv = reportListVoLastDate.getHospDayAv();
                if (hospDayAv != null && hospDayAv.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHospDayAvMoMPercentage(reportListVo.getHospDayAv().divide(hospDayAv, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //总标准RW
                BigDecimal levelRwTotalLast = reportListVoLastDate.getLevelRwTotal();
                if (levelRwTotalLast != null && levelRwTotalLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLevelRwMoMPercentage(reportListVo.getLevelRwTotal().divide(levelRwTotalLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //总结算RW
                BigDecimal settleRwTotalLast = reportListVoLastDate.getSettleRwTotal();
                if (settleRwTotalLast != null && settleRwTotalLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleRwMoMPercentage(reportListVo.getSettleRwTotal().divide(settleRwTotalLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //CMI
                BigDecimal cmiIndexLast = reportListVoLastDate.getCMIIndex();
                if (cmiIndexLast != null && cmiIndexLast.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setCMIIndexMoMPercentage(reportListVo.getCMIIndex().divide(cmiIndexLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //费用消耗指数
                BigDecimal feeCostIndexLast = reportListVoLastDate.getFeeCostIndex();
                if (feeCostIndexLast != null && feeCostIndexLast.compareTo(new BigDecimal(0)) != 0) {
                    if (reportListVo.getFeeCostIndex() != null) {
                        reportListVo.setFeeCostIndexMoMPercentage(reportListVo.getFeeCostIndex().divide(feeCostIndexLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                    }
                }
                //时间消耗指数
                BigDecimal timeCostIndexLast = reportListVoLastDate.getTimeCostIndex();
                if (timeCostIndexLast != null && timeCostIndexLast.compareTo(new BigDecimal(0)) != 0) {
                    if (reportListVo.getTimeCostIndex() != null) {
                        reportListVo.setTimeCostIndexMoMPercentage(reportListVo.getTimeCostIndex().divide(timeCostIndexLast, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                    }
                }


                //费用极高
                Integer highCaseNum = reportListVoLastDate.getHighCaseNum();
                if (highCaseNum != 0) {
                    reportListVo.setHighCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getHighCaseNum() / highCaseNum));
                }
                //费用正常
                Integer normalCaseNum = reportListVoLastDate.getNormalCaseNum();
                if (normalCaseNum != 0) {
                    reportListVo.setNormalCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getNormalCaseNum() / normalCaseNum));
                }
                //费用极低
                Integer lowCaseNum = reportListVoLastDate.getLowCaseNum();
                if (lowCaseNum != 0) {
                    reportListVo.setLowCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getLowCaseNum() / lowCaseNum));
                }
                //超长住院
                Integer longCaseNum = reportListVoLastDate.getLongCaseNum();
                if (longCaseNum != 0) {
                    reportListVo.setLongCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getLongCaseNum() / longCaseNum));
                }
                //QY组
                Integer qyCaseNum = reportListVoLastDate.getQyCaseNum();
                if (qyCaseNum != 0) {
                    reportListVo.setQyCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getQyCaseNum()) / qyCaseNum);
                }
                //00组
                Integer _00caseNum = reportListVoLastDate.get_00CaseNum();
                if (_00caseNum != 0) {
                    reportListVo.set_00CaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.get_00CaseNum() / _00caseNum));
                }
                //无分组结果
                Integer emptyNum = reportListVoLastDate.getEmptyNum();
                if (emptyNum != 0) {
                    reportListVo.setEmptyNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getEmptyNum() / emptyNum));
                }
                //新技术
                Integer innovateCaseNum = reportListVoLastDate.getInnovateCaseNum();
                if (innovateCaseNum != 0) {
                    reportListVo.setInnovateCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getInnovateCaseNum() / innovateCaseNum));
                }
                //按项目据实支付
                Integer actualCaseNum = reportListVoLastDate.getActualCaseNum();
                if (actualCaseNum != 0) {
                    reportListVo.setActualCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getActualCaseNum() / actualCaseNum));
                }
                //未知结果
                Integer problemCaseNum = reportListVoLastDate.getProblemCaseNum();
                if (problemCaseNum != 0) {
                    reportListVo.setProblemCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getProblemCaseNum() / problemCaseNum));
                }

                //出院病例数
                Integer disChargeNum = reportListVoLastDate.getDisChargeNum();
                if (disChargeNum != 0) {
                    reportListVo.setProblemCaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getDisChargeNum() / disChargeNum));
                }
                //医保病例总数
                Integer medicalNum = reportListVoLastDate.getMedicalNum();
                if (medicalNum != 0) {
                    reportListVo.setMedicalNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getMedicalNum() / medicalNum));
                }
                //入组病例数
                Integer inGroupNum = reportListVoLastDate.getInGroupNum();
                if (inGroupNum != 0) {
                    reportListVo.setInGroupNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getInGroupNum() / inGroupNum));
                }
                //未入组病例数
                Integer notIntoGroupNum = reportListVoLastDate.getNotIntoGroupNum();
                if (notIntoGroupNum != 0) {
                    reportListVo.setNotIntoGroupNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getNotIntoGroupNum() / notIntoGroupNum));
                }
//                //无分组结果病例数
//                Integer emptyNum = reportListVoLastDate.getEmptyNum();
//                if (emptyNum != 0) {
//                    reportListVo.setEmptyNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getEmptyNum() / emptyNum));
//                }
                //排除组病例数
                Integer excludeNum = reportListVoLastDate.getExcludeNum();
                if (excludeNum != 0) {
                    reportListVo.setExcludeNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getExcludeNum() / excludeNum));
                }
                //入组率
                BigDecimal enrollmentRate = reportListVoLastDate.getEnrollmentRate();
                if (enrollmentRate != null && enrollmentRate.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setEnrollmentRateMoMPercentage(reportListVo.getEnrollmentRate().divide(enrollmentRate, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }
                //病种（组）数
                Integer diseaseNum = reportListVoLastDate.getDiseaseNum();
                if (diseaseNum != 0) {
                    reportListVo.setDiseaseNumMoMPercentage(NumberUtils.getFormatDouble((double) reportListVo.getDiseaseNum() / diseaseNum));
                }
                //低风险组死亡率
                BigDecimal lowCaseGroupDeathRate = reportListVoLastDate.getLowCaseGroupDeathRate();
                if (lowCaseGroupDeathRate != null && lowCaseGroupDeathRate.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLowCaseNumMoMPercentage(reportListVo.getLowCaseGroupDeathRate().divide(lowCaseGroupDeathRate, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }

            }
            if (reportListVoLastYear != null) {
                //标准RW
                BigDecimal levelRwYear = reportListVoLastYear.getTotalAmount();
                if (levelRwYear != null && levelRwYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLevelRwYoYPercentage(reportListVo.getTotalAmount().divide(levelRwYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //结算RW
                BigDecimal settleRwYear = reportListVoLastYear.getSettleRw();
                if (settleRwYear != null && settleRwYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleRwYoYPercentage(reportListVo.getSettleRw().divide(settleRwYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //支付标注
                BigDecimal payLevelYear = reportListVoLastYear.getPayLevel();
                if (payLevelYear != null && payLevelYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleRwYoYPercentage(reportListVo.getPayLevel().divide(payLevelYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //结算标准
                BigDecimal settleLevelYear = reportListVoLastYear.getSettleLevel();
                if (settleLevelYear != null && settleLevelYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleLevelYoYPercentage(reportListVo.getSettleLevel().divide(settleLevelYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //住院总费用
                BigDecimal totalAmountYear = reportListVoLastYear.getTotalAmount();
                if (totalAmountYear != null && totalAmountYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setTotalAmountYoYPercentage(reportListVo.getTotalAmount().divide(totalAmountYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均住院费用
                BigDecimal hosExpensesAvYear = reportListVoLastYear.getHosExpensesAv();
                if (hosExpensesAvYear != null && hosExpensesAvYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHosExpensesAvYoYPercentage(reportListVo.getHosExpensesAv().divide(hosExpensesAvYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //原统筹支付总费用
                BigDecimal oldPoolOfIncomeYear = reportListVoLastYear.getOldPoolOfIncome();
                if (oldPoolOfIncomeYear != null && oldPoolOfIncomeYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setOldPoolOfIncomeYoYPercentage(reportListVo.getOldPoolOfIncome().divide(oldPoolOfIncomeYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //模拟统筹基金收入
                BigDecimal groupPlanAsWholeAmountYear = reportListVoLastYear.getGroupPlanAsWholeAmount();
                if (groupPlanAsWholeAmountYear != null && groupPlanAsWholeAmountYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setGroupPlanAsWholeAmountYoYPercentage(reportListVo.getGroupPlanAsWholeAmount().divide(groupPlanAsWholeAmountYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //模拟统筹基金收入变化
                BigDecimal poolOfIncomeChangeYear = reportListVoLastYear.getPoolOfIncomeChange();
                if (poolOfIncomeChangeYear != null && poolOfIncomeChangeYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setPoolOfIncomeChangeYoYPercentage(reportListVo.getPoolOfIncomeChange().divide(poolOfIncomeChangeYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }

                //例均模拟统筹基金收入变化
                BigDecimal poolOfIncomeChangeAvYear = reportListVoLastYear.getPoolOfIncomeChangeAv();
                if (poolOfIncomeChangeAvYear != null && poolOfIncomeChangeAvYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setPoolOfIncomeChangeAvYoYPercentage(reportListVo.getPoolOfIncomeChangeAv().divide(poolOfIncomeChangeAvYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }

                //例均实际住院日 (院内)
                BigDecimal hospActDayAvYear = reportListVoLastYear.getHospActDayAv();
                if (hospActDayAvYear != null && hospActDayAvYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHospDayAvYoYPercentage(reportListVo.getHospDayAv().divide(hospActDayAvYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //例均平均住院日 (标准）
                BigDecimal hospDayAvYear = reportListVoLastYear.getHospDayAv();
                if (hospDayAvYear != null && hospDayAvYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setHospDayAvYoYPercentage(reportListVo.getHospDayAv().divide(hospDayAvYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }

                //总标准RW
                BigDecimal levelRwTotalYear = reportListVoLastYear.getLevelRwTotal();
                if (levelRwTotalYear != null && levelRwTotalYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLevelRwTotalYoYPercentage(reportListVo.getLevelRwTotal().divide(levelRwTotalYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //总结算RW
                BigDecimal settleRwTotalYear = reportListVoLastYear.getSettleRwTotal();
                if (settleRwTotalYear != null && settleRwTotalYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setSettleRwTotalYoYPercentage(reportListVo.getSettleRwTotal().divide(settleRwTotalYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //CMI
                BigDecimal cmiIndexYear = reportListVoLastYear.getCMIIndex();
                if (cmiIndexYear != null && cmiIndexYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setCMIIndexYoYPercentage(reportListVo.getCMIIndex().divide(cmiIndexYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }

                //费用消耗指数
                BigDecimal feeCostIndexYear = reportListVoLastYear.getFeeCostIndex();
                if (feeCostIndexYear != null && feeCostIndexYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setFeeCostIndexYoYPercentage(reportListVo.getFeeCostIndex().divide(feeCostIndexYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }
                //时间消耗指数
                BigDecimal timeCostIndexYear = reportListVoLastYear.getTimeCostIndex();
                if (timeCostIndexYear != null && timeCostIndexYear.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setTimeCostIndexYoYPercentage(reportListVo.getTimeCostIndex().divide(timeCostIndexYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());
                }


                //费用极高
                Integer highCaseNum = reportListVoLastYear.getHighCaseNum();
                if (highCaseNum != 0) {
                    reportListVo.setHighCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getHighCaseNum() / highCaseNum));
                }
                //费用正常
                Integer normalCaseNum = reportListVoLastYear.getNormalCaseNum();
                if (normalCaseNum != 0) {
                    reportListVo.setNormalCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getNormalCaseNum() / normalCaseNum));
                }
                //费用极低
                Integer lowCaseNum = reportListVoLastYear.getLowCaseNum();
                if (lowCaseNum != 0) {
                    reportListVo.setLowCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getLowCaseNum() / lowCaseNum));
                }
                //超长住院
                Integer longCaseNum = reportListVoLastYear.getLongCaseNum();
                if (longCaseNum != 0) {
                    reportListVo.setLongCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getLongCaseNum() / longCaseNum));
                }
                //QY组
                Integer qyCaseNum = reportListVoLastYear.getQyCaseNum();
                if (qyCaseNum != 0) {
                    reportListVo.setQyCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getQyCaseNum()) / qyCaseNum);
                }
                //00组
                Integer _00caseNum = reportListVoLastYear.get_00CaseNum();
                if (_00caseNum != 0) {
                    reportListVo.set_00CaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.get_00CaseNum() / _00caseNum));
                }
                //无分组结果
                Integer emptyNum = reportListVoLastYear.getEmptyNum();
                if (emptyNum != 0) {
                    reportListVo.setEmptyNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getEmptyNum() / emptyNum));
                }
                //新技术
                Integer innovateCaseNum = reportListVoLastYear.getInnovateCaseNum();
                if (innovateCaseNum != 0) {
                    reportListVo.setInnovateCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getInnovateCaseNum() / innovateCaseNum));
                }
                //按项目据实支付
                Integer actualCaseNum = reportListVoLastYear.getActualCaseNum();
                if (actualCaseNum != 0) {
                    reportListVo.setActualCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getActualCaseNum() / actualCaseNum));
                }
                //未知结果
                Integer problemCaseNum = reportListVoLastYear.getProblemCaseNum();
                if (problemCaseNum != 0) {
                    reportListVo.setProblemCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getProblemCaseNum() / problemCaseNum));
                }

                //出院病例数
                Integer disChargeNum = reportListVoLastYear.getDisChargeNum();
                if (disChargeNum != 0) {
                    reportListVo.setProblemCaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getDisChargeNum() / disChargeNum));
                }
                //医保病例总数
                Integer medicalNum = reportListVoLastYear.getMedicalNum();
                if (medicalNum != 0) {
                    reportListVo.setMedicalNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getMedicalNum() / medicalNum));
                }
                //入组病例数
                Integer inGroupNum = reportListVoLastYear.getInGroupNum();
                if (inGroupNum != 0) {
                    reportListVo.setInGroupNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getInGroupNum() / inGroupNum));
                }
                //未入组病例数
                Integer notIntoGroupNum = reportListVoLastYear.getNotIntoGroupNum();
                if (notIntoGroupNum != 0) {
                    reportListVo.setNotIntoGroupNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getNotIntoGroupNum() / notIntoGroupNum));
                }
                //无分组结果病例数
//                Integer emptyNum = reportListVoLastYear.getEmptyNum();
//                if (emptyNum != 0) {
//                    reportListVo.setEmptyNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getEmptyNum() / emptyNum));
//                }
                //排除组病例数
                Integer excludeNum = reportListVoLastYear.getExcludeNum();
                if (excludeNum != 0) {
                    reportListVo.setExcludeNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getExcludeNum() / excludeNum));
                }
                //入组率
                BigDecimal enrollmentRate = reportListVoLastYear.getEnrollmentRate();
                if (enrollmentRate != null && enrollmentRate.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setEnrollmentRateYoYPercentage(reportListVo.getEnrollmentRate().divide(enrollmentRate, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }
                //病种（组）数
                Integer diseaseNum = reportListVoLastYear.getDiseaseNum();
                if (diseaseNum != 0) {
                    reportListVo.setDiseaseNumYoYPercentage(NumberUtils.getFormatDouble((double) reportListVo.getDiseaseNum() / diseaseNum));
                }
                //低风险组死亡率
                BigDecimal lowCaseGroupDeathRate = reportListVoLastYear.getLowCaseGroupDeathRate();
                if (lowCaseGroupDeathRate != null && lowCaseGroupDeathRate.compareTo(new BigDecimal(0)) != 0) {
                    reportListVo.setLowCaseNumYoYPercentage(reportListVo.getLowCaseGroupDeathRate().divide(lowCaseGroupDeathRate, 4, BigDecimal.ROUND_HALF_UP).doubleValue());
                }
            }
        }
        //单位为万
        for (ReportListVo reportListVo : reportListVosNowMap.values()) {
            reportListVo.setTotalAmount(reportListVo.getTotalAmount().divide(new BigDecimal(10000), BigDecimal.ROUND_HALF_UP, 4));
            reportListVo.setPoolOfIncomeChange(reportListVo.getPoolOfIncomeChange().divide(new BigDecimal(10000), BigDecimal.ROUND_HALF_UP, 4));
            reportListVo.setPoolOfIncomeChangeAv(reportListVo.getPoolOfIncomeChangeAv().divide(new BigDecimal(10000), BigDecimal.ROUND_HALF_UP, 4));
        }
        return new ArrayList<>(reportListVosNowMap.values());
    }

    /*获取绩效模块整体对象*/
    private Map<String, ReportListVo> getEntryReportLists(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateName, String dateType, String
                                                                  settleType, List<String> needList, Map<String, List<String>> needListMap, String[] diagTypes) {
        List<ReportListVo> reportListVos = new ArrayList<>();
        Integer medicalNumberAll = 0;
        Map<String, ReportListVo> map = new HashMap<>();
        List<ReportListPo> reportListPos = new ArrayList<>();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        unusualFlag = this.dealIsLocalMedical(unusualFlag);
        if ("DIP".equals(settleType)) {
            reportListPos = medicalHomePageMapper.selectReportListsDip(deptCode, doctorGroupCode, doctorCode, unusualFlag, diagTypes, dateByRange.get(0), dateByRange.get(1), dateName, dateType);
            medicalNumberAll = medicalHomePageMapper.selectHomePageDipCount(dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            reportListPos = medicalHomePageMapper.selectReportListsDRG(deptCode, doctorGroupCode, doctorCode, unusualFlag, diagTypes, dateByRange.get(0), dateByRange.get(1), dateName, dateType);
            medicalNumberAll = medicalHomePageMapper.selectHomePageDrgCount(dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式选择错误");
        }
        if (needList.size() > 0) {
            ReportListVo reportListVoNewAll = this.getReportListVo(needList);
            reportListVoNewAll.setDeptCode("all");
            reportListVoNewAll.setDeptName("全部科室");
            map.put("all", reportListVoNewAll);
        }

        for (ReportListPo reportListPo : reportListPos) {
            String deptCodeDb = reportListPo.getDeptCode();
            if (StringUtils.isEmpty(deptCodeDb)) {
                deptCodeDb = "unKnown";
            }
            ReportListVo reportListVo = map.get(deptCodeDb);
            if (reportListVo != null) {
                //核心处理代码
                this.dealReportListVo(reportListPo, reportListVo, needList);

            } else {
                ReportListVo reportListVoNew = this.getReportListVo(needList);
                reportListVoNew.setDeptCode(deptCodeDb);
                reportListVoNew.setDeptName(reportListPo.getDeptName());
                this.dealReportListVo(reportListPo, reportListVoNew, needList);
                map.put(deptCodeDb, reportListVoNew);
            }
            List<String> proNeedList = needListMap.get("PRO");
            if (proNeedList.size() > 0) {
                this.dealReportListVo(reportListPo, map.get("all"), needList);
            }
        }


        for (ReportListVo reportListVo : map.values()) {
            //当前科室病例数
            Integer medicalNumber = reportListVo.getInGroupNum();
            if (medicalNumber != null && medicalNumber != 0) {
                //RW部分替换为平均
                reportListVo.setLevelRw(reportListVo.getLevelRw().divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4));
                //SettleRw
                reportListVo.setSettleRw(reportListVo.getSettleRw().divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4));
                //PayLevel
                reportListVo.setPayLevel(reportListVo.getPayLevel().divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4));
                //SettleLevel
                reportListVo.setSettleLevel(reportListVo.getSettleLevel().divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4));
                //处理合计部分
                if (needList.contains(BusiConstants.REPORT_CODE_302)) {
                    //例均住院费用
                    reportListVo.setHosExpensesAv(reportListVo.getTotalAmount().divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4));
                }
                if (needList.contains(BusiConstants.REPORT_CODE_306)) {
                    //例均统筹收入变化
                    reportListVo.setPoolOfIncomeChangeAv(reportListVo.getPoolOfIncomeChange().divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4));
                }
                if (needList.contains(BusiConstants.REPORT_CODE_402)) {
                    //例均平均住院日 (标准）
                    reportListVo.setHospDayAv((reportListVo.getHospDayAvSum().divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4)));
                }
                if (needList.contains(BusiConstants.REPORT_CODE_401) || needList.contains(BusiConstants.REPORT_CODE_407)) {
                    //例均平均住院日 (院内）
                    reportListVo.setHospActDayAv((reportListVo.getHospActDayAvSum().divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4)));
                }
                if (needList.contains(BusiConstants.REPORT_CODE_405)) {
                    //CMI
                    reportListVo.setCMIIndex(this.countCMI(reportListVo.getDisChargeNum(), reportListVo.getSettleRwTotal(), settleType));
                }
                if (medicalNumberAll != 0) {
                    if (needList.contains(BusiConstants.REPORT_CODE_406)) {
                        //费用消耗指数
                        reportListVo.setFeeCostIndex(this.countFeeCostIndex(reportListVo.getTotalAmount(), reportListVo.getPayLevelSum(), medicalNumberAll, medicalNumber));
                    }
                    if (needList.contains(BusiConstants.REPORT_CODE_407)) {
                        //时间消耗指数
                        reportListVo.setTimeCostIndex(this.countTimeCostIndex(reportListVo.getHospActDayAvSum(), medicalNumber, medicalNumberAll));
                    }
                }
                // 入组率  低风险组死亡率
                if (needList.contains(BusiConstants.REPORT_CODE_505)) {
                    //入组率
                    reportListVo.setEnrollmentRate(new BigDecimal(reportListVo.getInGroupNum()).divide(new BigDecimal(reportListVo.getMedicalNum()), 4, BigDecimal.ROUND_HALF_UP));
                }
                if (needList.contains(BusiConstants.REPORT_CODE_508)) {
                    if (reportListVo.getLowCaseNum() != 0) {
                        reportListVo.setLowCaseGroupDeathRate(new BigDecimal(reportListVo.getLowCaseGroupDeathNum()).divide(new BigDecimal(reportListVo.getLowCaseNum()), 4, BigDecimal.ROUND_HALF_UP));
                    }
                }
                //处理病种数
                if (needList.contains(BusiConstants.REPORT_CODE_507)) {
                    Set<String> groupCodeList = reportListVo.getGroupCodeList();
                    int groupListSize = groupCodeList.size();
                    reportListVo.setDiseaseNum(groupListSize);
                }

            }
        }
        return map;
    }

    /*传入信息*/
    private void dealReportListVo(ReportListPo reportListPo, ReportListVo reportListVo, List<String> needList) {
        reportListVo.setMedicalNum(reportListVo.getMedicalNum() + 1);
        if (needList.contains(BusiConstants.REPORT_CODE_501) || needList.contains(BusiConstants.REPORT_CODE_405))
            if ("1".equals(reportListPo.getIsDischarge())) {
                reportListVo.setDisChargeNum(reportListVo.getDisChargeNum() + 1);
            }
        if (needList.contains(BusiConstants.REPORT_CODE_201)) {
            BigDecimal levelRw = reportListPo.getLevelRw();
            if (levelRw != null) {
                reportListVo.setLevelRw(reportListVo.getLevelRw().add(levelRw));
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_202)) {
            BigDecimal settleRw = reportListPo.getSettleRw();
            if (settleRw != null) {
                reportListVo.setSettleRw(reportListVo.getSettleRw().add(settleRw));
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_203) || needList.contains(BusiConstants.REPORT_CODE_406)) {
            BigDecimal payLevel = reportListPo.getPayLevel();
            if (payLevel != null) {
                reportListVo.setPayLevel(reportListVo.getPayLevel().add(payLevel));
                reportListVo.setPayLevelSum(reportListVo.getPayLevelSum().add(payLevel));
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_204)) {
            BigDecimal settleLevel = reportListPo.getSettleLevel();
            if (settleLevel != null) {
                reportListVo.setSettleLevel(reportListVo.getSettleLevel().add(settleLevel));
            }
        }

        if (needList.contains(BusiConstants.REPORT_CODE_301) || needList.contains(BusiConstants.REPORT_CODE_402) || needList.contains(BusiConstants.REPORT_CODE_406)) {
            BigDecimal totalAmount = reportListPo.getTotalAmount();
            if (totalAmount != null) {
                reportListVo.setTotalAmount(reportListVo.getTotalAmount().add(totalAmount));
            }
        }

        if (needList.contains(BusiConstants.REPORT_CODE_303)) {
            BigDecimal oldPoolOfIncome = reportListPo.getOldPoolOfIncome();
            if (oldPoolOfIncome != null) {
                reportListVo.setOldPoolOfIncome(reportListVo.getOldPoolOfIncome().add(oldPoolOfIncome));
            }

        }
        if (needList.contains(BusiConstants.REPORT_CODE_304)) {
            BigDecimal groupPoolOfIncome = reportListPo.getGroupPoolOfIncome();
            if (groupPoolOfIncome != null) {
                reportListVo.setGroupPlanAsWholeAmount(reportListVo.getGroupPlanAsWholeAmount().add(groupPoolOfIncome));
            }

        }
        if (needList.contains(BusiConstants.REPORT_CODE_305) || needList.contains(BusiConstants.REPORT_CODE_306)) {
            BigDecimal poolOfIncomeChange = reportListPo.getPoolOfIncomeChange();
            if (poolOfIncomeChange != null) {
                reportListVo.setPoolOfIncomeChange(reportListVo.getPoolOfIncomeChange().add(poolOfIncomeChange));
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_401) || needList.contains(BusiConstants.REPORT_CODE_407)) {
            BigDecimal hospitalTime = reportListPo.getHospitalTime();
            if (hospitalTime != null) {
                reportListVo.setHospActDayAvSum((reportListVo.getHospActDayAvSum().add(hospitalTime)));
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_402)) {
            BigDecimal hospDayAv = reportListPo.getHospDayAv();
            if (hospDayAv != null) {
                reportListVo.setHospDayAvSum(reportListVo.getHospDayAvSum().add(hospDayAv));
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_403)) {
            BigDecimal levelRw = reportListPo.getLevelRw();
            if (levelRw != null) {
                reportListVo.setLevelRwTotal(reportListVo.getLevelRwTotal().add(levelRw));
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_404) || needList.contains(BusiConstants.REPORT_CODE_405)) {
            BigDecimal settleRw = reportListPo.getSettleRw();
            if (settleRw != null) {
                reportListVo.setSettleRwTotal(reportListVo.getSettleRwTotal().add(settleRw));
            }
        }
        // 处理diagType
        this.dealReportDiagType(reportListPo, reportListVo, needList);
        // 入组病例数 未入组病例数  排除组病例数 病种数
        if (needList.contains(BusiConstants.REPORT_CODE_503) || needList.contains(BusiConstants.REPORT_CODE_505)) {
            String groupDiseCode = reportListPo.getGroupDiseCode();
            if (groupDiseCode != null) {
                reportListVo.setInGroupNum(reportListVo.getInGroupNum() + 1);
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_504)) {
            String groupDiseCode = reportListPo.getGroupDiseCode();
            if (groupDiseCode == null) {
                reportListVo.setNotIntoGroupNum(reportListVo.getNotIntoGroupNum() + 1);
            }
        }
        if (needList.contains(BusiConstants.REPORT_CODE_507)) {
            Set<String> groupCodeList = reportListVo.getGroupCodeList();
            groupCodeList.add(reportListPo.getGroupDiseCode());
            reportListVo.setGroupCodeList(groupCodeList);
        }

        if (needList.contains(BusiConstants.REPORT_CODE_505)) {
            String dischargeOutCome = reportListPo.getDischargeOutCome();
            String diagType = reportListPo.getDiagType();
            if ("4".equals(dischargeOutCome) && BusiConstants.SETTLE_TYPE_CODE_L.equals(diagType)) {
                reportListVo.setLowCaseGroupDeathNum(reportListVo.getLowCaseGroupDeathNum() + 1);
            }
        }


    }

    /*处理多维报表分析diagType模块*/
    private void dealReportDiagType(ReportListPo reportListPo, ReportListVo reportListVo, List<String> needList) {
        String diagType = reportListPo.getDiagType();
        if (diagType != null) {
            if (needList.contains(BusiConstants.REPORT_CODE_100)) {
                if (BusiConstants.SETTLE_TYPE_CODE_H.equals(diagType)) {
                    reportListVo.setHighCaseNum(reportListVo.getHighCaseNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_101)) {
                if (BusiConstants.SETTLE_TYPE_CODE_M.equals(diagType)) {
                    reportListVo.setNormalCaseNum(reportListVo.getNormalCaseNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_102) || needList.contains(BusiConstants.REPORT_CODE_508)) {
                if (BusiConstants.SETTLE_TYPE_CODE_L.equals(diagType)) {
                    reportListVo.setLowCaseNum(reportListVo.getLowCaseNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_103)) {
                if (BusiConstants.SETTLE_TYPE_CODE_LONG.equals(diagType)) {
                    reportListVo.setLongCaseNum(reportListVo.getLongCaseNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_104)) {
                if (BusiConstants.SETTLE_TYPE_CODE_QY.equals(diagType)) {
                    reportListVo.setQyCaseNum(reportListVo.getQyCaseNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_105)) {
                if (BusiConstants.SETTLE_TYPE_GROUP_NULL.equals(diagType)) {
                    reportListVo.set_00CaseNum(reportListVo.get_00CaseNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_106)) {
                if (BusiConstants.SETTLE_TYPE_GROUP_EMPTY.equals(diagType)) {
                    reportListVo.setEmptyNum(reportListVo.getEmptyNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_107)) {
                if (BusiConstants.SETTLE_TYPE_GROUP_INNOVATE.equals(diagType)) {
                    reportListVo.setInnovateCaseNum(reportListVo.getInnovateCaseNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_108)) {
                if (BusiConstants.SETTLE_TYPE_GROUP_ACTUAL_PAY.equals(diagType)) {
                    reportListVo.setActualCaseNum(reportListVo.getActualCaseNum() + 1);
                }
            }
            if (needList.contains(BusiConstants.REPORT_CODE_109)) {
                if (BusiConstants.SETTLE_TYPE_GROUP_NOTHING.equals(diagType)) {
                    reportListVo.setProblemCaseNum(reportListVo.getProblemCaseNum() + 1);
                }
            }
            //todo 排除组病例数错误
            if (needList.contains(BusiConstants.REPORT_CODE_509)) {
                if (BusiConstants.SETTLE_TYPE_GROUP_NOTHING.equals(diagType)) {
                    reportListVo.setExcludeNum(reportListVo.getExcludeNum() + 1);
                }
            }
        }
    }

    /*初始化ReportListVo*/
    private ReportListVo getReportListVo(List<String> needList) {
        ReportListVo reportListVo = new ReportListVo();
        reportListVo.setLevelRw(new BigDecimal(0));
        reportListVo.setSettleRw(new BigDecimal(0));
        reportListVo.setPayLevel(new BigDecimal(0));
        reportListVo.setSettleLevel(new BigDecimal(0));
        reportListVo.setTotalAmount(new BigDecimal(0));
        reportListVo.setHosExpensesAv(new BigDecimal(0));
        reportListVo.setOldPoolOfIncome(new BigDecimal(0));
        reportListVo.setGroupPlanAsWholeAmount(new BigDecimal(0));
        reportListVo.setPoolOfIncomeChange(new BigDecimal(0));
        reportListVo.setPoolOfIncomeChangeAv(new BigDecimal(0));
        reportListVo.setHospDayAvSum(new BigDecimal(0));
        reportListVo.setHospDayAv(new BigDecimal(0));
        reportListVo.setLevelRwTotal(new BigDecimal(0));
        reportListVo.setSettleRwTotal(new BigDecimal(0));
        reportListVo.setCMIIndex(new BigDecimal(0));
        reportListVo.setFeeCostIndex(new BigDecimal(0));
        reportListVo.setTimeCostIndex(new BigDecimal(0));
        reportListVo.setPayLevelSum(new BigDecimal(0));
        reportListVo.setHospActDayAvSum(new BigDecimal(0));
        //diagType部分
        reportListVo.setHighCaseNum(0);
        reportListVo.setNormalCaseNum(0);
        reportListVo.setLowCaseNum(0);
        reportListVo.setLongCaseNum(0);
        reportListVo.setQyCaseNum(0);
        reportListVo.set_00CaseNum(0);
        reportListVo.setEmptyNum(0);
        reportListVo.setInnovateCaseNum(0);
        reportListVo.setActualCaseNum(0);
        reportListVo.setProblemCaseNum(0);
        reportListVo.setNotIntoGroupNum(0);
        //自定义列表部分
        reportListVo.setMedicalNum(0);
        reportListVo.setDisChargeNum(0);
        reportListVo.setInGroupNum(0);
        reportListVo.setNormalCaseNum(0);
        reportListVo.setEnrollmentRate(new BigDecimal(0));
        reportListVo.setDiseaseNum(0);
        reportListVo.setLowCaseGroupDeathRate(new BigDecimal(0));
        reportListVo.setExcludeNum(0);
        reportListVo.setLowCaseGroupDeathNum(0);
        Set<String> groupCodeList = new HashSet<>();
        reportListVo.setGroupCodeList(groupCodeList);
        return reportListVo;
    }

    /*获取所有需要的指标名称*/
    private Map<String, List<String>> dealReportSplitToList(String key) {
        Map<String, List<String>> resultMap = new HashMap<>();
        List<String> strs = new ArrayList<>();
        this.addSplitToList(strs, key);
        //分类 占比、同比、环比
        List<String> mySelfList = new ArrayList<>();
        List<String> momList = new ArrayList<>();
        List<String> yoyList = new ArrayList<>();
        List<String> proList = new ArrayList<>();
        Iterator<String> iterator = strs.iterator();
        while (iterator.hasNext()) {
            String s = iterator.next();
            String reportType = s.substring(s.length() - 1);
            String reportCode = s.substring(0, 3);
            //处理进入对应集合
            if (BusiConstants.REPORT_CODE_TYPE_MOM_PRE.equals(reportType)) {
                momList.add(reportCode);
            } else if (BusiConstants.REPORT_CODE_TYPE_YOY_PRE.equals(reportType)) {
                yoyList.add(reportCode);
            } else if (BusiConstants.REPORT_CODE_TYPE_PROPORTION.equals(reportType)) {
                proList.add(reportCode);
            } else if (BusiConstants.REPORT_CODE_TYPE_MYSELF.equals(reportType)) {

            }
            mySelfList.add(reportCode);
            iterator.remove();
        }
        strs.stream().distinct().collect(Collectors.toList());
        resultMap.put("MYSELF", mySelfList);
        resultMap.put("MOM", momList);
        resultMap.put("YOY", yoyList);
        resultMap.put("PRO", proList);
        return resultMap;
    }

    /*添加执行字符串进入集合*/
    private void addSplitToList(List<String> strs, String settleParam) {
        if (StringUtils.isNotEmpty(settleParam)) {
            String[] split = settleParam.split(",");
            if (split.length > 0) {
                strs.addAll(Arrays.asList(split));
            }
        }
    }


    /*处理GroupEntryDisVo同比、环比*/
    private void dealGroupEntryDisVoMoMYoY(GroupEntryDisVo groupEntryDisNowVo, GroupEntryDisVo
            groupEntryDisLastDateVo, GroupEntryDisVo groupEntryDisLastYearVo, String rangeType) {
        //出院病例总数
        Integer dischargeNumber = groupEntryDisLastDateVo.getDischargeNumber();
        if (dischargeNumber != null && dischargeNumber != 0) {
            groupEntryDisNowVo.setDischargeMoMPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getDischargeNumber() / (double) dischargeNumber));
        }
        Integer dischargeNumberYear = groupEntryDisLastYearVo.getDischargeNumber();
        if (dischargeNumberYear != null && dischargeNumberYear != 0) {
            groupEntryDisNowVo.setDischargeYoYPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getDischargeNumber() / (double) dischargeNumberYear));
        }
        //入组病例总数
        Integer normalCaseNumber = groupEntryDisLastDateVo.getNormalCaseNumber();
        if (normalCaseNumber != null && normalCaseNumber != 0) {
            groupEntryDisNowVo.setNormalCaseMoMPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getNormalCaseNumber() / (double) normalCaseNumber));

        }
        Integer normalCaseNumberYear = groupEntryDisLastYearVo.getNormalCaseNumber();
        if (normalCaseNumberYear != null && normalCaseNumberYear != 0) {
            groupEntryDisNowVo.setNormalCaseYoYPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getNormalCaseNumber() / (double) normalCaseNumberYear));
        }

        //总RW
        BigDecimal rwTotal = groupEntryDisLastDateVo.getRwTotal();
        if (rwTotal != null && rwTotal.compareTo(new BigDecimal(0)) != 0) {
            groupEntryDisNowVo.setRwTotalMoMPercentage(groupEntryDisNowVo.getRwTotal().divide(rwTotal, BigDecimal.ROUND_HALF_UP, 4).doubleValue());

        }
        BigDecimal rwTotalYear = groupEntryDisLastYearVo.getRwTotal();
        if (rwTotalYear != null && rwTotalYear.compareTo(new BigDecimal(0)) != 0) {
            groupEntryDisNowVo.setRwTotalYoYPercentage(groupEntryDisNowVo.getRwTotal().divide(rwTotalYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());

        }
        //病例组合指数（CMI）
        BigDecimal cmiIndex = groupEntryDisLastDateVo.getCMIIndex();
        if (cmiIndex != null && cmiIndex.compareTo(new BigDecimal(0)) != 0) {
            groupEntryDisNowVo.setCMIIndexMoMPercentage(groupEntryDisNowVo.getCMIIndex().divide(cmiIndex, BigDecimal.ROUND_HALF_UP, 4).doubleValue());

        }
        BigDecimal cmiIndexYear = groupEntryDisLastYearVo.getCMIIndex();
        if (cmiIndexYear != null && cmiIndexYear.compareTo(new BigDecimal(0)) != 0) {
            groupEntryDisNowVo.setCMIIndexYoYPercentage(groupEntryDisNowVo.getCMIIndex().divide(cmiIndexYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());

        }
        if ("ALL".equals(rangeType)) {
            //医保病例总数
            Integer medicalHomepageNumber = groupEntryDisLastDateVo.getMedicalHomepageNumber();
            if (medicalHomepageNumber != null && medicalHomepageNumber != 0) {
                groupEntryDisNowVo.setMedicalHomepageMoMPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getMedicalHomepageNumber() / (double) medicalHomepageNumber));
            }

            Integer medicalHomepageNumberYear = groupEntryDisLastYearVo.getMedicalHomepageNumber();
            if (medicalHomepageNumberYear != null && medicalHomepageNumberYear != 0) {
                groupEntryDisNowVo.setMedicalHomepageYoYPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getMedicalHomepageNumber() / (double) medicalHomepageNumberYear));
            }
            //入组率
            BigDecimal enrollmentRate = groupEntryDisLastDateVo.getEnrollmentRate();
            if (enrollmentRate != null && enrollmentRate.compareTo(new BigDecimal(0)) != 0) {
                groupEntryDisNowVo.setEnrollmentMoMPercentage(groupEntryDisNowVo.getEnrollmentRate().divide(enrollmentRate, BigDecimal.ROUND_HALF_UP, 4).doubleValue());

            }
            BigDecimal enrollmentRateYear = groupEntryDisLastYearVo.getEnrollmentRate();
            if (enrollmentRateYear != null && enrollmentRateYear.compareTo(new BigDecimal(0)) != 0) {
                groupEntryDisNowVo.setEnrollmentYoYPercentage(groupEntryDisNowVo.getEnrollmentRate().divide(enrollmentRateYear, BigDecimal.ROUND_HALF_UP, 4).doubleValue());

            }
            //00&QY组病例总数
            Integer qyAnd00Number = groupEntryDisLastDateVo.getQYAnd00Number();
            if (qyAnd00Number != null && qyAnd00Number != 0) {
                groupEntryDisNowVo.setQYAnd00MoMPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getQYAnd00Number() / (double) qyAnd00Number));

            }
            Integer qyAnd00NumberYear = groupEntryDisLastYearVo.getQYAnd00Number();
            if (qyAnd00NumberYear != null && qyAnd00NumberYear != 0) {
                groupEntryDisNowVo.setQYAnd00YoYPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getQYAnd00Number() / (double) qyAnd00NumberYear));

            }
            //按项目支付部分病例总数
            Integer groupActualNumber = groupEntryDisLastDateVo.getGroupActualNumber();
            if (groupActualNumber != null && groupActualNumber != 0) {
                groupEntryDisNowVo.setGroupActualMoMPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getGroupActualNumber() / (double) groupActualNumber));

            }
            Integer groupActualNumberYear = groupEntryDisLastYearVo.getGroupActualNumber();
            if (groupActualNumberYear != null && groupActualNumberYear != 0) {
                groupEntryDisNowVo.setGroupActualYoYPercentage(NumberUtils.getFormatDouble(groupEntryDisNowVo.getGroupActualNumber() / (double) groupActualNumberYear));
            }

        }
    }

    /*获取不同时期的GroupEntryDisVo*/
    private GroupEntryDisVo getGroupEntryDisVoByDate(String deptCode, String doctorGroupCode, String
            doctorCode, String unusualFlag, String date, String dateName, String dateType, String settleType, String
                                                             firstLevelCode, String secondLevelCode, String thirdLevelCode, String rangeType) {
        GroupEntryDisVo groupEntryDisVo = new GroupEntryDisVo();
        List<String> dateByRange = com.org.dsmms.busi.utils.DateUtils.getDateByRange(date, dateType);
        List<GroupEntryDisPo> groupEntryDisPos = new ArrayList<>();
        if ("DIP".equals(settleType)) {
            groupEntryDisPos = medicalHomePageMapper.selectGroupEntryDisDip(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else if ("DRG".equals(settleType)) {
            if (StringUtils.isNotEmpty(firstLevelCode)) {
                firstLevelCode = firstLevelCode.substring(firstLevelCode.length() - 1);
            }
            groupEntryDisPos = medicalHomePageMapper.selectGroupEntryDisDrg(deptCode, doctorGroupCode, doctorCode, unusualFlag, firstLevelCode, secondLevelCode, thirdLevelCode, dateByRange.get(0), dateByRange.get(1));
        } else {
            throw new RuntimeException("结算方式类型错误");
        }
        int dischargeNumber = 0;
        BigDecimal rwTotal = new BigDecimal(0);
        BigDecimal rwTotalSe = new BigDecimal(0);
        Integer QYAnd00Number = 0;
        Integer actualNumber = 0;
        int intoGroupNumber = 0;
        int medicalNumber = 0;
        for (GroupEntryDisPo groupEntry : groupEntryDisPos) {
            if (groupEntry.getGroupDiseCode() != null) {
                medicalNumber++;
            }
            if ("1".equals(groupEntry.getIsDischarge()) && groupEntry.getGroupDiseCode() != null) {
                dischargeNumber++;
            }
            if (StringUtils.isNotEmpty(groupEntry.getGroupDiseCode())) {
                intoGroupNumber++;
            }
            if (!ObjectUtils.isEmpty(groupEntry.getLevelRw())) {
                rwTotal = rwTotal.add(groupEntry.getLevelRw());
            }
            if (!ObjectUtils.isEmpty(groupEntry.getSettleRw())) {
                rwTotalSe = rwTotalSe.add(groupEntry.getSettleRw());
            }
            if ("ALL".equals(rangeType)) {
                if (BusiConstants.SETTLE_TYPE_GROUP_NULL.equals(groupEntry.getDiagType()) || BusiConstants.SETTLE_TYPE_CODE_QY.equals(groupEntry.getDiagType())) {
                    QYAnd00Number++;
                }
                if ("actualPay".equals(groupEntry.getDiagType())) {
                    actualNumber++;
                }
            }
        }
        groupEntryDisVo.setDischargeNumber(dischargeNumber);
        groupEntryDisVo.setMedicalHomepageNumber(medicalNumber);
        groupEntryDisVo.setNormalCaseNumber(intoGroupNumber);
        groupEntryDisVo.setRwTotal(rwTotal);
        groupEntryDisVo.setQYAnd00Number(QYAnd00Number);
        groupEntryDisVo.setGroupActualNumber(actualNumber);
        //计算CMI
        BigDecimal CMIIndex = this.countCMI(dischargeNumber, rwTotalSe, settleType);
        groupEntryDisVo.setCMIIndex(CMIIndex);
        //计算入组率
        if ("ALL".equals(rangeType)) {
            if (medicalNumber != 0) {
                BigDecimal enrollmentRate = new BigDecimal(intoGroupNumber).divide(new BigDecimal(medicalNumber), BigDecimal.ROUND_HALF_UP, 4);
                groupEntryDisVo.setEnrollmentRate(enrollmentRate);
            }
        }
        return groupEntryDisVo;
    }

    /*计算CMI*/
    private BigDecimal countCMI(int dischargeNumber, BigDecimal rwTotal, String settleType) {
        if (dischargeNumber != 0) {
            if ("DIP".equals(settleType)) {
                dischargeNumber = dischargeNumber * 100;
            }
            BigDecimal CMIIndex = rwTotal.divide(new BigDecimal(dischargeNumber), 4, BigDecimal.ROUND_HALF_UP);
            return CMIIndex;
        }
        return null;
    }

    @Transactional(propagation = Propagation.REQUIRED, rollbackFor = RuntimeException.class)
    public void deleteSettleOther(InvokeOtherInformation invokeOtherInformation) {
        String admissionNo = invokeOtherInformation.getAdmissionNo();
        //新生儿信息
        mdedrecordsBabyInfoService.deleteMdedrecordsBabyInfoByAdmissionNo(admissionNo);
        //ICU重症信息
        mdedrecordsIcuService.deleteMdedrecordsIcuByAdmissionNo(admissionNo);
        //血液信息
        mdedrecordsBooldService.deleteMdedrecordsBooldByAdmissionNo(admissionNo);
        //病案首页颅脑损伤患者昏迷时间对象
        mdedrecordsBrainInjuryService.deleteMdedrecordsBrainInjuryByAdmissionNo(admissionNo);
        //离院信息
        mdedrecordsDischargeService.deleteMdedrecordsDischargeByAdmissionNo(admissionNo);
        //病案首页护理天数信息对象
        mdedrecordsNursingDayService.deleteMdedrecordsNursingDayByAdmissionNo(admissionNo);
        //病案首页呼吸机使用时间对象
        mdedrecordsVentService.deleteMdedrecordsVentByAdmissionNo(admissionNo);
        //病案首页住院相关信息对象
        medrecordInhospInfoService.deleteMedrecordInhospInfoByAdmissionNo(admissionNo);
        //病案首页医生信息对象
        medrecordDoctorInfoService.deleteMedrecordDoctorInfoByAdmissionNo(admissionNo);
        //病案首页质控信息对象
        medrecordQualityService.deleteMedrecordQualityByAdmissionNo(admissionNo);
    }


    /*删除重复读取的dip/drg数据*/
    private List<SettlementListCompreVo> removeSettlementList
    (List<SettlementListCompreVo> settlementListCompreVosDip, List<SettlementListCompreVo> settlementListCompreVosDrg) {
        Map<String, SettlementListCompreVo> compreVoMap = new ConcurrentHashMap<>();
        for (SettlementListCompreVo compreVoDrg : settlementListCompreVosDrg) {
            SettlementListCompreVo settlementListCompreVo = compreVoMap.get(compreVoDrg.getAdmissionNo());
            if (settlementListCompreVo == null) {
                compreVoMap.put(compreVoDrg.getAdmissionNo(), compreVoDrg);
            }
        }
        for (SettlementListCompreVo compreVoDip : settlementListCompreVosDip) {
            SettlementListCompreVo settlementListCompreVo = compreVoMap.get(compreVoDip.getAdmissionNo());
            if (settlementListCompreVo == null) {
                compreVoMap.put(compreVoDip.getAdmissionNo(), compreVoDip);
            } else if (settlementListCompreVo.getDipCode() == null) {
                compreVoMap.put(compreVoDip.getAdmissionNo(), compreVoDip);
            }
        }
        List<SettlementListCompreVo> settlementListCompreVos = new ArrayList<>(compreVoMap.values());
        settlementListCompreVos = settlementListCompreVos.stream().sorted((x1, x2) -> {
            return (int) (x1.getMedicalHomePageId() - x2.getMedicalHomePageId());
        }).collect(Collectors.toList());
        return settlementListCompreVos;
    }

    /*删除重复读取的dip/drg数据*/
    private List<HomepageListVo> removeHomepageListVo
    (List<HomepageListVo> homepageListVosDIP, List<HomepageListVo> homepageListVosDRG) {
        Map<String, HomepageListVo> compreVoMap = new HashMap<>();
        for (HomepageListVo compreVoDrg : homepageListVosDIP) {
//            if (compreVoDrg.getGroupDiseCode() != null) {
            compreVoMap.put(compreVoDrg.getAdmissionNo(), compreVoDrg);
//            }
        }
        for (HomepageListVo compreVoDrg : homepageListVosDRG) {
            if (compreVoDrg.getGroupDiseCode() != null) {
                compreVoMap.put(compreVoDrg.getAdmissionNo(), compreVoDrg);
            }
        }
        List<HomepageListVo> homepageListVos = new ArrayList<>(compreVoMap.values());
        homepageListVos = homepageListVos.stream().sorted((x1, x2) -> {
            return (int) (x1.getMedicalHomePageId() - x2.getMedicalHomePageId());
        }).collect(Collectors.toList());
        return homepageListVos;
    }

    /*当dip和drg发生冲突的处理*/
    private List<HomepageCompreVo> removeHomepageCompre
    (List<HomepageCompreVo> compreVoDips, List<HomepageCompreVo> compreVoDrgs) {
        Map<String, HomepageCompreVo> compreVoMap = new HashMap<>();
        for (HomepageCompreVo compreVoDrg : compreVoDrgs) {
            if (compreVoDrg.getDipDiseCode() != null) {
                compreVoMap.put(compreVoDrg.getAdmissionNo(), compreVoDrg);
            }
        }
        for (HomepageCompreVo compreVoDip : compreVoDips) {
            if (compreVoDip.getDipDiseCode() != null) {
                compreVoMap.put(compreVoDip.getAdmissionNo(), compreVoDip);
            }
        }
        return new ArrayList<HomepageCompreVo>(compreVoMap.values());
    }

    //去除审核用费用项对基础信息的影响
    private List<ListFee> removeOtherFee(List<ListFee> listFees) {
//        Set<String> feeCode = BusiConstants.FEE_ITEM_INFO_CHRGITM_TYPE_REL.keySet();
//        List<String> containCode = new ArrayList<>(feeCode);
//        Set<String> strings = BusiConstants.FEE_PLAN_SETTL_REL.keySet();
//        containCode.addAll(strings);

        Set<String> containCode = BusiConstants.FEE_TYPE_ITEM_ID_NAMES_KC22.keySet();
        Iterator<ListFee> iterator = listFees.iterator();
        while (iterator.hasNext()) {
            ListFee next = iterator.next();
            if (containCode.contains(next.getItemId())) {
                iterator.remove();
            }
        }
        return listFees;
    }

    //生成脱敏用XXX号
    private String GenerateXSign(String type, Integer size) {
        StringBuilder str = new StringBuilder();
        if ("name".equals(type)) {
            for (int i = 1; i < size; i++) {
                str.append("X");
            }
            return String.valueOf(str);
        } else if ("addr".equals(type)) {
            for (int i = 3; i < size; i++) {
                str.append("X");
            }
            return String.valueOf(str);
        } else if ("phone".equals(type)) {
            return "XXXX";
        } else {
            return "";
        }
    }

    @Override
    public HomepageListDetailBasicsVoExc exceptRemarkBasicsHomepageDetailVo(HomepageListDetailBasicsVo
                                                                                    homepageListDetailVo) {
        HomepageListDetailBasicsVoExc homepageListDetailVoExc = new HomepageListDetailBasicsVoExc();
        BeanUtils.copyProperties(homepageListDetailVo, homepageListDetailVoExc);
        //收费信息
        List<ListFeeVoExc> listFeeVoExcs = new ArrayList<>();
        if (homepageListDetailVo.getListFees().size() > 0) {
            for (ListFeeVo listFeeVo : homepageListDetailVo.getListFees()) {
                ListFeeVoExc listFeeVoExc = new ListFeeVoExc();
                BeanUtils.copyProperties(listFeeVo, listFeeVoExc);
//                ListFeeExt listFeeExt = listFeeVo.getListFeeExt();
//                ListFeeExtExc listFeeExtExc = new ListFeeExtExc();
//                if (listFeeExt != null) {
//                    BeanUtils.copyProperties(listFeeExt, listFeeExtExc);
//                }
//                listFeeVoExc.setListFeeExt(listFeeExtExc);
                listFeeVoExcs.add(listFeeVoExc);
            }
        }
        homepageListDetailVoExc.setListFees(listFeeVoExcs);
        //基金信息

        //手术列表
        List<ListOperationVoExc1> listOperations = homepageListDetailVo.getListOperations();
        if (listOperations != null) {
            homepageListDetailVo.setListOperations(listOperations);
        }


        // 病案首页诊断扩展信息
        List<HomePageDiagExtdVoExc> homepageDiagnosisExtendVoExcs = new ArrayList<>();
        if (homepageListDetailVo.getHomePageDiagExtdVos() != null && homepageListDetailVo.getHomePageDiagExtdVos().size() > 0) {
            for (HomePageDiagExtdVo homePageDiagExtdVo : homepageListDetailVo.getHomePageDiagExtdVos()) {
                HomePageDiagExtdVoExc homePageDiagExtdVoExc = new HomePageDiagExtdVoExc();
                BeanUtils.copyProperties(homePageDiagExtdVo, homePageDiagExtdVoExc);
                homepageDiagnosisExtendVoExcs.add(homePageDiagExtdVoExc);
            }
        }
        homepageListDetailVoExc.setHomePageDiagExtdVos(homepageDiagnosisExtendVoExcs);
        //记录患者基本信息
        PatientInfoExc patientInfoExc = new PatientInfoExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getPatientInfo())) {
            BeanUtils.copyProperties(homepageListDetailVo.getPatientInfo(), patientInfoExc);
        }
        homepageListDetailVoExc.setPatientInfo(patientInfoExc);

        //记录就诊信息
        VisitInfoExc visitInfoExc = new VisitInfoExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getVisitInfo())) {
            BeanUtils.copyProperties(homepageListDetailVo.getVisitInfo(), visitInfoExc);
        }
        homepageListDetailVoExc.setVisitInfo(visitInfoExc);
        // 病案首页诊断信息对象
        HomepageDiagnosisExc homepageDiagnosisExc = new HomepageDiagnosisExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getHomepageDiagnosis())) {
            BeanUtils.copyProperties(homepageListDetailVo.getHomepageDiagnosis(), homepageDiagnosisExc);
        }
        homepageListDetailVoExc.setHomepageDiagnosis(homepageDiagnosisExc);
        //医生信息部分
        List<MedrecordDoctorInfoExc> medrecordDoctorInfoExces = new ArrayList<>();
        if (!ListUtil.isListEmpty(homepageListDetailVo.getMedrecordDoctorInfo())) {
            for (MedrecordDoctorInfo medrecordDoctorInfo : homepageListDetailVo.getMedrecordDoctorInfo()) {
                MedrecordDoctorInfoExc medrecordDoctorInfoExc = new MedrecordDoctorInfoExc();
                BeanUtils.copyProperties(medrecordDoctorInfo, medrecordDoctorInfoExc);
                medrecordDoctorInfoExces.add(medrecordDoctorInfoExc);
            }
        }
        homepageListDetailVoExc.setMedrecordDoctorInfo(medrecordDoctorInfoExces);
        //质控信息部分
        MedrecordQualityExc medrecordQualityExc = new MedrecordQualityExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getMedrecordQuality())) {
            BeanUtils.copyProperties(homepageListDetailVo.getMedrecordQuality(), medrecordQualityExc);
        }
        homepageListDetailVoExc.setMedrecordQuality(medrecordQualityExc);
        //住院信息
        MedrecordInhospInfoExc medrecordInhospInfoExc = new MedrecordInhospInfoExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getMedrecordInhospInfo())) {
            BeanUtils.copyProperties(homepageListDetailVo.getMedrecordInhospInfo(), medrecordInhospInfoExc);
        }
        homepageListDetailVoExc.setMedrecordInhospInfo(medrecordInhospInfoExc);

        //iCU对象
        List<MdedrecordsIcuExc> mdedrecordsIcuExcs = new ArrayList<>();
        if (homepageListDetailVo.getMdedrecordsIcus() != null && homepageListDetailVo.getMdedrecordsIcus().size() > 0) {
            for (MdedrecordsIcu mdedrecordsIcu : homepageListDetailVo.getMdedrecordsIcus()) {
                MdedrecordsIcuExc mdedrecordsIcuExc = new MdedrecordsIcuExc();
                BeanUtils.copyProperties(mdedrecordsIcu, mdedrecordsIcuExc);
                mdedrecordsIcuExcs.add(mdedrecordsIcuExc);
            }
        }
        homepageListDetailVoExc.setMdedrecordsIcus(mdedrecordsIcuExcs);
        //病案首页新生儿信息
        MdedrecordsBabyInfoExc mdedrecordsBabyInfoExc = new MdedrecordsBabyInfoExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getMdedrecordsBabyInfo())) {
            BeanUtils.copyProperties(homepageListDetailVo.getMdedrecordsBabyInfo(), mdedrecordsBabyInfoExc);
        }
        homepageListDetailVoExc.setMdedrecordsBabyInfo(mdedrecordsBabyInfoExc);
        //病案首页颅脑昏迷时间表
        MdedrecordsBrainInjuryExc mdedrecordsBrainInjuryExc = new MdedrecordsBrainInjuryExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getMdedrecordsBrainInjury())) {
            BeanUtils.copyProperties(homepageListDetailVo.getMdedrecordsBrainInjury(), mdedrecordsBrainInjuryExc);
        }
        homepageListDetailVoExc.setMdedrecordsBrainInjury(mdedrecordsBrainInjuryExc);
        //护理天数
        MdedrecordsNursingDayExc mdedrecordsNursingDayExc = new MdedrecordsNursingDayExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getMdedrecordsNursingDay())) {
            BeanUtils.copyProperties(homepageListDetailVo.getMdedrecordsNursingDay(), mdedrecordsNursingDayExc);
        }
        homepageListDetailVoExc.setMdedrecordsNursingDay(mdedrecordsNursingDayExc);
        //离院信息
        MdedrecordsDischargeExc mdedrecordsDischargeExc = new MdedrecordsDischargeExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getMdedrecordsDischarge())) {
            BeanUtils.copyProperties(homepageListDetailVo.getMdedrecordsDischarge(), mdedrecordsDischargeExc);
        }
        homepageListDetailVoExc.setMdedrecordsDischarge(mdedrecordsDischargeExc);
        //呼吸机使用
        MdedrecordsVentExc mdedrecordsVentExc = new MdedrecordsVentExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getMdedrecordsVent())) {
            BeanUtils.copyProperties(homepageListDetailVo.getMdedrecordsVent(), mdedrecordsVentExc);
        }
        homepageListDetailVoExc.setMdedrecordsVent(mdedrecordsVentExc);
        //血液对象
        MdedrecordsBooldExc mdedrecordsBooldExc = new MdedrecordsBooldExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getMdedrecordsBoold())) {
            BeanUtils.copyProperties(homepageListDetailVo.getMdedrecordsBoold(), mdedrecordsBooldExc);
        }
        homepageListDetailVoExc.setMdedrecordsBoold(mdedrecordsBooldExc);
        return homepageListDetailVoExc;
    }

    @Override
    @Transactional
    public void updateHomepageDetail(HomepageListDetailBasicsVo homepageListDetailVo) {
        //修改主单
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        BeanUtils.copyProperties(homepageListDetailVo, medicalHomePage);
        this.checkMedicalHomePage(medicalHomePage);

//        //修改费用信息
//        List<ListFeeVo> listFees = settlementListDetailVo.getListFees();
//        //1.删除原有信息
//        if (listFees != null) {
//            listFeeService.deleteListFeeByAdmission(medicalHomePage.getAdmissionNo());
//            listFeeExtService.deleteListFeeExtByAdmission(medicalHomePage.getAdmissionNo());
//            // 2.添加最新信息
//            for (ListFee listFee : listFees) {
//                listFeeService.insertListFee(listFee);
//                if (listFee.getListFeeExt() != null)
//                    listFeeExtService.insertListFeeExt(listFee.getListFeeExt());
//            }
//        }
        //修改手术信息
        List<ListOperationVoExc1> listOperations = homepageListDetailVo.getListOperations();
        if (listOperations != null) {
            //1.删除原有手术信息
            listOperationService.deleteListOperationByAdmissionNo(medicalHomePage.getAdmissionNo());
            listOperationDetailService.deleteListOperationDetailByAdmissionNo(medicalHomePage.getAdmissionNo());
            //2.添加对应手术信息
            int operSort = 0;
            this.dealMainOperCount(listOperations);
            for (ListOperationVoExc1 listOperationVoExc1 : listOperations) {
                ListOperation listOperation = new ListOperation();
                listOperationVoExc1.setListOperationId(null);
                BeanUtils.copyProperties(listOperationVoExc1, listOperation);
                //校验手术信息
                //去除自动添加的id
                listOperation.setAdmissionNo(medicalHomePage.getAdmissionNo());
                listOperationService.checklistOperation(listOperation);
                listOperationService.insertListOperation(listOperation);
                ListOperationDetail listOperationDetail = new ListOperationDetail();
                BeanUtils.copyProperties(listOperationVoExc1, listOperationDetail);
                listOperationDetail.setListOperationId(listOperation.getListOperationId());
                //校验手术明细信息
                listOperationDetailService.checkListOperationDetail(listOperationDetail);
                listOperationDetail.setAdmissionNo(medicalHomePage.getAdmissionNo());
                operSort++;
                //校验手术明细信息
                listOperationDetail.setListOperationId(listOperation.getListOperationId());
                listOperationDetail.setOperationNo(String.valueOf(operSort));
                listOperationDetailService.insertListOperationDetail(listOperationDetail);

            }
        }
        //修改病案扩展信息
        List<HomePageDiagExtdVo> homePageDiagExtdVos = homepageListDetailVo.getHomePageDiagExtdVos();
        this.saveOutPatientHomepageUse(homePageDiagExtdVos, homepageListDetailVo);
        homepageDiagnosisesService.updateHomepageDiagnosisesVo(homePageDiagExtdVos, medicalHomePage);

        Boolean isHomePageNull = this.isObjectNull(medicalHomePage, "medicalHomepage");
        if (!isHomePageNull) {
            int i = medicalHomePageMapper.updateMedicalHomePage(medicalHomePage);
        }
        //修改基本信息
        PatientInfo patientInfo = homepageListDetailVo.getPatientInfo();
        if (patientInfo != null) {
            MedicalHomePage medicalHomePagePatientUse = medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(medicalHomePage.getMedicalHomePageId());
            patientInfo.setPatientId(medicalHomePagePatientUse.getPatientId());
            patientInfoService.checkPathentInfo(patientInfo);
            Boolean isPatientInfoNull = this.isObjectNull(patientInfo, "patientInfo");
            if (!isPatientInfoNull) {
                patientInfoService.updatePatientInfoByPatientId(patientInfo);
            }
        }
        //入院诊断说明部分
        HomepageDiagnosis homepageDiagnosis = homepageListDetailVo.getHomepageDiagnosis();
        if (homepageDiagnosis != null) {
            homepageDiagnosis.setAdmissionNo(homepageListDetailVo.getAdmissionNo());
            homepageDiagnosis.setUpdateDate(new Date());
            homepageDiagnosisService.updateHomepageDiagnosisByAdmission(homepageDiagnosis);
        }
        //医生信息部分
        List<MedrecordDoctorInfo> medrecordDoctorInfos = homepageListDetailVo.getMedrecordDoctorInfo();
        if (medrecordDoctorInfos != null) {
            for (MedrecordDoctorInfo medrecordDoctorInfo : medrecordDoctorInfos) {
                medrecordDoctorInfo.setMedicalHomePageId(homepageListDetailVo.getMedicalHomePageId());
                medrecordDoctorInfo.setUpdateDate(new Date());
                medrecordDoctorInfoService.updateMedrecordDoctorInfoByHomepageId(medrecordDoctorInfo);
            }
        }
        //质控信息部分
        MedrecordQuality medrecordQuality = homepageListDetailVo.getMedrecordQuality();
        if (medrecordQuality != null) {
            medrecordQuality.setMedicalHomePageId(homepageListDetailVo.getMedicalHomePageId());
            medrecordQuality.setUpdateDate(new Date());
            medrecordQualityService.updatemedrecordQualityByHomepageId(medrecordQuality);
        }

//        //修改icu对象
//        List<MdedrecordsIcu> mdedrecordsIcus = settlementListDetailVo.getMdedrecordsIcus();
//        if (mdedrecordsIcus != null) {
//            //删除原有icu对象
//            mdedrecordsIcuService.deleteMdedrecordsIcuByMedicalHomePageId(medicalHomePage.getMedicalHomePageId());
//            //添加最新icu对象
//            for (MdedrecordsIcu mdedrecordsIcu : mdedrecordsIcus) {
//                mdedrecordsIcuService.insertMdedrecordsIcu(mdedrecordsIcu);
//            }
//        }

        //修改新生儿信息
        MdedrecordsBabyInfo mdedrecordsBabyInfo = homepageListDetailVo.getMdedrecordsBabyInfo();
        if (mdedrecordsBabyInfo != null) {
            mdedrecordsBabyInfo.setAdmissionNo(homepageListDetailVo.getAdmissionNo());
            // mdedrecordsBabyInfoService.updateMdedrecordsBabyInfo(mdedrecordsBabyInfo);
            mdedrecordsBabyInfoService.updateMdedrecordsBabyInfoByAdmission(mdedrecordsBabyInfo);
        }
//        //修改颅脑昏迷
//        MdedrecordsBrainInjury mdedrecordsBrainInjury = settlementListDetailVo.getMdedrecordsBrainInjury();
//        if (mdedrecordsBrainInjury != null)
//            mdedrecordsBrainInjuryService.updateMdedrecordsBrainInjury(mdedrecordsBrainInjury);
//        //修改护理天数
//        MdedrecordsNursingDay mdedrecordsNursingDay = settlementListDetailVo.getMdedrecordsNursingDay();
//        if (mdedrecordsNursingDay != null)
//            mdedrecordsNursingDayService.updateMdedrecordsNursingDay(mdedrecordsNursingDay);
//
//        //修改离院信息
//        MdedrecordsDischarge mdedrecordsDischarge = settlementListDetailVo.getMdedrecordsDischarge();
//        if (mdedrecordsDischarge != null)
//            mdedrecordsDischargeService.updateMdedrecordsDischarge(mdedrecordsDischarge);
//        //修改呼吸机使用
//        MdedrecordsVent mdedrecordsVent = settlementListDetailVo.getMdedrecordsVent();
//        if (mdedrecordsVent != null)
//            mdedrecordsVentService.updateMdedrecordsVent(mdedrecordsVent);
//
//        //修改血液对象
//        MdedrecordsBoold mdedrecordsBoold = settlementListDetailVo.getMdedrecordsBoold();
//        if (mdedrecordsBoold != null)
//            mdedrecordsBooldService.updateMdedrecordsBoold(mdedrecordsBoold);

        //进行质控判断
        verifBatchService.dealVerifBatch(medicalHomePage);
        //进入入组计算
        homePageDipLotInfoService.dealDipDrgResult(String.valueOf(homepageListDetailVo.getMedicalHomePageId()), homepageListDetailVo.getAdmissionNo(), BusiConstants.SYSTEM_HOMEPAGE);
    }

    /*病案首页用处理门急诊信息*/
    private void saveOutPatientHomepageUse
    (List<HomePageDiagExtdVo> homePageDiagExtdVos, HomepageListDetailBasicsVo homepageListDetailVo) {
        //查询门诊信息
        Map<String, HomepageDiagnosisExtend> map = this.queryOutPatient(homepageListDetailVo.getAdmissionNo());
        //西医(不存在添加，存在修改)
        HomepageDiagnosisExtend diagExtXY = map.get(BusiConstants.DIAGNOSIS_TYPE_A10000);
        if (ObjectUtils.isEmpty(diagExtXY)) {
            String diagnosisCodeXY = homepageListDetailVo.getDiagnosisCode();
            String diagnosisNameXY = homepageListDetailVo.getDiagnosisName();
            this.addOutPatientSingle(diagnosisCodeXY, diagnosisNameXY, homePageDiagExtdVos);
        } else {
            diagExtXY.setDiagnosisCode(homepageListDetailVo.getDiagnosisCode());
            diagExtXY.setDiagnosisName(homepageListDetailVo.getDiagnosisName());
            homepageDiagnosisExtendService.updateHomepageDiagnosisExtend(diagExtXY);
        }
    }

    public <T> Boolean isObjectNull(T t1, String type) {
        if ("medicalHomepage".equals(type)) {
            if (t1 instanceof MedicalHomePage) {
                MedicalHomePage t = (MedicalHomePage) t1;
                MedicalHomePage medicalHomePage = new MedicalHomePage();
                BeanUtils.copyProperties(t, medicalHomePage);
                medicalHomePage.setAdmissionNo(null);
                medicalHomePage.setMedicalHomePageId(null);
                return EntityUtils.checkObjAllFieldsIsNull(medicalHomePage);
            }
        }
        if ("patientInfo".equals(type)) {
            if (t1 instanceof PatientInfo) {
                PatientInfo t = (PatientInfo) t1;
                PatientInfo patientInfo = new PatientInfo();
                BeanUtils.copyProperties(t, patientInfo);
                patientInfo.setPatientId(null);
                return EntityUtils.checkObjAllFieldsIsNull(patientInfo);
            }
        }
        return false;
    }

    @Override
    public HomepageListDetailCalculateVo queryHomepageCalculateDetailByHomePageIdANDAdmissionNo(String
                                                                                                        medicalHomePageId, String admissionNo) {
        //查询主单信息
        MedicalHomePage medicalHomePage = medicalHomePageMapper.selectMedicalHomePageByMedicalHomePageId(Long.parseLong(medicalHomePageId));

        HomepageListDetailCalculateVo homepageListDetailVo = new HomepageListDetailCalculateVo();
        //添加dip信息
        HomePageDipLotInfo homePageDipLotInfo = homePageDipLotInfoMapper.selectByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        homepageListDetailVo.setHomePageDipLotInfo(homePageDipLotInfo);
        //添加DRG信息
        HomePageDrgLotInfo homePageDrgLotInfo = new HomePageDrgLotInfo();
        homePageDrgLotInfo.setMedicalHomePageId(Long.parseLong(medicalHomePageId));
        List<HomePageDrgLotInfo> homePageDrgLotInfos = homePageDrgLotInfoService.selectHomePageDrgLotInfoList(homePageDrgLotInfo);
        //复制DRG信息到DIP中
        if (homePageDipLotInfo == null) {
            if (homePageDrgLotInfos.size() > 0) {
                HomePageDrgLotInfo homePageDrgLotInfo1 = homePageDrgLotInfos.get(0);
                homePageDipLotInfo = homePageDipLotInfoService.copyDRG(homePageDrgLotInfo1);
                homepageListDetailVo.setHomePageDipLotInfo(homePageDipLotInfo);
            }
        }
        //暂时关闭 添加dip历史信息
        HomePageDipLotHis homePageDipLotHis = homePageDipLotHisService.selectByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        homepageListDetailVo.setHomePageDipLotHis(homePageDipLotHis);
        //暂时关闭 添加DRG历史信息
        HomePageDrgLotHis homePageDrgLotHis = homePageDrgLotHisService.selectByMedicalHomePageId(Long.parseLong(medicalHomePageId));
        //复制DRG信息到DIP中
        if (homePageDipLotHis == null) {
            if (!ObjectUtils.isEmpty(homePageDrgLotHis)) {
                homePageDipLotHis = homePageDipLotInfoService.copyDRGHis(homePageDrgLotHis);
                homepageListDetailVo.setHomePageDipLotHis(homePageDipLotHis);
            }
        }
        //todo 添加非编码质控信息
        VerifBatch verifBatch = new VerifBatch();
        verifBatch.setObjOtherId(admissionNo);
        List<VerifBatch> verifBatches = verifBatchService.selectVerifBatchList(verifBatch);
        if (verifBatches.size() > 0) {
            homepageListDetailVo.setVerifBatch(verifBatches.get(0));
            VerifBatchDetail verifBatchDetail = new VerifBatchDetail();
            verifBatchDetail.setVerifBatchId(verifBatches.get(0).getVerifBatchId());
            List<VerifBatchDetail> verifBatchDetails = verifBatchDetailService.selectVerifBatchDetailList(verifBatchDetail);
            homepageListDetailVo.setUnCodeVerifBatchDetails(verifBatchDetails);
        }
        //todo 添加编码质控信息
//        VerifCodeBatch verifCodeBatch = new VerifCodeBatch();
//        verifCodeBatch.setObjOtherId(admissionNo);
//        List<VerifCodeBatch> verifCodeBatches = verifCodeBatchService.selectVerifCodeBatchList(verifCodeBatch);
//        if (verifCodeBatches.size() > 0) {
//            VerifCodeBatchDetail verifCodeBatchDetail = new VerifCodeBatchDetail();
//            verifCodeBatchDetail.setVerifCodeBatchId(verifCodeBatches.get(0).getVerifCodeBatchId());
//            List<VerifCodeBatchDetail> verifCodeBatchDetails = verifCodeBatchDetailService.selectVerifCodeBatchDetailList(verifCodeBatchDetail);
//            homepageListDetailVo.setCodeVerifBatchDetails(verifCodeBatchDetails);
//        }
        //todo 添加医保智能审核
        VerifAuditBatchDetail queryAuditDetail = new VerifAuditBatchDetail();
        queryAuditDetail.setObjOtherId(admissionNo);
        List<VerifAuditBatchDetail> verifAuditBatchDetails = verifAuditBatchDetailService.selectVerifAuditBatchDetailList(queryAuditDetail);
        if (verifAuditBatchDetails.size() > 0) {
            //补偿代码，处理应合并编码提示
            this.dealA13Code(verifAuditBatchDetails);
            homepageListDetailVo.setVerifAuditBatchDetails(verifAuditBatchDetails);
        }
        if (!ObjectUtils.isEmpty(homePageDipLotInfo)) {
            //添加结算方式对象
            SettleDict settleDict = new SettleDict();
            settleDict.setSettleCode(homePageDipLotInfo.getSettCode());
            settleDict.setSettleTypeCode(homePageDipLotInfo.getDiagType());
            List<SettleDict> settleDicts = settleDictService.selectSettleDictList(settleDict);
            if (settleDicts.size() > 0) {
                homepageListDetailVo.setSettleDict(settleDicts.get(0));
            }
        }
        //计算费用比
        BigDecimal FeeRatio = homePageDipLotInfoService.calculateFeeRatio(homePageDipLotInfo);
        homepageListDetailVo.setFeeRatio(FeeRatio);
        // 暂时关闭计算旧费用比
        HomePageDipLotInfo oldFeeRatioUse = new HomePageDipLotInfo();
        if (homePageDipLotHis != null) {
            BeanUtils.copyProperties(homePageDipLotHis, oldFeeRatioUse);
            BigDecimal oldFeeRatio = homePageDipLotInfoService.calculateFeeRatio(oldFeeRatioUse);
            homepageListDetailVo.setOldFeeRatio(oldFeeRatio);
        }
        //计算实际住院日
        int actualDay = this.calculateActualDay(medicalHomePage);
        homepageListDetailVo.setActualDay(actualDay);
        //计算总费用与结算标准比值
        if (homePageDipLotInfo != null) {
            if (ObjectUtils.isEmpty(homePageDipLotInfo.getSettleLevel())) {
                homePageDipLotInfo.setSettleLevel(new BigDecimal(0));
            }
            homepageListDetailVo.setAmountSubSettle(homePageDipLotInfo.getTotalAmount().subtract(homePageDipLotInfo.getSettleLevel()));
        }

        return homepageListDetailVo;

    }

    private void dealA13Code(List<VerifAuditBatchDetail> verifAuditBatchDetails) {
        for (VerifAuditBatchDetail verifAuditBatchDetail : verifAuditBatchDetails) {
            if ("SS02A013".equals(verifAuditBatchDetail.getVerifAuditRuleDictCode())) {
                String auditMsg = verifAuditBatchDetail.getAuditMsg();
                String[] split = auditMsg.split("，");
                if (split.length >= 2) {

                    String promptMessage = verifAuditBatchDetail.getPromptMessage();
                    String auditMsgNew = split[0] + ",建议上传" + promptMessage;
                    verifAuditBatchDetail.setAuditMsg(auditMsgNew);
                }
            }
        }
    }


    @Override
    public HomepageListDetailCalculateVoExc exceptRemarkCalculateHomepageDetailVo(HomepageListDetailCalculateVo
                                                                                          homepageListDetailVo) {
        HomepageListDetailCalculateVoExc homepageListDetailVoExc = new HomepageListDetailCalculateVoExc();
        BeanUtils.copyProperties(homepageListDetailVo, homepageListDetailVoExc);
        //dip结果
//        HomePageDipLotInfoExc homePageDipLotInfoExc = new HomePageDipLotInfoExc();
//        if (!ObjectUtils.isEmpty(homepageListDetailVo.getHomePageDipLotInfo())) {
//            BeanUtils.copyProperties(homepageListDetailVo.getHomePageDipLotInfo(), homePageDipLotInfoExc);
//        }
        homepageListDetailVoExc.setHomePageDipLotInfo(homepageListDetailVo.getHomePageDipLotInfo());
        //dip历史结果
        HomePageDipLotHisExc homePageDipLotHisExc = new HomePageDipLotHisExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getHomePageDipLotHis())) {
            BeanUtils.copyProperties(homepageListDetailVo.getHomePageDipLotHis(), homePageDipLotHisExc);
        }
        homepageListDetailVoExc.setHomePageDipLotHis(homePageDipLotHisExc);
        //质控结果
        VerifBatchExc verifBatchExc = new VerifBatchExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getVerifBatch())) {
            BeanUtils.copyProperties(homepageListDetailVo.getVerifBatch(), verifBatchExc);
        }
        homepageListDetailVoExc.setVerifBatch(verifBatchExc);
        //结算方式信息
        SettleDictExc settleDictExc = new SettleDictExc();
        if (!ObjectUtils.isEmpty(homepageListDetailVo.getSettleDict())) {
            BeanUtils.copyProperties(homepageListDetailVo.getSettleDict(), settleDictExc);
        }
        homepageListDetailVoExc.setSettleDict(settleDictExc);
//        //编码问题质控结果
//        List<VerifCodeBatchDetailExc> codeVerifBatchDetailExcs = new ArrayList<>();
//        if (homepageListDetailVo.getCodeVerifBatchDetails() != null && homepageListDetailVo.getCodeVerifBatchDetails().size() > 0) {
//            for (VerifCodeBatchDetail verifCodeBatchDetail : homepageListDetailVo.getCodeVerifBatchDetails()) {
//                VerifCodeBatchDetailExc verifCodeBatchDetailExc = new VerifCodeBatchDetailExc();
//                BeanUtils.copyProperties(verifCodeBatchDetail, verifCodeBatchDetailExc);
//                codeVerifBatchDetailExcs.add(verifCodeBatchDetailExc);
//            }
//        }
//        homepageListDetailVoExc.setCodeVerifBatchDetails(codeVerifBatchDetailExcs);
        //编码问题质控结果（新）
        if (homepageListDetailVo.getVerifAuditBatchDetails() != null) {
            homepageListDetailVoExc.setVerifAuditBatchDetails(homepageListDetailVo.getVerifAuditBatchDetails());
        }
        //非编码问题质控结果
        List<VerifBatchDetailExc> unCodeVerifBatchDetailExcs = new ArrayList<>();
        if (homepageListDetailVo.getUnCodeVerifBatchDetails() != null && homepageListDetailVo.getUnCodeVerifBatchDetails().size() > 0) {
            for (VerifBatchDetail verifBatchDetail : homepageListDetailVo.getUnCodeVerifBatchDetails()) {
                VerifBatchDetailExc verifBatchDetailExc = new VerifBatchDetailExc();
                BeanUtils.copyProperties(verifBatchDetail, verifBatchDetailExc);
                unCodeVerifBatchDetailExcs.add(verifBatchDetailExc);
            }
        }
        homepageListDetailVoExc.setUnCodeVerifBatchDetails(unCodeVerifBatchDetailExcs);

        return homepageListDetailVoExc;
    }

    @Override
    public List<MedicalHomePage> selectMedicalHomePageListByMouth(String dateMouth) {

        return medicalHomePageMapper.selectMedicalHomePageListByMouth(dateMouth);
    }

    @Override
    public List<SimulatedHomepageListVo> tranHomeListVoToSimHomListVo(List<HomepageListVo> homepageCompreVos) {
        List<SimulatedHomepageListVo> simulatedHomepageListVos = new ArrayList<SimulatedHomepageListVo>();
        if (homepageCompreVos.size() > 0) {
            for (HomepageListVo homepageListVo : homepageCompreVos) {
                SimulatedHomepageListVo simulatedHomepageListVo = new SimulatedHomepageListVo();
                BeanUtils.copyProperties(homepageListVo, simulatedHomepageListVo);
                simulatedHomepageListVos.add(simulatedHomepageListVo);
            }
        }
        return simulatedHomepageListVos;
    }

    @Override
    public MedicalHomePage isMedicalHomeExist(List<MedicalHomePage> medicalHomePages, String admissionNo) {
        for (MedicalHomePage medicalHomePage : medicalHomePages) {
            if (medicalHomePage.getAdmissionNo().equals(admissionNo)
            ) {
                return medicalHomePage;
            }
        }
        return null;
    }

    @Override
    @Transactional
    public Map<String, String> dealSettleMedicalForTrans(InvokeBasicInformation invokeBasicInformation) {
        MedicalHomePage medicalHomePage = invokeBasicInformation.getMedicalHomePage();
        if (medicalHomePage != null && StringUtils.isNotEmpty(medicalHomePage.getAdmissionNo())) {
            String admissionNo = medicalHomePage.getAdmissionNo();
            MedicalHomePage qry = new MedicalHomePage();
            qry.setAdmissionNo(admissionNo);
            List<MedicalHomePage> pages = medicalHomePageMapper.selectMedicalHomePageList(qry);
            if (!ListUtil.isListEmpty(pages)) {
                for (MedicalHomePage p : pages) {
                    MedicalHomePageHis his = new MedicalHomePageHis();
                    BeanUtils.copyProperties(p, his);
                    his.setDumpDate(new Date());
                    his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                    homePageHisMapper.insertMedicalHomePageHis(his);
                    medicalHomePageMapper.deleteMedicalHomePageByMedicalHomePageId(p.getMedicalHomePageId());
                }
            }
            medicalHomePage.setMedicalHomePageId(null);
            medicalHomePageMapper.insertMedicalHomePage(medicalHomePage);
            QueryMedical qryMed = new QueryMedical();
            qryMed.setAdmissionNo(admissionNo);
            List<QueryMedical> queryMedicals = queryMedicalService.selectQueryMedicalList(qryMed);
            if (!ListUtil.isListEmpty(queryMedicals)) {
                for (QueryMedical q : queryMedicals) {
                    QueryMedicalHis his = new QueryMedicalHis();
                    BeanUtils.copyProperties(q, his);
                    his.setDumpDate(new Date());
                    his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                    qryMedHisService.insertQueryMedicalHis(his);
                    queryMedicalService.deleteQueryMedicalByQueryMedicalId(q.getQueryMedicalId());
                }
            }
            queryMedicalService.addQueryMedical(medicalHomePage);
        } else {
            throw new RuntimeException("主单信息不可为空");
        }
        PatientInfo patientInfo = invokeBasicInformation.getPatientInfo();
        if (patientInfo != null && StringUtils.isNotEmpty(patientInfo.getPatientId())) {
            String patientId = patientInfo.getPatientId();
            PatientInfo qry = new PatientInfo();
            qry.setPatientId(patientId);
            List<PatientInfo> patients = patientInfoService.selectPatientInfoList(qry);
            if (!ListUtil.isListEmpty(patients)) {
                for (PatientInfo p : patients) {
                    PatientInfoHis his = new PatientInfoHis();
                    BeanUtils.copyProperties(p, his);
                    his.setDumpDate(new Date());
                    his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                    patientHisService.insertPatientInfoHis(his);
                    patientInfoService.deletePatientInfoByPatientInfoId(p.getPatientInfoId());
                }
            }
            patientInfo.setPatientInfoId(null);
            patientInfo.setStatusCd(1000);
            patientInfoService.insertPatientInfo(patientInfo);
        }
        MdedrecordsInfo mdedrecordsInfo = invokeBasicInformation.getMdedrecordsInfo();
        if (mdedrecordsInfo != null &&  mdedrecordsInfo.getMdedrecordsInfoId() != null) {
            MdedrecordsInfo qryInfo = new MdedrecordsInfo();
            qryInfo.setVisitSn(mdedrecordsInfo.getVisitSn());
            qryInfo.setMdedrecordsInfoId(mdedrecordsInfo.getMdedrecordsInfoId());
            List<MdedrecordsInfo> mdedrecordsInfos = mdedrecordsInfoSer.selectMdedrecordsInfoList(qryInfo);
            for (MdedrecordsInfo info : ListUtil.nvlList(mdedrecordsInfos)) {
                MdedrecordsInfoHis his = new MdedrecordsInfoHis();
                BeanUtils.copyProperties(info, his);
                his.setDumpDate(new Date());
                his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                mdedrecordsInfoHisSer.insertMdedrecordsInfoHis(his);
                mdedrecordsInfoSer.deleteMdedrecordsInfoByMdedrecordsInfoId(info.getMdedrecordsInfoId());
            }
        }
        //记录报文数量
        Map<String, String> resultMap = new HashMap<>();
        resultMap.put("medicalHomepageId", String.valueOf(medicalHomePage.getMedicalHomePageId()));
        resultMap.put("admissionNo", medicalHomePage.getAdmissionNo());
        resultMap.put("patientInfoId", String.valueOf(patientInfo.getPatientInfoId()));
        resultMap.put("medicalRecordId", medicalHomePage.getMedicalRecordId());
        interLogService.dealSettleInterLog(medicalHomePage.getAdmissionNo(), resultMap.toString(), 1100);
        if (StringUtils.isNotEmpty(medicalHomePage.getAdmissionNo())) {
            sysJobBusiService.dealJobBusiForTrans(medicalHomePage.getAdmissionNo(), medicalHomePage.getMedicalHomePageId());
        }
        return resultMap;
    }

    @Override
    @Transactional
    public void dealSettleDiagOperFeeForTrans(InvokeDiagOperFeeInformation invokeDiagOperFeeInformation) {
        String admissionNo = invokeDiagOperFeeInformation.getAdmissionNo();
        HomepageDiagnosisExtend qryExtend = new HomepageDiagnosisExtend();
        qryExtend.setAdmissionNo(admissionNo);
        List<HomepageDiagnosisExtend> extendList = homepageDiagnosisExtendService.selectHomepageDiagnosisExtendList(qryExtend);
        if (!ListUtil.isListEmpty(extendList)) {
            for (HomepageDiagnosisExtend extend : extendList) {
                HomepageDiagnosisExtendHis his = new HomepageDiagnosisExtendHis();
                BeanUtils.copyProperties(extend, his);
                his.setDumpDate(new Date());
                his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                diagnosisExtendHisService.insertHomepageDiagnosisExtendHis(his);
                homepageDiagnosisExtendService.deleteHomepageDiagnosisExtendByHomepageDiagnosisExtendId(extend.getHomepageDiagnosisExtendId());
            }
        }
        HomepageDiagnosises qryDiagnosises = new HomepageDiagnosises();
        qryDiagnosises.setAdmissionNo(admissionNo);
        List<HomepageDiagnosises> diagnosises = homepageDiagnosisesService.selectHomepageDiagnosisesList(qryDiagnosises);
        if (!ListUtil.isListEmpty(diagnosises)) {
            for (HomepageDiagnosises diagno : diagnosises) {
                HomepageDiagnosisesHis his = new HomepageDiagnosisesHis();
                BeanUtils.copyProperties(diagno, his);
                his.setDumpDate(new Date());
                his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                diagnosisesHisService.insertHomepageDiagnosisesHis(his);
                homepageDiagnosisesService.deleteHomepageDiagnosisesByHomepageDiagnosisId(diagno.getHomepageDiagnosisId());
            }
        }
        ListOperation qryListOper = new ListOperation();
        qryListOper.setAdmissionNo(admissionNo);
        List<ListOperation> listOpers = listOperationService.selectListOperationList(qryListOper);
        if (!ListUtil.isListEmpty(listOpers)) {
            for (ListOperation oper : listOpers) {
                ListOperationHis his = new ListOperationHis();
                BeanUtils.copyProperties(oper, his);
                his.setDumpDate(new Date());
                his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                listOperationHisService.insertListOperationHis(his);
                listOperationService.deleteListOperationByListOperationId(oper.getListOperationId());
            }
        }
        ListOperationDetail qryOperDet = new ListOperationDetail();
        qryOperDet.setAdmissionNo(admissionNo);
        List<ListOperationDetail> listOperDets = listOperationDetailService.selectListOperationDetailList(qryOperDet);
        if (!ListUtil.isListEmpty(listOperDets)) {
            for (ListOperationDetail oper : listOperDets) {
                ListOperationDetailHis his = new ListOperationDetailHis();
                BeanUtils.copyProperties(oper, his);
                his.setDumpDate(new Date());
                his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                listOperationDetailHisService.insertListOperationDetailHis(his);
                listOperationDetailService.deleteListOperationDetailByListOperationDetailId(oper.getListOperationDetailId());
            }
        }
        ListFees qryFee = new ListFees();
        qryFee.setAdmissionNo(admissionNo);
        List<ListFees> listFeesList = listFeesService.selectListFeesList(qryFee);
        if (!ListUtil.isListEmpty(listFeesList)) {
            for (ListFees fee : listFeesList) {
                ListFeesHis his = new ListFeesHis();
                BeanUtils.copyProperties(fee, his);
                his.setDumpDate(new Date());
                his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                listFeesHisService.insertListFeesHis(his);
                listFeesService.deleteListFeesByListFeeId(fee.getListFeeId());
            }
        }
        ListFee qryFe = new ListFee();
        qryFe.setAdmissionNo(admissionNo);
        List<ListFee> listFeeList = listFeeService.selectListFeeList(qryFe);
        if (!ListUtil.isListEmpty(listFeeList)) {
            for (ListFee fee : listFeeList) {
                ListFeeHis his = new ListFeeHis();
                BeanUtils.copyProperties(fee, his);
                his.setDumpDate(new Date());
                his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                listFeeHisService.insertListFeeHis(his);
                listFeeService.deleteListFeeByListFeeId(fee.getListFeeId());
            }
        }
        ListFeeExt feeExt = new ListFeeExt();
        List<ListFeeExt> listFeeExts = listFeeExtService.selectListFeeExtList(feeExt);
        if (!ListUtil.isListEmpty(listFeeExts)) {
            for (ListFeeExt feext : listFeeExts) {
                ListFeeExtHis his = new ListFeeExtHis();
                BeanUtils.copyProperties(feext, his);
                his.setDumpDate(new Date());
                his.setDumpStaff(BusiConstants.COMMON_TRANS_DUMP_STAFF_ID);
                listFeeExtHisService.insertListFeeExtHis(his);
                listFeeExtService.deleteListFeeExtByListFeeExtId(feeExt.getListFeeExtId());
            }
        }
        this.deleteSettleDiagOperFee(invokeDiagOperFeeInformation);
        List<HomepageDiagnosisExtend> homepageDiagnosis = invokeDiagOperFeeInformation.getHomepageDiagnosis();
        if (!ListUtil.isListEmpty(homepageDiagnosis)) {
            for (HomepageDiagnosisExtend homepageDiagnosisExtend : homepageDiagnosis) {
                homepageDiagnosisExtend.setHomepageDiagnosisExtendId(null);
                HomepageDiagnosises homepageDiagnosises = new HomepageDiagnosises();
                BeanUtils.copyProperties(homepageDiagnosisExtend, homepageDiagnosises);
                homepageDiagnosisesService.insertHomepageDiagnosises(homepageDiagnosises);
            }
        }
        List<ListOperation> listOperations = invokeDiagOperFeeInformation.getListOperation();
        if (!ListUtil.isListEmpty(listOperations)) {
            for (ListOperation listOperation : listOperations) {
                listOperation.setListOperationId(null);
                listOperationService.insertListOperation(listOperation);
                List<ListOperationDetail> operationDetails = listOperation.getOperationDetails();
                if (!ListUtil.isListEmpty(operationDetails)) {
                    ListOperationDetail listOperationDetail = operationDetails.get(0);
                    listOperationDetail.setListOperationId(listOperation.getListOperationId());
                    listOperationDetail.setListOperationDetailId(null);
                    listOperationDetailService.insertListOperationDetail(listOperationDetail);
                }
            }
        }
        List<com.org.dsmms.busi.settl.vo.invoke.ListFeeVo> listFeeVos = invokeDiagOperFeeInformation.getListFee();
        if (!ListUtil.isListEmpty(listFeeVos)) {
            for (com.org.dsmms.busi.settl.vo.invoke.ListFeeVo listFeeVo : listFeeVos) {
                ListFees listFees = new ListFees();
                BeanUtils.copyProperties(listFeeVo, listFees);
                listFees.setListFeeId(null);
                listFeesService.insertListFees(listFees);
            }
        }
        interLogService.dealSettleInterLog(admissionNo, "病例诊断手术费用数据转化成功", 2100);
        if(StringUtils.isNotEmpty(admissionNo)){
            sysJobBusiService.dealJobBusiForTrans(admissionNo, null);
        }
    }

    @Override
    @Transactional
    public void dealSettleOtherForTrans(InvokeOtherInformation invokeOtherInformation) {
        this.deleteSettleOther(invokeOtherInformation);
        String admissionNo = invokeOtherInformation.getAdmissionNo();
        Long medicalHomepageId = invokeOtherInformation.getMedicalHomepageId();
        MedicalHomePage qryHome = new MedicalHomePage();
        qryHome.setAdmissionNo(admissionNo);
        List<MedicalHomePage> medicalHomePages = medicalHomePageMapper.selectMedicalHomePageList(qryHome);
        if (!ListUtil.isListEmpty(medicalHomePages)) {
            medicalHomepageId = medicalHomePages.get(0).getMedicalHomePageId();
        }
        //新生儿信息
        MdedrecordsBabyInfo mdedrecordsBabyInfo = invokeOtherInformation.getMdedrecordsBabyInfo();
        if (mdedrecordsBabyInfo != null) {
            mdedrecordsBabyInfo.setMdedrecordsBabyInfoId(null);
            mdedrecordsBabyInfo.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsBabyInfoService.insertMdedrecordsBabyInfo(mdedrecordsBabyInfo);
        }
        //ICU重症信息
        List<MdedrecordsIcu> mdedrecordsIcus = invokeOtherInformation.getMdedrecordsIcu();
        if (!ListUtil.isListEmpty(mdedrecordsIcus)) {
            for (MdedrecordsIcu mdedrecordsIcu : mdedrecordsIcus) {
                mdedrecordsIcu.setMdedrecordsIcuId(null);
                mdedrecordsIcu.setMedicalHomePageId(medicalHomepageId);
                mdedrecordsIcuService.insertMdedrecordsIcu(mdedrecordsIcu);
            }
        }
        //血液信息
        MdedrecordsBoold mdedrecordsBoold = invokeOtherInformation.getMdedrecordsBoold();
        if (mdedrecordsBoold != null) {
            mdedrecordsBoold.setMdedrecordsBooldId(null);
            mdedrecordsBoold.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsBooldService.insertMdedrecordsBoold(mdedrecordsBoold);
        }
        //病案首页颅脑损伤患者昏迷时间对象
        MdedrecordsBrainInjury mdedrecordsBrainInjury = invokeOtherInformation.getMdedrecordsBrainInjury();
        if (mdedrecordsBrainInjury != null) {
            mdedrecordsBrainInjury.setMdedrecordsBrainInjuryId(null);
            mdedrecordsBrainInjury.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsBrainInjuryService.insertMdedrecordsBrainInjury(mdedrecordsBrainInjury);
        }
        //离院信息
        MdedrecordsDischarge mdedrecordsDischarge = invokeOtherInformation.getMdedrecordsDischarge();
        if (mdedrecordsDischarge != null) {
            mdedrecordsDischarge.setMdedrecordsDischargeId(null);
            mdedrecordsDischarge.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsDischargeService.insertMdedrecordsDischarge(mdedrecordsDischarge);
        }
        //病案首页护理天数信息对象
        MdedrecordsNursingDay mdedrecordsNursingDay = invokeOtherInformation.getMdedrecordsNursingDay();
        if (mdedrecordsNursingDay != null) {
            mdedrecordsNursingDay.setMdedrecordsNursingDayId(null);
            mdedrecordsNursingDay.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsNursingDayService.insertMdedrecordsNursingDay(mdedrecordsNursingDay);
        }
        //病案首页呼吸机使用时间对象
        MdedrecordsVent mdedrecordsVent = invokeOtherInformation.getMdedrecordsVent();
        if (mdedrecordsVent != null) {
            mdedrecordsVent.setMdedrecordsVentId(null);
            mdedrecordsVent.setMedicalHomePageId(medicalHomepageId);
            mdedrecordsVentService.insertMdedrecordsVent(mdedrecordsVent);
        }
        //病案首页住院相关信息对象
        MedrecordInhospInfo medrecordInhospInfo = invokeOtherInformation.getMedrecordInhospInfo();
        if (medrecordInhospInfo != null) {
            medrecordInhospInfo.setMedrecordInhospInfoId(null);
            medrecordInhospInfo.setMedicalHomePageId(medicalHomepageId);
            medrecordInhospInfoService.insertMedrecordInhospInfo(medrecordInhospInfo);
        }
        //病案首页医生信息对象
        List<MedrecordDoctorInfo> medrecordDoctorInfos = invokeOtherInformation.getMedrecordDoctorInfo();
        if (!ListUtil.isListEmpty(medrecordDoctorInfos)) {
            for (MedrecordDoctorInfo medrecordDoctorInfo : medrecordDoctorInfos) {
                medrecordDoctorInfo.setMedrecordDoctorInfoId(null);
                medrecordDoctorInfo.setMedicalHomePageId(medicalHomepageId);
                medrecordDoctorInfoService.insertMedrecordDoctorInfo(medrecordDoctorInfo);
            }
        }
        //病案首页质控信息对象
        MedrecordQuality medrecordQuality = invokeOtherInformation.getMedrecordQuality();
        if (medrecordQuality != null) {
            medrecordQuality.setMedrecordQualityId(null);
            medrecordQuality.setMedicalHomePageId(medicalHomepageId);
            medrecordQualityService.insertMedrecordQuality(medrecordQuality);
        }
        interLogService.dealSettleInterLog(admissionNo, "病例其他数据转化成功", 3100);
        if(StringUtils.isNotEmpty(admissionNo)){
            sysJobBusiService.dealJobBusiForTrans(admissionNo, medicalHomepageId);
        }
    }
}

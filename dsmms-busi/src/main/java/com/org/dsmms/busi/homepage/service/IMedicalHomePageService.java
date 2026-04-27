package com.org.dsmms.busi.homepage.service;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import java.util.Map;

import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.MedrecordDoctorInfo;
import com.org.dsmms.busi.homepage.po.SimulatedPo;
import com.org.dsmms.busi.homepage.vo.*;
import com.org.dsmms.busi.homepage.vo.audit.problem.VerifAuditMedicalDetailBasicsVo;
import com.org.dsmms.busi.homepage.vo.exc.HomepageListDetailBasicsVoExc;
import com.org.dsmms.busi.homepage.vo.exc.HomepageListDetailCalculateVoExc;
import com.org.dsmms.busi.homepage.vo.exc.MedicalHomePageVoExc;
import com.org.dsmms.busi.homepage.vo.exc.SettlementListDetailVoExc;
import com.org.dsmms.busi.homepage.vo.req.SettlementListCompre;
import com.org.dsmms.busi.model.homepage.vo.HomePageDiagExtdVo;
import com.org.dsmms.busi.model.homepage.vo.MedicalHomePageVo;
import com.org.dsmms.busi.settl.domain.DoctorVo;
import com.org.dsmms.busi.settl.domain.MedicalFeedback;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.domain.StaffVo;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.settl.vo.DoctorGroupVo;
import com.org.dsmms.busi.settl.vo.exc.ListOperationVoExc1;
import com.org.dsmms.busi.settl.vo.invoke.InvokeBasicInformation;
import com.org.dsmms.busi.settl.vo.invoke.InvokeDiagOperFeeInformation;
import com.org.dsmms.busi.settl.vo.invoke.InvokeOtherInformation;
import com.org.dsmms.busi.settl.vo.operationAnalysis.*;

/**
 * 病案首页加结算主单信息Service接口
 *
 * @author Captain
 * @date 2022-11-06
 */
public interface IMedicalHomePageService {
    /**
     * 查询病案首页加结算主单信息
     *
     * @param medicalHomePageId 病案首页加结算主单信息主键
     * @return 病案首页加结算主单信息
     */
    public MedicalHomePage selectMedicalHomePageByMedicalHomePageId(Long medicalHomePageId);

    /**
     * 查询病案首页加结算主单信息列表
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 病案首页加结算主单信息集合
     */
    public List<MedicalHomePage> selectMedicalHomePageList(MedicalHomePage medicalHomePage);

    /**
     * 新增病案首页加结算主单信息
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 结果
     */
    public int insertMedicalHomePage(MedicalHomePage medicalHomePage);

    /**
     * 修改病案首页加结算主单信息
     *
     * @param medicalHomePage 病案首页加结算主单信息
     * @return 结果
     */
    public int updateMedicalHomePage(MedicalHomePage medicalHomePage);

    /**
     * 批量删除病案首页加结算主单信息
     *
     * @param medicalHomePageIds 需要删除的病案首页加结算主单信息主键集合
     * @return 结果
     */
    public int deleteMedicalHomePageByMedicalHomePageIds(String medicalHomePageIds);

    /**
     * 删除病案首页加结算主单信息信息
     *
     * @param medicalHomePageId 病案首页加结算主单信息主键
     * @return 结果
     */
    public int deleteMedicalHomePageByMedicalHomePageId(Long medicalHomePageId);

    public List<HomepageCompreVo> queryAll(String imdeptCode,
                                           String doctorCode,
                                           Integer hospitalTime,
                                           Boolean ShortAgain,
                                           String diagType);

    /**
     * @description: 查询病例明细接口
     * @Param : medicalHomePageId
     * @Param : admissionNo
     * @Date: 2023/10/17 10:59
     * @Return: MedicalHomePageVo
     */
    public MedicalHomePageVo queryByHomePageIdANDAdmissionNo(String medicalHomePageId, String admissionNo);

    List<SettlementListCompreVo> querySettlementListCompre(SettlementListCompre settlementListCompre);

    /**
     * @description:结算清单详情查询接口
     * @Param : medicalHomepageId
     * @Param : admissionNo
     * @Date: 2023/10/17 11:22
     * @Return: SettlementListDetailVo
     */
    SettlementListDetailVo queryByAdmissionNo(String medicalHomepageId, String admissionNo);

    List<StaffVo> selectCodeStaffs(String yyId);

    List<DoctorVo> selectDoctors(String yyId);

    /**
     * @description: 审阅功能接口
     * @Param : admissionId
     * @Param : status
     * @Date: 2023/7/11 14:26
     * @Return: void
     */
    void updateMedicalHomePageStatus(String admissionId, int status, String reviewRemark);

    /**
     * @description:修改结算清单主单
     * @Param : settlementListDetailVo
     * @Date: 2023/5/22 10:07
     * @Return: void
     */
    void updateSettleList(SettlementListDetailVo settlementListDetailVo);

    /**
     * @description:计算实际住院天数
     * @Param : medicalHomePage
     * @Date: 2023/7/4 16:25
     * @Return: int
     */
    int calculateActualDay(MedicalHomePage medicalHomePage);

    /**
     * @description:修改预分组清单
     * @Param : medicalHomePageVo
     * @Date: 2023/7/4 15:20
     * @Return: void
     */
    void updateMedicalPageVo(MedicalHomePageVo medicalHomePageVo);

    PageInfo<SettlementListCompreVo> amendPage(Integer pageIndex, Integer pageSize, List<SettlementListCompreVo> settlementListCompreVos);

    /**
     * @description:结算清单去除多余字段
     * @Param : settlementListDetailVo
     * @Date: 2023/10/18 17:19
     * @Return: SettlementListDetailVoExc
     */
    SettlementListDetailVoExc exceptRemark(SettlementListDetailVo settlementListDetailVo);

    MedicalHomePageVoExc exceptRemarkMedicalHomePage(MedicalHomePageVo medicalHomePageVo);

    PageInfo<HomepageCompreVo> dealPage(int pageIndex, int pageSize, List<HomepageCompreVo> homepageCompreVos);

    <T> PageInfo<T> commonDealPage(int pageIndex, int pageSize, List<T> lists);

    String selectMedicalHomePageIdByMedicalRecordId(String medicalRecordId);

    MedicalFeedback isExist(List<MedicalFeedback> allMedicalFeedback, String admissionNo);

    /**
     * @description: 查询所有的清单号用于分页
     * @Param : medicalRecordId
     * @Param : admissionNo
     * @Param : focusOnTrack
     * @Param : deptId
     * @Param : dipCode
     * @Param : doctorCode
     * @Param : doctorName
     * @Param : staffCode
     * @Param : billDate
     * @Param : yyId
     * @Date: 2023/7/11 18:53
     * @Return: List<Map < String, String>>
     */
    List<Map<String, String>> queryAllAdmission(String medicalRecordId, String admissionNo, String unusualFlag, String problemType, String poolOfIncomeChange, String focusOnTrack, String deptId, String dipCode, String doctorCode, String doctorName, String staffCode, String billDate, String yyId);

    /**
     * @description:医生预分组部分所有的admissionNo
     * @Param : homepageCompreVos
     * @Date: 2023/7/13 14:25
     * @Return: List<Map < String, String>>
     */
    List<Map<String, String>> selectAllAdmissionNo(List<HomepageCompreVo> homepageCompreVos);

    /**
     * @description:查询分组用的基础数据
     * @Param : medicalHomePageId
     * @Param : admissionNo
     * @Date: 2023/10/17 15:22
     * @Return: MedicalHomePageVo
     */
    MedicalHomePageVo selectDipDrgPrepare(String medicalHomePageId, String admissionNo);

    MedicalHomePage screenMedicalHomePage(String dateString, String deptCode, String deptName);

    List<HomepageListVo> queryList(String recordIdOrHospitalizedNo, String diagType, String deptId, String doctorCode, String staffCode, String groupCode, String date);

    /**
     * @description:病案首页批量导入
     * @Param : url
     * @Date: 2023/7/31 17:34
     * @Return: void
     */
    void uploadHomepage(String url);

    /**
     * @description: 病案首页基础信息查询
     * @Param : medicalHomePageId
     * @Param : admissionNo
     * @Date: 2023/5/22 14:09
     * @Return: HomepageListDetailBasicsVo
     */
    HomepageListDetailBasicsVo queryHomepageBasicsDetailByHomePageIdANDAdmissionNo(String medicalHomePageId, String admissionNo);

    /**
     * @description:病案首页部分去除所有多余字段
     * @Param : homepageListDetailVo
     * @Date: 2023/5/22 14:09
     * @Return: HomepageListDetailBasicsVoExc
     */
    HomepageListDetailBasicsVoExc exceptRemarkBasicsHomepageDetailVo(HomepageListDetailBasicsVo homepageListDetailVo);

    /**
     * @description:修改病案首页接口
     * @Param : homepageListDetailVo
     * @Date: 2023/5/22 14:10
     * @Return: void
     */
    void updateHomepageDetail(HomepageListDetailBasicsVo homepageListDetailVo);

    /**
     * @description:详情信息查询
     * @Param : medicalHomePageId
     * @Param : admissionNo
     * @Date: 2023/9/7 18:55
     * @Return: HomepageListDetailCalculateVo
     */
    HomepageListDetailCalculateVo queryHomepageCalculateDetailByHomePageIdANDAdmissionNo(String medicalHomePageId, String admissionNo);

    /**
     * @description: 去除多余字段
     * @Param : homepageListDetailVo
     * @Date: 2023/9/7 18:56
     * @Return: HomepageListDetailCalculateVoExc
     */
    HomepageListDetailCalculateVoExc exceptRemarkCalculateHomepageDetailVo(HomepageListDetailCalculateVo homepageListDetailVo);

    List<MedicalHomePage> selectMedicalHomePageListByMouth(String dateMouth);

    List<SimulatedHomepageListVo> tranHomeListVoToSimHomListVo(List<HomepageListVo> homepageCompreVos);

    MedicalHomePage isMedicalHomeExist(List<MedicalHomePage> medicalHomePages, String admissionNo);

    /**
     * @description: 通过反射判断当前类是否所有属性值为空
     * @Param : t  当前类的对象
     * @Param : type 标明类的类型
     * @Param : msg 去除参数
     * @Date: 2023/4/18 11:11
     * @Return: Boolean
     */
    <T> Boolean isObjectNull(T t, String type);

    /**
     * @param t
     * @param medrecordDoctorInfos
     * @description: 数据脱敏接口
     * @Param : medicalHomePage
     * @Param : patientInfo
     * @Date: 2023/5/4 17:40
     * @Return: void
     */
    public <T> void dealDesensiteInformation(T t, PatientInfo patientInfo, List<MedrecordDoctorInfo> medrecordDoctorInfos, List<HomePageDiagExtdVo> homepageDiagnosisExtends, List<ListOperationVoExc1> listOperationVoExc1s);

    /**
     * @description: 处理列表中数据脱敏问题
     * @Param : t  首页、清单、预分组列表
     * @Date: 2023/5/5 17:42
     * @Return: void
     */
    public <T> void dealListDesensit(List<T> t);

    /**
     * @description: 审核用清单详情
     * @Param : medicalHomePageId
     * @Param : admissionNo
     * @Date: 2023/6/20 14:22
     * @Return: VerifAuditMedicalDetailBasicsVo
     */
    VerifAuditMedicalDetailBasicsVo selectAuditMedicalBasicsByIdAndAdmission(String medicalHomePageId, String admissionNo);

    /**
     * @description: 查询所有的时间（首页用）
     * @Param :
     * @Date: 2023/7/4 15:36
     * @Return: List<Date>
     */
    List<Date> selectAllBillDate(String medicalType);

    /**
     * @return
     * @description: 清单用查询所有时间
     * @Param :
     * @Date: 2023/7/4 15:38
     * @Return: List<Date>
     */
    List<Date> selectAllDischargeDate(String medicalType);

    /**
     * @description:预分组所有清单列表查询
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : hospitalTime
     * @Param : shortAgain
     * @Param : diagType
     * @Date: 2023/7/5 15:23
     * @Return: List<HomepageCompreVo>
     */
    List<HomepageCompreVo> queryAll2(String deptCode, String doctorCode, Integer hospitalTime, boolean shortAgain, String diagType);

    /**
     * @description:病案首页列表查询
     * @Param : recordIdOrHospitalizedNo
     * @Param : diagType
     * @Param : deptId
     * @Param : doctorCode
     * @Param : staffCode
     * @Param : s
     * @Param : date
     * @Date: 2023/7/7 14:38
     * @Return: List<HomepageListVo>
     */
    List<HomepageListVo> queryList2(String recordIdOrHospitalizedNo, String diagType, String deptId, String doctorCode, String staffCode, String groupCode, String date, String dateType, String problemType, Integer pageIndex, Integer pageSize);

    /**
     * @description:结算清单列表查询
     * @Param : medicalRecordId
     * @Param : admissionNo
     * @Param : focusOnTrack
     * @Param : deptId
     * @Param : dipCode
     * @Param : doctorCode
     * @Param : doctorName
     * @Param : staffCode
     * @Param : billDate
     * @Date: 2023/7/7 15:27
     * @Return: List<SettlementListCompreVo>
     */
    List<SettlementListCompreVo> querySettlementListCompre2(String medicalRecordId, String admissionNo, String focusOnTrack, String deptId, String dipCode, String doctorCode, String doctorName, String staffCode, String billDate, String unusualFlag, String problemType, String poolOfIncomeChange, Integer pageIndex, Integer pageSize);

    /**
     * @param systemSettle
     * @description: 查询清单数量
     * @Param : systemSettle
     * @Date: 2023/7/10 16:58
     * @Return: Integer
     */
    Integer selectMedicalHomePageCount(Integer systemSettle);

    /**
     * @description: 查询病案首页中所有的的admission
     * @Param : recordIdOrHospitalizedNo
     * @Param : diagType
     * @Param : deptId
     * @Param : doctorCode
     * @Param : staffCode
     * @Param : staffName
     * @Param : date
     * @Param : dateType
     * @Date: 2023/7/13 14:17
     * @Return: List<Map < String, String>>
     */
    List<Map<String, String>> queryListAllAdmission(String recordIdOrHospitalizedNo, String diagType, String problemType, String deptId, String doctorCode, String staffCode, String staffName, String date, String dateType, String groupCode);

    /**
     * @description:查询整个业务中所有的时间
     * @Param : type
     * @Param : medicalType
     * @Param : dateType
     * @Date: 2023/7/14 14:19
     * @Return: DateVo
     */
    DateVo selectAllDate(String type, String medicalType, String dateType);

    /**
     * @description:添加指定范围的数据定时跑dip/drg分组
     * @Param : medicalType
     * @Date: 2023/7/14 17:30
     * @Return: String
     */
    String addGroupQuartz(String medicalType);

    /**
     * @description:查询总单及其dip/drg信息
     * @Param : medicalHomePage
     * @Date: 2023/7/18 14:50
     * @Return: List<MedicalHomePage>
     */
    List<MedicalHomePage> selectMedicalHomePageDRGDIPList(MedicalHomePage medicalHomePage);

    /**
     * @description:查询主单及质控及编码质控信息
     * @Param : medicalHomePage
     * @Date: 2023/7/19 15:18
     * @Return: List<MedicalHomePage>
     */
    List<MedicalHomePage> selectMedicalHomePageVerifCodeVerifList(MedicalHomePage medicalHomePage);

    /**
     * @description:为质控结果类型进行转换
     * @Param : medicalHomePage
     * @Param : verifType
     * @Date: 2023/8/22 14:06
     * @Return: void
     */
    void dealVerifTypeCode(MedicalHomePage medicalHomePage, String verifType);

    /**
     * @description:为参保地类型进行替换
     * @Param : medicalHomePage1
     * @Param : unusualFlag
     * @Date: 2023/8/22 14:23
     * @Return: void
     */
    void dealIsLocalMedical(MedicalHomePage medicalHomePage1, String unusualFlag);

    /**
     * @return
     * @description:导入清单基础数据
     * @Param : invokeBasicInformation
     * @Date: 2023/9/25 15:11
     * @Return: void
     */
    Map<String, String> insertSettleMedical(InvokeBasicInformation invokeBasicInformation);

    /**
     * @description:导入清单手术费用诊断数据
     * @Param : invokeDiagOperFeeInformation
     * @Date: 2023/9/25 15:12
     * @Return: void
     */
    void insertSettleDiagOperFee(InvokeDiagOperFeeInformation invokeDiagOperFeeInformation);

    /**
     * @description:导入清单其他数据
     * @Param : invokeOtherInformation
     * @Date: 2023/9/25 15:12
     * @Return: void
     */
    void insertSettleOther(InvokeOtherInformation invokeOtherInformation);

    /**
     * @description:查询入组结算分布接口
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateName
     * @Param : dateType
     * @Param : settleType
     * @Date: 2023/11/7 13:34
     * @Return: EntrySettlementDisVo
     */
    EntrySettlementDisVo selectEntrySettlementDis(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateName, String dateType, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode, String rangeType);

    /**
     * @description:查询 分组入组分布接口
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateName
     * @Param : dateType
     * @Param : settleType
     * @Date: 2023/11/7 19:58
     * @Return: GroupEntryDisVo
     */
    GroupEntryDisVo selectGroupEntryDis(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateName, String dateType, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode, String rangeType);

    /**
     * @description:查询模拟收入变化图
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Date: 2023/11/9 15:02
     * @Return: List<Map < String, BigDecimal>>
     */
    Map<String, BigDecimal> selectIncomeChangeSimulation(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);

    /**
     * @description:查询例均住院费用图
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Param : settleType
     * @Date: 2023/11/9 15:31
     * @Return: Map<String, BigDecimal>
     */
    Map<String, BigDecimal> selectAverageInepticCost(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);

    /**
     * @description:查询平均住院日（院内图）
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Param : settleType
     * @Date: 2023/11/9 15:32
     * @Return: Map<String, BigDecimal>
     */
    Map<String, BigDecimal> selectAverageInPatientDays(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);

    /**
     * @description:高低正常倍率等病例数分布图
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Param : settleType
     * @Date: 2023/11/9 16:09
     * @Return: CaseRateGraphDisVo
     */
    CaseRateGraphDisVo selectCaseRateGraphDis(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);

    /**
     * @return
     * @description:高低正常倍率等病例数趋势图
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Param : settleType
     * @Date: 2023/11/9 16:15
     * @Return: CaseRateGraphDisVo
     */
    Map<String, CaseRateGraphDisVo> selectCaseRateGraphTrend(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);

    /**
     * @description:药品、耗材费用占比图
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Param : settleType
     * @Date: 2023/11/9 16:43
     * @Return: Map<String, MedicalCostVo>
     */
    Map<String, MedicalCostVo> selectMedicalCostPercentage(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);

    /**
     * @description: 住院费用构成图
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Param : settleType
     * @Date: 2023/11/9 16:50
     * @Return: HosCostCompositionDisVo
     */
    HosCostCompositionDisVo selectHosCostCompositionDis(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);

    /**
     * @description:住院费用趋势图
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Param : settleType
     * @Date: 2023/11/9 16:53
     * @Return: Map<String, HosCostCompositionDisVo>
     */
    Map<String, HosCostCompositionDisVo> selectHosCostCompositionTrend(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateType, String dateName, String settleType, String firstLevelCode, String secondLevelCode, String thirdLevelCode);

    /**
     * @description: 时间 / 费用消耗指数图
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Date: 2023/11/10 14:04
     * @Return: List<PerformanceDisVo>
     */
    List<PerformanceDisVo> selectPerformanceDis(String deptCode, String doctorCode, String settleType, String date, String dateType, String dateName);

    /**
     * @description:获取所有的主诊组编码
     * @Param : yyId
     * @Date: 2023/11/13 15:42
     * @Return: List<DoctorGroupVo>
     */
    List<DoctorGroupVo> selectDoctorGroups(String yyId);

    /**
     * @description: 多维报表分析模块
     * @Param : deptCode
     * @Param : doctorGroupCode
     * @Param : doctorCode
     * @Param : unusualFlag
     * @Param : date
     * @Param : dateName
     * @Param : dateType
     * @Param : settleType
     * @Param : diagType
     * @Param : settleParam
     * @Param : settleFeeType
     * @Param : indicatorTrendAna
     * @Param : performanceParameterAna
     * @Param : sortType
     * @Param : sortKey
     * @Date: 2023/11/14 20:04
     * @Return: List<ReportListVo>
     */
    List<ReportListVo> selectReportLists(String deptCode, String doctorGroupCode, String doctorCode, String unusualFlag, String date, String dateName, String dateType, String settleType, String key, String sortType, String sortKey);

    /**
     * @description:查询例均费用和病案数量
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : settleType
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Date: 2023/11/21 15:31
     * @Return: List<PerformanceDisVo>
     */
    List<AveCostAndVo> selectAveCostAndMedicalNumPic(String deptCode, String doctorCode, String settleType, String date, String dateType, String dateName);

    /**
     * @description:查询例均费用和CMI
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : settleType
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Date: 2023/11/21 16:41
     * @Return: List<AveCostAndVo>
     */
    List<AveCostAndVo> selectAveCostAndCMIPic(String deptCode, String doctorCode, String settleType, String date, String dateType, String dateName);

    /**
     * @description:查询例均费用和平均RW
     * @Param : deptCode
     * @Param : doctorCode
     * @Param : settleType
     * @Param : date
     * @Param : dateType
     * @Param : dateName
     * @Date: 2023/11/21 16:44
     * @Return: List<AveCostAndVo>
     */
    List<AveCostAndVo> selectAveCostAndRwAvPic(String deptCode, String doctorCode, String settleType, String date, String dateType, String dateName);

    /**
     * @description:多维表表分析删除多余导出字段
     * @Param : excludeList
     * @Param : key
     * @Date: 2023/12/27 15:15
     * @Return: void
     */
    void addExcludeReportList(List<String> excludeList, String key);

    /**
     * @description:导入清单主要数据-记录历史数据
     * @param invokeBasicInformation
     * @return
     */

    Map<String, String> dealSettleMedicalForTrans(InvokeBasicInformation invokeBasicInformation);
    /**
     * @description:导入清单手术费用诊断数据-记录历史数据
     * @Param : invokeDiagOperFeeInformation
     * @Return: void
     */
    void dealSettleDiagOperFeeForTrans(InvokeDiagOperFeeInformation invokeDiagOperFeeInformation);

    /**
     * 导入清单其他数据-记录历史数据
     * @param invokeOtherInformation
     */
    void dealSettleOtherForTrans(InvokeOtherInformation invokeOtherInformation);
}

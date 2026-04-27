package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.attr.mapper.AttrSpecMapper;
import com.org.dsmms.busi.attr.mapper.AttrValueMapper;
import com.org.dsmms.busi.common.mapper.DiagnosisDictRelMapper;
import com.org.dsmms.busi.common.mapper.OperationDictRelMapper;
import com.org.dsmms.busi.common.service.IDiagnosisDictRelService;
import com.org.dsmms.busi.common.service.IOperationDictRelService;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.homepage.mapper.*;
import com.org.dsmms.busi.homepage.service.*;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.mapper.AddressInfoMapper;
import com.org.dsmms.busi.settl.mapper.PatientInfoMapper;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendMapper;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendStMapper;
import com.org.dsmms.busi.trans.mapper.TransDataSourceMapper;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.system.service.ISysDeptService;
import org.apache.commons.collections.MapUtils;
import org.apache.commons.jexl3.*;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ObjectUtils;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author 不知名小卒
 * @create 2023-06-12 10:08
 * @Describe
 */
@Service
public class VerifAuditRuleMultiServiceImpl implements IVerifAuditRuleMultiService {
    @Autowired
    private VerifRuleDictMapper verifRuleDictDao;
    @Autowired
    private VerifMajorDiagDictMapper verifMajorDiagDictDao;
    @Autowired
    private VerifColumnRelMapper verifColumnRelDao;
    @Autowired
    private VerifBornDiagDictMapper verifBornDiagDictDao;
    @Autowired
    private VerifBatchMapper verifBatchDao;
    @Autowired
    private VerifBatchDetailMapper verifBatchDetailDao;
    @Autowired
    private PreconditionColumnRelMapper preColuRelDao;
    @Autowired
    private AttrSpecMapper attrSpecDao;
    @Autowired
    private AttrValueMapper attrValueDao;
    @Autowired
    private MedIaaaDxDictMapper medIaaaDxDictDao;
    @Autowired
    private MedIaaaOperDictMapper medIaaaOperDictDao;
    @Autowired
    private TransDataSourceMapper transDataSourceDao;
    @Autowired
    private TransDataSourceExtendStMapper traDataSouExtStDao;
    @Autowired
    private TransDataSourceExtendMapper traDataSouExtDao;
    @Autowired
    private PatientInfoMapper patientInfoDao;
    @Autowired
    private MedicalHomePageMapper medicalHomePageDao;
    @Autowired
    private HomepageDiagnosisExtendMapper homepageDiagnosisExtendDao;
    @Autowired
    private ListFeeMapper listFeeDao;
    @Autowired
    private ListFeeExtMapper listFeeExtDao;
    @Autowired
    private ListOperationDetailMapper listOperationDetailDao;
    @Autowired
    private ListOperationMapper listOperationDao;
    @Autowired
    private MdedrecordsBabyInfoMapper babyInfoDao;
    @Autowired
    private MdedrecordsBrainInjuryMapper brainInjuryDao;
    @Autowired
    private MdedrecordsDischargeMapper dischargeDao;
    @Autowired
    private MdedrecordsNursingDayMapper nursingDayDao;
    @Autowired
    private MdedrecordsVentMapper ventDao;
    @Autowired
    private MdedrecordsIcuMapper icuDao;
    @Autowired
    private MdedrecordsBooldMapper booldDao;
    @Autowired
    private VerifBatchHisMapper verifBatchHisDao;
    @Autowired
    private VerifBatchDetailHisMapper verifBatchDetailHisDao;
    @Autowired
    private VerifCodeRuleDictMapper verifCodeRuleDictDao;
    @Autowired
    private VerifCodeBatchMapper verifCodeBatchDao;
    @Autowired
    private VerifCodeBatchDetailMapper verifCodeBatchDetailDao;
    @Autowired
    private VerifCodeBatchHisMapper verifCodeBatchHisDao;
    @Autowired
    private VerifCodeBatchDetailHisMapper verifCodeBatchDetailHisDao;
    @Autowired
    private AddressInfoMapper addressInfoDao;
    @Autowired
    private MedrecordDoctorInfoMapper medrecordDoctorInfoDao;
    @Autowired
    private IMedrecordInhospInfoService medrecordInhospInfoService;
    @Autowired
    private IHomepageDiagnosisService homepageDiagnosisService;
    @Autowired
    private IMedrecordQualityService medrecordQualityService;
    @Autowired
    private IVerifAuditRuleDictService verifAuditRuleDictService;
    @Autowired
    private IVerifAuditBatchService verifAuditBatchService;
    @Autowired
    private IVerifAuditBatchDetailService verifAuditBatchDetailService;
    @Autowired
    private IVerifAuditPrecondColumnRelService verifAuditPrecondColumnRelService;
    @Autowired
    private IVerifAuditColumnRelService verifAuditColumnRelService;
    @Autowired
    private IVerifAuditMedicalPackageService verifAuditMedicalPackageService;
    @Autowired
    private IVerifAuditConfigDictService verifAuditConfigDictService;
    @Autowired
    private VerifAuditBatchDetailMapper verifAuditBatchDetailDao;
    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    private VerifAuditBatchHisMapper verifAuditBatchHisDao;
    @Autowired
    private VerifAuditBatchDetailHisMapper verifAuditBatchDetailHisDao;
    @Autowired
    private IVerifRuleMultiService verifRuleMultiService;
    @Autowired
    private DiagnosisDictRelMapper diagnosisDictRelMapper;
    @Autowired
    private IDiagnosisDictRelService diagnosisDictRelService;
    @Autowired
    private IOperationDictRelService operationDictRelService;
    @Autowired
    private OperationDictRelMapper operationDictRelMapper;
    @Autowired
    private VerifAuditBatchMapper verifAuditBatchMapper;
    @Autowired
    private ListFeesDetailMapper listFeesDetailMapper;
    @Autowired
    private ListFeesMapper listFeesMapper;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public VerifAuditBatch saveVerifAuditBatchAlong(VerifAuditBatch verifAuditBatch) {
        verifAuditBatchService.insertVerifAuditBatch(verifAuditBatch);
        return verifAuditBatch;
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public VerifAuditBatchDetail saveVerifAuditBatchDetailAlong(VerifAuditBatchDetail verifAuditBatchDetail) {
        verifAuditBatchDetailDao.insertVerifAuditBatchDetail(verifAuditBatchDetail);
        return verifAuditBatchDetail;
    }

    @Override
    public Map<String, Object> saveVerifAuditBatch(Long homePageId) {
        Map<String, Object> resultMap = new HashMap<>();
        Map<String, Object> stringObjectMap = this.saveTranPojoToVerifAuditMap(homePageId, BusiConstants.SYSTEM_SETTLE);
        VerifAuditBatch verifAuditBatch = this.saveVerifAuditDataForMap(stringObjectMap, BusiConstants.SYSTEM_SETTLE);
        resultMap.put("verifAuditBatch", verifAuditBatch);
        return resultMap;
    }

    @Override
    public Map<String, Object> saveTranPojoToVerifAuditMap(Long homePageId, Integer type) {
        Map<String, Object> verifMap = new HashMap<>();
        MedicalHomePage homePage = medicalHomePageDao.selectMedicalHomePageByMedicalHomePageId(homePageId);
        String admissionNo = homePage.getAdmissionNo();
        verifMap.put("objId", homePage.getMedicalHomePageId());
        verifMap.put("objOtherId", homePage.getAdmissionNo());
        verifMap.put("objNbr", homePage.getMedicalHomePageId());
        verifMap.put("objOtherNbr", homePage.getMedicalRecordId());
        verifMap.put("USERNAME", homePage.getPatientName());
        verifMap.put("DDYLJGDM", homePage.getHospitalId());
        verifMap.put("BAH", homePage.getMedicalRecordId());
        verifMap.put("RYSJ", homePage.getAdmissionDate());
        verifMap.put("RYKB", homePage.getImdeptCode());
        verifMap.put("ZKKB", homePage.getTransferdeptCode());
        verifMap.put("CYSJ", homePage.getDischargeDate());
        verifMap.put("CYKBC", homePage.getDeptCode());
        verifMap.put("CYKBN", homePage.getDeptName());
        verifMap.put("JBDM", homePage.getDischargeDiseaseId());
        verifMap.put("ZYZD", homePage.getDischargeDiseaseName());
        verifMap.put("RYBQ", homePage.getAdmissionDiseaseName());
        verifMap.put("SSJCZDMJS", homePage.getOprnOprtCodeCnt());
        verifMap.put("ZZYSDM", homePage.getDoctorCode());
//        verifMap.put("ZZYSXM", homePage.getDoctorName());
        verifMap.put("ZRHSXM", homePage.getRespNursName());
        verifMap.put("ZRHSDM", homePage.getRespNursCode());
        verifMap.put("YWLSH", homePage.getTradeNo());
        verifMap.put("SFZH", homePage.getPatientIdno());
        verifMap.put("HY", homePage.getMARRIAGE());
        verifMap.put("YWGM", homePage.getIsDrugAllergy());
        verifMap.put("GMYW", homePage.getAllergyDrugName());
        verifMap.put("ZRHS", homePage.getRespNursName());
        verifMap.put("BMY", homePage.getCreateStaff());
        verifMap.put("ZRYS", homePage.getDoctorName());
        verifMap.put("RYLB", homePage.getBenefitGroupId());
        verifMap.put("JSSJ", homePage.getBillDate());
        verifMap.put("ZFY", homePage.getTotalAmount());
        verifMap.put("YSBM", homePage.getDoctorCode());
        verifMap.put("YSXM", homePage.getDoctorName());
        verifMap.put("newbornWeight", homePage.getNewbornWeight());
        //todo 暂时记录
        verifMap.put("QSC", "1000");
        verifMap.put("QSN", "一期");
//        verifMap.put("YSBM", "1000");
//        verifMap.put("YSXM", "王XX");
        //  verifMap.put("PJDM", homePage.getBillCode());
        //  verifMap.put("PJHM", homePage.getBillNo());
//        verifMap.put("JSQJJZ", homePage.getSetlEndDate());
//        verifMap.put("JSQJKS", homePage.getSetlBegndAte());
//        verifMap.put("YLJGTBBM", homePage.getHospitalId());
//        verifMap.put("YLJGTBR", "");
//        verifMap.put("YBJG", homePage.getHsorgName());
//        verifMap.put("YBJGJBR", homePage.getHsorgOpterCode());
        verifMap.put("LYFS", homePage.getLeaveHospitalType());

        PatientInfo qryPati = new PatientInfo();
        qryPati.setPatientId(homePage.getPatientId());
        PatientInfo patientInfo = patientInfoDao.selectPatientInfoByPatientInfoId(Long.valueOf(homePage.getPatientId()));

        verifMap.put("YBJSDJ", patientInfo.getHiSetlLv());
        verifMap.put("YBBH", patientInfo.getInsuranceNo());
        verifMap.put("XM", patientInfo.getName());
        verifMap.put("XB", patientInfo.getGender());
        verifMap.put("CSRQ", patientInfo.getDateOfBirth());
        verifMap.put("NL", patientInfo.getAge());
        verifMap.put("BZYZSNL", patientInfo.getAgeDays());
        verifMap.put("GJ", patientInfo.getNationality());
        verifMap.put("MZ", patientInfo.getEthnicity());
        verifMap.put("HZZJLB", patientInfo.getCertificateType());
        verifMap.put("HZZJHM", patientInfo.getCertificateNo());
        verifMap.put("ZY", patientInfo.getOccupationCode());
//        verifMap.put("JZDZ_SHENG", "");
//        verifMap.put("JZDZ_SHI", "");
//        verifMap.put("JZDZ_XIAN", "");
//        verifMap.put("JZDZ_XXDZ", "");
        verifMap.put("GZDWDZ", patientInfo.getWorkUnitAddr());
        verifMap.put("GZDWMC", patientInfo.getWorkUnitName());
        verifMap.put("GZDWJDZ", "");
        verifMap.put("DWDH", patientInfo.getWorkUnitPhone());
        verifMap.put("YB", patientInfo.getWorkUnitPostCode());
        verifMap.put("LXRXM", patientInfo.getContactPerson1());
        verifMap.put("GX", patientInfo.getContactPersonRel1());
//        verifMap.put("LXDZ_SHENG", "");
//        verifMap.put("LXDZ_SHI", "");
//        verifMap.put("LXDZ_XIAN", "");
//        verifMap.put("LXDZ_XXDZ", "");
        verifMap.put("DH", patientInfo.getContactPhoneNo1());
        verifMap.put("YBLX", patientInfo.getInsuranceType());
        verifMap.put("YBZFFS", patientInfo.getHiPaymtd());

// 病案首页住院相关信息对象
        MedrecordInhospInfo queryInhosp = new MedrecordInhospInfo();
        queryInhosp.setAdmissionNo(homePage.getAdmissionNo());
        List<MedrecordInhospInfo> medrecordInhospInfos = medrecordInhospInfoService.selectMedrecordInhospInfoList(queryInhosp);
        if (!ListUtil.isListEmpty(medrecordInhospInfos)) {
            verifMap.put("RYTJ", medrecordInhospInfos.get(0).getInHospChannel());
            verifMap.put("SJZYTS", medrecordInhospInfos.get(0).getActualzyday());
            verifMap.put("RYBF", medrecordInhospInfos.get(0).getRyhospRoom());
            verifMap.put("CYBF", medrecordInhospInfos.get(0).getCyhospRoom());
        }
        //诊断
        HomepageDiagnosis queryHomepageDiagnosis = new HomepageDiagnosis();
        queryHomepageDiagnosis.setAdmissionNo(homePage.getAdmissionNo());
        List<HomepageDiagnosis> homepageDiagnoses = homepageDiagnosisService.selectHomepageDiagnosisList(queryHomepageDiagnosis);
        if (!ListUtil.isListEmpty(homepageDiagnoses)) {
            HomepageDiagnosis homepageDiagnosis = homepageDiagnoses.get(0);
            verifMap.put("WBYY", homepageDiagnosis.getDamageName());
            verifMap.put("H23", homepageDiagnosis.getDamageCode());
            verifMap.put("BLZD", homepageDiagnosis.getPathologyDiagName());
            verifMap.put("JBMM", homepageDiagnosis.getPathologyDiagCode());
            verifMap.put("BLH", homepageDiagnosis.getPathologyNo());
            verifMap.put("SWHZSJ", homepageDiagnosis.getAutopsy());
        }

        HomepageDiagnosisExtend qryDiagExt = new HomepageDiagnosisExtend();
        qryDiagExt.setAdmissionNo(admissionNo);
        List<HomepageDiagnosisExtend> diagExts = homepageDiagnosisExtendDao.selectHomepageDiagnosisExtendList(qryDiagExt);
        //处理医保与临床的转换
        if (BusiConstants.SYSTEM_HOMEPAGE.equals(type)) {
            diagExts = diagnosisDictRelService.dealDiagYBAndGL(diagExts, "YB");
        }

        // 门（急）诊诊断-西医诊断
        HomepageDiagnosisExtend mzzdXy = this.getMzzdFromDiagExts(diagExts, BusiConstants.DIAGNOSIS_TYPE_A10000);
        if (StringUtils.isNotNull(mzzdXy)) {
            verifMap.put("MZZD", mzzdXy.getDiagnosisName());
            verifMap.put("JBBM", mzzdXy.getDiagnosisCode());
        }

//         门（急）诊诊断-中医诊断
//        HomepageDiagnosisExtend mzzdZy = this.getMzzdFromDiagExts(diagExts, BusiConstants.DIAGNOSIS_TYPE_A11000);
//        if (StringUtils.isNotNull(mzzdZy)) {
//            verifMap.put("MZZD_ZY", mzzdZy.getDiagnosisName());
//            verifMap.put("JBBM_ZY", mzzdZy.getDiagnosisCode());
//        }

        // 出院主要诊断
        HomepageDiagnosisExtend discDiagExt = this.getDiscMainDiagExt(diagExts);
        if (StringUtils.isNotNull(discDiagExt)) {
            verifMap.put("ZYZD", discDiagExt.getDiagnosisName());
            verifMap.put("JBDM", discDiagExt.getDiagnosisCode());
            verifMap.put("RYBQ", discDiagExt.getAdmCondType());
        }

        // 出院其他诊断
        List<HomepageDiagnosisExtend> discDiagExts = this.getOtherDiscDiagExt(diagExts);
        //  QTZD{n}  JBDM{n}
        if (!ListUtil.isListEmpty(discDiagExts)) {
            for (int i = 0; i < discDiagExts.size(); i++) {
                HomepageDiagnosisExtend extend = discDiagExts.get(i);
                int k = i + 1;
                String nameKey = "QTZD" + k;
                String codeKey = "JBDM" + k;
                String rybqKey = "RYBQ" + k;
                verifMap.put(nameKey, extend.getDiagnosisName());
                verifMap.put(codeKey, extend.getDiagnosisCode());
                verifMap.put(rybqKey, extend.getAdmCondType());
            }
        }
        //去除原本首页质控的费用信息
//        ListFee qryFee = new ListFee();
//        qryFee.setAdmissionNo(admissionNo);
//        List<ListFee> listFees = listFeeDao.selectListFeeList(qryFee);
//        // 费用
//        this.setListFeeToVerifMapHomepageUse(listFees, verifMap);

        ListOperation qryListOper = new ListOperation();
        qryListOper.setAdmissionNo(admissionNo);
        List<ListOperation> listOperations = listOperationDao.selectListOperationList(qryListOper);

        ListOperationDetail qryListOperDet = new ListOperationDetail();
        qryListOperDet.setAdmissionNo(admissionNo);
        List<ListOperationDetail> listOperDets = listOperationDetailDao.selectListOperationDetailList(qryListOperDet);
        //转换手术编码到医保版本
        if (BusiConstants.SYSTEM_HOMEPAGE.equals(type)) {
            listOperDets = operationDictRelService.dealOperYBAndGL(listOperDets, "YB");
        }
        // 获取主要手术
        ListOperation mainOper = this.getMainOper(listOperations, listOperDets);
        if (!ObjectUtils.isEmpty(mainOper)) {
            verifMap.put("SSJCZRQ", mainOper.getOperationDate());
            verifMap.put("SZ", mainOper.getOperationDoctorName());
            verifMap.put("YZ", mainOper.getFirstOperdoctorname());
            verifMap.put("EZ", mainOper.getSecondOperdoctorname());
            verifMap.put("MZFS", mainOper.getAnaesthesiaType());
            verifMap.put("MZYS", mainOper.getAnesthesiologistName());

//            verifMap.put("SSJCZKSSJ", mainOper.getOperationDate());
//            verifMap.put("SSJCZJSSJ", mainOper.getOperationFinishDate());
//            verifMap.put("MZKSSJ", mainOper.getAnaesthesiaStartDate());
//            verifMap.put("MZJSSJ", mainOper.getAnaesthesiaEndDate());
//            verifMap.put("SZYSDM", mainOper.getOperationDoctorCode());
//            verifMap.put("MZYSDM", mainOper.getAnesthesiologistCode());
        }

        Map<Long, ListOperationDetail> listOperDetMap = this.getMapOperDetailByOperId(listOperDets);
        // 获取主要手术详细
        ListOperationDetail mainOperDet = listOperDetMap.get(mainOper.getListOperationId());
        if (StringUtils.isNotNull(mainOperDet)) {
            verifMap.put("SSJCZMC", mainOperDet.getOperationName());
            verifMap.put("SSJCZBM", mainOperDet.getOperationCode());
            verifMap.put("SSJB", mainOperDet.getOperationLevel());
            verifMap.put("QKDJ", mainOperDet.getOperationIncisionClass());
            verifMap.put("QKYHLB", mainOperDet.getOperationHealClass());
        }

        // 获取其他手术列表
        List<ListOperation> listOperOth = this.getOtherOper(listOperations, listOperDets);

        if (!ListUtil.isListEmpty(listOperOth)) {
            for (int i = 0; i < listOperOth.size(); i++) {
                ListOperation operation = listOperOth.get(i);
                int k = i + 1;
                String SSJCZRQ = "SSJCZRQ" + k;
                verifMap.put(SSJCZRQ, operation.getOperationDate());
                String SZ = "SZ" + k;
                verifMap.put(SZ, operation.getOperationDoctorName());
                String YZ = "YZ" + k;
                verifMap.put(YZ, operation.getFirstOperdoctorname());
                String EZ = "EZ" + k;
                verifMap.put(EZ, operation.getSecondOperdoctorname());
                String MZFS = "MZFS" + k;
                verifMap.put(MZFS, operation.getAnaesthesiaType());
                String MZYS = "MZYS" + k;
                verifMap.put(MZYS, operation.getAnesthesiologistName());
            }
        }
        List<ListOperationDetail> otherOperDetail = this.getOtherOperDetail(listOperDets);
        if (!ListUtil.isListEmpty(listOperOth)) {
            for (int i = 0; i < otherOperDetail.size(); i++) {
                ListOperationDetail operationDetail = otherOperDetail.get(i);
                int k = i + 1;
                String SSJCZMC = "SSJCZMC" + k;
                verifMap.put(SSJCZMC, operationDetail.getOperationName());
                String SSJCZBM = "SSJCZBM" + k;
                verifMap.put(SSJCZBM, operationDetail.getOperationCode());
                String SSJB = "SSJB" + k;
                verifMap.put(SSJB, mainOperDet.getOperationLevel());
                String QKDJ = "QKDJ" + k;
                verifMap.put(QKDJ, mainOperDet.getOperationIncisionClass());
                String QKYHLB = "QKYHLB" + k;
                verifMap.put(QKYHLB, mainOperDet.getOperationHealClass());
            }
        }

        //添加费用数据
        List<ListFees> listFees = listFeesMapper.selectListFeesListByAdmissionNo(admissionNo);
        this.setListFeeToVerifMapVerifAuditUse(listFees, verifMap);
        //获取费用项数据 ListFeeDetail数据
        List<ListFeesDetail> listFeesDetails = listFeesDetailMapper.selectListFeesDetailByAdmission(admissionNo);
        this.setListFeesDetailToVerifMapVerifAuditUse(listFeesDetails, verifMap);

        return verifMap;
    }

    /*添加费用项目数据至MAP种*/
    private void setListFeesDetailToVerifMapVerifAuditUse(List<ListFeesDetail> listFeesDetails, Map<String, Object> verifMap) {
        Map<String, List<String>> map = new HashMap<>();
        if (!ListUtil.isListEmpty(listFeesDetails)) {
            int size = 1;
            List<String> feeList = new ArrayList<>();
            for (ListFeesDetail feeDetail : listFeesDetails) {
//                feeList.add(feeDetail.getItemCode());
//                feeList.add(feeDetail.getItemName());
//                feeList.add(feeDetail.getItemAmount().toString());
//                feeList.add(feeDetail.getItemUnit());
//                map.put("ListFeeDetail" + size, feeList);
                verifMap.put("ListFeeDetail" + size, feeDetail.getItemCode());
                verifMap.put("ListFeeDetailName" + size, feeDetail.getItemName());
                size++;
            }
        }

    }


    @Override
    @Transactional
    public Map<String, Object> saveVerifAuditBatchAndDumpOld(Long homePageId, Integer type) {
        Map<String, Object> resultMap = new HashMap<>();
        Map<String, Object> stringObjectMap = this.saveTranPojoToVerifAuditMap(homePageId, type);
        VerifAuditBatch verifAuditBatch = this.saveVerifAuditDataForMap(stringObjectMap, type);
        VerifAuditBatch qryBatch = new VerifAuditBatch();
        qryBatch.setObjId(verifAuditBatch.getObjId());
        qryBatch.setObjNbr(verifAuditBatch.getObjNbr());
        qryBatch.setObjOtherId(verifAuditBatch.getObjOtherId());
        qryBatch.setObjOtherNbr(verifAuditBatch.getObjOtherNbr());
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchService.selectVerifAuditBatchList(qryBatch);
        if (!ListUtil.isListEmpty(verifAuditBatches)) {
            for (VerifAuditBatch batch : verifAuditBatches) {
                if (batch.getVerifAuditBatchId().equals(verifAuditBatch.getVerifAuditBatchId())) {
                    continue;
                }
                VerifAuditBatchHis batchHis = new VerifAuditBatchHis();
                BeanUtils.copyProperties(batch, batchHis);
                batchHis.setDumpDate(new Date());
                batchHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                int i = verifAuditBatchHisDao.insertVerifAuditBatchHis(batchHis);
                if (i > 0) {
                    verifAuditBatchMapper.deleteVerifAuditBatchByVerifAuditBatchId(batch.getVerifAuditBatchId());
                    VerifAuditBatchDetail qryDet = new VerifAuditBatchDetail();
                    qryDet.setVerifAuditBatchId(batchHis.getVerifAuditBatchId());
                    List<VerifAuditBatchDetail> verifAuditBatchDetails = verifAuditBatchDetailDao.selectVerifAuditBatchDetailList(qryDet);
                    if (!ListUtil.isListEmpty(verifAuditBatchDetails)) {
                        for (VerifAuditBatchDetail detail : verifAuditBatchDetails) {
                            VerifAuditBatchDetailHis detailHis = new VerifAuditBatchDetailHis();
                            BeanUtils.copyProperties(detail, detailHis);
                            detailHis.setDumpDate(new Date());
                            detailHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                            int j = verifAuditBatchDetailHisDao.insertVerifAuditBatchDetailHis(detailHis);
                            if (j > 0) {
                                verifAuditBatchDetailDao.deleteVerifAuditBatchDetailByVerifAuditBatchDetailId(detail.getVerifAuditBatchDetailId());
                            }
                        }
                    }
                }
            }
        }
        resultMap.put("verifAuditBatch", verifAuditBatch);
        return resultMap;
    }

    //添加费用数据到审核map数据中
    private void setListFeeToVerifMapVerifAuditUse(List<ListFees> listFeess, Map<String, Object> verifMap) {
        for (ListFees listFees : listFeess) {
            List<String> attrList = new ArrayList<>();
            String itemTypeId = listFees.getItemTypeId();
            verifMap.put(listFees.getItemId(), listFees.getCosts());
            if (BusiConstants.LIST_FEE_FEETYPE_10010001.equals(listFees.getItemId()))
                verifMap.put("ZFY", listFees.getCosts());
        }
    }

    private HomepageDiagnosisExtend getMzzdFromDiagExts(List<HomepageDiagnosisExtend> list, String diagType) {
        HomepageDiagnosisExtend res = null;
        for (HomepageDiagnosisExtend ext : list) {
            if (BusiConstants.DIAG_FIELD_1000.equalsIgnoreCase(ext.getDiagField())) {
                if (diagType.equalsIgnoreCase(ext.getDiagnosisType())) {
                    res = ext;
                }
            }
        }
        return res;
    }

    private HomepageDiagnosisExtend getDiscMainDiagExt(List<HomepageDiagnosisExtend> list) {
        HomepageDiagnosisExtend discMainDiagExt = null;
        for (HomepageDiagnosisExtend diagExt : list) {
            if (BusiConstants.DIAG_FIELD_2000.equalsIgnoreCase(diagExt.getDiagField())) {
                if (BusiConstants.MAINDIAG_FLAG_1.equalsIgnoreCase(diagExt.getMaindiagFlag())) {
                    discMainDiagExt = diagExt;
                }
            }
        }
        return discMainDiagExt;
    }

    private List<HomepageDiagnosisExtend> getOtherDiscDiagExt(List<HomepageDiagnosisExtend> list) {
        List<HomepageDiagnosisExtend> exts = new ArrayList<>();
        for (HomepageDiagnosisExtend diagExt : list) {
            if (BusiConstants.DIAG_FIELD_2000.equalsIgnoreCase(diagExt.getDiagField())) {
                if (BusiConstants.MAINDIAG_FLAG_0.equalsIgnoreCase(diagExt.getMaindiagFlag())) {
                    exts.add(diagExt);
                }
            }
        }
        return exts;
    }

    //单独添加ListFee到verifMap中
    private void setListFeeToVerifMapHomepageUse(List<ListFee> listFees, Map<String, Object> verifMap) {
        for (ListFee fee : listFees) {
            String itemTypeId = fee.getItemTypeId();
            if (StringUtils.isEmpty(itemTypeId)) {
                itemTypeId = fee.getItemId();
            }
            if (BusiConstants.FEE_TYPE_ITEM_ID_NAMES_HOMEPAGE.containsKey(itemTypeId)) {
                String colu = BusiConstants.FEE_TYPE_ITEM_ID_COLUMN_HOMEPAGE.get(itemTypeId);
                verifMap.put(colu, fee.getCosts());
            } else {

            }
        }
    }

    private ListOperation getMainOper(List<ListOperation> list, List<ListOperationDetail> details) {
        ListOperation oper = new ListOperation();
        Long listOperationId = null;
        if (details != null) {
            for (ListOperationDetail e : details) {
                if ("1".equalsIgnoreCase(e.getIsMajorIden())) {
                    listOperationId = e.getListOperationId();
                }
            }
            if (list != null) {
                for (ListOperation e : list) {
                    if (listOperationId.equals(e.getListOperationId())) {
                        oper = e;
                    }
                }
            }
        }
        return oper;
    }

    private Map<Long, ListOperationDetail> getMapOperDetailByOperId(List<ListOperationDetail> lists) {
        Map<Long, ListOperationDetail> result = new HashMap<>();
        if (lists != null) {
            for (ListOperationDetail detail : lists) {
                result.put(detail.getListOperationId(), detail);
            }
        }
        return result;
    }

    private List<ListOperation> getOtherOper(List<ListOperation> list, List<ListOperationDetail> details) {
        List<ListOperation> opers = new ArrayList<>();
        Long listOperationId = null;
        if (details != null) {
            for (ListOperationDetail e : details) {
                if ("1".equalsIgnoreCase(e.getIsMajorIden())) {
                    listOperationId = e.getListOperationId();
                }
            }
            if (list != null) {
                for (ListOperation e : list) {
                    if (!listOperationId.equals(e.getListOperationId())) {
                        opers.add(e);
                    }
                }
            }
        }
        return opers;
    }

    /*获取其他手术详细信息*/
    private List<ListOperationDetail> getOtherOperDetail(List<ListOperationDetail> listOperDets) {
        List<ListOperationDetail> opers = new ArrayList<>();
        Long listOperationId = null;
        if (listOperDets != null) {
            for (ListOperationDetail e : listOperDets) {
                if (!"1".equalsIgnoreCase(e.getIsMajorIden())) {
                    opers.add(e);
                }
            }
        }
        return opers;
    }

    /**
     * @description: Map类型入参的校验规则
     * @Param : paramMap
     * @Date: 2023/6/12 9:28
     * @Return: VerifAuditBatch
     */
    @Transactional(propagation = Propagation.REQUIRED)
    public VerifAuditBatch saveVerifAuditDataForMap(Map<String, Object> paramMap, Integer type) {
        /**
         * 1、参数转换和入参准备
         * 2、调用入参准备服务
         * 3、循环调用单项服务
         * 4、调用结果汇总服务
         * 5、返回结果
         */
        VerifAuditBatch verifAuditBatch = new VerifAuditBatch();
        // 应用的方法名称
        String applyMethod = MapUtils.getString(paramMap, "applyMethod");
        if (StringUtils.isEmpty(applyMethod)) {
            applyMethod = "-9999";
        }
        String ruleDictNbr = MapUtils.getString(paramMap, "ruleDictNbr");
        VerifAuditRuleDict qryVeri = new VerifAuditRuleDict();
        qryVeri.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        if (BusiConstants.SYSTEM_HOMEPAGE.equals(type)) {
            qryVeri.setApplyMethod(applyMethod);
        }
        if (StringUtils.isNotEmpty(ruleDictNbr)) {
            qryVeri.setRuleDictNbr(ruleDictNbr);
        }
        List<VerifAuditRuleDict> veriDicts = verifAuditRuleDictService.selectVerifAuditRuleDictList(qryVeri);
        //
        if (veriDicts == null && veriDicts.size() == 0) {
            // TODO 是否记录一个空的流水。
            return verifAuditBatch;
        }
        this.copyToVerifAuditBatch(veriDicts, verifAuditBatch, paramMap);
        verifAuditBatch = saveVerifAuditBatchAlong(verifAuditBatch);
        for (VerifAuditRuleDict veriDict : veriDicts) {
            this.saveVerifAuditDataSingle(veriDict, verifAuditBatch, paramMap, type);
        }

        // 调用结果汇总服务
        VerifAuditBatchDetail qryDet = new VerifAuditBatchDetail();
        qryDet.setVerifAuditBatchId(verifAuditBatch.getVerifAuditBatchId());
        List<VerifAuditBatchDetail> verifAuditBatchDetails = verifAuditBatchDetailService.selectVerifAuditBatchDetailList(qryDet);
        if (ListUtil.isListEmpty(verifAuditBatchDetails)) {
            VerifAuditBatch updateBatch = new VerifAuditBatch();
            updateBatch.setVerifAuditBatchId(verifAuditBatch.getVerifAuditBatchId());
            updateBatch.setIsIllegal(BusiConstants.IS_ILLEGAL_FALSE);
            updateBatch.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
            verifAuditBatchService.updateVerifAuditBatch(updateBatch);
        } else {
            //统计更新综合表数据
            VerifAuditBatch updateBatch = new VerifAuditBatch();
            updateBatch.setVerifAuditBatchId(verifAuditBatch.getVerifAuditBatchId());
            updateBatch.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
            if (!ObjectUtils.isEmpty(paramMap.get("ZFY"))) {
                updateBatch.setTotalAmount(new BigDecimal(String.valueOf(paramMap.get("ZFY"))));
            }
            //关闭排序
            // VerifAuditBatchDetail filterMainDetail = this.getFilterMainDetail(verifAuditBatchDetails);
            this.DealBatchDetailToBatch(verifAuditBatchDetails, updateBatch);
            verifAuditBatchService.updateVerifAuditBatch(updateBatch);
        }

        verifAuditBatch = verifAuditBatchService.selectVerifAuditBatchByVerifAuditBatchId(verifAuditBatch.getVerifAuditBatchId());
        verifRuleMultiService.saveVerifType(Long.parseLong(String.valueOf(paramMap.get("objId"))), type);
        return verifAuditBatch;
    }

    //计算审核统计结果
    private void DealBatchDetailToBatch(List<VerifAuditBatchDetail> verifAuditBatchDetails, VerifAuditBatch updateBatch) {
        BigDecimal totalAmount = new BigDecimal(0);
        for (VerifAuditBatchDetail verifAuditBatchDetail : verifAuditBatchDetails) {
            BigDecimal illegalAmount = verifAuditBatchDetail.getIllegalAmount();
            if (illegalAmount != null) {
                totalAmount.add(illegalAmount);
            }
        }
        updateBatch.setTotalAmountIllegal(totalAmount);
    }

    /* 单独处理每条审核数据*/
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public VerifAuditBatchDetail saveVerifAuditDataSingle(VerifAuditRuleDict veriDict, VerifAuditBatch verifAuditBatch, Map<String, Object> paramMap, Integer type) {
        /**
         * 1、规则字典信息不为空.
         * 2、校验规则前置条件
         * 3、满足前置条件继续执行校验内容
         * 4、校验内容
         * 5、记录校验内容结果
         */
        VerifAuditBatchDetail verifAuditDetail = new VerifAuditBatchDetail();

        // 1、校验规则字典信息不为空.
        boolean paramCheck = true;
        if (veriDict == null) {
            paramCheck = false;
        }
        String enColumnName = veriDict.getEnColumnName();
        String ruleDictNbr = veriDict.getRuleDictNbr();
        if (StringUtils.isEmpty(enColumnName) || StringUtils.isEmpty(ruleDictNbr)) {
            paramCheck = false;
        }
        if (!paramCheck) {
            // TODO 校验失败
        }
        //2、校验规则前置条件
        VerifAuditPrecondColumnRel qryPreColuRel = new VerifAuditPrecondColumnRel();
        qryPreColuRel.setVerifAuditRuleDictId(veriDict.getVerifAuditRuleDictId());
        qryPreColuRel.setRuleDictNbr(ruleDictNbr);
        //qryPreColuRel.setVerifColumnName(enColumnName);
        qryPreColuRel.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<VerifAuditPrecondColumnRel> preColuRels = verifAuditPrecondColumnRelService.selectVerifAuditPrecondColumnRelList(qryPreColuRel);
        if (preColuRels != null && preColuRels.size() > 0) {
            Boolean preResult = this.verifPreconditions(preColuRels, paramMap, veriDict.getVerifAuditRulePreExpression());
            if (!preResult) {
                // 不满足前置条件直接校验通过
                return verifAuditDetail;
            }
        }
        //3、校验内容(true代码该规则被打印，false不打印)
        Boolean coluResult = this.verifAuditColumn(veriDict, verifAuditBatch, paramMap, type);

        return verifAuditDetail;

    }

    /*校验审核的正文条件(整体)*/
    private Boolean verifAuditColumn(VerifAuditRuleDict veriDict, VerifAuditBatch verifAuditBatch, Map<String, Object> paramMap, Integer type) {
        String expression = veriDict.getVerifAuditRuleExpression();
        if (StringUtils.isNotEmpty(expression)) {
            // 初始化Jexl构造器
            JexlBuilder jexlBuilder = new JexlBuilder();
            // 创建Jexl表达式引擎
            JexlEngine jexlEngine = jexlBuilder.create();
            VerifAuditColumnRel queryAuditColRel = new VerifAuditColumnRel();
            queryAuditColRel.setVerifAuditRuleDictId(veriDict.getVerifAuditRuleDictId());
            List<VerifAuditColumnRel> verifAuditColumnRels = verifAuditColumnRelService.selectVerifAuditColumnRelList(queryAuditColRel);
            //去除所有不用出现的B列类型
            this.deleteColumnRel(verifAuditColumnRels, paramMap);
            if (!ListUtil.isListEmpty(verifAuditColumnRels)) {
                for (VerifAuditColumnRel verifAuditColumnRel : verifAuditColumnRels) {
                    //校验多个Code
                    Boolean flag = false;
                    List<String> codes = this.getCodes(paramMap, verifAuditColumnRel.getVerifColumnName());
                    if (!ListUtil.isListEmpty(codes)) {
                        for (String code : codes) {
                            verifAuditColumnRel.setVerifColumnName(code);
                            flag = this.verifAuditColumnSingle(verifAuditColumnRel, paramMap, veriDict, verifAuditBatch, type);
                            if (flag) {
                                break;
                            }
                        }
                    } else {
                        flag = this.verifAuditColumnSingle(verifAuditColumnRel, paramMap, veriDict, verifAuditBatch, type);
                    }
                    expression = expression.replace(verifAuditColumnRel.getColumnValueRelation(), new StringBuffer(String.valueOf(flag)));
                }
            }
            expression = this.dealExpression(expression);
            JexlScript jexlScript = jexlEngine.createScript(expression);
            // 创建Jexl表达式变量上下文
            JexlContext jexlContext = new MapContext();
            Object execute = jexlScript.execute(jexlContext);
            String s = String.valueOf(execute);
            //如果正文检验结果为ture，打印该规则
            if (s.equals("true")) {
                this.saveColumRelDatail(Boolean.valueOf(s), veriDict, verifAuditBatch, new HashMap<>(), paramMap);
            }
            //s为true表示报出
            return s.equals("true");
        }
        return true;
    }

    //去除不需要的规则
    private void deleteColumnRel(List<VerifAuditColumnRel> verifAuditColumnRels, Map<String, Object> paramMap) {
        List<String> codeNbr = (List<String>) paramMap.get("packagesIds");
        if (!ListUtil.isListEmpty(codeNbr)) {
            Iterator<VerifAuditColumnRel> iterator = verifAuditColumnRels.iterator();
            while (iterator.hasNext()) {
                VerifAuditColumnRel next = iterator.next();
                String rangeAttrNbr = next.getRangeAttrNbr();
                if (StringUtils.isNotEmpty(rangeAttrNbr)) {
                    if (!rangeAttrNbr.trim().equals(codeNbr.get(0).trim())) {
                        iterator.remove();
                    }
                }
            }
        }
    }

    /*校验审核的前置条件(整体)*/
    private Boolean verifPreconditions(List<VerifAuditPrecondColumnRel> preColuRels, Map<String, Object> paramMap, String expression) {
        if (StringUtils.isNotEmpty(expression)) {
            // 初始化Jexl构造器
            JexlBuilder jexlBuilder = new JexlBuilder();
            // 创建Jexl表达式引擎
            JexlEngine jexlEngine = jexlBuilder.create();
            for (VerifAuditPrecondColumnRel verifAuditPrecondColumnRel : preColuRels) {
                //校验多个Code
                Boolean flag = false;
                List<String> codes = this.getCodes(paramMap, verifAuditPrecondColumnRel.getVerifColumnName());
                if (!ListUtil.isListEmpty(codes)) {
                    for (String code : codes) {
                        verifAuditPrecondColumnRel.setVerifColumnName(code);
                        flag = this.verifPreconditionsSingle(verifAuditPrecondColumnRel, paramMap);
                        if (flag) {
                            break;
                        }
                    }
                } else {
                    flag = this.verifPreconditionsSingle(verifAuditPrecondColumnRel, paramMap);
                }
                //Boolean flag = this.verifPreconditionsSingle(verifAuditPrecondColumnRel, paramMap);
                expression = expression.replace(verifAuditPrecondColumnRel.getColumnValueRelation(), new StringBuffer(String.valueOf(flag)));
            }
            expression = this.dealExpression(expression);
            JexlScript jexlScript = jexlEngine.createScript(expression);
            // 创建Jexl表达式变量上下文
            JexlContext jexlContext = new MapContext();
            Object execute = jexlScript.execute(jexlContext);
            String s = String.valueOf(execute);
            //s为true表示前置条件通过
            return s.equals("true");
        }
        return true;
    }

    //处理公式默认为true
    private String dealExpression(String expression) {
        String[] strings = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "G", "K", "L", "M", "N", "O", "P"};
        List<String> stringCode = Arrays.asList(strings);
        for (String s : strings) {
            expression = expression.replace(s, "true");
        }
        return expression;
    }

    /*校验审核的正文条件*/
    private Boolean verifAuditColumnSingle(VerifAuditColumnRel columnRel, Map<String, Object> paramMap, VerifAuditRuleDict veriDict, VerifAuditBatch verifAuditBatch, Integer type) {
        boolean preResult = false;
        String verifColumnName = columnRel.getVerifColumnName();
        Object verifColuObj = paramMap.get(verifColumnName);
        String relType = columnRel.getRelType();
        // 根据类型判断关联项的内容
        if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_A)) {
            preResult = this.judgeColuTypeA(columnRel, paramMap, veriDict, verifAuditBatch);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_B)) {
            preResult = this.judgeColuTypeB(columnRel, paramMap, veriDict, verifAuditBatch);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_C)) {
            preResult = this.judgeColuTypeC(columnRel, paramMap, veriDict, verifAuditBatch);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_D)) {
            preResult = this.judgeColuTypeD(columnRel, paramMap, veriDict, verifAuditBatch);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_E)) {
            preResult = this.judgeColuTypeE(columnRel, paramMap, veriDict, verifAuditBatch, type);
        } else {
            // TODO  确认没有的类型
        }

        return preResult;
    }

    //校验正文D类
    private boolean judgeColuTypeD(VerifAuditColumnRel columnRel, Map<String, Object> paramMap, VerifAuditRuleDict veriDict, VerifAuditBatch verifAuditBatch) {
        return true;
    }

    //校验正文D类
    private boolean judgeColuTypeE(VerifAuditColumnRel columnRel, Map<String, Object> paramMap, VerifAuditRuleDict veriDict, VerifAuditBatch verifAuditBatch, Integer type) {
        String relType = columnRel.getRelType();
        if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E00000)) {
            //判断中药饮片限复方  SS01A005
            boolean flag = this.feeDetailContainCode(paramMap, new ArrayList<String>() {{
                add("ZY0002");
            }});
            if (!flag) {
                return false;
            }
            //判断费用类型
            String feeType = (String) paramMap.get("FYMXLX");
            List<String> codes = new ArrayList<>();
            if ("1".equals(feeType)) {
                //门诊
                codes = this.getCodes(paramMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
            } else if ("2".equals(feeType)) {
                //住院
                List<MedicalHomePage> homePages = this.judgeNumInNomTime(paramMap, 1);
                for (MedicalHomePage homePage : homePages) {
                    Map<String, Object> lastParamMap = this.saveTranPojoToVerifAuditMap(homePage.getMedicalHomePageId(), type);
                    List<String> codesNew = this.getActualCodes(lastParamMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
                    codes.addAll(codesNew);
                }
            }
            List<String> rangeCodesB = new ArrayList<>();
            List<String> codeB = new ArrayList<>();
            codeB.add("ZY0003");
            rangeCodesB = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(codeB).stream().map(VerifAuditConfigDict::getItemCode).collect(Collectors.toList());
            boolean bFlag = false;
            for (String rangeCode : rangeCodesB) {
                for (String code : codes) {
                    if (rangeCode.contains(code)) {
                        bFlag = true;
                    }
                }
            }
            if (bFlag) {
                return true;
            }
            return false;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E10000)) {
            //单独处理（门诊频次异常） SS03A001
            //判断离休
            Object RYLBObj = paramMap.get("RYLB");
            String RYLB = "";
            if (RYLBObj != null) {
                RYLB = (String) RYLBObj;
            }
            if (RYLB.equals("离休")) {
                return false;
            }
            //判断科室
            Object CYKBObj = paramMap.get("CYKB");
            String deptCode = String.valueOf(CYKBObj == null ? "" : CYKBObj);
            List<String> deptCodes = new ArrayList<>();
            deptCodes.add("A12");
            deptCodes.add("高压氧科");
            deptCodes.add("A21");
            deptCodes.add("血透门诊");
            deptCodes.add("A01");
            deptCodes.add("烧伤科");
            deptCodes.add("A50");
            if (deptCodes.contains(deptCode)) {
                return false;
            }
            boolean flag = this.feeDetailContainCode(paramMap, new ArrayList<String>() {{
                add("ZL0068");
                add("ZL0069");
            }});
            if (flag) {
                return flag;
            }
//判断时间范围
            String columnValueTarget = columnRel.getColumnValueTarget();
            Integer frequency = this.judgeNumInNomTime(paramMap, Integer.valueOf(columnValueTarget)).size();
            //判断就诊次数
            String st = columnRel.getRelColumnSt();
            if (frequency > Integer.valueOf(st)) {
                return true;
            }
            // this.saveColumRelDatail(true, veriDict, verifAuditBatch, new HashMap<>(), paramMap);
            return false;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E20000)) {
            //单独处理分解住院  SS03B001
            //判断七日范围
            List<MedicalHomePage> homePages = this.judgeNumInNomTime(paramMap, 7);
            if (homePages.size() < 2) {
                return false;
            }
            //判断抢救类项目 ZL0068
            boolean QJFlag = this.feeDetailContainCode(paramMap, new ArrayList<String>() {{
                add("ZL0068");
            }});
            if (QJFlag) {
                return false;
            }
            //判断是否同一医院
            if (!homePages.get(0).getHospitalId().equals(homePages.get(1).getHospitalId())) {
                return false;
                //this.saveColumRelDatail(true, veriDict, verifAuditBatch, new HashMap<>(), paramMap);
            }
            paramMap.put("oneFlag", true);
            //获取上一份费用明细
            Map<String, Object> lastParamMap = this.saveTranPojoToVerifAuditMap(homePages.get(1).getMedicalHomePageId(), type);
            boolean ZLFlag = this.feeDetailContainCode(lastParamMap, new ArrayList<String>() {{
                add("ZL0070");
            }});
            if (ZLFlag) {
                paramMap.put("twoFlag", true);
                // this.saveColumRelDatail(true, veriDict, verifAuditBatch, new HashMap<>(), paramMap);
                return true;
            }
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E21000)) {
            //判断不合理入院-低标准入院  SS03B003
            //判断离院方式
            String lyfs = (String) paramMap.get("LYFS");
            if (!lyfs.equals("1")) {
                return false;
            }
            //排除 明细中含“手术费”的项目或首页住院费用“手术治疗费”大于300的病例
            BigDecimal sszlf = (BigDecimal) paramMap.get("10030007");
            if (sszlf.compareTo(new BigDecimal(300)) > 0) {
                return false;
            }
            //判断费用明细是否包含指定范围
            //List<String> codes = this.getCodes(paramMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
            List<String> codes = this.getActualCodes(paramMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
            VerifAuditMedicalPackage queryMedPackage = new VerifAuditMedicalPackage();
            queryMedPackage.setRuleDictNbr("SS03B003");
            List<String> rangeCodes = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageList(queryMedPackage).stream().map(VerifAuditMedicalPackage::getMedicalPageCodeA).collect(Collectors.toList());
            List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
            List<String> itemCodes = new ArrayList<>();
            if (!ListUtil.isListEmpty(verifAuditConfigDicts)) {
                for (VerifAuditConfigDict verifAuditConfigDict : verifAuditConfigDicts) {
                    itemCodes.add(verifAuditConfigDict.getItemCode());
                }
            }
            for (String code : codes) {
                if (itemCodes.contains(code)) {
                    return false;
                }
            }
            //判断住院天数是否低于设定天数
            String zyts = (String) paramMap.get("ZYTS");
            if (Integer.valueOf(zyts) > 3) {
                return false;
            }
            //判断住院费用低于设定值（初始设定1000元）
            BigDecimal zfy = (BigDecimal) paramMap.get("ZFY");
            if (zfy.compareTo(new BigDecimal(1000)) > 0) {
                return false;
            }
            return true;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E22000)) {
            //不合理转院  SS03B004
            //获取配置包数据
            VerifAuditMedicalPackage queryMedPackage = new VerifAuditMedicalPackage();
            queryMedPackage.setRuleDictNbr("SS03B004");
            List<VerifAuditMedicalPackage> verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageList(queryMedPackage);
            List<String> rangeCodesA = new ArrayList<>();
            List<String> alist = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeA).collect(Collectors.toList());
            //A种最后一个为抢救类，放到B中
            String excludeTran = alist.get(alist.size() - 1);
            List<String> blist = new ArrayList<>();
            blist.add(excludeTran);
            alist.remove(alist.size() - 1);
            if (!ListUtil.isListEmpty(alist)) {
                rangeCodesA = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(alist).stream().map(VerifAuditConfigDict::getItemCode).collect(Collectors.toList());
            }
            List<String> rangeCodesB = new ArrayList<>();
            if (!ListUtil.isListEmpty(blist)) {
                rangeCodesB = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(blist).stream().map(VerifAuditConfigDict::getItemCode).collect(Collectors.toList());
            }
            //获取数据
            MedicalHomePage queryMedical = new MedicalHomePage();
            queryMedical.setAdmissionNo((String) paramMap.get("objOtherId"));
            List<MedicalHomePage> homePages = medicalHomePageDao.selectMedicalHomePageList(queryMedical);
            List<String> codes = new ArrayList<>();
            for (MedicalHomePage homePage : homePages) {
                Map<String, Object> lastParamMap = this.saveTranPojoToVerifAuditMap(homePage.getMedicalHomePageId(), type);
                List<String> codesNew = this.getActualCodes(lastParamMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
                codes.addAll(codesNew);
            }
            //获取本次住院及上次住院
            homePages = homePages.stream().sorted((x1, x2) -> {
                long day1 = x1.getDischargeDate().getTime() / (1000 * 60 * 60 * 24) + 1;
                long day2 = x2.getDischargeDate().getTime() / (1000 * 60 * 60 * 24) + 1;
                return (int) (-(day1 - day2));
            }).collect(Collectors.toList());
            //不包含前置条件 false不通过
            if (homePages.size() >= 2) {
                //判断入院间隔
                MedicalHomePage homepageOld = homePages.get(0);
                MedicalHomePage homepageNew = homePages.get(1);
                Date dischargeDateOld = homepageOld.getDischargeDate();
                Date dischargeDateNew = homepageNew.getDischargeDate();
                if (dischargeDateNew != null && dischargeDateNew != null) {
                    int days = DateUtils.differentDaysByMillisecondAbs(dischargeDateOld, dischargeDateNew);
                    if (days > Integer.parseInt(columnRel.getColumnValueTarget())) {
                        return false;
                    }
                    //判断不合理转院可疑诊疗范围
                    boolean aFlag = false;
                    for (String rangeCode : rangeCodesA) {
                        for (String code : codes) {
                            if (rangeCode.contains(code)) {
                                aFlag = true;
                            }
                        }
                    }
                    if (!aFlag) {
                        return false;
                    }
                    //判断是否住院是否同一家医院
                    String hospitalId = homepageOld.getHospitalId();
                    if (hospitalId != null) {
                        if (hospitalId.equals(homepageNew.getHospitalId())) {
                            return false;
                        }
                    }
                }
                Map<String, Object> oldMap = this.saveTranPojoToVerifAuditMap(homepageOld.getMedicalHomePageId(), type);
                List<String> oldCodes = this.getActualCodes(oldMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
                //判断抢救类范围
                boolean bFlag = false;
                for (String rangeCode : rangeCodesB) {
                    for (String code : oldCodes) {
                        if (rangeCode.contains(code)) {
                            bFlag = true;
                        }
                    }
                }
                if (bFlag) {
                    return true;
                }
            }
            return false;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E30000)) {
            //单独处理  诊疗项目互斥  SS04B001
            //获取24小时内所有编码
            List<MedicalHomePage> homePages = this.judgeNumInNomTime(paramMap, 1);
            List<String> codes = new ArrayList<>();
            for (MedicalHomePage homePage : homePages) {
                Map<String, Object> lastParamMap = this.saveTranPojoToVerifAuditMap(homePage.getMedicalHomePageId(), type);
                List<String> codesNew = this.getActualCodes(lastParamMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
                codes.addAll(codesNew);
            }
            //获取编码对应集合
            VerifAuditMedicalPackage queryMedPackage = new VerifAuditMedicalPackage();
            queryMedPackage.setRuleDictNbr("SS04B001");
            List<String> rangeCodes = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageList(queryMedPackage).stream().map(VerifAuditMedicalPackage::getMedicalPageCodeA).collect(Collectors.toList());
            Map<String, List<String>> map = new HashMap<>();
            List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
            if (!ListUtil.isListEmpty(verifAuditConfigDicts)) {
                for (VerifAuditConfigDict verifAuditConfigDict : verifAuditConfigDicts) {
                    String itemCode = verifAuditConfigDict.getItemCode();
                    String codeNbr = verifAuditConfigDict.getCodeNbr();
                    if (map.containsKey(codeNbr)) {
                        map.get(codeNbr).add(itemCode);
                    } else {
                        List<String> list = new ArrayList<>();
                        list.add(itemCode);
                        map.put(codeNbr, list);
                    }
                }
            }
            //判断单独数据包是否包含两种数据
            for (Map.Entry<String, List<String>> m : map.entrySet()) {
                List<String> value = m.getValue();
                int number = 0;
                for (String code : codes) {
                    if (value.contains(code)) {
                        number++;
                    }
                }
                if (number >= 2) {
                    //  this.saveColumRelDatail(true, veriDict, verifAuditBatch, new HashMap<>(), paramMap);
                    return true;
                }
            }
            return false;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E40000)) {
            // SS04D001 重复收费
            List<String> codeNbr = (List<String>) paramMap.get("packagesIds");
            List<VerifAuditMedicalPackage> verifAuditMedicalPackages = new ArrayList<>();
            if (!ListUtil.isListEmpty(codeNbr)) {
                verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageListAndCodeNbr(32l, codeNbr);
            }
            List<String> rangeCodes = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeB).collect(Collectors.toList());
            List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
            List<String> Blist = new ArrayList<>();
            if (!ListUtil.isListEmpty(verifAuditConfigDicts)) {
                for (VerifAuditConfigDict verifAuditConfigDict : verifAuditConfigDicts) {
                    Blist.add(verifAuditConfigDict.getItemCode());
                }
            }
            //均采用同日
            List<MedicalHomePage> homePages = this.judgeNumInNomTime(paramMap, 1);
            List<String> codes = new ArrayList<>();
            for (MedicalHomePage homePage : homePages) {
                Map<String, Object> lastParamMap = this.saveTranPojoToVerifAuditMap(homePage.getMedicalHomePageId(), type);
                List<String> codesNew = this.getActualCodes(lastParamMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
                codes.addAll(codesNew);
                if (verifAuditMedicalPackages.get(0).getStatisPeriodOutpatientName().equals("次")) {
                    break;
                }
            }
            for (String rangeCode : Blist) {
                for (String code : codes) {
                    if (rangeCode.contains(code)) {
                        //   this.saveColumRelDatail(true, veriDict, verifAuditBatch, new HashMap<>(), paramMap);
                        return true;
                    }
                }
            }
            return false;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E41000)) {
            //收费超住院天数  SS04D002
            //处理前置条件
            VerifAuditMedicalPackage queryMedPackage = new VerifAuditMedicalPackage();
            queryMedPackage.setRuleDictNbr("SS04D002");
            List<VerifAuditMedicalPackage> verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageList(queryMedPackage);
            ;
            List<String> rangeCodesA = new ArrayList<>();
            List<String> alist = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeA).collect(Collectors.toList());
            if (!ListUtil.isListEmpty(alist)) {
                rangeCodesA = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(alist).stream().map(VerifAuditConfigDict::getItemCode).collect(Collectors.toList());
            }
            List<String> codes = this.getActualCodes(paramMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
            //不包含前置条件 false不通过
            int number = 0;
            for (String rangeCode : rangeCodesA) {
                for (String code : codes) {
                    if (rangeCode.contains(code)) {
                        number++;
                    }
                }
            }
            Date inDate = (Date) paramMap.get("RYSJ");
            Date outDate = (Date) paramMap.get("CYSJ");
            int day = 0;
            if (inDate != null && outDate != null) {
                day = DateUtils.differentDaysByMillisecondAbs(inDate, outDate);
            }
            if (number > day) {
                paramMap.put("oneFlag", true);
                return true;
            }
            return false;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E42000)) {
            //收费超住院小时数  SS04D003
            //处理前置条件
            VerifAuditMedicalPackage queryMedPackage = new VerifAuditMedicalPackage();
            queryMedPackage.setRuleDictNbr("SS04D003");
            List<VerifAuditMedicalPackage> verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageList(queryMedPackage);
            ;
            Map<String, List<String>> map = new HashMap<>();
            List<String> rangeCodesA = new ArrayList<>();
            //获取对应的计价单位和时间
            if (!ListUtil.isListEmpty(verifAuditMedicalPackages)) {
                for (VerifAuditMedicalPackage ver : verifAuditMedicalPackages) {
                    List<String> queryList = new ArrayList<>();
                    queryList.add(ver.getMedicalPageCodeA());
                    rangeCodesA = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(queryList).stream().map(VerifAuditConfigDict::getItemCode).collect(Collectors.toList());
                    map.put(ver.getMedicalPageNumA(), rangeCodesA);
                }
            }
            //处理正文
            List<String> codes = this.getActualCodes(paramMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
            //todo 获取末次费用发生明细时间
            Date lastFeeTime = (Date) paramMap.get("lastFeeTime");
            Date inHospitalTime = (Date) paramMap.get("RYSJ");
            if (lastFeeTime == null || inHospitalTime == null) {
                return false;
            }
            int day = DateUtils.differentDaysByMillisecondAbs(lastFeeTime, inHospitalTime);
            int hour = 24 * (day + 1);
            //不包含前置条件 false不通过
            int feeHour = 0;
            for (Map.Entry<String, List<String>> hourMap : map.entrySet()) {
                Double time = Double.parseDouble(hourMap.getKey());
                List<String> value = hourMap.getValue();
                for (String s : value) {
                    if (codes.contains(s)) {
                        hour += time;
                    }
                }
            }
            if (feeHour > hour) {
                return true;
            }
            return false;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E50000)) {
            //SS04B005  诊疗项目限适应症
            //处理前置条件
            List<VerifAuditMedicalPackage> verifAuditMedicalPackages = new ArrayList<>();
            List<String> rangeCodesA = new ArrayList<>();
            List<String> alist = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeA).collect(Collectors.toList());
            if (!ListUtil.isListEmpty(alist)) {
                rangeCodesA = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(alist).stream().map(VerifAuditConfigDict::getItemCode).collect(Collectors.toList());
            }
            List<String> rangeCodesB = new ArrayList<>();
            List<String> blist = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeB).collect(Collectors.toList());
            if (!ListUtil.isListEmpty(blist)) {
                rangeCodesB = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(alist).stream().map(VerifAuditConfigDict::getItemCode).collect(Collectors.toList());
            }
            //处理正文
            List<MedicalHomePage> homePages = this.judgeNumInNomTime(paramMap, 1);
            List<String> codes = new ArrayList<>();
            List<String> diagCodes = new ArrayList<>();
            for (MedicalHomePage homePage : homePages) {
                Map<String, Object> lastParamMap = this.saveTranPojoToVerifAuditMap(homePage.getMedicalHomePageId(), type);
                List<String> codesNew = this.getActualCodes(lastParamMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
                codes.addAll(codesNew);
                List<String> diagNew = this.getActualCodes(lastParamMap, BusiConstants.AUDIT_RANGE_ALL_DIAG);
                diagCodes.addAll(diagNew);
                if (verifAuditMedicalPackages.get(0).getStatisPeriodOutpatientName().equals("次")) {
                    break;
                }
            }
            //不包含前置条件 false不通过
            boolean aFlag = false;
            for (String rangeCode : rangeCodesA) {
                for (String code : codes) {
                    if (rangeCode.contains(code)) {
                        aFlag = true;
                    }
                }
            }
            if (!aFlag) {
                return false;
            }
            //包含正文条件 true通过
            boolean bFlag = false;
            for (String rangeCode : rangeCodesB) {
                for (String code : diagCodes) {
                    if (rangeCode.contains(code)) {
                        bFlag = true;
                    }
                }
            }
            if (!bFlag) {
                return true;
            }
            return false;
        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E60000)) {

        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E70000)) {

        } else if (StringUtils.isNotEmpty(relType) && relType.equals(BusiConstants.AUDIT_CUSTOM_CODE_E80000)) {

        }
        return false;
    }

    /*获取所有费用部分的具体项目的编码集合*/
    private List<String> getActualCodes(Map<String, Object> paramMap, String auditRangeAllFeeDetail) {
        List<String> resultList = new ArrayList<>();
        List<String> codes = this.getCodes(paramMap, auditRangeAllFeeDetail);
        for (String s : codes) {
            String actualCode = (String) paramMap.get(s);
            resultList.add(actualCode);
        }
        return resultList;
    }

    //判断费用明细是否包含某类编码
    private boolean feeDetailContainCode(Map<String, Object> paramMap, List<String> codeNbrs) {
        Boolean flag = false;
        List<String> codes = this.getCodes(paramMap, BusiConstants.AUDIT_RANGE_ALL_FEE_DETAIL);
        List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(codeNbrs);
        List<String> verifCodes = verifAuditConfigDicts.stream().map(VerifAuditConfigDict::getItemCode).collect(Collectors.toList());
        for (String code : codes) {
            String codeCon = (String) paramMap.get(code);
            if (verifCodes.contains(codeCon)) {
                paramMap.put("msgReplacePre", code);
                return true;
            }
        }
        return flag;
    }

    //根据时间范围判断次数
    private List<MedicalHomePage> judgeNumInNomTime(Map<String, Object> paramMap, Integer timeRange) {
        String BAH = (String) paramMap.get("BAH");
        String date = DateUtils.dateTime((Date) paramMap.get("CYSJ"));
        List<MedicalHomePage> homePages = medicalHomePageDao.selectMedicalHomePageListByRangeTime(date, BAH, timeRange);
        return homePages;
    }

    //校验正文C类
    private boolean judgeColuTypeC(VerifAuditColumnRel
                                           columnRel, Map<String, Object> paramMap, VerifAuditRuleDict veriDict, VerifAuditBatch verifAuditBatch) {
        Boolean flag = false;
        List<String> packagesIds = new ArrayList<String>();
        //Map<String, List<String>> valueMap = this.getRangeColuMap(columnRel, paramMap);
        Map<String, List<List<String>>> valueMap = this.getRangeColuMap2(columnRel, paramMap);
        //获取规则编号
        char relType = columnRel.getRelType().charAt(1);
        String verifColumnName = columnRel.getVerifColumnName();
        if (StringUtils.isEmpty(verifColumnName)) {
            return false;
        }
//        List<String> codes = this.getCodes(paramMap, verifColumnName);
//        if (verifColumnName.equals("otherDiag") || verifColumnName.equals("otherOper") || verifColumnName.equals("allDiag") || verifColumnName.equals("allOper")) {
//            verifColumnName = "";
//        }
        if (BusiConstants.REL_TYPE_CODE_0 == relType) {
            flag = judgeContainCode(verifColumnName, new ArrayList<>(), valueMap, paramMap);
        } else if (BusiConstants.REL_TYPE_CODE_1 == relType) {
            flag = !judgeContainCode(verifColumnName, new ArrayList<>(), valueMap, paramMap);
            paramMap.put("promptMessage", null);
        }
        if (flag) {
            //   this.saveColumRelDatail(flag, veriDict, verifAuditBatch, new HashMap<>(), paramMap);
        }
        return flag;
    }

    /*获取正文需要的值域范围*/
    private Map<String, List<List<String>>> getRangeColuMap2(VerifAuditColumnRel columnRel, Map<String, Object> paramMap) {
        Long verifAuditRuleDictId = columnRel.getVerifAuditRuleDictId();
        List<String> codeNbrs = (List<String>) paramMap.get("packagesIds");
        List<VerifAuditMedicalPackage> verifAuditMedicalPackages = new ArrayList<>();
        if (!ListUtil.isListEmpty(codeNbrs)) {
            verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageListAndCodeNbr(verifAuditRuleDictId, codeNbrs);
        } else {
            VerifAuditMedicalPackage queryVerAuditPackage = new VerifAuditMedicalPackage();
            queryVerAuditPackage.setVerifAuditRuleDictId(verifAuditRuleDictId);
            verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageList(queryVerAuditPackage);
        }

        Map<String, List<List<String>>> map = new HashMap<>();
        if (!ListUtil.isListEmpty(verifAuditMedicalPackages) && verifAuditMedicalPackages.get(0).getRelType().equals("A")) {
            List<String> rangeCodes = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeA).collect(Collectors.toList());
            List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
            if (!ListUtil.isListEmpty(verifAuditConfigDicts)) {
                for (VerifAuditConfigDict verifAuditConfigDict : verifAuditConfigDicts) {
                    String itemCode = verifAuditConfigDict.getItemCode();
                    String codeNbr = verifAuditConfigDict.getCodeNbr();
                    if (map.containsKey(codeNbr)) {
                        map.get(codeNbr).get(1).add(itemCode);
                    } else {
                        List<List<String>> resultList = new ArrayList<>();
                        List<String> promptMessage = new ArrayList<>();
                        for (VerifAuditMedicalPackage verifAuditMedicalPackage : verifAuditMedicalPackages) {
                            if (verifAuditMedicalPackage.getMedicalPageCodeA().equals(verifAuditConfigDict.getCodeNbr())) {
                                promptMessage.add(verifAuditMedicalPackage.getPromptMessage());
                                break;
                            }
                        }
                        List<String> list = new ArrayList<>();
                        list.add(itemCode);
                        resultList.add(promptMessage);
                        resultList.add(list);
                        map.put(codeNbr, resultList);
                    }
                }
            }
        } else if (!ListUtil.isListEmpty(verifAuditMedicalPackages) && verifAuditMedicalPackages.get(0).getRelType().equals("AB")) {
            List<String> rangeCodes = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeB).collect(Collectors.toList());
            List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
            if (!ListUtil.isListEmpty(verifAuditConfigDicts)) {
                for (VerifAuditConfigDict verifAuditConfigDict : verifAuditConfigDicts) {
                    String itemCode = verifAuditConfigDict.getItemCode();
                    String codeNbr = verifAuditConfigDict.getCodeNbr();
                    if (map.containsKey(codeNbr)) {
                        map.get(codeNbr).get(1).add(itemCode);
                    } else {
                        List<List<String>> resultList = new ArrayList<>();
                        List<String> promptMessage = new ArrayList<>();
                        for (VerifAuditMedicalPackage verifAuditMedicalPackage : verifAuditMedicalPackages) {
                            if (verifAuditMedicalPackage.getMedicalPageCodeB().equals(verifAuditConfigDict.getCodeNbr())) {
                                promptMessage.add(verifAuditMedicalPackage.getPromptMessage());
                                break;
                            }
                        }
                        List<String> list = new ArrayList<>();
                        list.add(itemCode);
                        resultList.add(promptMessage);
                        resultList.add(list);
                        map.put(codeNbr, resultList);
                    }
                }
            }
        }
        return map;
    }

    //正文获取值域
    private Map<String, List<String>> getRangeColuMap(VerifAuditColumnRel
                                                              columnRel, Map<String, Object> paramMap) {
        Long verifAuditRuleDictId = columnRel.getVerifAuditRuleDictId();
        List<String> codeNbrs = (List<String>) paramMap.get("packagesIds");
        List<VerifAuditMedicalPackage> verifAuditMedicalPackages = new ArrayList<>();
        if (!ListUtil.isListEmpty(codeNbrs)) {
            verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageListAndCodeNbr(verifAuditRuleDictId, codeNbrs);
        } else {
            VerifAuditMedicalPackage queryVerAuditPackage = new VerifAuditMedicalPackage();
            queryVerAuditPackage.setVerifAuditRuleDictId(verifAuditRuleDictId);
            verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageList(queryVerAuditPackage);
        }
        Map<String, List<String>> map = new HashMap<>();
        if (!ListUtil.isListEmpty(verifAuditMedicalPackages) && verifAuditMedicalPackages.get(0).getRelType().equals("A")) {
            List<String> rangeCodes = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeA).collect(Collectors.toList());
            List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
            if (!ListUtil.isListEmpty(verifAuditConfigDicts)) {
                for (VerifAuditConfigDict verifAuditConfigDict : verifAuditConfigDicts) {
                    String itemCode = verifAuditConfigDict.getItemCode();
                    String codeNbr = verifAuditConfigDict.getCodeNbr();
                    if (map.containsKey(codeNbr)) {
                        map.get(codeNbr).add(itemCode);
                    } else {
                        List<String> list = new ArrayList<>();
                        list.add(itemCode);
                        map.put(codeNbr, list);
                    }
                }
            }
        } else if (!ListUtil.isListEmpty(verifAuditMedicalPackages) && verifAuditMedicalPackages.get(0).getRelType().equals("AB")) {
            List<String> rangeCodes = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeB).collect(Collectors.toList());
            List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
            if (!ListUtil.isListEmpty(verifAuditConfigDicts)) {
                for (VerifAuditConfigDict verifAuditConfigDict : verifAuditConfigDicts) {
                    String itemCode = verifAuditConfigDict.getItemCode();
                    String codeNbr = verifAuditConfigDict.getCodeNbr();
                    if (map.containsKey(codeNbr)) {
                        map.get(codeNbr).add(itemCode);
                    } else {
                        List<String> list = new ArrayList<>();
                        list.add(itemCode);
                        map.put(codeNbr, list);
                    }
                }
            }
        }
        return map;
    }

    //校验正文B类型
    private boolean judgeColuTypeB(VerifAuditColumnRel
                                           columnRel, Map<String, Object> paramMap, VerifAuditRuleDict veriDict, VerifAuditBatch verifAuditBatch) {
        Boolean relResult = true;
        String columnValueTarget = columnRel.getColumnValueTarget();
        String verifColumnName = columnRel.getVerifColumnName();
        String relColumnSt = columnRel.getRelColumnSt();
        Object coluObj1 = paramMap.get(verifColumnName);
        Object coluObj2 = paramMap.get(relColumnSt);

        /***
         * B大类值类型：
         * 第一位支持 2是数字类型，4是日期类型（日期类型是计算天数），5是小数类型
         */
        String columnValueType = columnRel.getColumnValueType();
        /**
         * B大类 B11000
         * 第一位是 1 是指两个指的相减计算，2 两个比较的关系,
         * 第二位是关系 对应的1是等于，2是不相等，3是大于值，4是大于等于，5是小于，6是小等于。
         */
        String relType = columnRel.getRelType();
        char coluRel = relType.charAt(1);
        char compareType = relType.charAt(2);
        Map<String, Object> result = new HashMap<>();
        if (BusiConstants.VERIF_COLUMN_TYPE_STRING.equals(columnValueType)) {
            // 字符串只有相等和不等，没有计算关系
            String colu1 = String.valueOf(coluObj1);
            String colu2 = String.valueOf(coluObj2);
            boolean exeFlag = true;
            if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(verifColumnName)) {
                    if (StringUtils.isEmpty(colu1)) {
                        result.put("checkReult", false);
                        exeFlag = false;
                    }
                }
                if (exeFlag && BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(relColumnSt)) {
                    if (StringUtils.isEmpty(colu2)) {
                        result.put("checkReult", false);
                        exeFlag = false;
                    }
                }
                if (exeFlag) {
                    if (BusiConstants.REL_TYPE_CODE_1 == compareType) {
                        if (colu1.equals(colu2)) {
                            result.put("checkReult", true);
                        } else {
                            result.put("checkReult", false);
                        }
                    } else if (BusiConstants.REL_TYPE_CODE_2 == compareType) {
                        if (colu1.equals(colu2)) {
                            result.put("checkReult", false);
                        } else {
                            result.put("checkReult", true);
                        }
                    }
                }
            }
        } else if (BusiConstants.VERIF_COLUMN_TYPE_NUMBER.equals(columnValueType)) {
            //数字
            if (StringUtils.isNull(coluObj1) || StringUtils.isNull(coluObj2)) {
                result.put("checkReult", false);
            } else {
                Long coluLong1 = Long.valueOf(String.valueOf(coluObj1));
                Long coluLong2 = Long.valueOf(String.valueOf(coluObj2));
                if (BusiConstants.REL_TYPE_B_CODE_1 == coluRel) {
                    long sumLong = coluLong1 - coluLong2;
                    Long coluValue = Long.valueOf(String.valueOf(columnRel.getColumnValueTarget()));
                    this.allCompareLong(result, sumLong, coluValue, compareType);
                } else if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                    this.allCompareLong(result, coluLong1, coluLong2, compareType);
                }
            }
        } else if (BusiConstants.VERIF_COLUMN_TYPE_DATE.equals(columnValueType)) {
            //时间
            if (StringUtils.isNull(coluObj1) || StringUtils.isNull(coluObj2)) {
                result.put("checkReult", false);
            } else {
                Date coluDate1 = null;
                Date coluDate2 = null;
                if (coluObj1 instanceof Date) {
                    coluDate1 = (Date) coluObj1;
                } else {
                    coluDate1 = DateUtils.parseDate(coluObj1);
                }
                if (coluObj2 instanceof Date) {
                    coluDate2 = (Date) coluObj2;
                } else {
                    coluDate2 = DateUtils.parseDate(coluObj2);
                }
                if (BusiConstants.REL_TYPE_B_CODE_1 == coluRel) {
                    int days = DateUtils.differentDaysByMillisecond(coluDate1, coluDate2);
                    Integer tarDays = Integer.valueOf(columnRel.getColumnValueTarget());
                    this.allCompareInt(result, days, tarDays, compareType);
                } else if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                    long time1 = coluDate1.getTime();
                    long time2 = coluDate2.getTime();
                    this.allCompareLong(result, time1, time2, compareType);
                }
            }
        } else if (BusiConstants.VERIF_COLUMN_TYPE_DOUBLE.equals(columnValueType)) {
            //小数
            if (StringUtils.isNull(coluObj1) || StringUtils.isNull(coluObj2)) {
                result.put("checkReult", false);
            } else {
                Double coluDouble1 = Double.valueOf(String.valueOf(coluObj1));
                Double coluDouble2 = Double.valueOf(String.valueOf(coluObj2));
                if (BusiConstants.REL_TYPE_B_CODE_1 == coluRel) {
                    Double sumDouble = coluDouble1 - coluDouble2;
                    Double coluValue = Double.valueOf(String.valueOf(columnRel.getColumnValueTarget()));
                    this.allCompareDouble(result, sumDouble, coluValue, compareType);
                } else if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                    this.allCompareDouble(result, coluDouble1, coluDouble2, compareType);
                }
            }
        }
        Object checkReult4 = result.get("checkReult");
        if (checkReult4 != null) {
            relResult = (Boolean) checkReult4;
            if (!relResult) {
                return relResult;
            }
        }
        return relResult;
    }

    //正文A类型校验
    private boolean judgeColuTypeA(VerifAuditColumnRel
                                           columnRel, Map<String, Object> paramMap, VerifAuditRuleDict veriDict, VerifAuditBatch verifAuditBatch) {
        String relType = columnRel.getRelType();
        String columnValueType = columnRel.getColumnValueType();
        boolean relResult = true;
        String verifColumnName = columnRel.getVerifColumnName();
        if (StringUtils.isNotEmpty(verifColumnName)) {
            Object verColumnObj = paramMap.get(verifColumnName);
            String columnValueTarget = columnRel.getColumnValueTarget();
            if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueTarget)) {
                if (verColumnObj == null || StringUtils.isEmpty(String.valueOf(verColumnObj))) {
                    relResult = false;
                    return relResult;
                }
            } else if (BusiConstants.COLUNM_VALUE_NULL.equalsIgnoreCase(columnValueTarget)) {
                if (!(verColumnObj == null || StringUtils.isEmpty(String.valueOf(verColumnObj)))) {
                    relResult = false;
                    return relResult;
                }
            } else {
                // 按照数据类型获取值
                Map<String, Object> objectMap1 = this.judgeColumnValueTypeA(verColumnObj, columnValueType, columnValueTarget, relType);
                Object flag1 = objectMap1.get("checkReult");
                if (StringUtils.isNotNull(flag1)) {
                    Boolean verifFlag1 = Boolean.valueOf(String.valueOf(flag1));
                    if (!verifFlag1) {
                        //  this.saveColumRelDatail(verifFlag1, veriDict, verifAuditBatch, objectMap1, paramMap);
                        return verifFlag1;
                    }
                }
            }
        }
        return relResult;
    }

    //保存审核细则
    private void saveColumRelDatail(Boolean verifFlag1, VerifAuditRuleDict dict, VerifAuditBatch
            batch, Map<String, Object> objectMap1, Map<String, Object> paramMap) {
        if (verifFlag1) {
            VerifAuditBatchDetail detail = new VerifAuditBatchDetail();
            this.copyToVerifBatchDetailCommon(dict, detail, batch, objectMap1, paramMap);
            saveVerifAuditBatchDetailAlong(detail);
        }
    }

    //通过保存数据
    private void copyToVerifBatchDetailCommon(VerifAuditRuleDict dict, VerifAuditBatchDetail
            batchDetail, VerifAuditBatch batch, Map<String, Object> objectMap1, Map<String, Object> paramMap) {
        String enColumnName = dict.getEnColumnName();
        batchDetail.setVerifAuditBatchId(batch.getVerifAuditBatchId());
        batchDetail.setVerifAuditRuleDictId(dict.getVerifAuditRuleDictId());
        batchDetail.setVerifAuditRuleDictCode(dict.getRuleDictNbr());
        batchDetail.setVerifAuditRuleDictName(dict.getVerifAuditRuleDictName());
        //添加审核字段
        batchDetail.setAuditColumnCode(dict.getEnColumnName());
        batchDetail.setAuditColumnName(dict.getCnColumnName());
        //保存校验结果
        this.copyAuditColumn(batchDetail, paramMap);
        //添加校验值
        String tipsMsg = dict.getTipsMsg();
        // todo 添加某东西
        String tipsMsgNew = this.dealMsg(tipsMsg, paramMap);
        batchDetail.setAuditMsg(tipsMsgNew);
        batchDetail.setObjOtherId(batch.getObjOtherId());
        batchDetail.setObjId(batch.getObjId());
        batchDetail.setObjNbr(batch.getObjNbr());
        batchDetail.setObjOtherNbr(batch.getObjOtherNbr());
        batchDetail.setVerifAuditRuleDictId(dict.getVerifAuditRuleDictId());
        batchDetail.setFirstAuditTypeCode(dict.getFirstAuditTypeCode());
        batchDetail.setFirstAuditTypeName(dict.getFirstAuditTypeName());
        batchDetail.setSecondAuditTypeCode(dict.getSecondAuditTypeCode());
        batchDetail.setSecondAuditTypeName(dict.getSecondAuditTypeName());
        batchDetail.setPromptMessage(String.valueOf(paramMap.get("promptMessage")));
        batchDetail.setAuditPursuant("");
        batchDetail.setHipaymtdCode(dict.getHipaymtdCode());
        batchDetail.setHipaymtdName(dict.getHipaymtdName());
        batchDetail.setUsePositionCode(dict.getUsePositionCode());
        batchDetail.setUsePositionName(dict.getUsePositionName());
        batchDetail.setAuditNatureCode(dict.getAuditNatureCode());
        batchDetail.setAuditNatureName(dict.getAuditNatureName());
        batchDetail.setAuditCureTypeCode(dict.getAuditCureTypeCode());
        batchDetail.setAuditCureTypeName(dict.getAuditCureTypeName());
        //住院周期和统计周期代码
        batchDetail.setShowSort(dict.getShowSort());
        batchDetail.setRemark(dict.getRemark());
        batchDetail.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        batchDetail.setCreateDate(DateUtils.getNowDate());
        batchDetail.setUpdateDate(DateUtils.getNowDate());
        batchDetail.setStatusDate(DateUtils.getNowDate());
        // TODO 待定
//        batchDetail.setSameItem(dict.getSameItem());
    }

    private void copyAuditColumn(VerifAuditBatchDetail batchDetail, Map<String, Object> paramMap) {
        Object msgRepPreObj = paramMap.get("msgReplacePre");
        if (msgRepPreObj != null) {
            //获取前置条件保留的结果
            if (msgRepPreObj instanceof ArrayList) {
                List<String> feeReplace = (ArrayList<String>) msgRepPreObj;
                batchDetail.setAuditColumnCode(feeReplace.get(0));
                batchDetail.setAuditColumnName(feeReplace.get(1));
                batchDetail.setAuditColumnNumber(feeReplace.get(8));
                batchDetail.setIllegalAmount(new BigDecimal(feeReplace.get(9)));
            }
        }
    }

    //处理审核提示信息
    private String dealMsg(String tipsMsg, Map<String, Object> paramMap) {
        tipsMsg = this.checkMsgOneSecondMsg(tipsMsg, paramMap);
        String[] tipMsgs = tipsMsg.split(",");
        List<String> resultMsg = new ArrayList<>();
        for (String s : tipMsgs) {
            s = this.replaceMsg(s, paramMap);
            Object o = paramMap.get(s);
            if (!ObjectUtils.isEmpty(o)) {
                s = String.valueOf(o);
            }
            resultMsg.add(s);
        }
        return StringUtils.join(resultMsg, "");
    }

    /*处理分第一第二中报出的msg*/
    private String checkMsgOneSecondMsg(String tipsMsg, Map<String, Object> paramMap) {
        String[] tipMsgsOS = tipsMsg.split("\\|");
        String resultStr = "";
        if (tipMsgsOS.length > 1) {
            Boolean oneFlag = (Boolean) paramMap.get("oneFlag");
            Boolean twoFlag = (Boolean) paramMap.get("twoFlag");
            if (oneFlag) {
                resultStr += tipMsgsOS[0];
            } else if (twoFlag) {
                resultStr += tipMsgsOS[1];
            } else {

            }
            return resultStr;
        }
        return tipsMsg;
    }

    //判断需要替换掉值是否为其他值,传入jbdm&传出xm1234
    private String replaceMsg(String s, Map<String, Object> paramMap) {
        if (StringUtils.isEmpty(s)) {
            return s;
        }
        char lastChar = s.charAt(s.length() - 1);
        if (lastChar == '?') {
            Object msgRepPreObj = paramMap.get("msgReplacePre");
            if (msgRepPreObj != null) {
                //获取前置条件保留的结果
                String msgRepPre = "";
                if (msgRepPreObj instanceof String) {
                    msgRepPre = String.valueOf(msgRepPreObj);
                }
                return this.judgeReplaceMsg(s, msgRepPre);
            }
        } else if (lastChar == '&') {
            Object msgRepObj = paramMap.get("msgReplace");
            if (msgRepObj != null) {
                //获取正文条件保留的结果
                String msgRep = "";
                if (msgRepObj instanceof String) {
                    msgRep = String.valueOf(msgRepObj);
                }
                return this.judgeReplaceMsg(s, msgRep);
            }
        }
        return s;
    }

    //判断需要替换掉东西是什么，传入jbdm&，传出jbdm1
    private String judgeReplaceMsg(String s, String msgRepPre) {
        String sName = s.substring(0, s.length() - 1);
        String target = msgRepPre.substring(0, sName.length());
        if (sName.equals("JBDM") || sName.equals("QTZD")) {
            if (msgRepPre.equals("JBDM") && sName.equals("QTZD")) {
                return "ZYZD" + msgRepPre.substring(s.length() - 1);
            } else if (target.equals("JBDM")) {
                return sName + msgRepPre.substring(s.length() - 1);
            }
        }
        if (sName.equals("SSJCZBM") || sName.equals("SSJCZMC")) {
            if (target.equals("SSJCZBM")) {
                return sName + msgRepPre.substring(s.length() - 1);
            }
        }
        //获取其对应编码名称
        if (sName.equals("ListFeeDetail") || sName.equals("ListFeeDetailName")) {
            if (target.equals("ListFeeDetail")) {
                return sName + "Name" + msgRepPre.substring(s.length() - 1);
            }
        }
        return s;
    }

    /*校验审核的前置条件(单个)*/
    private Boolean verifPreconditionsSingle(VerifAuditPrecondColumnRel preColuRel, Map<String, Object> paramMap) {
        boolean preResult = false;
        String verifColumnName = preColuRel.getVerifColumnName();
        Object verifColuObj = paramMap.get(verifColumnName);
        if (verifColuObj == null) {
            return false;
        }
        String relType = preColuRel.getRelType();
        // 根据类型判断关联项的内容
        if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_A)) {
            preResult = this.judgeTypeA(preColuRel, paramMap);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_B)) {
            preResult = this.judgeTypeB(preColuRel, paramMap);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_C)) {
            preResult = this.judgeTypeC(preColuRel, paramMap);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_D)) {
            preResult = this.judgeTypeD(preColuRel, paramMap);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_E)) {
            preResult = this.judgeTypeE(preColuRel, paramMap);
        } else {
            // TODO  确认没有的类型
        }

        return preResult;
    }

    //获取对应的值域
    private Map<String, List<String>> getRangeMap(VerifAuditPrecondColumnRel preColuRel) {
        Long verifAuditRuleDictId = preColuRel.getVerifAuditRuleDictId();
        VerifAuditMedicalPackage queryVerAuditPackage = new VerifAuditMedicalPackage();
        queryVerAuditPackage.setVerifAuditRuleDictId(verifAuditRuleDictId);
        queryVerAuditPackage.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        List<VerifAuditMedicalPackage> verifAuditMedicalPackages = verifAuditMedicalPackageService.selectVerifAuditMedicalPackageList(queryVerAuditPackage);
        Map<String, List<String>> map = new HashMap<>();
        if (!ListUtil.isListEmpty(verifAuditMedicalPackages)) {
            List<String> rangeCodes = verifAuditMedicalPackages.stream().map(VerifAuditMedicalPackage::getMedicalPageCodeA).collect(Collectors.toList());
            List<VerifAuditConfigDict> verifAuditConfigDicts = verifAuditConfigDictService.selectVerifAuditConfigDictListByRangeCodes(rangeCodes);
            if (!ListUtil.isListEmpty(verifAuditConfigDicts)) {
                for (VerifAuditConfigDict verifAuditConfigDict : verifAuditConfigDicts) {
                    String itemCode = verifAuditConfigDict.getItemCode();
                    String codeNbr = verifAuditConfigDict.getCodeNbr();
                    if (map.containsKey(codeNbr)) {
                        map.get(codeNbr).add(itemCode);
                    } else {
                        List<String> list = new ArrayList<>();
                        list.add(itemCode);
                        map.put(codeNbr, list);
                    }
                }
            }
        }
        return map;
    }

    //特殊类型处理
    private boolean judgeTypeE(VerifAuditPrecondColumnRel preColuRel, Map<String, Object> paramMap) {
        return false;
    }

    //判断字段类型是否为某类型
    private boolean judgeTypeD(VerifAuditPrecondColumnRel preColuRel, Map<String, Object> paramMap) {
        return false;
    }

    //判断是否在值域中
    private boolean judgeTypeC(VerifAuditPrecondColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean flag = false;
        Map<String, List<String>> valueMap = this.getRangeMap(preColuRel);
        //获取规则编号
        char relType = preColuRel.getRelType().charAt(1);
        String verifColumnName = preColuRel.getVerifColumnName();
        if (StringUtils.isEmpty(verifColumnName)) {
            return false;
        }
        List<String> codes = this.getCodes(paramMap, verifColumnName);
        if (verifColumnName.equals("otherDiag") || verifColumnName.equals("otherOper") || verifColumnName.equals("allDiag") || verifColumnName.equals("allOper")) {
            verifColumnName = "";
        }
        if (BusiConstants.REL_TYPE_CODE_0 == relType) {
            return this.judgeContainCodePre(verifColumnName, codes, valueMap, paramMap);

        } else if (BusiConstants.REL_TYPE_CODE_1 == relType) {
            return !this.judgeContainCodePre(verifColumnName, codes, valueMap, paramMap);
        }
        return flag;
    }

    //通过标识获取所有编码
    private List<String> getCodes(Map<String, Object> paramMap, String verifColumnName) {
        List<String> codes = new ArrayList<>();
        if (StringUtils.isEmpty(verifColumnName)) {
            return codes;
        }
        switch (verifColumnName) {
            case "allDiag":
                for (int i = 1; i < 20; i++) {
                    Object code = paramMap.get("JBDM" + i);
                    if (code != null) {
                        codes.add("JBDM" + i);
                    }
                }
                codes.add("JBDM");
                break;
            case "allOper":
                for (int i = 1; i < 20; i++) {
                    Object code = paramMap.get("SSJCZBM" + i);
                    if (code != null) {
                        codes.add("SSJCZBM" + i);
                    }
                }
                codes.add("SSJCZBM");
                break;
            case "otherOper":
                for (int i = 1; i < 20; i++) {
                    Object code = paramMap.get("JBDM" + i);
                    if (code != null) {
                        codes.add("JBDM" + i);
                    }
                }
                break;
            case "otherDiag":
                for (int i = 1; i < 20; i++) {
                    Object code = paramMap.get("SSJCZBM" + i);
                    if (code != null) {
                        codes.add("SSJCZBM" + i);
                    }
                }
                break;
            case "feeDetail":
                for (String key : paramMap.keySet()) {
                    if (key.startsWith("ListFeeDetail") && (!key.startsWith("ListFeeDetailName"))) {
                        codes.add(key);
                    }
                }
                break;
        }
        return codes;
    }

    //判断值域是否包含
    private boolean judgeContainCodePre(String
                                                verifCol, List<String> codes, Map<String, List<String>> valueMap, Map<String, Object> paramMap) {
        boolean flag = false;
        String codeValue = "";
        List<String> packagesIds = new ArrayList<String>();
        //处理主要编码
        if (StringUtils.isNotEmpty(verifCol)) {
            Object verifValueObj = paramMap.get(verifCol);

            if (verifValueObj != null) {
                if (verifValueObj instanceof ArrayList) {
                    List<String> verifValueObjs = (ArrayList<String>) verifValueObj;
                    if (verifValueObjs.size() > 0) {
                        codeValue = verifValueObjs.get(0);
                    }
                } else {
                    codeValue = (String) verifValueObj;
                }
            }
            for (Map.Entry<String, List<String>> map : valueMap.entrySet()) {
                List<String> value = map.getValue();
                for (String codeRul : value) {
                    if (codeValue.equals(codeRul)) {
                        flag = true;
                        packagesIds.add(map.getKey());
                        break;
                    }
                }
            }
            //处理其他或所有编码
        } else if (!ListUtil.isListEmpty(codes)) {
            for (String code : codes) {
                for (Map.Entry<String, List<String>> map : valueMap.entrySet()) {
                    List<String> value = map.getValue();
                    for (String codeRul : value) {
                        if (code.equals(codeRul)) {
                            flag = true;
                            packagesIds.add(map.getKey());
                        }
                    }
                }
            }
        }
        paramMap.put("packagesIds", packagesIds);
        paramMap.put("msgReplacePre", verifCol);
        return flag;
    }

    //判断值域是否包含
    private boolean judgeContainCode(String verifCol, List<String> codes, Map<String, List<List<String>>> valueMap, Map<String, Object> paramMap) {
        boolean flag = false;
        //处理主要编码
        String codeValue = "";
        if (StringUtils.isNotEmpty(verifCol)) {
            Object verifValueObj = paramMap.get(verifCol);
            if (verifValueObj != null) {
                if (verifValueObj instanceof ArrayList) {
                    codeValue = ((ArrayList<String>) verifValueObj).get(0);
                } else {
                    codeValue = (String) verifValueObj;
                }
            }
            for (Map.Entry<String, List<List<String>>> map : valueMap.entrySet()) {
                List<String> value = map.getValue().get(1);
                for (String codeRul : value) {
                    if (codeValue.equals(codeRul)) {
                        flag = true;
                        paramMap.put("promptMessage", map.getValue().get(0).get(0));
                        break;
                    }
                }
            }
            //处理其他或所有编码
        } else if (!ListUtil.isListEmpty(codes)) {
            for (String code : codes) {
                for (Map.Entry<String, List<List<String>>> map : valueMap.entrySet()) {
                    List<String> value = map.getValue().get(1);
                    for (String codeRul : value) {
                        if (code.equals(codeRul)) {
                            paramMap.put("promptMessage", map.getValue().get(0).get(0));
                            flag = true;
                        }
                    }
                }
            }
        }
        paramMap.put("msgReplace", verifCol);
        return flag;
    }

    //判断范围等
    private boolean judgeTypeB(VerifAuditPrecondColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean relResult = true;
        String columnValueTarget = preColuRel.getColumnValueTarget();
        String verifColumnName = preColuRel.getVerifColumnName();
        String relColumnSt = preColuRel.getRelColumnSt();
        Object coluObj1 = paramMap.get(verifColumnName);
        Object coluObj2 = paramMap.get(relColumnSt);

        /***
         * B大类值类型：
         * 第一位支持 2是数字类型，4是日期类型（日期类型是计算天数），5是小数类型
         */
        String columnValueType = preColuRel.getColumnValueType();
        /**
         * B大类 B11000
         * 第一位是 1 是指两个指的相减计算，2 两个比较的关系,
         * 第二位是关系 对应的1是等于，2是不相等，3是大于值，4是大于等于，5是小于，6是小等于。
         */
        String relType = preColuRel.getRelType();
        char coluRel = relType.charAt(1);
        char compareType = relType.charAt(2);
        Map<String, Object> result = new HashMap<>();
        if (BusiConstants.VERIF_COLUMN_TYPE_STRING.equals(columnValueType)) {
            // 字符串只有相等和不等，没有计算关系
            String colu1 = String.valueOf(coluObj1);
            String colu2 = String.valueOf(coluObj2);
            boolean exeFlag = true;
            if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(verifColumnName)) {
                    if (StringUtils.isEmpty(colu1)) {
                        result.put("checkReult", false);
                        exeFlag = false;
                    }
                }
                if (exeFlag && BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(relColumnSt)) {
                    if (StringUtils.isEmpty(colu2)) {
                        result.put("checkReult", false);
                        exeFlag = false;
                    }
                }
                if (exeFlag) {
                    if (BusiConstants.REL_TYPE_CODE_1 == compareType) {
                        if (colu1.equals(colu2)) {
                            result.put("checkReult", true);
                        } else {
                            result.put("checkReult", false);
                        }
                    } else if (BusiConstants.REL_TYPE_CODE_2 == compareType) {
                        if (colu1.equals(colu2)) {
                            result.put("checkReult", false);
                        } else {
                            result.put("checkReult", true);
                        }
                    }
                }
            }
        } else if (BusiConstants.VERIF_COLUMN_TYPE_NUMBER.equals(columnValueType)) {
            //数字
            if (StringUtils.isNull(coluObj1) || StringUtils.isNull(coluObj2)) {
                result.put("checkReult", false);
            } else {
                Long coluLong1 = Long.valueOf(String.valueOf(coluObj1));
                Long coluLong2 = Long.valueOf(String.valueOf(coluObj2));
                if (BusiConstants.REL_TYPE_B_CODE_1 == coluRel) {
                    long sumLong = coluLong1 - coluLong2;
                    Long coluValue = Long.valueOf(String.valueOf(preColuRel.getColumnValueTarget()));
                    this.allCompareLong(result, sumLong, coluValue, compareType);
                } else if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                    this.allCompareLong(result, coluLong1, coluLong2, compareType);
                }
            }
        } else if (BusiConstants.VERIF_COLUMN_TYPE_DATE.equals(columnValueType)) {
            //时间
            if (StringUtils.isNull(coluObj1) || StringUtils.isNull(coluObj2)) {
                result.put("checkReult", false);
            } else {
                Date coluDate1 = null;
                Date coluDate2 = null;
                if (coluObj1 instanceof Date) {
                    coluDate1 = (Date) coluObj1;
                } else {
                    coluDate1 = DateUtils.parseDate(coluObj1);
                }
                if (coluObj2 instanceof Date) {
                    coluDate2 = (Date) coluObj2;
                } else {
                    coluDate2 = DateUtils.parseDate(coluObj2);
                }
                if (BusiConstants.REL_TYPE_B_CODE_1 == coluRel) {
                    int days = DateUtils.differentDaysByMillisecond(coluDate1, coluDate2);
                    if (days < 0) {
                        days = -days;
                    }
                    Integer tarDays = Integer.valueOf(preColuRel.getColumnValueTarget());
                    this.allCompareInt(result, days, tarDays, compareType);
                } else if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                    long time1 = coluDate1.getTime();
                    long time2 = coluDate2.getTime();
                    this.allCompareLong(result, time1, time2, compareType);
                }
            }
        } else if (BusiConstants.VERIF_COLUMN_TYPE_DOUBLE.equals(columnValueType)) {
            //小数
            if (StringUtils.isNull(coluObj1) || StringUtils.isNull(coluObj2)) {
                result.put("checkReult", false);
            } else {
                Double coluDouble1 = Double.valueOf(String.valueOf(coluObj1));
                Double coluDouble2 = Double.valueOf(String.valueOf(coluObj2));
                if (BusiConstants.REL_TYPE_B_CODE_1 == coluRel) {
                    Double sumDouble = coluDouble1 - coluDouble2;
                    Double coluValue = Double.valueOf(String.valueOf(preColuRel.getColumnValueTarget()));
                    this.allCompareDouble(result, sumDouble, coluValue, compareType);
                } else if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                    this.allCompareDouble(result, coluDouble1, coluDouble2, compareType);
                }
            }
        }
        Object checkReult4 = result.get("checkReult");
        if (checkReult4 != null) {
            relResult = (Boolean) checkReult4;
            if (!relResult) {
                return relResult;
            }
        }
        return relResult;
    }

    //A等于 不等于 大于 小于 等
    private boolean judgeTypeA(VerifAuditPrecondColumnRel preColuRel, Map<String, Object> paramMap) {
        String relType = preColuRel.getRelType();
        String columnValueType = preColuRel.getColumnValueType();
        /** 校验第一个属性 ***/
        boolean relResult = true;
        String verifColumnName = preColuRel.getVerifColumnName();
        if (StringUtils.isNotEmpty(verifColumnName)) {
            Object verColumnObj = paramMap.get(verifColumnName);
            String columnValueTarget = preColuRel.getColumnValueTarget();
            if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueTarget)) {
                if (verColumnObj == null || StringUtils.isEmpty(String.valueOf(verColumnObj))) {
                    relResult = false;
                    return relResult;
                }
            } else if (BusiConstants.COLUNM_VALUE_NULL.equalsIgnoreCase(columnValueTarget)) {
                if (!(verColumnObj == null || StringUtils.isEmpty(String.valueOf(verColumnObj)))) {
                    relResult = false;
                    return relResult;
                }
            } else {
                // 按照数据类型获取值
                Map<String, Object> objectMap1 = this.judgeColumnValueTypeA(verColumnObj, columnValueType, columnValueTarget, relType);
                Object checkReult1 = objectMap1.get("checkReult");
                if (checkReult1 != null) {
                    relResult = (Boolean) checkReult1;
                    if (!relResult) {
                        return relResult;
                    }
                }
            }
        }
        return relResult;
    }

    //A类型细则判断
    private Map<String, Object> judgeColumnValueTypeA(Object verColumnObj, String varType, String tarVal, String
            relType) {
        Map<String, Object> result = new HashMap<>();
        Character relType1 = relType.charAt(1);
        if (BusiConstants.VERIF_COLUMN_TYPE_STRING.equals(varType)) {
            //字符串
            String columnSt = String.valueOf(verColumnObj);
            result.put("columnSt", columnSt);
            result.put("tarVal", tarVal);
            if (BusiConstants.REL_TYPE_CODE_0 == relType1) {
                if (columnSt.equals(tarVal)) {
                    result.put("checkReult", true);
                } else {
                    result.put("checkReult", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_1 == relType1) {
                if (columnSt.equals(tarVal)) {
                    result.put("checkReult", false);
                } else {
                    result.put("checkReult", true);
                }
            } else if (BusiConstants.REL_TYPE_CODE_6 == relType1) {
                if (columnSt.contains(tarVal)) {
                    result.put("checkReult", true);
                } else {
                    result.put("checkReult", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_7 == relType1) {
                if (columnSt.contains(tarVal)) {
                    result.put("checkReult", false);
                } else {
                    result.put("checkReult", true);
                }
            } else if (BusiConstants.REL_TYPE_CODE_8 == relType1) {
                if (columnSt.charAt(0) == tarVal.charAt(0)) {
                    result.put("checkReult", true);
                } else {
                    result.put("checkReult", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_9 == relType1) {
                if (columnSt.charAt(0) == tarVal.charAt(0)) {
                    result.put("checkReult", false);
                } else {
                    result.put("checkReult", true);
                }
            }
        } else if (BusiConstants.VERIF_COLUMN_TYPE_NUMBER.equals(varType)) {
            //数字
            Long columnStLong = Long.valueOf(String.valueOf(verColumnObj));
            result.put("columnStLong", columnStLong);
            Long tarLong = Long.valueOf(String.valueOf(tarVal));
            result.put("tarLong", tarLong);
            this.allCompareLong(result, columnStLong, tarLong, relType1);
        } else if (BusiConstants.VERIF_COLUMN_TYPE_DATE.equals(varType)) {
            //日期
            Date columnStDate = (Date) verColumnObj;
            result.put("columnStDate", columnStDate);
            Date tarValdate = DateUtils.parseDate(tarVal);
            result.put("tarVal", tarValdate);
            Long columnStLong = columnStDate.getTime();
            Long tarLong = tarValdate.getTime();
            this.allCompareLong(result, columnStLong, tarLong, relType1);
        } else if (BusiConstants.VERIF_COLUMN_TYPE_DOUBLE.equals(varType)) {
            //小数
            Double columnStDouble = Double.valueOf(String.valueOf(verColumnObj));
            result.put("columnStDouble", columnStDouble);
            Double tarValDouble = Double.valueOf(String.valueOf(tarVal));
            result.put("tarVal", tarValDouble);
            this.allCompareDouble(result, columnStDouble, tarValDouble, relType1);
        }
        return result;
    }

    /*添加审核综合信息（第一次创建，统计数据待更新）*/
    private void copyToVerifAuditBatch(List<VerifAuditRuleDict> veriDicts, VerifAuditBatch
            verifAuditBatch, Map<String, Object> paramMap) {
        // TODO 是否需要判断哪个是首要规则
        VerifAuditRuleDict verifAuditRuleDict = veriDicts.get(0);
        // verifAuditBatch.setDeptId(Long.parseLong(String.valueOf(paramMap.get("deptId") == null ? "" : paramMap.get("deptId"))));
        SysDept querySysDept = new SysDept();
        querySysDept.setDeptCode(String.valueOf(paramMap.get("CYKBC")));
        List<SysDept> sysDepts = sysDeptService.selectDeptList(querySysDept);
        if (!ListUtil.isListEmpty(sysDepts)) {
            verifAuditBatch.setDeptId(sysDepts.get(0).getDeptId());
        }
        verifAuditBatch.setDeptCode(String.valueOf(paramMap.get("CYKBC")));
        verifAuditBatch.setDeptName(String.valueOf(paramMap.get("CYKBN")));
        verifAuditBatch.setBillDate((Date) paramMap.get("JSSJ"));
        verifAuditBatch.setIsDischarge(BusiConstants.IS_DISCHARGE_TRUE);
        verifAuditBatch.setDischargeDate((Date) paramMap.get("CYSJ"));
        verifAuditBatch.setTotalAmount(new BigDecimal(String.valueOf(paramMap.get("ZFY") == null ? "0" : paramMap.get("ZFY"))));
        verifAuditBatch.setIsIllegal(BusiConstants.IS_ILLEGAL_TRUE);
        verifAuditBatch.setTotalAmountIllegal(new BigDecimal(0));
        verifAuditBatch.setDoctorCode(String.valueOf(paramMap.get("YSBM")));
        verifAuditBatch.setDoctorName(String.valueOf(paramMap.get("YSXM")));
        verifAuditBatch.setPhaseCode(String.valueOf(paramMap.get("QSC")));
        verifAuditBatch.setPhaseName(String.valueOf(paramMap.get("QSN")));
        verifAuditBatch.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        verifAuditBatch.setCreateDate(DateUtils.getNowDate());
        verifAuditBatch.setUpdateDate(DateUtils.getNowDate());
        verifAuditBatch.setStatusDate(DateUtils.getNowDate());
        String objId = String.valueOf(paramMap.get("objId"));
        String objOtherId = String.valueOf(paramMap.get("objOtherId"));
        String objNbr = String.valueOf(paramMap.get("objNbr"));
        String objOtherNbr = String.valueOf(paramMap.get("objOtherNbr"));
        if (StringUtils.isNotEmpty(objId)) {
            verifAuditBatch.setObjId(objId);
        }
        if (StringUtils.isNotEmpty(objOtherId)) {
            verifAuditBatch.setObjOtherId(objOtherId);
        }
        if (StringUtils.isNotEmpty(objNbr)) {
            verifAuditBatch.setObjNbr(objNbr);
        }
        if (StringUtils.isNotEmpty(objOtherNbr)) {
            verifAuditBatch.setObjOtherNbr(objOtherNbr);
        }
    }

    private Map<String, Object> allCompareLong(Map<String, Object> result, Long columnStLong, Long tarLong,
                                               char relType) {
        if (BusiConstants.REL_TYPE_CODE_0 == relType) {
            if (columnStLong.equals(tarLong)) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_1 == relType) {
            if (columnStLong.equals(tarLong)) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
            if (columnStLong > tarLong) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_3 == relType) {
            if (columnStLong >= tarLong) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_4 == relType) {
            if (columnStLong < tarLong) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_5 == relType) {
            if (columnStLong <= tarLong) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        }
        return result;
    }

    private Map<String, Object> allCompareDouble(Map<String, Object> result, Double colu, Double tar,
                                                 char relType) {
        if (BusiConstants.REL_TYPE_CODE_0 == relType) {
            if (StringUtils.equalsDouble(colu, tar)) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_1 == relType) {
            if (StringUtils.equalsDouble(colu, tar)) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
            if (colu > tar) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_3 == relType) {
            if (colu >= tar) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_4 == relType) {
            if (colu < tar) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_5 == relType) {
            if (colu <= tar) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        }
        return result;
    }

    private Map<String, Object> allCompareInt(Map<String, Object> result, Integer colu, Integer tar, char relType) {
        if (BusiConstants.REL_TYPE_CODE_0 == relType) {
            if (colu.equals(tar)) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_1 == relType) {
            if (colu.equals(tar)) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
            if (colu > tar) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_3 == relType) {
            if (colu >= tar) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_4 == relType) {
            if (colu < tar) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_5 == relType) {
            if (colu <= tar) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        }
        return result;
    }
}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.attr.domain.AttrSpec;
import com.org.dsmms.busi.attr.domain.AttrValue;
import com.org.dsmms.busi.attr.mapper.AttrSpecMapper;
import com.org.dsmms.busi.attr.mapper.AttrValueMapper;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.homepage.mapper.*;
import com.org.dsmms.busi.homepage.service.*;
import com.org.dsmms.busi.settl.domain.AddressInfo;
import com.org.dsmms.busi.settl.domain.PatientInfo;
import com.org.dsmms.busi.settl.mapper.AddressInfoMapper;
import com.org.dsmms.busi.settl.mapper.PatientInfoMapper;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendMapper;
import com.org.dsmms.busi.trans.mapper.TransDataSourceExtendStMapper;
import com.org.dsmms.busi.trans.mapper.TransDataSourceMapper;
import com.org.dsmms.busi.utils.CommonUtils;
import com.org.dsmms.common.utils.DateUtils;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.apache.commons.collections.MapUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;


/**
 * 数据校验规则信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-17
 */
@Service
public class VerifRuleMultiServiceImpl implements IVerifRuleMultiService {
    @Autowired
    private VerifRuleDictMapper verifRuleDictDao;
    @Autowired
    private IVerifRuleDictService verifRuleDictServ;
    @Autowired
    private VerifMajorDiagDictMapper verifMajorDiagDictDao;
    @Autowired
    private IVerifMajorDiagDictService verifMajorDiagDictServ;
    @Autowired
    private VerifColumnRelMapper verifColumnRelDao;
    @Autowired
    private IVerifColumnRelService verifColumnRelServ;
    @Autowired
    private VerifBornDiagDictMapper verifBornDiagDictDao;
    @Autowired
    private VerifBatchMapper verifBatchDao;
    @Autowired
    private VerifBatchDetailMapper verifBatchDetailDao;
    @Autowired
    private PreconditionColumnRelMapper preColuRelDao;
    @Autowired
    private IPreconditionColumnRelService preColuRelServ;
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
    private IVerifCodeRuleDictService verifCodeRuleDictServ;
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
    private IMedicalHomePageAttrService medicalHomePageAttrService;
    @Autowired
    private IQueryMedicalService queryMedicalService;

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public VerifBatch saveVerifBatchAlong(VerifBatch verifBatch) {
        verifBatchDao.insertVerifBatch(verifBatch);
        return verifBatch;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public VerifBatchDetail saveVerifBatchDetailAlong(VerifBatchDetail detail) {
        verifBatchDetailDao.insertVerifBatchDetail(detail);
        return detail;
    }

    @Override
    public VerifBatch saveVerifDataForMap(Map<String, Object> paramMap) {
        Object type = paramMap.get("type");
        return this.saveVerifDataForMap(paramMap, String.valueOf(type));
    }

    /**
     * Map类型入参的校验规则
     *
     * @param paramMap 数据校验规则信息主键
     * @param type     区分清单和首页 值为 settle homepage
     * @return 数据校验结果
     */
    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public VerifBatch saveVerifDataForMap(Map<String, Object> paramMap, String type) {
        /**
         * 1、参数转换和入参准备
         * 2、调用入参准备服务
         * 3、循环调用单项服务
         * 4、调用结果汇总服务
         * 5、返回结果
         */
        VerifBatch verifBatch = new VerifBatch();
        // 应用的方法名称
        String applyMethod = MapUtils.getString(paramMap, "applyMethod");
        if (StringUtils.isEmpty(applyMethod)) {
            applyMethod = "-1000";
        }
        String ruleDictNbr = MapUtils.getString(paramMap, "ruleDictNbr");
        VerifRuleDict qryVeri = new VerifRuleDict();
        qryVeri.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        qryVeri.setApplyMethod(applyMethod);
        if (StringUtils.isNotEmpty(ruleDictNbr)) {
            qryVeri.setRuleDictNbr(ruleDictNbr);
        } else {
            qryVeri.setRuleDictNbr("");
        }
        // 处理清单和首页相同的规则
        List<VerifRuleDict> veriDicts = new ArrayList<>(1024);
        List<VerifRuleDict> verifRuleDicts = getVerifRuleDicts(qryVeri);
        if (!ListUtil.isListEmpty(verifRuleDicts)) {
            veriDicts.addAll(verifRuleDicts);
        }
        //处理清单和首页不同的部分
        List<VerifRuleDict> veriDictsRep = new ArrayList<>();
        if ("settle".equals(type)) {
            type = "1000";
            qryVeri.setApplyMethod("-2000");
            veriDictsRep = getVerifRuleDicts(qryVeri);
        } else if ("homepage".equals(type)) {
            type = "2000";
            qryVeri.setApplyMethod("-3000");
            veriDictsRep = getVerifRuleDicts(qryVeri);
        }
        if (!ListUtil.isListEmpty(veriDictsRep)) {
            veriDicts.addAll(veriDictsRep);
        }

        if (veriDicts == null && veriDicts.size() == 0) {
            // TODO 是否记录一个空的流水。
            return verifBatch;
        }
        this.copyToVerifBatch(veriDicts, verifBatch, paramMap);
        verifBatch = saveVerifBatchAlong(verifBatch);

        for (VerifRuleDict veriDict : veriDicts) {
            this.saveVerifDataSingle(veriDict, verifBatch, paramMap);
        }
        // 调用结果汇总服务
        VerifBatchDetail qryDet = new VerifBatchDetail();
        qryDet.setVerifBatchId(verifBatch.getVerifBatchId());
        List<VerifBatchDetail> verifBatchDetails = verifBatchDetailDao.selectVerifBatchDetailList(qryDet);
        if (ListUtil.isListEmpty(verifBatchDetails)) {
            VerifBatch updateBatch = new VerifBatch();
            updateBatch.setVerifBatchId(verifBatch.getVerifBatchId());
            updateBatch.setStatusCd(Integer.parseInt(BusiConstants.VERIF_STATUS_CD_SUCCESS));
            verifBatchDao.updateVerifBatch(updateBatch);
        } else {
            VerifBatch updateBatch = new VerifBatch();
            updateBatch.setVerifBatchId(verifBatch.getVerifBatchId());
            updateBatch.setStatusCd(Integer.parseInt(BusiConstants.VERIF_STATUS_CD_FAIL));
            VerifBatchDetail filterMainDetail = this.getFilterMainDetail(verifBatchDetails);
            this.copyBatchDetailToBatch(filterMainDetail, updateBatch);
            verifBatchDao.updateVerifBatch(updateBatch);
        }

        verifBatch = verifBatchDao.selectVerifBatchByVerifBatchId(verifBatch.getVerifBatchId());
        if (BusiConstants.SAVE_VERIF_BATCH_CUCAL_SCORE_SWITCH) {
            verifBatch = this.collectScore(verifBatch.getVerifBatchId());
        }
        //计算病例质控类型
        this.saveVerifType(Long.parseLong(String.valueOf(paramMap.get("objId"))), Integer.parseInt(type));
        return verifBatch;
    }

    /**
     * 获取配置数据 VerifRuleDict
     *
     * @param veriDict
     * @return
     */
    private List<VerifRuleDict> getVerifRuleDicts(VerifRuleDict veriDict) {
        if (BusiConstants.VERIF_CONFIG_USE_CACHE_SWITCH) {
            return verifRuleDictServ.getVerifRuleDictFromCache(veriDict);
        } else {
            String applyMethod = veriDict.getApplyMethod();
            VerifRuleDict qryVeri = new VerifRuleDict();
            qryVeri.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            qryVeri.setApplyMethod(applyMethod);
            String ruleDictNbr = veriDict.getRuleDictNbr();
            if (StringUtils.isNotEmpty(ruleDictNbr)) {
                qryVeri.setRuleDictNbr(ruleDictNbr);
            }
            List<VerifRuleDict> veriDicts = verifRuleDictDao.selectVerifRuleDictList(qryVeri);
            return veriDicts;
        }
    }

    private void copyToVerifBatch(List<VerifRuleDict> veriDicts, VerifBatch verifBatch, Map<String, Object> paramMap) {
        // TODO 是否需要判断哪个是首要规则
        VerifRuleDict verifRuleDict = veriDicts.get(0);
        verifBatch.setApplyMethod(verifBatch.getApplyMethod());
        verifBatch.setRuleDictNbr(verifRuleDict.getRuleDictNbr());
        verifBatch.setVerifRuleDictId(verifRuleDict.getVerifRuleDictId());
        verifBatch.setCnColumnName(verifRuleDict.getCnColumnName());
        verifBatch.setEnColumnName(verifRuleDict.getEnColumnName());
        verifBatch.setMainTipsMsg(verifRuleDict.getTipsMsg());
        verifBatch.setMainVerifRuleName(verifRuleDict.getVerifRuleName());
        verifBatch.setMainVerifRuleType(verifRuleDict.getVerifRuleType());
        verifBatch.setMainRuleCtlg(verifRuleDict.getRuleCtlg());
        verifBatch.setMainRuleCtlgName(verifRuleDict.getRuleCtlgName());
        verifBatch.setMainInfoCtlg(verifRuleDict.getInfoCtlg());
        verifBatch.setMainInfoCtlgName(verifRuleDict.getInfoCtlgName());
        verifBatch.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        verifBatch.setCreateDate(DateUtils.getNowDate());
        verifBatch.setUpdateDate(DateUtils.getNowDate());
        verifBatch.setStatusDate(DateUtils.getNowDate());
        String objId = String.valueOf(paramMap.get("objId"));
        String objOtherId = String.valueOf(paramMap.get("objOtherId"));
        String objNbr = String.valueOf(paramMap.get("objNbr"));
        String objOtherNbr = String.valueOf(paramMap.get("objOtherNbr"));
        String cykbmc = String.valueOf(paramMap.get("CYKBMC"));
        String cykb = String.valueOf(paramMap.get("CYKB"));
        if (StringUtils.isNotEmpty(objId)) {
            verifBatch.setObjId(objId);
        }
        if (StringUtils.isNotEmpty(objOtherId)) {
            verifBatch.setObjOtherId(objOtherId);
        }
        if (StringUtils.isNotEmpty(objNbr)) {
            verifBatch.setObjNbr(objNbr);
        }
        if (StringUtils.isNotEmpty(objOtherNbr)) {
            verifBatch.setObjOtherNbr(objOtherNbr);
        }
        if (StringUtils.isNotEmpty(cykbmc)) {
            verifBatch.setDeptName(cykbmc);
        }
        if (StringUtils.isNotEmpty(cykb)) {
            verifBatch.setDeptCode(cykb);
        }
    }

    @Deprecated
    private VerifBatchDetail getFilterMainDetailOld(List<VerifBatchDetail> list) {

//        Map<String, List<VerifBatchDetail>> map = new HashMap<>();
//        List<VerifBatchDetail> majorLevel1 = new ArrayList<>();
//        List<VerifBatchDetail> majorLevel2 = new ArrayList<>();
//        List<VerifBatchDetail> majorLevel3 = new ArrayList<>();
//        map.put("majorLevel1", majorLevel1);
//        map.put("majorLevel2", majorLevel2);
//        map.put("majorLevel3", majorLevel3);
//        for (VerifBatchDetail det : list) {
//            String majorLevel = det.getMajorLevel();
//            if ("1".equalsIgnoreCase(majorLevel)) {
//                majorLevel1.add(det);
//            } else if ("2".equalsIgnoreCase(majorLevel)) {
//                majorLevel2.add(det);
//            } else if ("3".equalsIgnoreCase(majorLevel)) {
//                majorLevel3.add(det);
//            }
//        }
        // 先找到严重等级高的
        list.sort((d1, d2) -> {
            return Integer.valueOf(d2.getMajorLevel()) - Integer.valueOf(d1.getMajorLevel());
        });
        // 在严重等级高的部分找到
        VerifBatchDetail detail1 = list.get(0);
        String tarMajorLevel = detail1.getMajorLevel();
        List<VerifBatchDetail> majorLevels = new ArrayList<>();
        for (VerifBatchDetail det : list) {
            String majorLevel = det.getMajorLevel();
            if (tarMajorLevel.equalsIgnoreCase(majorLevel)) {
                majorLevels.add(det);
            }
        }
        majorLevels.sort((d1, d2) -> {
            Long dictId2 = d2.getVerifRuleDictId();
            Long dictId1 = d1.getVerifRuleDictId();
            return Integer.valueOf(String.valueOf(dictId1)) - Integer.valueOf(String.valueOf(dictId2));
        });
        VerifBatchDetail detail = majorLevels.get(0);
        return detail;
    }

    private VerifBatchDetail getFilterMainDetail(List<VerifBatchDetail> list) {
        list.sort((d1, d2) -> {
            Long dictId2 = d2.getShowSort();
            Long dictId1 = d1.getShowSort();
            return Integer.valueOf(String.valueOf(dictId1)) - Integer.valueOf(String.valueOf(dictId2));
        });
        VerifBatchDetail detail = list.get(0);
        return detail;
    }

    private void copyBatchDetailToBatch(VerifBatchDetail detail, VerifBatch batch) {
        batch.setVerifRuleDictId(detail.getVerifRuleDictId());
        batch.setRuleDictNbr(detail.getRuleDictNbr());
        batch.setEnColumnName(detail.getEnColumnName());
        batch.setCnColumnName(detail.getCnColumnName());
        batch.setMainTipsMsg(detail.getTipsMsg());
        batch.setMainVerifRuleType(detail.getVerifRuleType());
        batch.setMainVerifRuleName(detail.getVerifRuleName());
        batch.setMainRuleCtlg(detail.getRuleCtlg());
        batch.setMainRuleCtlgName(detail.getRuleCtlgName());
        batch.setVerifValue(detail.getVerifValue());
    }

    /**
     * 单项校验服务
     *
     * @param veriDict
     * @param verifBatch
     * @param paramMap
     * @return
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public VerifBatchDetail saveVerifDataSingle(VerifRuleDict veriDict, VerifBatch verifBatch, Map<String, Object> paramMap) {
        /**
         * 1、规则字典信息不为空.
         * 2、校验规则前置条件
         * 3、满足前置条件继续执行校验内容
         * 4、校验内容
         * 5、记录校验内容结果
         */
        VerifBatchDetail verifDetail = new VerifBatchDetail();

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
        List<PreconditionColumnRel> preColuRels = getPreconditionColumnRels(veriDict);
        if (preColuRels != null && preColuRels.size() > 0) {
            PreconditionColumnRel columnRel = preColuRels.get(0);
            Boolean preResult = this.verifPreconditionsSingle(columnRel, paramMap);
            if (!preResult) {
                // 不满足前置条件直接校验通过
                return verifDetail;
            }
        }
        //3、校验内容
        Boolean coluResult = this.verifColumnSingle(veriDict, verifBatch, paramMap);

        //
        return verifDetail;
    }

    /**
     * 获取配置数据 PreconditionColumnRel
     *
     * @param veriDict
     * @return
     */
    public List<PreconditionColumnRel> getPreconditionColumnRels(VerifRuleDict veriDict) {
        if (BusiConstants.VERIF_CONFIG_USE_CACHE_SWITCH) {
            return preColuRelServ.getPreconditionColumnRelFromCache(veriDict);
        } else {
            PreconditionColumnRel qryPreColuRel = new PreconditionColumnRel();
            qryPreColuRel.setVerifRuleDictId(veriDict.getVerifRuleDictId());
            qryPreColuRel.setRuleDictNbr(veriDict.getRuleDictNbr());
            qryPreColuRel.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            List<PreconditionColumnRel> preColuRels = preColuRelDao.selectPreconditionColumnRelList(qryPreColuRel);
            return preColuRels;
        }
    }

    /**
     * 单项的前置条件判断
     *
     * @param preColuRel
     * @param paramMap
     * @return 返回内容是校验结果， true是满足前置条件。false是不满足前置条件
     */
    private Boolean verifPreconditionsSingle(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        boolean preResult = false;
        String verifColumnName = preColuRel.getVerifColumnName();
        Object verifColuObj = paramMap.get(verifColumnName);
        String relType = preColuRel.getRelType();
        // 首先判断本次的值是否可为空
        String majorLevel = preColuRel.getMajorLevel();
        if (BusiConstants.MAJOR_LEVEL_NOT_NULL.equalsIgnoreCase(majorLevel)) {
            // 必填项校验，如果不满足直接返回
            if (verifColuObj == null || StringUtils.isEmpty(verifColuObj.toString())) {
                return preResult;
            } else {
                // 判断是否仅校验值为空
                if (BusiConstants.REL_TYPE_A0.equalsIgnoreCase(relType)) {
                    preResult = true;
                    return preResult;
                }
            }
        }
        // 根据类型判断关联项的内容
        if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_A)) {
            preResult = this.judgeTypeA(preColuRel, paramMap);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_B)) {
            preResult = this.judgeTypeB(preColuRel, paramMap);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_C)) {
            preResult = this.judgeTypeC(preColuRel, paramMap);
        } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_D)) {
            preResult = this.judgeTypeD(preColuRel, paramMap);
        } else {
            // TODO  确认没有的类型
        }

        return preResult;
    }

    /**
     * @param preColuRel
     * @param paramMap
     * @return
     */
    private boolean judgeTypeA(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        String relType = preColuRel.getRelType();
        String columnValueType = preColuRel.getColumnValueType();
        /** 校验第一个属性 ***/
        char relType1 = relType.charAt(1);
        boolean relResult = true;
        String relColumnSt = preColuRel.getRelColumnSt();
        if (StringUtils.isNotEmpty(relColumnSt)) {
            Object columnStObj = paramMap.get(relColumnSt);
            String columnValueSt = preColuRel.getColumnValueSt();
            if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueSt)) {
                if (columnStObj == null || StringUtils.isEmpty(String.valueOf(columnStObj))) {
                    relResult = false;
                    return relResult;
                }
            } else if (BusiConstants.COLUNM_VALUE_NULL.equalsIgnoreCase(columnValueSt)) {
                if (!(columnStObj == null || StringUtils.isEmpty(String.valueOf(columnStObj)))) {
                    relResult = false;
                    return relResult;
                }
            } else {
                // 按照数据类型获取值
                char relValueType1 = columnValueType.charAt(1);
                Map<String, Object> objectMap1 = this.judgeColumnValueTypeA(columnStObj, relValueType1, columnValueSt, relType1);
                Object checkReult1 = objectMap1.get("checkReult");
                if (checkReult1 != null) {
                    relResult = (Boolean) checkReult1;
                    if (!relResult) {
                        return relResult;
                    }
                }
            }
        }
        /** 校验第二个属性 ***/
        char relType2 = relType.charAt(2);
        String relColumnNd = preColuRel.getRelColumnNd();
        if (StringUtils.isNotEmpty(relColumnNd)) {
            Object columnNdObj = paramMap.get(relColumnNd);
            String columnValueNd = preColuRel.getColumnValueNd();
            if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueNd)) {
                if (columnNdObj == null || StringUtils.isEmpty(String.valueOf(columnNdObj))) {
                    relResult = false;
                    return relResult;
                }
            } else if (BusiConstants.COLUNM_VALUE_NULL.equalsIgnoreCase(columnValueNd)) {
                if (!(columnNdObj == null || StringUtils.isEmpty(String.valueOf(columnNdObj)))) {
                    relResult = false;
                    return relResult;
                }
            } else {
                // 按照数据类型获取值
                char relValueType2 = columnValueType.charAt(2);
                Map<String, Object> objectMap2 = this.judgeColumnValueTypeA(columnNdObj, relValueType2, columnValueNd, relType2);
                Object checkReult2 = objectMap2.get("checkReult");
                if (checkReult2 != null) {
                    relResult = (Boolean) checkReult2;
                    if (!relResult) {
                        return relResult;
                    }
                }
            }
        }
        /** 校验第三个属性 ***/
        char relType3 = relType.charAt(3);
        String relColumnRd = preColuRel.getRelColumnRd();
        if (StringUtils.isNotEmpty(relColumnRd)) {
            Object columnRdObj = paramMap.get(relColumnRd);
            String columnValueRd = preColuRel.getColumnValueRd();
            if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueRd)) {
                if (columnRdObj == null || StringUtils.isEmpty(String.valueOf(columnRdObj))) {
                    relResult = false;
                    return relResult;
                }
            }
            if (BusiConstants.COLUNM_VALUE_NULL.equalsIgnoreCase(columnValueRd)) {
                if (!(columnRdObj == null || StringUtils.isEmpty(String.valueOf(columnRdObj)))) {
                    relResult = false;
                    return relResult;
                }
            } else {
                // 按照数据类型获取值
                char relValueType3 = columnValueType.charAt(3);
                Map<String, Object> objectMap3 = this.judgeColumnValueTypeA(columnRdObj, relValueType3, columnValueRd, relType3);
                Object checkReult3 = objectMap3.get("checkReult");
                if (checkReult3 != null) {
                    relResult = (Boolean) checkReult3;
                    if (!relResult) {
                        return relResult;
                    }
                }
            }
        }
        /** 校验第四个属性 ***/
        char relType4 = relType.charAt(4);
        String relColumnTh = preColuRel.getRelColumnTh();
        if (StringUtils.isNotEmpty(relColumnTh)) {
            Object columnThObj = paramMap.get(relColumnTh);
            String columnValueTh = preColuRel.getColumnValueTh();
            if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueTh)) {
                if (columnThObj == null || StringUtils.isEmpty(String.valueOf(columnThObj))) {
                    relResult = false;
                    return relResult;
                }
            } else if (BusiConstants.COLUNM_VALUE_NULL.equalsIgnoreCase(columnValueTh)) {
                if (!(columnThObj == null || StringUtils.isEmpty(String.valueOf(columnThObj)))) {
                    relResult = false;
                    return relResult;
                }
            } else {
                // 按照数据类型获取值
                char relValueType4 = columnValueType.charAt(4);
                Map<String, Object> objectMap4 = this.judgeColumnValueTypeA(columnThObj, relValueType4, columnValueTh, relType4);
                Object checkReult4 = objectMap4.get("checkReult");
                if (checkReult4 != null) {
                    relResult = (Boolean) checkReult4;
                    if (!relResult) {
                        return relResult;
                    }
                }
            }
        }
        /** 校验第五个属性 ***/
        char relType5 = relType.charAt(5);
        String relColumnFth = preColuRel.getRelColumnFth();
        if (StringUtils.isNotEmpty(relColumnFth)) {
            Object columnFthObj = paramMap.get(relColumnFth);
            String columnValueFth = preColuRel.getColumnValueFth();
            if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueFth)) {
                if (columnFthObj == null || StringUtils.isEmpty(String.valueOf(columnFthObj))) {
                    relResult = false;
                    return relResult;
                }
            } else if (BusiConstants.COLUNM_VALUE_NULL.equalsIgnoreCase(columnValueFth)) {
                if (!(columnFthObj == null || StringUtils.isEmpty(String.valueOf(columnFthObj)))) {
                    relResult = false;
                    return relResult;
                }
            } else {
                // 按照数据类型获取值
                char relValueType5 = columnValueType.charAt(5);
                Map<String, Object> objectMap5 = this.judgeColumnValueTypeA(columnFthObj, relValueType5, columnValueFth, relType5);
                Object checkReult5 = objectMap5.get("checkReult");
                if (checkReult5 != null) {
                    relResult = (Boolean) checkReult5;
                    if (!relResult) {
                        return relResult;
                    }
                }
            }
        }
        return relResult;
    }

    private Map<String, Object> judgeColumnValueTypeA(Object columnStObj, char valType, String tarVal, char relType) {
        Map<String, Object> result = new HashMap<>();
        if (BusiConstants.VALUE_TYPE_CODE_0 == valType) {
            result.put("checkReult", true);
        } else if (BusiConstants.VALUE_TYPE_CODE_1 == valType) {
            String columnSt = String.valueOf(columnStObj);
            result.put("columnSt", columnSt);
            result.put("tarVal", tarVal);
            if (BusiConstants.REL_TYPE_CODE_1 == relType) {
                if (columnSt.equals(tarVal)) {
                    result.put("checkReult", true);
                } else {
                    result.put("checkReult", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
                if (columnSt.equals(tarVal)) {
                    result.put("checkReult", false);
                } else {
                    result.put("checkReult", true);
                }
            } else if (BusiConstants.REL_TYPE_CODE_6 == relType) {
                if (Integer.parseInt(columnSt) <= Integer.parseInt(tarVal)) {
                    result.put("checkReult", true);
                } else {
                    result.put("checkReult", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_7 == relType) {
                if (columnSt.contains(tarVal)) {
                    result.put("checkReult", true);
                } else {
                    result.put("checkReult", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_8 == relType) {
                if (columnSt.contains(tarVal)) {
                    result.put("checkReult", false);
                } else {
                    result.put("checkReult", true);
                }
            }
        } else if (BusiConstants.VALUE_TYPE_CODE_2 == valType) {
            Long columnStLong = Long.valueOf(String.valueOf(columnStObj));
            result.put("columnStLong", columnStLong);
            Long tarLong = Long.valueOf(String.valueOf(tarVal));
            result.put("tarLong", tarLong);
            this.allCompareLong(result, columnStLong, tarLong, relType);
        } else if (BusiConstants.VALUE_TYPE_CODE_3 == valType) {
            String columnSts = String.valueOf(columnStObj);
            String[] split = tarVal.split("-");
            List<String> values = Arrays.asList(split);
            result.put("values", values);
            result.put("tarVal", tarVal);
            if (BusiConstants.REL_TYPE_CODE_1 == relType) {
                if (values.contains(columnSts)) {
                    result.put("checkReult", true);
                } else {
                    result.put("checkReult", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
                if (!values.contains(columnSts)) {
                    result.put("checkReult", true);
                } else {
                    result.put("checkReult", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_7 == relType) {
                boolean checkReult = false;
                for (String valueStr : values) {
                    if (valueStr.contains(columnSts)) {
                        checkReult = true;
                        break;
                    }
                }
                result.put("checkReult", checkReult);
            } else if (BusiConstants.REL_TYPE_CODE_8 == relType) {
                boolean checkReult = true;
                for (String valueStr : values) {
                    if (valueStr.contains(columnSts)) {
                        checkReult = false;
                        break;
                    }
                }
                result.put("checkReult", checkReult);
            }
        } else if (BusiConstants.VALUE_TYPE_CODE_4 == valType) {
            Date columnStDate = (Date) columnStObj;
            result.put("columnStDate", columnStDate);
            Date tarValdate = DateUtils.parseDate(tarVal);
            result.put("tarVal", tarValdate);
            Long columnStLong = columnStDate.getTime();
            Long tarLong = tarValdate.getTime();
            this.allCompareLong(result, columnStLong, tarLong, relType);
        } else if (BusiConstants.VALUE_TYPE_CODE_5 == valType) {
            Double columnStDouble = Double.valueOf(String.valueOf(columnStObj));
            result.put("columnStDouble", columnStDouble);
            Double tarValDouble = Double.valueOf(String.valueOf(tarVal));
            result.put("tarVal", tarValDouble);
            this.allCompareDouble(result, columnStDouble, tarValDouble, relType);
        }
        return result;
    }

    private Map<String, Object> allCompareLong(Map<String, Object> result, Long columnStLong, Long tarLong, char relType) {
        if (BusiConstants.REL_TYPE_CODE_1 == relType) {
            if (columnStLong.equals(tarLong)) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
            if (columnStLong.equals(tarLong)) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_3 == relType) {
            if (columnStLong > tarLong) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_4 == relType) {
            if (columnStLong >= tarLong) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_5 == relType) {
            if (columnStLong < tarLong) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_6 == relType) {
            if (columnStLong <= tarLong) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        }
        return result;
    }

    private Map<String, Object> allCompareDouble(Map<String, Object> result, Double colu, Double tar, char relType) {
        if (BusiConstants.REL_TYPE_CODE_1 == relType) {
            if (StringUtils.equalsDouble(colu, tar)) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
            if (StringUtils.equalsDouble(colu, tar)) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_3 == relType) {
            if (colu > tar) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_4 == relType) {
            if (colu >= tar) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_5 == relType) {
            if (colu < tar) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_6 == relType) {
            if (colu <= tar) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        }
        return result;
    }

    private boolean judgeTypeB(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean relResult = true;
        String columnValueSt = preColuRel.getColumnValueSt();
        String columnValueNd = preColuRel.getColumnValueNd();
        String relColumnSt = preColuRel.getRelColumnSt();
        String relColumnNd = preColuRel.getRelColumnNd();
        Object coluObj1 = paramMap.get(relColumnSt);
        Object coluObj2 = paramMap.get(relColumnNd);

        String columnValueType = preColuRel.getColumnValueType();
        /***
         * B大类值类型：
         * 第一位支持 2是数字类型，4是日期类型（日期类型是计算天数），5是小数类型
         */
        char coluType = columnValueType.charAt(1);
        /**
         * B大类 B11000
         * 第一位是 1 是指两个指的相减计算，2 两个比较的关系,
         * 第二位是关系 对应的1是等于，2是不相等，3是大于值，4是大于等于，5是小于，6是小等于。
         */
        String relType = preColuRel.getRelType();
        char coluRel = relType.charAt(1);
        char compareType = relType.charAt(2);
        Map<String, Object> result = new HashMap<>();
        if (BusiConstants.VALUE_TYPE_CODE_1 == coluType) {
            // 字符串只有相等和不等，没有计算关系
            String colu1 = String.valueOf(coluObj1);
            String colu2 = String.valueOf(coluObj2);
            boolean exeFlag = true;
            if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueSt)) {
                    if (StringUtils.isEmpty(colu1)) {
                        result.put("checkReult", false);
                        exeFlag = false;
                    }
                }
                if (exeFlag && BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(columnValueNd)) {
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
        } else if (BusiConstants.VALUE_TYPE_CODE_2 == coluType) {
            if (StringUtils.isNull(coluObj1) || StringUtils.isNull(coluObj2)) {
                result.put("checkReult", false);
            } else {
                Long coluLong1 = Long.valueOf(String.valueOf(coluObj1));
                Long coluLong2 = Long.valueOf(String.valueOf(coluObj2));
                if (BusiConstants.REL_TYPE_B_CODE_1 == coluRel) {
                    long sumLong = coluLong1 - coluLong2;
                    Long coluValue = Long.valueOf(String.valueOf(columnValueSt));
                    this.allCompareLong(result, sumLong, coluValue, compareType);
                } else if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                    this.allCompareLong(result, coluLong1, coluLong2, compareType);
                }
            }
        } else if (BusiConstants.VALUE_TYPE_CODE_4 == coluType) {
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
                    Integer tarDays = Integer.valueOf(columnValueSt);
                    this.allCompareInt(result, days, tarDays, compareType);
                } else if (BusiConstants.REL_TYPE_B_CODE_2 == coluRel) {
                    long time1 = coluDate1.getTime();
                    long time2 = coluDate2.getTime();
                    this.allCompareLong(result, time1, time2, compareType);
                }
            }
        } else if (BusiConstants.VALUE_TYPE_CODE_5 == coluType) {
            if (StringUtils.isNull(coluObj1) || StringUtils.isNull(coluObj2)) {
                result.put("checkReult", false);
            } else {
                Double coluDouble1 = Double.valueOf(String.valueOf(coluObj1));
                Double coluDouble2 = Double.valueOf(String.valueOf(coluObj2));
                if (BusiConstants.REL_TYPE_B_CODE_1 == coluRel) {
                    Double sumDouble = coluDouble1 - coluDouble2;
                    Double coluValue = Double.valueOf(String.valueOf(columnValueSt));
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

    private Map<String, Object> allCompareInt(Map<String, Object> result, Integer colu, Integer tar, char relType) {
        if (BusiConstants.REL_TYPE_CODE_1 == relType) {
            if (colu.equals(tar)) {
                result.put("checkReult", true);
            } else {
                result.put("checkReult", false);
            }
        } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
            if (colu.equals(tar)) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_3 == relType) {
            if (colu > tar) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_4 == relType) {
            if (colu >= tar) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_5 == relType) {
            if (colu < tar) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        } else if (BusiConstants.REL_TYPE_CODE_6 == relType) {
            if (colu <= tar) {
                result.put("checkReult", false);
            } else {
                result.put("checkReult", true);
            }
        }
        return result;
    }

    private boolean judgeTypeC(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        String relType = preColuRel.getRelType();
        if (BusiConstants.REL_TYPE_C10000.equalsIgnoreCase(relType)) {
            return this.judgeTypeC10000(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C10001.equalsIgnoreCase(relType)) {
            return this.judgeTypeC10001(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C10002.equalsIgnoreCase(relType)) {
            return this.judgeTypeC10002(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C22000.equalsIgnoreCase(relType)) {
            return this.judgeTypeC22000(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C23000.equalsIgnoreCase(relType)) {
            return this.judgeTypeC23000(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C23100.equalsIgnoreCase(relType)) {
            return this.judgeTypeC23100(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C30000N.equalsIgnoreCase(relType)) {
            return this.judgeTypeC30000N(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C41000.equalsIgnoreCase(relType)) {
            return this.judgeTypeC41000(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C42000.equalsIgnoreCase(relType)) {
            return this.judgeTypeC42000(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C60000.equalsIgnoreCase(relType)) {
            return this.judgeTypeC60000(preColuRel, paramMap);

        } else if (BusiConstants.REL_TYPE_C61000.equalsIgnoreCase(relType)) {
            return this.judgeTypeC61000(preColuRel, paramMap);

        }
        return false;
    }

    /**
     * 诊断名称或者诊断编码包含新生儿相关
     *
     * @param preColuRel
     * @param paramMap
     * @return
     */
    private boolean judgeTypeC10000(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = false;
        Set<Map.Entry<String, String>> entries = BusiConstants.DIAG_ITEM_KEY_MAP.entrySet();
        VerifBornDiagDict qryVerifBorn = new VerifBornDiagDict();
        qryVerifBorn.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        String columnValueFth = preColuRel.getColumnValueFth();
        if (StringUtils.isNotEmpty(columnValueFth)) {
            qryVerifBorn.setDataVersion(columnValueFth);
        }
        List<VerifBornDiagDict> bornDicts = verifBornDiagDictDao.selectVerifBornDiagDictList(qryVerifBorn);
        int size = bornDicts.size() + 10;
        List<String> bornDiagNames = new ArrayList<>(size);
        List<String> bornDiagCodes = new ArrayList<>(size);
        bornDicts.forEach(e -> {
            bornDiagNames.add(e.getBornDiagName());
            bornDiagCodes.add(e.getBornDiagCode());
        });
        for (Map.Entry<String, String> entry : entries) {
            String key = entry.getKey();
            String valueType = entry.getValue();
            String checkValue = String.valueOf(paramMap.get(key));
            if (BusiConstants.CODE.equalsIgnoreCase(valueType)) {
                if (bornDiagCodes.contains(checkValue)) {
                    preResult = true;
                    break;
                }
            } else if (BusiConstants.CODE.equalsIgnoreCase(valueType)) {
                if (bornDiagNames.contains(checkValue)) {
                    preResult = true;
                    break;
                }
            }
        }
        return preResult;
    }

    private boolean judgeTypeC10001(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = false;
        Set<Map.Entry<String, String>> entries = BusiConstants.DIAG_ITEM_KEY_MAP.entrySet();
        String columnValueType = preColuRel.getColumnValueType();
        String columnValueSt = preColuRel.getColumnValueSt();
        List<String> bornDiagCodes = new ArrayList<>();
        if (BusiConstants.REL_VALUE_TYPE_C20000.equalsIgnoreCase(columnValueType)) {
            // 单个枚举值
            bornDiagCodes.add(columnValueSt.trim());
        } else if (BusiConstants.REL_VALUE_TYPE_C20001.equalsIgnoreCase(columnValueType)) {
            // 多个枚举值
            String[] split = columnValueSt.split("-");
            List<String> list = Arrays.asList(split);
            list.forEach((e) -> {
                bornDiagCodes.add(e.trim());
            });
        } else if (BusiConstants.REL_VALUE_TYPE_C20002.equalsIgnoreCase(columnValueType)) {
            // 顺序值
            String[] split = columnValueSt.split("-");
            String start = split[0];
            String end = split[1];
            this.getAllSeqencingDiagCodes(start, end, bornDiagCodes);
        }
        for (Map.Entry<String, String> entry : entries) {
            String key = entry.getKey();
            String checkValue = String.valueOf(paramMap.get(key));
            if (StringUtils.isNotEmpty(checkValue) && checkValue.length() >= 2) {
                checkValue = checkValue.substring(0, 2);
                if (bornDiagCodes.contains(checkValue)) {
                    preResult = true;
                    break;
                }
            }
        }
        return preResult;
    }

    private void getAllSeqencingDiagCodes(String startDiag, String endDiag, List<String> diagCodes) {
        if (diagCodes == null) {
            diagCodes = new ArrayList<>();
        }
        char startChar = startDiag.charAt(0);
        char endChar = endDiag.charAt(0);
        String startNumberStr = StringUtils.getNumberFromStr(startDiag);
        Integer startHead = Integer.valueOf(startNumberStr);
        String endNumberStr = StringUtils.getNumberFromStr(endDiag);
        Integer endTail = Integer.valueOf(endNumberStr);
        if (startChar == endChar) {
            List<String> allDiagCodes = this.getAllDiagCodesSingle(startChar, startHead, endTail);
            diagCodes.addAll(allDiagCodes);
        } else {
            List<String> startDiags = this.getAllDiagCodesSingle(startChar, startHead, 99);
            diagCodes.addAll(startDiags);
            if ((endChar - startChar) > 1) {
                for (int i = startChar; i < endChar; i++) {
                    char tempChar = (char) i;
                    List<String> tempDiagCodes = this.getAllDiagCodesSingle(tempChar, 0, 99);
                    diagCodes.addAll(tempDiagCodes);
                }
            }
            List<String> endDiagCodes = this.getAllDiagCodesSingle(endChar, 0, endTail);
            diagCodes.addAll(endDiagCodes);
            diagCodes = diagCodes.stream().distinct().collect(Collectors.toList());
        }


    }

    private List<String> getAllDiagCodesSingle(char startChar, Integer start, Integer end) {
        List<String> diagCodes = new ArrayList<>();
        for (int i = start; i <= end; i++) {
            String diagCodeStr = "";
            if (i < 10) {
                diagCodeStr = startChar + "0" + i;
            } else {
                diagCodeStr = startChar + "" + i;
            }
            diagCodes.add(diagCodeStr);
        }
        return diagCodes;
    }

    private boolean judgeTypeC10002(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = false;
        String columnValueType = preColuRel.getColumnValueType();
        String columnValueSt = preColuRel.getColumnValueSt();
        String columnSt = preColuRel.getRelColumnSt();
        List<String> checkDiagCodes = new ArrayList<>();
        if (StringUtils.isNotEmpty(columnSt)) {
            String checkValue = String.valueOf(paramMap.get(columnSt));
            if (StringUtils.isNotEmpty(checkValue)) {
                checkDiagCodes.add(checkValue);
            }
        } else {
            Set<Map.Entry<String, String>> entries = BusiConstants.DIAG_ITEM_KEY_MAP.entrySet();
            for (Map.Entry<String, String> entry : entries) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (BusiConstants.CODE.equalsIgnoreCase(value)) {
                    String checkValue = String.valueOf(paramMap.get(key));
                    if (StringUtils.isNotEmpty(checkValue)) {
                        checkDiagCodes.add(checkValue);
                    }
                }
            }
        }
        List<String> tarDiagCodes = new ArrayList<>();
        if (BusiConstants.REL_VALUE_TYPE_C20000.equalsIgnoreCase(columnValueType)) {
            // 单个枚举值
            tarDiagCodes.add(columnValueSt.trim());
        } else if (BusiConstants.REL_VALUE_TYPE_C20001.equalsIgnoreCase(columnValueType)) {
            // 多个枚举值
            String[] split = columnValueSt.split("-");
            List<String> list = Arrays.asList(split);
            list.forEach((e) -> {
                tarDiagCodes.add(e.trim());
            });
        } else if (BusiConstants.REL_VALUE_TYPE_C20002.equalsIgnoreCase(columnValueType)) {
            // 顺序值
            String[] split = columnValueSt.split("-");
            String start = split[0];
            String end = split[1];
            this.getAllSeqencingDiagCodes(start, end, tarDiagCodes);
        }
        for (String checkValue : checkDiagCodes) {
            // 校验前三位
            if (StringUtils.isNotEmpty(checkValue) && checkValue.length() >= 2) {
                checkValue = checkValue.substring(0, 2);
                if (tarDiagCodes.contains(checkValue)) {
                    preResult = true;
                    break;
                }
            }
        }
        String columnNd = preColuRel.getRelColumnNd();
        if (StringUtils.isNotEmpty(columnNd) && preResult) {
            Object o = paramMap.get(columnNd);
            if (StringUtils.isNotNull(o)) {
                preResult = false;
                Double fee = Double.valueOf(String.valueOf(o));
                String columnValueNd = preColuRel.getColumnValueNd();
                Double tarDouble = Double.valueOf(columnValueNd);
                if (fee > tarDouble) {
                    preResult = true;
                }
            }
        }
        String relColumnRd = preColuRel.getRelColumnRd();
        if (StringUtils.isNotEmpty(relColumnRd) && preResult) {
            Object o = paramMap.get(columnNd);
            preResult = false;
            if (StringUtils.isNotNull(o)) {
                preResult = true;
            }
        }
        return preResult;
    }

    private boolean judgeTypeC22000(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = true;
        String relColumnSt = preColuRel.getRelColumnSt();
        if (StringUtils.isNotEmpty(relColumnSt)) {
            String columnValueSt = preColuRel.getColumnValueSt();
            preResult = this.judgeTypeC220Single(relColumnSt, columnValueSt, paramMap, preColuRel);
            if (!preResult) {
                return preResult;
            }
        }
        String relColumnNd = preColuRel.getRelColumnNd();
        if (StringUtils.isNotEmpty(relColumnNd)) {
            String columnValueNd = preColuRel.getColumnValueNd();
            preResult = this.judgeTypeC220Single(relColumnNd, columnValueNd, paramMap, preColuRel);
            if (!preResult) {
                return preResult;
            }
        }
        if (StringUtils.isEmpty(relColumnSt) && StringUtils.isEmpty(relColumnNd)) {
            preResult = false;
        }
        return preResult;
    }

    private boolean judgeTypeC220Single(String relColumn, String relColuValue, Map<String, Object> paramMap, PreconditionColumnRel preColuRel) {
        Boolean preResult = false;
        String columnValueFth = preColuRel.getColumnValueFth();
        if (StringUtils.isNotEmpty(relColumn)) {
            if (BusiConstants.CODE.equalsIgnoreCase(relColuValue)) {
                // 校验诊断编码
                String code = String.valueOf(paramMap.get(relColumn));
                MedIaaaDxDict dxDict = new MedIaaaDxDict();
                dxDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                dxDict.setDiagCode(code);
                dxDict.setCodeType(BusiConstants.TYEP_CODE_WHITE);
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    dxDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaDxDict> dxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(dxDict);
                preResult = !ListUtil.isListEmpty(dxDicts);
            } else if (BusiConstants.NAME.equalsIgnoreCase(relColuValue)) {
                // 校验诊断名称
                String name = String.valueOf(paramMap.get(relColumn));
                MedIaaaDxDict dxDict = new MedIaaaDxDict();
                dxDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                dxDict.setDiagName(name);
                dxDict.setCodeType(BusiConstants.TYEP_CODE_WHITE);
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    dxDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaDxDict> dxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(dxDict);
                preResult = !ListUtil.isListEmpty(dxDicts);
            }
        }
        return preResult;
    }

    private boolean judgeTypeC23000(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        boolean preResult = true;
        String relColumnSt = preColuRel.getRelColumnSt();
        if (StringUtils.isNotEmpty(relColumnSt)) {
            String columnValueSt = preColuRel.getColumnValueSt();
            preResult = this.judgeTypeC230Single(relColumnSt, columnValueSt, paramMap, preColuRel);
            if (!preResult) {
                return preResult;
            }
        }
        String relColumnNd = preColuRel.getRelColumnNd();
        if (StringUtils.isNotEmpty(relColumnNd)) {
            String columnValueNd = preColuRel.getColumnValueNd();
            preResult = this.judgeTypeC230Single(relColumnNd, columnValueNd, paramMap, preColuRel);
            if (!preResult) {
                return preResult;
            }
        }
        if (StringUtils.isEmpty(relColumnSt) && StringUtils.isEmpty(relColumnNd)) {
            preResult = false;
        }
        return preResult;
    }

    private boolean judgeTypeC230Single(String relColumn, String relColuValue, Map<String, Object> paramMap, PreconditionColumnRel preColuRel) {
        Boolean preResult = false;
        String columnValueFth = preColuRel.getColumnValueFth();
        if (StringUtils.isNotEmpty(relColumn)) {
            if (BusiConstants.CODE.equalsIgnoreCase(relColuValue)) {
                // 校验手术编码编码
                String code = String.valueOf(paramMap.get(relColumn));
                MedIaaaOperDict operDict = new MedIaaaOperDict();
                operDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                operDict.setOperationCode(code);
                operDict.setCodeType(BusiConstants.TYEP_CODE_WHITE);
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    operDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaOperDict> operDicts = medIaaaOperDictDao.selectMedIaaaOperDictList(operDict);
                if (ListUtil.isListEmpty(operDicts)) {
                    preResult = false;
                } else {
                    preResult = true;
                }
            } else if (BusiConstants.NAME.equalsIgnoreCase(relColuValue)) {
                // 校验手术名称
                String name = String.valueOf(paramMap.get(relColumn));
                MedIaaaOperDict operDict = new MedIaaaOperDict();
                operDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                operDict.setOperationName(name);
                operDict.setCodeType(BusiConstants.TYEP_CODE_WHITE);
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    operDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaOperDict> operDicts = medIaaaOperDictDao.selectMedIaaaOperDictList(operDict);
                if (ListUtil.isListEmpty(operDicts)) {
                    preResult = false;
                } else {
                    preResult = true;
                }
            }
        }
        return preResult;
    }

    private boolean judgeTypeC23100(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = true;
        // 先校验是否在医保范围内
        String relColumnSt = preColuRel.getRelColumnSt();
        if (StringUtils.isNotEmpty(relColumnSt)) {
            String columnValueSt = preColuRel.getColumnValueSt();
            preResult = this.judgeTypeC230Single(relColumnSt, columnValueSt, paramMap, preColuRel);
            if (!preResult) {
                return preResult;
            }
        }
        // 在医保范围内，看手术类别
        if (preResult) {
            String columnValueFth = preColuRel.getColumnValueFth();
            String relColumnNd = preColuRel.getRelColumnNd();
            String code = String.valueOf(paramMap.get(relColumnNd));
            String columnValueNd = preColuRel.getColumnValueNd();
            String columnValueType = preColuRel.getColumnValueType();
            List<String> operTypes = new ArrayList<>();
            if ("A10000".equalsIgnoreCase(columnValueType)) {
                operTypes.add(columnValueNd);
            } else if ("A30000".equalsIgnoreCase(columnValueType)) {
                String[] split = columnValueNd.split("-");
                operTypes = Arrays.asList(split);
            }
            String checkOperType = "";
            // 校验手术编码编码
            MedIaaaOperDict operDict = new MedIaaaOperDict();
            operDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            operDict.setOperationCode(code);
            operDict.setCodeType(BusiConstants.TYEP_CODE_WHITE);
            if (StringUtils.isNotEmpty(columnValueFth)) {
                operDict.setDataVersion(columnValueFth);
            }
            List<MedIaaaOperDict> operDicts = medIaaaOperDictDao.selectMedIaaaOperDictList(operDict);
            preResult = false;
            if (!ListUtil.isListEmpty(operDicts)) {
                for (MedIaaaOperDict dict : operDicts) {
                    if (!operTypes.contains(dict.getOperTypeName())) {
                        preResult = true;
                        break;
                    }
                }
            }
        }
        return preResult;
    }

    private boolean judgeTypeC23000BAK(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = true;
        List<String> operCodes = new ArrayList<>();
        // TODO 手术操作编码数据待补充
        String columnValueSt = preColuRel.getColumnValueSt();
        String relColumnSt = preColuRel.getRelColumnSt();
        if (StringUtils.isNotEmpty(relColumnSt)) {
            String checkVal = String.valueOf(paramMap.get(relColumnSt));
            if (!operCodes.contains(checkVal)) {
                preResult = false;
                return preResult;
            }
        }
        String relColumnNd = preColuRel.getRelColumnNd();
        if (StringUtils.isNotEmpty(relColumnNd)) {
            String checkVal = String.valueOf(paramMap.get(relColumnNd));
            String columnValueNd = preColuRel.getColumnValueNd();
            String columnValueType = preColuRel.getColumnValueType();
            // TODO 手术操作类别 怎么对应。
            String checkOperType = "";
            List<String> operTypes = new ArrayList<>();
            if ("A10000".equalsIgnoreCase(columnValueType)) {
                operTypes.add(columnValueNd);
            } else if ("A30000".equalsIgnoreCase(columnValueType)) {
                String[] split = columnValueNd.split("-");
                operTypes = Arrays.asList(split);
            }
            if (!operTypes.contains(checkOperType)) {
                preResult = false;
                return preResult;
            }
        }
        return preResult;
    }

    private boolean judgeTypeC30000N(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = true;
        VerifMajorDiagDict qryVerifMajor = new VerifMajorDiagDict();
        qryVerifMajor.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        String columnValueFth = preColuRel.getColumnValueFth();
        if (StringUtils.isNotEmpty(columnValueFth)) {
            qryVerifMajor.setDataVersion(columnValueFth);
        }
        List<VerifMajorDiagDict> verifMajorDiagDicts = getAllVerifMajorDiagDicts(qryVerifMajor);
        int size = verifMajorDiagDicts.size() + 10;
        List<String> majorNames = new ArrayList<>(size);
        List<String> majorCodes = new ArrayList<>(size);
        verifMajorDiagDicts.forEach(e -> {
            majorNames.add(e.getMajorDiagName());
            majorCodes.add(e.getMajorDiagCode());
        });
        // 住院诊断病情
        String relColumnSt = preColuRel.getRelColumnSt();
        if (StringUtils.isNotEmpty(relColumnSt)) {
            String checkVal = String.valueOf(paramMap.get(relColumnSt));
            if (majorNames.contains(checkVal)) {
                preResult = false;
                return preResult;
            }
        }
        // 住院诊断编码
        String relColumnNd = preColuRel.getRelColumnNd();
        if (StringUtils.isNotEmpty(relColumnNd)) {
            String checkVal = String.valueOf(paramMap.get(relColumnNd));
            if (majorCodes.contains(checkVal)) {
                preResult = false;
                return preResult;
            }
        }
        return preResult;
    }

    /**
     * 获取配置数据 VerifMajorDiagDict
     *
     * @param qryVerifMajor
     * @return
     */
    public List<VerifMajorDiagDict> getAllVerifMajorDiagDicts(VerifMajorDiagDict qryVerifMajor) {
        if (BusiConstants.VERIF_CONFIG_USE_CACHE_SWITCH) {
            return verifMajorDiagDictServ.getAllVerifMajorDiagDictFromCache(qryVerifMajor);
        } else {
            return verifMajorDiagDictDao.selectVerifMajorDiagDictList(qryVerifMajor);
        }
    }

    private boolean judgeTypeC41000(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = true;
        Set<Map.Entry<String, String>> entries = BusiConstants.DIAG_ITEM_KEY_MAP.entrySet();
        Boolean hasS06 = false;
        Boolean nameHasHM = false;
        Boolean hasS062 = false;
        Boolean hasR40 = false;
        String columnValueSt = preColuRel.getColumnValueSt();
        String[] split1 = columnValueSt.split("&");
        String checkhasS06 = split1[0];
        String checkNameHasHM = split1[1];
        String columnValueNd = preColuRel.getColumnValueNd();
        String[] split2 = columnValueNd.split("&");
        String checkHasS062 = split2[0];
        String checkHasR40 = split2[1];
        int size = BusiConstants.DIAG_ITEM_KEY_MAP.size() + 10;
        // 首先获取全部的诊断编码和诊断名称的KEY值
        List<String> diagCodeKeys = new ArrayList<>(size);
        List<String> diagNameKeys = new ArrayList<>(size);
        List<String> diagCodes = new ArrayList<>(size);
        List<String> diagNames = new ArrayList<>(size);
        for (Map.Entry<String, String> entry : entries) {
            String key = entry.getKey();
            String valueType = entry.getValue();
            String checkValue = String.valueOf(paramMap.get(key));
            if (BusiConstants.CODE.equalsIgnoreCase(valueType)) {
                diagCodeKeys.add(key);
                if (StringUtils.isNotEmpty(checkValue)) {
                    diagCodes.add(checkValue);
                }
            } else if (BusiConstants.NAME.equalsIgnoreCase(valueType)) {
                diagNameKeys.add(key);
                if (StringUtils.isNotEmpty(checkValue)) {
                    diagNames.add(checkValue);
                }
            }
        }
        for (String e : diagCodes) {
            if (e.contains(checkhasS06)) {
                hasS06 = true;
            }
            if (e.contains(checkHasS062)) {
                hasS062 = true;
            }
            if (e.contains(checkHasR40)) {
                hasR40 = true;
            }
        }
        for (String e : diagNames) {
            if (e.contains(checkNameHasHM)) {
                nameHasHM = true;
            }
        }
        /**
         diagCodes.forEach(e -> {
         if (e.contains(checkhasS06)) {
         hasS06 = true;
         }
         if (e.contains(checkHasS062)) {
         hasS062 = true;
         }
         if (e.contains(checkHasR40)) {
         hasR40 = true;
         }
         });
         diagNames.forEach(e -> {
         if (e.contains(checkNameHasHM)) {
         nameHasHM = true;
         }
         });*/
        Boolean checkSt = hasS06 && nameHasHM;
        Boolean checkNd = hasS062 && hasR40;
        preResult = checkSt || checkNd;
        return preResult;
    }

    private boolean judgeTypeC42000(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = false;
        Set<Map.Entry<String, String>> entries = BusiConstants.DIAG_ITEM_KEY_MAP.entrySet();
        // 首先获取全部的诊断编码和诊断名称的KEY值
        int size = BusiConstants.DIAG_ITEM_KEY_MAP.size() + 10;
        List<String> diagCodeKeys = new ArrayList<>(size);
        List<String> diagNameKeys = new ArrayList<>(size);
        List<String> diagCodes = new ArrayList<>(size);
        List<String> diagNames = new ArrayList<>(size);
        for (Map.Entry<String, String> entry : entries) {
            String key = entry.getKey();
            String valueType = entry.getValue();
            String checkValue = String.valueOf(paramMap.get(key));
            if (BusiConstants.CODE.equalsIgnoreCase(valueType)) {
                diagCodeKeys.add(key);
                if (StringUtils.isNotEmpty(checkValue)) {
                    diagCodes.add(checkValue.trim());
                }
            } else if (BusiConstants.NAME.equalsIgnoreCase(valueType)) {
                diagNameKeys.add(key);
                if (StringUtils.isNotEmpty(checkValue)) {
                    diagNames.add(checkValue.trim());
                }
            }
        }
        String columnValueSt = preColuRel.getColumnValueSt();
        String[] split = columnValueSt.split("-");
        Set<String> tarSet = new HashSet<>(split.length);
        List<String> list = Arrays.asList(split);
        list.forEach((e) -> {
            tarSet.add(e.trim());
        });
//        String columnValueType = preColuRel.getColumnValueType();
        for (String e : diagCodes) {
            if (tarSet.contains(e)) {
                preResult = true;
            }
        }
        return preResult;
    }

    private boolean judgeTypeC60000(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = true;
        // 诊断名称 和 诊断疾病编码相对应
        String columnSt = preColuRel.getRelColumnSt();
        String columnNd = preColuRel.getRelColumnNd();
        String zyzd = String.valueOf(paramMap.get(columnSt));
        String jbdm = String.valueOf(paramMap.get(columnNd));
        MedIaaaDxDict dxDict = new MedIaaaDxDict();
        dxDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        dxDict.setDiagCode(jbdm);
        dxDict.setDiagName(zyzd);
        String columnValueFth = preColuRel.getColumnValueFth();
        if (StringUtils.isNotEmpty(columnValueFth)) {
            dxDict.setDataVersion(columnValueFth);
        }
        List<MedIaaaDxDict> dxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(dxDict);
        if (ListUtil.isListEmpty(dxDicts)) {
            preResult = false;
        } else {
            preResult = true;
        }
        return preResult;
    }

    private boolean judgeTypeC61000(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        Boolean preResult = true;
        // 手术名称 和 手术编码相对应
        String columnSt = preColuRel.getRelColumnSt();
        String columnNd = preColuRel.getRelColumnNd();
        String ssjczmc = String.valueOf(paramMap.get(columnSt));
        String ssjczbm = String.valueOf(paramMap.get(columnNd));
        MedIaaaOperDict operDict = new MedIaaaOperDict();
        operDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        operDict.setOperationName(ssjczmc);
        operDict.setOperationCode(ssjczbm);
        String columnValueFth = preColuRel.getColumnValueFth();
        if (StringUtils.isNotEmpty(columnValueFth)) {
            operDict.setDataVersion(columnValueFth);
        }
        List<MedIaaaOperDict> medIaaaOpers = medIaaaOperDictDao.selectMedIaaaOperDictList(operDict);
        if (ListUtil.isListEmpty(medIaaaOpers)) {
            preResult = false;
        } else {
            preResult = true;
        }
        return preResult;
    }

    private boolean judgeTypeD(PreconditionColumnRel preColuRel, Map<String, Object> paramMap) {
        boolean preResult = true;
        String relType = preColuRel.getRelType();
        String relColumnSt = preColuRel.getRelColumnSt();
        char type1 = relType.charAt(1);
        if (StringUtils.isNotEmpty(relColumnSt)) {
            preResult = this.judgeColunValueTypeD(type1, relColumnSt, paramMap);
            if (!preResult) {
                return preResult;
            }
        }
        String relColumnNd = preColuRel.getRelColumnNd();
        char type2 = relType.charAt(2);
        if (StringUtils.isNotEmpty(relColumnNd)) {
            preResult = this.judgeColunValueTypeD(type2, relColumnNd, paramMap);
            if (!preResult) {
                return preResult;
            }
        }
        String relColumnRd = preColuRel.getRelColumnRd();
        char type3 = relType.charAt(3);
        if (StringUtils.isNotEmpty(relColumnRd)) {
            preResult = this.judgeColunValueTypeD(type3, relColumnRd, paramMap);
            if (!preResult) {
                return preResult;
            }
        }
        String relColumnTh = preColuRel.getRelColumnTh();
        char type4 = relType.charAt(4);
        if (StringUtils.isNotEmpty(relColumnTh)) {
            preResult = this.judgeColunValueTypeD(type4, relColumnTh, paramMap);
            if (!preResult) {
                return preResult;
            }
        }
        String relColumnFth = preColuRel.getRelColumnFth();
        char type5 = relType.charAt(5);
        if (StringUtils.isNotEmpty(relColumnFth)) {
            preResult = this.judgeColunValueTypeD(type5, relColumnFth, paramMap);
            if (!preResult) {
                return preResult;
            }
        }
        return preResult;
    }

    private boolean judgeColunValueTypeD(char type, String colu, Map<String, Object> paramMap) {
        boolean preResult = true;
        if (type != BusiConstants.REL_TYPE_CODE_0) {
            return preResult;
        } else if (type == BusiConstants.REL_TYPE_CODE_1) {
            String checkValue = String.valueOf(paramMap.get(colu));
            if (StringUtils.isNotEmpty(checkValue)) {
                for (int j = 0; j < checkValue.length(); j++) {
                    if (BusiConstants.UNUSUAL_CHARACTERS_SET.contains(checkValue.charAt(j))) {
                        preResult = false;
                        break;
                    }
                }
            }
        }
        return preResult;
    }

    /**
     * 单项的内容校验判断
     * 不满足条件则需要进行记录结果
     *
     * @param veriDict
     * @param paramMap
     * @return
     */
    private Boolean verifColumnSingle(VerifRuleDict veriDict, VerifBatch verifBatch, Map<String, Object> paramMap) {
        boolean coluResult = true;
        /**
         * 1、首先判断是否存在值域配置
         * 2、如果存在值域配置，则根据attrId查询对应属性，看是否存在必填项，
         * 3、如果没有值域配置，则查询数据校验项目关联关系表，开始复杂校验。
         * 4、复杂校验包含是否必填校验，及其他的关联项目的校验。单独类型的服务开发。
         * 5、记录校验结果。
         */
        Long attrId = veriDict.getAttrId();
        String attrNbr = veriDict.getAttrNbr();
        VerifBatchDetail batchDetail = new VerifBatchDetail();
        Boolean attrFlag = true;
        if (StringUtils.isNull(attrId) || StringUtils.isEmpty(attrNbr)) {
            attrFlag = false;
        }
        String columnName = veriDict.getEnColumnName();
        if (attrFlag) {
            AttrSpec qryAttrSpec = new AttrSpec();
            qryAttrSpec.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            qryAttrSpec.setAttrId(attrId);
            qryAttrSpec.setAttrNbr(attrNbr.trim());
            List<AttrSpec> attrSpecs = attrSpecDao.selectAttrSpecList(qryAttrSpec);
            AttrSpec attrSpec = attrSpecs.get(0);
            Long isNullable = attrSpec.getIsNullable();
            if (BusiConstants.ISNULLABLE_Y == isNullable) {
                // 判断是否为必填项
                Object coluObj = paramMap.get(columnName);
                if (StringUtils.isNull(coluObj)) {
                    // 必填内容
                    copyToVerifBatchDetail(veriDict, batchDetail, verifBatch, paramMap);
                    saveVerifBatchDetailAlong(batchDetail);
                    coluResult = false;
                    return coluResult;
                }
            }
            AttrValue qryAttrVal = new AttrValue();
            qryAttrVal.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            qryAttrVal.setAttrId(attrSpec.getAttrId());
            List<AttrValue> attrValues = attrValueDao.selectAttrValueList(qryAttrVal);
            String paramType = veriDict.getParamType();
            Object obj = paramMap.get(columnName);
            String objToStr = this.getObjToStr(paramType, obj);
            List<String> attrValueStrs = new ArrayList<>();
            attrValues.forEach(e -> {
                String attrValue = e.getAttrValue();
                if (StringUtils.isNotEmpty(attrValue)) {
                    if (BusiConstants.PARAM_TYPE_STR.equalsIgnoreCase(paramType)) {
                        attrValueStrs.add(attrValue);
                    } else if (BusiConstants.PARAM_TYPE_LONG.equalsIgnoreCase(paramType) || BusiConstants.PARAM_TYPE_DOUBLE.equalsIgnoreCase(paramType)) {
                        String val = this.getObjToStr(paramType, attrValue);
                        attrValueStrs.add(val);
                    } else {
                        attrValueStrs.add(attrValue);
                    }
                }
            });
            if (!attrValueStrs.contains(objToStr)) {
                // 判断值是否在值域
                copyToVerifBatchDetail(veriDict, batchDetail, verifBatch, paramMap);
                saveVerifBatchDetailAlong(batchDetail);
                coluResult = false;
                return coluResult;
            }
        }
        List<VerifColumnRel> verifColumnRels = getVerifColumnRels(veriDict);
        if (!ListUtil.isListEmpty(verifColumnRels)) {
            VerifColumnRel coluRel = verifColumnRels.get(0);
            String relType = coluRel.getRelType();
            Boolean colResult = false;
            if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_A)) {
                colResult = this.judgeColuTypeA(coluRel, paramMap, veriDict, verifBatch);
            } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_B)) {
                colResult = this.judgeColuTypeB(coluRel, paramMap, veriDict, verifBatch);
            } else if (relType.startsWith(BusiConstants.REL_TYPE_PREFIX_C)) {
                colResult = this.judgeColuTypeC(coluRel, paramMap, veriDict, verifBatch);
            } else {

            }
        }

        return coluResult;
    }

    /**
     * 获取配置数据 VerifColumnRel
     *
     * @param veriDict
     * @return
     */
    public List<VerifColumnRel> getVerifColumnRels(VerifRuleDict veriDict) {
        if (BusiConstants.VERIF_CONFIG_USE_CACHE_SWITCH) {
            return verifColumnRelServ.getVerifColumnRelFromCache(veriDict);
        } else {
            VerifColumnRel qryVeriColRel = new VerifColumnRel();
            qryVeriColRel.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            qryVeriColRel.setVerifRuleDictId(veriDict.getVerifRuleDictId());
            qryVeriColRel.setRuleDictNbr(veriDict.getRuleDictNbr());
            qryVeriColRel.setVerifColumnName(veriDict.getEnColumnName());
            List<VerifColumnRel> verifColumnRels = verifColumnRelDao.selectVerifColumnRelList(qryVeriColRel);
            return verifColumnRels;
        }
    }

    private void copyToVerifBatchDetail(VerifRuleDict dict, VerifBatchDetail batchDetail, VerifBatch batch, Map<String, Object> paramMap) {
        this.copyToVerifBatchDetailCommon(dict, batchDetail, batch);
        String paramType = dict.getParamType();
        String enColumnName = dict.getEnColumnName();
        Object obj = paramMap.get(enColumnName);
        String objToStr = this.getObjToStr(paramType, obj);
        batchDetail.setVerifValue(objToStr);
    }

    private void copyToVerifBatchDetailCommon(VerifRuleDict dict, VerifBatchDetail batchDetail, VerifBatch batch) {
        String enColumnName = dict.getEnColumnName();
        batchDetail.setVerifBatchId(batch.getVerifBatchId());
        batchDetail.setVerifRuleDictId(dict.getVerifRuleDictId());
        batchDetail.setApplyMethod(batchDetail.getApplyMethod());
        batchDetail.setRuleDictNbr(dict.getRuleDictNbr());
        batchDetail.setPreconditions(dict.getPreconditions());
        batchDetail.setPreconditionsName(dict.getPreconditionsName());
        batchDetail.setCnColumnName(dict.getCnColumnName());
        batchDetail.setEnColumnName(enColumnName);
        batchDetail.setTipsMsg(dict.getTipsMsg());
        batchDetail.setVerifRuleName(dict.getVerifRuleName());
        batchDetail.setVerifRuleType(dict.getVerifRuleType());
        batchDetail.setRuleCtlg(dict.getRuleCtlg());
        batchDetail.setRuleCtlgName(dict.getRuleCtlgName());
        batchDetail.setInfoCtlg(dict.getInfoCtlg());
        batchDetail.setInfoCtlgName(dict.getInfoCtlgName());
        batchDetail.setInfoCtlgTotalScore(dict.getInfoCtlgTotalScore());
        batchDetail.setRuleCtlgTotalScore(dict.getRuleCtlgTotalScore());
        batchDetail.setRuleCtlgLastScore(dict.getRuleCtlgLastScore());
        batchDetail.setRuleItemScore(dict.getRuleItemScore());
        batchDetail.setRuleItemTotalScore(dict.getRuleItemTotalScore());
        batchDetail.setRuleItemTotalLastScore(dict.getRuleItemTotalLastScore());
        batchDetail.setMajorFlag(dict.getMajorFlag());
        batchDetail.setMajorLevel(dict.getMajorLevel());
        batchDetail.setLessScore(dict.getRuleItemScore());
        batchDetail.setShowSort(dict.getShowSort());
        batchDetail.setShowFlag(dict.getShowFlag());
        batchDetail.setModFlag(dict.getModFlag());
        batchDetail.setParamKey(dict.getParamKey());
        batchDetail.setParamPath(dict.getParamPath());
        batchDetail.setParamKey(dict.getParamKey());
        batchDetail.setParamMapKey(dict.getParamMapKey());
        batchDetail.setAttrId(dict.getAttrId());
        batchDetail.setAttrNbr(dict.getAttrNbr());
        batchDetail.setRemark(dict.getRemark());
        batchDetail.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        batchDetail.setCreateDate(DateUtils.getNowDate());
        batchDetail.setUpdateDate(DateUtils.getNowDate());
        batchDetail.setStatusDate(DateUtils.getNowDate());
        // TODO 待定
        batchDetail.setSameItem(dict.getSameItem());
    }

    private String getObjToStr(String paramType, Object obj) {
        String result = "";
        if (StringUtils.isNull(obj)) {
            return result;
        }
        if (BusiConstants.PARAM_TYPE_STR.equalsIgnoreCase(paramType)) {
            result = String.valueOf(obj);
        } else if (BusiConstants.PARAM_TYPE_LONG.equalsIgnoreCase(paramType)) {
            result = String.valueOf(obj);
            Long aLong = Long.valueOf(result);
            result = String.valueOf(aLong);
        } else if (BusiConstants.PARAM_TYPE_DOUBLE.equalsIgnoreCase(paramType)) {
            result = String.valueOf(obj);
            Double aDouble = Double.valueOf(result);
            result = String.valueOf(aDouble);
        } else if (BusiConstants.PARAM_TYPE_DATE.equalsIgnoreCase(paramType)) {
            Date date = DateUtils.parseDate(obj);
            result = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, date);
        }
        return result;
    }

    private boolean judgeColuTypeA(VerifColumnRel coluRel, Map<String, Object> paramMap, VerifRuleDict dict, VerifBatch batch) {
        // 首先判断是否为非空判断
        String relType = coluRel.getRelType();
        boolean colResult = false;
        String verifColumnName = coluRel.getVerifColumnName();
        Object verifColuObj = paramMap.get(verifColumnName);
        // 首先判断本次的值是否可为空
        String majorLevel = coluRel.getMajorLevel();
        if (BusiConstants.MAJOR_LEVEL_NOT_NULL.equalsIgnoreCase(majorLevel)) {
            // 必填项校验，如果不满足直接返回
            if (verifColuObj == null || StringUtils.isEmpty(verifColuObj.toString())) {
                this.saveColumRelDatail(colResult, "", dict, batch);
                return colResult;
            }
        }
        // 判断是否仅校验值为空
        if (BusiConstants.REL_TYPE_A0.equalsIgnoreCase(relType)) {
            colResult = true;
            return colResult;
        }
        String columnValueType = coluRel.getColumnValueType();
        if (StringUtils.isEmpty(columnValueType)) {
            return colResult;
        }
        String columnSt = coluRel.getRelColumnSt();
        if (StringUtils.isNotEmpty(columnSt)) {
            Object columnStObj = paramMap.get(columnSt);
            String columnValueSt = coluRel.getColumnValueSt();
            // 非空字符串判断
            Map<String, Object> strtMap = this.givenStrJudg(columnValueSt, columnStObj);
            Object flag = strtMap.get("verifFlag");
            if (StringUtils.isNotNull(flag)) {
                Boolean verifFlag = Boolean.valueOf(String.valueOf(flag));
                if (!verifFlag) {
                    String verifValue = String.valueOf(strtMap.get("verifValue"));
                    this.saveColumRelDatail(verifFlag, verifValue, dict, batch);
                    return verifFlag;
                }
            }
            if (this.checkGivenStrJudg(columnValueSt)) {
                // 按照数据类型获取值
                char relValueType1 = columnValueType.charAt(1);
                char rel1 = relType.charAt(1);
                Map<String, Object> objectMap1 = this.judgeColRelValTypeA(columnStObj, relValueType1, columnValueSt, rel1);
                Object flag1 = objectMap1.get("verifFlag");
                if (StringUtils.isNotNull(flag1)) {
                    Boolean verifFlag1 = Boolean.valueOf(String.valueOf(flag1));
                    if (!verifFlag1) {
                        String verifValue = String.valueOf(strtMap.get("verifValue"));
                        this.saveColumRelDatail(verifFlag1, verifValue, dict, batch);
                        return verifFlag1;
                    }
                }
            }
        }
        String columnNd = coluRel.getRelColumnNd();
        if (StringUtils.isNotEmpty(columnNd)) {
            Object columnNdObj = paramMap.get(columnNd);
            String columnValueNd = coluRel.getColumnValueNd();
            // 非空字符串判断
            Map<String, Object> strtMap = this.givenStrJudg(columnValueNd, columnNdObj);
            Object flag = strtMap.get("verifFlag");
            if (StringUtils.isNotNull(flag)) {
                Boolean verifFlag = Boolean.valueOf(String.valueOf(flag));
                if (!verifFlag) {
                    String verifValue = String.valueOf(strtMap.get("verifValue"));
                    this.saveColumRelDatail(verifFlag, verifValue, dict, batch);
                    return verifFlag;
                }
            }
            if (this.checkGivenStrJudg(columnValueNd)) {
                // 按照数据类型获取值
                char relValueType1 = columnValueType.charAt(2);
                char rel1 = relType.charAt(2);
                Map<String, Object> objectMap1 = this.judgeColRelValTypeA(columnNdObj, relValueType1, columnValueNd, rel1);
                Object flag1 = objectMap1.get("verifFlag");
                if (StringUtils.isNotNull(flag1)) {
                    Boolean verifFlag1 = Boolean.valueOf(String.valueOf(flag1));
                    if (!verifFlag1) {
                        String verifValue = String.valueOf(strtMap.get("verifValue"));
                        this.saveColumRelDatail(verifFlag1, verifValue, dict, batch);
                        return verifFlag1;
                    }
                }
            }
        }
        String columnRd = coluRel.getRelColumnRd();
        if (StringUtils.isNotEmpty(columnRd)) {
            Object columnNdObj = paramMap.get(columnRd);
            String columnValueRd = coluRel.getColumnValueRd();
            // 非空字符串判断
            Map<String, Object> strtMap = this.givenStrJudg(columnValueRd, columnNdObj);
            Object flag = strtMap.get("verifFlag");
            if (StringUtils.isNotNull(flag)) {
                Boolean verifFlag = Boolean.valueOf(String.valueOf(flag));
                if (!verifFlag) {
                    String verifValue = String.valueOf(strtMap.get("verifValue"));
                    this.saveColumRelDatail(verifFlag, verifValue, dict, batch);
                    return verifFlag;
                }
            }
            if (this.checkGivenStrJudg(columnValueRd)) {
                // 按照数据类型获取值
                char relValueType1 = columnValueType.charAt(3);
                char rel1 = relType.charAt(3);
                Map<String, Object> objectMap1 = this.judgeColRelValTypeA(columnNdObj, relValueType1, columnValueRd, rel1);
                Object flag1 = objectMap1.get("verifFlag");
                if (StringUtils.isNotNull(flag1)) {
                    Boolean verifFlag1 = Boolean.valueOf(String.valueOf(flag1));
                    if (!verifFlag1) {
                        String verifValue = String.valueOf(strtMap.get("verifValue"));
                        this.saveColumRelDatail(verifFlag1, verifValue, dict, batch);
                        return verifFlag1;
                    }
                }
            }
        }
        return colResult;
    }

    // 特殊字符串判断
    private Map<String, Object> givenStrJudg(String givenStr, Object obj) {
        Map<String, Object> resultMap = new HashMap<>();
        boolean verifFlag = true;
        String verifValue = "";
        // 非空字符串判断
        if (BusiConstants.COLUNM_VALUE_NOTNULL.equalsIgnoreCase(givenStr)) {
            if (obj == null || StringUtils.isEmpty(String.valueOf(obj))) {
                verifFlag = false;
            } else {
                verifValue = String.valueOf(obj);
            }
            resultMap.put("verifFlag", verifFlag);
            resultMap.put("verifValue", verifValue);
            return resultMap;
        }
        // 正整数
        if (BusiConstants.COLUNM_VALUE_INTEGER.equalsIgnoreCase(givenStr)) {
            verifValue = String.valueOf(obj);
            verifFlag = false;
            resultMap.put("verifFlag", verifFlag);
            resultMap.put("verifValue", verifValue);
            Pattern pattern = Pattern.compile("[0-9]*");
            boolean matches = pattern.matcher(verifValue).matches();
            if (matches) {
                Integer integer = Integer.valueOf(verifValue);
                if (integer > 0) {
                    verifFlag = true;
                    resultMap.put("verifFlag", verifFlag);
                }
            }
            return resultMap;
        }
        // 0或者正整数  ,自然数
        if (BusiConstants.COLUNM_VALUE_INTEGER0.equalsIgnoreCase(givenStr) || BusiConstants.COLUNM_VALUE_NATURALNUMBER.equalsIgnoreCase(givenStr)) {
            verifValue = String.valueOf(obj);
            verifFlag = false;
            resultMap.put("verifFlag", verifFlag);
            resultMap.put("verifValue", verifValue);
            Pattern pattern = Pattern.compile("[0-9]*");
            boolean matches = pattern.matcher(verifValue).matches();
            if (matches) {
                Integer integer = Integer.valueOf(verifValue);
                if (integer >= 0) {
                    verifFlag = true;
                    resultMap.put("verifFlag", verifFlag);
                }
            }
            return resultMap;
        }
        return resultMap;
    }

    /**
     * 特殊字符是否跳过校验
     *
     * @param tarValue
     * @return
     */
    private boolean checkGivenStrJudg(String tarValue) {
        boolean result = true;
        List<String> specialChars = new ArrayList<>();
        specialChars.add(BusiConstants.COLUNM_VALUE_INTEGER0);
        specialChars.add(BusiConstants.COLUNM_VALUE_NATURALNUMBER);
        specialChars.add(BusiConstants.COLUNM_VALUE_INTEGER);
        specialChars.add(BusiConstants.COLUNM_VALUE_NOTNULL);
        for (String checkChar : specialChars) {
            if (checkChar.equalsIgnoreCase(tarValue)) {
                result = false;
            }
        }
        return result;
    }

    /**
     * @param columnStObj 对象值
     * @param valType     值类型
     * @param tarVal      目标值
     * @param relType
     * @return
     */
    private Map<String, Object> judgeColRelValTypeA(Object columnStObj, char valType, String tarVal, char relType) {
        Map<String, Object> result = new HashMap<>();
        boolean verifFlag = false;
        String verifValue = columnStObj == null ? "" : String.valueOf(columnStObj);
        result.put("verifValue", verifValue);
        if (BusiConstants.VALUE_TYPE_CODE_0 == valType) {
            result.put("verifFlag", verifFlag);
        } else if (BusiConstants.VALUE_TYPE_CODE_1 == valType) {
            // 1是枚举值（全值）
            String checkVal = String.valueOf(columnStObj);
            if (BusiConstants.REL_TYPE_CODE_1 == relType) {
                if (checkVal.equals(tarVal)) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
                if (checkVal.equals(tarVal)) {
                    result.put("verifFlag", false);
                } else {
                    result.put("verifFlag", true);
                }
            } else if (BusiConstants.REL_TYPE_CODE_7 == relType) {
                if (checkVal.contains(tarVal)) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_8 == relType) {
                if (checkVal.contains(tarVal)) {
                    result.put("verifFlag", false);
                } else {
                    result.put("verifFlag", true);
                }
            }
        } else if (BusiConstants.VALUE_TYPE_CODE_2 == valType) {
            // 2是数字类型
            String columnStObjStr = String.valueOf(columnStObj);
            String tarValStr = String.valueOf(tarVal);
            if (StringUtils.isNotEmpty(columnStObjStr) && columnStObjStr.contains(".")) {
                // 兼容部分配置错误数据 ， 处理小数
                Double columnSt = Double.valueOf(columnStObjStr);
                Double tarValD = Double.valueOf(tarValStr);
                this.allCompareDouble(result, columnSt, tarValD, relType);
                result.put("verifFlag", result.get("checkReult"));
            } else {
                Long columnStLong = Long.valueOf(columnStObjStr);
                result.put("columnStLong", columnStLong);
                Long tarLong = Long.valueOf(tarValStr);
                result.put("tarLong", tarLong);
                this.allCompareLong(result, columnStLong, tarLong, relType);
                result.put("verifFlag", result.get("checkReult"));
            }
            result.put("verifValue", columnStObjStr);
        } else if (BusiConstants.VALUE_TYPE_CODE_3 == valType) {
            // 3是多个值（-）拆分
            String[] split = tarVal.split("-");
            List<String> values = Arrays.asList(split);
            String coluVal = String.valueOf(columnStObj);
            result.put("verifValue", coluVal);
            if (BusiConstants.REL_TYPE_CODE_1 == relType) {
                if (values.contains(coluVal)) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_2 == relType) {
                if (!values.contains(coluVal)) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_7 == relType) {
                for (String e : values) {
                    if (e.contains(coluVal)) {
                        verifFlag = true;
                        break;
                    }
                }
                if (verifFlag) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            }
        } else if (BusiConstants.VALUE_TYPE_CODE_4 == valType) {
            // 4是日期类型（年月日）
            Date columnStDate = (Date) columnStObj;
            Date tarValdate = DateUtils.parseDate(tarVal);
            String columnStDates = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, columnStDate);
            result.put("tarVal", tarValdate);
            Long columnStLong = DateUtils.parseDate(columnStDates).getTime();
            Long tarLong = tarValdate.getTime();
            this.allCompareLong(result, columnStLong, tarLong, relType);
            result.put("verifValue", DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, columnStDate));
        } else if (BusiConstants.VALUE_TYPE_CODE_5 == valType) {
            // 5是小数类型
            String columnStObjStr = String.valueOf(columnStObj);
            String tarValStr = String.valueOf(tarVal);
            Double columnSt = Double.valueOf(columnStObjStr);
            Double tarValD = Double.valueOf(tarValStr);
            this.allCompareDouble(result, columnSt, tarValD, relType);
            result.put("verifFlag", result.get("checkReult"));
            result.put("verifValue", columnStObjStr);
        } else if (BusiConstants.VALUE_TYPE_CODE_6 == valType) {
            // 6是日期（到时分秒）
            Date columnStDate = (Date) columnStObj;
            result.put("columnStDate", columnStDate);
            Date tarValdate = DateUtils.parseDate(tarVal);
            result.put("tarVal", tarValdate);
            Long columnStLong = columnStDate.getTime();
            Long tarLong = tarValdate.getTime();
            this.allCompareLong(result, columnStLong, tarLong, relType);
            result.put("verifValue", DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, columnStDate));
            result.put("verifFlag", result.get("checkReult"));
        } else {

        }
        return result;
    }


    private boolean judgeColuTypeB(VerifColumnRel coluRel, Map<String, Object> paramMap, VerifRuleDict dict, VerifBatch batch) {
        String relType = coluRel.getRelType();
        String columnValueType = coluRel.getColumnValueType();
        char rel = relType.charAt(1);
        if (BusiConstants.REL_TYPE_CODE_1 == rel) {
            // 第一为是1 是 REL_COLUMN_ST - REL_COLUMN_ND 和 COLUMN_VALUE_ST 的关系
            String relColumnSt = coluRel.getRelColumnSt();
            String relColumnNd = coluRel.getRelColumnNd();
            String columnValueSt = coluRel.getColumnValueSt();
            if (StringUtils.isEmpty(relColumnSt) || StringUtils.isEmpty(relColumnNd)) {
                // 配置数据不完全，跳过不做校验
            }
            // 1是等于， 2是不相等，3是大于值，4是大于等于，5是小于，6是小等于。
            char rel2 = relType.charAt(2);
            char valType = columnValueType.charAt(1);
            Object relColumnStVal = paramMap.get(relColumnSt);
            Object relColumnNdVal = paramMap.get(relColumnNd);
            Map<String, Object> objectMap1 = this.judgeColRelValTypeB1(relColumnStVal, relColumnNdVal, valType, columnValueSt, valType);
            Boolean verifFlag = Boolean.valueOf(String.valueOf(objectMap1.get("verifFlag")));
            if (!verifFlag) {
                String verifValue = String.valueOf(objectMap1.get("verifValue"));
                // TODO  被校验，记录校验详细信息 这个校验的值究竟是取哪个字段
                this.saveColumRelDatail(verifFlag, verifValue, dict, batch);
                return verifFlag;
            }
        } else if (BusiConstants.REL_TYPE_CODE_2 == rel) {
            // 第一为是2 是 REL_COLUMN_ST 和 REL_COLUMN_ND 的关系
            String relColumnSt = coluRel.getRelColumnSt();
            String relColumnNd = coluRel.getRelColumnNd();
            if (StringUtils.isEmpty(relColumnSt) || StringUtils.isEmpty(relColumnNd)) {
                // 配置数据不完全，跳过不做校验
                return true;
            }
            char rel2 = relType.charAt(2);
            char valType = columnValueType.charAt(1);
            Object relColumnStVal = paramMap.get(relColumnSt);
            Object relColumnNdVal = paramMap.get(relColumnNd);
            Map<String, Object> objectMap2 = this.judgeColRelValTypeB2(relColumnStVal, valType, relColumnNdVal, rel2);
            Boolean verifFlag = Boolean.valueOf(String.valueOf(objectMap2.get("verifFlag")));
            if (!verifFlag) {
                String verifValue = String.valueOf(objectMap2.get("verifValue"));
                // TODO  被校验，记录校验详细信息 这个校验的值究竟是取哪个字段
                this.saveColumRelDatail(verifFlag, verifValue, dict, batch);
                return verifFlag;
            }
        } else if (BusiConstants.REL_TYPE_CODE_3 == rel) {
            // 第一为是3 是 REL_COLUMN_ST  在 COLUMN_VALUE_ST 和 COLUMN_VALUE_ND 值之间的关系
            Map<String, Object> objectMap = this.judgeColRelValTypeB3(coluRel, paramMap);
            Boolean verifFlag = Boolean.valueOf(String.valueOf(objectMap.get("verifFlag")));
            if (!verifFlag) {
                String verifValue = String.valueOf(objectMap.get("verifValue"));
                // TODO  被校验，记录校验详细信息 这个校验的值究竟是取哪个字段
                this.saveColumRelDatail(verifFlag, verifValue, dict, batch);
                return verifFlag;
            }
        } else if (BusiConstants.REL_TYPE_CODE_4 == rel) {
            //  第一为是4 是 特殊类型，需要枚举值处理
            Map<String, Object> objectMap = this.judgeColRelValTypeB4(coluRel, paramMap);
            Boolean verifFlag = Boolean.valueOf(String.valueOf(objectMap.get("verifFlag")));
            if (!verifFlag) {
                String verifValue = String.valueOf(objectMap.get("verifValue"));
                // TODO  被校验，记录校验详细信息 这个校验的值究竟是取哪个字段
                this.saveColumRelDatail(verifFlag, verifValue, dict, batch);
                return verifFlag;
            }
        }
        return false;
    }

    private Map<String, Object> judgeColRelValTypeB1(Object columnStObj, Object columnNdObj, char valType, String tarVal, char relType) {
        Map<String, Object> result = new HashMap<>();
        if (BusiConstants.VALUE_TYPE_CODE_1 == valType) {
            // 字符串不做计算和比较
        } else if (BusiConstants.VALUE_TYPE_CODE_2 == valType) {
            Long columnStLong = Long.valueOf(String.valueOf(columnStObj));
            Long columnNdLong = Long.valueOf(String.valueOf(columnNdObj));
            Long tarLong = Long.valueOf(String.valueOf(tarVal));
            Long checkLong = columnStLong - columnNdLong;
            this.allCompareLong(result, checkLong, tarLong, relType);
            result.put("verifValue", String.valueOf(checkLong) + " - " + String.valueOf(tarLong));
            result.put("verifFlag", result.get("checkReult"));
        } else if (BusiConstants.VALUE_TYPE_CODE_3 == valType) {
            // 字符串不做计算和比较
        } else if (BusiConstants.VALUE_TYPE_CODE_4 == valType) {
            // 4是日期类型（年月日）
            Date columnSt = (Date) columnStObj;
            Date columnNd = (Date) columnNdObj;
            int checkI = DateUtils.differentDaysByMillisecond(columnSt, columnNd);
            Long checkLong = Long.valueOf(checkI);
            Long tarLong = Long.valueOf(String.valueOf(tarVal));
            this.allCompareLong(result, checkLong, tarLong, relType);
            String verifValue = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, columnSt) + " - " + DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, columnNd);
            result.put("verifValue", verifValue);
            result.put("verifFlag", result.get("checkReult"));
        } else if (BusiConstants.VALUE_TYPE_CODE_5 == valType) {
            // 5是小数类型
            Double columnSt = Double.valueOf(String.valueOf(columnStObj));
            Double columnNd = Double.valueOf(String.valueOf(columnNdObj));
            Double tarValD = Double.valueOf(String.valueOf(tarVal));
            Double checkVal = columnSt - columnNd;
            this.allCompareDouble(result, checkVal, tarValD, relType);
            result.put("verifValue", String.valueOf(checkVal));
            result.put("verifFlag", result.get("checkReult"));
        } else if (BusiConstants.VALUE_TYPE_CODE_6 == valType) {
            // 6是（到时分秒）
            Date columnSt = (Date) columnStObj;
            Date columnNd = (Date) columnNdObj;
            Long checkLong = columnSt.getTime() - columnNd.getTime();
            Long tarLong = Long.valueOf(String.valueOf(tarVal));
            this.allCompareLong(result, checkLong, tarLong, relType);
            String verifValue = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, columnSt) + " - " + DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, columnNd);
            result.put("verifValue", verifValue);
            result.put("verifFlag", result.get("checkReult"));
        }
        return result;
    }

    private Map<String, Object> judgeColRelValTypeB2(Object columnStObj, char valType, Object columnNdObj, char relType) {
        Map<String, Object> result = new HashMap<>();
        if (BusiConstants.VALUE_TYPE_CODE_1 == valType) {
            // 字符串不做计算和比较
        } else if (BusiConstants.VALUE_TYPE_CODE_2 == valType) {
            Long columnStLong = Long.valueOf(String.valueOf(columnStObj));
            Long tarLong = Long.valueOf(String.valueOf(columnNdObj));
            this.allCompareLong(result, columnStLong, tarLong, relType);
            result.put("verifValue", String.valueOf(columnStLong) + "-" + String.valueOf(tarLong));
            result.put("verifFlag", result.get("checkReult"));
        } else if (BusiConstants.VALUE_TYPE_CODE_3 == valType) {
            // 字符串不做计算和比较
        } else if (BusiConstants.VALUE_TYPE_CODE_4 == valType) {
            // 4是日期类型（年月日）
            if (StringUtils.isNotNull(columnStObj) && StringUtils.isNotNull(columnNdObj)) {
                Date columnSt = (Date) columnStObj;
                Date columNd = (Date) columnNdObj;
                Date baseDate = DateUtils.parseByDayPattern("1910-12-31");
                int checkI = DateUtils.differentDaysByMillisecond(baseDate, columnSt);
                int tarInt = DateUtils.differentDaysByMillisecond(baseDate, columNd);
                Long checkLong = Long.valueOf(checkI);
                Long tarLong = Long.valueOf(tarInt);
                this.allCompareLong(result, checkLong, tarLong, relType);
                String verifValue = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, columnSt) + " - " + DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD, columNd);
                result.put("verifValue", verifValue);
                result.put("verifFlag", result.get("checkReult"));
            } else {
                result.put("verifValue", "");
                result.put("verifFlag", false);
            }
        } else if (BusiConstants.VALUE_TYPE_CODE_5 == valType) {
            // 5是小数类型
            Double columnSt = Double.valueOf(String.valueOf(columnStObj));
            Double tarValD = Double.valueOf(String.valueOf(columnNdObj));
            this.allCompareDouble(result, columnSt, tarValD, relType);
            result.put("verifValue", String.valueOf(columnSt));
            result.put("verifFlag", result.get("checkReult"));
        } else if (BusiConstants.VALUE_TYPE_CODE_6 == valType) {
            // 6是日期类型（到时分秒）
            if (StringUtils.isNotNull(columnStObj) && StringUtils.isNotNull(columnNdObj)
                    && StringUtils.isNotEmpty(String.valueOf(columnStObj)) && StringUtils.isNotEmpty(String.valueOf(columnNdObj))) {
                Date columnSt = null;
                if (columnStObj instanceof Date) {
                    columnSt = (Date) columnStObj;
                } else {
                    columnSt = DateUtils.parseDate(columnStObj);
                }
                Date tarDate = null;
                if (columnNdObj instanceof Date) {
                    tarDate = (Date) columnNdObj;
                } else {
                    tarDate = DateUtils.parseDate(columnNdObj);
                }
                this.allCompareLong(result, columnSt.getTime(), tarDate.getTime(), relType);
                String verifValue = DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, columnSt) + " - " + DateUtils.parseDateToStr(DateUtils.YYYY_MM_DD_HH_MM_SS, tarDate);
                result.put("verifValue", verifValue);
                result.put("verifFlag", result.get("checkReult"));
            } else {
                result.put("verifValue", "");
                result.put("verifFlag", false);
            }
        }
        return result;
    }

    private Map<String, Object> judgeColRelValTypeB3(VerifColumnRel coluRel, Map<String, Object> paramMap) {
        Map<String, Object> result = new HashMap<>();
        String columnValueType = coluRel.getColumnValueType();
        char valType = columnValueType.charAt(1);
        String relType = coluRel.getRelType();
        char rel = relType.charAt(1);
        String relColumnSt = coluRel.getRelColumnSt();
        if (BusiConstants.VALUE_TYPE_CODE_1 == valType) {
            // 字符串不支持
        } else if (BusiConstants.VALUE_TYPE_CODE_2 == valType) {
            Object obj = paramMap.get(relColumnSt);
            if (StringUtils.isNotNull(obj)) {
                String value = String.valueOf(obj);
                Long columnSt = Long.valueOf(value);
                Long rangeValSt = Long.valueOf(String.valueOf(coluRel.getColumnValueSt()));
                Long rangeValNd = Long.valueOf(String.valueOf(coluRel.getColumnValueNd()));
                result.put("verifValue", value);
                if (BusiConstants.REL_TYPE_CODE_1 == rel) {
                    if (rangeValSt <= columnSt && columnSt <= rangeValNd) {
                        result.put("verifFlag", true);
                    } else {
                        result.put("verifFlag", false);
                    }
                } else if (BusiConstants.REL_TYPE_CODE_2 == rel) {
                    if (rangeValSt < columnSt && columnSt <= rangeValNd) {
                        result.put("verifFlag", true);
                    } else {
                        result.put("verifFlag", false);
                    }
                } else if (BusiConstants.REL_TYPE_CODE_3 == rel) {
                    if (rangeValSt <= columnSt && columnSt < rangeValNd) {
                        result.put("verifFlag", true);
                    } else {
                        result.put("verifFlag", false);
                    }
                } else if (BusiConstants.REL_TYPE_CODE_4 == rel) {
                    if (rangeValSt < columnSt && columnSt < rangeValNd) {
                        result.put("verifFlag", true);
                    } else {
                        result.put("verifFlag", false);
                    }
                }
            } else {
                result.put("verifFlag", false);
            }
        } else if (BusiConstants.VALUE_TYPE_CODE_3 == valType) {
            // 字符串不支持
        } else if (BusiConstants.VALUE_TYPE_CODE_4 == valType) {
            // 日期不支持
        } else if (BusiConstants.VALUE_TYPE_CODE_5 == valType) {
            String value = String.valueOf(paramMap.get(relColumnSt));
            Double columnSt = Double.valueOf(value);
            Double rangeValSt = Double.valueOf(String.valueOf(coluRel.getColumnValueSt()));
            Double rangeValNd = Double.valueOf(String.valueOf(coluRel.getColumnValueNd()));
            result.put("verifValue", value);
            if (BusiConstants.REL_TYPE_CODE_1 == rel) {
                if (rangeValSt <= columnSt && columnSt <= rangeValNd) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_2 == rel) {
                if (rangeValSt < columnSt && columnSt <= rangeValNd) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_3 == rel) {
                if (rangeValSt <= columnSt && columnSt < rangeValNd) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else if (BusiConstants.REL_TYPE_CODE_4 == rel) {
                if (rangeValSt < columnSt && columnSt < rangeValNd) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            }
        }
        return result;
    }

    private Map<String, Object> judgeColRelValTypeB4(VerifColumnRel coluRel, Map<String, Object> paramMap) {
        Map<String, Object> result = new HashMap<>();
        String relType = coluRel.getRelType();
        if (BusiConstants.REL_TYPE_B43000.equalsIgnoreCase(relType)) {
            // 【实际住院天数】做浮动处理。【出院日期】-【入院日期】-2＜＝【实际住院天数】＜＝【出院日期】-【入院日期】+2
            String coluSt = coluRel.getRelColumnSt();
            String coluNd = coluRel.getRelColumnNd();
            String coluRd = coluRel.getRelColumnRd();
            // 实际住院天数
            Integer sjzyts = Integer.valueOf(String.valueOf(paramMap.get(coluSt)));
            String coluValNd = coluRel.getColumnValueNd();
            Date rysj = (Date) paramMap.get(coluNd);
            Date csrq = (Date) paramMap.get(coluRd);
            Integer diffeDays = DateUtils.differentDaysByMillisecond(rysj, csrq);
            if (sjzyts >= (diffeDays - 2) && sjzyts <= (diffeDays + 2)) {
                result.put("verifFlag", true);
            } else {
                result.put("verifFlag", false);
            }
        } else if (BusiConstants.REL_TYPE_B44000.equalsIgnoreCase(relType)) {
            //  【（年龄不足1周岁）年龄】做浮动处理。【（年龄不足1周岁）年龄】=【入院时间】-【出生日期】或者【（年龄不足1周岁）年龄】=【入院时间】-【出生日期】+1
            String coluSt = coluRel.getRelColumnSt();
            String coluNd = coluRel.getRelColumnNd();
            String coluRd = coluRel.getRelColumnRd();
            String coluValNd = coluRel.getColumnValueNd();
            // （年龄不足1周岁）年龄
            Object obj = paramMap.get(coluSt);
            if (StringUtils.isNotNull(obj)) {
                Integer bzyzsnl = Integer.valueOf(String.valueOf(obj));
                Date rysj = (Date) paramMap.get(coluNd);
                Date csrq = (Date) paramMap.get(coluRd);
                Integer diffeDays = DateUtils.differentDaysByMillisecond(rysj, csrq);
                Integer range = Integer.valueOf(coluValNd);
                if (bzyzsnl == diffeDays || (diffeDays + range) == bzyzsnl) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else {
                result.put("verifFlag", false);
            }
        } else if (BusiConstants.REL_TYPE_B45000.equalsIgnoreCase(relType)) {
            // 【年龄】做浮动处理。真实年龄-1＜＝【年龄】＜＝真实年龄+2（真实年龄＝【入院时间】-【出生日期】）
            String coluSt = coluRel.getRelColumnSt();
            String coluNd = coluRel.getRelColumnNd();
            String coluRd = coluRel.getRelColumnRd();
            String coluValSt = coluRel.getColumnValueSt();
            String coluValNd = coluRel.getColumnValueNd();
            // 年龄
            Integer nl = Integer.valueOf(String.valueOf(paramMap.get(coluSt)));
            Date rysj = (Date) paramMap.get(coluNd);
            Date csrq = (Date) paramMap.get(coluRd);
            Integer diffeYears = DateUtils.differentYearsByMillisecond(rysj, csrq);
            Integer range1 = Integer.valueOf(coluValSt);
            Integer range2 = Integer.valueOf(coluValNd);
            if ((diffeYears + range1) <= nl && nl <= (diffeYears + range2)) {
                result.put("verifFlag", true);
            } else {
                result.put("verifFlag", false);
            }
        } else if (BusiConstants.REL_TYPE_B46000.equalsIgnoreCase(relType)) {
            // TODO 待补充【金额合计-金额】不等于分项费用之和
            String verifColu = coluRel.getVerifColumnName();
            Object obj = paramMap.get(verifColu);
            if (StringUtils.isNull(obj)) {
                result.put("verifFlag", false);
                return result;
            }
            String value = String.valueOf(obj);
            if ("null".equalsIgnoreCase(value) || StringUtils.isEmpty(value)) {
                result.put("verifFlag", false);
                return result;
            }
            Double jehj = Double.valueOf(value);
            if (jehj == null || jehj < 0) {
                result.put("verifFlag", false);
                return result;
            }
            List<Double> feeList = this.getFeeList(paramMap);
            Double sumjehj = 0D;
            for (Double fee : feeList) {
                sumjehj += fee;
            }
            double diffs = jehj - sumjehj;
            if (Math.abs(diffs) >= 0.00001) {
                result.put("verifFlag", false);
            } else {
                result.put("verifFlag", true);
            }
        } else {
            // 不支持
        }
        return result;
    }

    private List<Double> getFeeList(Map<String, Object> paramMap) {
        List<Double> list = new ArrayList<>();
        Set<Map.Entry<String, String>> entries = BusiConstants.FEE_ITEM_KEY_MAP.entrySet();
        for (Map.Entry<String, String> entry : entries) {
            String key = entry.getKey();
            Object obj = paramMap.get(key);
            if (obj != null) {
                if (obj instanceof Double) {
                    Double d = (Double) obj;
                    list.add(d);
                } else {
                    String value = String.valueOf(obj);
                    Double d = Double.valueOf(value);
                    list.add(d);
                }
            }
        }
        return list;
    }

    private boolean judgeColuTypeC(VerifColumnRel coluRel, Map<String, Object> paramMap, VerifRuleDict dict, VerifBatch batch) {
        Map<String, Object> result = new HashMap<>();
        String relType = coluRel.getRelType();
        String columnValueFth = coluRel.getColumnValueFth();
        if (BusiConstants.REL_TYPE_C22000.equalsIgnoreCase(relType)) {
            // 诊断名称，诊断编码在医保版范围内
            String columnSt = coluRel.getRelColumnSt();
            String code = String.valueOf(paramMap.get(columnSt));
            String valueSt = coluRel.getColumnValueSt();
            if (StringUtils.isEmpty(code)) {
                result.put("verifFlag", false);
            } else {
                MedIaaaDxDict dxDict = new MedIaaaDxDict();
                dxDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                dxDict.setCodeType(BusiConstants.TYEP_CODE_WHITE);
                if (BusiConstants.CODE.equalsIgnoreCase(valueSt)) {
                    dxDict.setDiagCode(code);
                } else {
                    dxDict.setDiagName(code);
                }
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    dxDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaDxDict> dxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(dxDict);
                if (ListUtil.isListEmpty(dxDicts)) {
                    result.put("verifFlag", false);
                } else {
                    result.put("verifFlag", true);
                }
            }
            result.put("verifValue", code);
        } else if (BusiConstants.REL_TYPE_C22000N.equalsIgnoreCase(relType)) {
            // 诊断编码不为医保版灰码
            String columnSt = coluRel.getRelColumnSt();
            String jbdm = String.valueOf(paramMap.get(columnSt));
            String valueSt = coluRel.getColumnValueSt();
            if (StringUtils.isEmpty(jbdm)) {
                result.put("verifFlag", true);
            } else {
                MedIaaaDxDict qryDict = new MedIaaaDxDict();
                qryDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                if (BusiConstants.CODE.equalsIgnoreCase(valueSt)) {
                    qryDict.setDiagCode(jbdm);
                } else {
                    qryDict.setDiagName(jbdm);
                }
                qryDict.setCodeType(BusiConstants.TYEP_CODE_GREY);
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    qryDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaDxDict> dxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(qryDict);
                if (ListUtil.isListEmpty(dxDicts)) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            }
            result.put("verifValue", jbdm);
        } else if (BusiConstants.REL_TYPE_C23000.equalsIgnoreCase(relType)) {
            // 手术名称、手术编码在医保版范围内
            String columnSt = coluRel.getRelColumnSt();
            String code = String.valueOf(paramMap.get(columnSt));
            String valueSt = coluRel.getColumnValueSt();
            if (StringUtils.isEmpty(code)) {
                result.put("verifFlag", false);
            } else {
                MedIaaaOperDict operDict = new MedIaaaOperDict();
                operDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                operDict.setCodeType(BusiConstants.TYEP_CODE_WHITE);
                if (BusiConstants.CODE.equalsIgnoreCase(valueSt)) {
                    // 校验编码
                    operDict.setOperationCode(code);
                } else {
                    // 校验名称
                    operDict.setOperationName(code);
                }
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    operDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaOperDict> operDicts = medIaaaOperDictDao.selectMedIaaaOperDictList(operDict);
                if (ListUtil.isListEmpty(operDicts)) {
                    result.put("verifFlag", false);
                } else {
                    result.put("verifFlag", true);
                }
            }
            result.put("verifValue", code);
        } else if (BusiConstants.REL_TYPE_C23000N.equalsIgnoreCase(relType)) {
            // 手术及操作代码不为医保版灰码
            String columnSt = coluRel.getRelColumnSt();
            String ssjczbm = String.valueOf(paramMap.get(columnSt));
            String valueSt = coluRel.getColumnValueSt();
            if (StringUtils.isEmpty(ssjczbm)) {
                result.put("verifFlag", true);
            } else {
                MedIaaaOperDict operDict = new MedIaaaOperDict();
                operDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                if (BusiConstants.CODE.equalsIgnoreCase(valueSt)) {
                    operDict.setOperationCode(ssjczbm);
                } else {
                    operDict.setOperationName(ssjczbm);
                }
                operDict.setCodeType(BusiConstants.TYEP_CODE_GREY);
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    operDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaOperDict> medIaaaOpers = medIaaaOperDictDao.selectMedIaaaOperDictList(operDict);
                if (ListUtil.isListEmpty(medIaaaOpers)) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            }
            result.put("verifValue", ssjczbm);
        } else if (BusiConstants.REL_TYPE_C24000.equalsIgnoreCase(relType)) {
            // 诊断名称，诊断编码在病理范围内
            String columnSt = coluRel.getRelColumnSt();
            String code = String.valueOf(paramMap.get(columnSt));
            String valueSt = coluRel.getColumnValueSt();
            if (StringUtils.isEmpty(code)) {
                result.put("verifFlag", false);
            } else {
                MedIaaaDxDict dxDict = new MedIaaaDxDict();
                dxDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                dxDict.setCodeType(BusiConstants.CODE_TYPE_9000);
                if (BusiConstants.CODE.equalsIgnoreCase(valueSt)) {
                    dxDict.setDiagCode(code);
                } else {
                    dxDict.setDiagName(code);
                }
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    dxDict.setDataVersion(columnValueFth);
                }
                List<MedIaaaDxDict> dxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(dxDict);
                if (ListUtil.isListEmpty(dxDicts)) {
                    result.put("verifFlag", false);
                } else {
                    result.put("verifFlag", true);
                }
            }
            result.put("verifValue", code);
        } else if (BusiConstants.REL_TYPE_C30000.equalsIgnoreCase(relType)) {
            // 在主诊断表内
            String columnSt = coluRel.getRelColumnSt();
            String valueSt = coluRel.getColumnValueSt();
            String majorDiag = String.valueOf(paramMap.get(columnSt));
            if (StringUtils.isEmpty(majorDiag)) {
                result.put("verifFlag", false);
            } else {
                VerifMajorDiagDict verifMajor = new VerifMajorDiagDict();
                verifMajor.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                if (BusiConstants.CODE.equalsIgnoreCase(valueSt)) {
                    verifMajor.setMajorDiag(majorDiag);
                } else {
                    verifMajor.setMajorDiagName(majorDiag);
                }
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    verifMajor.setDataVersion(columnValueFth);
                }
                List<VerifMajorDiagDict> verMaDicts = verifMajorDiagDictDao.selectVerifMajorDiagDictList(verifMajor);
                if (!ListUtil.isListEmpty(verMaDicts)) {
                    result.put("verifFlag", false);
                } else {
                    result.put("verifFlag", true);
                }
            }
            result.put("verifValue", majorDiag);
        } else if (BusiConstants.REL_TYPE_C30000N.equalsIgnoreCase(relType)) {
            // 不在主诊断表内
            String columnSt = coluRel.getRelColumnSt();
            String valueSt = coluRel.getColumnValueSt();
            String majorDiag = String.valueOf(paramMap.get(columnSt));
            if (StringUtils.isEmpty(majorDiag)) {
                result.put("verifFlag", true);
            } else {
                VerifMajorDiagDict verifMajor = new VerifMajorDiagDict();
                verifMajor.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                if (BusiConstants.CODE.equalsIgnoreCase(valueSt)) {
                    verifMajor.setMajorDiag(majorDiag);
                } else {
                    verifMajor.setMajorDiagName(majorDiag);
                }
                if (StringUtils.isNotEmpty(columnValueFth)) {
                    verifMajor.setDataVersion(columnValueFth);
                }
                List<VerifMajorDiagDict> verMaDicts = verifMajorDiagDictDao.selectVerifMajorDiagDictList(verifMajor);
                if (!ListUtil.isListEmpty(verMaDicts)) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            }
            result.put("verifValue", majorDiag);
        } else if (BusiConstants.REL_TYPE_C60000.equalsIgnoreCase(relType)) {
            // 诊断名称 和 诊断疾病编码相对应
            String columnSt = coluRel.getRelColumnSt();
            String columnNd = coluRel.getRelColumnNd();
            String zyzd = String.valueOf(paramMap.get(columnSt));
            String jbdm = String.valueOf(paramMap.get(columnNd));
            MedIaaaDxDict dxDict = new MedIaaaDxDict();
            dxDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            dxDict.setDiagCode(jbdm);
            dxDict.setDiagName(zyzd);
            if (StringUtils.isNotEmpty(columnValueFth)) {
                dxDict.setDataVersion(columnValueFth);
            }
            List<MedIaaaDxDict> dxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(dxDict);
            if (ListUtil.isListEmpty(dxDicts)) {
                result.put("verifFlag", false);
            } else {
                result.put("verifFlag", true);
            }
        } else if (BusiConstants.REL_TYPE_C61000.equalsIgnoreCase(relType)) {
            // 手术名称 和 手术编码相对应
            String columnSt = coluRel.getRelColumnSt();
            String columnNd = coluRel.getRelColumnNd();
            String ssjczmc = String.valueOf(paramMap.get(columnSt));
            String ssjczbm = String.valueOf(paramMap.get(columnNd));
            MedIaaaOperDict operDict = new MedIaaaOperDict();
            operDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            operDict.setOperationName(ssjczmc);
            operDict.setOperationCode(ssjczbm);
            if (StringUtils.isNotEmpty(columnValueFth)) {
                operDict.setDataVersion(columnValueFth);
            }
            List<MedIaaaOperDict> medIaaaOpers = medIaaaOperDictDao.selectMedIaaaOperDictList(operDict);
            if (ListUtil.isListEmpty(medIaaaOpers)) {
                result.put("verifFlag", false);
            } else {
                result.put("verifFlag", true);
            }
        } else if (BusiConstants.REL_TYPE_C70000.equalsIgnoreCase(relType)) {
            // 【性别】与【患者证件号码】最后一位或倒数第二位非脱敏时校验，15位最后一位奇数应为男，偶数为女；18位倒数第二位奇数为男，偶数为女
            String coluSt = coluRel.getRelColumnSt();
            String coluNd = coluRel.getRelColumnNd();
            String hzzjhm = String.valueOf(paramMap.get(coluNd));
            String xb = String.valueOf(paramMap.get(coluSt));
            if (!hzzjhm.contains("*")) {
                Map<String, String> xbNumMap = new HashMap<>();
                xbNumMap.put("1", "1-3-5-7-9");
                xbNumMap.put("2", "0-2-4-6-8");
                String xbfix = "";
                if (hzzjhm.length() == 15) {
                    xbfix = String.valueOf(hzzjhm.charAt(hzzjhm.length() - 1));
                } else if (hzzjhm.length() == 18) {
                    xbfix = String.valueOf(hzzjhm.charAt(hzzjhm.length() - 2));
                }
                if (xbNumMap.keySet().contains(xb)) {
                    List<String> odd = Arrays.asList(xbNumMap.get(xb).split("-"));
                    if (odd.contains(xbfix)) {
                        result.put("verifFlag", true);
                    } else {
                        result.put("verifFlag", false);
                    }
                } else {
                    result.put("verifFlag", true);
                }
            } else {
                result.put("verifFlag", true);
            }
            result.put("verifValue", hzzjhm);
        } else if (BusiConstants.REL_TYPE_C71000.equalsIgnoreCase(relType)) {
            // 【出生日期】与【患者证件号码】记录不一致
            String coluSt = coluRel.getRelColumnSt();
            String coluNd = coluRel.getRelColumnNd();
            Date csrq = (Date) paramMap.get(coluSt);
            String hzzjhm = String.valueOf(paramMap.get(coluNd));
            String hmcsrq = "";
            if (!hzzjhm.contains("*")) {
                if (hzzjhm.length() == 15) {
                    hmcsrq = hzzjhm.substring(6, 12);
                    hmcsrq = "19" + hzzjhm;
                } else if (hzzjhm.length() == 18) {
                    hmcsrq = hzzjhm.substring(6, 14);
                }
                String csrqs = DateUtils.parseDateToStr(DateUtils.YYYYMMDD, csrq);
                if (csrqs.equalsIgnoreCase(hmcsrq)) {
                    result.put("verifFlag", true);
                } else {
                    result.put("verifFlag", false);
                }
            } else {
                result.put("verifFlag", true);
            }
            result.put("verifValue", hzzjhm);
        } else if (BusiConstants.REL_TYPE_C77000.equalsIgnoreCase(relType)) {
            String coluSt = coluRel.getRelColumnSt();
            String value = String.valueOf(paramMap.get(coluSt));
            result.put("verifFlag", true);
            if (StringUtils.isNotEmpty(value)) {
                String regEx = coluRel.getColumnValueSt();
                Pattern p = Pattern.compile(regEx);
                Matcher matcher = p.matcher(value);
                if (matcher.find()) {
                    result.put("verifFlag", false);
                } else {
                    result.put("verifFlag", true);
                }
            }
            result.put("verifValue", value);
        } else if (BusiConstants.REL_TYPE_C90000.equalsIgnoreCase(relType)) {
            // 是校验对应值的长度
            String coluSt = coluRel.getRelColumnSt();
            String value = String.valueOf(paramMap.get(coluSt));
            String tarLengths = coluRel.getColumnValueSt();
            String[] split = tarLengths.split("-");
            List<Integer> values = new ArrayList<>();
            for (int i = 0; i < split.length; i++) {
                values.add(Integer.valueOf(split[i]));
            }
            if (values.contains(value.length())) {
                result.put("verifFlag", true);
            } else {
                result.put("verifFlag", false);
            }
            result.put("verifValue", value);
        } else if (BusiConstants.REL_TYPE_C91000.equalsIgnoreCase(relType)) {
            // 【出院主要诊断疾病编码】不能为病理编码（病理编码符合：第一位为字母M，倒数第二位为/，最后一位为数字0、1、3、6）
            String coluSt = coluRel.getRelColumnSt();
            String value = String.valueOf(paramMap.get(coluSt));
            String tarPrefix = coluRel.getColumnValueSt();
            String tarNdfix = coluRel.getColumnValueNd();
            String tarLastfixs = coluRel.getColumnValueRd();
            String prefix = String.valueOf(value.charAt(0));
            String ndfix = String.valueOf(value.charAt(value.length() - 2));
            String lastfix = String.valueOf(value.charAt(value.length() - 1));
            List<String> tarLastfix = Arrays.asList(tarLastfixs.split("-"));
            if (tarPrefix.equals(prefix) && tarNdfix.equalsIgnoreCase(ndfix) && tarLastfix.contains(lastfix)) {
                result.put("verifFlag", false);
            } else {
                result.put("verifFlag", true);
            }
            result.put("verifValue", value);
        } else if (BusiConstants.REL_TYPE_C91100.equalsIgnoreCase(relType)) {
            // 编码的第一位不能为V、W、X、Y
            String coluValSt = coluRel.getColumnValueSt();
            String coluSt = coluRel.getRelColumnSt();
            String value = String.valueOf(paramMap.get(coluSt));
            String[] split = coluValSt.split("-");
            List<String> values = Arrays.asList(split);
            String prefix = String.valueOf(value.charAt(0));
            if (values.contains(prefix)) {
                result.put("verifFlag", false);
            } else {
                result.put("verifFlag", true);
            }
            result.put("verifValue", value);
        } else if (BusiConstants.REL_TYPE_C92000.equalsIgnoreCase(relType)) {
            // 对诊断编码的计数
            Set<String> keySets = BusiConstants.DIAG_ITEM_KEY_MAP.keySet();
            List<String> operCodes = new ArrayList<>();
            for (String key : keySets) {
                String value = BusiConstants.DIAG_ITEM_KEY_MAP.get(key);
                if (BusiConstants.CODE.equalsIgnoreCase(value)) {
                    operCodes.add(key);
                }
            }
            int diagCount = 0;
            for (String operCode : operCodes) {
                Object o = paramMap.get(operCode);
                if (!StringUtils.isNull(o)) {
                    diagCount++;
                }
            }
            String verifColu = coluRel.getVerifColumnName();
            Integer zddmjs = Integer.valueOf(String.valueOf(paramMap.get(verifColu)));
            if (diagCount == zddmjs) {
                result.put("verifFlag", true);
            } else {
                result.put("verifFlag", false);
            }
            result.put("verifValue", String.valueOf(diagCount));
        } else if (BusiConstants.REL_TYPE_C92100.equalsIgnoreCase(relType)) {
            // 出院主要诊断疾病编码 和 出院其他诊断疾病编码{n} 均无重复
            Set<String> keySets = BusiConstants.CY_DIAG_ITEM_KEY_MAP.keySet();
            List<String> cyDiagCode = new ArrayList<>();
            for (String key : keySets) {
                Object obj = paramMap.get(key);
                if (obj != null) {
                    String diagCode = String.valueOf(obj);
                    if (StringUtils.isNotEmpty(diagCode)) {
                        cyDiagCode.add(diagCode);
                    }
                }
            }
            Set<String> diagCodeSets = new HashSet<>();
            cyDiagCode.forEach(e -> {
                diagCodeSets.add(e);
            });
            if (cyDiagCode.size() == diagCodeSets.size()) {
                result.put("verifFlag", true);
            } else {
                result.put("verifFlag", false);
            }
            result.put("verifValue", String.valueOf(diagCodeSets.size()));
        } else if (BusiConstants.REL_TYPE_C93000.equalsIgnoreCase(relType)) {
            // 对手术操作编码的计数
            Set<String> keySets = BusiConstants.OPER_ITEM_KEY_MAP.keySet();
            List<String> operCodes = new ArrayList<>();
            for (String key : keySets) {
                String value = BusiConstants.OPER_ITEM_KEY_MAP.get(key);
                if (BusiConstants.CODE.equalsIgnoreCase(value)) {
                    operCodes.add(key);
                }
            }
            int operCount = 0;
            for (String operCode : operCodes) {
                Object o = paramMap.get(operCode);
                if (!StringUtils.isNull(o)) {
                    operCount++;
                }
            }
            String verifColu = coluRel.getVerifColumnName();
            Integer ssjczdmjs = Integer.valueOf(String.valueOf(paramMap.get(verifColu)));
            if (operCount == ssjczdmjs) {
                result.put("verifFlag", true);
            } else {
                result.put("verifFlag", false);
            }
            result.put("verifValue", verifColu);
        } else if (BusiConstants.REL_TYPE_C95000.equalsIgnoreCase(relType)) {
            //【中毒外部原因编码】在医保范围内，且【中毒外部原因编码】开头是V、W、X、Y
            boolean flag = true;
            String columnSt = coluRel.getRelColumnSt();
            String code = String.valueOf(paramMap.get(columnSt));
            String valueSt = coluRel.getColumnValueSt();
            if (StringUtils.isEmpty(code)) {
                result.put("verifFlag", false);
            } else {
                String columnValueNd = coluRel.getColumnValueNd();
                if (StringUtils.isNotEmpty(columnValueNd)) {
                    List<String> tarLists = new ArrayList<>();
                    String[] split = columnValueNd.split("-");
                    for (int i = 0; i < split.length; i++) {
                        String s = split[i];
                        if (StringUtils.isNotEmpty(s)) {
                            tarLists.add(s.trim());
                        }
                    }
                    char c = code.charAt(0);
                    String tarStr = c + "";
                    if (!tarLists.contains(tarStr)) {
                        result.put("verifFlag", false);
                        flag = false;
                    }
                }
                if (flag) {
                    MedIaaaDxDict dxDict = new MedIaaaDxDict();
                    dxDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
                    dxDict.setCodeType(BusiConstants.TYEP_CODE_WHITE);
                    if (BusiConstants.CODE.equalsIgnoreCase(valueSt)) {
                        dxDict.setDiagCode(code);
                    } else {
                        dxDict.setDiagName(code);
                    }
                    if (StringUtils.isNotEmpty(columnValueFth)) {
                        dxDict.setDataVersion(columnValueFth);
                    }
                    List<MedIaaaDxDict> dxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(dxDict);
                    if (ListUtil.isListEmpty(dxDicts)) {
                        result.put("verifFlag", false);
                    } else {
                        result.put("verifFlag", true);
                    }
                }

            }
            result.put("verifValue", code);
        }
        Boolean verifFlag = (Boolean) result.get("verifFlag");
        String verifValue = (String) result.get("verifValue");
        // 记录校验结果
        this.saveColumRelDatail(verifFlag, verifValue, dict, batch);
        return false;
    }

    private void saveColumRelDatail(Boolean verifFlag, String verifValue, VerifRuleDict dict, VerifBatch batch) {
        if (!verifFlag) {
            VerifBatchDetail detail = new VerifBatchDetail();
            this.copyToVerifBatchDetailCommon(dict, detail, batch);
            detail.setVerifValue(verifValue);
            saveVerifBatchDetailAlong(detail);
        }
    }

    /**
     * 设置 同类项目编码
     *
     * @param detail
     */
    private void saveSetDatailSameItem(VerifBatchDetail detail) {
        String verifRuleName = detail.getVerifRuleName();
    }

    @Override
    public Map<String, Object> saveTranPojoToVerifMap(Long homePageId) {
        Map<String, Object> verifMap = new HashMap<>();
        MedicalHomePage homePage = medicalHomePageDao.selectMedicalHomePageByMedicalHomePageId(homePageId);
        String admissionNo = homePage.getAdmissionNo();
        verifMap.put("objId", homePage.getMedicalHomePageId());
        verifMap.put("objOtherId", homePage.getMedicalRecordId());
        verifMap.put("objNbr", homePage.getMedicalHomePageId());
        verifMap.put("objOtherNbr", homePage.getMedicalRecordId());

        verifMap.put("QDLSH", admissionNo);
        verifMap.put("USERNAME", homePage.getHospitalName());
        verifMap.put("DDYLJGDM", homePage.getHospitalId());
        verifMap.put("BAH", homePage.getMedicalRecordId());
        verifMap.put("SBSJ", homePage.getIsUploadDate());
        verifMap.put("CBD", homePage.getAreaId());
        verifMap.put("ZYYLLX", homePage.getIptMedType());
        verifMap.put("RYTJ", homePage.getClaimTypeId());
        verifMap.put("ZLLX", homePage.getTrtType());
        verifMap.put("RYSJ", homePage.getAdmissionDate());
        verifMap.put("RYKB", homePage.getImdeptCode());
        verifMap.put("RYKBMC", homePage.getImdeptName());
        verifMap.put("ZKKB", homePage.getTransferdeptCode());
        verifMap.put("ZKKBMC", homePage.getTransferdeptName());
        verifMap.put("CYSJ", homePage.getDischargeDate());
        verifMap.put("CYKB", homePage.getDeptCode());
        verifMap.put("CYKBMC", homePage.getDeptName());
        verifMap.put("SJZYTS", homePage.getHospitalTime());
        verifMap.put("JBDM", homePage.getDischargeDiseaseId());
        verifMap.put("ZYZD", homePage.getDischargeDiseaseName());
        verifMap.put("RYBQ", homePage.getAdmissionDiseaseName());
        verifMap.put("ZDDMJS", homePage.getDiagCodeCnt());
        verifMap.put("ZZYSDM", homePage.getDoctorCode());
        verifMap.put("ZZYSXM", homePage.getDoctorName());
        verifMap.put("ZRHSXM", homePage.getRespNursName());
        verifMap.put("ZRHSDM", homePage.getRespNursCode());
        verifMap.put("YWLSH", homePage.getTradeNo());
        verifMap.put("PJDM", homePage.getBillCode());
        verifMap.put("PJHM", homePage.getBillNo());
        verifMap.put("JSQJJZ", homePage.getSetlEndDate());
        verifMap.put("JSQJKS", homePage.getSetlBegndAte());
        verifMap.put("YLJGTBBM", homePage.getHospitalId());
        verifMap.put("YLJGTBR", "");
        verifMap.put("YBJG", homePage.getHsorgName());
        verifMap.put("YBJGJBR", homePage.getHsorgOpterCode());
        verifMap.put("LYFS", homePage.getLeaveHospitalType());

        MedrecordDoctorInfo qryDoctor = new MedrecordDoctorInfo();
        qryDoctor.setAdmissionNo(homePage.getAdmissionNo());
        qryDoctor.setMedicalHomePageId(homePage.getMedicalHomePageId());
        List<MedrecordDoctorInfo> medrecordDoctorInfos = medrecordDoctorInfoDao.selectMedrecordDoctorInfoList(qryDoctor);
        for (MedrecordDoctorInfo doctorInfo : medrecordDoctorInfos) {
            String doctorType = doctorInfo.getDoctorType();
            if (BusiConstants.DOCTOR_TYPE_KZR.equalsIgnoreCase(doctorType)) {

            } else if (BusiConstants.DOCTOR_TYPE_ZZYS.equalsIgnoreCase(doctorType)) {
                String doctorCode = homePage.getDoctorCode();
                if (StringUtils.isEmpty(doctorCode) || "null".equalsIgnoreCase(doctorCode)) {
                    verifMap.put("ZZYSDM", doctorCode);
                }
                String doctorName = homePage.getDoctorName();
                if (StringUtils.isEmpty(doctorName) || "null".equalsIgnoreCase(doctorName)) {
                    verifMap.put("ZZYSXM", doctorName);
                }
            } else if (BusiConstants.DOCTOR_TYPE_ZYHS.equalsIgnoreCase(doctorType)) {
                String respNursName = homePage.getRespNursName();
                if (StringUtils.isEmpty(respNursName) || "null".equalsIgnoreCase(respNursName)) {
                    verifMap.put("ZRHSXM", respNursName);
                }
                String respNursCode = homePage.getRespNursCode();
                if (StringUtils.isEmpty(respNursCode) || "null".equalsIgnoreCase(respNursCode)) {
                    verifMap.put("ZRHSDM", respNursCode);
                }
            }
        }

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
        AddressInfo qeyAddr = new AddressInfo();
        qeyAddr.setPatientId(patientInfo.getPatientId());
        qeyAddr.setPatientInfoId(patientInfo.getPatientInfoId());
        List<AddressInfo> addressInfos = addressInfoDao.selectAddressInfoList(qeyAddr);
        for (AddressInfo addr : addressInfos) {
            String addressType = addr.getAddressType();
            if (BusiConstants.ADDRESS_TYPE_1000.equals(addressType)) {
                verifMap.put("JZDZ_SHENG", addr.getProvinceName());
                verifMap.put("JZDZ_SHI", addr.getCityName());
                verifMap.put("JZDZ_XIAN", addr.getResidenceName());
                verifMap.put("JZDZ_XXDZ", addr.getAddress());
            } else if (BusiConstants.ADDRESS_TYPE_5000.equals(addressType)) {
                verifMap.put("LXDZ_SHENG", addr.getProvinceName());
                verifMap.put("LXDZ_SHI", addr.getCityName());
                verifMap.put("LXDZ_XIAN", addr.getResidenceName());
                verifMap.put("LXDZ_XXDZ", addr.getAddress());
            } else if (BusiConstants.ADDRESS_TYPE_4000.equals(addressType)) {
                verifMap.put("GZDWJDZ", addr.getFullAddress());
                String workUnitAddr = patientInfo.getWorkUnitAddr();
                if (StringUtils.isEmpty(workUnitAddr) || "null".equalsIgnoreCase(workUnitAddr)) {
                    // 工作单位及地址
                    verifMap.put("GZDWDZ", addr.getAddress());
                }
                String workUnitName = patientInfo.getWorkUnitName();
                if (StringUtils.isEmpty(workUnitName) || "null".equalsIgnoreCase(workUnitName)) {
                    // 使用备份字段
                    verifMap.put("GZDWMC", addr.getBackCode());
                }
                String workUnitPhone = patientInfo.getWorkUnitPhone();
                if (StringUtils.isEmpty(workUnitPhone) || "null".equalsIgnoreCase(workUnitPhone)) {
                    // 使用备份字段
                    verifMap.put("DWDH", addr.getBackCodeSt());
                }
                String workUnitPostCode = patientInfo.getWorkUnitPostCode();
                if (StringUtils.isEmpty(workUnitPhone) || "null".equalsIgnoreCase(workUnitPhone)) {
                    verifMap.put("YB", addr.getPostCode());
                }
            } else {

            }
        }

        HomepageDiagnosisExtend qryDiagExt = new HomepageDiagnosisExtend();
        qryDiagExt.setAdmissionNo(admissionNo);
        List<HomepageDiagnosisExtend> diagExts = homepageDiagnosisExtendDao.selectHomepageDiagnosisExtendList(qryDiagExt);

        // 门（急）诊诊断-西医诊断
        HomepageDiagnosisExtend mzzdXy = this.getMzzdFromDiagExts(diagExts, BusiConstants.DIAGNOSIS_TYPE_A10000);
        if (StringUtils.isNotNull(mzzdXy)) {
            verifMap.put("MZZD_XY", mzzdXy.getDiagnosisName());
            verifMap.put("JBBM_XY", mzzdXy.getDiagnosisCode());
        }

        // 门（急）诊诊断-中医诊断
        HomepageDiagnosisExtend mzzdZy = this.getMzzdFromDiagExts(diagExts, BusiConstants.DIAGNOSIS_TYPE_A11000);
        if (StringUtils.isNotNull(mzzdZy)) {
            verifMap.put("MZZD_ZY", mzzdZy.getDiagnosisName());
            verifMap.put("JBBM_ZY", mzzdZy.getDiagnosisCode());
        }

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

        // 获取出院中医
//        HomepageDiagnosisExtend discZyDiagExt = this.getDiscZyDiagExt(diagExts);
//        if (StringUtils.isNotNull(discZyDiagExt)) {
//            verifMap.put("CYZYZD_ZB", discZyDiagExt.getDiagnosisName());
//            verifMap.put("CYJBDM_ZB", discZyDiagExt.getDiagnosisCode());
//            verifMap.put("RYBQ_ZYZB", discZyDiagExt.getAdmCondType());
//        }
        // 获取出院中医1
//        List<HomepageDiagnosisExtend> discZyDiagExts = this.getOthDiscZyDiagExt(diagExts);
//        if (!ListUtil.isListEmpty(discZyDiagExts)) {
//            int i = 1;
//            for (HomepageDiagnosisExtend discZyDiagExt1 : discZyDiagExts) {
//                String CYJBDM = "CYJBDM" + i + "_ZZ";
//                verifMap.put(CYJBDM, discZyDiagExt1.getDiagnosisName());
//                String CYZYZD = "CYZYZD" + i + "_ZZ";
//                verifMap.put(CYZYZD, discZyDiagExt1.getDiagnosisCode());
//                String RYBQ = "RYBQ" + i + "_ZYZZ";
//                verifMap.put(RYBQ, discZyDiagExt1.getAdmCondType());
//                i++;
//            }
//        }
        ListFee qryFee = new ListFee();
        qryFee.setAdmissionNo(admissionNo);
        List<ListFee> listFees = listFeeDao.selectListFeeList(qryFee);
        ListFeeExt qryFeeExt = new ListFeeExt();
        qryFeeExt.setAdmissionNo(admissionNo);
        List<ListFeeExt> listFeeExts = listFeeExtDao.selectListFeeExtList(qryFeeExt);
        // 费用
        this.setListFeeToVerifMap(listFees, listFeeExts, verifMap);

        ListOperation qryListOper = new ListOperation();
        qryListOper.setAdmissionNo(admissionNo);
        List<ListOperation> listOperations = listOperationDao.selectListOperationList(qryListOper);

        ListOperationDetail qryListOperDet = new ListOperationDetail();
        qryListOperDet.setAdmissionNo(admissionNo);
        List<ListOperationDetail> listOperDets = listOperationDetailDao.selectListOperationDetailList(qryListOperDet);
        // 获取主要手术
        ListOperation mainOper = this.getMainOper(listOperations, listOperDets);
        if (StringUtils.isNotNull(mainOper)) {
            verifMap.put("SSJCZRQ", mainOper.getOperationDate());
            verifMap.put("SSJCZKSSJ", mainOper.getOperationDate());
            verifMap.put("SSJCZJSSJ", mainOper.getOperationFinishDate());
            verifMap.put("MZKSSJ", mainOper.getAnaesthesiaStartDate());
            verifMap.put("MZJSSJ", mainOper.getAnaesthesiaEndDate());
            verifMap.put("MZFS", mainOper.getAnaesthesiaType());
            verifMap.put("SZ", mainOper.getOperationDoctorName());
            verifMap.put("SZYSDM", mainOper.getOperationDoctorCode());
            verifMap.put("MZYS", mainOper.getAnesthesiologistName());
            verifMap.put("MZYSDM", mainOper.getAnesthesiologistCode());
        }

        Map<Long, ListOperationDetail> listOperDetMap = this.getMapOperDetailByOperId(listOperDets);
        // 获取主要手术详细
        ListOperationDetail mainOperDet = listOperDetMap.get(mainOper.getListOperationId());
        if (StringUtils.isNotNull(mainOperDet)) {
            verifMap.put("SSJCZMC", mainOperDet.getOperationName());
            verifMap.put("SSJCZBM", mainOperDet.getOperationCode());
        }

        // 获取其他手术列表
        List<ListOperation> listOperOth = this.getOtherOper(listOperations, listOperDets);
        if (!ListUtil.isListEmpty(listOperOth)) {
            for (int i = 0; i < listOperOth.size(); i++) {
                ListOperation operation = listOperOth.get(i);
                int k = i + 1;
                String SSJCZRQ = "SSJCZRQ" + k;
                verifMap.put(SSJCZRQ, operation.getOperationDate());
                String SSJCZKSSJ = "SSJCZKSSJ" + k;
                verifMap.put(SSJCZKSSJ, operation.getOperationDate());
                String SSJCZJSSJ = "SSJCZJSSJ" + k;
                verifMap.put(SSJCZJSSJ, operation.getOperationFinishDate());
                String MZKSSJ = "MZKSSJ" + k;
                verifMap.put(MZKSSJ, "");
                String MZJSSJ = "MZJSSJ" + k;
                verifMap.put(MZJSSJ, "");
                String MZFS = "MZFS" + k;
                verifMap.put(MZFS, operation.getAnaesthesiaType());
                String SZ = "SZ" + k;
                verifMap.put(SZ, operation.getOperationDoctorName());
                String SZYSDM = "SZYSDM" + k;
                verifMap.put(SZYSDM, operation.getOperationDoctorCode());
                String MZYS = "MZYS" + k;
                verifMap.put(MZYS, operation.getAnesthesiologistName());
                String MZYSDM = "MZYSDM" + k;
                verifMap.put(MZYSDM, operation.getAnesthesiologistCode());
                String SSJCZMC = "SSJCZMC" + k;
                ListOperationDetail detail = listOperDetMap.get(operation.getListOperationId());
                verifMap.put(SSJCZMC, detail.getOperationName());
                String SSJCZBM = "SSJCZBM" + k;
                verifMap.put(SSJCZBM, detail.getOperationCode());
            }
        }

        MdedrecordsBabyInfo qryBabyInfo = new MdedrecordsBabyInfo();
        qryBabyInfo.setMedicalHomePageId(homePageId);
        qryBabyInfo.setAdmissionNo(admissionNo);
        List<MdedrecordsBabyInfo> babyInfos = babyInfoDao.selectMdedrecordsBabyInfoList(qryBabyInfo);
        if (!ListUtil.isListEmpty(babyInfos)) {
            MdedrecordsBabyInfo babyInfo = babyInfos.get(0);
            verifMap.put("SSERYLX", babyInfo.getNwbAdmType());
            verifMap.put("XSECSTZ", babyInfo.getNwbBirWt());
            verifMap.put("XSERYTZ", babyInfo.getNwbAdmWt());
        }

        MdedrecordsBrainInjury qryBrainIn = new MdedrecordsBrainInjury();
        qryBrainIn.setAdmissionNo(admissionNo);
        qryBrainIn.setMedicalHomePageId(homePageId);
        List<MdedrecordsBrainInjury> brainInjs = brainInjuryDao.selectMdedrecordsBrainInjuryList(qryBrainIn);
        if (!ListUtil.isListEmpty(brainInjs)) {
            MdedrecordsBrainInjury brainInjury = brainInjs.get(0);
            verifMap.put("RYH_F", brainInjury.getBrainInjuryDMin());
            verifMap.put("RYH_XS", brainInjury.getBrainInjuryDHour());
            verifMap.put("RYH_T", brainInjury.getBrainInjuryDDay());
            verifMap.put("RYQ_F", brainInjury.getBrainInjuryBMin());
            verifMap.put("RYQ_XS", brainInjury.getBrainInjuryBHour());
            verifMap.put("RYQ_T", brainInjury.getBrainInjuryBDay());
        }

        MdedrecordsNursingDay qryNurs = new MdedrecordsNursingDay();
        qryNurs.setAdmissionNo(admissionNo);
        qryNurs.setMedicalHomePageId(homePageId);
        List<MdedrecordsNursingDay> nursingDays = nursingDayDao.selectMdedrecordsNursingDayList(qryNurs);
        if (!ListUtil.isListEmpty(nursingDays)) {
            MdedrecordsNursingDay nursingDay = nursingDays.get(0);
            verifMap.put("TJHLTS", nursingDay.getGradeSDay());
            verifMap.put("YJHLTS", nursingDay.getGradeADay());
            verifMap.put("EJHLTS", nursingDay.getGradeBDay());
            verifMap.put("SJHLTS", nursingDay.getGradeCDay());
        }

        MdedrecordsDischarge qryDisc = new MdedrecordsDischarge();
        qryDisc.setAdmissionNo(admissionNo);
        qryDisc.setMedicalHomePageId(homePageId);
        List<MdedrecordsDischarge> discharges = dischargeDao.selectMdedrecordsDischargeList(qryDisc);
        if (!ListUtil.isListEmpty(discharges)) {
            MdedrecordsDischarge discharge = discharges.get(0);
            verifMap.put("YZZY_JGMC", discharge.getAcpOptinsName());
            verifMap.put("YZZY_JGDM", discharge.getAcpOptinsCode());
            verifMap.put("SFZZYJH", discharge.getDscgDaysRinpFlag());
            verifMap.put("MD", discharge.getRinpPup());
            String leaveHospitalType = homePage.getLeaveHospitalType();
            if (StringUtils.isEmpty(leaveHospitalType) || "null".equalsIgnoreCase(leaveHospitalType)) {
                verifMap.put("LYFS", discharge.getDscgWay());
            }
        }

        MdedrecordsVent qryVent = new MdedrecordsVent();
        qryVent.setAdmissionNo(admissionNo);
        qryVent.setMedicalHomePageId(homePageId);
        List<MdedrecordsVent> vents = ventDao.selectMdedrecordsVentList(qryVent);
        if (!ListUtil.isListEmpty(vents)) {
            MdedrecordsVent vent = vents.get(0);
            verifMap.put("HXJSY_TS", vent.getVentUsedDays());
            verifMap.put("HXJSY_XS", vent.getVentUsedHCnt());
            verifMap.put("HXJSY_FZ", vent.getVentUsedMCnt());
        }

        MdedrecordsIcu qryIcu = new MdedrecordsIcu();
        qryIcu.setAdmissionNo(admissionNo);
        qryIcu.setMedicalHomePageId(homePageId);
        List<MdedrecordsIcu> mdIcus = icuDao.selectMdedrecordsIcuList(qryIcu);
        if (!ListUtil.isListEmpty(mdIcus)) {
            int i = 1;
            for (MdedrecordsIcu icu : mdIcus) {
                String ICU_BFLX = "ICU_BFLX" + i;
                verifMap.put(ICU_BFLX, icu.getIcuType());
                String ICU_HJXS = "ICU_HJXS" + i;
                verifMap.put(ICU_HJXS, icu.getIcuHjHour());
                String ICU_HJFZ = "ICU_HJFZ" + i;
                verifMap.put(ICU_HJFZ, icu.getIcuHjMinu());
                String ICU_JRSJ = "ICU_JRSJ" + i;
                verifMap.put(ICU_JRSJ, icu.getIcuJrsj());
                String ICU_ZCSJ = "ICU_ZCSJ" + i;
                verifMap.put(ICU_ZCSJ, icu.getIcuZcsj());
            }
        }
        MdedrecordsBoold qryBoold = new MdedrecordsBoold();
        qryBoold.setAdmissionNo(admissionNo);
        qryBoold.setMedicalHomePageId(homePageId);
        List<MdedrecordsBoold> boolds = booldDao.selectMdedrecordsBooldList(qryBoold);
        if (!ListUtil.isListEmpty(boolds)) {
            int i = 0;
            for (MdedrecordsBoold boold : boolds) {
                if (i == 0) {
                    verifMap.put("SXPZ", boold.getTransfuseType());
                    verifMap.put("SXL", boold.getTransfuseNumbers());
                    verifMap.put("SXLDW", boold.getTransfuseUnit());
                } else {
                    String SXPZ = "SXPZ" + i;
                    String SXL = "SXL" + i;
                    String SXLDW = "SXLDW" + i;
                    verifMap.put(SXPZ, boold.getTransfuseType());
                    verifMap.put(SXL, boold.getTransfuseNumbers());
                    verifMap.put(SXLDW, boold.getTransfuseUnit());
                }
            }
        }
        return verifMap;
    }

    @Override
    public Map<String, Object> saveTranPojoToVerifMapHomepageUse(Long homePageId) {
        Map<String, Object> verifMap = new HashMap<>();
        MedicalHomePage homePage = medicalHomePageDao.selectMedicalHomePageByMedicalHomePageId(homePageId);
        String admissionNo = homePage.getAdmissionNo();
        verifMap.put("objId", homePage.getMedicalHomePageId());
        verifMap.put("objOtherId", homePage.getMedicalRecordId());
        verifMap.put("objNbr", homePage.getMedicalHomePageId());
        verifMap.put("objOtherNbr", homePage.getMedicalRecordId());
        verifMap.put("USERNAME", homePage.getHospitalName());
        verifMap.put("DDYLJGDM", homePage.getHospitalId());
        verifMap.put("BAH", homePage.getMedicalRecordId());
        verifMap.put("RYSJ", homePage.getAdmissionDate());
        verifMap.put("RYKB", homePage.getImdeptCode());
        verifMap.put("ZKKB", homePage.getTransferdeptCode());
        verifMap.put("CYSJ", homePage.getDischargeDate());
        verifMap.put("CYKB", homePage.getDeptCode());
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
        //  verifMap.put("PJDM", homePage.getBillCode());
        //  verifMap.put("PJHM", homePage.getBillNo());
//        verifMap.put("JSQJJZ", homePage.getSetlEndDate());
//        verifMap.put("JSQJKS", homePage.getSetlBegndAte());
//        verifMap.put("YLJGTBBM", homePage.getHospitalId());
//        verifMap.put("YLJGTBR", "");
//        verifMap.put("YBJG", homePage.getHsorgName());
//        verifMap.put("YBJGJBR", homePage.getHsorgOpterCode());
        verifMap.put("LYFS", homePage.getLeaveHospitalType());

        MedrecordDoctorInfo qryDoctor = new MedrecordDoctorInfo();
        qryDoctor.setAdmissionNo(homePage.getAdmissionNo());
        qryDoctor.setMedicalHomePageId(homePage.getMedicalHomePageId());
        List<MedrecordDoctorInfo> medrecordDoctorInfos = medrecordDoctorInfoDao.selectMedrecordDoctorInfoList(qryDoctor);
        for (MedrecordDoctorInfo doctorInfo : medrecordDoctorInfos) {
            String doctorType = doctorInfo.getDoctorType();
            if (BusiConstants.DOCTOR_TYPE_KZR.equalsIgnoreCase(doctorType)) {
                verifMap.put("KZR", doctorInfo.getDoctorName());
            } else if (BusiConstants.DOCTOR_TYPE_ZRYS.equalsIgnoreCase(doctorType)) {
                String doctorName = doctorInfo.getDoctorName();
                if (StringUtils.isNotEmpty(doctorName)) {
                    verifMap.put("ZRYS", doctorName);
                }
            } else if (BusiConstants.DOCTOR_TYPE_ZZYS.equalsIgnoreCase(doctorType)) {
                String doctorName = doctorInfo.getDoctorName();
                if (StringUtils.isNotEmpty(doctorName)) {
                    verifMap.put("ZZYS", doctorName);
                }
            } else if (BusiConstants.DOCTOR_TYPE_ZYYS.equalsIgnoreCase(doctorType)) {
                String doctorName = doctorInfo.getDoctorName();
                if (StringUtils.isNotEmpty(doctorName)) {
                    verifMap.put("ZYYS", doctorName);
                }

            } else if (BusiConstants.DOCTOR_TYPE_JXYS.equalsIgnoreCase(doctorType)) {
                String doctorName = doctorInfo.getDoctorName();
                if (StringUtils.isNotEmpty(doctorName)) {
                    verifMap.put("JXYS", doctorName);
                }
            } else if (BusiConstants.DOCTOR_TYPE_SXYS.equalsIgnoreCase(doctorType)) {
                String doctorName = doctorInfo.getDoctorName();
                if (StringUtils.isNotEmpty(doctorName)) {
                    verifMap.put("SXYS", doctorName);
                }
            }
        }

        PatientInfo qryPati = new PatientInfo();
        qryPati.setPatientId(homePage.getPatientId());
        PatientInfo patientInfo = patientInfoDao.selectPatientInfoByPatientInfoId(Long.valueOf(homePage.getPatientId()));

        verifMap.put("XM", patientInfo.getName());
        verifMap.put("XB", patientInfo.getGender());
        verifMap.put("CSRQ", patientInfo.getDateOfBirth());
        verifMap.put("NL", patientInfo.getAge());
        verifMap.put("BZYZSNL", patientInfo.getAgeDays());
        verifMap.put("GJ", patientInfo.getNationality());
        verifMap.put("MZ", patientInfo.getEthnicity());
        verifMap.put("ZY", patientInfo.getOccupationCode());
        verifMap.put("DWDH", patientInfo.getWorkUnitPhone());
        verifMap.put("LXRXM", patientInfo.getContactPerson1());
        verifMap.put("GX", patientInfo.getContactPersonRel1());
        verifMap.put("DH", patientInfo.getPhoneNo());
        verifMap.put("YBZFFS", patientInfo.getHiPaymtd());
        verifMap.put("CSD", patientInfo.getBirthAddr());
        verifMap.put("GG", (StringUtils.isEmpty(patientInfo.getResidenceProvince()) ? "" : patientInfo.getResidenceProvince()) + (StringUtils.isEmpty(patientInfo.getResidenceCity()) ? "" : patientInfo.getResidenceCity()));
        verifMap.put("XZZ", patientInfo.getCurrentAddress());
        verifMap.put("YB1", patientInfo.getResidencePostCode());
        verifMap.put("HKDZ", (StringUtils.isEmpty(patientInfo.getResidenceProvince()) ? "" : patientInfo.getResidenceProvince()) + (StringUtils.isEmpty(patientInfo.getResidenceCity()) ? "" : patientInfo.getResidenceCity()) + (StringUtils.isEmpty(patientInfo.getResidenceCounty()) ? "" : patientInfo.getResidenceCounty()));
        verifMap.put("YB2", patientInfo.getPostCode());
        verifMap.put("GZDWJDZ", patientInfo.getWorkUnitName());
        verifMap.put("YB3", patientInfo.getWorkUnitPostCode());
        verifMap.put("DZ", patientInfo.getWorkUnitAddr());
        verifMap.put("DH2", patientInfo.getContactPhoneNo1());
        verifMap.put("XX", patientInfo.getAboBloodType());
        verifMap.put("RH", patientInfo.getRhBloodType());
        verifMap.put("YLFKFS", patientInfo.getHiPaymtd());
        verifMap.put("JKKH", patientInfo.getHealthCardNo());
        verifMap.put("ZYCS", patientInfo.getInHospTimes());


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
        //
        MedrecordQuality queryMedQuality = new MedrecordQuality();
        queryMedQuality.setAdmissionNo(homePage.getAdmissionNo());
        List<MedrecordQuality> medrecordQualities = medrecordQualityService.selectMedrecordQualityList(queryMedQuality);
        if (!ListUtil.isListEmpty(medrecordQualities)) {
            MedrecordQuality medrecordQuality = medrecordQualities.get(0);
            verifMap.put("BAZL", medrecordQuality.getMdedrecordsQualCode());
            verifMap.put("ZKYS", medrecordQuality.getQualDoctorName());
            verifMap.put("ZKHS", medrecordQuality.getQualNurseName());
            verifMap.put("ZKRQ", medrecordQuality.getQualDoctorTime());
        }
//        AddressInfo qeyAddr = new AddressInfo();
//        qeyAddr.setPatientId(patientInfo.getPatientId());
//        qeyAddr.setPatientInfoId(patientInfo.getPatientInfoId());
//        List<AddressInfo> addressInfos = addressInfoDao.selectAddressInfoList(qeyAddr);
//        for (AddressInfo addr : addressInfos) {
//            String addressType = addr.getAddressType();
//            if (BusiConstants.ADDRESS_TYPE_1000.equals(addressType)) {
//                verifMap.put("JZDZ_SHENG", addr.getProvinceName());
//                verifMap.put("JZDZ_SHI", addr.getCityName());
//                verifMap.put("JZDZ_XIAN", addr.getResidenceName());
//                verifMap.put("JZDZ_XXDZ", addr.getAddress());
//            } else if (BusiConstants.ADDRESS_TYPE_5000.equals(addressType)) {
//                verifMap.put("LXDZ_SHENG", addr.getProvinceName());
//                verifMap.put("LXDZ_SHI", addr.getCityName());
//                verifMap.put("LXDZ_XIAN", addr.getResidenceName());
//                verifMap.put("LXDZ_XXDZ", addr.getAddress());
//            } else if (BusiConstants.ADDRESS_TYPE_4000.equals(addressType)) {
//                verifMap.put("GZDWJDZ", addr.getFullAddress());
//                String workUnitAddr = patientInfo.getWorkUnitAddr();
//                if (StringUtils.isEmpty(workUnitAddr) || "null".equalsIgnoreCase(workUnitAddr)) {
//                    // 工作单位及地址
//                    verifMap.put("GZDWDZ", addr.getAddress());
//                }
//                String workUnitName = patientInfo.getWorkUnitName();
//                if (StringUtils.isEmpty(workUnitName) || "null".equalsIgnoreCase(workUnitName)) {
//                    // 使用备份字段
//                    verifMap.put("GZDWMC", addr.getBackCode());
//                }
//                String workUnitPhone = patientInfo.getWorkUnitPhone();
//                if (StringUtils.isEmpty(workUnitPhone) || "null".equalsIgnoreCase(workUnitPhone)) {
//                    // 使用备份字段
//                    verifMap.put("DWDH", addr.getBackCodeSt());
//                }
//                String workUnitPostCode = patientInfo.getWorkUnitPostCode();
//                if (StringUtils.isEmpty(workUnitPhone) || "null".equalsIgnoreCase(workUnitPhone)) {
//                    verifMap.put("YB", addr.getPostCode());
//                }
//            } else {
//
//            }
//        }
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

        // 门（急）诊诊断-西医诊断
        HomepageDiagnosisExtend mzzdXy = this.getMzzdFromDiagExts(diagExts, BusiConstants.DIAGNOSIS_TYPE_A10000);
        if (StringUtils.isNotNull(mzzdXy)) {
            verifMap.put("MZZD", mzzdXy.getDiagnosisName());
            verifMap.put("JBBM", mzzdXy.getDiagnosisCode());
        }

        // 门（急）诊诊断-中医诊断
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

        // 获取出院中医
//        HomepageDiagnosisExtend discZyDiagExt = this.getDiscZyDiagExt(diagExts);
//        if (StringUtils.isNotNull(discZyDiagExt)) {
//            verifMap.put("CYZYZD_ZB", discZyDiagExt.getDiagnosisName());
//            verifMap.put("CYJBDM_ZB", discZyDiagExt.getDiagnosisCode());
//            verifMap.put("RYBQ_ZYZB", discZyDiagExt.getAdmCondType());
//        }
        // 获取出院中医1
//        List<HomepageDiagnosisExtend> discZyDiagExts = this.getOthDiscZyDiagExt(diagExts);
//        if (!ListUtil.isListEmpty(discZyDiagExts)) {
//            int i = 1;
//            for (HomepageDiagnosisExtend discZyDiagExt1 : discZyDiagExts) {
//                String CYJBDM = "CYJBDM" + i + "_ZZ";
//                verifMap.put(CYJBDM, discZyDiagExt1.getDiagnosisName());
//                String CYZYZD = "CYZYZD" + i + "_ZZ";
//                verifMap.put(CYZYZD, discZyDiagExt1.getDiagnosisCode());
//                String RYBQ = "RYBQ" + i + "_ZYZZ";
//                verifMap.put(RYBQ, discZyDiagExt1.getAdmCondType());
//                i++;
//            }
//        }
        ListFee qryFee = new ListFee();
        qryFee.setAdmissionNo(admissionNo);
        List<ListFee> listFees = listFeeDao.selectListFeeList(qryFee);
        // 费用
        this.setListFeeToVerifMapHomepageUse(listFees, verifMap);

        ListOperation qryListOper = new ListOperation();
        qryListOper.setAdmissionNo(admissionNo);
        List<ListOperation> listOperations = listOperationDao.selectListOperationList(qryListOper);

        ListOperationDetail qryListOperDet = new ListOperationDetail();
        qryListOperDet.setAdmissionNo(admissionNo);
        List<ListOperationDetail> listOperDets = listOperationDetailDao.selectListOperationDetailList(qryListOperDet);
        // 获取主要手术
        ListOperation mainOper = this.getMainOper(listOperations, listOperDets);
        if (StringUtils.isNotNull(mainOper)) {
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
        MdedrecordsBabyInfo qryBabyInfo = new MdedrecordsBabyInfo();
        qryBabyInfo.setMedicalHomePageId(homePageId);
        qryBabyInfo.setAdmissionNo(admissionNo);
        List<MdedrecordsBabyInfo> babyInfos = babyInfoDao.selectMdedrecordsBabyInfoList(qryBabyInfo);
        if (!ListUtil.isListEmpty(babyInfos)) {
            MdedrecordsBabyInfo babyInfo = babyInfos.get(0);
            verifMap.put("XSECSTZ", babyInfo.getNwbBirWt());
            verifMap.put("XSERYTZ", babyInfo.getNwbAdmWt());
        }

        MdedrecordsBrainInjury qryBrainIn = new MdedrecordsBrainInjury();
        qryBrainIn.setAdmissionNo(admissionNo);
        qryBrainIn.setMedicalHomePageId(homePageId);
        List<MdedrecordsBrainInjury> brainInjs = brainInjuryDao.selectMdedrecordsBrainInjuryList(qryBrainIn);
        if (!ListUtil.isListEmpty(brainInjs)) {
            MdedrecordsBrainInjury brainInjury = brainInjs.get(0);
            verifMap.put("RYH_F", brainInjury.getBrainInjuryDMin());
            verifMap.put("RYH_XS", brainInjury.getBrainInjuryDHour());
            verifMap.put("RYH_T", brainInjury.getBrainInjuryDDay());
            verifMap.put("RYQ_F", brainInjury.getBrainInjuryBMin());
            verifMap.put("RYQ_XS", brainInjury.getBrainInjuryBHour());
            verifMap.put("RYQ_T", brainInjury.getBrainInjuryBDay());
        }

//        MdedrecordsNursingDay qryNurs = new MdedrecordsNursingDay();
//        qryNurs.setAdmissionNo(admissionNo);
//        qryNurs.setMedicalHomePageId(homePageId);
//        List<MdedrecordsNursingDay> nursingDays = nursingDayDao.selectMdedrecordsNursingDayList(qryNurs);
//        if (!ListUtil.isListEmpty(nursingDays)) {
//            MdedrecordsNursingDay nursingDay = nursingDays.get(0);
//            verifMap.put("TJHLTS", nursingDay.getGradeSDay());
//            verifMap.put("YJHLTS", nursingDay.getGradeADay());
//            verifMap.put("EJHLTS", nursingDay.getGradeBDay());
//            verifMap.put("SJHLTS", nursingDay.getGradeCDay());
//        }

        MdedrecordsDischarge qryDisc = new MdedrecordsDischarge();
        qryDisc.setAdmissionNo(admissionNo);
        qryDisc.setMedicalHomePageId(homePageId);
        List<MdedrecordsDischarge> discharges = dischargeDao.selectMdedrecordsDischargeList(qryDisc);
        if (!ListUtil.isListEmpty(discharges)) {
            MdedrecordsDischarge discharge = discharges.get(0);
//            verifMap.put("YZZY_JGMC", discharge.getAcpOptinsName());
//            verifMap.put("YZZY_JGDM", discharge.getAcpOptinsCode());
            verifMap.put("YZZY_YLJG", discharge.getTownsJgmc());
            verifMap.put("WSY_YLJG", discharge.getWsyJgmc());
            verifMap.put("SFZZYJH", discharge.getDscgDaysRinpFlag());
            verifMap.put("MD", discharge.getRinpPup());
            String leaveHospitalType = homePage.getLeaveHospitalType();
            if (StringUtils.isEmpty(leaveHospitalType) || "null".equalsIgnoreCase(leaveHospitalType)) {
                verifMap.put("LYFS", discharge.getDscgWay());
            }
        }
//        MdedrecordsBoold qryBoold = new MdedrecordsBoold();
//        qryBoold.setAdmissionNo(admissionNo);
//        qryBoold.setMedicalHomePageId(homePageId);
//        List<MdedrecordsBoold> boolds = booldDao.selectMdedrecordsBooldList(qryBoold);
//        if (!ListUtil.isListEmpty(boolds)) {
//            int i = 0;
//            for (MdedrecordsBoold boold : boolds) {
//                if (i == 0) {
//                    verifMap.put("SXPZ", boold.getTransfuseType());
//                    verifMap.put("SXL", boold.getTransfuseNumbers());
//                    verifMap.put("SXLDW", boold.getTransfuseUnit());
//                } else {
//                    String SXPZ = "SXPZ" + i;
//                    String SXL = "SXL" + i;
//                    String SXLDW = "SXLDW" + i;
//                    verifMap.put(SXPZ, boold.getTransfuseType());
//                    verifMap.put(SXL, boold.getTransfuseNumbers());
//                    verifMap.put(SXLDW, boold.getTransfuseUnit());
//                }
//            }
//        }
        return verifMap;
    }

    /*获取其他手术详细信息*/
    private List<ListOperationDetail> getOtherOperDetail(List<ListOperationDetail> listOperDets) {
        List<ListOperationDetail> opers = new ArrayList<>();
        Long listOperationId = null;
        for (ListOperationDetail e : listOperDets) {
            if (!"1".equalsIgnoreCase(e.getIsMajorIden())) {
                opers.add(e);
            }
        }
        return opers;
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

    private Map<Long, ListOperationDetail> getMapOperDetailByOperId(List<ListOperationDetail> lists) {
        Map<Long, ListOperationDetail> result = new HashMap<>();
        for (ListOperationDetail detail : lists) {
            result.put(detail.getListOperationId(), detail);
        }
        return result;
    }

    private ListOperation getMainOper(List<ListOperation> list, List<ListOperationDetail> details) {
        ListOperation oper = new ListOperation();
        Long listOperationId = null;
        for (ListOperationDetail e : details) {
            if ("1".equalsIgnoreCase(e.getIsMajorIden())) {
                listOperationId = e.getListOperationId();
            }
        }
        for (ListOperation e : list) {
            if (listOperationId.equals(e.getListOperationId())) {
                oper = e;
            }
        }
        return oper;
    }

    private List<ListOperation> getOtherOper(List<ListOperation> list, List<ListOperationDetail> details) {
        List<ListOperation> opers = new ArrayList<>();
        Long listOperationId = null;
        for (ListOperationDetail e : details) {
            if ("1".equalsIgnoreCase(e.getIsMajorIden())) {
                listOperationId = e.getListOperationId();
            }
        }
        for (ListOperation e : list) {
            if (!listOperationId.equals(e.getListOperationId())) {
                opers.add(e);
            }
        }
        return opers;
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

    private HomepageDiagnosisExtend getDiscZyDiagExt(List<HomepageDiagnosisExtend> list) {
        HomepageDiagnosisExtend tarDiagExt = null;
        for (HomepageDiagnosisExtend diagExt : list) {
            if (BusiConstants.DIAG_FIELD_2000.equalsIgnoreCase(diagExt.getDiagField())) {
                if (BusiConstants.DIAGNOSIS_TYPE_X10000.equalsIgnoreCase(diagExt.getDiagnosisType())) {
                    if (BusiConstants.MAINDIAG_FLAG_1.equalsIgnoreCase(diagExt.getMaindiagFlag())) {
                        tarDiagExt = diagExt;
                    }
                }
            }
        }
        return tarDiagExt;
    }

    private List<HomepageDiagnosisExtend> getOthDiscZyDiagExt(List<HomepageDiagnosisExtend> list) {
        List<HomepageDiagnosisExtend> diagExts = new ArrayList<>();
        for (HomepageDiagnosisExtend diagExt : list) {
            if (BusiConstants.DIAG_FIELD_2000.equalsIgnoreCase(diagExt.getDiagField())) {
                if (BusiConstants.DIAGNOSIS_TYPE_X10000.equalsIgnoreCase(diagExt.getDiagnosisType())) {
                    if (BusiConstants.MAINDIAG_FLAG_0.equalsIgnoreCase(diagExt.getMaindiagFlag())) {
                        diagExts.add(diagExt);
                    }
                }
            }
        }
        return diagExts;
    }

    @Deprecated
    private void setListFeeToVerifMapOld(List<ListFee> listFees, List<ListFeeExt> listFeeExts, Map<String, Object> verifMap) {
        Map<Long, ListFeeExt> listFeeExtMap = this.getMapFromListFeeExts(listFeeExts);
        for (ListFee fee : listFees) {
            String feetype = fee.getFEETYPE();
            String ptype = fee.getPTYPE();
            String itemTypeId = fee.getItemTypeId();
            if (BusiConstants.LIST_FEE_PTYPE_1.equalsIgnoreCase(ptype)) {
                if (BusiConstants.FEE_TYPE_ITEM_ID_NAMES.containsKey(itemTypeId)) {
                    if (BusiConstants.FEE_TYPE_ITEM_ID_JEHJ.equalsIgnoreCase(feetype)) {
                        verifMap.put("JEHJ_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("JEHJ_JL", feeExt.getItemClaaAmt());
                            verifMap.put("JEHJ_YL", feeExt.getItemClabAmt());
                            verifMap.put("JEHJ_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("JEHJ_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_CWF.equalsIgnoreCase(feetype)) {
                        verifMap.put("CWF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("CWF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("CWF_YL", feeExt.getItemClabAmt());
                            verifMap.put("CWF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("CWF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_ZCF.equalsIgnoreCase(feetype)) {
                        verifMap.put("CWF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("CWF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("CWF_YL", feeExt.getItemClabAmt());
                            verifMap.put("CWF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("CWF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_ZCF.equalsIgnoreCase(feetype)) {
                        verifMap.put("ZCF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("ZCF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("ZCF_YL", feeExt.getItemClabAmt());
                            verifMap.put("ZCF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("ZCF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_JCF.equalsIgnoreCase(feetype)) {
                        verifMap.put("JCF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("JCF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("JCF_YL", feeExt.getItemClabAmt());
                            verifMap.put("JCF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("JCF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_HYF.equalsIgnoreCase(feetype)) {
                        verifMap.put("HYF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("HYF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("HYF_YL", feeExt.getItemClabAmt());
                            verifMap.put("HYF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("HYF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_ZLF.equalsIgnoreCase(feetype)) {
                        verifMap.put("ZLF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("ZLF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("ZLF_YL", feeExt.getItemClabAmt());
                            verifMap.put("ZLF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("ZLF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_SSF.equalsIgnoreCase(feetype)) {
                        verifMap.put("SSF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("SSF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("SSF_YL", feeExt.getItemClabAmt());
                            verifMap.put("SSF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("SSF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_HLF.equalsIgnoreCase(feetype)) {
                        verifMap.put("HLF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("HLF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("HLF_YL", feeExt.getItemClabAmt());
                            verifMap.put("HLF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("HLF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_WSCLF.equalsIgnoreCase(feetype)) {
                        verifMap.put("WSCLF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("WSCLF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("WSCLF_YL", feeExt.getItemClabAmt());
                            verifMap.put("WSCLF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("WSCLF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_XYF.equalsIgnoreCase(feetype)) {
                        verifMap.put("XYF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("XYF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("XYF_YL", feeExt.getItemClabAmt());
                            verifMap.put("XYF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("XYF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_ZYYPF.equalsIgnoreCase(feetype)) {
                        verifMap.put("ZYYPF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("ZYYPF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("ZYYPF_YL", feeExt.getItemClabAmt());
                            verifMap.put("ZYYPF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("ZYYPF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_ZCYF.equalsIgnoreCase(feetype)) {
                        verifMap.put("ZCYF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("ZCYF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("ZCYF_YL", feeExt.getItemClabAmt());
                            verifMap.put("ZCYF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("ZCYF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_YBZLF.equalsIgnoreCase(feetype)) {
                        verifMap.put("YBZLF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("YBZLF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("YBZLF_YL", feeExt.getItemClabAmt());
                            verifMap.put("YBZLF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("YBZLF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_GHF.equalsIgnoreCase(feetype)) {
                        verifMap.put("GHF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("GHF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("GHF_YL", feeExt.getItemClabAmt());
                            verifMap.put("GHF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("GHF_QT", feeExt.getItemOthAmt());
                        }
                    } else if (BusiConstants.FEE_TYPE_ITEM_ID_QTF.equalsIgnoreCase(feetype)) {
                        verifMap.put("QTF_JE", fee.getCosts());
                        ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                        if (StringUtils.isNotNull(feeExt)) {
                            verifMap.put("QTF_JL", feeExt.getItemClaaAmt());
                            verifMap.put("QTF_YL", feeExt.getItemClabAmt());
                            verifMap.put("QTF_ZF", feeExt.getItemFulamtOwnpayAmt());
                            verifMap.put("QTF_QT", feeExt.getItemOthAmt());
                        }
                    }
                }
            } else if (BusiConstants.LIST_FEE_PTYPE_99.equalsIgnoreCase(ptype) || BusiConstants.LIST_FEE_PTYPE_79.equalsIgnoreCase(ptype)) {
                String colu = BusiConstants.FEE_TYPE_ITEM_ID_COLUMN.get(itemTypeId);
                if (StringUtils.isNotEmpty(colu)) {
                    verifMap.put(colu, fee.getCosts());
                }
            } else if (BusiConstants.LIST_FEE_PTYPE_69.equalsIgnoreCase(ptype)) {
                if (BusiConstants.FEE_TYPE_ITEM_ID_FJ03.equalsIgnoreCase(itemTypeId)) {
                    // verifMap.put(colu, fee.getCosts());
                } else if (BusiConstants.FEE_TYPE_ITEM_ID_FJ04.equalsIgnoreCase(itemTypeId)) {
                    verifMap.put("YBTCJJZF", fee.getCosts());
                } else {

                }
            }
        }
    }

    private void setListFeeToVerifMap(List<ListFee> listFees, List<ListFeeExt> listFeeExts, Map<String, Object> verifMap) {
        Map<Long, ListFeeExt> listFeeExtMap = this.getMapFromListFeeExts(listFeeExts);
        for (ListFee fee : listFees) {
            String feetype = fee.getFEETYPE();
            String ptype = fee.getPTYPE();
            String itemTypeId = fee.getItemTypeId();
            if (BusiConstants.LIST_FEE_PTYPE_1.equalsIgnoreCase(ptype)) {
                if (BusiConstants.FEE_TYPE_ITEM_ID_NAMES.containsKey(itemTypeId)) {
                    String colu = BusiConstants.FEE_TYPE_ITEM_ID_COLUMN.get(itemTypeId);
                    String coluJE = colu + "_JE";
                    verifMap.put(coluJE, fee.getCosts());
                    ListFeeExt feeExt = listFeeExtMap.get(fee.getListFeeId());
                    if (StringUtils.isNotNull(feeExt)) {
                        String coluJL = colu + "_JL";
                        verifMap.put(coluJL, feeExt.getItemClaaAmt());
                        String coluYL = colu + "_YL";
                        verifMap.put(coluYL, feeExt.getItemClabAmt());
                        String coluZF = colu + "_ZF";
                        verifMap.put(coluZF, feeExt.getItemOwnpayAmt());
                        String coluQT = colu + "_QT";
                        verifMap.put(coluQT, feeExt.getItemOthAmt());
                    }
                }
            } else if (BusiConstants.LIST_FEE_PTYPE_99.equalsIgnoreCase(ptype) || BusiConstants.LIST_FEE_PTYPE_79.equalsIgnoreCase(ptype)) {
                String colu = BusiConstants.FEE_TYPE_ITEM_ID_COLUMN.get(itemTypeId);
                if (StringUtils.isNotEmpty(colu)) {
                    verifMap.put(colu, fee.getCosts());
                }
            } else if (BusiConstants.LIST_FEE_PTYPE_69.equalsIgnoreCase(ptype)) {
                if (BusiConstants.FEE_TYPE_ITEM_ID_FJ03.equalsIgnoreCase(itemTypeId)) {
                    // verifMap.put(colu, fee.getCosts());
                } else if (BusiConstants.FEE_TYPE_ITEM_ID_FJ04.equalsIgnoreCase(itemTypeId)) {
                    verifMap.put("YBTCJJZF", fee.getCosts());
                } else {

                }
            }
        }
    }

    private Map<Long, ListFeeExt> getMapFromListFeeExts(List<ListFeeExt> list) {
        Map<Long, ListFeeExt> extMap = new HashMap<>();
        if (!ListUtil.isListEmpty(list)) {
            for (ListFeeExt ext : list) {
                extMap.put(ext.getListFeeId(), ext);
            }
        }
        return extMap;
    }

    @Override
    public Map<String, Object> saveVerifBatch(Long homePageId) {
        Map<String, Object> resultMap = new HashMap<>();
        Map<String, Object> stringObjectMap = this.saveTranPojoToVerifMap(homePageId);
        VerifBatch verifBatch = this.saveVerifDataForMap(stringObjectMap, "settle");
        resultMap.put("verifBatch", verifBatch);
        return resultMap;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public Map<String, Object> saveVerifBatchAndDumpOld(Long homePageId, Integer type) {
        Map<String, Object> resultMap = new HashMap<>();
        Map<String, Object> stringObjectMap = this.saveTranPojoToVerifMap(homePageId);
        VerifBatch verifBatch = new VerifBatch();
        if (BusiConstants.SYSTEM_HOMEPAGE.equals(type)) {
            verifBatch = this.saveVerifDataForMap(stringObjectMap, "homepage");
        } else {
            verifBatch = this.saveVerifDataForMap(stringObjectMap, "settle");
        }
        VerifBatch qryBatch = new VerifBatch();
        qryBatch.setObjId(verifBatch.getObjId());
        qryBatch.setObjNbr(verifBatch.getObjNbr());
        qryBatch.setObjOtherId(verifBatch.getObjOtherId());
        qryBatch.setObjOtherNbr(verifBatch.getObjOtherNbr());
        List<VerifBatch> verifBatches = verifBatchDao.selectVerifBatchList(qryBatch);
        if (!ListUtil.isListEmpty(verifBatches)) {
            for (VerifBatch batch : verifBatches) {
                if (batch.getVerifBatchId().equals(verifBatch.getVerifBatchId())) {
                    continue;
                }
                VerifBatchHis batchHis = new VerifBatchHis();
                BeanUtils.copyProperties(batch, batchHis);
                batchHis.setDumpDate(new Date());
                batchHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                int i = verifBatchHisDao.insertVerifBatchHis(batchHis);
                if (i > 0) {
                    verifBatchDao.deleteVerifBatchByVerifBatchId(batch.getVerifBatchId());
                    VerifBatchDetail qryDet = new VerifBatchDetail();
                    qryDet.setVerifBatchId(batchHis.getVerifBatchId());
                    List<VerifBatchDetail> verifBatchDetails = verifBatchDetailDao.selectVerifBatchDetailList(qryDet);
                    if (!ListUtil.isListEmpty(verifBatchDetails)) {
                        for (VerifBatchDetail detail : verifBatchDetails) {
                            VerifBatchDetailHis detailHis = new VerifBatchDetailHis();
                            BeanUtils.copyProperties(detail, detailHis);
                            detailHis.setDumpDate(new Date());
                            detailHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                            int j = verifBatchDetailHisDao.insertVerifBatchDetailHis(detailHis);
                            if (j > 0) {
                                verifBatchDetailDao.deleteVerifBatchDetailByVerifBatchDetailId(detail.getVerifBatchDetailId());
                            }
                        }
                    }
                }
            }
        }
        resultMap.put("verifBatch", verifBatch);
        return resultMap;
    }

    @Override
    @Transactional
    public Map<String, Object> saveVerifBatchAndDumpOldHomepageUse(Long homePageId) {
        Map<String, Object> resultMap = new HashMap<>();
        Map<String, Object> stringObjectMap = this.saveTranPojoToVerifMapHomepageUse(homePageId);
        VerifBatch verifBatch = this.saveVerifDataForMap(stringObjectMap, "homepage");
        VerifBatch qryBatch = new VerifBatch();
        qryBatch.setObjId(verifBatch.getObjId());
        qryBatch.setObjNbr(verifBatch.getObjNbr());
        qryBatch.setObjOtherId(verifBatch.getObjOtherId());
        qryBatch.setObjOtherNbr(verifBatch.getObjOtherNbr());
        List<VerifBatch> verifBatches = verifBatchDao.selectVerifBatchList(qryBatch);
        if (!ListUtil.isListEmpty(verifBatches)) {
            for (VerifBatch batch : verifBatches) {
                if (batch.getVerifBatchId().equals(verifBatch.getVerifBatchId())) {
                    continue;
                }
                VerifBatchHis batchHis = new VerifBatchHis();
                BeanUtils.copyProperties(batch, batchHis);
                batchHis.setDumpDate(new Date());
                batchHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                int i = verifBatchHisDao.insertVerifBatchHis(batchHis);
                if (i > 0) {
                    verifBatchDao.deleteVerifBatchByVerifBatchId(batch.getVerifBatchId());
                    VerifBatchDetail qryDet = new VerifBatchDetail();
                    qryDet.setVerifBatchId(batchHis.getVerifBatchId());
                    List<VerifBatchDetail> verifBatchDetails = verifBatchDetailDao.selectVerifBatchDetailList(qryDet);
                    if (!ListUtil.isListEmpty(verifBatchDetails)) {
                        for (VerifBatchDetail detail : verifBatchDetails) {
                            VerifBatchDetailHis detailHis = new VerifBatchDetailHis();
                            BeanUtils.copyProperties(detail, detailHis);
                            detailHis.setDumpDate(new Date());
                            detailHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                            int j = verifBatchDetailHisDao.insertVerifBatchDetailHis(detailHis);
                            if (j > 0) {
                                verifBatchDetailDao.deleteVerifBatchDetailByVerifBatchDetailId(detail.getVerifBatchDetailId());
                            }
                        }
                    }
                }
            }
        }
        resultMap.put("verifBatch", verifBatch);
        return resultMap;
    }

    /**
     * 根据校验结果计算分数
     *
     * @param verifBatchId 质控批次id
     * @return
     */
    @Override
    public VerifBatch collectScore(Long verifBatchId) {

        if (verifBatchId == null) {
            return new VerifBatch();
        }
        /**
         * 1、查询本次校验所有的明细结果
         * 2、分类处理结果计算分数
         * 3、记录分数
         * 4、返回计算结果
         */
        /* 1、查询本次校验所有的明细结果 */
        VerifBatchDetail qryDetail = new VerifBatchDetail();
        qryDetail.setVerifBatchId(verifBatchId);
        List<VerifBatchDetail> details = verifBatchDetailDao.selectVerifBatchDetailList(qryDetail);

        /* 2、分类处理结果计算分数 */
        // 2.1数据分类
        Map<String, Map<String, Map<String, List<VerifBatchDetail>>>> map = new HashMap<>();
        this.classifyVerifBatchDetail(map, details);

        /* 2.2分类进行计算 */
        BigDecimal result = this.calcuScore(map);

        /* 3、记录分数 */
        VerifBatch batch = verifBatchDao.selectVerifBatchByVerifBatchId(verifBatchId);
        VerifBatch upBatch = new VerifBatch();
        BeanUtils.copyProperties(batch, upBatch);
        upBatch.setVerifBatchId(batch.getVerifBatchId());
        upBatch.setVerifBatchScore(result);
        upBatch.setUpdateDate(new Date());
        upBatch.setStatusDate(new Date());
        verifBatchDao.updateVerifBatch(upBatch);
        /* 4、返回计算结果 */
        return upBatch;
    }

    /**
     * 按照检查项目，权重类别，对质控详细信息进行分类
     *
     * @param map     分类结果
     * @param details 质控详细信息列表
     */
    private void classifyVerifBatchDetail(Map<String, Map<String, Map<String, List<VerifBatchDetail>>>> map, List<VerifBatchDetail> details) {
        String zero = "0.01";
        for (VerifBatchDetail detail : details) {
            // 检查项目
            String infoCtlg = detail.getInfoCtlg();
            // 权重类别
            String ruleCtlg = detail.getRuleCtlg();
            String enColumnName = detail.getEnColumnName();
            BigDecimal ruleItemScore = detail.getRuleItemScore();
            if (ruleItemScore != null) {
                if (!greaterthanDecimal(ruleItemScore, zero)) {
                    // 扣分项小于等于 0 的不参与计算
                    continue;
                }
            }
            Map<String, Map<String, List<VerifBatchDetail>>> infoCtlgMap = map.get(infoCtlg);
            if (infoCtlgMap == null) {
                infoCtlgMap = new HashMap<>();
                map.put(infoCtlg, infoCtlgMap);
            }
            Map<String, List<VerifBatchDetail>> ruleCtlgMap = infoCtlgMap.get(ruleCtlg);
            if (ruleCtlgMap == null) {
                ruleCtlgMap = new HashMap<>();
                infoCtlgMap.put(ruleCtlg, ruleCtlgMap);
            }
            List<VerifBatchDetail> verifBatchDetails = ruleCtlgMap.get(enColumnName);
            if (verifBatchDetails == null) {
                verifBatchDetails = new ArrayList<>(4);
                ruleCtlgMap.put(enColumnName, verifBatchDetails);
            }
            verifBatchDetails.add(detail);
        }
    }

    /**
     * 计算检查项目的基本信息得分
     *
     * @param map 数据结构类型 第一层是 检查项目，第二层是 权重类别
     * @return
     */
    private BigDecimal calcuScore(Map<String, Map<String, Map<String, List<VerifBatchDetail>>>> map) {
        /**
         * 1、获取总分
         * 2、根据权重类别分别计算分数
         * 3、汇总结果
         */
        Map<String, BigDecimal> siCurrSurpMap = new HashMap<>();
        siCurrSurpMap.putAll((BusiConstants.C_S_SAME_ITEM_TOTAL_RELS));
        BigDecimal totalScore = new BigDecimal(0);
        List<String> ruleCtlgTypes = new ArrayList<>();
        ruleCtlgTypes.addAll(BusiConstants.C_S_ALL_RULE_CTLG_TYPES);
        List<String> infoCtlgs = new ArrayList<>();
        infoCtlgs.addAll(BusiConstants.C_S_ALL_INFO_CTLG_TYPES);
        Map<String, Boolean> preResultMap = new HashMap<>();
        for (String infoCtlg : infoCtlgs) {
            Map<String, Map<String, List<VerifBatchDetail>>> infoCtlgMap = map.get(infoCtlg);
            // 没有该检查项目的扣分项目，则该检查大类是满分
            if (ListUtil.isMapEmpty(infoCtlgMap)) {
                BigDecimal infoCtlgScoreTemp = BusiConstants.C_S_INFO_CTLG_SCORE_REL.get(infoCtlg);
                totalScore = totalScore.add(infoCtlgScoreTemp);
                continue;
            }
            for (String ruleCtlgType : ruleCtlgTypes) {
                Map<String, List<VerifBatchDetail>> ruleCtlgMap = infoCtlgMap.get(ruleCtlgType);
                if (ruleCtlgMap != null) {
                    String scoreKey = infoCtlg + "_" + ruleCtlgType;
                    BigDecimal ruleCtlgScore = BusiConstants.C_S_CTLG_SCORE_RELS.get(scoreKey);
                    if (ruleCtlgScore != null) {
                        Set<String> coluNames = ruleCtlgMap.keySet();
                        for (String coluName : coluNames) {
                            List<VerifBatchDetail> countDets = ruleCtlgMap.get(coluName);
                            if (!ListUtil.isListEmpty(countDets)) {
                                VerifBatchDetail countDet = countDets.get(0);
                                ruleCtlgScore = this.reduceScoreByColuName(ruleCtlgScore, countDet, siCurrSurpMap, preResultMap);
                            }
                        }
                        totalScore = totalScore.add(ruleCtlgScore);
                    }
                }
            }
        }
        return totalScore;
    }

    /**
     * BigDecimal 大于
     *
     * @param sourceScore
     * @param tar
     * @return
     */
    private boolean greaterthanDecimal(BigDecimal sourceScore, String tar) {
        BigDecimal tarDecimal = new BigDecimal(tar);
        return sourceScore.compareTo(tarDecimal) == 1;
    }

    private boolean greaterthanDecimal(BigDecimal sourceScore, BigDecimal tar) {
        return sourceScore.compareTo(tar) == 1;
    }

    /**
     * 根据评分项目计算扣减之后的分数
     *
     * @param currentCtlgScore 项目当前分数
     * @param detail
     * @param siCurrSurpMap    当前项目类别剩余的分数
     * @return 当前分数
     */
    private BigDecimal reduceScoreByColuName(BigDecimal currentCtlgScore, VerifBatchDetail detail, Map<String, BigDecimal> siCurrSurpMap, Map<String, Boolean> preResultMap) {
        // 评分项目
        String columnName = detail.getEnColumnName();
        BigDecimal ruleItemScore = detail.getRuleItemScore();
        // 有前置条件，判断是否满足前置条件
        if (BusiConstants.C_S_PRE_COND_COLUMNS.containsKey(columnName)) {
            boolean preFlag = this.checkPreConColumn(detail, preResultMap);
            // TODO 年龄大于28天，不计入分值 这个判断等待
            if (preFlag) {
                currentCtlgScore = currentCtlgScore.subtract(ruleItemScore);
            } else {
                return currentCtlgScore;
            }
        } else {
            // 相同类型项目的有总分限制的
            if (BusiConstants.C_S_SAME_ITEM_SCORE_RELS.containsKey(columnName)) {
                String sameItemType = BusiConstants.C_S_SAME_ITEM_SCORE_RELS.get(columnName);
                BigDecimal sITotalScore = BusiConstants.C_S_SAME_ITEM_TOTAL_RELS.get(sameItemType);
                BigDecimal sISurpScore = BusiConstants.C_S_SAME_ITEM_SURPLUS_RELS.get(sameItemType);
                BigDecimal siCurrSurpScore = siCurrSurpMap.get(sameItemType);
                // 计算结果
                if (greaterthanDecimal(siCurrSurpScore, sISurpScore)) {
                    // 当前的分数大于最低分 则继续运算 减去当前项目扣减分数
                    siCurrSurpScore = siCurrSurpScore.subtract(ruleItemScore);
                    siCurrSurpMap.put(sameItemType, siCurrSurpScore);
                    currentCtlgScore = currentCtlgScore.subtract(ruleItemScore);
                } else {
                    // 当前项目类型分数 小于等于最低分
                    return currentCtlgScore;
                }
            } else {
                // 普通的项目
                currentCtlgScore = currentCtlgScore.subtract(ruleItemScore);
            }
        }
        return currentCtlgScore;
    }

    /**
     * 校验是否满足前置条件
     *
     * @param detail
     * @param preResultMap
     * @return
     */
    private boolean checkPreConColumn(VerifBatchDetail detail, Map<String, Boolean> preResultMap) {
        String columnName = detail.getEnColumnName();
        String preCondType = BusiConstants.C_S_PRE_COND_COLUMNS.get(columnName);
        Boolean preResult = preResultMap.get(preCondType);
        if (preResult == null) {
            preResult = false;
            if ("1000".equalsIgnoreCase(preCondType)) {
                // 1000-- 年龄大于28天，不计入分值 TODO 待确认  这里的年龄取得是 （年龄不足1周岁）年龄	BZYZSNL
                Long verifBatchId = detail.getVerifBatchId();
                VerifBatch batch = verifBatchDao.selectVerifBatchByVerifBatchId(verifBatchId);
                String objId = batch.getObjId();
                MedicalHomePage qryMedicalHomePage = new MedicalHomePage();
                qryMedicalHomePage.setMedicalHomePageId(Long.valueOf(objId));
                List<MedicalHomePage> medicalHomePages = medicalHomePageDao.selectMedicalHomePageList(qryMedicalHomePage);
                if (ListUtil.isListEmpty(medicalHomePages)) {
                    MedicalHomePage homePage = medicalHomePages.get(0);
                    PatientInfo patientInfo = patientInfoDao.selectPatientInfoByPatientInfoId(Long.valueOf(homePage.getPatientId()));
                    String ageDays = patientInfo.getAgeDays();
                    if (StringUtils.isNotEmpty(ageDays)) {
                        Integer ageDay = Integer.valueOf(ageDays.trim());
                        if (ageDay > 28) {
                            preResult = true;

                        }
                    }
                }
            }
            preResultMap.put(preCondType, preResult);
        }
        return preResult;
    }

    @Override
    public Map<String, Object> saveTranPojoToVerifCodeMap(Long homePageId) {
        Map<String, Object> verifMap = new HashMap<>();
        MedicalHomePage homePage = medicalHomePageDao.selectMedicalHomePageByMedicalHomePageId(homePageId);
        String admissionNo = homePage.getAdmissionNo();
        verifMap.put("objId", homePage.getMedicalHomePageId());
        verifMap.put("objOtherId", homePage.getMedicalRecordId());
        verifMap.put("objNbr", homePage.getMedicalHomePageId());
        verifMap.put("objOtherNbr", homePage.getMedicalRecordId());
        // 入院时间
        verifMap.put("RYSJ", homePage.getAdmissionDate());
        // 入院科室编码
        verifMap.put("imdeptCode", homePage.getImdeptCode());
        verifMap.put("imdeptName", homePage.getImdeptName());
        // 出院科室编码
        verifMap.put("deptCode", homePage.getDeptCode());
        verifMap.put("deptName", homePage.getDeptName());
        // 转科科室编码
        verifMap.put("transferdeptCode", homePage.getTransferdeptCode());
        verifMap.put("transferdeptName", homePage.getTransferdeptName());
        // 出院时间
        verifMap.put("dischargeDate", homePage.getDischargeDate());
        // 新生儿出生日期
        verifMap.put("newBornDay", homePage.getNewbornDate());
        // 新生儿出生体重
        verifMap.put("newbornWeight", homePage.getNewbornWeight());
        String dischargeDiseaseId = homePage.getDischargeDiseaseId();
        if (StringUtils.isNotEmpty(dischargeDiseaseId)) {
            // 主要诊断编码
            verifMap.put("JBDM", homePage.getDischargeDiseaseId());
        }
        PatientInfo qryPati = new PatientInfo();
        qryPati.setPatientId(homePage.getPatientId());
        PatientInfo patientInfo = patientInfoDao.selectPatientInfoByPatientInfoId(Long.valueOf(homePage.getPatientId()));
        // 年龄
        verifMap.put("age", patientInfo.getAge());

        // 诊断编码
        HomepageDiagnosisExtend qryDiagExt = new HomepageDiagnosisExtend();
        qryDiagExt.setAdmissionNo(admissionNo);
        List<HomepageDiagnosisExtend> diagExts = homepageDiagnosisExtendDao.selectHomepageDiagnosisExtendList(qryDiagExt);
        int count = 0;
        String jdbm = "JBDM";
        List<String> checkDiagField = new ArrayList<>();
        checkDiagField.add(BusiConstants.DIAG_FIELD_2000);
        for (HomepageDiagnosisExtend diagnosisExtend : diagExts) {
            if (checkDiagField.contains(diagnosisExtend.getDiagField().trim())) {
                if ("1".equals(diagnosisExtend.getMaindiagFlag())) {
                    // 主要诊断编码
                    verifMap.put(jdbm, diagnosisExtend.getDiagnosisCode());
                    verifMap.put("RYBQ", diagnosisExtend.getAdmCondType());
                } else {
                    String key = jdbm + count;
                    verifMap.put(key, diagnosisExtend.getDiagnosisCode());
                    count++;
                }
            }
        }

        ListOperationDetail qryListOperDet = new ListOperationDetail();
        qryListOperDet.setAdmissionNo(admissionNo);
        List<ListOperationDetail> listOperDets = listOperationDetailDao.selectListOperationDetailList(qryListOperDet);
        // 手术操作代码
        int i = 0;
        String operCode = "operCode";
        String otherOperCode = "otherOperCode";
        if (ListUtil.isListEmpty(listOperDets)) {
            verifMap.put(operCode, "");
            verifMap.put(otherOperCode, "");
        } else {
            for (ListOperationDetail detail : listOperDets) {
                if ("1".equals(detail.getIsMajorIden())) {
                    verifMap.put(operCode, detail.getOperationCode());
                } else {
                    String key = otherOperCode + i;
                    verifMap.put(key, detail.getOperationCode());
                    i++;
                }
            }
        }
        return verifMap;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public VerifCodeBatch saveVerifCodeForMap(Map<String, Object> paramMap, Integer type) {
        // 查询所有的校验规则
        VerifCodeRuleDict qryVerifDict = new VerifCodeRuleDict();
        qryVerifDict.setStatusCd(Integer.valueOf(BusiConstants.STATUS_CD_USING));
        List<VerifCodeRuleDict> verifCodeRuleDicts = new ArrayList<>(320);
        List<VerifCodeRuleDict> allVerifCodeRuleDicts = getAllVerifCodeRuleDicts(qryVerifDict);
        if (!ListUtil.isListEmpty(allVerifCodeRuleDicts)) {
            verifCodeRuleDicts.addAll(allVerifCodeRuleDicts);
        }
        VerifCodeBatch verifCodeBatch = this.copyToVerifCodeBatch(verifCodeRuleDicts.get(0), paramMap);
        verifCodeBatchDao.insertVerifCodeBatch(verifCodeBatch);
        for (VerifCodeRuleDict codeRuleDict : verifCodeRuleDicts) {
            // 循环处理每条规则
            try {
                saveVerifCodeBatchDetail(verifCodeBatch, codeRuleDict, paramMap);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.saveVerifType(Long.parseLong(String.valueOf(paramMap.get("objId"))), type);
        return verifCodeBatch;
    }

    /**
     * 获取配置数据 VerifCodeRuleDict
     *
     * @param verifCodeRuleDict
     * @return
     */
    public List<VerifCodeRuleDict> getAllVerifCodeRuleDicts(VerifCodeRuleDict verifCodeRuleDict) {
        if (BusiConstants.VERIF_CONFIG_USE_CACHE_SWITCH) {
            return verifCodeRuleDictServ.getAllVerifCodeRuleDictFromCache(verifCodeRuleDict);
        } else {
            VerifCodeRuleDict qryVerifDict = new VerifCodeRuleDict();
            qryVerifDict.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
            List<VerifCodeRuleDict> verifCodeRuleDicts = verifCodeRuleDictDao.selectVerifCodeRuleDictList(qryVerifDict);
            return verifCodeRuleDicts;
        }
    }

    private VerifCodeBatch copyToVerifCodeBatch(VerifCodeRuleDict codeRuleDict, Map<String, Object> paramMap) {
        VerifCodeBatch codeBatch = new VerifCodeBatch();
        codeBatch.setMainTipsMsg(codeRuleDict.getTipsMsg());
        codeBatch.setItemCount(0L);
        codeBatch.setMainVerifWrongName(codeRuleDict.getVerifWrongName());
        codeBatch.setMainVerifWrongType(codeRuleDict.getVerifWrongType());
        codeBatch.setVerifCodeRuleDictId(codeRuleDict.getVerifCodeRuleDictId());
        if (paramMap.containsKey("operCode")) {
            String operCode = String.valueOf(paramMap.get("operCode"));
            codeBatch.setOperCode(operCode);
        }
        if (paramMap.containsKey("objId")) {
            String objId = String.valueOf(paramMap.get("objId"));
            codeBatch.setObjId(objId);
        }
        if (paramMap.containsKey("objNbr")) {
            String objNbr = String.valueOf(paramMap.get("objNbr"));
            codeBatch.setObjNbr(objNbr);
        }
        if (paramMap.containsKey("objOtherId")) {
            String objOtherId = String.valueOf(paramMap.get("objOtherId"));
            codeBatch.setObjOtherId(objOtherId);
        }
        if (paramMap.containsKey("objOtherNbr")) {
            String objOtherNbr = String.valueOf(paramMap.get("objOtherNbr"));
            codeBatch.setObjOtherNbr(objOtherNbr);
        }
        if (paramMap.containsKey("deptCode")) {
            String deptCode = String.valueOf(paramMap.get("deptCode"));
            codeBatch.setDeptCode(deptCode);
        }
        if (paramMap.containsKey("deptName")) {
            String deptName = String.valueOf(paramMap.get("deptName"));
            codeBatch.setDeptName(deptName);
        }
        codeBatch.setStatusCd(Integer.parseInt(BusiConstants.STATUS_CD_USING));
        codeBatch.setCreateDate(new Date());
        codeBatch.setUpdateDate(new Date());
        codeBatch.setStatusDate(new Date());
        codeBatch.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
        codeBatch.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
        return codeBatch;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public VerifCodeBatchDetail saveVerifCodeBatchDetail(VerifCodeBatch codeBatch, VerifCodeRuleDict ruleDict, Map<String, Object> paramMap) {
        Boolean majorDiag = "1000".equalsIgnoreCase(ruleDict.getMajorDiagFalg()) ? true : false;
        // 主要诊断
        Object jbdmObj = paramMap.get("JBDM");
        String jbdm = String.valueOf(jbdmObj);
        Object qtzdObj = paramMap.get("QTZD");
        // 其他诊断
        String qtzd = "";
        if (StringUtils.isNotNull(qtzdObj)) {
            qtzd = String.valueOf(qtzdObj);
        }
        List<String> diagCodes = new ArrayList<>();
        List<String> qtzdCodes = new ArrayList<>();
        for (int i = 0; i < 30; i++) {
            String key = "JBDM" + i;
            if (paramMap.containsKey(key)) {
                Object obj = paramMap.get(key);
                if (StringUtils.isNotNull(obj)) {
                    String value = String.valueOf(obj);
                    if (StringUtils.isNotEmpty(value)) {
                        qtzdCodes.add(value);
                    }
                }
            }
        }
        diagCodes.add(jbdm);
        // 主要诊断要求关键亚目码在主要诊断上。
        if (!majorDiag) {
            if (StringUtils.isNotEmpty(qtzd)) {
                diagCodes.add(qtzd);
            }
            diagCodes.addAll(qtzdCodes);
        }
        boolean majorSubCodeFlag = this.checkMajorSubCodeItem(ruleDict, paramMap, diagCodes);
        if (!majorSubCodeFlag) {
            return null;
        }
        // 其他诊断/其他条件 判断其他编码和主要诊断编码，加上其他条件。
        diagCodes = new ArrayList<>();
        diagCodes.add(jbdm);
        if (StringUtils.isNotEmpty(qtzd)) {
            diagCodes.add(qtzd);
        }
        diagCodes.addAll(qtzdCodes);
        boolean otherDiagFlag = this.checkVerifOtherDiag(ruleDict, paramMap, diagCodes);
        if (!otherDiagFlag) {
            return null;
        }
        boolean operCodeFlag = this.checkVerifOperCode(ruleDict, paramMap);
        VerifCodeBatchDetail detail = null;
        if (operCodeFlag) {
            // 记录校验结果
            detail = new VerifCodeBatchDetail();
            detail.setVerifCodeBatchId(codeBatch.getVerifCodeBatchId());
            detail.setMainDiagCode(jbdm);
            detail.setTipsMsg(ruleDict.getTipsMsg());
            detail.setVerifWrongName(ruleDict.getVerifWrongName());
            detail.setVerifWrongType(ruleDict.getVerifWrongType());
            detail.setShowSort(ruleDict.getShowSort());
            detail.setVerifValue(jbdm);
            if (paramMap.containsKey("operCode")) {
                String operCode = String.valueOf(paramMap.get("operCode"));
                detail.setOperCode(operCode);
            }
            if (paramMap.containsKey("objId")) {
                String objId = String.valueOf(paramMap.get("objId"));
                detail.setObjId(objId);
            }
            if (paramMap.containsKey("objNbr")) {
                String objNbr = String.valueOf(paramMap.get("objNbr"));
                detail.setObjNbr(objNbr);
            }
            if (paramMap.containsKey("objOtherId")) {
                String objOtherId = String.valueOf(paramMap.get("objOtherId"));
                detail.setObjOtherId(objOtherId);
            }
            if (paramMap.containsKey("objOtherNbr")) {
                String objOtherNbr = String.valueOf(paramMap.get("objOtherNbr"));
                detail.setObjOtherNbr(objOtherNbr);
            }
            if (paramMap.containsKey("JBDM")) {
                detail.setVerifValue(jbdm);
            }
            detail.setVerifCodeRuleDictId(ruleDict.getVerifCodeRuleDictId());
            detail.setStatusCd(1000);
            detail.setCreateDate(new Date());
            detail.setUpdateDate(new Date());
            detail.setStatusDate(new Date());
            detail.setCreateStaff(BusiConstants.COMMON_STAFF_ID);
            detail.setUpdateStaff(BusiConstants.COMMON_STAFF_ID);
            verifCodeBatchDetailDao.insertVerifCodeBatchDetail(detail);
        }
        return detail;
    }

    /**
     * 校验关键亚目码
     *
     * @param ruleDict
     * @param paramMap
     * @param diagCodes
     * @return
     */
    private boolean checkMajorSubCodeItem(VerifCodeRuleDict ruleDict, Map<String, Object> paramMap, List<String> diagCodes) {
        Boolean result = true;
        String majorSubCodeItemType = ruleDict.getMajorSubCodeItemType();
        String majorSubCodeItem = ruleDict.getMajorSubCodeItem();
        // 根据 关键亚目码类型 进行匹配 校验
        if ("A0000".equalsIgnoreCase(majorSubCodeItemType)) {
            return result;
        } else if ("A1000".equalsIgnoreCase(majorSubCodeItemType)) {
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.length() >= 5) {
                    String checkVal = checkDiagCode.substring(0, 5);
                    if (checkVal.equalsIgnoreCase(majorSubCodeItem)) {
                        checkFlag = true;
                    }
                } else {
                    if (checkDiagCode.contains(majorSubCodeItem)) {
                        checkFlag = true;
                    }
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A1100".equalsIgnoreCase(majorSubCodeItemType)) {
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 3);
                if (checkVal.equalsIgnoreCase(majorSubCodeItem)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A1200".equalsIgnoreCase(majorSubCodeItemType) || "A1300".equalsIgnoreCase(majorSubCodeItemType)) {
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode;
                if (checkVal.equalsIgnoreCase(majorSubCodeItem)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2000".equalsIgnoreCase(majorSubCodeItemType)) {
            // P
            boolean checkFlag = false;
            List<String> checkList = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 1);
                if (checkVal.equalsIgnoreCase(majorSubCodeItem)) {
                    checkList.add(checkDiagCode);
                }
            }
            if (checkList.size() > 0) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B1000".equalsIgnoreCase(majorSubCodeItemType)) {
            // 存在两个C部位
            boolean checkFlag = false;
            List<String> checkList = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 1);
                if (checkVal.equalsIgnoreCase(majorSubCodeItem)) {
                    checkList.add(checkDiagCode);
                }
            }
            if (checkList.size() > 1) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B2000".equals(majorSubCodeItemType) || "B2100".equals(majorSubCodeItemType)
                || "B2200".equals(majorSubCodeItemType)) {
            // 多个I65存在 类似
            boolean checkFlag = false;
            List<String> checkList = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains(majorSubCodeItem)) {
                    checkList.add(checkDiagCode);
                }
            }
            if (checkList.size() > 1) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3000".equalsIgnoreCase(majorSubCodeItemType)) {
            // N13.0/1/2/3/4/5
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("/");
            List tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 5);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3100".equalsIgnoreCase(majorSubCodeItemType)) {
            // J44.8-J44.9
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("-");
            List tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 5);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3200".equalsIgnoreCase(majorSubCodeItemType)) {
            // J30.1-J30.4 等同于 J30.1/J30.2/J30.3/J30.4
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("/");
            List tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 5);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3300".equalsIgnoreCase(majorSubCodeItemType)) {
            // Z80-Z99 ， Z80和Z99 区间
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("-");
            Integer end = Integer.valueOf(split[1].substring(1, 3));
            Integer start = Integer.valueOf(split[0].substring(1, 3));
            int size = end - start + 3;
            String prefix = split[0].substring(0, 1);
            List<String> tarList = new ArrayList(size);
            for (int i = start; i <= end; i++) {
                String value = prefix + i;
                tarList.add(value);
            }
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 3);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3400".equalsIgnoreCase(majorSubCodeItemType)) {
            // B90,B91,B92,B94
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split(",");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 3);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3500".equalsIgnoreCase(majorSubCodeItemType)) {
            // E10/11/12/13/14.0-8和9 等同于 E10/E11/E12/E13/E14
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 3);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3600".equalsIgnoreCase(majorSubCodeItemType)) {
            // C00-C13 存在2个及以上的
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("-");
            String startDiag = split[0];
            String endDiag = split[1];
            List<String> tarList = new ArrayList<>(30);
            List<String> checkOutDiagCodes = new ArrayList<>();
            this.getAllSeqencingDiagCodes(startDiag, endDiag, tarList);
            for (String checkDiagCode : diagCodes) {
                String prefixNd = checkDiagCode.substring(0, 3);
                if (tarList.contains(prefixNd)) {
                    checkOutDiagCodes.add(checkDiagCode);
                }
            }
            if (checkOutDiagCodes.size() >= 2) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3900".equalsIgnoreCase(majorSubCodeItemType)) {
            // E11.0/E11.1/E11.2/E11.3/E11.4/E11.5/E11.6存在2个及以上的
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("/");
            List<String> list = Arrays.asList(split);
            List<String> checkOutDiagCodes = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                String prefixNd = checkDiagCode.substring(0, 5);
                if (list.contains(prefixNd)) {
                    checkOutDiagCodes.add(checkDiagCode);
                }
            }
            if (checkOutDiagCodes.size() >= 2) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B4100".equalsIgnoreCase(majorSubCodeItemType)) {
            // I51.9/I50.9 存在
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("/");
            List<String> list = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                for (String tar : list) {
                    if (checkDiagCode.contains(tar)) {
                        checkFlag = true;
                    }
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C1000".equalsIgnoreCase(majorSubCodeItemType)) {
            // 不是国家临床版的编码/医保版的编码
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                MedIaaaDxDict qryDxDict = new MedIaaaDxDict();
                qryDxDict.setDiagCode(checkDiagCode);
                List<MedIaaaDxDict> medIaaaDxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(qryDxDict);
                if (ListUtil.isListEmpty(medIaaaDxDicts)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C2000".equalsIgnoreCase(majorSubCodeItemType)) {
            // 无N70.1或Z30.2
            boolean checkFlag = true;
            String[] split = majorSubCodeItem.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 5);
                if (tarList.contains(checkVal)) {
                    checkFlag = false;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C3000".equalsIgnoreCase(majorSubCodeItemType)) {
            // *编码  包含有带*的诊断编码
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains("*")) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C3100".equalsIgnoreCase(majorSubCodeItemType)) {
            // **术后
            boolean checkFlag = false;
            Set<MedIaaaDxDict> checkSet = new HashSet<>();
            Map<String, Object> qryDxDict = new HashMap<>();
            qryDxDict.put("diagCodes", diagCodes);
            List<MedIaaaDxDict> medIaaaDxDicts = medIaaaDxDictDao.selectMedIaaaDxDictListByMap(qryDxDict);
            if (!ListUtil.isListEmpty(medIaaaDxDicts)) {
                for (MedIaaaDxDict dxDict : medIaaaDxDicts) {
                    if (dxDict.getDiagName().endsWith("术后")) {
                        checkSet.add(dxDict);
                    }
                }
            }
            if (checkSet != null && checkSet.size() > 0) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C4000".equalsIgnoreCase(majorSubCodeItemType)) {
            // 病理形态学编码
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                MedIaaaDxDict qryDxDict = new MedIaaaDxDict();
                qryDxDict.setDiagCode(checkDiagCode);
                qryDxDict.setCodeType(BusiConstants.CODE_TYPE_9000);
                List<MedIaaaDxDict> medIaaaDxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(qryDxDict);
                if (!ListUtil.isListEmpty(medIaaaDxDicts)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C5000".equalsIgnoreCase(majorSubCodeItemType)) {
            // 无I44/I45/I46/I47/I48/I49
            boolean checkFlag = true;
            String[] split = majorSubCodeItem.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 3);
                if (tarList.contains(checkVal)) {
                    checkFlag = false;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("D1000".equalsIgnoreCase(majorSubCodeItemType)) {
            // 入院病情为4
            Object rybqObj = paramMap.get("RYBQ");
            String rybq = String.valueOf(rybqObj);
            boolean checkFlag = false;
            if ("4".equals(rybq)) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("D2000".equalsIgnoreCase(majorSubCodeItemType)) {
            // I27.900/I25.103/I49.900/I67.800x004/E14.900x001/I24.901(国家临床版） 是指的的全值匹配
            boolean checkFlag = false;
            String[] split = majorSubCodeItem.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                for (String checkVal : tarList) {
                    if (checkDiagCode.contains(checkVal)) {
                        checkFlag = true;
                    }
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("D3000".equalsIgnoreCase(majorSubCodeItemType)) {
            // 非诊断码清单（医保转码后）判断诊断编码在非主要诊断编码列表
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                MedIaaaDxDict qryDxDict = new MedIaaaDxDict();
                qryDxDict.setDiagCode(checkDiagCode);
                qryDxDict.setDataVersion(BusiConstants.DATA_VERSION_LC_20);
                qryDxDict.setCodeType(BusiConstants.CODE_TYPE_8000);
                List<MedIaaaDxDict> medIaaaDxDicts = medIaaaDxDictDao.selectMedIaaaDxDictList(qryDxDict);
                if (!ListUtil.isListEmpty(medIaaaDxDicts)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        }
        return result;
    }

    /**
     * 校验 其他诊断/其他条件
     *
     * @param ruleDict
     * @param paramMap
     * @param diagCodes
     * @return
     */
    private boolean checkVerifOtherDiag(VerifCodeRuleDict ruleDict, Map<String, Object> paramMap, List<String> diagCodes) {
        // 校验结果
        Boolean result = true;
        String verifOtherDiagType = ruleDict.getVerifOtherDiagType();
        String verifOtherDiag = ruleDict.getVerifOtherDiag();
        String verifOtherDiagRel = ruleDict.getVerifOtherDiagRel();
        // 入院科室
        Object imdeptCodeObj = paramMap.get("imdeptCode");
        String imdeptCode = String.valueOf(imdeptCodeObj);
        // 出院科室
        Object deptCodeObj = paramMap.get("deptCode");
        String deptCode = String.valueOf(deptCodeObj);
        if ("A0000".equals(verifOtherDiagType)) {
            // 不做校验直接过
            return result;
        } else if ("A1000".equals(verifOtherDiagType)) {
            // C 单个值，1个字符
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains(verifOtherDiag)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A1100".equals(verifOtherDiagType)) {
            // Z37 单个值，3个字符
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains(verifOtherDiag)) {
                    checkFlag = true;
                }
            }
//            for (String checkDiagCode : diagCodes) {
//                String checkVal = checkDiagCode.substring(0, 3);
//                if (checkVal.equalsIgnoreCase(verifOtherDiag)) {
//                    checkFlag = true;
//                }
//            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A1200".equals(verifOtherDiagType)) {
            // I11.9 单个值，4个字符
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains(verifOtherDiag)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A1210".equals(verifOtherDiagType)) {
            // N18.9(不包含N18.900/N18.900x001/N18.900x003/N18.900x013）
            String remark = ruleDict.getRemark();
            String[] split = remark.split("/");
            List<String> notDiagCodes = Arrays.asList(split);
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains(verifOtherDiag)) {
                    checkFlag = true;
                }
            }
            if (checkFlag) {
                for (String checkDiagCode : diagCodes) {
                    for (String tar : notDiagCodes) {
                        if (checkDiagCode.contains(tar.trim())) {
                            checkFlag = false;
                        }
                    }
                }
            }
            if (!checkFlag) {
                return false;
            }

        } else if ("A1300".equals(verifOtherDiagType)) {
            // N13.504 单个值，全值匹配
            boolean checkFlag = false;
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains(verifOtherDiag)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2000".equals(verifOtherDiagType)) {
            // C或D 多个值，1个字符 修改为 C/D
            boolean checkFlag = false;
            String[] split = verifOtherDiag.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 1);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2100".equals(verifOtherDiagType)) {
            // 多个值，4个字符
            boolean checkFlag = false;
            String[] split = verifOtherDiag.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 5);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2110".equals(verifOtherDiagType)) {
            // 多个值，值匹配
            boolean checkFlag = false;
            String[] split = verifOtherDiag.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                for (String tar : tarList) {
                    if (checkDiagCode.contains(tar.trim())) {
                        checkFlag = true;
                    }
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2200".equals(verifOtherDiagType)) {
            // 多个值，3个字符
            boolean checkFlag = false;
            String[] split = verifOtherDiag.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 3);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2300".equals(verifOtherDiagType)) {
            //S20.0-S29.8存在 多个值，4个字符,连续
            boolean checkFlag = false;
            String[] split = verifOtherDiag.split("-");
            List<String> tarList = new ArrayList<>(100);
            Integer start = Integer.valueOf(split[0].substring(1, 3));
            Integer end = Integer.valueOf(split[1].substring(1, 3));
            String str = split[1].substring(0, 1);
            for (int i = start; i <= end; i++) {
                for (int j = 0; j <= 9; j++) {
                    String value = str + i + "." + j;
                    tarList.add(value);
                }
            }
            if (StringUtils.isNotEmpty(verifOtherDiagRel)) {
                String[] split1 = verifOtherDiagRel.split("-");
                List<String> removeList = Arrays.asList(split1);
                for (String removeStr : removeList) {
                    if (tarList.contains(removeStr)) {
                        tarList.remove(removeStr);
                    }
                }
            }
            tarList.remove("S29.9");
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 5);
                if (tarList.contains(checkVal)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2400".equals(verifOtherDiagType)) {
            //C或D00-D48存在 多个值，4个字符,连续
            boolean checkFlag = false;
            String[] split = verifOtherDiag.split(",");
            List<String> contiStrs = new ArrayList<>();
            List<String> prefixList = new ArrayList<>();
            for (int i = 0; i < split.length; i++) {
                String s = split[i].trim();
                if (s.contains("-")) {
                    contiStrs.add(s);
                } else {
                    prefixList.add(s);
                }
            }
            List<String> tarList = new ArrayList<>(60);
            for (String contiStr : contiStrs) {
                String[] diagCodeSplit = contiStr.split("-");
                String startDiag = diagCodeSplit[0];
                String endDiag = diagCodeSplit[1];
                this.getAllSeqencingDiagCodes(startDiag, endDiag, tarList);
            }
            for (String checkDiagCode : diagCodes) {
                String prefix = checkDiagCode.substring(0, 1);
                String prefixNd = checkDiagCode.substring(0, 3);
                if (prefixList.contains(prefix) || tarList.contains(prefixNd)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A3000".equals(verifOtherDiagType)) {
            // I11.9和I50.9同时存在
            boolean checkFlag = false;
            String[] split = verifOtherDiag.split("-");
            List<String> tarList = Arrays.asList(split);
            Set<String> tarSet = new HashSet<>();
            for (String s : tarList) {
                tarSet.add(s.trim());
            }
            for (String checkDiagCode : diagCodes) {
                String prefix = checkDiagCode.substring(0, 5);
                if (tarList.contains(prefix)) {
                    tarSet.remove(prefix);
                }
            }
            if (tarSet.size() == 0) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A4000".equals(verifOtherDiagType)) {
            // 存在两个及以上
            boolean checkFlag = false;
            String majorSubCodeItem = ruleDict.getMajorSubCodeItem().trim();
            Set<String> checkSet = new HashSet<>();
            Map<String, Object> qryDxDict = new HashMap<>();
            qryDxDict.put("diagCodes", diagCodes);
            List<String> codeTypes = new ArrayList<>();
            codeTypes.add(BusiConstants.CODE_TYPE_1000);
            codeTypes.add(BusiConstants.CODE_TYPE_3000);
            codeTypes.add(BusiConstants.CODE_TYPE_4000);
            codeTypes.add(BusiConstants.CODE_TYPE_5000);
            qryDxDict.put("codeTypes", codeTypes);
            List<MedIaaaDxDict> medIaaaDxDicts = medIaaaDxDictDao.selectMedIaaaDxDictListByMap(qryDxDict);
            if (!ListUtil.isListEmpty(medIaaaDxDicts)) {
                for (MedIaaaDxDict dxDict : medIaaaDxDicts) {
                    String diagCode = dxDict.getDiagCode();
                    if (StringUtils.isNotEmpty(diagCode) && diagCode.contains(majorSubCodeItem)) {
                        checkSet.add(diagCode);
                    }
                }
            }
            if (checkSet != null && checkSet.size() > 1) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B1000".equals(verifOtherDiagType)) {
            // 没有单个值,4个字符
            boolean checkFlag = true;
            List<String> checkList = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains(verifOtherDiag)) {
                    checkList.add(checkDiagCode);
                }
            }
            if (!ListUtil.isListEmpty(checkList)) {
                checkFlag = false;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B2000".equals(verifOtherDiagType)) {
            // 没有多个值，区间值， 无T31-T32
            boolean checkFlag = true;
            String[] split = verifOtherDiag.split("-");
            Integer end = Integer.valueOf(split[1].substring(1, 3));
            Integer start = Integer.valueOf(split[0].substring(1, 3));
            String prefix = split[0].substring(0, 1);
            int size = end - start + 3;
            List<String> tarList = new ArrayList(size);
            for (int i = start; i <= end; i++) {
                String value = prefix + i;
                tarList.add(value);
            }
            List<String> checkList = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 3);
                if (tarList.contains(checkVal)) {
                    checkList.add(checkDiagCode);
                }
            }
            if (!ListUtil.isListEmpty(checkList)) {
                checkFlag = false;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B3000".equals(verifOtherDiagType)) {
            // 无其他E码
            boolean checkFlag = true;
            List<String> checkList = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                if (checkDiagCode.contains("E")) {
                    checkList.add(checkDiagCode);
                }
            }
            if (!ListUtil.isListEmpty(checkList) && checkList.size() > 1) {
                checkFlag = false;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B4000".equals(verifOtherDiagType)) {
            // 无肿瘤编码 TODO 待确认 是否是 M码和C码
            boolean checkFlag = true;
            Map<String, Object> qryDxDict = new HashMap<>();
            qryDxDict.put("diagCodes", diagCodes);
            qryDxDict.put("codeType", BusiConstants.CODE_TYPE_9000);
            List<MedIaaaDxDict> medIaaaDxDicts = medIaaaDxDictDao.selectMedIaaaDxDictListByMap(qryDxDict);
            if (!ListUtil.isListEmpty(medIaaaDxDicts)) {
                checkFlag = false;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B4100".equals(verifOtherDiagType)) {
            // Z85或原发肿瘤,原发肿瘤 C00－C75
            boolean checkFlag = false;
            List<String> tarList = new ArrayList<>(90);
            for (int i = 0; i <= 75; i++) {
                String value = "C";
                if (i < 10) {
                    value = value + "0" + i;
                } else {
                    value = value + i;
                }
                tarList.add(value);
            }
            tarList.add("Z85");
            List<String> checkList = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 3);
                if (tarList.contains(checkVal)) {
                    checkList.add(checkDiagCode);
                }
            }
            if (ListUtil.isListEmpty(checkList)) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B5000".equals(verifOtherDiagType)) {
            // I21/I20.0不存在 多个值，不存在，目标值的位数不定
            boolean checkFlag = true;
            String[] split = verifOtherDiag.split("/");
            List<String> tarList = Arrays.asList(split);
            List<String> checkList = new ArrayList<>();
            for (String checkDiagCode : diagCodes) {
                String checkVal = checkDiagCode.substring(0, 4);
                for (String tarVal : tarList) {
                    if (checkVal.contains(tarVal)) {
                        checkList.add(checkDiagCode);
                    }
                }
            }
            if (!ListUtil.isListEmpty(checkList)) {
                checkFlag = false;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C1000".equals(verifOtherDiagType) || "C1100".equals(verifOtherDiagType)) {
            // 产科病人 0502 入院科室或出院科室之一是产科专业  流产病人 0503 入院科室或出院科室之一是产科专业
            boolean checkFlag = false;
            String[] split = verifOtherDiag.split("/");
            List<String> tarList = Arrays.asList(split);
            for (String code : tarList) {
                if (imdeptCode.contains(code) || deptCode.contains(code)) {
                    checkFlag = true;
                }
                if (imdeptCode.equalsIgnoreCase(code) || deptCode.equalsIgnoreCase(code)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C1200".equals(verifOtherDiagType)) {
            // 新生儿 新生儿年龄或新生儿体重 之一存在
            boolean checkFlag = false;
            Object newBornWeightObj = paramMap.get("newBornWeight");
            Object newBornDay = paramMap.get("newBornDay");
            if (StringUtils.isNull(newBornWeightObj) && StringUtils.isNull(newBornDay)) {
                checkFlag = false;
            }
            if (verifOtherDiag.equals(imdeptCode)) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C2000".equals(verifOtherDiagType)) {
            // 入院病情为4
            Object rybqObj = paramMap.get("RYBQ");
            String rybq = String.valueOf(rybqObj);
            boolean checkFlag = false;
            if (verifOtherDiag.equals(rybq)) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C2100".equals(verifOtherDiagType)) {
            // 入院病情为不为4
            Object rybqObj = paramMap.get("RYBQ");
            String rybq = String.valueOf(rybqObj);
            boolean checkFlag = false;
            if (!verifOtherDiag.equals(rybq)) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C3000".equals(verifOtherDiagType)) {
            // 死亡 入院病情不能是4
            Object rybqObj = paramMap.get("RYBQ");
            String rybq = String.valueOf(rybqObj);
            boolean checkFlag = false;
            if (verifOtherDiag.equals(rybq)) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C4000".equals(verifOtherDiagType)) {
            // 儿童 年龄小于14
            boolean checkFlag = true;
            Object ageObj = paramMap.get("age");
            Integer age = Integer.valueOf(String.valueOf(ageObj));
            Integer tarAge = Integer.valueOf(verifOtherDiag);
            if (age < tarAge) {
                checkFlag = false;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C5000".equals(verifOtherDiagType)) {
            // 15岁以下
            boolean checkFlag = true;
            Object ageObj = paramMap.get("age");
            Integer age = Integer.valueOf(String.valueOf(ageObj));
            Integer tarAge = Integer.valueOf(verifOtherDiag);
            if (age < tarAge) {
                checkFlag = false;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("C6000".equals(verifOtherDiagType)) {
            // 有新生儿体重
            boolean checkFlag = true;
            Object newBornWeightObj = paramMap.get("newBornWeight");
            if (StringUtils.isNull(newBornWeightObj)) {
                checkFlag = false;
            } else {
                String newBornWeight = String.valueOf(newBornWeightObj);
                if (!StringUtils.isNotEmpty(newBornWeight)) {
                    checkFlag = false;
                }
            }
            if (!checkFlag) {
                return false;
            }
        }
        return result;
    }

    /**
     * 校验手术编码
     *
     * @param ruleDict
     * @param paramMap
     * @return
     */
    private boolean checkVerifOperCode(VerifCodeRuleDict ruleDict, Map<String, Object> paramMap) {
        // 校验手术
        Boolean result = true;
        String verifOperCodeType = ruleDict.getVerifOperCodeType();
        String verifOperCode = ruleDict.getVerifOperCode();
        String verifOperCodeRel = ruleDict.getVerifOperCodeRel();
        Object operCodeObj = paramMap.get("operCode");
        String operCode = String.valueOf(operCodeObj);
        List<String> checkOperCodes = new ArrayList<>();
        checkOperCodes.add(operCode);
        if (paramMap.containsKey("otherOperCode")) {
            Object otherOperCodeObj = paramMap.get("otherOperCode");
            if (StringUtils.isNotNull(otherOperCodeObj)) {
                String otherOperCode = String.valueOf(otherOperCodeObj);
                if (StringUtils.isNotEmpty(otherOperCode)) {
                    checkOperCodes.add(otherOperCode);
                }
            }
        }
        for (int i = 1; i < 31; i++) {
            String key = "otherOperCode" + i;
            if (paramMap.containsKey(key)) {
                String value = String.valueOf(paramMap.get(key));
                if (StringUtils.isNotEmpty(value)) {
                    checkOperCodes.add(value);
                }
            }
        }
        if ("A0000".equals(verifOperCodeType)) {
            // 不校验
            return result;
        } else if ("A1000".equals(verifOperCodeType)) {
            // 校验 单个手术
            boolean checkFlag = false;
            for (String cOperCode : checkOperCodes) {
                if (cOperCode.contains(verifOperCode)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                // 不满足条件 直接返回
                return false;
            }
        } else if ("A2000".equals(verifOperCodeType)) {
            // 单个手术，4个字符
            boolean checkFlag = false;
            for (String cOperCode : checkOperCodes) {
                if (cOperCode.contains(verifOperCode)) {
                    checkFlag = true;
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2200".equals(verifOperCodeType)) {
            // 多个值，
            boolean checkFlag = false;
            String[] split = verifOperCode.split("/");
            List<String> tarOperCodes = Arrays.asList(split);
            for (String code : checkOperCodes) {
                for (String tarCode : tarOperCodes) {
                    if (code.startsWith(tarCode.trim())) {
                        checkFlag = true;
                    }
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A2300".equals(verifOperCodeType)) {
            // 多个手术，连续值
            boolean checkFlag = false;
            String[] split = verifOperCode.split("-");
            int start = Integer.valueOf(split[0]);
            int end = Integer.valueOf(split[1]);
            List<String> tarList = new ArrayList<>();
            for (int i = start; i <= end; i++) {
                String tar = i + "";
                tarList.add(tar);
            }
            for (String code : checkOperCodes) {
                for (String tarCode : tarList) {
                    if (code.startsWith(tarCode.trim())) {
                        checkFlag = true;
                    }
                }
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A9000".equals(verifOperCodeType)) {
            // 有手术
            boolean checkFlag = false;
            if (!ListUtil.isListEmpty(checkOperCodes)) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("A9100".equals(verifOperCodeType)) {
            // 有手术及操作
            boolean checkFlag = false;
            if (!ListUtil.isListEmpty(checkOperCodes)) {
                checkFlag = true;
            }
            if (!checkFlag) {
                return false;
            }
        } else if ("B9000".equals(verifOperCodeType)) {
            // 无手术
            if (!ListUtil.isListEmpty(checkOperCodes)) {
                return false;
            }
        }
        return result;
    }

    @Override
    public VerifCodeBatch saveVerifCodeBatchMulti(Long homePageId, Integer type) {
        Map<String, Object> verifCodeMap = saveTranPojoToVerifCodeMap(homePageId);
        VerifCodeBatch verifCodeBatch = saveVerifCodeForMap(verifCodeMap, type);
        return verifCodeBatch;
    }

    @Override
    @Transactional
    public VerifCodeBatch saveVerifCodeBatchMultiAndDumpOld(Long homePageId, Integer type) {
        Map<String, Object> verifCodeMap = saveTranPojoToVerifCodeMap(homePageId);
        VerifCodeBatch verifCodeBatch = saveVerifCodeForMap(verifCodeMap, type);
        VerifCodeBatch qryBatch = new VerifCodeBatch();
        qryBatch.setObjId(verifCodeBatch.getObjId());
        qryBatch.setObjNbr(verifCodeBatch.getObjNbr());
        qryBatch.setObjOtherId(verifCodeBatch.getObjOtherId());
        qryBatch.setObjOtherNbr(verifCodeBatch.getObjOtherNbr());
        List<VerifCodeBatch> verifBatches = verifCodeBatchDao.selectVerifCodeBatchList(qryBatch);
        if (!ListUtil.isListEmpty(verifBatches)) {
            for (VerifCodeBatch batch : verifBatches) {
                if (batch.getVerifCodeBatchId().equals(verifCodeBatch.getVerifCodeBatchId())) {
                    continue;
                }
                VerifCodeBatchHis batchHis = new VerifCodeBatchHis();
                BeanUtils.copyProperties(batch, batchHis);
                batchHis.setDumpDate(new Date());
                batchHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                int i = verifCodeBatchHisDao.insertVerifCodeBatchHis(batchHis);
                if (i > 0) {
                    verifCodeBatchDao.deleteVerifCodeBatchByVerifCodeBatchId(batch.getVerifCodeBatchId());
                    VerifCodeBatchDetail qryDet = new VerifCodeBatchDetail();
                    qryDet.setVerifCodeBatchId(batchHis.getVerifCodeBatchId());
                    List<VerifCodeBatchDetail> verifBatchDetails = verifCodeBatchDetailDao.selectVerifCodeBatchDetailList(qryDet);
                    if (!ListUtil.isListEmpty(verifBatchDetails)) {
                        for (VerifCodeBatchDetail detail : verifBatchDetails) {
                            VerifCodeBatchDetailHis detailHis = new VerifCodeBatchDetailHis();
                            BeanUtils.copyProperties(detail, detailHis);
                            detailHis.setDumpDate(new Date());
                            detailHis.setDumpStaff(BusiConstants.COMMON_STAFF_ID);
                            int j = verifCodeBatchDetailHisDao.insertVerifCodeBatchDetailHis(detailHis);
                            if (j > 0) {
                                verifCodeBatchDetailDao.deleteVerifCodeBatchDetailByVerifCodeBatchDetailId(detail.getVerifCodeBatchDetailId());
                            }
                        }
                    }
                }
            }
        }
        return verifCodeBatch;
    }

    @Override
    @Transactional(propagation = Propagation.REQUIRED)
    public String saveVerifType(Long homePageId, Integer type) {
        String homePageIdStr = String.valueOf(homePageId);
        List<String> result = new ArrayList<>();
        //获取三种质控结果
        VerifBatch queryVerifBatch = new VerifBatch();
        queryVerifBatch.setObjId(homePageIdStr);
        //MAIN_TIPS_MSG
        List<VerifBatch> verifBatches = verifBatchDao.selectVerifBatchList(queryVerifBatch);
        if (!ListUtil.isListEmpty(verifBatches)) {
            VerifBatch verifBatch = verifBatches.get(0);
            if (verifBatch.getMainTipsMsg() != null) {
                result.add("unCode");
            }
        }
        //
        VerifAuditBatch queryVerifAudit = new VerifAuditBatch();
        queryVerifAudit.setObjId(homePageIdStr);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchService.selectVerifAuditBatchList(queryVerifAudit);
        if (!ListUtil.isListEmpty(verifAuditBatches)) {
            VerifAuditBatch verifAuditBatch = verifAuditBatches.get(0);
            if (verifAuditBatch.getIsIllegal().equals(BusiConstants.IS_ILLEGAL_TRUE)) {
                if (BusiConstants.SYSTEM_HOMEPAGE.equals(type)) {
                    result.add("code");
                } else {
                    result.add("illegal");
                }
            }
        }
        //IS_ILLEGAL
        //MAIN_TIPS_MSG
        VerifCodeBatch queryVerifCode = new VerifCodeBatch();
        queryVerifCode.setObjId(homePageIdStr);
        List<VerifCodeBatch> verifCodeBatches = verifCodeBatchDao.selectVerifCodeBatchList(queryVerifCode);
        if (!ListUtil.isListEmpty(verifCodeBatches)) {
            VerifCodeBatch verifCodeBatch = verifCodeBatches.get(0);
            if (verifCodeBatch.getMainTipsMsg() != null) {
                if (!BusiConstants.SYSTEM_HOMEPAGE.equals(type)) {
                    result.add("code");
                }
            }
        }
        //计算分组类型编码

        String resultCodeStr = "0000";
        resultCodeStr = this.dealVerifTypeCode(result);
        //记录结果
        MedicalHomePageAttr queryHomeAttr = new MedicalHomePageAttr();
        queryHomeAttr.setMedicalHomePageId(homePageId);
        queryHomeAttr.setAttrId(20230822856l);
        List<MedicalHomePageAttr> medicalHomePageAttrs = medicalHomePageAttrService.selectMedicalHomePageAttrList(queryHomeAttr);
        if (!ListUtil.isListEmpty(medicalHomePageAttrs)) {
            MedicalHomePageAttr medicalHomePageAttr = medicalHomePageAttrs.get(0);
            medicalHomePageAttr.setAttrValue(resultCodeStr);
            medicalHomePageAttr.setAttrDesc(resultCodeStr);
            medicalHomePageAttrService.updateMedicalHomePageAttr(medicalHomePageAttr);
        } else {
            MedicalHomePageAttr homeAttr = new MedicalHomePageAttr();
            homeAttr.setMedicalHomePageId(homePageId);
            homeAttr.setAttrId(20230822856l);
            homeAttr.setAttrValue(resultCodeStr);
            homeAttr.setAttrDesc(resultCodeStr);
            CommonUtils.copyEntity(homeAttr);
            QueryMedical queryMedical = new QueryMedical();
            queryMedical.setAdmissionNo(homeAttr.getAdmissionNo());
            queryMedical.setProblemType(homeAttr.getAttrValue());
            queryMedicalService.updateQueryMedicalByAdmissionNo(queryMedical);
            medicalHomePageAttrService.insertMedicalHomePageAttr(homeAttr);
        }
        return resultCodeStr;
    }

    /*计算质控类型编码*/
    private String dealVerifTypeCode(List<String> result) {
        if (result.size() == 1) {
            if (result.contains("code")) {
                return "1000";
            } else if (result.contains("unCode")) {
                return "2000";
            } else if (result.contains("illegal")) {
                return "3000";
            }
        } else if (result.size() == 2) {
            if (result.contains("code") && result.contains("unCode")) {
                return "4000";
            } else if (result.contains("unCode") && result.contains("illegal")) {
                return "6000";
            } else if (result.contains("illegal") && result.contains("code")) {
                return "5000";
            }
        } else if (result.size() == 3) {
            return "7000";
        }
        return "0000";
    }
}

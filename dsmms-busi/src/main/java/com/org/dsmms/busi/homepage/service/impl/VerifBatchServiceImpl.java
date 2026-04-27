package com.org.dsmms.busi.homepage.service.impl;

import com.github.pagehelper.PageInfo;
import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.*;
import com.org.dsmms.busi.homepage.mapper.*;
import com.org.dsmms.busi.homepage.service.*;
import com.org.dsmms.busi.homepage.vo.*;
import com.org.dsmms.busi.settl.vo.SettleMentListOverVo;
import com.org.dsmms.busi.utils.DateUtils;
import com.org.dsmms.busi.utils.PageUtils;
import com.org.dsmms.common.core.domain.entity.SysDept;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.StringUtils;
import com.org.dsmms.system.service.ISysDeptService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.lang.annotation.ElementType;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 数据校验结果Service业务层处理
 *
 * @author Captain
 * @date 2022-11-17
 */
@Service
public class VerifBatchServiceImpl implements IVerifBatchService {
    @Autowired
    private VerifBatchMapper verifBatchMapper;
    @Autowired
    private VerifBatchHisMapper verifBatchHisMapper;
    @Autowired
    private IVerifBatchDetailService verifBatchDetailService;
    @Autowired
    private IVerifRuleMultiService verifRuleMultiService;
    @Autowired
    private ISysDeptService sysDeptService;
    @Autowired
    private MedicalHomePageMapper medicalHomePageMapper;
    @Autowired
    @Lazy
    private IMedicalHomePageService medicalHomePageService;
    @Autowired
    private IListOperationDetailService listOperationDetailService;
    @Autowired
    private VerifCodeBatchMapper verifCodeBatchMapper;
    @Autowired
    private VerifCodeBatchDetailMapper verifCodeBatchDetailMapper;
    @Autowired
    private VerifAuditBatchMapper verifAuditBatchMapper;

    /**
     * 查询数据校验结果
     *
     * @param verifBatchId 数据校验结果主键
     * @return 数据校验结果
     */
    @Override
    public VerifBatch selectVerifBatchByVerifBatchId(Long verifBatchId) {
        return verifBatchMapper.selectVerifBatchByVerifBatchId(verifBatchId);
    }

    /**
     * 查询数据校验结果列表
     *
     * @param verifBatch 数据校验结果
     * @return 数据校验结果
     */
    @Override
    public List<VerifBatch> selectVerifBatchList(VerifBatch verifBatch) {
        return verifBatchMapper.selectVerifBatchList(verifBatch);
    }

    /**
     * 新增数据校验结果
     *
     * @param verifBatch 数据校验结果
     * @return 结果
     */
    @Override
    public int insertVerifBatch(VerifBatch verifBatch) {
        return verifBatchMapper.insertVerifBatch(verifBatch);
    }

    /**
     * 修改数据校验结果
     *
     * @param verifBatch 数据校验结果
     * @return 结果
     */
    @Override
    public int updateVerifBatch(VerifBatch verifBatch) {
        return verifBatchMapper.updateVerifBatch(verifBatch);
    }

    /**
     * 批量删除数据校验结果
     *
     * @param verifBatchIds 需要删除的数据校验结果主键
     * @return 结果
     */
    @Override
    public int deleteVerifBatchByVerifBatchIds(String verifBatchIds) {
        return verifBatchMapper.deleteVerifBatchByVerifBatchIds(Convert.toStrArray(verifBatchIds));
    }

    /**
     * 删除数据校验结果信息
     *
     * @param verifBatchId 数据校验结果主键
     * @return 结果
     */
    @Override
    public int deleteVerifBatchByVerifBatchId(Long verifBatchId) {
        return verifBatchMapper.deleteVerifBatchByVerifBatchId(verifBatchId);
    }

    /**
     * 查询数据校验结果历史
     *
     * @param verifBatchHisId 数据校验结果历史主键
     * @return 数据校验结果历史
     */
    @Override
    public VerifBatchHis selectVerifBatchHisByVerifBatchHisId(Long verifBatchHisId) {
        return verifBatchHisMapper.selectVerifBatchHisByVerifBatchHisId(verifBatchHisId);
    }

    /**
     * 查询数据校验结果历史列表
     *
     * @param verifBatchHis 数据校验结果历史
     * @return 数据校验结果历史
     */
    @Override
    public List<VerifBatchHis> selectVerifBatchHisList(VerifBatchHis verifBatchHis) {
        return verifBatchHisMapper.selectVerifBatchHisList(verifBatchHis);
    }

    /**
     * 新增数据校验结果历史
     *
     * @param verifBatchHis 数据校验结果历史
     * @return 结果
     */
    @Override
    public int insertVerifBatchHis(VerifBatchHis verifBatchHis) {
        return verifBatchHisMapper.insertVerifBatchHis(verifBatchHis);
    }

    /**
     * 修改数据校验结果历史
     *
     * @param verifBatchHis 数据校验结果历史
     * @return 结果
     */
    @Override
    public int updateVerifBatchHis(VerifBatchHis verifBatchHis) {
        return verifBatchHisMapper.updateVerifBatchHis(verifBatchHis);
    }

    /**
     * 批量删除数据校验结果历史
     *
     * @param verifBatchHisIds 需要删除的数据校验结果历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifBatchHisByVerifBatchHisIds(String verifBatchHisIds) {
        return verifBatchHisMapper.deleteVerifBatchHisByVerifBatchHisIds(Convert.toStrArray(verifBatchHisIds));
    }

    /**
     * 删除数据校验结果历史信息
     *
     * @param verifBatchHisId 数据校验结果历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifBatchHisByVerifBatchHisId(Long verifBatchHisId) {
        return verifBatchHisMapper.deleteVerifBatchHisByVerifBatchHisId(verifBatchHisId);
    }

    @Override
    public void selectOverView(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String time) {
        VerifBatch verifBatch = new VerifBatch();
        if (StringUtils.isNotEmpty(time)) {
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = null;
            if (time.length() == 7) {
                simpleDateFormat = new SimpleDateFormat("yyyy-MM");
                verifBatch.setDateMouthStr(time);
            } else {
                simpleDateFormat = new SimpleDateFormat("yyyy");
                verifBatch.setDateYearStr(time);
            }
            try {
                date = simpleDateFormat.parse(time);
            } catch (ParseException e) {
                e.printStackTrace();
            }
            // verifBatch.setCreateDate(date);

        }
        List<VerifBatch> verifBatches = this.selectVerifBatchList(verifBatch);
        //添加质控总数
        settleMentListOverVo.setVerifTotalNumber((double) verifBatches.size());
        //定义质控出问题数量
        int verifProblemNumber = 0;
        for (VerifBatch v : verifBatches) {
            if (v.getStatusCd().equals(2000)) {
                verifProblemNumber++;
            }
        }
        //添加质控有问题数量
        settleMentListOverVo.setVerifProblemNumber((double) verifProblemNumber);
    }

    @Override
    public void deleteVerifBatchByObjOtherId(String admissionNo) {
        verifBatchMapper.deleteVerifBatchByObjOtherId(admissionNo);
    }

    @Override
    @Async("taskExecutor")
    public void dealVerifBatch(MedicalHomePage medicalHomePage) {
//        VerifBatch verifBatch = new VerifBatch();
//        verifBatch.setObjOtherId(medicalHomePage.getAdmissionNo());
//        List<VerifBatch> verifBatches = this.selectVerifBatchList(verifBatch);
//        if (verifBatches.size() > 0) {
//            verifBatchDetailService.deleteVerifBatchDetailByVerifBatchId(verifBatches.get(0).getVerifBatchId());
//            this.deleteVerifBatchByObjOtherId(medicalHomePage.getAdmissionNo());
//        }
        Integer statusCd = medicalHomePage.getStatusCd();
        if (BusiConstants.SYSTEM_HOMEPAGE.equals(statusCd)) {
            Map<String, Object> stringObjectMap = verifRuleMultiService.saveVerifBatchAndDumpOldHomepageUse(medicalHomePage.getMedicalHomePageId());
        } else {
            verifRuleMultiService.saveVerifBatchAndDumpOld(medicalHomePage.getMedicalHomePageId(), statusCd);
        }
        //verifRuleMultiService.saveVerifBatchAndDumpOld(medicalHomePage.getMedicalHomePageId(), medicalHomePage.getStatusCd());
    }

    @Override
    public VerifBatch isEmpty(String admissionNo, List<VerifBatch> verifBatches) {
        for (VerifBatch verifBatch : verifBatches) {
            if (verifBatch.getObjOtherId().equals(admissionNo)) {
                return verifBatch;
            }
        }
        return null;
    }

    @Override
    public HomepageVerifVo selectHomepageVerifVo(String deptId, String date, String type, String codeType) {
        HomepageVerifVo homepageVerifVo = new HomepageVerifVo();
        //导入基本信息
        MedicalHomePage medicalHomePage = new MedicalHomePage();
        //查询部门信息
        this.dealDateAndDeptName(medicalHomePage, deptId, date);
        List<MedicalHomePage> medicalHomePages = medicalHomePageMapper.selectMedicalHomePageListCompreUse(medicalHomePage);
        homepageVerifVo.setMedicalRecordNumber(medicalHomePages.size());
        List<VerifBatch> verifBatches = verifBatchMapper.selectVerifBatchList(new VerifBatch());
        this.dealHomepageVerifVo(medicalHomePages, verifBatches, homepageVerifVo);
        //处理占比同比
        homepageVerifVo.setCodeMedicalRecordNumberProportion(homepageVerifVo.getCodeMedicalRecordNumber().divide(new BigDecimal(homepageVerifVo.getMedicalRecordNumber()), 4, BigDecimal.ROUND_UP));
        homepageVerifVo.setUnCodeMedicalRecordNumberProportion(homepageVerifVo.getUnCodeMedicalRecordNumber().divide(new BigDecimal(homepageVerifVo.getMedicalRecordNumber()), 4, BigDecimal.ROUND_UP));
        for (HomepageVerifDetailVo homepageVerifDetailVo : homepageVerifVo.getHomepageVerifDetailVos()) {
            homepageVerifDetailVo.setCodeMedicalRecordNumberProportion(homepageVerifDetailVo.getCodeMedicalRecordNumber().divide(new BigDecimal(homepageVerifDetailVo.getMedicalRecordNumber()), 4, BigDecimal.ROUND_UP));
            homepageVerifDetailVo.setUnCodeMedicalRecordNumberProportion(homepageVerifDetailVo.getUnCodeMedicalRecordNumber().divide(new BigDecimal(homepageVerifDetailVo.getMedicalRecordNumber()), 4, BigDecimal.ROUND_UP));
        }
        for (HomepageCodeVerifDeptVo homepageCodeVerifDeptVo : homepageVerifVo.getHomepageCodeVerifDeptVos()) {
            homepageCodeVerifDeptVo.setProblemProportion(new BigDecimal(homepageCodeVerifDeptVo.getProblemNumber()).divide(new BigDecimal(homepageVerifVo.getMedicalRecordNumber()), 4, BigDecimal.ROUND_UP));
        }
        for (HomepageCodeVerifDeptVo homepageCodeVerifDeptVo : homepageVerifVo.getHomepageUnCodeVerifDeptVos()) {
            homepageCodeVerifDeptVo.setProblemProportion(new BigDecimal(homepageCodeVerifDeptVo.getProblemNumber()).divide(new BigDecimal(homepageVerifVo.getMedicalRecordNumber()), 4, BigDecimal.ROUND_UP));
        }
        return homepageVerifVo;
    }

    @Override
    public PageInfo<HomepageVerifDetailVo> selectHomepageVerifDetailVo(String deptId, String date, Integer pageIndex, Integer pageSize) {
        //导入基本信息
        MedicalHomePage medicalHomePageQuery = new MedicalHomePage();
        this.dealDateAndDeptName(medicalHomePageQuery, deptId, date);
        List<MedicalHomePage> medicalHomePages = medicalHomePageMapper.selectMedicalHomePageVerifCodeVerifList(medicalHomePageQuery);
        Map<String, HomepageVerifDetailVo> map = new HashMap<>();
        Map<String, Integer> totalMap = new HashMap<>();
        totalMap.put("codeNumber", 0);
        totalMap.put("unCodeNumber", 0);
        if (medicalHomePages.size() == 0) {
            throw new RuntimeException("未识别到病例数据");
        }
        for (MedicalHomePage medicalHomePage : medicalHomePages) {
            //todo 获取编码非编码
            // Map<String, Boolean> codeUnCode = verifBatchDetailService.judgeCodeUnCode(unCodes, codes, medicalHomePage.getAdmissionNo());
            //问题病案汇总表和总统计处理
            if (map.get(medicalHomePage.getDeptCode()) != null) {
                HomepageVerifDetailVo homepageVerifDetailVo = map.get(medicalHomePage.getDeptCode());
                homepageVerifDetailVo.setMedicalRecordNumber(homepageVerifDetailVo.getMedicalRecordNumber() + 1);
                if (medicalHomePage.getVerifAuditBatchSQL() != null) {
                    if (BusiConstants.IS_ILLEGAL_TRUE.equals(medicalHomePage.getVerifAuditBatchSQL().getIsIllegal())) {
                        totalMap.put("codeNumber", totalMap.get("codeNumber") + 1);
                        homepageVerifDetailVo.setCodeMedicalRecordNumber(homepageVerifDetailVo.getCodeMedicalRecordNumber().add(new BigDecimal(1)));
                    }
                }
                if (medicalHomePage.getVerifBatchSQL() != null) {
                    totalMap.put("unCodeNumber", totalMap.get("unCodeNumber") + 1);
                    homepageVerifDetailVo.setUnCodeMedicalRecordNumber(homepageVerifDetailVo.getUnCodeMedicalRecordNumber().add(new BigDecimal(1)));
                }
                map.put(medicalHomePage.getDeptCode(), homepageVerifDetailVo);
            } else {
                HomepageVerifDetailVo homepageVerifDetailVo = new HomepageVerifDetailVo();
                homepageVerifDetailVo.setMedicalRecordNumber(1);
                homepageVerifDetailVo.setDeptCode(medicalHomePage.getDeptCode());
                homepageVerifDetailVo.setDeptName(medicalHomePage.getDeptName());
                //初始化数量
                homepageVerifDetailVo.setCodeMedicalRecordNumber(new BigDecimal(0));
                homepageVerifDetailVo.setUnCodeMedicalRecordNumber(new BigDecimal(0));
                if (medicalHomePage.getVerifAuditBatchSQL() != null) {
                    if (BusiConstants.IS_ILLEGAL_TRUE.equals(medicalHomePage.getVerifAuditBatchSQL().getIsIllegal())) {

                        totalMap.put("codeNumber", totalMap.get("codeNumber") + 1);
                        homepageVerifDetailVo.setCodeMedicalRecordNumber(new BigDecimal(1));
                    }
                }
                if (medicalHomePage.getVerifBatchSQL() != null) {
                    totalMap.put("unCodeNumber", totalMap.get("unCodeNumber") + 1);
                    homepageVerifDetailVo.setUnCodeMedicalRecordNumber(new BigDecimal(1));
                }
                map.put(medicalHomePage.getDeptCode(), homepageVerifDetailVo);
            }

        }
        //添加同比占比
        List<HomepageVerifDetailVo> homepageVerifDetailVos = new ArrayList(map.values());
        for (HomepageVerifDetailVo homepageVerifDetailVo : homepageVerifDetailVos) {
            Integer medicalRecordNumber = homepageVerifDetailVo.getMedicalRecordNumber();
            if (medicalRecordNumber != null && medicalRecordNumber != 0) {
                homepageVerifDetailVo.setCodeMedicalRecordNumberProportion(homepageVerifDetailVo.getCodeMedicalRecordNumber().divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_UP));
                homepageVerifDetailVo.setUnCodeMedicalRecordNumberProportion(homepageVerifDetailVo.getUnCodeMedicalRecordNumber().divide(new BigDecimal(medicalRecordNumber), 4, BigDecimal.ROUND_UP));
            }
        }
        return PageUtils.commonDealPage(pageIndex, pageSize, homepageVerifDetailVos);
    }


    @Override
    public HomepageVerifVo selectHomepageVerif(String deptId, String date) {
        HomepageVerifVo homepageVerifVo = new HomepageVerifVo();
        //导入基本信息
        MedicalHomePage medicalHomePageQuery = new MedicalHomePage();
        this.dealDateAndDeptName(medicalHomePageQuery, deptId, date);
        medicalHomePageQuery.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        List<MedicalHomePage> medicalHomePages = medicalHomePageMapper.selectMedicalHomePageVerifCodeVerifList(medicalHomePageQuery);
        homepageVerifVo.setMedicalRecordNumber(medicalHomePages.size());
        Map<String, Integer> totalMap = new HashMap<>();
        totalMap.put("codeNumber", 0);
        totalMap.put("unCodeNumber", 0);
        for (MedicalHomePage medicalHomePage : medicalHomePages) {
            //todo 获取编码非编码
            //Map<String, Boolean> codeUnCode = verifBatchDetailService.judgeCodeUnCode(unCodes, codes, medicalHomePage.getAdmissionNo());
            if (medicalHomePage.getVerifAuditBatchSQL() != null) {
                if (BusiConstants.IS_ILLEGAL_TRUE.equals(medicalHomePage.getVerifAuditBatchSQL().getIsIllegal())) {
                    totalMap.put("codeNumber", totalMap.get("codeNumber") + 1);
                }
            }
            if (medicalHomePage.getVerifBatchSQL() != null) {
                totalMap.put("unCodeNumber", totalMap.get("unCodeNumber") + 1);
            }
//            //问题病案汇总表和总统计处理
//            if (codeUnCode.get("code")) {
//                totalMap.put("codeNumber", totalMap.get("codeNumber") + 1);
//            }
//            if (codeUnCode.get("unCode")) {
//                totalMap.put("unCodeNumber", totalMap.get("unCodeNumber") + 1);
//            }
            homepageVerifVo.setMedicalRecordNumber(medicalHomePages.size());
            homepageVerifVo.setCodeMedicalRecordNumber(new BigDecimal(totalMap.get("codeNumber")));
            homepageVerifVo.setUnCodeMedicalRecordNumber(new BigDecimal(totalMap.get("unCodeNumber")));
        }
        //处理占比同比
        if (medicalHomePages.size() != 0) {
            homepageVerifVo.setCodeMedicalRecordNumberProportion(homepageVerifVo.getCodeMedicalRecordNumber().divide(new BigDecimal(homepageVerifVo.getMedicalRecordNumber()), 4, BigDecimal.ROUND_UP));
            homepageVerifVo.setUnCodeMedicalRecordNumberProportion(homepageVerifVo.getUnCodeMedicalRecordNumber().divide(new BigDecimal(homepageVerifVo.getMedicalRecordNumber()), 4, BigDecimal.ROUND_UP));
        }
        return homepageVerifVo;
    }

    @Override
    public PageInfo<HomepageCodeVerifDeptVo> selectHomepageCodeVerifDeptVo(String deptId, String date, String codeType, Integer pageIndex, Integer pageSize) {
        //导入基本信息
        MedicalHomePage medicalHomePageQuery = new MedicalHomePage();
        Map<String, HomepageCodeVerifDeptVo> homepageCodeVerifDeptVoMap = new HashMap<>();
        this.dealDateAndDeptName(medicalHomePageQuery, deptId, date);
        List<MedicalHomePage> medicalHomePages = medicalHomePageService.selectMedicalHomePageVerifCodeVerifList(medicalHomePageQuery);
//        List<String> unCodes = verifBatchMapper.selectVerifBatchList(new VerifBatch()).stream().map(VerifBatch::getObjOtherId).collect(Collectors.toList());
//        List<String> codes = verifCodeBatchMapper.selectVerifCodeBatchList(new VerifCodeBatch()).stream().map(VerifCodeBatch::getObjOtherId).collect(Collectors.toList());
        for (MedicalHomePage medicalHomePage : medicalHomePages) {
            //todo 获取编码非编码
            // Map<String, Boolean> codeUnCode = verifBatchDetailService.judgeCodeUnCode(unCodes, codes, medicalHomePage.getAdmissionNo());
            Map<String, Boolean> codeUnCode = verifBatchDetailService.judgeCodeUnCode2(medicalHomePage);
            //问题病案汇总表和总统计处理
            //科室分布处理
            if (homepageCodeVerifDeptVoMap.get(medicalHomePage.getDeptCode()) != null) {
                HomepageCodeVerifDeptVo homepageCodeVerifDeptVo = homepageCodeVerifDeptVoMap.get(medicalHomePage.getDeptCode());
                if (codeUnCode.get(codeType)) {
                    HomepageCodeVerifDeptVo codeUnCodeVerifDeptVo = homepageCodeVerifDeptVo;
                    codeUnCodeVerifDeptVo.setProblemNumber(codeUnCodeVerifDeptVo.getProblemNumber() + 1);
                    homepageCodeVerifDeptVoMap.put(medicalHomePage.getDeptCode(), codeUnCodeVerifDeptVo);
                }
                homepageCodeVerifDeptVoMap.put(medicalHomePage.getDeptCode(), homepageCodeVerifDeptVo);
            } else {
                HomepageCodeVerifDeptVo codeUnCodeVerifDeptVo = new HomepageCodeVerifDeptVo();
                BeanUtils.copyProperties(medicalHomePage, codeUnCodeVerifDeptVo);
                codeUnCodeVerifDeptVo.setProblemNumber(0);
                if (codeUnCode.get(codeType)) {
                    codeUnCodeVerifDeptVo.setProblemNumber(1);
                }
                homepageCodeVerifDeptVoMap.put(medicalHomePage.getDeptCode(), codeUnCodeVerifDeptVo);
            }
        }

        List<HomepageCodeVerifDeptVo> homepageVerifDetailVos = new ArrayList(homepageCodeVerifDeptVoMap.values());
        for (HomepageCodeVerifDeptVo homepageCodeVerifDeptVo : homepageVerifDetailVos) {
            homepageCodeVerifDeptVo.setProblemProportion(new BigDecimal(homepageCodeVerifDeptVo.getProblemNumber()).divide(new BigDecimal(medicalHomePages.size()), 4, BigDecimal.ROUND_UP));
        }
        return PageUtils.commonDealPage(pageIndex, pageSize, homepageVerifDetailVos);
    }

    @Override
    public PageInfo<HomepageProblemAnalyseVo> selectHomepageProblemAnalyseVo(String deptId, String date, String codeType, Integer pageIndex, Integer pageSize) {
        //导入基本信息
        MedicalHomePage medicalHomePageQuery = new MedicalHomePage();
        Map<String, HomepageProblemAnalyseVo> homepageProblemAnalyseVoHashMap = new HashMap<>();
        this.dealDateAndDeptName(medicalHomePageQuery, deptId, date);
        List<MedicalHomePage> medicalHomePages = medicalHomePageMapper.selectMedicalHomePageListCompreUse(medicalHomePageQuery);
        List<VerifBatch> verifBatches = verifBatchMapper.selectVerifBatchList(new VerifBatch());
        for (MedicalHomePage medicalHomePage : medicalHomePages) {
            VerifBatch verifBatch = this.isEmpty(medicalHomePage.getAdmissionNo(), verifBatches);
            //查到质控结果才会统计
            if (verifBatch != null) {
                //todo 获取编码非编码
                Map<String, Boolean> codeUnCode = verifBatchDetailService.judgeCodeUnCode(new ArrayList<>(), new ArrayList<>(), "123");
                //获取所有的质控详细错误
                VerifBatchDetail verifBatchDetailQuery = new VerifBatchDetail();
                verifBatchDetailQuery.setVerifBatchId(verifBatch.getVerifBatchId());
                List<VerifBatchDetail> verifBatchDetails = verifBatchDetailService.selectVerifBatchDetailList(verifBatchDetailQuery);
                //问题分布分析处理
                for (VerifBatchDetail verifBatchDetail : verifBatchDetails) {
                    if (homepageProblemAnalyseVoHashMap.get(verifBatchDetail.getRuleDictNbr()) != null) {
                        HomepageProblemAnalyseVo homepageProblemAnalyseVo = homepageProblemAnalyseVoHashMap.get(verifBatchDetail.getRuleDictNbr());
                        if (codeUnCode.get(codeType)) {
                            homepageProblemAnalyseVo.setProblemNumber(homepageProblemAnalyseVo.getProblemNumber() + 1);
                            homepageProblemAnalyseVo.setMainTipsMsg(verifBatchDetail.getTipsMsg());
                            homepageProblemAnalyseVoHashMap.put(verifBatchDetail.getRuleDictNbr(), homepageProblemAnalyseVo);
                        }
                    } else {
                        HomepageProblemAnalyseVo homepageProblemAnalyseVo = new HomepageProblemAnalyseVo();
                        BeanUtils.copyProperties(medicalHomePage, homepageProblemAnalyseVo);
                        homepageProblemAnalyseVo.setProblemNumber(0);
                        homepageProblemAnalyseVo.setMedicalRecordNumber(new BigDecimal(medicalHomePages.size()));
                        if (codeUnCode.get(codeType)) {
                            homepageProblemAnalyseVo.setProblemNumber(1);
                        } else {
                            homepageProblemAnalyseVo.setProblemNumber(0);
                        }
                        homepageProblemAnalyseVoHashMap.put(verifBatchDetail.getRuleDictNbr(), homepageProblemAnalyseVo);
                    }
                }
            }

        }

        List<HomepageProblemAnalyseVo> homepageProblemAnalyseVos = new ArrayList(homepageProblemAnalyseVoHashMap.values());
        for (HomepageProblemAnalyseVo homepageProblemAnalyseVo : homepageProblemAnalyseVos) {
            homepageProblemAnalyseVo.setMedicalRecordNumberProportion(new BigDecimal(homepageProblemAnalyseVo.getProblemNumber()).divide(homepageProblemAnalyseVo.getMedicalRecordNumber(), 4, BigDecimal.ROUND_UP));
        }
        return PageUtils.commonDealPage(pageIndex, pageSize, homepageProblemAnalyseVos);
    }

    @Override
    public PageInfo<HomepageProblemAnalyseRecordVo> selectHomepageProblemAnalyseRecordVo(String ruleDictNbr, Integer pageIndex, Integer pageSize, String deptId, String date, String codeType) {
        List<HomepageProblemAnalyseRecordVo> homepageProblemAnalyseRecordVos = new ArrayList<>();
        MedicalHomePage medicalHomePage1 = new MedicalHomePage();
        medicalHomePage1.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        List<MedicalHomePage> medicalHomePages = medicalHomePageService.selectMedicalHomePageList(medicalHomePage1);
        List<ListOperationDetail> listOperationDetails = listOperationDetailService.selectAllMainOperDetailList();
        // List<VerifBatch> verifBatchs = verifBatchDetailService.selectVerifBatchByRuleDictNbr(ruleDictNbr, null, null, null, null);
        List<VerifBatch> verifBatchs = new ArrayList<>();
        for (VerifBatch verifBatch : verifBatchs) {
            String admissionNo = verifBatch.getObjOtherId();
            //设置得分
            HomepageProblemAnalyseRecordVo homepageProblemAnalyseRecordVo = new HomepageProblemAnalyseRecordVo();
            homepageProblemAnalyseRecordVo.setScore(verifBatch.getVerifBatchScore());
            homepageProblemAnalyseRecordVo.setAdmissionNo(admissionNo);
            MedicalHomePage medicalHomePage = medicalHomePageService.isMedicalHomeExist(medicalHomePages, admissionNo);
            ListOperationDetail listOperationDetail = listOperationDetailService.isListOperExist(listOperationDetails, admissionNo);
            this.setMedicalHomepage(medicalHomePage, homepageProblemAnalyseRecordVo, listOperationDetail);
            homepageProblemAnalyseRecordVos.add(homepageProblemAnalyseRecordVo);
        }
        return PageUtils.commonDealPage(pageIndex, pageSize, homepageProblemAnalyseRecordVos);
    }

    @Override
    public PageInfo<HomepageProblemAnalyseVo> selectHomepageProblemAnalyseVo2(String deptId, String date, String codeType, Integer pageIndex, Integer pageSize) {
        MedicalHomePage medicalHomePageQuery = new MedicalHomePage();
        Map<String, HomepageProblemAnalyseVo> homepageProblemAnalyseVoHashMap = new HashMap<>();
        this.dealDateAndDeptName(medicalHomePageQuery, deptId, date);
        List<MedicalHomePage> medicalHomePages = medicalHomePageMapper.selectMedicalHomePageListCompreUse(medicalHomePageQuery);
        List<HomepageProblemAnalyseVo> homepageProblemAnalyseVos = new ArrayList<HomepageProblemAnalyseVo>();
        if ("unCode".equals(codeType)) {
            List<Map<String, Object>> unCodeMap = verifBatchDetailService.selectUnCodeProblemAnalyse();
            for (Map<String, Object> map : unCodeMap) {
                HomepageProblemAnalyseVo homepageProblemAnalyseVo = new HomepageProblemAnalyseVo();
                homepageProblemAnalyseVo.setMedicalRecordNumber(new BigDecimal(String.valueOf(map.get("number"))));
                homepageProblemAnalyseVo.setRuleDictNbr(String.valueOf(map.get("ruleDictNbr")));
                homepageProblemAnalyseVo.setMainTipsMsg(String.valueOf(map.get("tipsMsg")));
                homepageProblemAnalyseVo.setProblemNumber(Integer.parseInt(String.valueOf(map.get("number"))));
                homepageProblemAnalyseVos.add(homepageProblemAnalyseVo);
            }
        } else if ("code".equals(codeType)) {
            List<Map<String, Object>> codeMap = verifCodeBatchDetailMapper.selectCodeProblemAnalyse();
            for (Map<String, Object> map : codeMap) {
                HomepageProblemAnalyseVo homepageProblemAnalyseVo = new HomepageProblemAnalyseVo();
                homepageProblemAnalyseVo.setMedicalRecordNumber(new BigDecimal(String.valueOf(map.get("number"))));
                homepageProblemAnalyseVo.setRuleDictNbr(String.valueOf(map.get("ruleDictNbr")));
                homepageProblemAnalyseVo.setMainTipsMsg(String.valueOf(map.get("tipsMsg")));
                homepageProblemAnalyseVo.setProblemNumber(Integer.parseInt(String.valueOf(map.get("number"))));
                homepageProblemAnalyseVos.add(homepageProblemAnalyseVo);
            }
        } else {
            //不处理
        }
        for (HomepageProblemAnalyseVo homepageProblemAnalyseVo : homepageProblemAnalyseVos) {
            homepageProblemAnalyseVo.setMedicalRecordNumberProportion(new BigDecimal(homepageProblemAnalyseVo.getProblemNumber()).divide(BigDecimal.valueOf(medicalHomePages.size()), 4, BigDecimal.ROUND_UP));
        }
        return PageUtils.commonDealPage(pageIndex, pageSize, homepageProblemAnalyseVos);
    }

    @Override
    public PageInfo<HomepageProblemAnalyseVo> selectHomepageProblemAnalyseVo3(String deptId, String date, String codeType, Integer pageIndex, Integer pageSize) {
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
        //yy_id=1000
        Integer medicalHomePageCount = medicalHomePageService.selectMedicalHomePageCount(BusiConstants.SYSTEM_SETTLE);
        List<String> dateByRange = DateUtils.getDateByRange(date, "");
        List<HomepageProblemAnalyseVo> homepageProblemAnalyseVos = new ArrayList<HomepageProblemAnalyseVo>();
        if ("unCode".equals(codeType)) {
            List<Map<String, Object>> unCodeMap = verifBatchDetailService.selectUnCodeProblemAnalyse2(dateByRange.get(0), dateByRange.get(1), "", deptName);
            // List<Map<String, Object>> unCodeMap = verifBatchDetailService.selectUnCodeProblemAnalyse();
            for (Map<String, Object> map : unCodeMap) {
                HomepageProblemAnalyseVo homepageProblemAnalyseVo = new HomepageProblemAnalyseVo();
                homepageProblemAnalyseVo.setMedicalRecordNumber(new BigDecimal(String.valueOf(map.get("number"))));
                homepageProblemAnalyseVo.setRuleDictNbr(String.valueOf(map.get("ruleDictNbr")));
                homepageProblemAnalyseVo.setMainTipsMsg(String.valueOf(map.get("tipsMsg")));
                homepageProblemAnalyseVo.setProblemNumber(Integer.parseInt(String.valueOf(map.get("number"))));
                if (StringUtils.isNotEmpty(homepageProblemAnalyseVo.getRuleDictNbr())) {
                    homepageProblemAnalyseVos.add(homepageProblemAnalyseVo);
                }
            }
        } else if ("code".equals(codeType)) {
            //List<Map<String, Object>> codeMap = verifCodeBatchDetailMapper.selectCodeProblemAnalyse();
            //todo 替换为医保审核编码
            // List<Map<String, Object>> codeMap = verifCodeBatchDetailMapper.selectCodeProblemAnalyse2(dateByRange.get(0), dateByRange.get(1), "", deptName);
            //医保审核编码
            List<Map<String, Object>> codeMap = verifAuditBatchMapper.selectAuditProblemAnalyse(dateByRange.get(0), dateByRange.get(1), "", deptName);
            for (Map<String, Object> map : codeMap) {
                HomepageProblemAnalyseVo homepageProblemAnalyseVo = new HomepageProblemAnalyseVo();
                homepageProblemAnalyseVo.setMedicalRecordNumber(new BigDecimal(String.valueOf(map.get("number"))));
                homepageProblemAnalyseVo.setRuleDictNbr(String.valueOf(map.get("ruleDictNbr")));
                homepageProblemAnalyseVo.setMainTipsMsg(String.valueOf(map.get("tipsMsg")));
                homepageProblemAnalyseVo.setProblemNumber(Integer.parseInt(String.valueOf(map.get("number"))));
                if (StringUtils.isNotEmpty(homepageProblemAnalyseVo.getRuleDictNbr())) {
                    homepageProblemAnalyseVos.add(homepageProblemAnalyseVo);
                }
            }
        } else {
            //不处理
        }
        for (HomepageProblemAnalyseVo homepageProblemAnalyseVo : homepageProblemAnalyseVos) {
            if (medicalHomePageCount != 0) {
                homepageProblemAnalyseVo.setMedicalRecordNumberProportion(new BigDecimal(homepageProblemAnalyseVo.getProblemNumber()).divide(BigDecimal.valueOf(medicalHomePageCount), 4, BigDecimal.ROUND_UP));
            }
        }
        return PageUtils.commonDealPage(pageIndex, pageSize, homepageProblemAnalyseVos);
    }

    @Override
    public void selectOverView2(SysDept sysDept, SettleMentListOverVo settleMentListOverVo, String unusualFlag, String time) {
        List<String> dateByRange = DateUtils.getDateByRange(time, "");
        String deptCode = "";
        String deptName = "";
        if (sysDept != null) {
            deptCode = sysDept.getDeptCode();
            deptName = sysDept.getDeptName();
        }
        List<VerifBatch> verifBatches = verifBatchMapper.selectVerifBatchListByMedicalHomepage(deptCode, deptName, unusualFlag, dateByRange.get(0), dateByRange.get(1));
        //添加质控总数
        settleMentListOverVo.setVerifTotalNumber((double) verifBatches.size());
        //定义质控出问题数量
        int verifProblemNumber = 0;
        for (VerifBatch v : verifBatches) {
            if (v.getStatusCd().equals(2000)) {
                verifProblemNumber++;
            }
        }
        //添加质控有问题数量
        settleMentListOverVo.setVerifProblemNumber((double) verifProblemNumber);
    }

    @Override
    public List<HomepageProblemAnalyseRecordVo> selectHomepageProblemAnalyseRecordVo2(String ruleDictNbr, Integer pageIndex, Integer pageSize, String deptId, String date, String codeType) {
        String deptCode = "";
        String deptName = "";
        SysDept sysDept = null;
        if (deptId != null) {
            sysDept = sysDeptService.selectDeptById(Long.parseLong(deptId));
            deptCode = sysDept.getDeptCode();
            deptName = sysDept.getDeptName();
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部分编号错误");
            }
        }
        List<String> dateByRange = DateUtils.getDateByRange(date, "");
        List<HomepageProblemAnalyseRecordVo> homepageProblemAnalyseRecordVos = new ArrayList<>();
        if ("unCode".equals(codeType)) {
            homepageProblemAnalyseRecordVos = verifBatchDetailService.selectVerifBatchByRuleDictNbr(ruleDictNbr, deptCode, deptName, dateByRange.get(0), dateByRange.get(1));
        } else if ("code".equals(codeType)) {
            // homepageProblemAnalyseRecordVos = verifCodeBatchMapper.selectVerifCodeBatchByRuleDictNbr(ruleDictNbr, deptCode, deptName, dateByRange.get(0), dateByRange.get(1));
            homepageProblemAnalyseRecordVos = verifAuditBatchMapper.selectVerifAuditBatchByRuleDictNbr(ruleDictNbr, deptCode, deptName, dateByRange.get(0), dateByRange.get(1));

        }
//        homepageProblemAnalyseRecordVos = homepageProblemAnalyseRecordVos.stream().filter(homepageProblemAnalyseRecordVo -> {
//            return homepageProblemAnalyseRecordVo.getIsMajorIden().equals("1");
//        }).collect(Collectors.toList());
//        List<HomepageProblemAnalyseRecordVo> resultList = new ArrayList<>();
//        for (HomepageProblemAnalyseRecordVo homepageProblemAnalyseRecordVo : homepageProblemAnalyseRecordVos) {
//        }
//        for (VerifBatch verifBatch : verifBatchs) {
//            String admissionNo = verifBatch.getObjOtherId();
//            //设置得分
//            HomepageProblemAnalyseRecordVo homepageProblemAnalyseRecordVo = new HomepageProblemAnalyseRecordVo();
//            homepageProblemAnalyseRecordVo.setScore(verifBatch.getVerifBatchScore());
//            homepageProblemAnalyseRecordVo.setAdmissionNo(admissionNo);
//            MedicalHomePage medicalHomePage = medicalHomePageService.isMedicalHomeExist(medicalHomePages, admissionNo);
//            ListOperationDetail listOperationDetail = listOperationDetailService.isListOperExist(listOperationDetails, admissionNo);
//            this.setMedicalHomepage(medicalHomePage, homepageProblemAnalyseRecordVo, listOperationDetail);
//            homepageProblemAnalyseRecordVos.add(homepageProblemAnalyseRecordVo);
//        }
        // return PageUtils.commonDealPage(pageIndex, pageSize, resultList);
        return homepageProblemAnalyseRecordVos;
    }

    @Override
    public List<Map<String, String>> selectAllAdmissionNo(List<HomepageProblemAnalyseRecordVo> homepageProblemAnalyseVoPageInfo) {
        List<Map<String, String>> result = new ArrayList<>();
        //去除medicalHomePageId和AdmissionNo
        for (HomepageProblemAnalyseRecordVo homepageProblemAnalyseRecordVo : homepageProblemAnalyseVoPageInfo) {
            HashMap<String, String> resultMap = new HashMap<>();
            resultMap.put("medicalHomePageId", String.valueOf(homepageProblemAnalyseRecordVo.getMedicalHomePageId()));
            resultMap.put("admissionNo", homepageProblemAnalyseRecordVo.getAdmissionNo());
            result.add(resultMap);
        }
        return result;
    }


    //处理问题病案汇总表
    private HomepageVerifVo dealHomepageVerifVo
    (List<MedicalHomePage> medicalHomePages, List<VerifBatch> verifBatches, HomepageVerifVo homepageVerifVo) {
        Map<String, List<HomepageProblemAnalyseVo>> problemAnalyseVoMap = new HashMap<>();
        Map<String, List<HomepageCodeVerifDeptVo>> homepageCodeVerifDeptVoMap = new HashMap<>();
        Map<String, HomepageVerifDetailVo> map = new HashMap<>();
        Map<String, Integer> totalMap = new HashMap<>();
        totalMap.put("codeNumber", 0);
        totalMap.put("unCodeNumber", 0);
        for (MedicalHomePage medicalHomePage : medicalHomePages) {
            VerifBatch verifBatch = this.isEmpty(medicalHomePage.getAdmissionNo(), verifBatches);
            //查到质控结果才会统计
            if (verifBatch != null) {
                //todo 获取编码非编码
                Map<String, Boolean> codeUnCode = verifBatchDetailService.judgeCodeUnCode(new ArrayList<>(), new ArrayList<>(), "123");
                //问题病案汇总表和总统计处理
                if (map.get(medicalHomePage.getDeptCode()) != null) {
                    HomepageVerifDetailVo homepageVerifDetailVo = map.get(medicalHomePage.getDeptCode());
                    if (codeUnCode.get("code")) {
                        totalMap.put("codeNumber", totalMap.get("codeNumber") + 1);
                        homepageVerifDetailVo.setCodeMedicalRecordNumber(homepageVerifDetailVo.getCodeMedicalRecordNumber().add(new BigDecimal(1)));
                    } else if (codeUnCode.get("unCode")) {
                        totalMap.put("unCodeNumber", totalMap.get("unCodeNumber") + 1);
                        homepageVerifDetailVo.setUnCodeMedicalRecordNumber(homepageVerifDetailVo.getUnCodeMedicalRecordNumber().add(new BigDecimal(1)));
                    }
                    map.put(medicalHomePage.getDeptCode(), homepageVerifDetailVo);
                } else {
                    List<HomepageVerifDetailVo> homepageVerifDetailVos = new ArrayList<>();
                    HomepageVerifDetailVo homepageVerifDetailVo = new HomepageVerifDetailVo();
                    homepageVerifDetailVo.setMedicalRecordNumber(medicalHomePages.size());
                    homepageVerifDetailVo.setDeptCode(medicalHomePage.getDeptCode());
                    homepageVerifDetailVo.setDeptName(medicalHomePage.getDeptName());
                    //初始化数量
                    homepageVerifDetailVo.setCodeMedicalRecordNumber(new BigDecimal(0));
                    homepageVerifDetailVo.setUnCodeMedicalRecordNumber(new BigDecimal(0));
                    if (codeUnCode.get("code")) {
                        totalMap.put("codeNumber", totalMap.get("codeNumber") + 1);
                        homepageVerifDetailVo.setCodeMedicalRecordNumber(new BigDecimal(1));
                    } else if (codeUnCode.get("unCode")) {
                        totalMap.put("unCodeNumber", totalMap.get("unCodeNumber") + 1);
                        homepageVerifDetailVo.setUnCodeMedicalRecordNumber(new BigDecimal(1));
                    }
                    map.put(medicalHomePage.getDeptCode(), homepageVerifDetailVo);
                }

                //科室分布处理
                if (homepageCodeVerifDeptVoMap.get(medicalHomePage.getDeptCode()) != null) {
                    List<HomepageCodeVerifDeptVo> homepageCodeVerifDeptVos = homepageCodeVerifDeptVoMap.get(medicalHomePage.getDeptCode());
                    if (codeUnCode.get("code")) {
                        HomepageCodeVerifDeptVo codeVerifDeptVo = homepageCodeVerifDeptVos.get(0);
                        codeVerifDeptVo.setProblemNumber(codeVerifDeptVo.getProblemNumber() + 1);
                    } else if (codeUnCode.get("unCode")) {
                        HomepageCodeVerifDeptVo unCodeVerifDeptVo = homepageCodeVerifDeptVos.get(1);
                        unCodeVerifDeptVo.setProblemNumber(unCodeVerifDeptVo.getProblemNumber() + 1);
                    }
                    homepageCodeVerifDeptVoMap.put(medicalHomePage.getDeptCode(), homepageCodeVerifDeptVos);
                } else {
                    List<HomepageCodeVerifDeptVo> homepageCodeVerifDeptVos = new ArrayList<>();
                    HomepageCodeVerifDeptVo codeVerifDeptVo = new HomepageCodeVerifDeptVo();
                    HomepageCodeVerifDeptVo unCodeVerifDeptVo = new HomepageCodeVerifDeptVo();
                    BeanUtils.copyProperties(medicalHomePage, codeVerifDeptVo);
                    BeanUtils.copyProperties(medicalHomePage, unCodeVerifDeptVo);
                    codeVerifDeptVo.setProblemNumber(0);
                    unCodeVerifDeptVo.setProblemNumber(0);
                    if (codeUnCode.get("code")) {
                        codeVerifDeptVo.setProblemNumber(1);
                    } else if (codeUnCode.get("unCode")) {
                        unCodeVerifDeptVo.setProblemNumber(1);
                    }
                    homepageCodeVerifDeptVos.add(codeVerifDeptVo);
                    homepageCodeVerifDeptVos.add(unCodeVerifDeptVo);
                    homepageCodeVerifDeptVoMap.put(medicalHomePage.getDeptCode(), homepageCodeVerifDeptVos);
                }
                // todo 问题分布分析处理

            }

        }
        homepageVerifVo.setCodeMedicalRecordNumber(new BigDecimal(totalMap.get("codeNumber")));
        homepageVerifVo.setUnCodeMedicalRecordNumber(new BigDecimal(totalMap.get("unCodeNumber")));
        List<HomepageVerifDetailVo> homepageVerifDetailVos = new ArrayList(map.values());

        homepageVerifVo.setHomepageVerifDetailVos(homepageVerifDetailVos);
        //处理编码问题
        List<HomepageCodeVerifDeptVo> codeList = homepageCodeVerifDeptVoMap.values().stream().map(homepageCodeVerifDeptVos -> {
            return homepageCodeVerifDeptVos.get(0);
        }).collect(Collectors.toList());
        List<HomepageCodeVerifDeptVo> unCodeList = homepageCodeVerifDeptVoMap.values().stream().map(homepageCodeVerifDeptVos -> {
            return homepageCodeVerifDeptVos.get(1);
        }).collect(Collectors.toList());
        homepageVerifVo.setHomepageCodeVerifDeptVos(codeList);
        homepageVerifVo.setHomepageUnCodeVerifDeptVos(unCodeList);
// todo 处理问题分布分析部分
        return homepageVerifVo;
    }

    private void dealDateAndDeptName(MedicalHomePage medicalHomePage, String deptId, String date) {
        //查询部门信息
        if (StringUtils.isNotEmpty(deptId)) {
            SysDept sysDept = sysDeptService.selectDeptById(Long.parseLong(deptId));
            if (ObjectUtils.isEmpty(sysDept)) {
                throw new RuntimeException("部门id不存在");
            } else {
                medicalHomePage.setDeptName(sysDept.getDeptName());
            }
        }
        //添加识别为病案首页
        medicalHomePage.setStatusCd(BusiConstants.SYSTEM_HOMEPAGE);
        //时间转换设置
        if (StringUtils.isNotEmpty(date)) {
            if (date.length() == 7) {
                medicalHomePage.setBillMouthStr(date);
            } else {
                medicalHomePage.setBillYearStr(date);
            }
        }
    }

    private void setMedicalHomepage(MedicalHomePage medicalHomePage, HomepageProblemAnalyseRecordVo
            homepageProblemAnalyseRecordVo, ListOperationDetail listOperationDetail) {
        if (medicalHomePage != null) {
            homepageProblemAnalyseRecordVo.setAdmissionNo(medicalHomePage.getAdmissionNo());
            homepageProblemAnalyseRecordVo.setMedicalRecordId(medicalHomePage.getMedicalRecordId());
            homepageProblemAnalyseRecordVo.setDeptCode(medicalHomePage.getDeptCode());
            homepageProblemAnalyseRecordVo.setDeptName(medicalHomePage.getDeptName());
            homepageProblemAnalyseRecordVo.setDoctorName(medicalHomePage.getDoctorName());
            homepageProblemAnalyseRecordVo.setDoctorCode(medicalHomePage.getDoctorCode());
            homepageProblemAnalyseRecordVo.setDischargeDate(medicalHomePage.getDischargeDate());
            homepageProblemAnalyseRecordVo.setMainDiagCode(medicalHomePage.getDischargeDiseaseId());
            homepageProblemAnalyseRecordVo.setMainDiagName(medicalHomePage.getDischargeDiseaseName());
            homepageProblemAnalyseRecordVo.setMedicalHomePageId(medicalHomePage.getMedicalHomePageId());
        }
        if (listOperationDetail != null) {
            homepageProblemAnalyseRecordVo.setMainOperationCode(listOperationDetail.getOperationCode());
            homepageProblemAnalyseRecordVo.setMainOperationName(listOperationDetail.getOperationName());
        }
    }
}

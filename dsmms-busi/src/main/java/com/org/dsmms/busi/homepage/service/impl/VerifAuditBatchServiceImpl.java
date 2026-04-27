package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.dip.domain.HomePageDipLotInfo;
import com.org.dsmms.busi.drg.domain.HomePageDrgLotInfo;
import com.org.dsmms.busi.homepage.domain.VerifAuditBatch;
import com.org.dsmms.busi.homepage.domain.VerifAuditBatchDetail;
import com.org.dsmms.busi.homepage.mapper.VerifAuditBatchMapper;
import com.org.dsmms.busi.homepage.service.IVerifAuditBatchDetailService;
import com.org.dsmms.busi.homepage.service.IVerifAuditBatchService;
import com.org.dsmms.busi.homepage.vo.audit.fee.*;
import com.org.dsmms.busi.homepage.vo.audit.fee.VerifAuditFeeDetailListVo;
import com.org.dsmms.busi.homepage.vo.audit.problem.*;
import com.org.dsmms.busi.settl.vo.DateVo;
import com.org.dsmms.busi.utils.DateUtils;
import com.org.dsmms.busi.utils.NumberUtils;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 数据编码校验结果Service业务层处理
 *
 * @author Captain
 * @date 2023-06-08
 */
@Service
public class VerifAuditBatchServiceImpl implements IVerifAuditBatchService {
    @Autowired
    private VerifAuditBatchMapper verifAuditBatchMapper;
    @Autowired
    private IVerifAuditBatchDetailService verifAuditBatchDetailService;

    /**
     * 查询数据编码校验结果
     *
     * @param verifAuditBatchId 数据编码校验结果主键
     * @return 数据编码校验结果
     */
    @Override
    public VerifAuditBatch selectVerifAuditBatchByVerifAuditBatchId(Long verifAuditBatchId) {
        return verifAuditBatchMapper.selectVerifAuditBatchByVerifAuditBatchId(verifAuditBatchId);
    }

    /**
     * 查询数据编码校验结果列表
     *
     * @param verifAuditBatch 数据编码校验结果
     * @return 数据编码校验结果
     */
    @Override
    public List<VerifAuditBatch> selectVerifAuditBatchList(VerifAuditBatch verifAuditBatch) {
        return verifAuditBatchMapper.selectVerifAuditBatchList(verifAuditBatch);
    }

    /**
     * 新增数据编码校验结果
     *
     * @param verifAuditBatch 数据编码校验结果
     * @return 结果
     */
    @Override
    public int insertVerifAuditBatch(VerifAuditBatch verifAuditBatch) {
        return verifAuditBatchMapper.insertVerifAuditBatch(verifAuditBatch);
    }

    /**
     * 修改数据编码校验结果
     *
     * @param verifAuditBatch 数据编码校验结果
     * @return 结果
     */
    @Override
    public int updateVerifAuditBatch(VerifAuditBatch verifAuditBatch) {
        return verifAuditBatchMapper.updateVerifAuditBatch(verifAuditBatch);
    }

    /**
     * 批量删除数据编码校验结果
     *
     * @param verifAuditBatchIds 需要删除的数据编码校验结果主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditBatchByVerifAuditBatchIds(String verifAuditBatchIds) {
        return verifAuditBatchMapper.deleteVerifAuditBatchByVerifAuditBatchIds(Convert.toStrArray(verifAuditBatchIds));
    }

    /**
     * 删除数据编码校验结果信息
     *
     * @param verifAuditBatchId 数据编码校验结果主键
     * @return 结果
     */
    @Override
    public int deleteVerifAuditBatchByVerifAuditBatchId(Long verifAuditBatchId) {
        return verifAuditBatchMapper.deleteVerifAuditBatchByVerifAuditBatchId(verifAuditBatchId);
    }

    @Override
    public VerifAuditCompreVo selectVerifAuditBatchCompre(String deptId, String billDate, String dischargeDate, String dateType) {
        VerifAuditCompreVo verifAuditCompreVo = new VerifAuditCompreVo();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));
        //统计综合数据
        verifAuditCompreVo.setMedicalHomepageNumber(verifAuditBatches.size());
        Map<String, Integer> map = this.getVerifCompreMap(null);

        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            if (verifAuditBatch.getIsDischarge().equals(BusiConstants.IS_DISCHARGE_TRUE)) {
                map.put("dischargeNumber", map.get("dischargeNumber") + 1);
            }
            if (verifAuditBatch.getIsIllegal().equals(BusiConstants.IS_ILLEGAL_TRUE)) {
                map.put("illegalNumber", map.get("illegalNumber") + 1);
            }
            List<VerifAuditBatchDetail> verifAuditBatchDetailList = verifAuditBatch.getVerifAuditBatchDetailList();
            if (!ListUtil.isListEmpty(verifAuditBatchDetailList)) {
                List<String> firstAuditTypeCodes = verifAuditBatchDetailList.stream().map(VerifAuditBatchDetail::getFirstAuditTypeCode).collect(Collectors.toList());
                for (String firstTypeCode : BusiConstants.AUDIT_RULE_FIRST_CODES) {
                    if (firstAuditTypeCodes.contains(firstTypeCode)) {
                        map.put(firstTypeCode, map.get(firstTypeCode) + 1);
                    }
                }
            }
        }
        this.copyVerifAuditCompreVo(verifAuditCompreVo, map);
        this.calculateProportion(verifAuditCompreVo);
        return verifAuditCompreVo;
    }

    @Override
    public List<VerifAuditProblemListVo> selectVerifProblemList(String deptId, String billDate, String dischargeDate, String dateType) {
        Map<String, VerifAuditProblemListVo> resultMap = new HashMap<>();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));
        //统计总数据
        VerifAuditProblemListVo allVerifProListVo = new VerifAuditProblemListVo();
        allVerifProListVo.setMedicalHomepageNumber(verifAuditBatches.size());

        Map<String, Integer> map = this.getVerifCompreMap(null);
        map = this.getVerifStatisticsMap(verifAuditBatches, map);
        allVerifProListVo.setDeptName("全部科室");
        allVerifProListVo.setDischargeNumber(map.get("dischargeNumber"));
        allVerifProListVo.setIllegalNumber(map.get("illegalNumber"));
        allVerifProListVo.setInsurancePolicyNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_1000));
        allVerifProListVo.setLogicNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_2000));
        allVerifProListVo.setAbnormalBehaviorNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_3000));
        allVerifProListVo.setClinicNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_4000));
        allVerifProListVo.setStatisticalNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_5000));
        resultMap.put("allDept", allVerifProListVo);
        //分科室处理数据
        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            Map<String, Integer> verifMap = new HashMap<>();
            VerifAuditProblemListVo verifAuditProVo = new VerifAuditProblemListVo();
            if (resultMap.get(verifAuditBatch.getDeptCode()) == null) {
                verifAuditProVo = new VerifAuditProblemListVo();
                verifAuditProVo.setMedicalHomepageNumber(1);
                verifMap = this.getVerifCompreMap(null);
            } else {
                verifAuditProVo = resultMap.get(verifAuditBatch.getDeptCode());
                verifAuditProVo.setMedicalHomepageNumber(verifAuditProVo.getMedicalHomepageNumber() + 1);
                verifMap = this.getVerifCompreMap(verifAuditProVo);
            }
            if (verifAuditBatch.getIsDischarge().equals(BusiConstants.IS_DISCHARGE_TRUE)) {
                verifMap.put("dischargeNumber", verifMap.get("dischargeNumber") + 1);
            }
            if (verifAuditBatch.getIsIllegal().equals(BusiConstants.IS_ILLEGAL_TRUE)) {
                verifMap.put("illegalNumber", verifMap.get("illegalNumber") + 1);
            }
            List<VerifAuditBatchDetail> verifAuditBatchDetailList = verifAuditBatch.getVerifAuditBatchDetailList();
            if (!ListUtil.isListEmpty(verifAuditBatchDetailList)) {
                List<String> firstAuditTypeCodes = verifAuditBatchDetailList.stream().map(VerifAuditBatchDetail::getFirstAuditTypeCode).collect(Collectors.toList());
                for (String firstTypeCode : BusiConstants.AUDIT_RULE_FIRST_CODES) {
                    if (firstAuditTypeCodes.contains(firstTypeCode)) {
                        verifMap.put(firstTypeCode, verifMap.get(firstTypeCode) + 1);
                    }
                }
            }
            verifAuditProVo.setDeptName(verifAuditBatch.getDeptName());
            verifAuditProVo.setDeptId(verifAuditBatch.getDeptId());
            verifAuditProVo.setDeptCode(verifAuditBatch.getDeptCode());
            verifAuditProVo.setDischargeNumber(verifMap.get("dischargeNumber"));
            verifAuditProVo.setIllegalNumber(verifMap.get("illegalNumber"));
            verifAuditProVo.setInsurancePolicyNumber(verifMap.get(BusiConstants.AUDIT_RULE_FIRST_CODE_1000));
            verifAuditProVo.setLogicNumber(verifMap.get(BusiConstants.AUDIT_RULE_FIRST_CODE_2000));
            verifAuditProVo.setAbnormalBehaviorNumber(verifMap.get(BusiConstants.AUDIT_RULE_FIRST_CODE_3000));
            verifAuditProVo.setClinicNumber(verifMap.get(BusiConstants.AUDIT_RULE_FIRST_CODE_4000));
            verifAuditProVo.setStatisticalNumber(verifMap.get(BusiConstants.AUDIT_RULE_FIRST_CODE_5000));
            resultMap.put(verifAuditBatch.getDeptCode(), verifAuditProVo);
        }
        //处理占比环比
        List<VerifAuditProblemListVo> resultList = new ArrayList<>(resultMap.values());
        this.calculateProblemListProportion(resultList);
        return resultList;

    }

    @Override
    public VerifAuditProblemDetailVo selectAuditProblemDetail(String deptId, String billDate, String dischargeDate, String dateType) {
        VerifAuditProblemDetailVo verifAuditProblemDetailVo = new VerifAuditProblemDetailVo();
        Map<String, VerifAuditProblemListVo> resultMap = new HashMap<>();
        verifAuditProblemDetailVo.setInsurancePolicySec(new ArrayList<>());
        verifAuditProblemDetailVo.setLogicSec(new ArrayList<>());
        verifAuditProblemDetailVo.setAbnormalBehaviorSec(new ArrayList<>());
        verifAuditProblemDetailVo.setStatisticalSec(new ArrayList<>());
        verifAuditProblemDetailVo.setClinicSec(new ArrayList<>());
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));
        Integer illegalNumber = 0;
        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            if (BusiConstants.IS_ILLEGAL_TRUE.equals(verifAuditBatch.getIsIllegal())) {
                illegalNumber++;
            }
            this.addAuditProblemDetail(verifAuditBatch, verifAuditProblemDetailVo);
        }
        verifAuditProblemDetailVo.setIllegalNumber(illegalNumber);
        this.dealVerifAuditProblemDetailPropertion(verifAuditProblemDetailVo);
        return verifAuditProblemDetailVo;
    }


    @Override
    public List<VerifAuditIllegalNameListVo> selectIllegalNameList(String deptId, String billDate, String dischargeDate, String dateType) {
        List<VerifAuditIllegalNameListVo> resultList = new ArrayList<>();
        Map<String, VerifAuditIllegalNameListVo> map = new HashMap<>();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));
        //处理全部违规名称
        VerifAuditIllegalNameListVo allVerifAuditIllegalNameListVo = new VerifAuditIllegalNameListVo();
        Integer allIllegal = 0;
        if (!ListUtil.isListEmpty(verifAuditBatches)) {
            for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
                if (BusiConstants.IS_ILLEGAL_TRUE.equals(verifAuditBatch.getIsIllegal())) {
                    allIllegal++;
                }
            }
            allVerifAuditIllegalNameListVo = new VerifAuditIllegalNameListVo();
            allVerifAuditIllegalNameListVo.setIllegalName("全部违规名称");
            allVerifAuditIllegalNameListVo.setIllegalNumber(allIllegal);
            allVerifAuditIllegalNameListVo.setIllegalProportion(NumberUtils.getFormatDouble(Double.valueOf(allIllegal) / verifAuditBatches.size()));
        } else {
            allVerifAuditIllegalNameListVo = new VerifAuditIllegalNameListVo();
            allVerifAuditIllegalNameListVo.setIllegalName("全部违规名称");
            allVerifAuditIllegalNameListVo.setIllegalNumber(allIllegal);
            allVerifAuditIllegalNameListVo.setIllegalProportion(0.00);
        }
        resultList.add(allVerifAuditIllegalNameListVo);
//处理其他诊断
        if (!ListUtil.isListEmpty(verifAuditBatches)) {
            for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
                for (VerifAuditBatchDetail verifAuditBatchDetail : verifAuditBatch.getVerifAuditBatchDetailList()) {
                    String verifCode = verifAuditBatchDetail.getVerifAuditRuleDictCode();
                    if (map.get(verifCode) != null) {
                        VerifAuditIllegalNameListVo verifAuditIllegalNameListVo = map.get(verifCode);
                        verifAuditIllegalNameListVo.setIllegalNumber(verifAuditIllegalNameListVo.getIllegalNumber() + 1);
                    } else {
                        VerifAuditIllegalNameListVo verifAuditIllegalNameListVo = new VerifAuditIllegalNameListVo();
                        verifAuditIllegalNameListVo.setIllegalCode(verifAuditBatchDetail.getVerifAuditRuleDictCode());
                        verifAuditIllegalNameListVo.setIllegalName(verifAuditBatchDetail.getVerifAuditRuleDictName());
                        verifAuditIllegalNameListVo.setIllegalNumber(1);
                        verifAuditIllegalNameListVo.setFirstTypeCode(verifAuditBatchDetail.getFirstAuditTypeCode());
                        verifAuditIllegalNameListVo.setFirstTypeName(verifAuditBatchDetail.getFirstAuditTypeName());
                        verifAuditIllegalNameListVo.setSecondTypeCode(verifAuditBatchDetail.getSecondAuditTypeCode());
                        verifAuditIllegalNameListVo.setSecondTypeName(verifAuditBatchDetail.getSecondAuditTypeName());
                        if (StringUtils.isNotEmpty(verifAuditBatchDetail.getVerifAuditRuleDictCode())) {
                            map.put(verifCode, verifAuditIllegalNameListVo);
                        }
                    }
                }
            }
        }
        ArrayList<VerifAuditIllegalNameListVo> otherVerifNames = new ArrayList<>(map.values());

        for (VerifAuditIllegalNameListVo verifAuditIllegalNameListVo : otherVerifNames) {
            verifAuditIllegalNameListVo.setIllegalProportion(NumberUtils.getFormatDouble(verifAuditIllegalNameListVo.getIllegalNumber() / Double.valueOf(allIllegal)));
        }
        resultList.addAll(otherVerifNames);
        return resultList;
    }

    @Override
    public List<VerifAuditMedicalList> selectAuditMedicalList(String deptId, String billDate, String dischargeDate, String illegalCode, String dateType) {
        Map<String, VerifAuditMedicalList> resultMap = new HashMap<>();
        List<VerifAuditMedicalList> resultList = new ArrayList<>();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        //联调查询dip结果
        List<VerifAuditBatch> verifAuditBatchesDip = verifAuditBatchMapper.selectVerifAuditBatchListAndDetailAndDip(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1), illegalCode);
        for (VerifAuditBatch verifAuditBatch : verifAuditBatchesDip) {
            if (verifAuditBatch.getHomePageDipLotInfo() != null) {
                VerifAuditMedicalList verifAuditMedicalList = this.CopyDIPDRGMedical(verifAuditBatch, BusiConstants.BUSI_CODE_GROUP_DIP);
                resultMap.put(verifAuditMedicalList.getAdmissionNo(), verifAuditMedicalList);
            }
        }
        //联调查询drg结果
        List<VerifAuditBatch> verifAuditBatchesDrg = verifAuditBatchMapper.selectVerifAuditBatchListAndDetailAndDrg(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1), illegalCode);
        for (VerifAuditBatch verifAuditBatch : verifAuditBatchesDrg) {
            if (verifAuditBatch.getHomePageDrgLotInfo() != null) {
                VerifAuditMedicalList verifAuditMedicalList = this.CopyDIPDRGMedical(verifAuditBatch, BusiConstants.BUSI_CODE_GROUP_DRG_RW);
                if (verifAuditMedicalList.getGroupCode() != null) {
                    resultMap.put(verifAuditMedicalList.getAdmissionNo(), verifAuditMedicalList);
                }
            }
        }
        resultList = new ArrayList<>(resultMap.values());
        return resultList;
    }

    @Override
    public VerifAuditMedicalDetailCalculateVo selectAuditHomepageCalculateDetail(String medicalHomePageId, String admissionNo) {
        VerifAuditMedicalDetailCalculateVo verifAuditMedicalDetailCalculateVo = new VerifAuditMedicalDetailCalculateVo();
        VerifAuditBatch queryAudit = new VerifAuditBatch();
        queryAudit.setObjOtherId(admissionNo);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchList(queryAudit);
        if (!ListUtil.isListEmpty(verifAuditBatches)) {
            verifAuditMedicalDetailCalculateVo.setVerifAuditBatch(verifAuditBatches.get(0));
        }
        VerifAuditBatchDetail queryAuditDetail = new VerifAuditBatchDetail();
        queryAuditDetail.setObjOtherId(admissionNo);
        List<VerifAuditBatchDetail> verifAuditBatchDetails = verifAuditBatchDetailService.selectVerifAuditBatchDetailList(queryAuditDetail);
        if (!ListUtil.isListEmpty(verifAuditBatchDetails)) {
            verifAuditMedicalDetailCalculateVo.setVerifAuditBatchDetails(verifAuditBatchDetails);
        }
        //处理费用列表
        List<VerifAuditFeeDetailListVo> verifAuditFeeDetailListVos = new ArrayList<>();
        if (!ListUtil.isListEmpty(verifAuditBatchDetails)) {
            for (VerifAuditBatchDetail verifAuditBatchDetail : verifAuditBatchDetails) {
                if (verifAuditBatchDetail.getAuditColumnCode() != null) {
                    VerifAuditFeeDetailListVo verifAuditFeeDetailListVo = new VerifAuditFeeDetailListVo();
                    BeanUtils.copyProperties(verifAuditBatchDetail, verifAuditFeeDetailListVo);
                    verifAuditFeeDetailListVos.add(verifAuditFeeDetailListVo);
                }
            }
        }
        verifAuditMedicalDetailCalculateVo.setVerifAuditFeeDetailListVos(verifAuditFeeDetailListVos);
        return verifAuditMedicalDetailCalculateVo;
    }

    @Override
    public DateVo selectAllDate(String type, String dateName) {
        DateVo dateVo = new DateVo();
        List<Date> dates = new ArrayList<>();
        if ("dischargeDate".equals(dateName)) {
            dates = verifAuditBatchMapper.selectDischargeDate();
        } else {
            dates = verifAuditBatchMapper.selectBillDate();
        }
        String[] types = new String[10];
        if (StringUtils.isEmpty(type)) {
            types[0] = "month";
            types[1] = "year";
        } else {
            types = type.split(",");
        }
        for (String dateType : types) {
            DateUtils.getDateVo(dateType, dates, dateVo);
        }
        return dateVo;
    }

    @Override
    public List<Map<String, String>> queryAllAdmission(List<VerifAuditMedicalList> verifAuditMedicalLists) {
        List<Map<String, String>> result = new ArrayList<>();
        //去除medicalHomePageId和AdmissionNo
        for (VerifAuditMedicalList verifAuditMedicalList : verifAuditMedicalLists) {
            HashMap<String, String> resultMap = new HashMap<>();
            resultMap.put("medicalHomePageId", String.valueOf(verifAuditMedicalList.getMedicalHomepageId()));
            resultMap.put("admissionNo", verifAuditMedicalList.getAdmissionNo());
            result.add(resultMap);
        }
        return result;
    }

    @Override
    public List<VerifAuditIllProblemPicVo> selectIllProblemPic(String deptId, String billDate, String dischargeDate, String dateType) {
        Map<String, VerifAuditIllProblemPicVo> resultMap = new HashMap<>();
        List<VerifAuditIllProblemPicVo> resultList = new ArrayList<>();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        //拿到所有结果
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));

        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            Date date = new Date();
            if (StringUtils.isNotEmpty(dischargeDate)) {
                date = verifAuditBatch.getDischargeDate();
            } else {
                date = verifAuditBatch.getBillDate();
            }
            String dateVo = DateUtils.getDateVo(dateType, date);
            String isIllegal = verifAuditBatch.getIsIllegal();
            if (BusiConstants.IS_ILLEGAL_TRUE.equals(isIllegal)) {
                if (StringUtils.isNotEmpty(dateVo)) {
                    if (resultMap.get(dateVo) != null) {
                        VerifAuditIllProblemPicVo verifAuditIllProblemPicVo = resultMap.get(dateVo);
                        verifAuditIllProblemPicVo.setIllegalNumber(verifAuditIllProblemPicVo.getIllegalNumber() + 1);
                    } else {
                        VerifAuditIllProblemPicVo verifAuditIllProblemPicVo = new VerifAuditIllProblemPicVo();
                        verifAuditIllProblemPicVo.setIllegalNumber(1);
                        verifAuditIllProblemPicVo.setDate(dateVo);
                        verifAuditIllProblemPicVo.setDateType(dateType);
                        resultMap.put(dateVo, verifAuditIllProblemPicVo);
                    }
                }
            }
        }
        resultList = new ArrayList<>(resultMap.values());
        return resultList;
    }

    @Override
    public List<VerifAuditIllDoctorPicVo> selectIllDoctorPic(String deptId, String billDate, String dischargeDate, String dateType) {
        Map<String, VerifAuditIllDoctorPicVo> resultMap = new HashMap<>();
        List<VerifAuditIllDoctorPicVo> resultList = new ArrayList<>();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        //拿到所有结果
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));
        //统计综合数据

        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            String doctorCode = verifAuditBatch.getDoctorCode();
            String isIllegal = verifAuditBatch.getIsIllegal();
            if (BusiConstants.IS_ILLEGAL_TRUE.equals(isIllegal)) {
                if (StringUtils.isNotEmpty(doctorCode)) {
                    if (resultMap.get(doctorCode) != null) {
                        VerifAuditIllDoctorPicVo verifAuditIllDoctorPicVo = resultMap.get(doctorCode);
                        verifAuditIllDoctorPicVo.setIllegalNumber(verifAuditIllDoctorPicVo.getIllegalNumber() + 1);
                    } else {
                        VerifAuditIllDoctorPicVo verifAuditIllDoctorPicVo = new VerifAuditIllDoctorPicVo();
                        verifAuditIllDoctorPicVo.setIllegalNumber(1);
                        verifAuditIllDoctorPicVo.setDoctorCode(doctorCode);
                        verifAuditIllDoctorPicVo.setDoctorName(verifAuditBatch.getDoctorName());
                        verifAuditIllDoctorPicVo.setDateType(dateType);

                        if (StringUtils.isNotEmpty(dischargeDate)) {
                            verifAuditIllDoctorPicVo.setDate(DateUtils.getDateVo(dateType, verifAuditBatch.getDischargeDate()));
                        } else {
                            verifAuditIllDoctorPicVo.setDate(DateUtils.getDateVo(dateType, verifAuditBatch.getDischargeDate()));
                        }
                        resultMap.put(doctorCode, verifAuditIllDoctorPicVo);
                    }
                }
            }
        }
        resultList = new ArrayList<>(resultMap.values());
        return resultList;
    }

    @Override
    public VerifAuditFeeDetailVo selectAuditFeeDetail(String deptId, String billDate, String dischargeDate, String dateType) {
        VerifAuditFeeDetailVo verifAuditFeeDetailVo = new VerifAuditFeeDetailVo();
        Map<String, VerifAuditFeeListVo> resultMap = new HashMap<>();
        verifAuditFeeDetailVo.setInsurancePolicySec(new ArrayList<>());
        verifAuditFeeDetailVo.setLogicSec(new ArrayList<>());
        verifAuditFeeDetailVo.setAbnormalBehaviorSec(new ArrayList<>());
        verifAuditFeeDetailVo.setStatisticalSec(new ArrayList<>());
        verifAuditFeeDetailVo.setClinicSec(new ArrayList<>());
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));
        BigDecimal totalIllegalAmount = new BigDecimal(0);
        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            if (BusiConstants.IS_ILLEGAL_TRUE.equals(verifAuditBatch.getIsIllegal())) {
                BigDecimal amountIllegal = verifAuditBatch.getTotalAmountIllegal();
                if (amountIllegal != null) {
                    totalIllegalAmount = totalIllegalAmount.add(amountIllegal);
                }
            }
            this.addAuditFeeDetail(verifAuditBatch, verifAuditFeeDetailVo);
        }
        verifAuditFeeDetailVo.setIllegalTotalAmount(totalIllegalAmount);
        this.dealVerifAuditFeeDetailPropertion(verifAuditFeeDetailVo);
        return verifAuditFeeDetailVo;
    }

    @Override
    public List<VerifAuditIllFeePicVo> selectIllFeePic(String deptId, String billDate, String dischargeDate, String dateType) {
        Map<String, VerifAuditIllFeePicVo> resultMap = new HashMap<>();
        List<VerifAuditIllFeePicVo> resultList = new ArrayList<>();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        //拿到所有结果
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));

        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            Date date = new Date();
            if (StringUtils.isNotEmpty(dischargeDate)) {
                date = verifAuditBatch.getDischargeDate();
            } else {
                date = verifAuditBatch.getBillDate();
            }
            String dateVo = DateUtils.getDateVo(dateType, date);
            String isIllegal = verifAuditBatch.getIsIllegal();
            if (BusiConstants.IS_ILLEGAL_TRUE.equals(isIllegal)) {
                if (StringUtils.isNotEmpty(dateVo)) {
                    if (resultMap.get(dateVo) != null) {
                        VerifAuditIllFeePicVo verifAuditIllFeePicVo = resultMap.get(dateVo);
                        BigDecimal illegalAmount = verifAuditBatch.getTotalAmountIllegal();
                        if (illegalAmount != null) {
                            verifAuditIllFeePicVo.setIllegalTotalAmount(verifAuditIllFeePicVo.getIllegalTotalAmount().add(illegalAmount));
                        }
                    } else {
                        VerifAuditIllFeePicVo verifAuditIllFeePicVo = new VerifAuditIllFeePicVo();
                        verifAuditIllFeePicVo.setIllegalTotalAmount(new BigDecimal(0));
                        verifAuditIllFeePicVo.setDate(dateVo);
                        verifAuditIllFeePicVo.setDateType(dateType);
                        BigDecimal illegalAmount = verifAuditBatch.getTotalAmountIllegal();
                        if (illegalAmount != null) {
                            verifAuditIllFeePicVo.setIllegalTotalAmount(verifAuditIllFeePicVo.getIllegalTotalAmount().add(illegalAmount));
                        }
                        resultMap.put(dateVo, verifAuditIllFeePicVo);
                    }
                }
            }
        }
        resultList = new ArrayList<>(resultMap.values());

        return resultList;
    }

    @Override
    public List<VerifAuditIllFeeDoctorPicVo> selectIllFeeDoctorPic(String deptId, String billDate, String dischargeDate, String dateType) {
        Map<String, VerifAuditIllFeeDoctorPicVo> resultMap = new HashMap<>();
        List<VerifAuditIllFeeDoctorPicVo> resultList = new ArrayList<>();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        //拿到所有结果
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));
        //统计综合数据

        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            String doctorCode = verifAuditBatch.getDoctorCode();
            String isIllegal = verifAuditBatch.getIsIllegal();
            if (BusiConstants.IS_ILLEGAL_TRUE.equals(isIllegal)) {
                if (StringUtils.isNotEmpty(doctorCode)) {
                    if (resultMap.get(doctorCode) != null) {
                        VerifAuditIllFeeDoctorPicVo verifAuditIllFeeDoctorPicVo = resultMap.get(doctorCode);
                        BigDecimal illegalAmount = verifAuditBatch.getTotalAmountIllegal();
                        if (illegalAmount != null) {
                            verifAuditIllFeeDoctorPicVo.setIllegalAmount(verifAuditIllFeeDoctorPicVo.getIllegalAmount().add(illegalAmount));
                        }
                    } else {
                        VerifAuditIllFeeDoctorPicVo verifAuditIllFeeDoctorPicVo = new VerifAuditIllFeeDoctorPicVo();
                        verifAuditIllFeeDoctorPicVo.setIllegalAmount(new BigDecimal(0));
                        BigDecimal illegalAmount = verifAuditBatch.getTotalAmountIllegal();
                        if (illegalAmount != null) {
                            verifAuditIllFeeDoctorPicVo.setIllegalAmount(verifAuditIllFeeDoctorPicVo.getIllegalAmount().add(illegalAmount));
                        }
                        verifAuditIllFeeDoctorPicVo.setDoctorCode(doctorCode);
                        verifAuditIllFeeDoctorPicVo.setDoctorName(verifAuditBatch.getDoctorName());
                        verifAuditIllFeeDoctorPicVo.setDateType(dateType);
                        if (StringUtils.isNotEmpty(dischargeDate)) {
                            verifAuditIllFeeDoctorPicVo.setDate(DateUtils.getDateVo(dateType, verifAuditBatch.getDischargeDate()));
                        } else {
                            verifAuditIllFeeDoctorPicVo.setDate(DateUtils.getDateVo(dateType, verifAuditBatch.getDischargeDate()));
                        }
                        resultMap.put(doctorCode, verifAuditIllFeeDoctorPicVo);
                    }
                }
            }
        }
        resultList = new ArrayList<>(resultMap.values());
        return resultList;
    }

    @Override
    public List<VerifAuditIllegalNameFeeListVo> selectIllegalFeeNameList(String deptId, String billDate, String dischargeDate, String dateType) {
        List<VerifAuditIllegalNameFeeListVo> resultList = new ArrayList<>();
        Map<String, VerifAuditIllegalNameFeeListVo> map = new HashMap<>();
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));
        //处理全部违规名称
        VerifAuditIllegalNameFeeListVo allVerifAuditIllegalNameFeeListVo = new VerifAuditIllegalNameFeeListVo();
        BigDecimal allIllegalAmount = new BigDecimal(0);
        BigDecimal totalAmount = new BigDecimal(0);
        if (!ListUtil.isListEmpty(verifAuditBatches)) {
            for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
                totalAmount.add(verifAuditBatch.getTotalAmount());
                if (BusiConstants.IS_ILLEGAL_TRUE.equals(verifAuditBatch.getIsIllegal())) {
                    BigDecimal amountIllegal = verifAuditBatch.getTotalAmountIllegal();
                    allIllegalAmount.add(amountIllegal);
                }
            }
            allVerifAuditIllegalNameFeeListVo = new VerifAuditIllegalNameFeeListVo();
            allVerifAuditIllegalNameFeeListVo.setIllegalName("全部违规名称");
            allVerifAuditIllegalNameFeeListVo.setIllegalAmount(allIllegalAmount);
            if (totalAmount.compareTo(new BigDecimal(0)) != 0) {
                allVerifAuditIllegalNameFeeListVo.setIllegalProportion(allIllegalAmount.divide(totalAmount, 4, BigDecimal.ROUND_HALF_UP));
            }
        } else {
            allVerifAuditIllegalNameFeeListVo = new VerifAuditIllegalNameFeeListVo();
            allVerifAuditIllegalNameFeeListVo.setIllegalName("全部违规名称");
            allVerifAuditIllegalNameFeeListVo.setLastIllegalAmount(new BigDecimal(0));
            allVerifAuditIllegalNameFeeListVo.setIllegalProportion(new BigDecimal(0));
        }
        resultList.add(allVerifAuditIllegalNameFeeListVo);
//处理其他诊断
        if (!ListUtil.isListEmpty(verifAuditBatches)) {
            for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
                for (VerifAuditBatchDetail verifAuditBatchDetail : verifAuditBatch.getVerifAuditBatchDetailList()) {
                    String verifCode = verifAuditBatchDetail.getVerifAuditRuleDictCode();
                    if (map.get(verifCode) != null) {
                        VerifAuditIllegalNameFeeListVo VerifAuditIllegalNameFeeListVo = map.get(verifCode);
                        BigDecimal amountIllegal = verifAuditBatch.getTotalAmountIllegal();
                        if (amountIllegal != null) {
                            VerifAuditIllegalNameFeeListVo.setIllegalAmount(VerifAuditIllegalNameFeeListVo.getIllegalAmount().add(amountIllegal));
                        }
                    } else {
                        VerifAuditIllegalNameFeeListVo verifAuditIllegalNameFeeListVo = new VerifAuditIllegalNameFeeListVo();
                        verifAuditIllegalNameFeeListVo.setIllegalCode(verifAuditBatchDetail.getVerifAuditRuleDictCode());
                        verifAuditIllegalNameFeeListVo.setIllegalName(verifAuditBatchDetail.getVerifAuditRuleDictName());
                        BigDecimal amountIllegal = verifAuditBatch.getTotalAmountIllegal();
                        verifAuditIllegalNameFeeListVo.setIllegalAmount(new BigDecimal(0));
                        if (amountIllegal != null) {
                            verifAuditIllegalNameFeeListVo.setIllegalAmount(verifAuditIllegalNameFeeListVo.getIllegalAmount().add(amountIllegal));
                        }
                        verifAuditIllegalNameFeeListVo.setFirstTypeCode(verifAuditBatchDetail.getFirstAuditTypeCode());
                        verifAuditIllegalNameFeeListVo.setFirstTypeName(verifAuditBatchDetail.getFirstAuditTypeName());
                        verifAuditIllegalNameFeeListVo.setSecondTypeCode(verifAuditBatchDetail.getSecondAuditTypeCode());
                        verifAuditIllegalNameFeeListVo.setSecondTypeName(verifAuditBatchDetail.getSecondAuditTypeName());
                        if (StringUtils.isNotEmpty(verifAuditBatchDetail.getVerifAuditRuleDictCode())) {
                            map.put(verifCode, verifAuditIllegalNameFeeListVo);
                        }
                    }
                }
            }
        }
        ArrayList<VerifAuditIllegalNameFeeListVo> otherVerifNames = new ArrayList<>(map.values());

        for (VerifAuditIllegalNameFeeListVo VerifAuditIllegalNameFeeListVo : otherVerifNames) {
            if (allIllegalAmount.compareTo(new BigDecimal(0)) != 0) {
                VerifAuditIllegalNameFeeListVo.setIllegalProportion(VerifAuditIllegalNameFeeListVo.getIllegalAmount().divide(allIllegalAmount, 4, BigDecimal.ROUND_HALF_UP));
            } else {
                VerifAuditIllegalNameFeeListVo.setIllegalProportion(new BigDecimal(0));
            }
        }
        resultList.addAll(otherVerifNames);
        return resultList;
    }

    @Override
    public List<VerifAuditFeeListVo> selectVerifFeeList(String deptId, String billDate, String dischargeDate, String dateType) {
        Map<String, VerifAuditFeeListVo> resultMap = new HashMap<>();
//        VerifAuditFeeListVo allVerifProListVo = new VerifAuditFeeListVo();
//        allVerifProListVo.setDeptName("全部科室");
//        resultMap.put("allDept", allVerifProListVo);
        List<String> billDateList = new ArrayList<>();
        List<String> dischargeDateList = new ArrayList<>();
        billDateList = DateUtils.getDateByRange(billDate, dateType);
        dischargeDateList = DateUtils.getDateByRange(dischargeDate, dateType);
        List<VerifAuditBatch> verifAuditBatches = verifAuditBatchMapper.selectVerifAuditBatchListAndDetail(deptId, billDateList.get(0), billDateList.get(1), dischargeDateList.get(0), dischargeDateList.get(1));

        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            this.dealVerifFeeList(resultMap, verifAuditBatch, new VerifAuditFeeListVo());
        }
        //处理占比环比
        List<VerifAuditFeeListVo> resultList = new ArrayList<>(resultMap.values());
        this.calculateFeeListProportion(resultList, resultMap.get("allDept"));
        return resultList;
    }

    //处理审核违规列表费用占比
    private void calculateFeeListProportion(List<VerifAuditFeeListVo> verifAuditFeeListVos, VerifAuditFeeListVo allDept) {
        if (allDept != null) {
            BigDecimal illegalTotalAmount = allDept.getIllegalTotalAmount();
            BigDecimal insurancePolicyTotalAmount = allDept.getInsurancePolicyTotalAmount();
            BigDecimal logicTotalAmount = allDept.getLogicTotalAmount();
            BigDecimal abnormalBehaviorTotalAmount = allDept.getAbnormalBehaviorTotalAmount();
            BigDecimal clinicTotalAmount = allDept.getClinicTotalAmount();
            BigDecimal statisticalTotalAmount = allDept.getStatisticalTotalAmount();
            if (!ListUtil.isListEmpty(verifAuditFeeListVos)) {
                for (VerifAuditFeeListVo verifAuditFeeListVo : verifAuditFeeListVos) {
                    if (illegalTotalAmount.compareTo(new BigDecimal(0)) != 0) {
                        verifAuditFeeListVo.setIllegalFeeProportion(verifAuditFeeListVo.getIllegalTotalAmount().divide(illegalTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                    }
                    if (illegalTotalAmount.compareTo(new BigDecimal(0)) != 0) {
                        verifAuditFeeListVo.setInsurancePolicyFeeProportion(verifAuditFeeListVo.getInsurancePolicyTotalAmount().divide(insurancePolicyTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                    }
                    if (illegalTotalAmount.compareTo(new BigDecimal(0)) != 0) {
                        verifAuditFeeListVo.setLogicFeeProportion(verifAuditFeeListVo.getLogicTotalAmount().divide(logicTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                    }
                    if (illegalTotalAmount.compareTo(new BigDecimal(0)) != 0) {
                        verifAuditFeeListVo.setAbnormalBehaviorFeeProportion(verifAuditFeeListVo.getAbnormalBehaviorTotalAmount().divide(abnormalBehaviorTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                    }
                    if (illegalTotalAmount.compareTo(new BigDecimal(0)) != 0) {
                        verifAuditFeeListVo.setClinicFeeProportion(verifAuditFeeListVo.getClinicTotalAmount().divide(clinicTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                    }
                    if (illegalTotalAmount.compareTo(new BigDecimal(0)) != 0) {
                        verifAuditFeeListVo.setStatisticalFeeProportion(verifAuditFeeListVo.getStatisticalTotalAmount().divide(statisticalTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                    }
                }
            }
        }
    }

    //处理审核违规费用情况列表
    private void dealVerifFeeList(Map<String, VerifAuditFeeListVo> resultMap, VerifAuditBatch
            verifAuditBatch, VerifAuditFeeListVo allVerifProListVo) {
        String deptCode = verifAuditBatch.getDeptCode();
        if (deptCode != null) {
            if (resultMap.get(deptCode) != null) {
                VerifAuditFeeListVo verifProList = resultMap.get(deptCode);
                VerifAuditFeeListVo verifAuditFeeListVo = this.addVerifAuditFeeListVo(verifAuditBatch, verifProList);
                VerifAuditFeeListVo auditFeeListVo = this.addVerifAuditFeeListVo(verifAuditBatch, resultMap.get("allDept"));
                resultMap.put("allDept", auditFeeListVo);
                resultMap.put(verifProList.getDeptCode(), verifAuditFeeListVo);
            } else {
                VerifAuditFeeListVo verifProList = new VerifAuditFeeListVo();
                verifProList.setMedicalHomeTotalAmount(new BigDecimal(0));
                verifProList.setDischargeTotalAmount(new BigDecimal(0));
                verifProList.setIllegalTotalAmount(new BigDecimal(0));
                verifProList.setDeptCode(verifAuditBatch.getDeptCode());
                verifProList.setDeptId(verifAuditBatch.getDeptId());
                verifProList.setDeptName(verifAuditBatch.getDeptName());
                verifProList.setAbnormalBehaviorTotalAmount(new BigDecimal(0));
                verifProList.setInsurancePolicyTotalAmount(new BigDecimal(0));
                verifProList.setLogicTotalAmount(new BigDecimal(0));
                verifProList.setStatisticalTotalAmount(new BigDecimal(0));
                verifProList.setClinicTotalAmount(new BigDecimal(0));
                VerifAuditFeeListVo verifAuditFeeListVo = this.addVerifAuditFeeListVo(verifAuditBatch, verifProList);
                resultMap.put(verifProList.getDeptCode(), verifAuditFeeListVo);
                if (resultMap.get("allDept") == null) {
                    VerifAuditFeeListVo verifAllProList = new VerifAuditFeeListVo();
                    verifAllProList.setMedicalHomeTotalAmount(new BigDecimal(0));
                    verifAllProList.setDischargeTotalAmount(new BigDecimal(0));
                    verifAllProList.setIllegalTotalAmount(new BigDecimal(0));
                    verifAllProList.setDeptName("全部科室");
                    verifAllProList.setAbnormalBehaviorTotalAmount(new BigDecimal(0));
                    verifAllProList.setInsurancePolicyTotalAmount(new BigDecimal(0));
                    verifAllProList.setLogicTotalAmount(new BigDecimal(0));
                    verifAllProList.setStatisticalTotalAmount(new BigDecimal(0));
                    verifAllProList.setClinicTotalAmount(new BigDecimal(0));
//    verifAllProList = this.addVerifAuditFeeListVo(verifAuditBatch, verifAllProList);
                    resultMap.put("allDept", verifAllProList);
                }
                VerifAuditFeeListVo auditFeeListVo = this.addVerifAuditFeeListVo(verifAuditBatch, resultMap.get("allDept"));
                resultMap.put("allDept", auditFeeListVo);
            }
        }
    }

    //添加数据到审核费用列表中
    private VerifAuditFeeListVo addVerifAuditFeeListVo(VerifAuditBatch verifAuditBatch, VerifAuditFeeListVo verifProListVo) {
        //医保病例总费用
        BigDecimal totalAmount = verifAuditBatch.getTotalAmount();
        if (totalAmount != null) {
            verifProListVo.setMedicalHomeTotalAmount(verifProListVo.getMedicalHomeTotalAmount().add(totalAmount));
        }
        //出院病例总费用
        if (BusiConstants.IS_DISCHARGE_TRUE.equals(verifAuditBatch.getIsDischarge())) {
            if (totalAmount != null) {
                verifProListVo.setDischargeTotalAmount(verifProListVo.getDischargeTotalAmount().add(totalAmount));
            }
        }
        if (BusiConstants.IS_ILLEGAL_TRUE.equals(verifAuditBatch.getIsIllegal())) {
            BigDecimal totalAmountIllegal = verifAuditBatch.getTotalAmountIllegal();
            if (totalAmountIllegal != null) {
                verifProListVo.setIllegalTotalAmount(verifProListVo.getIllegalTotalAmount().add(totalAmountIllegal));
            }
        }
        List<VerifAuditBatchDetail> verifAuditBatchDetailList = verifAuditBatch.getVerifAuditBatchDetailList();
        if (!ListUtil.isListEmpty(verifAuditBatchDetailList)) {
            for (VerifAuditBatchDetail verifAuditBatchDetail : verifAuditBatchDetailList) {
                BigDecimal illegalAmount = verifAuditBatchDetail.getIllegalAmount();
                if (illegalAmount != null) {
                    if (BusiConstants.AUDIT_RULE_FIRST_CODE_1000.equals(verifAuditBatchDetail.getFirstAuditTypeCode())) {
                        verifProListVo.setInsurancePolicyTotalAmount(verifProListVo.getInsurancePolicyTotalAmount().add(illegalAmount));
                    }
                    if (BusiConstants.AUDIT_RULE_FIRST_CODE_2000.equals(verifAuditBatchDetail.getFirstAuditTypeCode())) {
                        verifProListVo.setInsurancePolicyTotalAmount(verifProListVo.getLogicTotalAmount().add(illegalAmount));
                    }
                    if (BusiConstants.AUDIT_RULE_FIRST_CODE_3000.equals(verifAuditBatchDetail.getFirstAuditTypeCode())) {
                        verifProListVo.setInsurancePolicyTotalAmount(verifProListVo.getAbnormalBehaviorTotalAmount().add(illegalAmount));
                    }
                    if (BusiConstants.AUDIT_RULE_FIRST_CODE_4000.equals(verifAuditBatchDetail.getFirstAuditTypeCode())) {
                        verifProListVo.setInsurancePolicyTotalAmount(verifProListVo.getClinicTotalAmount().add(illegalAmount));
                    }
                    if (BusiConstants.AUDIT_RULE_FIRST_CODE_5000.equals(verifAuditBatchDetail.getFirstAuditTypeCode())) {
                        verifProListVo.setInsurancePolicyTotalAmount(verifProListVo.getStatisticalTotalAmount().add(illegalAmount));
                    }
                }
            }
        }
        return verifProListVo;
    }


    /*计算审核费用详情信息占比*/
    private void dealVerifAuditFeeDetailPropertion(VerifAuditFeeDetailVo verifAuditFeeDetailVo) {
        BigDecimal illegalTotalAmount = verifAuditFeeDetailVo.getIllegalTotalAmount();
        if (illegalTotalAmount.compareTo(new BigDecimal(0)) != 0) {
            BigDecimal insurancePolicyAmount = verifAuditFeeDetailVo.getInsurancePolicyAmount();
            if (insurancePolicyAmount != null) {
                verifAuditFeeDetailVo.setInsurancePolicyProportion(insurancePolicyAmount.divide(illegalTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                this.dealVerifAuditProDetSecFeePropertion(insurancePolicyAmount, verifAuditFeeDetailVo.getInsurancePolicySec());
            }
            BigDecimal logicAmount = verifAuditFeeDetailVo.getLogicAmount();
            if (logicAmount != null) {
                verifAuditFeeDetailVo.setLogicProportion(logicAmount.divide(illegalTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                this.dealVerifAuditProDetSecFeePropertion(logicAmount, verifAuditFeeDetailVo.getLogicSec());
            }
            BigDecimal abnormalBehaviorAmount = verifAuditFeeDetailVo.getAbnormalBehaviorAmount();
            if (abnormalBehaviorAmount != null) {
                verifAuditFeeDetailVo.setAbnormalBehaviorProportion(abnormalBehaviorAmount.divide(illegalTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                this.dealVerifAuditProDetSecFeePropertion(abnormalBehaviorAmount, verifAuditFeeDetailVo.getAbnormalBehaviorSec());
            }
            BigDecimal clinicAmount = verifAuditFeeDetailVo.getClinicAmount();
            if (clinicAmount != null) {
                verifAuditFeeDetailVo.setClinicProportion(clinicAmount.divide(illegalTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                this.dealVerifAuditProDetSecFeePropertion(clinicAmount, verifAuditFeeDetailVo.getClinicSec());
            }
            BigDecimal statisticalAmount = verifAuditFeeDetailVo.getStatisticalAmount();
            if (statisticalAmount != null) {
                verifAuditFeeDetailVo.setStatisticalProportion(statisticalAmount.divide(illegalTotalAmount, 4, BigDecimal.ROUND_HALF_UP));
                this.dealVerifAuditProDetSecFeePropertion(statisticalAmount, verifAuditFeeDetailVo.getStatisticalSec());
            }
        }
    }

    //计算费用二级部分占比
    private void dealVerifAuditProDetSecFeePropertion(BigDecimal
                                                              clinicAmount, List<VerifAuditSecondTypeFeeVo> secondTypeVos) {
        for (VerifAuditSecondTypeFeeVo verifAuditSecondTypeFeeVo : secondTypeVos) {
            verifAuditSecondTypeFeeVo.setIllegalProportion(verifAuditSecondTypeFeeVo.getIllegalAmount().divide(clinicAmount, 4, BigDecimal.ROUND_HALF_UP));
        }
    }

    /*添加审核费用部分详情计算信息*/
    private void addAuditFeeDetail(VerifAuditBatch verifAuditBatch, VerifAuditFeeDetailVo
            verifAuditFeeDetailVo) {
        List<VerifAuditBatchDetail> verifAuditBatchDetailList = verifAuditBatch.getVerifAuditBatchDetailList();
        if (!ListUtil.isListEmpty(verifAuditBatchDetailList)) {
            for (VerifAuditBatchDetail verifAuditBatchDetail : verifAuditBatchDetailList) {
                String firstAuditTypeCode = verifAuditBatchDetail.getFirstAuditTypeCode();
                this.addAuditFeeTypeCode(firstAuditTypeCode, verifAuditBatchDetail, verifAuditFeeDetailVo);
            }
        }
    }

    /*审核费用部分添加二级数据*/
    private void addAuditFeeTypeCode(String firstAuditTypeCode, VerifAuditBatchDetail
            verifAuditBatchDetail, VerifAuditFeeDetailVo verifAuditFeeDetailVo) {
        if (BusiConstants.AUDIT_RULE_FIRST_CODE_1000.equals(firstAuditTypeCode)) {
            BigDecimal insurancePolicyAmount = verifAuditFeeDetailVo.getInsurancePolicyAmount();
            BigDecimal illegalAmount = verifAuditBatchDetail.getIllegalAmount();
            verifAuditFeeDetailVo.setInsurancePolicyAmount(illegalAmount == null ? insurancePolicyAmount : insurancePolicyAmount.add(illegalAmount));
            VerifAuditSecondTypeFeeVo verifAuditSecondTypeFeeVo = this.judgeContainSecondFee(verifAuditFeeDetailVo.getInsurancePolicySec(), firstAuditTypeCode, verifAuditBatchDetail);
            if (verifAuditSecondTypeFeeVo == null) {
                VerifAuditSecondTypeFeeVo secondTypeVo = this.getVerifSecondTypeFeeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeFeeVo> insurancePolicySec = verifAuditFeeDetailVo.getInsurancePolicySec();
                insurancePolicySec.add(secondTypeVo);
                verifAuditFeeDetailVo.setInsurancePolicySec(insurancePolicySec);
            }

        } else if (BusiConstants.AUDIT_RULE_FIRST_CODE_2000.equals(firstAuditTypeCode)) {
            BigDecimal logicAmount = verifAuditFeeDetailVo.getLogicAmount();
            BigDecimal illegalAmount = verifAuditBatchDetail.getIllegalAmount();
            verifAuditFeeDetailVo.setLogicAmount(illegalAmount == null ? logicAmount : logicAmount.add(illegalAmount));
            VerifAuditSecondTypeFeeVo verifAuditSecondTypeFeeVo = this.judgeContainSecondFee(verifAuditFeeDetailVo.getLogicSec(), firstAuditTypeCode, verifAuditBatchDetail);
            if (verifAuditSecondTypeFeeVo == null) {
                VerifAuditSecondTypeFeeVo secondTypeVo = this.getVerifSecondTypeFeeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeFeeVo> logicSec = verifAuditFeeDetailVo.getLogicSec();
                logicSec.add(secondTypeVo);
                verifAuditFeeDetailVo.setLogicSec(logicSec);
            }
        } else if (BusiConstants.AUDIT_RULE_FIRST_CODE_3000.equals(firstAuditTypeCode)) {
            BigDecimal abnormalBehaviorAmount = verifAuditFeeDetailVo.getAbnormalBehaviorAmount();
            BigDecimal illegalAmount = verifAuditBatchDetail.getIllegalAmount();
            verifAuditFeeDetailVo.setAbnormalBehaviorAmount(illegalAmount == null ? abnormalBehaviorAmount : abnormalBehaviorAmount.add(illegalAmount));
            VerifAuditSecondTypeFeeVo verifAuditSecondTypeFeeVo = this.judgeContainSecondFee(verifAuditFeeDetailVo.getAbnormalBehaviorSec(), firstAuditTypeCode, verifAuditBatchDetail);
            if (verifAuditSecondTypeFeeVo == null) {
                VerifAuditSecondTypeFeeVo secondTypeVo = this.getVerifSecondTypeFeeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeFeeVo> abnormalBehaviorSec = verifAuditFeeDetailVo.getAbnormalBehaviorSec();
                abnormalBehaviorSec.add(secondTypeVo);
                verifAuditFeeDetailVo.setAbnormalBehaviorSec(abnormalBehaviorSec);
            }
        } else if (BusiConstants.AUDIT_RULE_FIRST_CODE_4000.equals(firstAuditTypeCode)) {
            BigDecimal clinicAmount = verifAuditFeeDetailVo.getClinicAmount();
            BigDecimal illegalAmount = verifAuditBatchDetail.getIllegalAmount();
            verifAuditFeeDetailVo.setClinicAmount(illegalAmount == null ? clinicAmount : clinicAmount.add(illegalAmount));
            VerifAuditSecondTypeFeeVo verifAuditSecondTypeFeeVo = this.judgeContainSecondFee(verifAuditFeeDetailVo.getClinicSec(), firstAuditTypeCode, verifAuditBatchDetail);
            if (verifAuditSecondTypeFeeVo == null) {
                VerifAuditSecondTypeFeeVo secondTypeVo = this.getVerifSecondTypeFeeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeFeeVo> clinicSec = verifAuditFeeDetailVo.getClinicSec();
                clinicSec.add(secondTypeVo);
                verifAuditFeeDetailVo.setClinicSec(clinicSec);
            }
        } else if (BusiConstants.AUDIT_RULE_FIRST_CODE_5000.equals(firstAuditTypeCode)) {
            BigDecimal statisticalAmount = verifAuditFeeDetailVo.getStatisticalAmount();
            BigDecimal illegalAmount = verifAuditBatchDetail.getIllegalAmount();
            verifAuditFeeDetailVo.setStatisticalAmount(illegalAmount == null ? statisticalAmount : statisticalAmount.add(illegalAmount));
            VerifAuditSecondTypeFeeVo verifAuditSecondTypeFeeVo = this.judgeContainSecondFee(verifAuditFeeDetailVo.getStatisticalSec(), firstAuditTypeCode, verifAuditBatchDetail);
            if (verifAuditSecondTypeFeeVo == null) {
                VerifAuditSecondTypeFeeVo secondTypeVo = this.getVerifSecondTypeFeeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeFeeVo> statisticalSec = verifAuditFeeDetailVo.getStatisticalSec();
                statisticalSec.add(secondTypeVo);
                verifAuditFeeDetailVo.setStatisticalSec(statisticalSec);
            }
        }
    }

    //获取默认二级分类
    private VerifAuditSecondTypeFeeVo getVerifSecondTypeFeeVo(VerifAuditBatchDetail
                                                                      verifAuditBatchDetail) {
        VerifAuditSecondTypeFeeVo verifAuditSecondTypeFeeVo = new VerifAuditSecondTypeFeeVo();
        verifAuditSecondTypeFeeVo.setFirstTypeCode(verifAuditBatchDetail.getFirstAuditTypeCode());
        verifAuditSecondTypeFeeVo.setFirstTypeName(verifAuditBatchDetail.getFirstAuditTypeName());
        verifAuditSecondTypeFeeVo.setSecondTypeCode(verifAuditBatchDetail.getSecondAuditTypeCode());
        verifAuditSecondTypeFeeVo.setSecondTypeName(verifAuditBatchDetail.getSecondAuditTypeName());
        verifAuditSecondTypeFeeVo.setIllegalAmount(verifAuditBatchDetail.getIllegalAmount() == null ? new BigDecimal(0) : verifAuditBatchDetail.getIllegalAmount());
        return verifAuditSecondTypeFeeVo;
    }

    /*判断二级分类是否包含*/
    private VerifAuditSecondTypeFeeVo judgeContainSecondFee
    (List<VerifAuditSecondTypeFeeVo> secondTypeVos, String firstCode, VerifAuditBatchDetail
            verifAuditBatchDetail) {
        if (ListUtil.isListEmpty(secondTypeVos)) {
            return null;
        }
        for (VerifAuditSecondTypeFeeVo verifAuditSecondTypeVo : secondTypeVos) {
            if (verifAuditSecondTypeVo.getFirstTypeCode().equals(firstCode)) {
                BigDecimal illegalAmount = verifAuditBatchDetail.getIllegalAmount();
                if (illegalAmount != null) {
                    verifAuditSecondTypeVo.setIllegalAmount(verifAuditSecondTypeVo.getIllegalAmount().add(illegalAmount));
                }
                return verifAuditSecondTypeVo;
            }
        }
        return null;
    }

    //复制审核违规列表信息（违规问题）
    private VerifAuditMedicalList CopyDIPDRGMedical(VerifAuditBatch verifAuditBatch, String type) {
        if (BusiConstants.BUSI_CODE_GROUP_DIP.equals(type)) {
            VerifAuditMedicalList verifAuditMedicalList = new VerifAuditMedicalList();
            verifAuditMedicalList.setAdmissionNo(verifAuditBatch.getObjOtherId());
            verifAuditMedicalList.setMedicalHomepageId(verifAuditBatch.getObjId());
            verifAuditMedicalList.setMedicalRecordId(verifAuditBatch.getObjOtherNbr());

            verifAuditMedicalList.setDeptCode(verifAuditBatch.getDeptCode());
            verifAuditMedicalList.setDeptName(verifAuditBatch.getDeptName());
            verifAuditMedicalList.setDoctorCode(verifAuditBatch.getDoctorCode());
            verifAuditMedicalList.setDoctorName(verifAuditBatch.getDoctorName());
            verifAuditMedicalList.setDischargeDate(verifAuditBatch.getDischargeDate());
            VerifAuditBatchDetail verifAuditBatchDetail = verifAuditBatch.getVerifAuditBatchDetailList().get(0);
            verifAuditMedicalList.setIllegalFee(verifAuditBatchDetail.getIllegalAmount());
            verifAuditMedicalList.setTipMsg(verifAuditBatchDetail.getAuditMsg());
            HomePageDipLotInfo homePageDipLotInfo = verifAuditBatch.getHomePageDipLotInfo();
            verifAuditMedicalList.setGroupCode(homePageDipLotInfo.getDipDiseCode());
            verifAuditMedicalList.setGroupName(homePageDipLotInfo.getDipDiseName());
            verifAuditMedicalList.setSettleCode(homePageDipLotInfo.getSettCode());
            verifAuditMedicalList.setSettleName(homePageDipLotInfo.getSettName());
            verifAuditMedicalList.setMainDiagCode(homePageDipLotInfo.getDiagCode());
            verifAuditMedicalList.setMainDiagName(homePageDipLotInfo.getDiagName());
            verifAuditMedicalList.setMainOperCode(homePageDipLotInfo.getOperCode());
            verifAuditMedicalList.setMainOperName(homePageDipLotInfo.getOperName());
            verifAuditMedicalList.setInsuranceTypeCode(homePageDipLotInfo.getPayMethodCode());
            verifAuditMedicalList.setInsuranceTypeName(homePageDipLotInfo.getPayMethodName());
            return verifAuditMedicalList;
        } else if (BusiConstants.BUSI_CODE_GROUP_DRG_RW.equals(type)) {
            VerifAuditMedicalList verifAuditMedicalList = new VerifAuditMedicalList();
            verifAuditMedicalList.setAdmissionNo(verifAuditBatch.getObjOtherId());
            verifAuditMedicalList.setMedicalRecordId(verifAuditBatch.getObjOtherNbr());
            verifAuditMedicalList.setMedicalHomepageId(verifAuditBatch.getObjId());
            verifAuditMedicalList.setDischargeDate(verifAuditBatch.getDischargeDate());
            verifAuditMedicalList.setDeptCode(verifAuditBatch.getDeptCode());
            verifAuditMedicalList.setDeptName(verifAuditBatch.getDeptName());
            verifAuditMedicalList.setDoctorCode(verifAuditBatch.getDoctorCode());
            verifAuditMedicalList.setDoctorName(verifAuditBatch.getDoctorName());
            VerifAuditBatchDetail verifAuditBatchDetail = verifAuditBatch.getVerifAuditBatchDetailList().get(0);
            verifAuditMedicalList.setIllegalFee(verifAuditBatchDetail.getIllegalAmount());
            verifAuditMedicalList.setTipMsg(verifAuditBatchDetail.getAuditMsg());
            HomePageDrgLotInfo homePageDrgLotInfo = verifAuditBatch.getHomePageDrgLotInfo();
            verifAuditMedicalList.setMainDiagCode(homePageDrgLotInfo.getDiagCode());
            verifAuditMedicalList.setMainDiagName(homePageDrgLotInfo.getDiagName());
            verifAuditMedicalList.setMainOperCode(homePageDrgLotInfo.getOperCode());
            verifAuditMedicalList.setMainOperName(homePageDrgLotInfo.getOperName());
            verifAuditMedicalList.setGroupCode(homePageDrgLotInfo.getDrgDiseCode());
            verifAuditMedicalList.setGroupName(homePageDrgLotInfo.getDrgDiseName());
            verifAuditMedicalList.setSettleCode(homePageDrgLotInfo.getSettCode());
            verifAuditMedicalList.setSettleName(homePageDrgLotInfo.getSettName());
            verifAuditMedicalList.setInsuranceTypeCode(homePageDrgLotInfo.getPayMethodCode());
            verifAuditMedicalList.setInsuranceTypeName(homePageDrgLotInfo.getPayMethodName());
            return verifAuditMedicalList;
        }
        return null;
    }

    //处理违规问题分布分析占比
    private void dealVerifAuditProblemDetailPropertion(VerifAuditProblemDetailVo
                                                               verifAuditProblemDetailVo) {
        Double illegalNumber = Double.valueOf(verifAuditProblemDetailVo.getIllegalNumber());
        if (illegalNumber > 0) {
            Integer insurancePolicyNumber = verifAuditProblemDetailVo.getInsurancePolicyNumber();
            if (insurancePolicyNumber != null) {
                verifAuditProblemDetailVo.setInsurancePolicyProportion(NumberUtils.getFormatDouble(insurancePolicyNumber / illegalNumber));
                this.dealVerifAuditProDetSecPropertion(insurancePolicyNumber, verifAuditProblemDetailVo.getInsurancePolicySec());
            }
            Integer logicNumber = verifAuditProblemDetailVo.getLogicNumber();
            if (logicNumber != null) {
                verifAuditProblemDetailVo.setLogicProportion(NumberUtils.getFormatDouble(logicNumber / illegalNumber));
                this.dealVerifAuditProDetSecPropertion(logicNumber, verifAuditProblemDetailVo.getLogicSec());
            }
            Integer abnormalBehaviorNumber = verifAuditProblemDetailVo.getAbnormalBehaviorNumber();
            if (abnormalBehaviorNumber != null) {
                verifAuditProblemDetailVo.setAbnormalBehaviorProportion(NumberUtils.getFormatDouble(abnormalBehaviorNumber / illegalNumber));
                this.dealVerifAuditProDetSecPropertion(abnormalBehaviorNumber, verifAuditProblemDetailVo.getAbnormalBehaviorSec());
            }
            Integer clinicNumber = verifAuditProblemDetailVo.getClinicNumber();
            if (clinicNumber != null) {
                verifAuditProblemDetailVo.setClinicProportion(NumberUtils.getFormatDouble(clinicNumber / illegalNumber));
                this.dealVerifAuditProDetSecPropertion(clinicNumber, verifAuditProblemDetailVo.getClinicSec());
            }
            Integer statisticalNumber = verifAuditProblemDetailVo.getStatisticalNumber();
            if (statisticalNumber != null) {
                verifAuditProblemDetailVo.setStatisticalProportion(NumberUtils.getFormatDouble(statisticalNumber / illegalNumber));
                this.dealVerifAuditProDetSecPropertion(statisticalNumber, verifAuditProblemDetailVo.getStatisticalSec());
            }
        }
    }

    //处理二级违规问题分布分析占比
    private void dealVerifAuditProDetSecPropertion(Integer
                                                           numberInt, List<VerifAuditSecondTypeVo> secondTypeVos) {
        Double number = Double.valueOf(numberInt);
        for (VerifAuditSecondTypeVo verifAuditSecondTypeVo : secondTypeVos) {
            verifAuditSecondTypeVo.setIllegalProportion(NumberUtils.getFormatDouble(verifAuditSecondTypeVo.getIllegalNumber() / number));
        }
    }

    //添加一二级规则明细
    private void addAuditProblemDetail(VerifAuditBatch verifAuditBatch, VerifAuditProblemDetailVo
            verifAuditProblemDetailVo) {
        List<VerifAuditBatchDetail> verifAuditBatchDetailList = verifAuditBatch.getVerifAuditBatchDetailList();
        if (!ListUtil.isListEmpty(verifAuditBatchDetailList)) {
            for (VerifAuditBatchDetail verifAuditBatchDetail : verifAuditBatchDetailList) {
                String firstAuditTypeCode = verifAuditBatchDetail.getFirstAuditTypeCode();
                this.addAuditTypeCode(firstAuditTypeCode, verifAuditBatchDetail, verifAuditProblemDetailVo);
            }
        }
    }

    //添加类别
    private void addAuditTypeCode(String firstAuditTypeCode, VerifAuditBatchDetail
            verifAuditBatchDetail, VerifAuditProblemDetailVo verifAuditProblemDetailVo) {
        if (BusiConstants.AUDIT_RULE_FIRST_CODE_1000.equals(firstAuditTypeCode)) {
            Integer insurancePolicyNumber = verifAuditProblemDetailVo.getInsurancePolicyNumber();
            verifAuditProblemDetailVo.setInsurancePolicyNumber(insurancePolicyNumber == null ? 1 : insurancePolicyNumber + 1);
            VerifAuditSecondTypeVo verifAuditSecondTypeVo = this.judgeContainSecond(verifAuditProblemDetailVo.getInsurancePolicySec(), firstAuditTypeCode);
            if (verifAuditSecondTypeVo == null) {
                VerifAuditSecondTypeVo secondTypeVo = this.getVerifSecondTypeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeVo> insurancePolicySec = verifAuditProblemDetailVo.getInsurancePolicySec();
                insurancePolicySec.add(secondTypeVo);
                verifAuditProblemDetailVo.setInsurancePolicySec(insurancePolicySec);
            }

        } else if (BusiConstants.AUDIT_RULE_FIRST_CODE_2000.equals(firstAuditTypeCode)) {
            Integer logicNumber = verifAuditProblemDetailVo.getLogicNumber();
            verifAuditProblemDetailVo.setLogicNumber(logicNumber == null ? 1 : logicNumber + 1);
            VerifAuditSecondTypeVo verifAuditSecondTypeVo = this.judgeContainSecond(verifAuditProblemDetailVo.getLogicSec(), firstAuditTypeCode);
            if (verifAuditSecondTypeVo == null) {
                VerifAuditSecondTypeVo secondTypeVo = this.getVerifSecondTypeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeVo> logicSec = verifAuditProblemDetailVo.getLogicSec();
                logicSec.add(secondTypeVo);
                verifAuditProblemDetailVo.setLogicSec(logicSec);
            }
        } else if (BusiConstants.AUDIT_RULE_FIRST_CODE_3000.equals(firstAuditTypeCode)) {
            Integer abnormalBehaviorNumber = verifAuditProblemDetailVo.getAbnormalBehaviorNumber();
            verifAuditProblemDetailVo.setAbnormalBehaviorNumber(abnormalBehaviorNumber == null ? 1 : abnormalBehaviorNumber + 1);
            VerifAuditSecondTypeVo verifAuditSecondTypeVo = this.judgeContainSecond(verifAuditProblemDetailVo.getAbnormalBehaviorSec(), firstAuditTypeCode);
            if (verifAuditSecondTypeVo == null) {
                VerifAuditSecondTypeVo secondTypeVo = this.getVerifSecondTypeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeVo> abnormalBehaviorSec = verifAuditProblemDetailVo.getAbnormalBehaviorSec();
                abnormalBehaviorSec.add(secondTypeVo);
                verifAuditProblemDetailVo.setAbnormalBehaviorSec(abnormalBehaviorSec);
            }
        } else if (BusiConstants.AUDIT_RULE_FIRST_CODE_4000.equals(firstAuditTypeCode)) {
            Integer clinicNumber = verifAuditProblemDetailVo.getClinicNumber();
            verifAuditProblemDetailVo.setClinicNumber(clinicNumber == null ? 1 : clinicNumber + 1);
            VerifAuditSecondTypeVo verifAuditSecondTypeVo = this.judgeContainSecond(verifAuditProblemDetailVo.getClinicSec(), firstAuditTypeCode);
            if (verifAuditSecondTypeVo == null) {
                VerifAuditSecondTypeVo secondTypeVo = this.getVerifSecondTypeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeVo> clinicSec = verifAuditProblemDetailVo.getClinicSec();
                clinicSec.add(secondTypeVo);
                verifAuditProblemDetailVo.setClinicSec(clinicSec);
            }
        } else if (BusiConstants.AUDIT_RULE_FIRST_CODE_5000.equals(firstAuditTypeCode)) {
            Integer statisticalNumber = verifAuditProblemDetailVo.getStatisticalNumber();
            verifAuditProblemDetailVo.setStatisticalNumber(statisticalNumber == null ? 1 : statisticalNumber + 1);
            VerifAuditSecondTypeVo verifAuditSecondTypeVo = this.judgeContainSecond(verifAuditProblemDetailVo.getStatisticalSec(), firstAuditTypeCode);
            if (verifAuditSecondTypeVo == null) {
                VerifAuditSecondTypeVo secondTypeVo = this.getVerifSecondTypeVo(verifAuditBatchDetail);
                List<VerifAuditSecondTypeVo> statisticalSec = verifAuditProblemDetailVo.getStatisticalSec();
                statisticalSec.add(secondTypeVo);
                verifAuditProblemDetailVo.setStatisticalSec(statisticalSec);
            }
        }
    }

    //创建二级分类
    private VerifAuditSecondTypeVo getVerifSecondTypeVo(VerifAuditBatchDetail verifAuditBatchDetail) {
        VerifAuditSecondTypeVo verifAuditSecondTypeVo = new VerifAuditSecondTypeVo();
        verifAuditSecondTypeVo.setFirstTypeCode(verifAuditBatchDetail.getFirstAuditTypeCode());
        verifAuditSecondTypeVo.setFirstTypeName(verifAuditBatchDetail.getFirstAuditTypeName());
        verifAuditSecondTypeVo.setSecondTypeCode(verifAuditBatchDetail.getSecondAuditTypeCode());
        verifAuditSecondTypeVo.setSecondTypeName(verifAuditBatchDetail.getSecondAuditTypeName());
        verifAuditSecondTypeVo.setIllegalNumber(1);
        return verifAuditSecondTypeVo;
    }

    //判断二级类别是否包含
    private VerifAuditSecondTypeVo judgeContainSecond
    (List<VerifAuditSecondTypeVo> secondTypeVos, String
            firstCode) {
        if (ListUtil.isListEmpty(secondTypeVos)) {
            return null;
        }
        for (VerifAuditSecondTypeVo verifAuditSecondTypeVo : secondTypeVos) {
            if (verifAuditSecondTypeVo.getFirstTypeCode().equals(firstCode)) {
                Integer illegalNumber = verifAuditSecondTypeVo.getIllegalNumber();
                verifAuditSecondTypeVo.setIllegalNumber(illegalNumber + 1);
                return verifAuditSecondTypeVo;
            }
        }
        return null;
    }


    //计算审核/分组统计的数据
    private Map<String, Integer> getVerifStatisticsMap
    (List<VerifAuditBatch> verifAuditBatches, Map<String, Integer> map) {
        for (VerifAuditBatch verifAuditBatch : verifAuditBatches) {
            if (verifAuditBatch.getIsDischarge().equals(BusiConstants.IS_DISCHARGE_TRUE)) {
                map.put("dischargeNumber", map.get("dischargeNumber") + 1);
            }
            if (verifAuditBatch.getIsIllegal().equals(BusiConstants.IS_ILLEGAL_TRUE)) {
                map.put("illegalNumber", map.get("illegalNumber") + 1);
            }
            List<VerifAuditBatchDetail> verifAuditBatchDetailList = verifAuditBatch.getVerifAuditBatchDetailList();
            if (!ListUtil.isListEmpty(verifAuditBatchDetailList)) {
                List<String> firstAuditTypeCodes = verifAuditBatchDetailList.stream().map(VerifAuditBatchDetail::getFirstAuditTypeCode).collect(Collectors.toList());
                for (String firstTypeCode : BusiConstants.AUDIT_RULE_FIRST_CODES) {
                    if (firstAuditTypeCodes.contains(firstTypeCode)) {
                        map.put(firstTypeCode, map.get(firstTypeCode) + 1);
                    }
                }
            }
        }
        return map;
    }

    //计算审核违规问题列表占比
    private void calculateProblemListProportion
    (List<VerifAuditProblemListVo> verifAuditProblemListVos) {
        if (!ListUtil.isListEmpty(verifAuditProblemListVos)) {
            for (VerifAuditProblemListVo verifAuditProblemListVo : verifAuditProblemListVos) {
                Double medicalHomepageNumber = Double.valueOf(verifAuditProblemListVo.getMedicalHomepageNumber());
                if (medicalHomepageNumber != 0.0) {
                    verifAuditProblemListVo.setIllegalProportion(NumberUtils.getFormatDouble(verifAuditProblemListVo.getIllegalNumber() / medicalHomepageNumber));
                    verifAuditProblemListVo.setInsurancePolicyProportion(NumberUtils.getFormatDouble(verifAuditProblemListVo.getInsurancePolicyNumber() / medicalHomepageNumber));
                    verifAuditProblemListVo.setLogicProportion(NumberUtils.getFormatDouble(verifAuditProblemListVo.getLogicNumber() / medicalHomepageNumber));
                    verifAuditProblemListVo.setAbnormalBehaviorProportion(NumberUtils.getFormatDouble(verifAuditProblemListVo.getAbnormalBehaviorNumber() / medicalHomepageNumber));
                    verifAuditProblemListVo.setClinicProportion(NumberUtils.getFormatDouble(verifAuditProblemListVo.getClinicNumber() / medicalHomepageNumber));
                    verifAuditProblemListVo.setStatisticalProportion(NumberUtils.getFormatDouble(verifAuditProblemListVo.getStatisticalNumber() / medicalHomepageNumber));
                }
            }
        }
    }


    //计算审核综合占比
    private void calculateProportion(VerifAuditCompreVo verifAuditCompreVo) {
        Double medicalHomepageNumber = Double.valueOf(verifAuditCompreVo.getMedicalHomepageNumber());
        if (medicalHomepageNumber != 0) {
            verifAuditCompreVo.setIllegalProportion(NumberUtils.getFormatDouble(verifAuditCompreVo.getIllegalNumber() / medicalHomepageNumber));
            verifAuditCompreVo.setInsurancePolicyProportion(NumberUtils.getFormatDouble(verifAuditCompreVo.getInsurancePolicyNumber() / medicalHomepageNumber));
            verifAuditCompreVo.setLogicProportion(NumberUtils.getFormatDouble(verifAuditCompreVo.getLogicNumber() / medicalHomepageNumber));
            verifAuditCompreVo.setAbnormalBehaviorProportion(NumberUtils.getFormatDouble(verifAuditCompreVo.getAbnormalBehaviorNumber() / medicalHomepageNumber));
            verifAuditCompreVo.setClinicProportion(NumberUtils.getFormatDouble(verifAuditCompreVo.getClinicNumber() / medicalHomepageNumber));
            verifAuditCompreVo.setStatisticalProportion(NumberUtils.getFormatDouble(verifAuditCompreVo.getStatisticalNumber() / medicalHomepageNumber));
        }
    }

    //添加审核综合信息
    private void copyVerifAuditCompreVo(VerifAuditCompreVo
                                                verifAuditCompreVo, Map<String, Integer> map) {
        verifAuditCompreVo.setDischargeNumber(map.get("dischargeNumber"));
        verifAuditCompreVo.setIllegalNumber(map.get("illegalNumber"));
        verifAuditCompreVo.setInsurancePolicyNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_1000));
        verifAuditCompreVo.setLogicNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_2000));
        verifAuditCompreVo.setAbnormalBehaviorNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_3000));
        verifAuditCompreVo.setClinicNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_4000));
        verifAuditCompreVo.setStatisticalNumber(map.get(BusiConstants.AUDIT_RULE_FIRST_CODE_5000));
    }

    //获取审核统计用map
    private Map<String, Integer> getVerifCompreMap(VerifAuditProblemListVo verifAuditProblemListVo) {
        Map<String, Integer> map = new HashMap<>();
        if (verifAuditProblemListVo == null) {
            Integer dischargeNumber = 0;
            Integer illegalNumber = 0;
            Integer insurancePolicyNumber = 0;
            Integer logicNumber = 0;
            Integer abnormalBehaviorNumber = 0;
            Integer clinicNumber = 0;
            Integer statisticalNumber = 0;
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_1000, insurancePolicyNumber);
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_2000, logicNumber);
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_3000, abnormalBehaviorNumber);
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_4000, clinicNumber);
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_5000, statisticalNumber);
            map.put("medicalHomepageNumber", 0);
            map.put("dischargeNumber", dischargeNumber);
            map.put("illegalNumber", illegalNumber);
            return map;
        } else {
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_1000, verifAuditProblemListVo.getInsurancePolicyNumber());
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_2000, verifAuditProblemListVo.getLogicNumber());
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_3000, verifAuditProblemListVo.getAbnormalBehaviorNumber());
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_4000, verifAuditProblemListVo.getClinicNumber());
            map.put(BusiConstants.AUDIT_RULE_FIRST_CODE_5000, verifAuditProblemListVo.getStatisticalNumber());
            map.put("medicalHomepageNumber", verifAuditProblemListVo.getMedicalHomepageNumber());
            map.put("dischargeNumber", verifAuditProblemListVo.getDischargeNumber());
            map.put("illegalNumber", verifAuditProblemListVo.getIllegalNumber());
            return map;
        }

    }

}

package com.org.dsmms.busi.homepage.service.impl;

import com.org.dsmms.busi.BusiConstants;
import com.org.dsmms.busi.homepage.domain.MedicalHomePage;
import com.org.dsmms.busi.homepage.domain.VerifBatchDetail;
import com.org.dsmms.busi.homepage.domain.VerifBatchDetailHis;
import com.org.dsmms.busi.homepage.mapper.VerifBatchDetailHisMapper;
import com.org.dsmms.busi.homepage.mapper.VerifBatchDetailMapper;
import com.org.dsmms.busi.homepage.service.IVerifBatchDetailService;
import com.org.dsmms.busi.homepage.vo.HomepageProblemAnalyseRecordVo;
import com.org.dsmms.common.core.text.Convert;
import com.org.dsmms.common.utils.ListUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 数据校验规则明细信息Service业务层处理
 *
 * @author Captain
 * @date 2022-11-17
 */
@Service
public class VerifBatchDetailServiceImpl implements IVerifBatchDetailService {
    @Autowired
    private VerifBatchDetailMapper verifBatchDetailMapper;
    @Autowired
    private VerifBatchDetailHisMapper verifBatchDetailHisMapper;

    /**
     * 查询数据校验规则明细信息
     *
     * @param verifBatchDetailId 数据校验规则明细信息主键
     * @return 数据校验规则明细信息
     */
    @Override
    public VerifBatchDetail selectVerifBatchDetailByVerifBatchDetailId(Long verifBatchDetailId) {
        return verifBatchDetailMapper.selectVerifBatchDetailByVerifBatchDetailId(verifBatchDetailId);
    }

    /**
     * 查询数据校验规则明细信息列表
     *
     * @param verifBatchDetail 数据校验规则明细信息
     * @return 数据校验规则明细信息
     */
    @Override
    public List<VerifBatchDetail> selectVerifBatchDetailList(VerifBatchDetail verifBatchDetail) {
        return verifBatchDetailMapper.selectVerifBatchDetailList(verifBatchDetail);
    }

    /**
     * 新增数据校验规则明细信息
     *
     * @param verifBatchDetail 数据校验规则明细信息
     * @return 结果
     */
    @Override
    public int insertVerifBatchDetail(VerifBatchDetail verifBatchDetail) {
        return verifBatchDetailMapper.insertVerifBatchDetail(verifBatchDetail);
    }

    /**
     * 修改数据校验规则明细信息
     *
     * @param verifBatchDetail 数据校验规则明细信息
     * @return 结果
     */
    @Override
    public int updateVerifBatchDetail(VerifBatchDetail verifBatchDetail) {
        return verifBatchDetailMapper.updateVerifBatchDetail(verifBatchDetail);
    }

    /**
     * 批量删除数据校验规则明细信息
     *
     * @param verifBatchDetailIds 需要删除的数据校验规则明细信息主键
     * @return 结果
     */
    @Override
    public int deleteVerifBatchDetailByVerifBatchDetailIds(String verifBatchDetailIds) {
        return verifBatchDetailMapper.deleteVerifBatchDetailByVerifBatchDetailIds(Convert.toStrArray(verifBatchDetailIds));
    }

    /**
     * 删除数据校验规则明细信息信息
     *
     * @param verifBatchDetailId 数据校验规则明细信息主键
     * @return 结果
     */
    @Override
    public int deleteVerifBatchDetailByVerifBatchDetailId(Long verifBatchDetailId) {
        return verifBatchDetailMapper.deleteVerifBatchDetailByVerifBatchDetailId(verifBatchDetailId);
    }


    /**
     * 查询数据校验规则明细信息历史
     *
     * @param verifBatchDetailHisId 数据校验规则明细信息历史主键
     * @return 数据校验规则明细信息历史
     */
    @Override
    public VerifBatchDetailHis selectVerifBatchDetailHisByVerifBatchDetailHisId(Long verifBatchDetailHisId) {
        return verifBatchDetailHisMapper.selectVerifBatchDetailHisByVerifBatchDetailHisId(verifBatchDetailHisId);
    }

    /**
     * 查询数据校验规则明细信息历史列表
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 数据校验规则明细信息历史
     */
    @Override
    public List<VerifBatchDetailHis> selectVerifBatchDetailHisList(VerifBatchDetailHis verifBatchDetailHis) {
        return verifBatchDetailHisMapper.selectVerifBatchDetailHisList(verifBatchDetailHis);
    }

    /**
     * 新增数据校验规则明细信息历史
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 结果
     */
    @Override
    public int insertVerifBatchDetailHis(VerifBatchDetailHis verifBatchDetailHis) {
        return verifBatchDetailHisMapper.insertVerifBatchDetailHis(verifBatchDetailHis);
    }

    /**
     * 修改数据校验规则明细信息历史
     *
     * @param verifBatchDetailHis 数据校验规则明细信息历史
     * @return 结果
     */
    @Override
    public int updateVerifBatchDetailHis(VerifBatchDetailHis verifBatchDetailHis) {
        return verifBatchDetailHisMapper.updateVerifBatchDetailHis(verifBatchDetailHis);
    }

    /**
     * 批量删除数据校验规则明细信息历史
     *
     * @param verifBatchDetailHisIds 需要删除的数据校验规则明细信息历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifBatchDetailHisByVerifBatchDetailHisIds(String verifBatchDetailHisIds) {
        return verifBatchDetailHisMapper.deleteVerifBatchDetailHisByVerifBatchDetailHisIds(Convert.toStrArray(verifBatchDetailHisIds));
    }

    /**
     * 删除数据校验规则明细信息历史信息
     *
     * @param verifBatchDetailHisId 数据校验规则明细信息历史主键
     * @return 结果
     */
    @Override
    public int deleteVerifBatchDetailHisByVerifBatchDetailHisId(Long verifBatchDetailHisId) {
        return verifBatchDetailHisMapper.deleteVerifBatchDetailHisByVerifBatchDetailHisId(verifBatchDetailHisId);
    }

    @Override
    public void deleteVerifBatchDetailByVerifBatchId(Long verifBatchId) {
        verifBatchDetailMapper.deleteVerifBatchDetailByVerifBatchId(verifBatchId);
    }

    @Override
    public Map<String, List<VerifBatchDetail>> divideVerifBatchDetailByCode(List<VerifBatchDetail> verifBatchDetails) {
        Map<String, List<VerifBatchDetail>> result = new HashMap<>();
        if (!ListUtil.isListEmpty(verifBatchDetails)) {
            int size = 8;
            List<VerifBatchDetail> codeList = new ArrayList<>(size);
            List<VerifBatchDetail> unCodeList = new ArrayList<>(size);
            result.put("codeList", codeList);
            result.put("unCodeList", unCodeList);
            for (VerifBatchDetail detail : verifBatchDetails) {
                if (BusiConstants.VERIF_CODE_SETS.contains(detail.getEnColumnName())) {
                    codeList.add(detail);
                } else {
                    unCodeList.add(detail);
                }
            }
        } else {
            result.put("codeList", new ArrayList<>());
            result.put("unCodeList", new ArrayList<>());
        }
        return result;
    }

    @Override
    public Map<String, Boolean> judgeCodeUnCode(List<String> unCodeList, List<String> codeList, String admissionNo) {
        Map<String, Boolean> result = new HashMap<>();
        result.put("code", false);
        result.put("unCode", false);
        if (!ListUtil.isListEmpty(unCodeList)) {
            result.put("unCode", unCodeList.contains(admissionNo));
        }
        if (!ListUtil.isListEmpty(codeList)) {
            result.put("code", codeList.contains(admissionNo));
        }
        return result;
    }

    @Override
    public List<HomepageProblemAnalyseRecordVo> selectVerifBatchByRuleDictNbr(String ruleDictNbr, String deptCode, String deptName, String date, String dateNew) {
        return verifBatchDetailMapper.selectVerifBatchByRuleDictNbr(ruleDictNbr, deptCode, deptName, date, dateNew);
    }

    @Override
    public List<Map<String, Object>> selectUnCodeProblemAnalyse() {
        return verifBatchDetailMapper.selectUnCodeProblemAnalyse();
    }

    @Override
    public List<Map<String, Object>> selectUnCodeProblemAnalyse2(String date, String dateNew, String deptCode, String deptName) {
        return verifBatchDetailMapper.selectUnCodeProblemAnalyse2(date, dateNew, "", deptName);
    }

    @Override
    public Map<String, Boolean> judgeCodeUnCode2(MedicalHomePage medicalHomePage) {
        Map<String, Boolean> result = new HashMap<>();
        result.put("code", false);
        result.put("unCode", false);
        if (medicalHomePage.getVerifBatchSQL() != null) {
            result.put("unCode", true);
        }
        if (medicalHomePage.getVerifAuditBatchSQL() != null) {
            if (BusiConstants.IS_ILLEGAL_TRUE.equals(medicalHomePage.getVerifAuditBatchSQL().getIsIllegal())) {
                result.put("code", true);
            }
        }
        return result;
    }

}

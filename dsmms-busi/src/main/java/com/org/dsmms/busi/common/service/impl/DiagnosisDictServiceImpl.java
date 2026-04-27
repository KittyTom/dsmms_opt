package com.org.dsmms.busi.common.service.impl;

import java.util.ArrayList;
import java.util.List;

import com.org.dsmms.busi.common.vo.exc.DiagnosisDictExc;
import com.org.dsmms.common.utils.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.org.dsmms.busi.common.mapper.DiagnosisDictMapper;
import com.org.dsmms.busi.common.domain.DiagnosisDict;
import com.org.dsmms.busi.common.service.IDiagnosisDictService;
import com.org.dsmms.common.core.text.Convert;
import org.springframework.util.ObjectUtils;

import javax.annotation.Resource;

/**
 * 诊断编码对照Service业务层处理
 *
 * @author Captain
 * @date 2022-11-19
 */
@Service
public class DiagnosisDictServiceImpl implements IDiagnosisDictService {
    @Resource
    private DiagnosisDictMapper diagnosisDictMapper;

    /**
     * 查询诊断编码对照
     *
     * @param operationDictId 诊断编码对照主键
     * @return 诊断编码对照
     */
    @Override
    public DiagnosisDict selectDiagnosisDictByOperationDictId(Long operationDictId) {
        return diagnosisDictMapper.selectDiagnosisDictByOperationDictId(operationDictId);
    }

    /**
     * 查询诊断编码对照列表
     *
     * @param diagnosisDict 诊断编码对照
     * @return 诊断编码对照
     */
    @Override
    public List<DiagnosisDict> selectDiagnosisDictList(DiagnosisDict diagnosisDict) {
        return diagnosisDictMapper.selectDiagnosisDictList(diagnosisDict);
    }

    /**
     * 新增诊断编码对照
     *
     * @param diagnosisDict 诊断编码对照
     * @return 结果
     */
    @Override
    public int insertDiagnosisDict(DiagnosisDict diagnosisDict) {
        return diagnosisDictMapper.insertDiagnosisDict(diagnosisDict);
    }

    /**
     * 修改诊断编码对照
     *
     * @param diagnosisDict 诊断编码对照
     * @return 结果
     */
    @Override
    public int updateDiagnosisDict(DiagnosisDict diagnosisDict) {
        return diagnosisDictMapper.updateDiagnosisDict(diagnosisDict);
    }

    /**
     * 批量删除诊断编码对照
     *
     * @param operationDictIds 需要删除的诊断编码对照主键
     * @return 结果
     */
    @Override
    public int deleteDiagnosisDictByOperationDictIds(String operationDictIds) {
        return diagnosisDictMapper.deleteDiagnosisDictByOperationDictIds(Convert.toStrArray(operationDictIds));
    }

    /**
     * 删除诊断编码对照信息
     *
     * @param operationDictId 诊断编码对照主键
     * @return 结果
     */
    @Override
    public int deleteDiagnosisDictByOperationDictId(Long operationDictId) {
        return diagnosisDictMapper.deleteDiagnosisDictByOperationDictId(operationDictId);
    }

    @Override
    public List<DiagnosisDict> queryByCodeAndName(String diagCodes) {
        List<DiagnosisDict> diagnosisDicts = new ArrayList<>();
        if (!ObjectUtils.isEmpty(diagCodes)) {
            String[] diagCodeList = diagCodes.split(",");
            diagnosisDicts = diagnosisDictMapper.selectByDiagCodeList(diagCodeList);
        }
        return diagnosisDicts;
    }

    @Override
    public List<DiagnosisDictExc> exceptRemark(List<DiagnosisDict> diagnosisDicts) {
        List<DiagnosisDictExc> diagnosisDictExcs = new ArrayList<>();
        if (diagnosisDicts.size() > 0) {
            for (DiagnosisDict diagnosisDict : diagnosisDicts) {
                DiagnosisDictExc diagnosisDictExc = new DiagnosisDictExc();
                BeanUtils.copyProperties(diagnosisDict, diagnosisDictExc);
                diagnosisDictExcs.add(diagnosisDictExc);
            }
        }
        return diagnosisDictExcs;
    }
}

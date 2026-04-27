package com.org.dsmms.busi.common.service;

import java.util.List;

import com.org.dsmms.busi.common.domain.DiagnosisDict;
import com.org.dsmms.busi.common.vo.exc.DiagnosisDictExc;

/**
 * 诊断编码对照Service接口
 *
 * @author Captain
 * @date 2022-11-19
 */
public interface IDiagnosisDictService {
    /**
     * 查询诊断编码对照
     *
     * @param operationDictId 诊断编码对照主键
     * @return 诊断编码对照
     */
    public DiagnosisDict selectDiagnosisDictByOperationDictId(Long operationDictId);

    /**
     * 查询诊断编码对照列表
     *
     * @param diagnosisDict 诊断编码对照
     * @return 诊断编码对照集合
     */
    public List<DiagnosisDict> selectDiagnosisDictList(DiagnosisDict diagnosisDict);

    /**
     * 新增诊断编码对照
     *
     * @param diagnosisDict 诊断编码对照
     * @return 结果
     */
    public int insertDiagnosisDict(DiagnosisDict diagnosisDict);

    /**
     * 修改诊断编码对照
     *
     * @param diagnosisDict 诊断编码对照
     * @return 结果
     */
    public int updateDiagnosisDict(DiagnosisDict diagnosisDict);

    /**
     * 批量删除诊断编码对照
     *
     * @param operationDictIds 需要删除的诊断编码对照主键集合
     * @return 结果
     */
    public int deleteDiagnosisDictByOperationDictIds(String operationDictIds);

    /**
     * 删除诊断编码对照信息
     *
     * @param operationDictId 诊断编码对照主键
     * @return 结果
     */
    public int deleteDiagnosisDictByOperationDictId(Long operationDictId);

    /**
     * @description:通过诊断编码集合查询诊断对照
     * @Param : diagCodes
     * @Date: 2023/4/26 14:15
     * @Return: List<DiagnosisDict>
     */
    List<DiagnosisDict> queryByCodeAndName(String diagCodes);

    List<DiagnosisDictExc> exceptRemark(List<DiagnosisDict> diagnosisDicts);
}

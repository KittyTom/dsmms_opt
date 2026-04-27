package com.org.dsmms.busi.common.mapper;

import java.util.List;

import com.org.dsmms.busi.common.domain.DiagnosisDict;
import org.apache.ibatis.annotations.Param;

/**
 * 诊断编码对照Mapper接口
 *
 * @author Captain
 * @date 2022-11-19
 */
public interface DiagnosisDictMapper {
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
     * 删除诊断编码对照
     *
     * @param operationDictId 诊断编码对照主键
     * @return 结果
     */
    public int deleteDiagnosisDictByOperationDictId(Long operationDictId);

    /**
     * 批量删除诊断编码对照
     *
     * @param operationDictIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDiagnosisDictByOperationDictIds(String[] operationDictIds);

    List<DiagnosisDict> selectByCodeAndName(@Param("diagCode") String diagCode,@Param("diagName") String diagName);

    List<DiagnosisDict>  selectByDiagCodeList(String[] diagCodeList);
}

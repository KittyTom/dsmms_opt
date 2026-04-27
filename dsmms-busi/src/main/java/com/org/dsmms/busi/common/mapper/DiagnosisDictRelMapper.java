package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.DiagnosisDict;
import com.org.dsmms.busi.common.domain.DiagnosisDictRel;

import java.util.List;

/**
 * 诊断编码对照关系Mapper接口
 *
 * @author Captain
 * @date 2023-04-25
 */
public interface DiagnosisDictRelMapper {
    /**
     * 查询诊断编码对照关系
     *
     * @param diagnosisDictRelId 诊断编码对照关系主键
     * @return 诊断编码对照关系
     */
    public DiagnosisDictRel selectDiagnosisDictRelByDiagnosisDictRelId(Long diagnosisDictRelId);

    /**
     * 查询诊断编码对照关系列表
     *
     * @param diagnosisDictRel 诊断编码对照关系
     * @return 诊断编码对照关系集合
     */
    public List<DiagnosisDictRel> selectDiagnosisDictRelList(DiagnosisDictRel diagnosisDictRel);

    /**
     * 新增诊断编码对照关系
     *
     * @param diagnosisDictRel 诊断编码对照关系
     * @return 结果
     */
    public int insertDiagnosisDictRel(DiagnosisDictRel diagnosisDictRel);

    /**
     * 修改诊断编码对照关系
     *
     * @param diagnosisDictRel 诊断编码对照关系
     * @return 结果
     */
    public int updateDiagnosisDictRel(DiagnosisDictRel diagnosisDictRel);

    /**
     * 删除诊断编码对照关系
     *
     * @param diagnosisDictRelId 诊断编码对照关系主键
     * @return 结果
     */
    public int deleteDiagnosisDictRelByDiagnosisDictRelId(Long diagnosisDictRelId);

    /**
     * 批量删除诊断编码对照关系
     *
     * @param diagnosisDictRelIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDiagnosisDictRelByDiagnosisDictRelIds(String[] diagnosisDictRelIds);

    /**
     * @description: 查询医保和国临版
     * @Param : diagCodeList
     * @Date: 2023/9/8 16:45
     * @Return: List<DiagnosisDictRel>
     */
    List<DiagnosisDictRel> selectByDiagCodeList(String[] diagCodeList);
}

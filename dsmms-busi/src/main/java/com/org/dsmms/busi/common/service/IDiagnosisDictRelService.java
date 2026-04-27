package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.DiagnosisDict;
import com.org.dsmms.busi.common.domain.DiagnosisDictRel;
import com.org.dsmms.busi.homepage.domain.HomepageDiagnosisExtend;

import java.util.List;

/**
 * 诊断编码对照关系Service接口
 *
 * @author Captain
 * @date 2023-04-25
 */
public interface IDiagnosisDictRelService {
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
     * 批量删除诊断编码对照关系
     *
     * @param diagnosisDictRelIds 需要删除的诊断编码对照关系主键集合
     * @return 结果
     */
    public int deleteDiagnosisDictRelByDiagnosisDictRelIds(String diagnosisDictRelIds);

    /**
     * 删除诊断编码对照关系信息
     *
     * @param diagnosisDictRelId 诊断编码对照关系主键
     * @return 结果
     */
    public int deleteDiagnosisDictRelByDiagnosisDictRelId(Long diagnosisDictRelId);

    /**
     * @description:通过诊断编码查询编码对照
     * @Param : diagCodes
     * @Param : type   值为 All,YB,GL 分别对应获取所有，医保，国临版本
     * @Date: 2023/4/26 14:27
     * @Return: List<DiagnosisDict>
     */
    List<DiagnosisDict> queryByCodeAndName(String diagCodes, String type);

    /**
     * @description:处理诊断临床和医保版的转化
     * @Param : diagExts
     * @Param : type
     * @Date: 2023/9/8 17:03
     * @Return: List<HomepageDiagnosisExtend>
     */
    public List<HomepageDiagnosisExtend> dealDiagYBAndGL(List<HomepageDiagnosisExtend> diagExts, String type);

}

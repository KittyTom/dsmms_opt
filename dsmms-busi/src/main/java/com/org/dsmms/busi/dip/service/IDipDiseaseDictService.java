package com.org.dsmms.busi.dip.service;

import com.org.dsmms.busi.dip.domain.DipDiseaseDict;

import java.util.List;

/**
 * DIP病种库配置信息Service接口
 *
 * @author Captain
 * @date 2022-11-13
 */
public interface IDipDiseaseDictService {
    /**
     * 查询DIP病种库配置信息
     *
     * @param dipDiseaseDictId DIP病种库配置信息主键
     * @return DIP病种库配置信息
     */
    public DipDiseaseDict selectDipDiseaseDictByDipDiseaseDictId(Long dipDiseaseDictId);

    /**
     * 查询DIP病种库配置信息列表
     *
     * @param dipDiseaseDict DIP病种库配置信息
     * @return DIP病种库配置信息集合
     */
    public List<DipDiseaseDict> selectDipDiseaseDictList(DipDiseaseDict dipDiseaseDict);

    /**
     * 新增DIP病种库配置信息
     *
     * @param dipDiseaseDict DIP病种库配置信息
     * @return 结果
     */
    public int insertDipDiseaseDict(DipDiseaseDict dipDiseaseDict);

    /**
     * 修改DIP病种库配置信息
     *
     * @param dipDiseaseDict DIP病种库配置信息
     * @return 结果
     */
    public int updateDipDiseaseDict(DipDiseaseDict dipDiseaseDict);

    /**
     * 批量删除DIP病种库配置信息
     *
     * @param dipDiseaseDictIds 需要删除的DIP病种库配置信息主键集合
     * @return 结果
     */
    public int deleteDipDiseaseDictByDipDiseaseDictIds(String dipDiseaseDictIds);

    /**
     * 删除DIP病种库配置信息信息
     *
     * @param dipDiseaseDictId DIP病种库配置信息主键
     * @return 结果
     */
    public int deleteDipDiseaseDictByDipDiseaseDictId(Long dipDiseaseDictId);
}

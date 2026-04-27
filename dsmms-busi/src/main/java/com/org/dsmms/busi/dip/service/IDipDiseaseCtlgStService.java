package com.org.dsmms.busi.dip.service;

import com.org.dsmms.busi.dip.domain.DipDiseaseCtlgSt;

import java.util.List;

/**
 * DIP病种一级目录信息Service接口
 *
 * @author Captain
 * @date 2022-11-13
 */
public interface IDipDiseaseCtlgStService {
    /**
     * 查询DIP病种一级目录信息
     *
     * @param ctlgStId DIP病种一级目录信息主键
     * @return DIP病种一级目录信息
     */
    public DipDiseaseCtlgSt selectDipDiseaseCtlgStByCtlgStId(Long ctlgStId);

    /**
     * 查询DIP病种一级目录信息列表
     *
     * @param dipDiseaseCtlgSt DIP病种一级目录信息
     * @return DIP病种一级目录信息集合
     */
    public List<DipDiseaseCtlgSt> selectDipDiseaseCtlgStList(DipDiseaseCtlgSt dipDiseaseCtlgSt);

    /**
     * 新增DIP病种一级目录信息
     *
     * @param dipDiseaseCtlgSt DIP病种一级目录信息
     * @return 结果
     */
    public int insertDipDiseaseCtlgSt(DipDiseaseCtlgSt dipDiseaseCtlgSt);

    /**
     * 修改DIP病种一级目录信息
     *
     * @param dipDiseaseCtlgSt DIP病种一级目录信息
     * @return 结果
     */
    public int updateDipDiseaseCtlgSt(DipDiseaseCtlgSt dipDiseaseCtlgSt);

    /**
     * 批量删除DIP病种一级目录信息
     *
     * @param ctlgStIds 需要删除的DIP病种一级目录信息主键集合
     * @return 结果
     */
    public int deleteDipDiseaseCtlgStByCtlgStIds(String ctlgStIds);

    /**
     * 删除DIP病种一级目录信息信息
     *
     * @param ctlgStId DIP病种一级目录信息主键
     * @return 结果
     */
    public int deleteDipDiseaseCtlgStByCtlgStId(Long ctlgStId);
}

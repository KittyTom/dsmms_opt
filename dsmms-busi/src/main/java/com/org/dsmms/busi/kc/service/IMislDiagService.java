package com.org.dsmms.busi.kc.service;

import com.org.dsmms.busi.kc.domain.MislDiag;

import java.util.List;

/**
 * 参保人员住院诊断信息Service接口
 *
 * @author Captain
 * @date 2022-11-08
 */
public interface IMislDiagService {
    /**
     * 查询参保人员住院诊断信息
     *
     * @param mislDiagId 参保人员住院诊断信息主键
     * @return 参保人员住院诊断信息
     */
    public MislDiag selectMislDiagByMislDiagId(Long mislDiagId);

    /**
     * 查询参保人员住院诊断信息列表
     *
     * @param mislDiag 参保人员住院诊断信息
     * @return 参保人员住院诊断信息集合
     */
    public List<MislDiag> selectMislDiagList(MislDiag mislDiag);

    /**
     * 新增参保人员住院诊断信息
     *
     * @param mislDiag 参保人员住院诊断信息
     * @return 结果
     */
    public int insertMislDiag(MislDiag mislDiag);

    /**
     * 修改参保人员住院诊断信息
     *
     * @param mislDiag 参保人员住院诊断信息
     * @return 结果
     */
    public int updateMislDiag(MislDiag mislDiag);

    /**
     * 批量删除参保人员住院诊断信息
     *
     * @param mislDiagIds 需要删除的参保人员住院诊断信息主键集合
     * @return 结果
     */
    public int deleteMislDiagByMislDiagIds(String mislDiagIds);

    /**
     * 删除参保人员住院诊断信息信息
     *
     * @param mislDiagId 参保人员住院诊断信息主键
     * @return 结果
     */
    public int deleteMislDiagByMislDiagId(Long mislDiagId);
}

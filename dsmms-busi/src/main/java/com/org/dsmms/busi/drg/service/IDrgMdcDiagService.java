package com.org.dsmms.busi.drg.service;

import com.org.dsmms.busi.drg.domain.DrgMdcDiag;

import java.util.List;
import java.util.Map;

/**
 * MDC诊断Service接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface IDrgMdcDiagService {
    /**
     * 查询MDC诊断
     *
     * @param drgMdcDiagId MDC诊断主键
     * @return MDC诊断
     */
    public DrgMdcDiag selectDrgMdcDiagByDrgMdcDiagId(Long drgMdcDiagId);

    /**
     * 查询MDC诊断列表
     *
     * @param drgMdcDiag MDC诊断
     * @return MDC诊断集合
     */
    public List<DrgMdcDiag> selectDrgMdcDiagList(DrgMdcDiag drgMdcDiag);

    /**
     * 新增MDC诊断
     *
     * @param drgMdcDiag MDC诊断
     * @return 结果
     */
    public int insertDrgMdcDiag(DrgMdcDiag drgMdcDiag);

    /**
     * 修改MDC诊断
     *
     * @param drgMdcDiag MDC诊断
     * @return 结果
     */
    public int updateDrgMdcDiag(DrgMdcDiag drgMdcDiag);

    /**
     * 批量删除MDC诊断
     *
     * @param drgMdcDiagIds 需要删除的MDC诊断主键集合
     * @return 结果
     */
    public int deleteDrgMdcDiagByDrgMdcDiagIds(String drgMdcDiagIds);

    /**
     * 删除MDC诊断信息
     *
     * @param drgMdcDiagId MDC诊断主键
     * @return 结果
     */
    public int deleteDrgMdcDiagByDrgMdcDiagId(Long drgMdcDiagId);

    void insertDrgMdcDiags(List<DrgMdcDiag> drgMdcDiags);

    Map<String, List<String[]>> getMdcDiagMap();
}

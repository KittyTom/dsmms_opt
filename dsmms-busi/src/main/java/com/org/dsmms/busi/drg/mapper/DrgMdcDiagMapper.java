package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.DrgMdcDiag;

import java.util.List;

/**
 * MDC诊断Mapper接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface DrgMdcDiagMapper {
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
     * 删除MDC诊断
     *
     * @param drgMdcDiagId MDC诊断主键
     * @return 结果
     */
    public int deleteDrgMdcDiagByDrgMdcDiagId(Long drgMdcDiagId);

    /**
     * 批量删除MDC诊断
     *
     * @param drgMdcDiagIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrgMdcDiagByDrgMdcDiagIds(String[] drgMdcDiagIds);

    void insertDrgMdcDiags(List<DrgMdcDiag> drgMdcDiags);
}

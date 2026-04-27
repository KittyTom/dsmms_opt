package com.org.dsmms.busi.drg.mapper;

import com.org.dsmms.busi.drg.domain.DrgMdc;

import java.util.List;

/**
 * MDCMapper接口
 *
 * @author Captain
 * @date 2022-12-11
 */
public interface DrgMdcMapper {
    /**
     * 查询MDC
     *
     * @param drgMdcId MDC主键
     * @return MDC
     */
    public DrgMdc selectDrgMdcByDrgMdcId(Long drgMdcId);

    /**
     * 查询MDC列表
     *
     * @param drgMdc MDC
     * @return MDC集合
     */
    public List<DrgMdc> selectDrgMdcList(DrgMdc drgMdc);

    /**
     * 新增MDC
     *
     * @param drgMdc MDC
     * @return 结果
     */
    public int insertDrgMdc(DrgMdc drgMdc);

    /**
     * 修改MDC
     *
     * @param drgMdc MDC
     * @return 结果
     */
    public int updateDrgMdc(DrgMdc drgMdc);

    /**
     * 删除MDC
     *
     * @param drgMdcId MDC主键
     * @return 结果
     */
    public int deleteDrgMdcByDrgMdcId(Long drgMdcId);

    /**
     * 批量删除MDC
     *
     * @param drgMdcIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDrgMdcByDrgMdcIds(String[] drgMdcIds);
}

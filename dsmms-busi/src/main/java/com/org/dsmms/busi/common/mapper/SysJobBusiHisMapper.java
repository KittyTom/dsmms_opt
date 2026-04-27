package com.org.dsmms.busi.common.mapper;

import com.org.dsmms.busi.common.domain.SysJobBusiHis;

import java.util.List;

/**
 * 异步调度执行业务数据历史Mapper接口
 *
 * @author Captain
 * @date 2023-03-02
 */
public interface SysJobBusiHisMapper {
    /**
     * 查询异步调度执行业务数据历史
     *
     * @param sysJobBusiHisId 异步调度执行业务数据历史主键
     * @return 异步调度执行业务数据历史
     */
    public SysJobBusiHis selectSysJobBusiHisBySysJobBusiHisId(Long sysJobBusiHisId);

    /**
     * 查询异步调度执行业务数据历史列表
     *
     * @param sysJobBusiHis 异步调度执行业务数据历史
     * @return 异步调度执行业务数据历史集合
     */
    public List<SysJobBusiHis> selectSysJobBusiHisList(SysJobBusiHis sysJobBusiHis);

    /**
     * 新增异步调度执行业务数据历史
     *
     * @param sysJobBusiHis 异步调度执行业务数据历史
     * @return 结果
     */
    public int insertSysJobBusiHis(SysJobBusiHis sysJobBusiHis);

    /**
     * 修改异步调度执行业务数据历史
     *
     * @param sysJobBusiHis 异步调度执行业务数据历史
     * @return 结果
     */
    public int updateSysJobBusiHis(SysJobBusiHis sysJobBusiHis);

    /**
     * 删除异步调度执行业务数据历史
     *
     * @param sysJobBusiHisId 异步调度执行业务数据历史主键
     * @return 结果
     */
    public int deleteSysJobBusiHisBySysJobBusiHisId(Long sysJobBusiHisId);

    /**
     * 批量删除异步调度执行业务数据历史
     *
     * @param sysJobBusiHisIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysJobBusiHisBySysJobBusiHisIds(String[] sysJobBusiHisIds);
}

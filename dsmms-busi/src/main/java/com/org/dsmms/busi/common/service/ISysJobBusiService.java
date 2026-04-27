package com.org.dsmms.busi.common.service;

import com.org.dsmms.busi.common.domain.SysJobBusi;

import java.util.List;

/**
 * 异步调度执行业务数据Service接口
 *
 * @author Captain
 * @date 2023-03-02
 */
public interface ISysJobBusiService {
    /**
     * 查询异步调度执行业务数据
     *
     * @param sysJobBusiId 异步调度执行业务数据主键
     * @return 异步调度执行业务数据
     */
    public SysJobBusi selectSysJobBusiBySysJobBusiId(Long sysJobBusiId);

    /**
     * 查询异步调度执行业务数据列表
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 异步调度执行业务数据集合
     */
    public List<SysJobBusi> selectSysJobBusiList(SysJobBusi sysJobBusi);

    /**
     * 新增异步调度执行业务数据
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 结果
     */
    public int insertSysJobBusi(SysJobBusi sysJobBusi);

    /**
     * 修改异步调度执行业务数据
     *
     * @param sysJobBusi 异步调度执行业务数据
     * @return 结果
     */
    public int updateSysJobBusi(SysJobBusi sysJobBusi);

    /**
     * 批量删除异步调度执行业务数据
     *
     * @param sysJobBusiIds 需要删除的异步调度执行业务数据主键集合
     * @return 结果
     */
    public int deleteSysJobBusiBySysJobBusiIds(String sysJobBusiIds);

    /**
     * 删除异步调度执行业务数据信息
     *
     * @param sysJobBusiId 异步调度执行业务数据主键
     * @return 结果
     */
    public int deleteSysJobBusiBySysJobBusiId(Long sysJobBusiId);

    /**
     * 给定时任务提供的触发接口服务
     * @return
     */
    public int saveMultiTaskForDispatch();

    /**
     * 异步执行服务
     * @return
     */
    public int saveMultiAsynchBusi(SysJobBusi sysJobBusi);

    // public int updateLockSysJobBusi(Long sysJobBusiId);

    /**
     * 数据转换-增加触发定时任务-包括分组质控
     * @param admissionNo
     * @param medicalHomepageId
     * @return
     */
    public int dealJobBusiForTrans(String admissionNo, Long medicalHomepageId);
}
